package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/c;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileRoomFragment extends Yb.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f50080c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f50081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zb.f f50082b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileRoomFragment f50083a;

        public a(com.apple.android.music.social.fragments.SocialProfileRoomFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f50083a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
                r12 = this;
                r0 = 2
                r10 = r13
                z0.n r10 = (p506z0.InterfaceC6988n) r10
                java.lang.Number r14 = (java.lang.Number) r14
                int r13 = r14.intValue()
                r13 = r13 & 3
                if (r13 != r0) goto L1a
                boolean r13 = r10.j()
                if (r13 != 0) goto L15
                goto L1a
            L15:
                r10.I()
                goto L165
            L1a:
                int r13 = com.apple.android.music.social.fragments.SocialProfileRoomFragment.f50080c
                com.apple.android.music.social.fragments.SocialProfileRoomFragment r12 = r12.f50083a
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r13 = r12.t1()
                androidx.lifecycle.H r13 = r13.getUiState()
                com.apple.android.music.social.viewmodel.c$d r14 = com.apple.android.music.social.viewmodel.c.d.f50517a
                r1 = 48
                z0.t0 r13 = com.apple.android.music.library3.librarypin.j.f(r13, r14, r10, r1)
                z0.E1 r14 = Rb.n.f17014i
                java.lang.Object r14 = r10.y(r14)
                N8.q r14 = (N8.q) r14
                java.lang.Object r1 = r13.getValue()
                com.apple.android.music.social.viewmodel.c r1 = (com.apple.android.music.social.viewmodel.c) r1
                r2 = -1916302589(0xffffffff8dc78b03, float:-1.2297788E-30)
                r10.P(r2)
                boolean r2 = r10.O(r13)
                boolean r3 = r10.C(r12)
                r2 = r2 | r3
                boolean r3 = r10.C(r14)
                r2 = r2 | r3
                java.lang.Object r3 = r10.A()
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != 0) goto L5a
                if (r3 != r4) goto L63
            L5a:
                com.apple.android.music.social.fragments.s r3 = new com.apple.android.music.social.fragments.s
                r2 = 0
                r3.<init>(r12, r14, r13, r2)
                r10.t(r3)
            L63:
                oi.p r3 = (p308oi.p) r3
                r10.J()
                p506z0.V.g(r1, r3, r10)
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r14 = r12.t1()
                int r14 = r14.titleRes()
                java.lang.String r1 = O1.q.s(r10, r14)
                java.lang.Object r13 = r13.getValue()
                r2 = r13
                com.apple.android.music.social.viewmodel.c r2 = (com.apple.android.music.social.viewmodel.c) r2
                r13 = -1916289579(0xffffffff8dc7bdd5, float:-1.2310022E-30)
                r10.P(r13)
                boolean r13 = r10.C(r12)
                java.lang.Object r14 = r10.A()
                if (r13 != 0) goto L90
                if (r14 != r4) goto L9a
            L90:
                Aa.f r14 = new Aa.f
                r13 = 9
                r14.<init>(r12, r13)
                r10.t(r14)
            L9a:
                r3 = r14
                oi.a r3 = (p308oi.a) r3
                r10.J()
                r13 = -1916286786(0xffffffff8dc7c8be, float:-1.2312649E-30)
                r10.P(r13)
                boolean r13 = r10.C(r12)
                java.lang.Object r14 = r10.A()
                if (r13 != 0) goto Lb2
                if (r14 != r4) goto Lbb
            Lb2:
                Sb.k0 r14 = new Sb.k0
                r13 = 5
                r14.<init>(r12, r13)
                r10.t(r14)
            Lbb:
                oi.l r14 = (p308oi.l) r14
                r10.J()
                r13 = -1916284508(0xffffffff8dc7d1a4, float:-1.2314791E-30)
                r10.P(r13)
                boolean r13 = r10.C(r12)
                java.lang.Object r5 = r10.A()
                if (r13 != 0) goto Ld2
                if (r5 != r4) goto Lda
            Ld2:
                com.apple.android.music.social.fragments.r r5 = new com.apple.android.music.social.fragments.r
                r5.<init>(r12)
                r10.t(r5)
            Lda:
                oi.p r5 = (p308oi.p) r5
                r10.J()
                r13 = -1916280213(0xffffffff8dc7e26b, float:-1.231883E-30)
                r10.P(r13)
                boolean r13 = r10.C(r12)
                java.lang.Object r6 = r10.A()
                if (r13 != 0) goto Lf1
                if (r6 != r4) goto Lfb
            Lf1:
                R4.i r6 = new R4.i
                r13 = 8
                r6.<init>(r12, r13)
                r10.t(r6)
            Lfb:
                oi.l r6 = (p308oi.l) r6
                r10.J()
                r13 = -1916277455(0xffffffff8dc7ed31, float:-1.2321424E-30)
                r10.P(r13)
                boolean r13 = r10.C(r12)
                java.lang.Object r7 = r10.A()
                if (r13 != 0) goto L112
                if (r7 != r4) goto L11b
            L112:
                Aa.j r7 = new Aa.j
                r13 = 1
                r7.<init>(r12, r13)
                r10.t(r7)
            L11b:
                oi.q r7 = (p308oi.q) r7
                r10.J()
                r13 = -1916267612(0xffffffff8dc813a4, float:-1.233068E-30)
                r10.P(r13)
                boolean r13 = r10.C(r12)
                java.lang.Object r8 = r10.A()
                if (r13 != 0) goto L132
                if (r8 != r4) goto L13a
            L132:
                Aa.k r8 = new Aa.k
                r8.<init>(r12, r0)
                r10.t(r8)
            L13a:
                oi.p r8 = (p308oi.p) r8
                r10.J()
                r13 = -1916263465(0xffffffff8dc823d7, float:-1.233458E-30)
                r10.P(r13)
                boolean r13 = r10.C(r12)
                java.lang.Object r0 = r10.A()
                if (r13 != 0) goto L151
                if (r0 != r4) goto L15a
            L151:
                Ba.K r0 = new Ba.K
                r13 = 6
                r0.<init>(r12, r13)
                r10.t(r0)
            L15a:
                r9 = r0
                oi.a r9 = (p308oi.a) r9
                r10.J()
                r11 = 0
                r4 = r14
                p057cb.Y0.e(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            L165:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileRoomFragment f50084a;

        public b(com.apple.android.music.social.fragments.SocialProfileRoomFragment r1) {
                r0 = this;
                r0.f50084a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialProfileRoomFragment r0 = r0.f50084a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileRoomFragment.b f50085a;

        public c(com.apple.android.music.social.fragments.SocialProfileRoomFragment.b r1) {
                r0 = this;
                r0.f50085a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialProfileRoomFragment$b r0 = r0.f50085a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50086a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f50086a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f50086a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50087a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f50087a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f50087a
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

    public SocialProfileRoomFragment() {
            r5 = this;
            r5.<init>()
            Aa.e r0 = new Aa.e
            r1 = 9
            r0.<init>(r5, r1)
            com.apple.android.music.social.fragments.SocialProfileRoomFragment$b r1 = new com.apple.android.music.social.fragments.SocialProfileRoomFragment$b
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.social.fragments.SocialProfileRoomFragment$c r3 = new com.apple.android.music.social.fragments.SocialProfileRoomFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel> r3 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.social.fragments.SocialProfileRoomFragment$d r3 = new com.apple.android.music.social.fragments.SocialProfileRoomFragment$d
            r3.<init>(r1)
            com.apple.android.music.social.fragments.SocialProfileRoomFragment$e r4 = new com.apple.android.music.social.fragments.SocialProfileRoomFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f50081a = r0
            Zb.f r0 = new Zb.f
            r0.<init>()
            r5.f50082b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = 1954772905(0x748377a9, float:8.332738E31)
            r3.P(r4)
            z0.E1 r4 = Rb.n.f17013h
            Zb.f r0 = r2.f50082b
            z0.P0 r4 = r4.b(r0)
            com.apple.android.music.social.fragments.SocialProfileRoomFragment$a r0 = new com.apple.android.music.social.fragments.SocialProfileRoomFragment$a
            r0.<init>(r2)
            r2 = 1345194729(0x502e0ae9, float:1.1679802E10)
            r1 = 1
            H0.h r2 = H0.i.c(r2, r1, r0, r3)
            r0 = 56
            p506z0.F.a(r4, r2, r3, r0)
            r3.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            Zb.f r0 = r0.f50082b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Profile"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Profile"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r4 = r3.t1()
            android.os.Bundle r0 = r3.getArguments()
            r1 = 0
            if (r0 == 0) goto L15
            java.lang.String r2 = "KEY_SOCIAL_PROFILE_MODULE_TYPE"
            java.lang.String r0 = r0.getString(r2)
            goto L16
        L15:
            r0 = r1
        L16:
            android.os.Bundle r3 = r3.getArguments()
            if (r3 == 0) goto L22
            java.lang.String r1 = "key_profile_id"
            java.lang.String r1 = r3.getString(r1)
        L22:
            r4.init(r0, r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            androidx.fragment.app.t r2 = r1.getActivity()
            if (r2 == 0) goto L18
            android.view.Window r2 = r2.getWindow()
            if (r2 == 0) goto L18
            r3 = 0
            p468x2.T.a(r2, r3)
        L18:
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r1 = r1.t1()
            r1.load()
            return
    }

    public final com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f50081a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0 = (com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel) r0
            return r0
    }
}
