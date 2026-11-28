package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H3<K> implements java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Iterator<java.util.Map.Entry<K, java.lang.Object>> f53449a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f53449a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r1 = this;
            java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r1 = r1.f53449a
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getValue()
            boolean r0 = r0 instanceof com.google.android.gms.internal.measurement.G3
            if (r0 == 0) goto L18
            com.google.android.gms.internal.measurement.F3 r0 = new com.google.android.gms.internal.measurement.F3
            r0.<init>()
            r0.f53436a = r1
            return r0
        L18:
            return r1
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            java.util.Iterator<java.util.Map$Entry<K, java.lang.Object>> r0 = r0.f53449a
            r0.remove()
            return
    }
}
