package com.apple.android.music.profiles2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/profiles2/ArtistInfoFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistInfoFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f47881b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f47882a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistInfoFragment$PageContent$1$1", f = "ArtistInfoFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistInfoFragment f47883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p242la.C5319a f47884b;

        public a(com.apple.android.music.profiles2.ArtistInfoFragment r1, p242la.C5319a r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles2.ArtistInfoFragment.a> r3) {
                r0 = this;
                r0.f47883a = r1
                r0.f47884b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.profiles2.ArtistInfoFragment$a r2 = new com.apple.android.music.profiles2.ArtistInfoFragment$a
                com.apple.android.music.profiles2.ArtistInfoFragment r0 = r1.f47883a
                la.a r1 = r1.f47884b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles2.ArtistInfoFragment$a r0 = (com.apple.android.music.profiles2.ArtistInfoFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.profiles2.ArtistInfoFragment.f47881b
                com.apple.android.music.profiles2.ArtistInfoFragment r2 = r1.f47883a
                com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r2.getFloatingElementsViewModel()
                la.a r1 = r1.f47884b
                r2.propagate(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p242la.U0 f47885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p242la.C5319a f47886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistInfoFragment f47887c;

        public b(p242la.U0 r1, p242la.C5319a r2, com.apple.android.music.profiles2.ArtistInfoFragment r3) {
                r0 = this;
                r0.<init>()
                r0.f47885a = r1
                r0.f47886b = r2
                r0.f47887c = r3
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                r5 = r8
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r5.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L6a
            L19:
                r8 = 1487125568(0x58a3bc40, float:1.4402314E15)
                r5.P(r8)
                com.apple.android.music.profiles2.ArtistInfoFragment r8 = r7.f47887c
                boolean r9 = r5.C(r8)
                java.lang.Object r0 = r5.A()
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r9 != 0) goto L2f
                if (r0 != r1) goto L38
            L2f:
                Ck.d0 r0 = new Ck.d0
                r9 = 7
                r0.<init>(r8, r9)
                r5.t(r0)
            L38:
                r3 = r0
                oi.a r3 = (p308oi.a) r3
                r5.J()
                r9 = 1487128396(0x58a3c74c, float:1.440611E15)
                r5.P(r9)
                boolean r9 = r5.C(r8)
                java.lang.Object r0 = r5.A()
                if (r9 != 0) goto L50
                if (r0 != r1) goto L5a
            L50:
                Ck.e0 r0 = new Ck.e0
                r9 = 11
                r0.<init>(r8, r9)
                r5.t(r0)
            L5a:
                r4 = r0
                oi.a r4 = (p308oi.a) r4
                r5.J()
                la.U0 r0 = r7.f47885a
                r6 = 384(0x180, float:5.38E-43)
                la.a r1 = r7.f47886b
                r2 = 1
                p242la.C5360n1.d(r0, r1, r2, r3, r4, r5, r6)
            L6a:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public ArtistInfoFragment() {
            r2 = this;
            r2.<init>()
            Sa.s r0 = new Sa.s
            r1 = 7
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f47882a = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r9 = 1397853785(0x53518e59, float:9.0003636E11)
            r8.P(r9)
            ai.t r9 = r7.f47882a
            java.lang.Object r9 = r9.getValue()
            r0 = r9
            la.U0 r0 = (p242la.U0) r0
            if (r0 != 0) goto L15
            r8.J()
            return
        L15:
            float r9 = p242la.C5360n1.f64087a
            r9 = -972242802(0xffffffffc60cc08e, float:-9008.139)
            r8.P(r9)
            z0.E1 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r9 = r8.y(r9)
            android.content.Context r9 = (android.content.Context) r9
            r1 = 1783909610(0x6a544cea, float:6.4163873E25)
            r8.P(r1)
            boolean r1 = r8.O(r0)
            java.lang.Object r2 = r8.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            r4 = 0
            if (r1 != 0) goto L3a
            if (r2 != r3) goto L66
        L3a:
            int r1 = p242la.C5319a.f63843k
            com.apple.android.music.utils.F r1 = com.apple.android.music.utils.F.f51085a
            r1.getClass()
            java.lang.String r1 = r0.f63763y
            if (r1 != 0) goto L46
            goto L58
        L46:
            java.lang.String r2 = "#"
            boolean r5 = Gj.w.E(r1, r2, r4)
            if (r5 == 0) goto L4f
            goto L53
        L4f:
            java.lang.String r1 = r2.concat(r1)
        L53:
            int r1 = android.graphics.Color.parseColor(r1)     // Catch: java.lang.IllegalArgumentException -> L58
            goto L59
        L58:
            r1 = -1
        L59:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = r0.f63762x
            la.a r2 = p242la.C5319a.C0757a.a(r9, r2, r1)
            r8.t(r2)
        L66:
            r1 = r2
            la.a r1 = (p242la.C5319a) r1
            r8.J()
            r8.J()
            boolean r9 = Rb.I.a(r8)
            r2 = 1914585752(0x721e4298, float:3.134665E30)
            r8.P(r2)
            boolean r2 = r8.C(r7)
            boolean r5 = r8.C(r1)
            r2 = r2 | r5
            java.lang.Object r5 = r8.A()
            if (r2 != 0) goto L8a
            if (r5 != r3) goto L93
        L8a:
            com.apple.android.music.profiles2.ArtistInfoFragment$a r5 = new com.apple.android.music.profiles2.ArtistInfoFragment$a
            r2 = 0
            r5.<init>(r7, r1, r2)
            r8.t(r5)
        L93:
            oi.p r5 = (p308oi.p) r5
            r8.J()
            p506z0.V.g(r1, r5, r8)
            if (r9 == 0) goto Le1
            r9 = -777269037(0xffffffffd1abd0d3, float:-9.224286E10)
            r8.P(r9)
            r9 = 1914595617(0x721e6921, float:3.1376464E30)
            r8.P(r9)
            boolean r9 = r8.C(r7)
            java.lang.Object r2 = r8.A()
            if (r9 != 0) goto Lb5
            if (r2 != r3) goto Lbf
        Lb5:
            N5.B r2 = new N5.B
            r9 = 13
            r2.<init>(r7, r9)
            r8.t(r2)
        Lbf:
            oi.a r2 = (p308oi.a) r2
            r8.J()
            S1.H r9 = new S1.H
            r3 = 3
            r9.<init>(r3, r4, r4)
            com.apple.android.music.profiles2.ArtistInfoFragment$b r3 = new com.apple.android.music.profiles2.ArtistInfoFragment$b
            r3.<init>(r0, r1, r7)
            r7 = 1173670155(0x45f4c90b, float:7833.1304)
            r0 = 1
            H0.h r7 = H0.i.c(r7, r0, r3, r8)
            r0 = 432(0x1b0, float:6.05E-43)
            S1.C2115j.a(r2, r9, r7, r8, r0)
            r8.J()
            r5 = r8
            goto L132
        Le1:
            r9 = -776546365(0xffffffffd1b6d7c3, float:-9.816299E10)
            r8.P(r9)
            r9 = 1914617761(0x721ebfa1, float:3.144339E30)
            r8.P(r9)
            boolean r9 = r8.C(r7)
            java.lang.Object r2 = r8.A()
            if (r9 != 0) goto Lf9
            if (r2 != r3) goto L102
        Lf9:
            Sa.t r2 = new Sa.t
            r9 = 6
            r2.<init>(r7, r9)
            r8.t(r2)
        L102:
            oi.a r2 = (p308oi.a) r2
            r8.J()
            r9 = 1914620461(0x721eca2d, float:3.145155E30)
            r8.P(r9)
            boolean r9 = r8.C(r7)
            java.lang.Object r4 = r8.A()
            if (r9 != 0) goto L119
            if (r4 != r3) goto L122
        L119:
            O.l r4 = new O.l
            r9 = 7
            r4.<init>(r7, r9)
            r8.t(r4)
        L122:
            oi.a r4 = (p308oi.a) r4
            r8.J()
            r6 = 384(0x180, float:5.38E-43)
            r3 = r2
            r2 = 0
            r5 = r8
            p242la.C5360n1.d(r0, r1, r2, r3, r4, r5, r6)
            r5.J()
        L132:
            r5.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            ai.t r0 = r0.f47882a
            java.lang.Object r0 = r0.getValue()
            la.U0 r0 = (p242la.U0) r0
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.f63752a
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "ArtistBiography"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            boolean r2 = r1.isTablet()
            if (r2 == 0) goto L1d
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r1.getFloatingElementsViewModel()
            r3 = 0
            r2.setTopGradientVisible(r3)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.getFloatingElementsViewModel()
            r1.setBottomGradientVisible(r3)
        L1d:
            return
    }
}
