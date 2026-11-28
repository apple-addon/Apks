package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P1 implements com.google.android.gms.internal.play_billing.T1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.L1 f54011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f54012b;

    public P1(Gj.r r1, com.google.android.gms.internal.play_billing.L1 r2) {
            r0 = this;
            r0.<init>()
            boolean r1 = r2 instanceof com.google.android.gms.internal.play_billing.AbstractC4790m1
            r0.f54012b = r1
            r0.f54011a = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void a(java.lang.Object r2) {
            r1 = this;
            r1 = r2
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            com.google.android.gms.internal.play_billing.f2 r1 = r1.zzc
            boolean r0 = r1.f54106e
            if (r0 == 0) goto Lc
            r0 = 0
            r1.f54106e = r0
        Lc:
            com.google.android.gms.internal.play_billing.m1 r2 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r2
            com.google.android.gms.internal.play_billing.h1 r1 = r2.zzb
            r1.c()
            return
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void b(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.gms.internal.play_billing.U1.o(r1, r2)
            boolean r0 = r0.f54012b
            if (r0 == 0) goto L18
            com.google.android.gms.internal.play_billing.m1 r2 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r2
            com.google.android.gms.internal.play_billing.h1 r0 = r2.zzb
            com.google.android.gms.internal.play_billing.V1 r0 = r0.f54110a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            goto L18
        L14:
            com.google.android.gms.internal.play_billing.m1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r1
            r0 = 0
            throw r0
        L18:
            return
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean c(com.google.android.gms.internal.play_billing.AbstractC4802p1 r3, com.google.android.gms.internal.play_billing.AbstractC4802p1 r4) {
            r2 = this;
            com.google.android.gms.internal.play_billing.f2 r0 = r3.zzc
            com.google.android.gms.internal.play_billing.f2 r1 = r4.zzc
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            boolean r2 = r2.f54012b
            if (r2 == 0) goto L1d
            com.google.android.gms.internal.play_billing.m1 r3 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r3
            com.google.android.gms.internal.play_billing.h1 r2 = r3.zzb
            com.google.android.gms.internal.play_billing.m1 r4 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r4
            com.google.android.gms.internal.play_billing.h1 r3 = r4.zzb
            boolean r2 = r2.equals(r3)
            return r2
        L1d:
            r2 = 1
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final com.google.android.gms.internal.play_billing.AbstractC4802p1 d() {
            r1 = this;
            com.google.android.gms.internal.play_billing.L1 r1 = r1.f54011a
            boolean r0 = r1 instanceof com.google.android.gms.internal.play_billing.AbstractC4802p1
            if (r0 == 0) goto Ld
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            com.google.android.gms.internal.play_billing.p1 r1 = r1.o()
            return r1
        Ld:
            com.google.android.gms.internal.play_billing.l1 r1 = r1.m()
            com.google.android.gms.internal.play_billing.p1 r1 = r1.c()
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean e(java.lang.Object r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.m1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r1
            com.google.android.gms.internal.play_billing.h1 r0 = r1.zzb
            r0.e()
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void f(java.lang.Object r8, com.google.android.gms.internal.play_billing.Y0 r9) throws java.io.IOException {
            r7 = this;
            r7 = r8
            com.google.android.gms.internal.play_billing.m1 r7 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r7
            com.google.android.gms.internal.play_billing.h1 r7 = r7.zzb
            java.util.Iterator r7 = r7.b()
            boolean r0 = r7.hasNext()
            if (r0 != 0) goto L57
            com.google.android.gms.internal.play_billing.p1 r8 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r8
            com.google.android.gms.internal.play_billing.f2 r7 = r8.zzc
            r8 = 0
        L14:
            int r0 = r7.f54102a
            if (r8 >= r0) goto L56
            int[] r0 = r7.f54103b
            r0 = r0[r8]
            int r0 = r0 >>> 3
            java.lang.Object[] r1 = r7.f54104c
            r1 = r1[r8]
            r9.getClass()
            boolean r2 = r1 instanceof com.google.android.gms.internal.play_billing.U0
            com.google.android.gms.internal.play_billing.W0 r3 = r9.f54059a
            r4 = 12
            r5 = 2
            r6 = 11
            if (r2 == 0) goto L40
            com.google.android.gms.internal.play_billing.U0 r1 = (com.google.android.gms.internal.play_billing.U0) r1
            r3.s(r6)
            r3.r(r5, r0)
            r0 = 3
            r3.f(r0, r1)
            r3.s(r4)
            goto L53
        L40:
            com.google.android.gms.internal.play_billing.L1 r1 = (com.google.android.gms.internal.play_billing.L1) r1
            r3.s(r6)
            r3.r(r5, r0)
            r0 = 26
            r3.s(r0)
            r3.n(r1)
            r3.s(r4)
        L53:
            int r8 = r8 + 1
            goto L14
        L56:
            return
        L57:
            java.lang.Object r7 = r7.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r7 = r7.getKey()
            com.google.android.gms.internal.play_billing.g1 r7 = (com.google.android.gms.internal.play_billing.InterfaceC4766g1) r7
            r7.c()
            r7 = 0
            throw r7
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final int g(com.google.android.gms.internal.play_billing.AbstractC4802p1 r9) {
            r8 = this;
            com.google.android.gms.internal.play_billing.f2 r0 = r9.zzc
            int r1 = r0.f54105d
            r2 = -1
            r3 = 0
            if (r1 != r2) goto L42
            r1 = r3
            r2 = r1
        La:
            int r4 = r0.f54102a
            if (r2 >= r4) goto L40
            int[] r4 = r0.f54103b
            r4 = r4[r2]
            int r4 = r4 >>> 3
            java.lang.Object[] r5 = r0.f54104c
            r5 = r5[r2]
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            r6 = 8
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            int r6 = r6 + r6
            r7 = 16
            int r7 = com.google.android.gms.internal.play_billing.W0.v(r7)
            int r4 = com.google.android.gms.internal.play_billing.W0.v(r4)
            int r4 = r4 + r7
            r7 = 24
            int r7 = com.google.android.gms.internal.play_billing.W0.v(r7)
            int r5 = r5.f()
            int r5 = C3.C0993k.a(r5, r5, r7)
            int r6 = r6 + r4
            int r6 = r6 + r5
            int r1 = r1 + r6
            int r2 = r2 + 1
            goto La
        L40:
            r0.f54105d = r1
        L42:
            boolean r8 = r8.f54012b
            if (r8 == 0) goto L72
            com.google.android.gms.internal.play_billing.m1 r9 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r9
            com.google.android.gms.internal.play_billing.h1 r8 = r9.zzb
            com.google.android.gms.internal.play_billing.V1 r8 = r8.f54110a
            int r9 = r8.f54066b
            r0 = 0
            if (r9 > 0) goto L6a
            java.util.Set r8 = r8.b()
            java.util.Iterator r8 = r8.iterator()
            boolean r9 = r8.hasNext()
            if (r9 != 0) goto L60
            goto L72
        L60:
            java.lang.Object r8 = r8.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            com.google.android.gms.internal.play_billing.C4770h1.g(r8)
            throw r0
        L6a:
            com.google.android.gms.internal.play_billing.W1 r8 = r8.d(r3)
            com.google.android.gms.internal.play_billing.C4770h1.g(r8)
            throw r0
        L72:
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final int h(com.google.android.gms.internal.play_billing.AbstractC4802p1 r2) {
            r1 = this;
            com.google.android.gms.internal.play_billing.f2 r0 = r2.zzc
            int r0 = r0.hashCode()
            boolean r1 = r1.f54012b
            if (r1 == 0) goto L18
            com.google.android.gms.internal.play_billing.m1 r2 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r2
            com.google.android.gms.internal.play_billing.h1 r1 = r2.zzb
            int r0 = r0 * 53
            com.google.android.gms.internal.play_billing.V1 r1 = r1.f54110a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
        L18:
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void i(java.lang.Object r1, byte[] r2, int r3, int r4, com.google.android.gms.internal.play_billing.N0 r5) throws java.io.IOException {
            r0 = this;
            r0 = r1
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0
            com.google.android.gms.internal.play_billing.f2 r2 = r0.zzc
            com.google.android.gms.internal.play_billing.f2 r3 = com.google.android.gms.internal.play_billing.C4763f2.f54101f
            if (r2 == r3) goto La
            goto L10
        La:
            com.google.android.gms.internal.play_billing.f2 r2 = com.google.android.gms.internal.play_billing.C4763f2.b()
            r0.zzc = r2
        L10:
            com.google.android.gms.internal.play_billing.m1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r1
            r0 = 0
            throw r0
    }
}
