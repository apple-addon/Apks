package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements Ck.InterfaceC1029n, S1.S, Ve.InterfaceC2599b, J0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f2390a;

    public q0() {
            r1 = this;
            J0.d r0 = new J0.d
            r0.<init>()
            r1.<init>()
            r1.f2390a = r0
            boolean r1 = r0.f7839b
            if (r1 == 0) goto Lf
            return
        Lf:
            boolean r1 = r0.f7840c
            if (r1 == 0) goto L18
            java.lang.String r1 = "ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?"
            K0.a.a(r1)
        L18:
            r0.a()
            r1 = 1
            r0.f7840c = r1
            return
    }

    public /* synthetic */ q0(java.lang.Object r1) {
            r0 = this;
            r0.f2390a = r1
            r0.<init>()
            return
    }

    @Override // Ck.InterfaceC1029n
    public java.lang.Object U(float r1, I.C1250l0 r2, Ck.T r3) {
            r0 = this;
            java.lang.Object r0 = r0.f2390a
            U.L r0 = (U.L) r0
            java.lang.Object r0 = D1.c.c(r0, r1, r2, r3)
            return r0
    }

    @Override // S1.S
    public long a(O1.k r8, long r9, O1.n r11, long r12) {
            r7 = this;
            java.lang.Object r7 = r7.f2390a
            oi.a r7 = (p308oi.a) r7
            java.lang.Object r7 = r7.invoke()
            O1.j r7 = (O1.j) r7
            long r0 = r7.f14400a
            int r7 = r8.f14402a
            r2 = 32
            long r3 = r0 >> r2
            int r3 = (int) r3
            int r7 = r7 + r3
            long r3 = r12 >> r2
            int r3 = (int) r3
            long r4 = r9 >> r2
            int r4 = (int) r4
            O1.n r5 = O1.n.Ltr
            r6 = 1
            if (r11 != r5) goto L21
            r11 = r6
            goto L22
        L21:
            r11 = 0
        L22:
            int r7 = com.apple.android.music.library3.librarypin.q.f(r7, r3, r4, r11)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r11 = (int) r0
            int r8 = r8.f14403b
            int r8 = r8 + r11
            long r11 = r12 & r3
            int r11 = (int) r11
            long r9 = r9 & r3
            int r9 = (int) r9
            int r8 = com.apple.android.music.library3.librarypin.q.f(r8, r11, r9, r6)
            long r9 = (long) r7
            long r9 = r9 << r2
            long r7 = (long) r8
            long r7 = r7 & r3
            long r7 = r7 | r9
            return r7
    }

    public java.lang.String b(java.lang.Object r7) {
            r6 = this;
            java.io.StringWriter r1 = new java.io.StringWriter
            r1.<init>()
            Kg.e r0 = new Kg.e     // Catch: java.io.IOException -> L21
            java.lang.Object r6 = r6.f2390a     // Catch: java.io.IOException -> L21
            Kg.d r6 = (Kg.d) r6     // Catch: java.io.IOException -> L21
            java.util.HashMap r2 = r6.f11014a     // Catch: java.io.IOException -> L21
            java.util.HashMap r3 = r6.f11015b     // Catch: java.io.IOException -> L21
            Kg.a r4 = r6.f11016c     // Catch: java.io.IOException -> L21
            boolean r5 = r6.f11017d     // Catch: java.io.IOException -> L21
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.io.IOException -> L21
            r0.h(r7)     // Catch: java.io.IOException -> L21
            r0.j()     // Catch: java.io.IOException -> L21
            android.util.JsonWriter r6 = r0.f11020b     // Catch: java.io.IOException -> L21
            r6.flush()     // Catch: java.io.IOException -> L21
        L21:
            java.lang.String r6 = r1.toString()
            return r6
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r2) {
            r1 = this;
            boolean r0 = r2.o()
            java.lang.Object r1 = r1.f2390a
            Ve.l r1 = (Ve.l) r1
            if (r0 == 0) goto L14
            java.lang.Object r2 = r2.k()
            android.location.Location r2 = (android.location.Location) r2
            r1.d(r2)
            goto L1d
        L14:
            java.lang.Exception r2 = r2.j()
            if (r2 == 0) goto L1d
            r1.a(r2)
        L1d:
            Ve.F r1 = r1.f24187a
            return r1
    }

    @Override // Ck.InterfaceC1029n
    public Ck.InterfaceC1028m n0() {
            r1 = this;
            java.lang.Object r1 = r1.f2390a
            U.L r1 = (U.L) r1
            U.w r1 = r1.j()
            Ck.p0 r0 = new Ck.p0
            r0.<init>(r1)
            return r0
    }

    @Override // Ck.InterfaceC1029n
    public int t() {
            r0 = this;
            java.lang.Object r0 = r0.f2390a
            U.L r0 = (U.L) r0
            int r0 = r0.i()
            return r0
    }

    @Override // Ck.InterfaceC1029n
    public int u() {
            r0 = this;
            java.lang.Object r0 = r0.f2390a
            U.L r0 = (U.L) r0
            int r0 = r0.h()
            return r0
    }

    @Override // Ck.InterfaceC1029n
    public kotlin.Unit y(int r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f2390a
            U.L r0 = (U.L) r0
            r0.k(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
