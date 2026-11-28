package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N0 implements C3.C1004w.a, Zf.g, J4.i4.f, W0.i, Dh.e, Dh.g, p468x2.InterfaceC6773q, com.google.android.exoplayer2.util.Predicate, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8195b;

    public /* synthetic */ N0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8194a = r2
            r0.f8195b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r1 = r1.f8195b
            com.apple.android.music.AppleMusicApplication r1 = (com.apple.android.music.AppleMusicApplication) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            kotlin.jvm.internal.l.d(r2)
            r2.getMessage()
            r2 = 0
            r1.f37880b = r2
            r1.d()
            return
    }

    @Override // Zf.g
    public Zf.q apply(java.lang.Object r5) {
            r4 = this;
            J4.u r5 = (J4.C1468u) r5
            java.lang.Object r4 = r4.f8195b
            J4.R1 r4 = (J4.R1) r4
            r4.getClass()
            java.lang.String r0 = "LibraryResult must not be null"
            F3.m.u(r5, r0)
            Zf.v r0 = new Zf.v
            r0.<init>()
            int r1 = r5.f9023a
            r2 = 0
            if (r1 != 0) goto L4a
            V r5 = r5.f9025c
            if (r5 != 0) goto L1d
            goto L4a
        L1d:
            z3.w r5 = (p509z3.C7059w) r5
            z3.y r1 = r5.f86992d
            byte[] r1 = r1.f87179k
            if (r1 != 0) goto L2d
            K4.d$h r4 = J4.C1463t.a(r5, r2)
            r0.l(r4)
            return r0
        L2d:
            J4.b2 r4 = r4.f8243x
            C3.g r4 = r4.f8088m
            Zf.q r4 = r4.c(r1)
            J4.E1 r1 = new J4.E1
            r2 = 0
            r1.<init>(r0, r2, r4)
            Zf.h r2 = Zf.h.INSTANCE
            r0.o(r1, r2)
            J4.F1 r1 = new J4.F1
            r3 = 0
            r1.<init>(r4, r0, r5, r3)
            r4.o(r1, r2)
            return r0
        L4a:
            r0.l(r2)
            return r0
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public java.lang.Object mo3apply(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f8194a
            switch(r0) {
                case 6: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f8195b
            com.apple.android.music.library.LibraryBaseViewModel r2 = (com.apple.android.music.library.LibraryBaseViewModel) r2
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            zh.q r2 = com.apple.android.music.library.LibraryBaseViewModel.b(r2, r3)
            return r2
        L10:
            com.apple.android.music.common.O r3 = (com.apple.android.music.common.O) r3
            java.lang.Object r2 = r2.f8195b
            com.apple.android.music.common.N r2 = (com.apple.android.music.common.N) r2
            r2.getClass()
            r3.h()
            boolean r2 = r3.h()
            if (r2 == 0) goto L2e
            com.apple.android.music.model.CollectionItemView r2 = r3.f40600d
            java.lang.String r0 = "error url"
            com.apple.android.music.model.ArtworkVariantType r1 = r3.f40599c
            r2.setImageUrl(r0, r1)
            r3.dispose()
        L2e:
            return r3
    }

    @Override // p152h.b
    public void c(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r0 = r0.f8195b
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r0 = (com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment) r0
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.u1(r0, r1)
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8195b
            java.util.Set r0 = (java.util.Set) r0
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.f(r0, r1)
            return r0
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r5, p468x2.V r6) {
            r4 = this;
            java.lang.Object r4 = r4.f8195b
            com.apple.android.music.common.activity.PlayerActivity r4 = (com.apple.android.music.common.activity.PlayerActivity) r4
            r4.getClass()
            x2.V$k r0 = r6.f82818a
            r1 = 519(0x207, float:7.27E-43)
            n2.b r1 = r0.g(r1)
            int r2 = r1.f65671b
            r4.f41238U0 = r2
            int r1 = r1.f65673d
            r4.f41239V0 = r1
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r4.f41240W0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.setValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r4.f41241X0
            int r3 = r4.f41239V0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.setValue(r3)
            x2.e r0 = r0.f()
            if (r0 == 0) goto L3e
            android.view.DisplayCutout r0 = r0.f82863a
            int r0 = r0.getSafeInsetTop()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setValue(r0)
        L3e:
            r4.toString()
            p468x2.E.g(r5, r6)
            return r6
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            int r3 = r0.f8194a
            switch(r3) {
                case 2: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r0.f8195b
            z3.G r0 = (p509z3.G) r0
            J4.q2$e r2 = r1.z(r2)
            J4.q2$b r3 = r1.f8081e
            J4.q2 r1 = r1.f8087k
            Zf.o r0 = r3.e(r1, r2, r0)
            return r0
        L16:
            java.lang.Object r0 = r0.f8195b
            z3.w r0 = (p509z3.C7059w) r0
            Uf.l0 r0 = Uf.E.E(r0)
            Zf.q r0 = r1.r(r2, r0)
            return r0
    }

    @Override // W0.i
    public double h(double r5) {
            r4 = this;
            java.lang.Object r4 = r4.f8195b
            W0.p r4 = (W0.p) r4
            double r0 = r4.f24724e
            double r2 = r4.f24723d
            double r0 = r0 * r2
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L1d
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r4.f24720a
            double r0 = r0 / r2
            double r5 = java.lang.Math.pow(r5, r0)
            double r0 = r4.f24722c
            double r5 = r5 - r0
            double r0 = r4.f24721b
            double r5 = r5 / r0
            return r5
        L1d:
            double r5 = r5 / r2
            return r5
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r3) {
            r2 = this;
            z3.F$c r3 = (z3.F.c) r3
            java.lang.Object r2 = r2.f8195b
            J4.m4 r2 = (J4.m4) r2
            long r0 = r2.f8794E
            r3.onMaxSeekToPreviousPositionChanged(r0)
            return
    }
}
