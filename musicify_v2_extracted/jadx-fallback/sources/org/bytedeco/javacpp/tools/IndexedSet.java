package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class IndexedSet<E> extends java.util.LinkedHashMap<E, java.lang.Integer> implements java.lang.Iterable<E> {
    public IndexedSet() {
            r0 = this;
            r0.<init>()
            return
    }

    public int index(E r2) {
            r1 = this;
            java.lang.Object r0 = r1.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L13
            int r0 = r1.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r2, r0)
        L13:
            int r1 = r0.intValue()
            return r1
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<E> iterator() {
            r0 = this;
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }
}
