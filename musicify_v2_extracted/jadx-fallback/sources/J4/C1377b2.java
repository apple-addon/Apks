package J4;

/* JADX INFO: renamed from: J4.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1377b2 extends J4.G2 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final J4.A1.b f8439G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final J4.A1.b.InterfaceC0072b f8440H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Uf.A<java.lang.String, J4.C1452q2.e> f8441I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Uf.A<J4.C1452q2.d, java.lang.String> f8442J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f8443K;

    public C1377b2(J4.A1.b r1, android.content.Context r2, java.lang.String r3, p509z3.F r4, android.app.PendingIntent r5, Uf.l0 r6, Uf.l0 r7, Uf.l0 r8, J4.A1.b.InterfaceC0072b r9, android.os.Bundle r10, android.os.Bundle r11, C3.InterfaceC0989g r12, boolean r13, boolean r14) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0.f8439G = r1
            r0.f8440H = r9
            r1 = 2
            r0.f8443K = r1
            Uf.A r1 = new Uf.A
            r1.<init>()
            r0.f8441I = r1
            Uf.A r1 = new Uf.A
            r1.<init>()
            r0.f8442J = r1
            return
    }

    public static J4.C1468u C(J4.A1.a r9, J4.C1452q2.f r10) {
            Uf.E<z3.w> r0 = r10.f8962a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1f
            J4.u r1 = new J4.u
            long r3 = android.os.SystemClock.elapsedRealtime()
            J4.t4 r6 = new J4.t4
            java.lang.String r10 = "no error message provided"
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            r2 = -2
            r6.<init>(r10, r2, r0)
            r7 = 0
            r8 = 4
            r5 = r9
            r1.<init>(r2, r3, r5, r6, r7, r8)
            return r1
        L1f:
            r5 = r9
            Uf.E<z3.w> r9 = r10.f8962a
            int r0 = r9.size()
            int r0 = r0 + (-1)
            int r10 = r10.f8963b
            int r10 = java.lang.Math.min(r10, r0)
            r0 = 0
            int r10 = java.lang.Math.max(r0, r10)
            java.lang.Object r9 = r9.get(r10)
            z3.w r9 = (p509z3.C7059w) r9
            Uf.l0 r9 = Uf.E.E(r9)
            J4.u r9 = J4.C1468u.d(r9, r5)
            return r9
    }

    public static void D(J4.C1377b2 r0, java.lang.Runnable r1) {
            android.os.Handler r0 = r0.l
            C3.d0.S(r0, r1)
            return
    }

    public static <T> T J(java.util.concurrent.Future<T> r1) {
            boolean r0 = r1.isDone()
            F3.m.y(r0)
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r1 = move-exception
            java.lang.String r0 = "Library operation failed"
            C3.C1005x.h(r0, r1)
            r1 = 0
            return r1
    }

    public static void K(int r3, J4.C1468u r4) {
            int r0 = r4.f9023a
            if (r0 != 0) goto L32
            V r4 = r4.f9025c
            Uf.E r4 = (Uf.E) r4
            r4.getClass()
            int r0 = r4.size()
            if (r0 > r3) goto L12
            goto L32
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid size="
            r1.<init>(r2)
            int r4 = r4.size()
            r1.append(r4)
            java.lang.String r4 = ", pageSize="
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L32:
            return
    }

    public final void E(J4.C1452q2.e r7, J4.C1468u<?> r8) {
            r6 = this;
            int r0 = r6.f8443K
            if (r0 == 0) goto L67
            int r7 = r7.f8958b
            if (r7 == 0) goto L9
            goto L67
        L9:
            int r7 = r8.f9023a
            r1 = -102(0xffffffffffffff9a, float:NaN)
            J4.a3 r6 = r6.f8084h
            if (r7 == r1) goto L15
            r1 = -105(0xffffffffffffff97, float:NaN)
            if (r7 != r1) goto L57
        L15:
            r1 = 1
            if (r0 != r1) goto L19
            goto L1a
        L19:
            r1 = 0
        L1a:
            r6.getClass()
            int r0 = J4.C1463t.g(r7)
            J4.a3$e r2 = r6.f8402t
            if (r2 == 0) goto L2a
            int r2 = r2.f8424b
            if (r2 != r0) goto L2a
            goto L57
        L2a:
            J4.t4 r2 = r8.f9028f
            if (r2 == 0) goto L31
            java.lang.String r3 = r2.f9016b
            goto L33
        L31:
            java.lang.String r3 = "no error message provided"
        L33:
            android.os.Bundle r4 = android.os.Bundle.EMPTY
            J4.A1$a r8 = r8.f9027e
            if (r8 == 0) goto L45
            android.os.Bundle r8 = r8.f7985a
            java.lang.String r5 = "android.media.extras.ERROR_RESOLUTION_ACTION_INTENT"
            boolean r5 = r8.containsKey(r5)
            if (r5 == 0) goto L45
            r4 = r8
            goto L49
        L45:
            if (r2 == 0) goto L49
            android.os.Bundle r4 = r2.f9017c
        L49:
            J4.a3$e r8 = new J4.a3$e
            r8.<init>(r1, r0, r3, r4)
            r6.f8402t = r8
            J4.G2 r8 = r6.f8389f
            J4.n4 r8 = r8.f8095t
            r6.N(r8)
        L57:
            if (r7 != 0) goto L67
            J4.a3$e r7 = r6.f8402t
            if (r7 == 0) goto L67
            r7 = 0
            r6.f8402t = r7
            J4.G2 r7 = r6.f8389f
            J4.n4 r7 = r7.f8095t
            r6.N(r7)
        L67:
            return
    }

    public final Zf.q<J4.C1468u<Uf.E<p509z3.C7059w>>> F(J4.C1452q2.e r8, java.lang.String r9, int r10, int r11, J4.A1.a r12) {
            r7 = this;
            r0 = 1
            java.lang.String r1 = "androidx.media3.session.recent.root"
            boolean r1 = java.util.Objects.equals(r9, r1)
            if (r1 == 0) goto L91
            J4.a3 r9 = r7.f8084h
            android.content.ComponentName r9 = r9.f8396n
            if (r9 == 0) goto L87
            J4.n4 r9 = r7.f8095t
            int r9 = r9.getPlaybackState()
            if (r9 != r0) goto L40
            boolean r9 = r7.f8073A
            if (r9 == 0) goto L22
            J4.q2$e r9 = r7.i()
            if (r9 == 0) goto L22
            r8 = r9
        L22:
            J4.A1$b r9 = r7.f8439G
            J4.A1$b$b r7 = r7.f8440H
            Zf.q r7 = r7.m5b(r9, r8)
            I3.F r8 = new I3.F
            r8.<init>(r12, r0)
            Zf.h r9 = Zf.h.INSTANCE
            Zf.f$a r7 = Zf.m.k1(r7, r8, r9)
            A6.g r8 = new A6.g
            r10 = 4
            r8.<init>(r12, r10)
            Zf.a$a r7 = Zf.m.h1(r7, r8, r9)
            return r7
        L40:
            z3.w$c$a r7 = new z3.w$c$a
            r7.<init>()
            Uf.m0 r8 = Uf.m0.f22823g
            Uf.E$b r8 = Uf.E.f22670b
            Uf.l0 r8 = Uf.l0.f22820e
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            Uf.l0 r8 = Uf.l0.f22820e
            z3.w$f$a r8 = new z3.w$f$a
            r8.<init>()
            z3.w$h r6 = p509z3.C7059w.h.f87090d
            z3.y$a r9 = new z3.y$a
            r9.<init>()
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.f87219r = r10
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r9.f87220s = r10
            z3.y r5 = new z3.y
            r5.<init>(r9)
            z3.w r0 = new z3.w
            z3.w$d r2 = new z3.w$d
            r2.<init>(r7)
            z3.w$f r4 = new z3.w$f
            r4.<init>(r8)
            java.lang.String r1 = "androidx.media3.session.recent.item"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Uf.l0 r7 = Uf.E.E(r0)
            J4.u r7 = J4.C1468u.d(r7, r12)
            Zf.o r7 = Zf.m.j1(r7)
            return r7
        L87:
            r7 = -6
            J4.u r7 = J4.C1468u.b(r7)
            Zf.o r7 = Zf.m.j1(r7)
            return r7
        L91:
            J4.q2$e r2 = r7.z(r8)
            J4.A1$b$b r0 = r7.f8440H
            J4.A1$b r1 = r7.f8439G
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            Zf.q r9 = r0.n(r1, r2, r3, r4, r5, r6)
            J4.S1 r10 = new J4.S1
            r10.<init>(r7, r9, r8, r5)
            J4.U1 r8 = new J4.U1
            r8.<init>(r7)
            r9.o(r10, r8)
            return r9
    }

    public final Zf.q<J4.C1468u<p509z3.C7059w>> G(J4.C1452q2.e r8, J4.A1.a r9) {
            r7 = this;
            if (r9 == 0) goto L5f
            boolean r0 = r9.f7986b
            if (r0 == 0) goto L5f
            boolean r0 = J4.G2.q(r8)
            if (r0 == 0) goto L5f
            J4.a3 r7 = r7.f8084h
            android.content.ComponentName r7 = r7.f8396n
            if (r7 == 0) goto L55
            z3.w$c$a r7 = new z3.w$c$a
            r7.<init>()
            Uf.m0 r8 = Uf.m0.f22823g
            Uf.E$b r8 = Uf.E.f22670b
            Uf.l0 r8 = Uf.l0.f22820e
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            Uf.l0 r8 = Uf.l0.f22820e
            z3.w$f$a r8 = new z3.w$f$a
            r8.<init>()
            z3.w$h r6 = p509z3.C7059w.h.f87090d
            z3.y$a r0 = new z3.y$a
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.f87219r = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.f87220s = r1
            z3.y r5 = new z3.y
            r5.<init>(r0)
            z3.w r0 = new z3.w
            z3.w$d r2 = new z3.w$d
            r2.<init>(r7)
            z3.w$f r4 = new z3.w$f
            r4.<init>(r8)
            java.lang.String r1 = "androidx.media3.session.recent.root"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            J4.u r7 = J4.C1468u.c(r0, r9)
            Zf.o r7 = Zf.m.j1(r7)
            return r7
        L55:
            r7 = -6
            J4.u r7 = J4.C1468u.b(r7)
            Zf.o r7 = Zf.m.j1(r7)
            return r7
        L5f:
            J4.q2$e r8 = r7.z(r8)
            J4.A1$b$b r0 = r7.f8440H
            J4.A1$b r7 = r7.f8439G
            Zf.o r7 = r0.m(r7, r8, r9)
            return r7
    }

    public final Zf.q<J4.C1468u<java.lang.Void>> H(J4.C1452q2.e r4, java.lang.String r5, J4.A1.a r6) {
            r3 = this;
            J4.q2$d r0 = r4.f8960d
            r0.getClass()
            monitor-enter(r3)
            Uf.A<J4.q2$d, java.lang.String> r1 = r3.f8442J     // Catch: java.lang.Throwable -> L2b
            r1.j(r0, r5)     // Catch: java.lang.Throwable -> L2b
            Uf.A<java.lang.String, J4.q2$e> r0 = r3.f8441I     // Catch: java.lang.Throwable -> L2b
            r0.j(r5, r4)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            J4.A1$b$b r0 = r3.f8440H
            J4.A1$b r1 = r3.f8439G
            J4.q2$e r2 = r3.z(r4)
            Zf.v r6 = r0.g(r6, r1, r2, r5)
            J4.V1 r0 = new J4.V1
            r0.<init>(r3, r6, r4, r5)
            J4.U1 r4 = new J4.U1
            r4.<init>(r3)
            r6.o(r0, r4)
            return r6
        L2b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r4
    }

    public final synchronized void I(J4.C1452q2.e r3, java.lang.String r4) {
            r2 = this;
            monitor-enter(r2)
            J4.q2$d r0 = r3.f8960d     // Catch: java.lang.Throwable -> L12
            r0.getClass()     // Catch: java.lang.Throwable -> L12
            Uf.A<java.lang.String, J4.q2$e> r1 = r2.f8441I     // Catch: java.lang.Throwable -> L12
            r1.remove(r4, r3)     // Catch: java.lang.Throwable -> L12
            Uf.A<J4.q2$d, java.lang.String> r3 = r2.f8442J     // Catch: java.lang.Throwable -> L12
            r3.remove(r0, r4)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            return
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
    }

    @Override // J4.G2
    public final J4.ServiceC1438n3 c(K4.A.h r2) {
            r1 = this;
            J4.R1 r0 = new J4.R1
            r0.<init>(r1)
            r0.l(r2)
            return r0
    }

    @Override // J4.G2
    public final Uf.l0 h() {
            r3 = this;
            Uf.l0 r0 = super.h()
            java.lang.Object r1 = r3.f8077a
            monitor-enter(r1)
            J4.n3 r3 = r3.f8098x     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            J4.R1 r3 = (J4.R1) r3
            if (r3 != 0) goto Lf
            return r0
        Lf:
            J4.k<K4.B$b> r3 = r3.l
            Uf.E r3 = r3.f()
            int r1 = r0.f22822d
            int r2 = r3.size()
            int r2 = r2 + r1
            Uf.E$a r1 = Uf.E.u(r2)
            r1.e(r0)
            r1.e(r3)
            Uf.l0 r3 = r1.g()
            return r3
        L2b:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            throw r3
    }

    @Override // J4.G2
    public final boolean n(J4.C1452q2.e r2) {
            r1 = this;
            boolean r0 = super.n(r2)
            if (r0 == 0) goto L7
            goto L19
        L7:
            java.lang.Object r0 = r1.f8077a
            monitor-enter(r0)
            J4.n3 r1 = r1.f8098x     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            J4.R1 r1 = (J4.R1) r1
            if (r1 == 0) goto L1b
            J4.k<K4.B$b> r1 = r1.l
            boolean r1 = r1.k(r2)
            if (r1 == 0) goto L1b
        L19:
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
        L1d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r1
    }

    @Override // J4.G2
    public final void u(J4.C1452q2.e r6) {
            r5 = this;
            J4.q2$d r0 = r6.f8960d
            r0.getClass()
            monitor-enter(r5)
            Uf.A<J4.q2$d, java.lang.String> r1 = r5.f8442J     // Catch: java.lang.Throwable -> L46
            java.util.Map<K, java.util.Collection<V>> r2 = r1.f22742e     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = r2.remove(r0)     // Catch: java.lang.Throwable -> L46
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L15
            java.util.Set r0 = java.util.Collections.EMPTY_SET     // Catch: java.lang.Throwable -> L46
            goto L2e
        L15:
            int r2 = r1.f22663g     // Catch: java.lang.Throwable -> L46
            Uf.t r2 = Uf.C2493t.d(r2)     // Catch: java.lang.Throwable -> L46
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L46
            int r3 = r1.f22743f     // Catch: java.lang.Throwable -> L46
            int r4 = r0.size()     // Catch: java.lang.Throwable -> L46
            int r3 = r3 - r4
            r1.f22743f = r3     // Catch: java.lang.Throwable -> L46
            r0.clear()     // Catch: java.lang.Throwable -> L46
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r2)     // Catch: java.lang.Throwable -> L46
        L2e:
            java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> L46
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L46
        L34:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r1 == 0) goto L48
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L46
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L46
            Uf.A<java.lang.String, J4.q2$e> r2 = r5.f8441I     // Catch: java.lang.Throwable -> L46
            r2.remove(r1, r6)     // Catch: java.lang.Throwable -> L46
            goto L34
        L46:
            r6 = move-exception
            goto L4d
        L48:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L46
            super.u(r6)
            return
        L4d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L46
            throw r6
    }
}
