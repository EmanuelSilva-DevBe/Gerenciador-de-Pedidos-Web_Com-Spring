package com.Emanuel.GerenciadorDePedidos.Service.Reflections;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.RecordComponent;

public class Transformator {

    public <I, O extends Record> O transform(I input, Class<O> target) throws ReflectiveOperationException {
        RecordComponent[] components = target.getRecordComponents();

        Class<?>[] types = new Class<?>[components.length];
        Object[] values = new Object[components.length];

        for (int i = 0; i < components.length; i++) {
            types[i] = components[i].getType();
            values[i] = obterValor(input, components[i]);
        }

        Constructor<O> constructor = target.getDeclaredConstructor(types);
        return constructor.newInstance(values);
    }

    private Object obterValor(Object input, RecordComponent component) throws ReflectiveOperationException {
        Field field = input.getClass().getDeclaredField(component.getName());
        field.setAccessible(true);
        return field.get(input);
    }
}
