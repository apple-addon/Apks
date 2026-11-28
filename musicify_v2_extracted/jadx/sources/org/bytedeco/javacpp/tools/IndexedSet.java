package org.bytedeco.javacpp.tools;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class IndexedSet<E> extends LinkedHashMap<E, Integer> implements Iterable<E> {
    public int index(E e10) {
        Integer numValueOf = get(e10);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(size());
            put(e10, numValueOf);
        }
        return numValueOf.intValue();
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        return keySet().iterator();
    }
}
