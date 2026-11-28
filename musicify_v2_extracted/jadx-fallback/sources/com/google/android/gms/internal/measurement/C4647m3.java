package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.InterfaceC4661o3;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4647m3<T extends com.google.android.gms.internal.measurement.InterfaceC4661o3<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4647m3<?> f53820d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4620i4 f53821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53823c;

    static {
            com.google.android.gms.internal.measurement.m3 r0 = new com.google.android.gms.internal.measurement.m3
            r1 = 0
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.C4647m3.f53820d = r0
            return
    }

    public C4647m3() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.measurement.i4 r0 = new com.google.android.gms.internal.measurement.i4
            r0.<init>()
            r1.f53821a = r0
            return
    }

    public C4647m3(java.lang.Object r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.i4 r1 = new com.google.android.gms.internal.measurement.i4
            r1.<init>()
            r0.<init>()
            r0.f53821a = r1
            r0.e()
            r0.e()
            return
    }

    public static int a(java.util.Map.Entry<T, java.lang.Object> r1) {
            java.lang.Object r0 = r1.getKey()
            com.google.android.gms.internal.measurement.o3 r0 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r0
            r1.getValue()
            r0.c()
            r1 = 0
            throw r1
    }

    public static <T extends com.google.android.gms.internal.measurement.InterfaceC4661o3<T>> boolean c(java.util.Map.Entry<T, java.lang.Object> r0) {
            java.lang.Object r0 = r0.getKey()
            com.google.android.gms.internal.measurement.o3 r0 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r0
            r0.c()
            r0 = 0
            throw r0
    }

    public final void b(java.util.Map.Entry<T, java.lang.Object> r1) {
            r0 = this;
            java.lang.Object r0 = r1.getKey()
            com.google.android.gms.internal.measurement.o3 r0 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r0
            java.lang.Object r1 = r1.getValue()
            boolean r1 = r1 instanceof com.google.android.gms.internal.measurement.G3
            r0.d()
            r0 = 0
            throw r0
    }

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r4 = this;
            com.google.android.gms.internal.measurement.m3 r0 = new com.google.android.gms.internal.measurement.m3
            r0.<init>()
            com.google.android.gms.internal.measurement.i4 r1 = r4.f53821a
            int r2 = r1.f53757b
            r3 = 0
            if (r2 > 0) goto L32
            java.util.Set r1 = r1.f()
            java.util.Iterator r1 = r1.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto L1f
            boolean r4 = r4.f53823c
            r0.f53823c = r4
            return r0
        L1f:
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            com.google.android.gms.internal.measurement.o3 r0 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r0
            r4.getValue()
            r0.d()
            throw r3
        L32:
            r4 = 0
            com.google.android.gms.internal.measurement.j4 r4 = r1.b(r4)
            java.lang.Comparable r0 = r4.f53789a
            com.google.android.gms.internal.measurement.o3 r0 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r0
            java.lang.Object r4 = r4.f53790b
            r0.d()
            throw r3
    }

    public final java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> d() {
            r2 = this;
            com.google.android.gms.internal.measurement.i4 r0 = r2.f53821a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Ld
            java.util.Iterator r2 = java.util.Collections.emptyIterator()
            return r2
        Ld:
            boolean r2 = r2.f53823c
            if (r2 == 0) goto L23
            com.google.android.gms.internal.measurement.H3 r2 = new com.google.android.gms.internal.measurement.H3
            java.util.Set r0 = r0.entrySet()
            com.google.android.gms.internal.measurement.k4 r0 = (com.google.android.gms.internal.measurement.C4634k4) r0
            java.util.Iterator r0 = r0.iterator()
            r2.<init>()
            r2.f53449a = r0
            return r2
        L23:
            java.util.Set r2 = r0.entrySet()
            com.google.android.gms.internal.measurement.k4 r2 = (com.google.android.gms.internal.measurement.C4634k4) r2
            java.util.Iterator r2 = r2.iterator()
            return r2
    }

    public final void e() {
            r5 = this;
            boolean r0 = r5.f53822b
            if (r0 == 0) goto L5
            return
        L5:
            com.google.android.gms.internal.measurement.i4 r0 = r5.f53821a
            int r1 = r0.f53757b
            r2 = 0
        La:
            if (r2 >= r1) goto L1e
            com.google.android.gms.internal.measurement.j4 r3 = r0.b(r2)
            java.lang.Object r3 = r3.f53790b
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3
            if (r4 == 0) goto L1b
            com.google.android.gms.internal.measurement.t3 r3 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r3
            r3.q()
        L1b:
            int r2 = r2 + 1
            goto La
        L1e:
            java.util.Set r1 = r0.f()
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3
            if (r3 == 0) goto L26
            com.google.android.gms.internal.measurement.t3 r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r2
            r2.q()
            goto L26
        L40:
            r0.h()
            r0 = 1
            r5.f53822b = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.C4647m3
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.google.android.gms.internal.measurement.m3 r2 = (com.google.android.gms.internal.measurement.C4647m3) r2
            com.google.android.gms.internal.measurement.i4 r1 = r1.f53821a
            com.google.android.gms.internal.measurement.i4 r2 = r2.f53821a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final boolean f() {
            r2 = this;
            com.google.android.gms.internal.measurement.i4 r2 = r2.f53821a
            int r0 = r2.f53757b
            r1 = 0
            if (r0 > 0) goto L21
            java.util.Set r2 = r2.f()
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L17
            r2 = 1
            return r2
        L17:
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            c(r2)
            throw r1
        L21:
            r0 = 0
            com.google.android.gms.internal.measurement.j4 r2 = r2.b(r0)
            c(r2)
            throw r1
    }

    public final int hashCode() {
            r0 = this;
            com.google.android.gms.internal.measurement.i4 r0 = r0.f53821a
            int r0 = r0.hashCode()
            return r0
    }
}
