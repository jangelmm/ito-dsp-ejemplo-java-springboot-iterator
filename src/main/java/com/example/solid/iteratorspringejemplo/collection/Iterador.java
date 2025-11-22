package com.example.solid.iteratorspringejemplo.collection;

public interface Iterador<T> {
    boolean tieneSiguiente();
    T siguiente();
}
