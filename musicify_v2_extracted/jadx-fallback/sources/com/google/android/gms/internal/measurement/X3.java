package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X3<T> implements com.google.android.gms.internal.measurement.InterfaceC4599f4<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.T3 f53655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53656b;

    public X3(com.google.android.gms.internal.measurement.T3 r2) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3.d
            r1.f53656b = r0
            r1.f53655a = r2
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final com.google.android.gms.internal.measurement.AbstractC4695t3 a() {
            r1 = this;
            com.google.android.gms.internal.measurement.T3 r1 = r1.f53655a
            boolean r0 = r1 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3
            if (r0 == 0) goto L10
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            r0 = 4
            java.lang.Object r1 = r1.l(r0)
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            return r1
        L10:
            com.google.android.gms.internal.measurement.t3$b r1 = r1.b()
            com.google.android.gms.internal.measurement.t3 r1 = r1.j()
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean b(T r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.t3$d r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r1
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r0 = r1.zzc
            r0.f()
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void c(T r2) {
            r1 = this;
            r1 = r2
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            com.google.android.gms.internal.measurement.o4 r1 = r1.zzb
            boolean r0 = r1.f53837e
            if (r0 == 0) goto Lc
            r0 = 0
            r1.f53837e = r0
        Lc:
            com.google.android.gms.internal.measurement.t3$d r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r2
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r1 = r2.zzc
            r1.e()
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int d(com.google.android.gms.internal.measurement.AbstractC4695t3 r2) {
            r1 = this;
            com.google.android.gms.internal.measurement.o4 r0 = r2.zzb
            int r0 = r0.hashCode()
            boolean r1 = r1.f53656b
            if (r1 == 0) goto L18
            com.google.android.gms.internal.measurement.t3$d r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r2
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r1 = r2.zzc
            int r0 = r0 * 53
            com.google.android.gms.internal.measurement.i4 r1 = r1.f53821a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
        L18:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int e(com.google.android.gms.internal.measurement.Q2 r10) {
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            com.google.android.gms.internal.measurement.o4 r0 = r0.zzb
            int r1 = r0.f53836d
            r2 = -1
            r3 = 0
            if (r1 == r2) goto Lc
            goto L37
        Lc:
            r1 = r3
            r2 = r1
        Le:
            int r4 = r0.f53833a
            if (r2 >= r4) goto L35
            int[] r4 = r0.f53834b
            r4 = r4[r2]
            r5 = 3
            int r4 = r4 >>> r5
            java.lang.Object[] r6 = r0.f53835c
            r6 = r6[r2]
            com.google.android.gms.internal.measurement.X2 r6 = (com.google.android.gms.internal.measurement.X2) r6
            r7 = 8
            int r7 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r7)
            int r7 = r7 << 1
            r8 = 2
            int r4 = com.google.android.gms.internal.measurement.AbstractC4591e3.n1(r8, r4)
            int r4 = r4 + r7
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.j1(r5, r6)
            int r5 = r5 + r4
            int r1 = r1 + r5
            int r2 = r2 + 1
            goto Le
        L35:
            r0.f53836d = r1
        L37:
            boolean r9 = r9.f53656b
            if (r9 == 0) goto L67
            com.google.android.gms.internal.measurement.t3$d r10 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r10
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r9 = r10.zzc
            com.google.android.gms.internal.measurement.i4 r9 = r9.f53821a
            int r10 = r9.f53757b
            r0 = 0
            if (r10 > 0) goto L5f
            java.util.Set r9 = r9.f()
            java.util.Iterator r9 = r9.iterator()
            boolean r10 = r9.hasNext()
            if (r10 != 0) goto L55
            goto L67
        L55:
            java.lang.Object r9 = r9.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            com.google.android.gms.internal.measurement.C4647m3.a(r9)
            throw r0
        L5f:
            com.google.android.gms.internal.measurement.j4 r9 = r9.b(r3)
            com.google.android.gms.internal.measurement.C4647m3.a(r9)
            throw r0
        L67:
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void f(T r9, com.google.android.gms.internal.measurement.D4 r10) throws java.io.IOException {
            r8 = this;
            r8 = r9
            com.google.android.gms.internal.measurement.t3$d r8 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r8
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r8 = r8.zzc
            java.util.Iterator r8 = r8.d()
            boolean r0 = r8.hasNext()
            if (r0 != 0) goto L63
            com.google.android.gms.internal.measurement.t3 r9 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r9
            com.google.android.gms.internal.measurement.o4 r8 = r9.zzb
            r8.getClass()
            r10.getClass()
            r9 = 0
        L1a:
            int r0 = r8.f53833a
            if (r9 >= r0) goto L62
            int[] r0 = r8.f53834b
            r0 = r0[r9]
            int r0 = r0 >>> 3
            java.lang.Object[] r1 = r8.f53835c
            r1 = r1[r9]
            r2 = r10
            com.google.android.gms.internal.measurement.g3 r2 = (com.google.android.gms.internal.measurement.C4605g3) r2
            r2.getClass()
            boolean r3 = r1 instanceof com.google.android.gms.internal.measurement.X2
            r4 = 4
            r5 = 2
            r6 = 3
            r7 = 1
            com.google.android.gms.internal.measurement.e3$a r2 = r2.f53754a
            if (r3 == 0) goto L47
            com.google.android.gms.internal.measurement.X2 r1 = (com.google.android.gms.internal.measurement.X2) r1
            r2.F1(r7, r6)
            r2.G1(r5, r0)
            r2.v1(r6, r1)
            r2.F1(r7, r4)
            goto L5f
        L47:
            com.google.android.gms.internal.measurement.T3 r1 = (com.google.android.gms.internal.measurement.T3) r1
            r2.F1(r7, r6)
            r2.G1(r5, r0)
            r2.F1(r6, r5)
            int r0 = r1.c()
            r2.E1(r0)
            r1.f(r2)
            r2.F1(r7, r4)
        L5f:
            int r9 = r9 + 1
            goto L1a
        L62:
            return
        L63:
            java.lang.Object r8 = r8.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r8 = r8.getKey()
            com.google.android.gms.internal.measurement.o3 r8 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r8
            r8.c()
            r8 = 0
            throw r8
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void g(T r17, byte[] r18, int r19, int r20, com.google.android.gms.internal.measurement.W2 r21) throws java.io.IOException {
            r16 = this;
            r1 = r18
            r3 = r20
            r5 = r21
            r6 = 3
            r0 = r17
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            com.google.android.gms.internal.measurement.o4 r2 = r0.zzb
            com.google.android.gms.internal.measurement.o4 r4 = com.google.android.gms.internal.measurement.C4662o4.f53832f
            if (r2 != r4) goto L18
            com.google.android.gms.internal.measurement.o4 r2 = new com.google.android.gms.internal.measurement.o4
            r2.<init>()
            r0.zzb = r2
        L18:
            r4 = r2
            r0 = r17
            com.google.android.gms.internal.measurement.t3$d r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r0
            r0.t()
            r0 = r19
            r2 = 0
        L23:
            if (r0 >= r3) goto L9e
            r8 = r2
            int r2 = com.google.android.gms.internal.measurement.T2.j(r1, r0, r5)
            int r0 = r5.f53630a
            r9 = 11
            r10 = r16
            com.google.android.gms.internal.measurement.T3 r11 = r10.f53655a
            r12 = 2
            com.google.android.gms.internal.measurement.h3 r13 = r5.f53633d
            if (r0 == r9) goto L56
            r9 = r0 & 7
            if (r9 != r12) goto L51
            int r8 = r0 >>> 3
            com.google.android.gms.internal.measurement.t3$f r8 = r13.a(r11, r8)
            if (r8 != 0) goto L49
            int r0 = com.google.android.gms.internal.measurement.T2.c(r0, r1, r2, r3, r4, r5)
        L47:
            r2 = r8
            goto L23
        L49:
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L51:
            int r0 = com.google.android.gms.internal.measurement.T2.a(r0, r1, r2, r3, r5)
            goto L47
        L56:
            r0 = 0
            r9 = 0
        L58:
            if (r2 >= r3) goto L95
            int r2 = com.google.android.gms.internal.measurement.T2.j(r1, r2, r5)
            int r14 = r5.f53630a
            int r15 = r14 >>> 3
            r7 = r14 & 7
            if (r15 == r12) goto L7f
            if (r15 == r6) goto L69
            goto L8c
        L69:
            if (r8 != 0) goto L77
            if (r7 != r12) goto L8c
            int r2 = com.google.android.gms.internal.measurement.T2.g(r1, r2, r5)
            java.lang.Object r7 = r5.f53632c
            r9 = r7
            com.google.android.gms.internal.measurement.X2 r9 = (com.google.android.gms.internal.measurement.X2) r9
            goto L58
        L77:
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L7f:
            if (r7 != 0) goto L8c
            int r2 = com.google.android.gms.internal.measurement.T2.j(r1, r2, r5)
            int r0 = r5.f53630a
            com.google.android.gms.internal.measurement.t3$f r8 = r13.a(r11, r0)
            goto L58
        L8c:
            r7 = 12
            if (r14 == r7) goto L95
            int r2 = com.google.android.gms.internal.measurement.T2.a(r14, r1, r2, r3, r5)
            goto L58
        L95:
            if (r9 == 0) goto L9c
            int r0 = r0 << r6
            r0 = r0 | r12
            r4.c(r0, r9)
        L9c:
            r0 = r2
            goto L47
        L9e:
            if (r0 != r3) goto La1
            return
        La1:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.c()
            throw r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean h(com.google.android.gms.internal.measurement.AbstractC4695t3 r3, com.google.android.gms.internal.measurement.AbstractC4695t3 r4) {
            r2 = this;
            com.google.android.gms.internal.measurement.o4 r0 = r3.zzb
            com.google.android.gms.internal.measurement.o4 r1 = r4.zzb
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            boolean r2 = r2.f53656b
            if (r2 == 0) goto L1d
            com.google.android.gms.internal.measurement.t3$d r3 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r3
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r2 = r3.zzc
            com.google.android.gms.internal.measurement.t3$d r4 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r4
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r3 = r4.zzc
            boolean r2 = r2.equals(r3)
            return r2
        L1d:
            r2 = 1
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void i(T r1, T r2) {
            r0 = this;
            com.google.android.gms.internal.measurement.C4613h4.c(r1, r2)
            boolean r0 = r0.f53656b
            if (r0 == 0) goto Lc
            com.google.android.gms.internal.measurement.k3 r0 = com.google.android.gms.internal.measurement.C4626j3.f53788a
            com.google.android.gms.internal.measurement.C4613h4.b(r0, r1, r2)
        Lc:
            return
    }
}
