package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C6 f52877d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.t7 f52878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f52879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f52880c;

    static {
            com.google.android.gms.internal.cast.C6 r0 = new com.google.android.gms.internal.cast.C6
            r1 = 0
            r0.<init>(r1)
            com.google.android.gms.internal.cast.C6.f52877d = r0
            return
    }

    public C6() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.t7 r0 = new com.google.android.gms.internal.cast.t7
            r0.<init>()
            r1.f52878a = r0
            return
    }

    public C6(int r1) {
            r0 = this;
            com.google.android.gms.internal.cast.t7 r1 = new com.google.android.gms.internal.cast.t7
            r1.<init>()
            r0.<init>()
            r0.f52878a = r1
            r0.a()
            r0.a()
            return
    }

    public static boolean d(java.util.Map.Entry r0) {
            java.lang.Object r0 = r0.getKey()
            com.google.android.gms.internal.cast.B6 r0 = (com.google.android.gms.internal.cast.B6) r0
            r0.c()
            r0 = 0
            throw r0
    }

    public static final int e(java.util.Map.Entry r1) {
            java.lang.Object r0 = r1.getKey()
            com.google.android.gms.internal.cast.B6 r0 = (com.google.android.gms.internal.cast.B6) r0
            r1.getValue()
            r0.c()
            r1 = 0
            throw r1
    }

    public final void a() {
            r6 = this;
            boolean r0 = r6.f52879b
            if (r0 == 0) goto L5
            return
        L5:
            com.google.android.gms.internal.cast.t7 r0 = r6.f52878a
            int r1 = r0.f53369b
            r2 = 0
        La:
            if (r2 >= r1) goto L2e
            com.google.android.gms.internal.cast.u7 r3 = r0.b(r2)
            java.lang.Object r3 = r3.f53329b
            boolean r4 = r3 instanceof com.google.android.gms.internal.cast.K6
            if (r4 == 0) goto L2b
            com.google.android.gms.internal.cast.K6 r3 = (com.google.android.gms.internal.cast.K6) r3
            r3.getClass()
            com.google.android.gms.internal.cast.o7 r4 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r5 = r3.getClass()
            com.google.android.gms.internal.cast.r7 r4 = r4.a(r5)
            r4.h(r3)
            r3.n()
        L2b:
            int r2 = r2 + 1
            goto La
        L2e:
            java.util.Set r1 = r0.c()
            java.util.Iterator r1 = r1.iterator()
        L36:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L60
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            boolean r3 = r2 instanceof com.google.android.gms.internal.cast.K6
            if (r3 == 0) goto L36
            com.google.android.gms.internal.cast.K6 r2 = (com.google.android.gms.internal.cast.K6) r2
            r2.getClass()
            com.google.android.gms.internal.cast.o7 r3 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r4 = r2.getClass()
            com.google.android.gms.internal.cast.r7 r3 = r3.a(r4)
            r3.h(r2)
            r2.n()
            goto L36
        L60:
            r0.a()
            r0 = 1
            r6.f52879b = r0
            return
    }

    public final java.util.Iterator b() {
            r2 = this;
            com.google.android.gms.internal.cast.t7 r0 = r2.f52878a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Ld
            java.util.Iterator r2 = java.util.Collections.emptyIterator()
            return r2
        Ld:
            boolean r2 = r2.f52880c
            if (r2 == 0) goto L21
            com.google.android.gms.internal.cast.U6 r2 = new com.google.android.gms.internal.cast.U6
            java.util.Set r0 = r0.entrySet()
            com.google.android.gms.internal.cast.w7 r0 = (com.google.android.gms.internal.cast.w7) r0
            java.util.Iterator r0 = r0.iterator()
            r2.<init>(r0)
            return r2
        L21:
            java.util.Set r2 = r0.entrySet()
            com.google.android.gms.internal.cast.w7 r2 = (com.google.android.gms.internal.cast.w7) r2
            java.util.Iterator r2 = r2.iterator()
            return r2
    }

    public final boolean c() {
            r2 = this;
            com.google.android.gms.internal.cast.t7 r2 = r2.f52878a
            int r0 = r2.f53369b
            r1 = 0
            if (r0 > 0) goto L21
            java.util.Set r2 = r2.c()
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto L17
            r2 = 1
            return r2
        L17:
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            d(r2)
            throw r1
        L21:
            r0 = 0
            com.google.android.gms.internal.cast.u7 r2 = r2.b(r0)
            d(r2)
            throw r1
    }

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r4 = this;
            com.google.android.gms.internal.cast.C6 r0 = new com.google.android.gms.internal.cast.C6
            r0.<init>()
            com.google.android.gms.internal.cast.t7 r1 = r4.f52878a
            int r2 = r1.f53369b
            r3 = 0
            if (r2 > 0) goto L32
            java.util.Set r1 = r1.c()
            java.util.Iterator r1 = r1.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto L1f
            boolean r4 = r4.f52880c
            r0.f52880c = r4
            return r0
        L1f:
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            com.google.android.gms.internal.cast.B6 r0 = (com.google.android.gms.internal.cast.B6) r0
            r4.getValue()
            r0.f()
            throw r3
        L32:
            r4 = 0
            com.google.android.gms.internal.cast.u7 r4 = r1.b(r4)
            java.lang.Comparable r0 = r4.f53328a
            com.google.android.gms.internal.cast.B6 r0 = (com.google.android.gms.internal.cast.B6) r0
            java.lang.Object r4 = r4.f53329b
            r0.f()
            throw r3
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.google.android.gms.internal.cast.C6
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.google.android.gms.internal.cast.C6 r2 = (com.google.android.gms.internal.cast.C6) r2
            com.google.android.gms.internal.cast.t7 r1 = r1.f52878a
            com.google.android.gms.internal.cast.t7 r2 = r2.f52878a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            com.google.android.gms.internal.cast.t7 r0 = r0.f52878a
            int r0 = r0.hashCode()
            return r0
    }
}
