package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;", "LYb/f;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MilestoneFullScreenFragment extends Yb.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f48385c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.replayinapp.MilestoneFullScreenFragment.a f48386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48387b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f48389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f48390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f48391d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f48392e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f48393f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.lang.Integer f48394g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.Integer f48395h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final java.lang.String f48396j;

        public a(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.String r9) {
                r0 = this;
                r0.<init>()
                r0.f48388a = r1
                r0.f48389b = r2
                r0.f48390c = r3
                r0.f48391d = r4
                r0.f48392e = r5
                r0.f48393f = r6
                r0.f48394g = r7
                r0.f48395h = r8
                r0.f48396j = r9
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.replayinapp.MilestoneFullScreenFragment.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r5 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment.a) r5
                java.lang.String r1 = r5.f48388a
                java.lang.String r3 = r4.f48388a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f48389b
                java.lang.String r3 = r5.f48389b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f48390c
                java.lang.String r3 = r5.f48390c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r4.f48391d
                java.lang.String r3 = r5.f48391d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                java.lang.String r1 = r4.f48392e
                java.lang.String r3 = r5.f48392e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                java.lang.String r1 = r4.f48393f
                java.lang.String r3 = r5.f48393f
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L4e
                return r2
            L4e:
                java.lang.Integer r1 = r4.f48394g
                java.lang.Integer r3 = r5.f48394g
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L59
                return r2
            L59:
                java.lang.Integer r1 = r4.f48395h
                java.lang.Integer r3 = r5.f48395h
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L64
                return r2
            L64:
                java.lang.String r4 = r4.f48396j
                java.lang.String r5 = r5.f48396j
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L6f
                return r2
            L6f:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.String r1 = r3.f48388a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r3.f48389b
                if (r2 != 0) goto L13
                r2 = r0
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r2 = r3.f48390c
                if (r2 != 0) goto L20
                r2 = r0
                goto L24
            L20:
                int r2 = r2.hashCode()
            L24:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r2 = r3.f48391d
                if (r2 != 0) goto L2d
                r2 = r0
                goto L31
            L2d:
                int r2 = r2.hashCode()
            L31:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r2 = r3.f48392e
                if (r2 != 0) goto L3a
                r2 = r0
                goto L3e
            L3a:
                int r2 = r2.hashCode()
            L3e:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r2 = r3.f48393f
                if (r2 != 0) goto L47
                r2 = r0
                goto L4b
            L47:
                int r2 = r2.hashCode()
            L4b:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.Integer r2 = r3.f48394g
                if (r2 != 0) goto L54
                r2 = r0
                goto L58
            L54:
                int r2 = r2.hashCode()
            L58:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.Integer r2 = r3.f48395h
                if (r2 != 0) goto L61
                r2 = r0
                goto L65
            L61:
                int r2 = r2.hashCode()
            L65:
                int r1 = r1 + r2
                int r1 = r1 * 31
                java.lang.String r3 = r3.f48396j
                if (r3 != 0) goto L6d
                goto L71
            L6d:
                int r0 = r3.hashCode()
            L71:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MilestoneFullScreenData(kind="
                r0.<init>(r1)
                java.lang.String r1 = r2.f48388a
                r0.append(r1)
                java.lang.String r1 = ", dateReached="
                r0.append(r1)
                java.lang.String r1 = r2.f48389b
                r0.append(r1)
                java.lang.String r1 = ", darkArtworkUrl="
                r0.append(r1)
                java.lang.String r1 = r2.f48390c
                r0.append(r1)
                java.lang.String r1 = ", lightArtworkUrl="
                r0.append(r1)
                java.lang.String r1 = r2.f48391d
                r0.append(r1)
                java.lang.String r1 = ", tabId="
                r0.append(r1)
                java.lang.String r1 = r2.f48392e
                r0.append(r1)
                java.lang.String r1 = ", milestoneId="
                r0.append(r1)
                java.lang.String r1 = r2.f48393f
                r0.append(r1)
                java.lang.String r1 = ", selectedYear="
                r0.append(r1)
                java.lang.Integer r1 = r2.f48394g
                r0.append(r1)
                java.lang.String r1 = ", selectedMonth="
                r0.append(r1)
                java.lang.Integer r1 = r2.f48395h
                r0.append(r1)
                java.lang.String r1 = ", milestoneValue="
                r0.append(r1)
                java.lang.String r2 = r2.f48396j
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.MilestoneFullScreenFragment f48397a;

        public b(com.apple.android.music.replayinapp.MilestoneFullScreenFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f48397a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
                r13 = this;
                r5 = r14
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r15 = (java.lang.Number) r15
                int r14 = r15.intValue()
                r14 = r14 & 3
                r15 = 2
                if (r14 != r15) goto L19
                boolean r14 = r5.j()
                if (r14 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L79
            L19:
                Ba.C r0 = Ba.C.f988a
                int r14 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
                com.apple.android.music.replayinapp.MilestoneFullScreenFragment r13 = r13.f48397a
                r14 = -685392961(0xffffffffd725bbbf, float:-1.8222578E14)
                r5.P(r14)
                z0.J r14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
                java.lang.Object r14 = r5.y(r14)
                android.content.res.Resources r14 = (android.content.res.Resources) r14
                r15 = 1541929202(0x5be7f8f2, float:1.3058888E17)
                r5.P(r15)
                boolean r15 = r5.O(r14)
                java.lang.Object r1 = r5.A()
                if (r15 != 0) goto L41
                z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
                if (r1 != r15) goto L67
            L41:
                Ba.C$d r6 = new Ba.C$d
                r15 = 2132019620(0x7f1409a4, float:1.967758E38)
                java.lang.String r7 = r14.getString(r15)
                java.lang.String r14 = "getString(...)"
                kotlin.jvm.internal.l.f(r7, r14)
                F7.n r11 = new F7.n
                r14 = 10
                r11.<init>(r13, r14)
                r8 = 2131231957(0x7f0804d5, float:1.808001E38)
                r12 = 12
                r9 = 0
                r10 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12)
                java.util.List r1 = Bd.c.l(r6)
                r5.t(r1)
            L67:
                java.util.List r1 = (java.util.List) r1
                r5.J()
                r5.J()
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 14
                r2 = 0
                r3 = 0
                r4 = 0
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L79:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.MilestoneFullScreenFragment f48398a;

        public c(com.apple.android.music.replayinapp.MilestoneFullScreenFragment r1) {
                r0 = this;
                r0.f48398a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.MilestoneFullScreenFragment r0 = r0.f48398a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.MilestoneFullScreenFragment.c f48399a;

        public d(com.apple.android.music.replayinapp.MilestoneFullScreenFragment.c r1) {
                r0 = this;
                r0.f48399a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.MilestoneFullScreenFragment$c r0 = r0.f48399a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48400a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f48400a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48400a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48401a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f48401a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48401a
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.MilestoneFullScreenFragment f48402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48403b;

        public g(com.apple.android.music.replayinapp.MilestoneFullScreenFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f48402a = r1
                r0.f48403b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f48403b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.replayinapp.MilestoneFullScreenFragment r2 = r2.f48402a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public MilestoneFullScreenFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$c r0 = new com.apple.android.music.replayinapp.MilestoneFullScreenFragment$c
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$d r2 = new com.apple.android.music.replayinapp.MilestoneFullScreenFragment$d
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.replayinapp.ReplayShareViewModel> r2 = com.apple.android.music.replayinapp.ReplayShareViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$e r2 = new com.apple.android.music.replayinapp.MilestoneFullScreenFragment$e
            r2.<init>(r0)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$f r3 = new com.apple.android.music.replayinapp.MilestoneFullScreenFragment$f
            r3.<init>(r0)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$g r4 = new com.apple.android.music.replayinapp.MilestoneFullScreenFragment$g
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f48387b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r43, int r44) {
            r42 = this;
            r0 = r42
            r13 = r43
            r1 = -1185648622(0xffffffffb9547012, float:-2.0259645E-4)
            r13.P(r1)
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.d(r1, r2)
            Sb.v r3 = Sb.C2298v.f20504a
            r3.getClass()
            r3 = 0
            r4 = 48
            r5 = 1
            S.T0 r6 = Sb.C2298v.d(r3, r13, r4, r5)
            O0.i r2 = S.O0.e(r2, r6)
            O0.e r6 = O0.c.a.f14339a
            r7 = 0
            m1.a0 r6 = S.C2076l.d(r6, r7)
            long r7 = r13.m()
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r13.q()
            O0.i r2 = O0.h.c(r2, r13)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r13.k()
            r17 = 0
            if (r10 == 0) goto L301
            r13.G()
            boolean r10 = r13.g()
            if (r10 == 0) goto L56
            r13.H(r9)
            goto L59
        L56:
            r13.r()
        L59:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r10, r13)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r13)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r7)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r11, r13)
            S.q r2 = S.C2086q.f18836a
            r12 = 907717310(0x361aaabe, float:2.3047173E-6)
            r13.P(r12)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r12 = r0.f48386a
            if (r12 == 0) goto L85
            java.lang.String r12 = r12.f48388a
            goto L87
        L85:
            r12 = r17
        L87:
            com.apple.android.music.mediaapi.models.MilestoneType r14 = com.apple.android.music.mediaapi.models.MilestoneType.SONG
            java.lang.String r14 = r14.getKey()
            boolean r14 = kotlin.jvm.internal.l.c(r12, r14)
            if (r14 == 0) goto L9e
            r12 = 1806206797(0x6ba8874d, float:4.0747696E26)
            r14 = 2132019355(0x7f14089b, float:1.9677043E38)
            java.lang.String r12 = C3.C0993k.b(r13, r12, r14, r13)
            goto Ld7
        L9e:
            com.apple.android.music.mediaapi.models.MilestoneType r14 = com.apple.android.music.mediaapi.models.MilestoneType.ARTIST
            java.lang.String r14 = r14.getKey()
            boolean r14 = kotlin.jvm.internal.l.c(r12, r14)
            if (r14 == 0) goto Lb5
            r12 = 1806210223(0x6ba894af, float:4.0760335E26)
            r14 = 2132019353(0x7f140899, float:1.9677038E38)
            java.lang.String r12 = C3.C0993k.b(r13, r12, r14, r13)
            goto Ld7
        Lb5:
            com.apple.android.music.mediaapi.models.MilestoneType r14 = com.apple.android.music.mediaapi.models.MilestoneType.LISTEN_TIME
            java.lang.String r14 = r14.getKey()
            boolean r12 = kotlin.jvm.internal.l.c(r12, r14)
            if (r12 == 0) goto Lcc
            r12 = 1806213871(0x6ba8a2ef, float:4.0773794E26)
            r14 = 2132019354(0x7f14089a, float:1.967704E38)
            java.lang.String r12 = C3.C0993k.b(r13, r12, r14, r13)
            goto Ld7
        Lcc:
            r12 = 158141706(0x96d0d0a, float:2.8533968E-33)
            r13.P(r12)
            r13.J()
            r12 = r17
        Ld7:
            r13.J()
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r14 = r0.f48386a
            if (r14 == 0) goto Le1
            java.lang.String r14 = r14.f48389b
            goto Le3
        Le1:
            r14 = r17
        Le3:
            r15 = 907732261(0x361ae525, float:2.3081168E-6)
            r13.P(r15)
            if (r14 != 0) goto Lee
            r14 = r17
            goto L101
        Lee:
            java.time.LocalDate r14 = com.apple.android.music.utils.C4153i.h(r14)
            java.lang.String r14 = com.apple.android.music.utils.C4153i.m(r14)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            r15 = 2132019352(0x7f140898, float:1.9677036E38)
            java.lang.String r14 = O1.q.r(r15, r14, r13)
        L101:
            r13.J()
            boolean r15 = B3.h.m(r13)
            if (r15 == 0) goto L114
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r15 = r0.f48386a
            if (r15 == 0) goto L111
            java.lang.String r15 = r15.f48390c
            goto L11a
        L111:
            r15 = r17
            goto L11a
        L114:
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r15 = r0.f48386a
            if (r15 == 0) goto L111
            java.lang.String r15 = r15.f48391d
        L11a:
            mh.w r4 = Gj.f.m(r13)
            float r5 = p456wa.C6688l.f82099a
            O0.i r5 = S.C2062f1.n(r1, r5)
            r18 = r6
            r6 = 6
            O0.i r5 = Gj.f.k(r5, r4, r3, r6)
            O0.e r3 = O0.c.a.f14343e
            O0.i r3 = r2.a(r5, r3)
            j7.a r5 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r5 = r5.a()
            r20 = r7
            r7 = r5
            a0.g r5 = p003a0.h.f28635a
            r21 = r12
            r12 = 0
            r22 = r14
            r14 = 199680(0x30c00, float:2.79811E-40)
            r23 = r1
            r1 = r3
            r3 = 0
            r24 = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r25 = r6
            r6 = 0
            r26 = r8
            r8 = 0
            r27 = r9
            r9 = 0
            r28 = r10
            r10 = 0
            r29 = r11
            r11 = 0
            r30 = r2
            r2 = r15
            r15 = 0
            r31 = 1
            r16 = 3972(0xf84, float:5.566E-42)
            r34 = r18
            r36 = r20
            r39 = r21
            r40 = r22
            r0 = r23
            r41 = r24
            r35 = r26
            r32 = r27
            r33 = r28
            r37 = r29
            r38 = r30
            Sb.G1.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r2 = r41
            r1 = 0
            r3 = 6
            O0.i r0 = Gj.f.k(r0, r2, r1, r3)
            O0.e r1 = O0.c.a.f14346h
            r3 = r38
            O0.i r4 = r3.a(r0, r1)
            float r8 = p456wa.C6688l.f82100b
            r6 = 0
            r7 = 0
            r5 = 0
            r9 = 7
            O0.i r0 = S.O0.j(r4, r5, r6, r7, r8, r9)
            r1 = 907771606(0x361b7ed6, float:2.3170628E-6)
            r13.P(r1)
            java.lang.Object r1 = r13.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r3) goto L1ae
            I.H0 r1 = new I.H0
            r4 = 8
            r1.<init>(r4)
            r13.t(r1)
        L1ae:
            oi.l r1 = (p308oi.l) r1
            r13.J()
            r4 = 1
            O0.i r0 = p447w1.v.b(r0, r4, r1)
            r1 = 907773157(0x361b84e5, float:2.3174155E-6)
            r13.P(r1)
            r1 = r42
            boolean r5 = r13.C(r1)
            r12 = r39
            boolean r6 = r13.O(r12)
            r5 = r5 | r6
            r6 = r40
            boolean r7 = r13.O(r6)
            r5 = r5 | r7
            java.lang.Object r7 = r13.A()
            if (r5 != 0) goto L1da
            if (r7 != r3) goto L1e2
        L1da:
            wa.k r7 = new wa.k
            r7.<init>(r1, r12, r6)
            r13.t(r7)
        L1e2:
            oi.l r7 = (p308oi.l) r7
            r13.J()
            O0.i r0 = p447w1.v.a(r0, r7)
            O0.e$a r3 = O0.c.a.f14351n
            S.e$l r5 = S.C2057e.f18733c
            r7 = 48
            S.z r3 = S.C2099x.a(r5, r3, r13, r7)
            long r7 = r13.m()
            int r5 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r13.q()
            O0.i r0 = O0.h.c(r0, r13)
            z0.c r8 = r13.k()
            if (r8 == 0) goto L2fd
            r13.G()
            boolean r8 = r13.g()
            if (r8 == 0) goto L21c
            r8 = r32
            r13.H(r8)
        L219:
            r8 = r33
            goto L220
        L21c:
            r13.r()
            goto L219
        L220:
            p506z0.H1.c(r3, r8, r13)
            r3 = r34
            p506z0.H1.c(r7, r3, r13)
            r3 = r35
            r7 = r36
            F9.k.e(r5, r13, r3, r13, r7)
            r3 = r37
            p506z0.H1.c(r0, r3, r13)
            r0 = 1806267468(0x6ba9744c, float:4.0971532E26)
            r13.P(r0)
            if (r12 == 0) goto L28a
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r13.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r7 = r0.f35667z
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r13.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35702e
            z1.X r21 = r0.d(r13)
            r20 = 0
            r23 = 0
            r24 = r2
            r2 = 0
            r22 = r6
            r5 = 0
            r31 = r4
            r3 = r7
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r39 = r12
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r41 = r24
            r24 = 0
            r25 = 131066(0x1fffa, float:1.83663E-40)
            r40 = r22
            r1 = r39
            r0 = r41
            r22 = r43
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r13 = r22
            goto L28d
        L28a:
            r0 = r2
            r40 = r6
        L28d:
            r13.J()
            r1 = 1806277017(0x6ba99999, float:4.100676E26)
            r13.P(r1)
            if (r40 == 0) goto L2d6
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r13.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r3 = r1.f35614A
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r13.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35710n
            z1.X r21 = r1.d(r13)
            r20 = 0
            r23 = 0
            r2 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r24 = 0
            r25 = 131066(0x1fffa, float:1.83663E-40)
            r22 = r43
            r1 = r40
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r13 = r22
        L2d6:
            r13.J()
            r13.u()
            z0.E1 r1 = Rb.n.f17007b
            z0.P0 r0 = r1.b(r0)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$b r1 = new com.apple.android.music.replayinapp.MilestoneFullScreenFragment$b
            r2 = r42
            r1.<init>(r2)
            r2 = 496695896(0x1d9afa58, float:4.102231E-21)
            r4 = 1
            H0.h r1 = H0.i.c(r2, r4, r1, r13)
            r2 = 56
            p506z0.F.a(r0, r1, r13, r2)
            r13.u()
            r13.J()
            return
        L2fd:
            Nj.K.g()
            throw r17
        L301:
            Nj.K.g()
            throw r17
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r5 = this;
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r0 = r5.f48386a
            r1 = 0
            if (r0 == 0) goto L8
            java.lang.Integer r2 = r0.f48395h
            goto L9
        L8:
            r2 = r1
        L9:
            if (r2 == 0) goto L3e
            java.util.Locale r0 = java.util.Locale.getDefault()
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r2 = r5.f48386a
            if (r2 == 0) goto L16
            java.lang.Integer r2 = r2.f48395h
            goto L17
        L16:
            r2 = r1
        L17:
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "%02d"
            java.lang.String r0 = java.lang.String.format(r0, r3, r2)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r2 = r5.f48386a
            if (r2 == 0) goto L2d
            java.lang.Integer r2 = r2.f48394g
            goto L2e
        L2d:
            r2 = r1
        L2e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            goto L44
        L3e:
            if (r0 == 0) goto L43
            java.lang.Integer r0 = r0.f48394g
            goto L44
        L43:
            r0 = r1
        L44:
            android.content.Context r2 = r5.getContext()
            if (r2 == 0) goto Lab
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r3 = r5.f48386a
            if (r3 == 0) goto L51
            java.lang.String r3 = r3.f48388a
            goto L52
        L51:
            r3 = r1
        L52:
            com.apple.android.music.mediaapi.models.MilestoneType r4 = com.apple.android.music.mediaapi.models.MilestoneType.SONG
            java.lang.String r4 = r4.getKey()
            boolean r4 = kotlin.jvm.internal.l.c(r3, r4)
            if (r4 == 0) goto L6c
            android.content.Context r5 = r5.getContext()
            if (r5 == 0) goto L9f
            r1 = 2132017886(0x7f1402de, float:1.9674063E38)
            java.lang.String r1 = r5.getString(r1)
            goto L9f
        L6c:
            com.apple.android.music.mediaapi.models.MilestoneType r4 = com.apple.android.music.mediaapi.models.MilestoneType.ARTIST
            java.lang.String r4 = r4.getKey()
            boolean r4 = kotlin.jvm.internal.l.c(r3, r4)
            if (r4 == 0) goto L86
            android.content.Context r5 = r5.getContext()
            if (r5 == 0) goto L9f
            r1 = 2132017883(0x7f1402db, float:1.9674057E38)
            java.lang.String r1 = r5.getString(r1)
            goto L9f
        L86:
            com.apple.android.music.mediaapi.models.MilestoneType r4 = com.apple.android.music.mediaapi.models.MilestoneType.LISTEN_TIME
            java.lang.String r4 = r4.getKey()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L9f
            android.content.Context r5 = r5.getContext()
            if (r5 == 0) goto L9f
            r1 = 2132017885(0x7f1402dd, float:1.9674061E38)
            java.lang.String r1 = r5.getString(r1)
        L9f:
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r1}
            r0 = 2132019346(0x7f140892, float:1.9677024E38)
            java.lang.String r5 = r2.getString(r0, r5)
            return r5
        Lab:
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Replay"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689494(0x7f0f0016, float:1.9008005E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L14
            java.lang.String r0 = "intent_key_milestones_data"
            java.lang.Class<com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a> r1 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.a.class
            java.io.Serializable r3 = com.apple.android.music.utils.ExtensionsKt.l(r3, r0, r1)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r3 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment.a) r3
            goto L15
        L14:
            r3 = 0
        L15:
            r2.f48386a = r3
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r11) {
            r10 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r11, r0)
            int r0 = r11.getItemId()
            r1 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            if (r0 != r1) goto Lac
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r11 = r10.f48386a
            r0 = 0
            if (r11 == 0) goto L17
            java.lang.String r1 = r11.f48392e
            r3 = r1
            goto L18
        L17:
            r3 = r0
        L18:
            if (r11 == 0) goto L1d
            java.lang.Integer r1 = r11.f48394g
            goto L1e
        L1d:
            r1 = r0
        L1e:
            if (r11 == 0) goto L24
            java.lang.String r11 = r11.f48393f
            r7 = r11
            goto L25
        L24:
            r7 = r0
        L25:
            if (r3 == 0) goto L81
            if (r1 == 0) goto L81
            if (r7 != 0) goto L2c
            goto L81
        L2c:
            int r5 = r1.intValue()
            com.apple.android.music.ui.modal.B0 r11 = new com.apple.android.music.ui.modal.B0
            android.content.Context r1 = r10.requireContext()
            r2 = 2132019359(0x7f14089f, float:1.967705E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            O4.u r2 = new O4.u
            r4 = 11
            r2.<init>(r10, r4)
            r11.<init>(r1, r0, r2)
            r10.showAlertDialog(r11)
            android.content.Context r11 = r10.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r11, r0)
            boolean r11 = com.apple.android.music.utils.C4153i.x(r11)
            if (r11 == 0) goto L62
            wa.b r11 = p456wa.EnumC6668b.DARK
        L60:
            r6 = r11
            goto L65
        L62:
            wa.b r11 = p456wa.EnumC6668b.LIGHT
            goto L60
        L65:
            androidx.lifecycle.d0 r11 = r10.f48387b
            java.lang.Object r11 = r11.getValue()
            r2 = r11
            com.apple.android.music.replayinapp.ReplayShareViewModel r2 = (com.apple.android.music.replayinapp.ReplayShareViewModel) r2
            com.apple.android.music.replayinapp.a r4 = com.apple.android.music.replayinapp.a.Milestone
            F7.l r8 = new F7.l
            r11 = 14
            r8.<init>(r10, r11)
            U5.H r9 = new U5.H
            r11 = 4
            r9.<init>(r10, r11)
            r2.downloadShareAsset(r3, r4, r5, r6, r7, r8, r9)
            goto L9f
        L81:
            com.apple.android.music.ui.modal.a r11 = new com.apple.android.music.ui.modal.a
            android.content.Context r1 = r10.getContext()
            if (r1 == 0) goto L91
            r2 = 2132019345(0x7f140891, float:1.9677022E38)
            java.lang.String r1 = r1.getString(r2)
            goto L92
        L91:
            r1 = r0
        L92:
            Ba.i r2 = new Ba.i
            r3 = 10
            r2.<init>(r10, r3)
            r11.<init>(r1, r0, r2)
            r10.showAlertDialog(r11)
        L9f:
            android.content.Context r11 = r10.requireContext()
            java.lang.String r10 = r10.getMetricPageId()
            com.apple.android.music.metrics.b.L(r11, r10)
            r10 = 1
            return r10
        Lac:
            boolean r10 = super.onOptionsItemSelected(r11)
            return r10
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            r2 = 0
            com.apple.android.music.metrics.c.i(r1, r2)
            return
    }
}
