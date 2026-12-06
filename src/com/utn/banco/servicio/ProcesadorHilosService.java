package com.utn.banco.servicio;

import com.utn.banco.modelo.EstadoSolicitud;
import com.utn.banco.modelo.ResultadoOperacion;
import com.utn.banco.modelo.SolicitudOperacion;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
/**
 *
 * @author Aaron Diaz
 */
public class ProcesadorHilosService {

    private final BancoService Servi = new BancoService();

    public void iniciar(List<SolicitudOperacion> Pendientes, boolean UsarLatch, ProcesamientoListener Listener) {
        Queue<SolicitudOperacion> Cola = new ConcurrentLinkedQueue<>(Pendientes);
        CountDownLatch latch = UsarLatch ? new CountDownLatch(2) : null;

        Thread hilo1 = new Thread(new Trabajador(Cola, latch, Listener), "Hilo 1");
        Thread hilo2 = new Thread(new Trabajador(Cola, latch, Listener), "Hilo 2");
        hilo1.start();
        hilo2.start();


        Thread Coordinador = new Thread(() -> {
            try {
                hilo1.join();
                hilo2.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            Listener.ProcesamientoTerminado();
        }, "Coordinador");
        Coordinador.start();
    }
    
    private class Trabajador implements Runnable {

        private final Queue<SolicitudOperacion> Cola;
        private final CountDownLatch Latch;
        private final ProcesamientoListener Listener;

        Trabajador(Queue<SolicitudOperacion> Cola, CountDownLatch Latch, ProcesamientoListener Listener) {
            this.Cola = Cola;
            this.Latch = Latch;
            this.Listener = Listener;
        }

        @Override
        public void run() {
            SolicitudOperacion sol;
            while ((sol = Cola.poll()) != null) {
                sol.setHilo(Thread.currentThread().getName());
                sol.setEstado(EstadoSolicitud.PROCESANDO);
                Listener.SolicitudActualizada(sol);

                if (Latch != null) {
                    try {
                        Latch.countDown();
                        if (!Latch.await(5, TimeUnit.SECONDS)) {
                            throw new IllegalStateException("No fue posible coordinar los hilos");
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        MarcarError(sol, "Hilo interrumpido durante la coordinación");
                        continue;
                    } catch (IllegalStateException e) {
                        MarcarError(sol, e.getMessage());
                        continue;
                    }
                }

                try {
                    ResultadoOperacion Result = Servi.EjecutarOperacion(sol, false);
                    sol.setResultado(Result.getMensaje());
                    sol.setEstado(EstadoFinal(Result));
                    Listener.SolicitudActualizada(sol);
                } catch (RuntimeException e) {
                    MarcarError(sol, "Error inesperado al procesar la solicitud");
                }
            }
        }

        private EstadoSolicitud EstadoFinal(ResultadoOperacion Result) {
            switch (Result.getTipo()) {
                case APLICADO:
                    return EstadoSolicitud.APLICADA;
                case ERROR_TECNICO:
                    return EstadoSolicitud.ERROR;
                default:
                    return EstadoSolicitud.RECHAZADA;
            }
        }

        private void MarcarError(SolicitudOperacion sol, String mensaje) {
            sol.setResultado(mensaje);
            sol.setEstado(EstadoSolicitud.ERROR);
            Listener.SolicitudActualizada(sol);
        }
    }
    
}
