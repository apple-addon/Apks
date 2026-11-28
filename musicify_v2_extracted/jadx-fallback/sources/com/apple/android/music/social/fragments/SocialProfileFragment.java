package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileFragment;", "LYb/i;", "<init>", "()V", "Lab/g;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileFragment extends Yb.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f50066g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nj.J0 f50067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f50068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f50069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f50070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f50071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zb.f f50072f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFragment f50073a;

        public a(com.apple.android.music.social.fragments.SocialProfileFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f50073a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
                r15 = this;
                r0 = 4
                r1 = 3
                r13 = r16
                z0.n r13 = (p506z0.InterfaceC6988n) r13
                r2 = r17
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r2 = r2 & r1
                r3 = 2
                if (r2 != r3) goto L1e
                boolean r2 = r13.j()
                if (r2 != 0) goto L19
                goto L1e
            L19:
                r13.I()
                goto L1c3
            L1e:
                int r2 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
                com.apple.android.music.social.fragments.SocialProfileFragment r15 = r15.f50073a
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r15.t1()
                androidx.lifecycle.H r2 = r2.getSectionsState()
                ab.g$b r3 = ab.g.b.f28962a
                r4 = 48
                z0.t0 r2 = com.apple.android.music.library3.librarypin.j.f(r2, r3, r13, r4)
                z0.E1 r3 = Rb.n.f17014i
                java.lang.Object r3 = r13.y(r3)
                N8.q r3 = (N8.q) r3
                java.lang.Object r4 = r2.getValue()
                ab.g r4 = (p013ab.g) r4
                r5 = -2034881020(0xffffffff86b62e04, float:-6.8528405E-35)
                r13.P(r5)
                boolean r5 = r13.O(r2)
                boolean r6 = r13.C(r15)
                r5 = r5 | r6
                boolean r6 = r13.C(r3)
                r5 = r5 | r6
                java.lang.Object r6 = r13.A()
                z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
                if (r5 != 0) goto L5e
                if (r6 != r7) goto L67
            L5e:
                com.apple.android.music.social.fragments.q r6 = new com.apple.android.music.social.fragments.q
                r5 = 0
                r6.<init>(r15, r3, r2, r5)
                r13.t(r6)
            L67:
                oi.p r6 = (p308oi.p) r6
                r13.J()
                p506z0.V.g(r4, r6, r13)
                java.lang.Object r2 = r2.getValue()
                ab.g r2 = (p013ab.g) r2
                r3 = -2034872856(0xffffffff86b64de8, float:-6.8575264E-35)
                r13.P(r3)
                boolean r3 = r13.C(r15)
                java.lang.Object r4 = r13.A()
                if (r3 != 0) goto L87
                if (r4 != r7) goto L91
            L87:
                F7.l r4 = new F7.l
                r3 = 10
                r4.<init>(r15, r3)
                r13.t(r4)
            L91:
                r3 = r4
                oi.a r3 = (p308oi.a) r3
                r13.J()
                r4 = -2034870689(0xffffffff86b6565f, float:-6.85877E-35)
                r13.P(r4)
                boolean r4 = r13.C(r15)
                java.lang.Object r5 = r13.A()
                if (r4 != 0) goto La9
                if (r5 != r7) goto Lb3
            La9:
                F7.m r5 = new F7.m
                r4 = 9
                r5.<init>(r15, r4)
                r13.t(r5)
            Lb3:
                r4 = r5
                oi.a r4 = (p308oi.a) r4
                r13.J()
                r5 = -2034868741(0xffffffff86b65dfb, float:-6.8598883E-35)
                r13.P(r5)
                boolean r5 = r13.C(r15)
                java.lang.Object r6 = r13.A()
                if (r5 != 0) goto Lcb
                if (r6 != r7) goto Ld4
            Lcb:
                F7.n r6 = new F7.n
                r5 = 6
                r6.<init>(r15, r5)
                r13.t(r6)
            Ld4:
                r5 = r6
                oi.a r5 = (p308oi.a) r5
                r13.J()
                r6 = -2034866654(0xffffffff86b66622, float:-6.861086E-35)
                r13.P(r6)
                boolean r6 = r13.C(r15)
                java.lang.Object r8 = r13.A()
                if (r6 != 0) goto Lec
                if (r8 != r7) goto Lf4
            Lec:
                F7.o r8 = new F7.o
                r8.<init>(r15, r1)
                r13.t(r8)
            Lf4:
                r6 = r8
                oi.a r6 = (p308oi.a) r6
                r13.J()
                r1 = -2034864589(0xffffffff86b66e33, float:-6.8622714E-35)
                r13.P(r1)
                boolean r1 = r13.C(r15)
                java.lang.Object r8 = r13.A()
                if (r1 != 0) goto L10c
                if (r8 != r7) goto L114
            L10c:
                Sa.J r8 = new Sa.J
                r8.<init>(r15, r0)
                r13.t(r8)
            L114:
                oi.l r8 = (p308oi.l) r8
                r13.J()
                r1 = -2034861834(0xffffffff86b678f6, float:-6.8638527E-35)
                r13.P(r1)
                boolean r1 = r13.C(r15)
                java.lang.Object r9 = r13.A()
                if (r1 != 0) goto L12b
                if (r9 != r7) goto L134
            L12b:
                com.apple.android.music.social.fragments.p r9 = new com.apple.android.music.social.fragments.p
                r1 = 0
                r9.<init>(r15, r1)
                r13.t(r9)
            L134:
                oi.q r9 = (p308oi.q) r9
                r13.J()
                r1 = -2034852087(0xffffffff86b69f09, float:-6.869447E-35)
                r13.P(r1)
                boolean r1 = r13.C(r15)
                java.lang.Object r10 = r13.A()
                if (r1 != 0) goto L14b
                if (r10 != r7) goto L154
            L14b:
                F7.s r10 = new F7.s
                r1 = 1
                r10.<init>(r15, r1)
                r13.t(r10)
            L154:
                oi.p r10 = (p308oi.p) r10
                r13.J()
                r1 = -2034847837(0xffffffff86b6afa3, float:-6.8718866E-35)
                r13.P(r1)
                boolean r1 = r13.C(r15)
                java.lang.Object r11 = r13.A()
                if (r1 != 0) goto L16b
                if (r11 != r7) goto L174
            L16b:
                Sa.L r11 = new Sa.L
                r1 = 7
                r11.<init>(r15, r1)
                r13.t(r11)
            L174:
                oi.l r11 = (p308oi.l) r11
                r13.J()
                r1 = -2034845469(0xffffffff86b6b8e3, float:-6.873246E-35)
                r13.P(r1)
                boolean r1 = r13.C(r15)
                java.lang.Object r12 = r13.A()
                if (r1 != 0) goto L18b
                if (r12 != r7) goto L193
            L18b:
                O4.C r12 = new O4.C
                r12.<init>(r15, r0)
                r13.t(r12)
            L193:
                oi.a r12 = (p308oi.a) r12
                r13.J()
                r0 = -2034843451(0xffffffff86b6c0c5, float:-6.874404E-35)
                r13.P(r0)
                boolean r0 = r13.C(r15)
                java.lang.Object r1 = r13.A()
                if (r0 != 0) goto L1aa
                if (r1 != r7) goto L1b4
            L1aa:
                S.M0 r1 = new S.M0
                r0 = 14
                r1.<init>(r15, r0)
                r13.t(r1)
            L1b4:
                oi.l r1 = (p308oi.l) r1
                r13.J()
                r14 = 0
                r7 = r8
                r8 = r9
                r9 = r10
                r10 = r11
                r11 = r12
                r12 = r1
                p057cb.L0.e(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            L1c3:
                kotlin.Unit r15 = kotlin.Unit.f62964a
                return r15
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFragment f50074a;

        public b(com.apple.android.music.social.fragments.SocialProfileFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f50074a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L57
            L19:
                r10 = 2132017770(0x7f14026a, float:1.9673828E38)
                java.lang.String r0 = O1.q.s(r6, r10)
                z0.E1 r10 = Rb.n.f17009d
                java.lang.Object r10 = r6.y(r10)
                bc.a r10 = (p036bc.a) r10
                long r3 = r10.f35651h
                r10 = -2034826135(0xffffffff86b70469, float:-6.884343E-35)
                r6.P(r10)
                com.apple.android.music.social.fragments.SocialProfileFragment r9 = r9.f50074a
                boolean r10 = r6.C(r9)
                java.lang.Object r11 = r6.A()
                if (r10 != 0) goto L40
                z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
                if (r11 != r10) goto L49
            L40:
                K.k1 r11 = new K.k1
                r10 = 5
                r11.<init>(r9, r10)
                r6.t(r11)
            L49:
                r1 = r11
                oi.a r1 = (p308oi.a) r1
                r6.J()
                r7 = 0
                r8 = 20
                r2 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L57:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFragment f50075a;

        public c(com.apple.android.music.social.fragments.SocialProfileFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f50075a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L4f
            L19:
                r10 = 2132017813(0x7f140295, float:1.9673915E38)
                java.lang.String r0 = O1.q.s(r6, r10)
                r10 = -2034815168(0xffffffff86b72f40, float:-6.8906377E-35)
                r6.P(r10)
                com.apple.android.music.social.fragments.SocialProfileFragment r9 = r9.f50075a
                boolean r10 = r6.C(r9)
                java.lang.Object r11 = r6.A()
                if (r10 != 0) goto L36
                z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
                if (r11 != r10) goto L3f
            L36:
                K.l1 r11 = new K.l1
                r10 = 4
                r11.<init>(r9, r10)
                r6.t(r11)
            L3f:
                r1 = r11
                oi.a r1 = (p308oi.a) r1
                r6.J()
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L4f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFragment f50076a;

        public d(com.apple.android.music.social.fragments.SocialProfileFragment r1) {
                r0 = this;
                r0.f50076a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialProfileFragment r0 = r0.f50076a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFragment.d f50077a;

        public e(com.apple.android.music.social.fragments.SocialProfileFragment.d r1) {
                r0 = this;
                r0.f50077a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialProfileFragment$d r0 = r0.f50077a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50078a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f50078a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f50078a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50079a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f50079a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f50079a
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

    public SocialProfileFragment() {
            r5 = this;
            r5.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r0)
            r5.f50068b = r1
            z0.C0 r0 = C4.f.h(r0)
            r5.f50069c = r0
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            r5.f50070d = r0
            F7.b r0 = new F7.b
            r1 = 5
            r0.<init>(r5, r1)
            com.apple.android.music.social.fragments.SocialProfileFragment$d r1 = new com.apple.android.music.social.fragments.SocialProfileFragment$d
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.social.fragments.SocialProfileFragment$e r3 = new com.apple.android.music.social.fragments.SocialProfileFragment$e
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.social.viewmodel.SocialProfileViewModel> r3 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.social.fragments.SocialProfileFragment$f r3 = new com.apple.android.music.social.fragments.SocialProfileFragment$f
            r3.<init>(r1)
            com.apple.android.music.social.fragments.SocialProfileFragment$g r4 = new com.apple.android.music.social.fragments.SocialProfileFragment$g
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f50071e = r0
            Zb.f r0 = new Zb.f
            r0.<init>()
            r5.f50072f = r0
            return
    }

    public static final com.apple.android.music.ui.modal.X w1(com.apple.android.music.social.fragments.SocialProfileFragment r16, int r17) {
            float r7 = com.apple.android.music.ui.modal.H.f50686g
            android.content.Context r0 = r16.requireContext()
            r1 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r0 = r0.getColor(r1)
            long r5 = F3.m.c(r0)
            com.apple.android.music.ui.modal.X r0 = new com.apple.android.music.ui.modal.X
            java.lang.Integer r1 = java.lang.Integer.valueOf(r17)
            r13 = 0
            r14 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 1048526(0xfffce, float:1.469298E-39)
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r12, int r13) {
            r11 = this;
            r1 = 930776671(0x377a865f, float:1.4932447E-5)
            r12.P(r1)
            z0.E1 r1 = Rb.n.f17013h
            Zb.f r2 = r11.f50072f
            z0.P0 r1 = r1.b(r2)
            com.apple.android.music.social.fragments.SocialProfileFragment$a r2 = new com.apple.android.music.social.fragments.SocialProfileFragment$a
            r2.<init>(r11)
            r3 = 999053727(0x3b8c599f, float:0.0042831446)
            r4 = 1
            H0.h r2 = H0.i.c(r3, r4, r2, r12)
            r3 = 56
            p506z0.F.a(r1, r2, r12, r3)
            r1 = -581490158(0xffffffffdd572a12, float:-9.69014E17)
            r12.P(r1)
            z0.C0 r1 = r11.f50068b
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 == 0) goto L7c
            r1 = -581488191(0xffffffffdd5731c1, float:-9.691492E17)
            r12.P(r1)
            boolean r1 = r12.C(r11)
            java.lang.Object r2 = r12.A()
            if (r1 != 0) goto L48
            if (r2 != r10) goto L51
        L48:
            bb.b r2 = new bb.b
            r1 = 3
            r2.<init>(r11, r1)
            r12.t(r2)
        L51:
            r1 = r2
            oi.a r1 = (p308oi.a) r1
            r12.J()
            com.apple.android.music.social.fragments.SocialProfileFragment$b r2 = new com.apple.android.music.social.fragments.SocialProfileFragment$b
            r2.<init>(r11)
            r3 = 653449164(0x26f2d7cc, float:1.6850615E-15)
            H0.h r2 = H0.i.c(r3, r4, r2, r12)
            com.apple.android.music.social.fragments.SocialProfileFragment$c r3 = new com.apple.android.music.social.fragments.SocialProfileFragment$c
            r3.<init>(r11)
            r6 = -1541779702(0xffffffffa41a4f0a, float:-3.3460376E-17)
            H0.h r4 = H0.i.c(r6, r4, r3, r12)
            H0.h r6 = com.apple.android.music.social.fragments.b.f50096a
            r3 = 0
            r5 = 0
            r8 = 199728(0x30c30, float:2.79879E-40)
            r9 = 20
            r7 = r12
            com.apple.android.music.ui.modal.C4116p.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L7c:
            r12.J()
            z0.C0 r1 = r11.f50069c
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L12c
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r11.t1()
            androidx.lifecycle.H r1 = r1.getSectionsState()
            java.lang.Object r1 = r1.getValue()
            boolean r2 = r1 instanceof ab.g.c
            r3 = 0
            if (r2 == 0) goto La1
            ab.g$c r1 = (ab.g.c) r1
            goto La2
        La1:
            r1 = r3
        La2:
            if (r1 == 0) goto Lce
            java.util.ArrayList r1 = r1.f28963a
            if (r1 == 0) goto Lce
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        Lb1:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lc3
            java.lang.Object r4 = r1.next()
            boolean r6 = r4 instanceof ab.f.c
            if (r6 == 0) goto Lb1
            r2.add(r4)
            goto Lb1
        Lc3:
            java.lang.Object r1 = p042bi.v.d0(r2)
            ab.f$c r1 = (ab.f.c) r1
            if (r1 == 0) goto Lce
            ab.c r1 = r1.f28955a
            goto Lcf
        Lce:
            r1 = r3
        Lcf:
            if (r1 == 0) goto Ld4
            java.lang.String r2 = r1.f28946d
            goto Ld5
        Ld4:
            r2 = r3
        Ld5:
            if (r1 == 0) goto Ld9
            java.lang.String r3 = r1.f28944b
        Ld9:
            r1 = r3
            z0.C0 r3 = r11.f50070d
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            r4 = -581447316(0xffffffffdd57d16c, float:-9.719581E17)
            r12.P(r4)
            boolean r4 = r12.C(r11)
            java.lang.Object r6 = r12.A()
            if (r4 != 0) goto Lf4
            if (r6 != r10) goto Lfe
        Lf4:
            F7.f r6 = new F7.f
            r4 = 10
            r6.<init>(r11, r4)
            r12.t(r6)
        Lfe:
            oi.a r6 = (p308oi.a) r6
            r12.J()
            r4 = -581443141(0xffffffffdd57e1bb, float:-9.72245E17)
            r12.P(r4)
            boolean r4 = r12.C(r11)
            java.lang.Object r7 = r12.A()
            if (r4 != 0) goto L115
            if (r7 != r10) goto L11e
        L115:
            F7.g r7 = new F7.g
            r4 = 7
            r7.<init>(r11, r4)
            r12.t(r7)
        L11e:
            r4 = r7
            oi.a r4 = (p308oi.a) r4
            r12.J()
            r0 = r2
            r2 = r3
            r3 = r6
            r6 = 0
            r5 = r12
            p057cb.l1.a(r0, r1, r2, r3, r4, r5, r6)
        L12c:
            r12.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            Zb.f r0 = r0.f50072f
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = "Profile_0"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Profile"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r4 = this;
            androidx.lifecycle.d0 r0 = r4.f50071e
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto Ld
            java.util.HashMap r4 = super.getMetricPageDetails()
            return r4
        Ld:
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = r4.t1()
            db.e r0 = r0.getProfileMetrics()
            if (r0 != 0) goto L1c
            java.util.HashMap r4 = super.getMetricPageDetails()
            return r4
        L1c:
            com.apple.android.music.model.SocialProfileStatus r4 = r0.f56710a
            java.lang.String r4 = r4.toString()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "followState"
            r1.<init>(r2, r4)
            boolean r4 = r0.f56711b
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "isVerified"
            r2.<init>(r3, r4)
            boolean r4 = r0.f56712c
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r3 = "isPrivate"
            r0.<init>(r3, r4)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r1, r2, r0}
            java.util.HashMap r4 = p042bi.H.r(r4)
            return r4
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

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            if (r1 != 0) goto L18
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r0.t1()
            android.os.Bundle r0 = r0.getArguments()
            if (r0 != 0) goto L14
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        L14:
            r1.init(r0)
            return
        L18:
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = r0.t1()
            r0.init(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = r1.t1()
            boolean r0 = r0.isSelfProfile()
            if (r0 == 0) goto L15
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r1.t1()
            r0 = 1
            r1.reload(r0)
        L15:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = r2.t1()
            java.lang.String r0 = r0.getProfileId()
            java.lang.String r1 = "key_profile_id"
            r3.putString(r1, r0)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.t1()
            java.lang.String r2 = r2.getUrl()
            java.lang.String r0 = "url"
            r3.putString(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r3 = this;
            super.onStart()
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = r3.t1()
            r0.onStart()
            Nj.J0 r0 = r3.f50067a
            r1 = 0
            if (r0 == 0) goto L12
            r0.a(r1)
        L12:
            r3.f50067a = r1
            android.view.View r0 = r3.getView()
            if (r0 != 0) goto L1b
            return
        L1b:
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            Sb.K1 r1 = new Sb.K1
            r2 = 8
            r1.<init>(r3, r2)
            Nj.J0 r0 = P9.f.b(r0, r1)
            r3.f50067a = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r2 = this;
            super.onStop()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r2.getFloatingElementsViewModel()
            r1 = 1
            r0.setTopGradientVisible(r1)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = r2.t1()
            r0.onStop()
            Nj.J0 r0 = r2.f50067a
            r1 = 0
            if (r0 == 0) goto L1a
            r0.a(r1)
        L1a:
            r2.f50067a = r1
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            androidx.fragment.app.t r2 = r1.getActivity()
            r3 = 0
            if (r2 == 0) goto L18
            android.view.Window r2 = r2.getWindow()
            if (r2 == 0) goto L18
            p468x2.T.a(r2, r3)
        L18:
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r1.getFloatingElementsViewModel()
            r2.setTopGradientVisible(r3)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r1.t1()
            r2.reload(r3)
            com.apple.android.music.social.fragments.o r2 = new com.apple.android.music.social.fragments.o
            r2.<init>(r1)
            java.lang.String r3 = "social_edit_profile_result"
            p221k8.V.e(r1, r3, r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r1 = this;
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r1.t1()
            r0 = 0
            r1.reload(r0)
            return
    }

    public final com.apple.android.music.social.viewmodel.SocialProfileViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f50071e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel) r0
            return r0
    }

    public final void u1() {
            r2 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L25
            android.content.Context r0 = r2.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r0 = p057cb.l1.g(r0)
            z0.C0 r1 = r2.f50070d
            r1.setValue(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r2 = r2.f50069c
            r2.setValue(r0)
            return
        L25:
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.t1()
            r2.toggleFollow()
            return
    }

    public final void v1(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f50068b
            r0.setValue(r1)
            return
    }
}
