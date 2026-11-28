package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements J4.C1391e1.c, C3.C1004w.a, J4.BinderC1495z1.a, W0.i, Dh.g, com.airbnb.epoxy.b0, com.google.android.exoplayer2.util.Predicate, com.apple.android.music.settings.fragment.p.a, Pg.a.InterfaceC0161a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8282a;

    public /* synthetic */ U(java.lang.Object r1) {
            r0 = this;
            r0.f8282a = r1
            r0.<init>()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r0 = r0.f8282a
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            r0.getClass()
            int r0 = p522zh.c.f87519a
            Ih.f r0 = Ih.f.f7702b
            return r0
    }

    @Override // com.apple.android.music.settings.fragment.p.a
    public void b(android.view.View r2, boolean r3) {
            r1 = this;
            if (r3 == 0) goto L39
            boolean r3 = p202ja.L0.f()
            if (r3 == 0) goto L1a
            android.content.Context r1 = r2.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 2131361932(0x7f0a008c, float:1.834363E38)
            r3 = 0
            r0 = 6
            M9.p.d(r1, r2, r3, r0)
            return
        L1a:
            java.lang.Object r1 = r1.f8282a
            com.apple.android.music.storeapi.model.BagConfig r1 = (com.apple.android.music.storeapi.model.BagConfig) r1
            if (r1 == 0) goto L23
            r1.isExplicitOffCountryFlag()
        L23:
            r3 = 1
            if (r1 == 0) goto L2f
            boolean r1 = r1.isExplicitOffCountryFlag()
            if (r1 != r3) goto L2f
            p202ja.U.d(r3)
        L2f:
            p202ja.L0.g(r3)
            android.content.Context r1 = r2.getContext()
            com.apple.android.music.utils.C4153i.A(r1, r3)
        L39:
            return
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b r3) {
            r2 = this;
            java.lang.Object r2 = r2.f8282a
            sg.c r2 = (p385sg.c) r2
            r2.getClass()
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            java.lang.Object r3 = r3.get()
            sg.a r3 = (p385sg.a) r3
            java.util.concurrent.atomic.AtomicReference<sg.a> r2 = r2.f75693b
            r2.set(r3)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8282a
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.f0(r0, r2)
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8282a
            com.apple.android.music.playback.player.PlayerTrackSelector r0 = (com.apple.android.music.playback.player.PlayerTrackSelector) r0
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.g(r0, r1)
            return r0
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r13) {
            r12 = this;
            boolean r0 = r13.k()
            if (r0 != 0) goto L7
            return
        L7:
            Uf.l0 r0 = r13.f8516u
            Uf.l0 r1 = r13.f8517v
            java.lang.Object r12 = r12.f8282a
            android.os.Bundle r12 = (android.os.Bundle) r12
            r13.f8496I = r12
            Uf.E<J4.f> r2 = r13.f8515t
            Uf.E<J4.f> r3 = r13.f8514s
            J4.s4 r4 = r13.w
            z3.F$a r5 = r13.f8520z
            Uf.l0 r6 = J4.C1391e1.L0(r2, r3, r4, r5, r12)
            r13.f8516u = r6
            Uf.E<J4.f> r7 = r13.f8514s
            android.os.Bundle r8 = r13.f8496I
            J4.s4 r9 = r13.w
            z3.F$a r10 = r13.f8520z
            int r11 = r13.x0()
            Uf.l0 r2 = J4.C1391e1.K0(r6, r7, r8, r9, r10, r11)
            r13.f8517v = r2
            Uf.l0 r2 = r13.f8516u
            boolean r0 = r2.equals(r0)
            Uf.l0 r2 = r13.f8517v
            r2.equals(r1)
            J4.B r1 = r13.t0()
            r1.getClass()
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Handler r3 = r1.f7998e
            android.os.Looper r3 = r3.getLooper()
            if (r2 != r3) goto L51
            r2 = 1
            goto L52
        L51:
            r2 = 0
        L52:
            F3.m.y(r2)
            J4.B r13 = r13.t0()
            J4.B$a r1 = r1.f7997d
            r1.u(r13, r12)
            if (r0 != 0) goto L63
            r1.j()
        L63:
            return
    }

    @Override // W0.i
    public double h(double r5) {
            r4 = this;
            java.lang.Object r4 = r4.f8282a
            W0.p r4 = (W0.p) r4
            double r0 = r4.f24721b
            double r2 = r4.f24724e
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 < 0) goto L1a
            double r0 = r0 * r5
            double r5 = r4.f24722c
            double r0 = r0 + r5
            double r5 = r4.f24720a
            double r5 = java.lang.Math.pow(r0, r5)
            double r0 = r4.f24725f
            double r5 = r5 + r0
            return r5
        L1a:
            double r0 = r4.f24723d
            double r0 = r0 * r5
            double r4 = r4.f24726g
            double r0 = r0 + r4
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r3) {
            r2 = this;
            z3.F$c r3 = (z3.F.c) r3
            java.lang.Object r2 = r2.f8282a
            J4.m4 r2 = (J4.m4) r2
            long r0 = r2.f8792C
            r3.onSeekBackIncrementChanged(r0)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.k0 r1 = (com.apple.android.music.C3613k0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8282a
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r0
            com.apple.android.music.library2.LibraryMainContentEpoxyController.i(r0, r1, r2, r3)
            return
    }
}
