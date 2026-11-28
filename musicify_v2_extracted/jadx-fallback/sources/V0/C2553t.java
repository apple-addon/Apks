package V0;

/* JADX INFO: renamed from: V0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2553t extends O0.i.c implements p291o1.B, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p308oi.l<? super V0.M, kotlin.Unit> f23297L;

    /* JADX INFO: renamed from: V0.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f23298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V0.C2553t f23299b;

        public a(p252m1.y0 r1, V0.C2553t r2) {
                r0 = this;
                r0.f23298a = r1
                r0.f23299b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r7) {
                r6 = this;
                r0 = r7
                m1.y0$a r0 = (m1.y0.a) r0
                V0.t r7 = r6.f23299b
                oi.l<? super V0.M, kotlin.Unit> r4 = r7.f23297L
                m1.y0 r1 = r6.f23298a
                r2 = 0
                r5 = 4
                r3 = 0
                m1.y0.a.p(r0, r1, r2, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public C2553t(p308oi.l<? super V0.M, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f23297L = r1
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r5) {
            r4 = this;
            r0 = 2
            o1.d0 r0 = p291o1.C5571k.e(r4, r0)
            boolean r1 = r0.f66727k0
            if (r1 != 0) goto L4f
            V0.c0 r1 = V0.L.f23196a
            if (r1 != 0) goto L15
            V0.c0 r1 = new V0.c0
            r1.<init>()
            V0.L.f23196a = r1
            goto L18
        L15:
            r1.b()
        L18:
            V0.c0 r1 = V0.L.f23196a
            kotlin.jvm.internal.l.d(r1)
            o1.E r2 = r0.f66708M
            O1.c r2 = r2.f66481b0
            r1.f23224U = r2
            long r2 = r0.f65021c
            long r2 = O1.m.c(r2)
            r1.f23223T = r2
            M0.g r0 = M0.g.a.a()
            if (r0 == 0) goto L36
            oi.l r2 = r0.e()
            goto L37
        L36:
            r2 = 0
        L37:
            M0.g r3 = M0.g.a.b(r0)
            oi.l<? super V0.M, kotlin.Unit> r4 = r4.f23297L     // Catch: java.lang.Throwable -> L4a
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L4a
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4a
            M0.g.a.d(r0, r3, r2)
            V0.f0 r4 = r1.f23220L
            boolean r0 = r1.f23221M
            goto L53
        L4a:
            r4 = move-exception
            M0.g.a.d(r0, r3, r2)
            throw r4
        L4f:
            V0.f0 r4 = r0.f66725i0
            boolean r0 = r0.f66726j0
        L53:
            if (r0 != 0) goto L56
            return
        L56:
            p447w1.H.o(r5, r4)
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r2, p252m1.Z r3, long r4) {
            r1 = this;
            m1.y0 r3 = r3.z(r4)
            int r4 = r3.f65019a
            int r5 = r3.f65020b
            V0.t$a r0 = new V0.t$a
            r0.<init>(r3, r1)
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r1 = r2.G0(r4, r5, r1, r0)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlockGraphicsLayerModifier(block="
            r0.<init>(r1)
            oi.l<? super V0.M, kotlin.Unit> r2 = r2.f23297L
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // p291o1.G0
    public final boolean w() {
            r0 = this;
            r0 = 0
            return r0
    }
}
