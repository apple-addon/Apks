package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/profiles/CuratorLabelFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/profiles/W;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CuratorLabelFragment extends Yb.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f47557c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f47558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.profiles.n0 f47559b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.CuratorLabelFragment f47560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f47561b;

        public a(com.apple.android.music.profiles.CuratorLabelFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f47560a = r1
                r0.f47561b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
                r20 = this;
                r0 = r20
                r1 = 5
                r2 = 6
                r3 = 2
                r9 = r21
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                r4 = r22
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r5 = 3
                r4 = r4 & r5
                if (r4 != r3) goto L21
                boolean r4 = r9.j()
                if (r4 != 0) goto L1c
                goto L21
            L1c:
                r9.I()
                goto L1bb
            L21:
                r4 = 0
                U.L r5 = U.O.a(r4, r9, r5)
                int r4 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
                z0.t0 r11 = r0.f47561b
                java.lang.Object r4 = r11.getValue()
                com.apple.android.music.profiles.W r4 = (com.apple.android.music.profiles.W) r4
                boolean r6 = r4 instanceof com.apple.android.music.profiles.W.d
                r7 = 0
                if (r6 == 0) goto L38
                com.apple.android.music.profiles.W$d r4 = (com.apple.android.music.profiles.W.d) r4
                goto L39
            L38:
                r4 = r7
            L39:
                r6 = 632059541(0x25ac7695, float:2.9917598E-16)
                r9.P(r6)
                z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
                com.apple.android.music.profiles.CuratorLabelFragment r0 = r0.f47560a
                if (r4 != 0) goto L46
                goto Lb2
            L46:
                com.apple.android.music.profiles.d0 r6 = r4.f47682c
                boolean r8 = r6.f47717f
                java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
                r10 = 440502824(0x1a418a28, float:4.0023066E-23)
                r9.P(r10)
                boolean r10 = r9.C(r0)
                boolean r13 = r9.C(r4)
                r10 = r10 | r13
                java.lang.Object r13 = r9.A()
                if (r10 != 0) goto L65
                if (r13 != r12) goto L6d
            L65:
                com.apple.android.music.profiles.C r13 = new com.apple.android.music.profiles.C
                r13.<init>(r0, r4, r7)
                r9.t(r13)
            L6d:
                oi.p r13 = (p308oi.p) r13
                r9.J()
                p506z0.V.g(r8, r13, r9)
                r7 = 632079956(0x25acc654, float:2.9971636E-16)
                r9.P(r7)
                boolean r6 = r6.f47717f
                if (r6 == 0) goto Lad
                Ba.j0 r6 = Ba.j0.f1143a
                r7 = 440529589(0x1a41f2b5, float:4.0107522E-23)
                r9.P(r7)
                boolean r7 = r9.C(r0)
                boolean r8 = r9.C(r4)
                r7 = r7 | r8
                java.lang.Object r8 = r9.A()
                if (r7 != 0) goto L98
                if (r8 != r12) goto La0
            L98:
                I.T r8 = new I.T
                r8.<init>(r0, r3, r4)
                r9.t(r8)
            La0:
                oi.l r8 = (p308oi.l) r8
                r9.J()
                r7 = 1
                r10 = 25008(0x61b0, float:3.5044E-41)
                r4 = r6
                r6 = 0
                r4.e(r5, r6, r7, r8, r9, r10)
            Lad:
                r9.J()
                kotlin.Unit r3 = kotlin.Unit.f62964a
            Lb2:
                r9.J()
                r3 = 632112190(0x25ad443e, float:3.005696E-16)
                r9.P(r3)
                boolean r3 = r9.C(r0)
                java.lang.Object r4 = r9.A()
                if (r3 != 0) goto Lc7
                if (r4 != r12) goto Lcf
            Lc7:
                com.apple.android.music.profiles.A r4 = new com.apple.android.music.profiles.A
                r4.<init>(r0)
                r9.t(r4)
            Lcf:
                r14 = r4
                oi.p r14 = (p308oi.p) r14
                r9.J()
                r3 = 632116410(0x25ad54ba, float:3.006813E-16)
                r9.P(r3)
                boolean r3 = r9.C(r0)
                java.lang.Object r4 = r9.A()
                if (r3 != 0) goto Le7
                if (r4 != r12) goto Lef
            Le7:
                com.apple.android.music.profiles.B r4 = new com.apple.android.music.profiles.B
                r4.<init>(r0)
                r9.t(r4)
            Lef:
                r15 = r4
                oi.q r15 = (p308oi.q) r15
                r9.J()
                r3 = 632126423(0x25ad7bd7, float:3.0094633E-16)
                r9.P(r3)
                boolean r3 = r9.C(r0)
                java.lang.Object r4 = r9.A()
                if (r3 != 0) goto L107
                if (r4 != r12) goto L110
            L107:
                a7.b r4 = new a7.b
                r3 = 1
                r4.<init>(r0, r3)
                r9.t(r4)
            L110:
                r16 = r4
                oi.p r16 = (p308oi.p) r16
                r9.J()
                r3 = 632131450(0x25ad8f7a, float:3.010794E-16)
                r9.P(r3)
                boolean r3 = r9.C(r0)
                java.lang.Object r4 = r9.A()
                if (r3 != 0) goto L129
                if (r4 != r12) goto L131
            L129:
                Ck.l0 r4 = new Ck.l0
                r4.<init>(r0, r2)
                r9.t(r4)
            L131:
                r17 = r4
                oi.l r17 = (p308oi.l) r17
                r9.J()
                r3 = 632136052(0x25ada174, float:3.012012E-16)
                r9.P(r3)
                boolean r3 = r9.C(r0)
                java.lang.Object r4 = r9.A()
                if (r3 != 0) goto L14a
                if (r4 != r12) goto L152
            L14a:
                N5.Q r4 = new N5.Q
                r4.<init>(r0, r1)
                r9.t(r4)
            L152:
                r18 = r4
                oi.a r18 = (p308oi.a) r18
                r9.J()
                r3 = 632139045(0x25adad25, float:3.0128043E-16)
                r9.P(r3)
                boolean r3 = r9.C(r0)
                java.lang.Object r4 = r9.A()
                if (r3 != 0) goto L16b
                if (r4 != r12) goto L173
            L16b:
                N5.S r4 = new N5.S
                r4.<init>(r0, r1)
                r9.t(r4)
            L173:
                r19 = r4
                oi.a r19 = (p308oi.a) r19
                r9.J()
                com.apple.android.music.profiles.D r13 = new com.apple.android.music.profiles.D
                r13.<init>(r14, r15, r16, r17, r18, r19)
                java.lang.Object r1 = r11.getValue()
                r4 = r1
                com.apple.android.music.profiles.W r4 = (com.apple.android.music.profiles.W) r4
                com.apple.android.music.profiles.GenericProfileViewModel r1 = r0.t1()
                java.lang.String r1 = r1.getId()
                Zb.g r7 = r0.getMixedContentLockupFactory()
                r3 = 632154107(0x25ade7fb, float:3.0167912E-16)
                r9.P(r3)
                boolean r3 = r9.C(r0)
                java.lang.Object r6 = r9.A()
                if (r3 != 0) goto L1a4
                if (r6 != r12) goto L1ac
            L1a4:
                N5.T r6 = new N5.T
                r6.<init>(r0, r2)
                r9.t(r6)
            L1ac:
                r10 = r6
                oi.a r10 = (p308oi.a) r10
                r9.J()
                r11 = r9
                r9 = 0
                r12 = 0
                r8 = r5
                r6 = r13
                r5 = r1
                com.apple.android.music.profiles.S.b(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            L1bb:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.CuratorLabelFragment f47562a;

        public b(com.apple.android.music.profiles.CuratorLabelFragment r1) {
                r0 = this;
                r0.f47562a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.profiles.CuratorLabelFragment r0 = r0.f47562a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.CuratorLabelFragment.b f47563a;

        public c(com.apple.android.music.profiles.CuratorLabelFragment.b r1) {
                r0 = this;
                r0.f47563a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.profiles.CuratorLabelFragment$b r0 = r0.f47563a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f47564a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f47564a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f47564a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f47565a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f47565a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f47565a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    public CuratorLabelFragment() {
            r5 = this;
            r5.<init>()
            b7.a r0 = new b7.a
            r1 = 3
            r0.<init>(r5, r1)
            com.apple.android.music.profiles.CuratorLabelFragment$b r1 = new com.apple.android.music.profiles.CuratorLabelFragment$b
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.profiles.CuratorLabelFragment$c r3 = new com.apple.android.music.profiles.CuratorLabelFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.profiles.GenericProfileViewModel> r3 = com.apple.android.music.profiles.GenericProfileViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.profiles.CuratorLabelFragment$d r3 = new com.apple.android.music.profiles.CuratorLabelFragment$d
            r3.<init>(r1)
            com.apple.android.music.profiles.CuratorLabelFragment$e r4 = new com.apple.android.music.profiles.CuratorLabelFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f47558a = r0
            com.apple.android.music.profiles.n0 r0 = new com.apple.android.music.profiles.n0
            r0.<init>()
            r5.f47559b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = 1416379861(0x546c3dd5, float:4.0585986E12)
            r3.P(r4)
            com.apple.android.music.profiles.GenericProfileViewModel r4 = r2.t1()
            Qj.x0 r4 = r4.getUiStateFlow()
            z0.t0 r4 = p333q3.b.c(r4, r3)
            z0.E1 r0 = Rb.n.f17013h
            com.apple.android.music.profiles.n0 r1 = r2.f47559b
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.profiles.CuratorLabelFragment$a r1 = new com.apple.android.music.profiles.CuratorLabelFragment$a
            r1.<init>(r2, r4)
            r2 = -1043259115(0xffffffffc1d12115, float:-26.141153)
            r4 = 1
            H0.h r2 = H0.i.c(r2, r4, r1, r3)
            r4 = 56
            p506z0.F.a(r0, r2, r3, r4)
            r3.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            com.apple.android.music.profiles.n0 r0 = r0.f47559b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r0.t1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getId()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r3 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r3.t1()
            java.lang.Integer r0 = r0.getType()
            if (r0 != 0) goto Lb
            goto L16
        Lb:
            int r1 = r0.intValue()
            r2 = 45
            if (r1 != r2) goto L16
            java.lang.String r3 = "RecordLabel"
            return r3
        L16:
            if (r0 != 0) goto L19
            goto L22
        L19:
            int r1 = r0.intValue()
            r2 = 11
            if (r1 != r2) goto L22
            goto L2d
        L22:
            if (r0 != 0) goto L25
            goto L30
        L25:
            int r0 = r0.intValue()
            r1 = 12
            if (r0 != r1) goto L30
        L2d:
            java.lang.String r3 = "Brand"
            return r3
        L30:
            I.Q r0 = new I.Q
            r1 = 5
            r0.<init>(r3, r1)
            C3.C0984b.i(r3, r0)
            r3 = 0
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r0.t1()
            java.lang.String r0 = r0.getUrl()
            if (r0 != 0) goto Lc
            java.lang.String r0 = ""
        Lc:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r1 = this;
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto Lf
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            r0 = 1
            if (r1 != r0) goto Lf
            r1 = 0
            return r1
        Lf:
            r1 = 2131689496(0x7f0f0018, float:1.900801E38)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r1.t1()
            android.os.Bundle r0 = r1.getArguments()
            r2.setArguments(r0)
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r1.t1()
            r1.reload()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final boolean onOptionsItemSelected(android.view.MenuItem r4) {
            r3 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.getItemId()
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            if (r0 != r1) goto L2e
            com.apple.android.music.profiles.GenericProfileViewModel r4 = r3.t1()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getData()
            if (r4 == 0) goto L2c
            com.apple.android.music.common.t0 r0 = r3.getViewController()
            android.view.View r3 = r3.requireView()
            java.lang.String r1 = "requireView(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            r1 = 0
            r2 = 0
            boolean r3 = r0.q(r4, r3, r1, r2)
            return r3
        L2c:
            r3 = 1
            return r3
        L2e:
            boolean r3 = super.onOptionsItemSelected(r4)
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r1.t1()
            java.lang.String r2 = r2.getPlayActivityFeatureName()
            r1.pushPlayActivityFeatureName(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r0.t1()
            r0.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r1.t1()
            r1.updatePageResponse()
            return
    }

    public final com.apple.android.music.profiles.GenericProfileViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f47558a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.profiles.GenericProfileViewModel r0 = (com.apple.android.music.profiles.GenericProfileViewModel) r0
            return r0
    }
}
