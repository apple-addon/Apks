package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F3<K> implements java.util.Map.Entry<K, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Map.Entry<K, com.google.android.gms.internal.measurement.G3> f53436a;

    @Override // java.util.Map.Entry
    public final K getKey() {
            r0 = this;
            java.util.Map$Entry<K, com.google.android.gms.internal.measurement.G3> r0 = r0.f53436a
            java.lang.Object r0 = r0.getKey()
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
            r0 = this;
            java.util.Map$Entry<K, com.google.android.gms.internal.measurement.G3> r0 = r0.f53436a
            java.lang.Object r0 = r0.getValue()
            com.google.android.gms.internal.measurement.G3 r0 = (com.google.android.gms.internal.measurement.G3) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.T3
            if (r0 == 0) goto L16
            java.util.Map$Entry<K, com.google.android.gms.internal.measurement.G3> r2 = r2.f53436a
            java.lang.Object r2 = r2.getValue()
            com.google.android.gms.internal.measurement.G3 r2 = (com.google.android.gms.internal.measurement.G3) r2
            com.google.android.gms.internal.measurement.T3 r3 = (com.google.android.gms.internal.measurement.T3) r3
            com.google.android.gms.internal.measurement.T3 r0 = r2.f53464a
            r1 = 0
            r2.f53465b = r1
            r2.f53464a = r3
            return r0
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite"
            r2.<init>(r3)
            throw r2
    }
}
