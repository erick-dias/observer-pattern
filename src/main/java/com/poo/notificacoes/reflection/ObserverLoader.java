package com.poo.notificacoes.reflection;

import java.util.List;

import com.poo.notificacoes.annotation.Notificador;
import com.poo.notificacoes.observer.Observer;
import com.poo.notificacoes.service.PromocaoService;

public class ObserverLoader {
    public static void registrar(PromocaoService service,
                                 List<Class<?>> candidatos) throws Exception {
        for (Class<?> clazz : candidatos) {
            if (clazz.isAnnotationPresent(Notificador.class)
                    && Observer.class.isAssignableFrom(clazz)) {
                Notificador anotacao = clazz.getAnnotation(Notificador.class);
                Observer observador = (Observer) clazz
                        .getDeclaredConstructor()
                        .newInstance();
                service.addObserver(observador);
                System.out.println("Registrado via Reflection: "
                        + clazz.getSimpleName()
                        + " (tipo=" + anotacao.tipo() + ")");
            }
        }
    }
}
