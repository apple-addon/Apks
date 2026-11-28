package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0013²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/common/fragment/MusicContentFragment;", "Lcom/apple/android/music/common/fragment/a;", "Lha/e;", "Lcom/apple/android/music/player/D0;", "<init>", "()V", "e", "c", "d", "Lcom/apple/android/music/common/BaseActivityFragmentViewModel;", "eventNotifier", "LBa/l0;", "kotlin.jvm.PlatformType", "colorScheme", "", "Lcom/apple/android/music/common/y;", "navTabList", "", "libraryTabName", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicContentFragment extends com.apple.android.music.common.fragment.C3464a implements p161ha.e, com.apple.android.music.player.D0 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f41436U = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final androidx.lifecycle.d0 f41437H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final androidx.lifecycle.d0 f41438L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.common.fragment.k f41439M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final com.apple.android.music.common.fragment.MusicContentFragment.f f41440Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p152h.c<android.content.Intent> f41441T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.Q4 f41442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.drawable.LayerDrawable f41443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> f41444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.fragment.MusicContentFragment.i f41445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.fragment.p f41446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f41447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Boolean f41448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Boolean f41449h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Nj.C1722s f41450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.common.fragment.MusicContentFragment.C3462c f41451k;
    public final com.apple.android.music.common.fragment.MusicContentFragment.C3463d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final androidx.lifecycle.d0 f41452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.lifecycle.d0 f41453y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41454a;

        public A(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41454a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41454a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41455a;

        public B(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41455a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41455a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41456a;

        public C(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41456a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r1.f41456a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$videoResultLauncher$1$1", f = "MusicContentFragment.kt", l = {231, 1924}, m = "invokeSuspend")
    public static final class D extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41458b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a<kotlin.Unit> {
            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r0 = this;
                    com.apple.android.music.pushnotifications.PushNotificationsHandler.showPendingDialogs()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public D(com.apple.android.music.common.fragment.MusicContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.MusicContentFragment.D> r2) {
                r0 = this;
                r0.f41458b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$D r1 = new com.apple.android.music.common.fragment.MusicContentFragment$D
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41458b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.MusicContentFragment$D r0 = (com.apple.android.music.common.fragment.MusicContentFragment.D) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f41457a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r10)
                goto L72
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                p020ai.r.b(r10)
                goto L2a
            L1c:
                p020ai.r.b(r10)
                r9.f41457a = r3
                com.apple.android.music.common.fragment.MusicContentFragment r10 = r9.f41458b
                java.lang.Object r10 = com.apple.android.music.common.views.G.i(r10, r9)
                if (r10 != r0) goto L2a
                goto L71
            L2a:
                androidx.lifecycle.C r10 = (androidx.lifecycle.C) r10
                androidx.lifecycle.u r3 = r10.getLifecycle()
                androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.RESUMED
                Xj.c r10 = Nj.Y.f13596a
                Oj.e r10 = Uj.q.f22955a
                Oj.e r6 = r10.z0()
                ei.e r10 = r9.getContext()
                boolean r5 = r6.o0(r10)
                if (r5 != 0) goto L63
                androidx.lifecycle.u$b r10 = r3.b()
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                if (r10 == r1) goto L5c
                androidx.lifecycle.u$b r10 = r3.b()
                int r10 = r10.compareTo(r4)
                if (r10 < 0) goto L63
                com.apple.android.music.pushnotifications.PushNotificationsHandler.showPendingDialogs()
                kotlin.Unit r9 = kotlin.Unit.f62964a
                goto L72
            L5c:
                androidx.lifecycle.y r9 = new androidx.lifecycle.y
                r10 = 0
                r9.<init>(r10)
                throw r9
            L63:
                com.apple.android.music.common.fragment.MusicContentFragment$D$a r7 = new com.apple.android.music.common.fragment.MusicContentFragment$D$a
                r7.<init>()
                r9.f41457a = r2
                r8 = r9
                java.lang.Object r9 = androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r8)
                if (r9 != r0) goto L72
            L71:
                return r0
            L72:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3460a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f41459a;

        public C3460a(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f41459a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
                r22 = this;
                r5 = r23
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                r0 = r24
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                r0 = r0 & 3
                r1 = 2
                if (r0 != r1) goto L1d
                boolean r0 = r5.j()
                if (r0 != 0) goto L18
                goto L1d
            L18:
                r5.I()
                goto L147
            L1d:
                b1.d r0 = p371s0.f.f75171a
                if (r0 == 0) goto L23
                goto L10b
            L23:
                b1.d$a r6 = new b1.d$a
                r14 = 0
                r15 = 0
                java.lang.String r7 = "Filled.Search"
                r8 = 1103101952(0x41c00000, float:24.0)
                r9 = 1103101952(0x41c00000, float:24.0)
                r10 = 1103101952(0x41c00000, float:24.0)
                r11 = 1103101952(0x41c00000, float:24.0)
                r12 = 0
                r16 = 96
                r6.<init>(r7, r8, r9, r10, r11, r12, r14, r15, r16)
                int r0 = p025b1.l.f34960a
                V0.i0 r0 = new V0.i0
                long r1 = V0.C2558y.f23304b
                r0.<init>(r1)
                b1.e r7 = new b1.e
                r7.<init>()
                r1 = 1098383360(0x41780000, float:15.5)
                r2 = 1096810496(0x41600000, float:14.0)
                r7.f(r1, r2)
                r1 = -1085653647(0xffffffffbf4a3d71, float:-0.79)
                r7.c(r1)
                r1 = -1097901015(0xffffffffbe8f5c29, float:-0.28)
                r3 = -1098236559(0xffffffffbe8a3d71, float:-0.27)
                r7.e(r1, r3)
                java.util.ArrayList<b1.g> r1 = r7.f34852a
                b1.g$c r8 = new b1.g$c
                r9 = 1098288988(0x41768f5c, float:15.41)
                r10 = 1095332004(0x414970a4, float:12.59)
                r11 = 1098907648(0x41800000, float:16.0)
                r12 = 1093780111(0x4131c28f, float:11.11)
                r13 = 1098907648(0x41800000, float:16.0)
                r14 = 1092091904(0x41180000, float:9.5)
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r1.add(r8)
                b1.g$c r9 = new b1.g$c
                r10 = 1098907648(0x41800000, float:16.0)
                r11 = 1086135992(0x40bd1eb8, float:5.91)
                r12 = 1095856292(0x415170a4, float:13.09)
                r13 = 1077936128(0x40400000, float:3.0)
                r14 = 1092091904(0x41180000, float:9.5)
                r15 = 1077936128(0x40400000, float:3.0)
                r9.<init>(r10, r11, r12, r13, r14, r15)
                r1.add(r9)
                r3 = 1077936128(0x40400000, float:3.0)
                r4 = 1086135992(0x40bd1eb8, float:5.91)
                r14 = 1092091904(0x41180000, float:9.5)
                r7.g(r3, r4, r3, r14)
                r3 = 1098907648(0x41800000, float:16.0)
                r7.g(r4, r3, r14, r3)
                r10 = 1078313615(0x4045c28f, float:3.09)
                r11 = -1089009091(0xffffffffbf170a3d, float:-0.59)
                r8 = 1070470267(0x3fce147b, float:1.61)
                r9 = 0
                r12 = 1082612777(0x40875c29, float:4.23)
                r13 = -1077348925(0xffffffffbfc8f5c3, float:-1.57)
                r7.b(r8, r9, r10, r11, r12, r13)
                r3 = 1049247089(0x3e8a3d71, float:0.27)
                r4 = 1049582633(0x3e8f5c29, float:0.28)
                r7.e(r3, r4)
                r3 = 1061830001(0x3f4a3d71, float:0.79)
                r7.i(r3)
                r3 = 1084227584(0x40a00000, float:5.0)
                r4 = 1084206612(0x409fae14, float:4.99)
                r7.e(r3, r4)
                r4 = 1101261701(0x41a3eb85, float:20.49)
                r8 = 1100480512(0x41980000, float:19.0)
                r7.d(r4, r8)
                r4 = -1063277036(0xffffffffc09fae14, float:-4.99)
                r8 = -1063256064(0xffffffffc0a00000, float:-5.0)
                r7.e(r4, r8)
                r7.a()
                r7.f(r14, r2)
                b1.g$c r15 = new b1.g$c
                r16 = 1088442860(0x40e051ec, float:7.01)
                r17 = 1096810496(0x41600000, float:14.0)
                r18 = 1084227584(0x40a00000, float:5.0)
                r19 = 1094702858(0x413fd70a, float:11.99)
                r20 = 1084227584(0x40a00000, float:5.0)
                r21 = 1092091904(0x41180000, float:9.5)
                r15.<init>(r16, r17, r18, r19, r20, r21)
                r1.add(r15)
                r4 = 1088442860(0x40e051ec, float:7.01)
                r7.g(r4, r3, r14, r3)
                r7.g(r2, r4, r2, r14)
                r3 = 1094702858(0x413fd70a, float:11.99)
                r7.g(r3, r2, r14, r2)
                r7.a()
                b1.d.a.a(r6, r1, r0)
                b1.d r0 = r6.b()
                p371s0.f.f75171a = r0
            L10b:
                r1 = 2132019703(0x7f1409f7, float:1.9677748E38)
                java.lang.String r1 = O1.q.s(r5, r1)
                r2 = r22
                boolean r2 = r2.f41459a
                if (r2 == 0) goto L12d
                r2 = 134884066(0x80a2ae2, float:4.1578273E-34)
                r5.P(r2)
                z0.E1 r2 = Rb.n.f17009d
                java.lang.Object r2 = r5.y(r2)
                bc.a r2 = (p036bc.a) r2
                long r2 = r2.f35623J
                r5.J()
            L12b:
                r3 = r2
                goto L141
            L12d:
                r2 = 134973253(0x80b8745, float:4.19878E-34)
                r5.P(r2)
                z0.E1 r2 = Rb.n.f17009d
                java.lang.Object r2 = r5.y(r2)
                bc.a r2 = (p036bc.a) r2
                long r2 = r2.f35667z
                r5.J()
                goto L12b
            L141:
                r2 = 0
                r6 = 0
                r7 = 4
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L147:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3461b implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.C3569y f41461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f41462c;

        public C3461b(com.apple.android.music.common.fragment.MusicContentFragment r1, com.apple.android.music.common.C3569y r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f41460a = r1
                r0.f41461b = r2
                r0.f41462c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2050b1 r28, p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
                r27 = this;
                r0 = r27
                r1 = r28
                S.b1 r1 = (S.InterfaceC2050b1) r1
                r2 = r29
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r30
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$FilledTonalToggleButton"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r3 & 17
                r3 = 16
                if (r1 != r3) goto L29
                boolean r1 = r2.j()
                if (r1 != 0) goto L24
                goto L29
            L24:
                r2.I()
                goto Lb6
            L29:
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r0.f41460a
                com.apple.android.music.common.MainActivityViewModel r1 = r1.r1()
                androidx.lifecycle.MutableLiveData r1 = r1.getLibraryTabName()
                z0.t0 r1 = com.apple.android.music.library3.librarypin.j.g(r1, r2)
                com.apple.android.music.common.y r3 = r0.f41461b
                com.apple.android.music.common.z r4 = r3.f42696a
                com.apple.android.music.common.z r5 = com.apple.android.music.common.EnumC3570z.LIBRARY
                r6 = 0
                if (r4 != r5) goto L47
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                goto L48
            L47:
                r1 = r6
            L48:
                if (r1 != 0) goto L58
                com.apple.android.music.common.z r1 = r3.f42696a
                if (r1 == 0) goto L52
                java.lang.String r6 = r1.p()
            L52:
                if (r6 != 0) goto L57
                java.lang.String r1 = "null"
                goto L58
            L57:
                r1 = r6
            L58:
                z0.E1 r3 = Rb.n.f17010e
                java.lang.Object r3 = r2.y(r3)
                bc.g r3 = (p036bc.g) r3
                g8.a r3 = r3.f35717u
                z1.X r22 = r3.d(r2)
                boolean r0 = r0.f41462c
                if (r0 == 0) goto L7f
                r0 = 135968322(0x81ab642, float:4.6556932E-34)
                r2.P(r0)
                z0.E1 r0 = Rb.n.f17009d
                java.lang.Object r0 = r2.y(r0)
                bc.a r0 = (p036bc.a) r0
                long r3 = r0.f35623J
                r2.J()
            L7d:
                r4 = r3
                goto L93
            L7f:
                r0 = 136057509(0x81c12a5, float:4.696646E-34)
                r2.P(r0)
                z0.E1 r0 = Rb.n.f17009d
                java.lang.Object r0 = r2.y(r0)
                bc.a r0 = (p036bc.a) r0
                long r3 = r0.f35667z
                r2.J()
                goto L7d
            L93:
                r25 = 0
                r26 = 131066(0x1fffa, float:1.83663E-40)
                r3 = 0
                r6 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r24 = 0
                r23 = r2
                r2 = r1
                p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            Lb6:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public final class C3462c implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Nj.J0 f41464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Nj.J0 f41465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41466d;

        public C3462c(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f41466d = r1
                return
        }

        public static final void i(com.apple.android.music.common.fragment.MusicContentFragment.C3462c r5) {
                r5.getClass()
                M9.p r0 = M9.p.f12358a
                r0.getClass()
                boolean r0 = M9.p.f12362e
                if (r0 == 0) goto L75
                boolean r0 = r5.f41463a
                if (r0 == 0) goto L75
                r0 = 0
                M9.p.f12362e = r0
                com.apple.android.music.common.fragment.MusicContentFragment r5 = r5.f41466d
                com.apple.android.music.player.fragment.PlayerMainFragment r0 = r5.q1()
                if (r0 == 0) goto L4f
                boolean r1 = r0.n1()
                if (r1 != 0) goto L45
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r0.f46649c
                if (r1 == 0) goto L28
                int r1 = r1.f54409n0
                goto L29
            L28:
                r1 = -1
            L29:
                r2 = 1
                if (r1 != r2) goto L2d
                goto L45
            L2d:
                q8.Z4 r1 = r0.f46651d
                q8.V9 r1 = r1.f71690a0
                com.apple.android.music.player.NowPlayingContentView r1 = r1.f71367k0
                android.view.TextureView r1 = r1.getVideoDisplay()
                android.graphics.SurfaceTexture r1 = r1.getSurfaceTexture()
                if (r1 == 0) goto L43
                android.view.Surface r2 = new android.view.Surface
                r2.<init>(r1)
                goto L49
            L43:
                r2 = 0
                goto L49
            L45:
                android.view.Surface r2 = r0.k1()
            L49:
                if (r2 == 0) goto L54
                r0.u1(r2)
                goto L54
            L4f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>()
            L54:
                androidx.fragment.app.t r0 = r5.getActivity()
                if (r0 == 0) goto L75
                android.content.Intent r1 = new android.content.Intent
                java.lang.Class<com.apple.android.music.player2.FullScreenVideoActivity> r2 = com.apple.android.music.player2.FullScreenVideoActivity.class
                r1.<init>(r0, r2)
                k2.d$a r2 = new k2.d$a
                r3 = 2130771980(0x7f01000c, float:1.7147065E38)
                r4 = 2130771981(0x7f01000d, float:1.7147068E38)
                android.app.ActivityOptions r0 = android.app.ActivityOptions.makeCustomAnimation(r0, r3, r4)
                r2.<init>(r0)
                h.c<android.content.Intent> r5 = r5.f41441T
                r5.a(r1, r2)
            L75:
                return
        }

        public final void j(p509z3.y r4) {
                r3 = this;
                java.lang.String r0 = "mediaMetadata"
                kotlin.jvm.internal.l.g(r4, r0)
                android.os.Bundle r4 = r4.f87167J
                if (r4 != 0) goto La
                return
            La:
                com.apple.android.music.common.fragment.MusicContentFragment r3 = r3.f41466d
                androidx.lifecycle.d0 r3 = r3.f41438L
                java.lang.Object r0 = r3.getValue()
                com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
                java.lang.String r1 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
                java.lang.String r1 = r4.getString(r1)
                r2 = 41
                r0.setAttributeValue(r2, r1)
                java.lang.Object r3 = r3.getValue()
                com.apple.android.music.viewmodel.PlayerActivityViewModel r3 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r3
                java.lang.String r0 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
                long r0 = r4.getLong(r0)
                java.lang.Long r4 = java.lang.Long.valueOf(r0)
                r0 = 39
                r3.setAttributeValue(r0, r4)
                return
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r8, z3.F.b r9) {
                r7 = this;
                java.lang.String r0 = "player"
                kotlin.jvm.internal.l.g(r8, r0)
                r0 = 4
                r1 = 5
                int[] r0 = new int[]{r0, r1}
                z3.q r9 = r9.f86462a
                boolean r9 = r9.a(r0)
                if (r9 == 0) goto L89
                z3.w r9 = r8.c()
                r0 = 0
                r1 = 1
                if (r9 == 0) goto L1d
                r9 = r1
                goto L1e
            L1d:
                r9 = r0
            L1e:
                Nj.J0 r2 = r7.f41464b
                r3 = 0
                if (r2 == 0) goto L26
                r2.a(r3)
            L26:
                com.apple.android.music.common.fragment.MusicContentFragment r2 = r7.f41466d
                androidx.lifecycle.x r4 = E.a.g(r2)
                com.apple.android.music.common.fragment.l r5 = new com.apple.android.music.common.fragment.l
                r5.<init>(r2, r9, r3)
                r6 = 3
                Nj.J0 r4 = Nj.C1699g.c(r4, r3, r3, r5, r6)
                r7.f41464b = r4
                if (r9 == 0) goto L6a
                z3.W r9 = r8.O()
                int r9 = r9.f86692a
                if (r9 == 0) goto L4b
                z3.W r9 = r8.O()
                int r9 = r9.f86693b
                if (r9 == 0) goto L4b
                r0 = r1
            L4b:
                r7.f41463a = r0
                boolean r9 = r8.getPlayWhenReady()
                if (r9 == 0) goto L6c
                Nj.J0 r9 = r7.f41465c
                if (r9 == 0) goto L5a
                r9.a(r3)
            L5a:
                androidx.lifecycle.x r9 = E.a.g(r2)
                com.apple.android.music.common.fragment.m r0 = new com.apple.android.music.common.fragment.m
                r0.<init>(r2, r7, r3)
                Nj.J0 r9 = Nj.C1699g.c(r9, r3, r3, r0, r6)
                r7.f41465c = r9
                goto L6c
            L6a:
                r7.f41463a = r0
            L6c:
                androidx.lifecycle.d0 r7 = r2.f41438L
                java.lang.Object r7 = r7.getValue()
                com.apple.android.music.viewmodel.PlayerActivityViewModel r7 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r7
                int r9 = r8.getPlaybackState()
                boolean r8 = r8.getPlayWhenReady()
                int r8 = com.apple.android.music.player.f1.b(r9, r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r9 = 40
                r7.setAttributeValue(r9, r8)
            L89:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r2) {
                r1 = this;
                java.lang.String r0 = "mediaMetadata"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.j(r2)
                return
        }

        @Override // z3.F.c
        public final void onPlayerError(p509z3.D r4) {
                r3 = this;
                java.lang.String r0 = "error"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.Throwable r4 = r4.getCause()
                boolean r0 = r4 instanceof com.apple.android.music.playback.model.MediaPlayerException
                r1 = 0
                if (r0 == 0) goto L11
                com.apple.android.music.playback.model.MediaPlayerException r4 = (com.apple.android.music.playback.model.MediaPlayerException) r4
                goto L12
            L11:
                r4 = r1
            L12:
                if (r4 != 0) goto L15
                goto L6c
            L15:
                r4.getType()
                java.lang.Throwable r0 = r4.getCause()
                java.util.Objects.toString(r0)
                int r0 = r4.getType()
                r2 = 14
                if (r0 == r2) goto L2f
                java.lang.Throwable r0 = r4.getCause()
                boolean r0 = r0 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
                if (r0 == 0) goto L6c
            L2f:
                com.apple.android.music.common.fragment.MusicContentFragment r3 = r3.f41466d
                androidx.fragment.app.t r3 = r3.getActivity()
                if (r3 != 0) goto L38
                goto L6c
            L38:
                androidx.fragment.app.H r0 = r3.M()
                boolean r0 = r0.Q()
                if (r0 == 0) goto L43
                goto L6c
            L43:
                gc.d r0 = p144gc.d.d()
                r0.getClass()
                boolean r0 = p144gc.d.f(r3)
                boolean r2 = p144gc.d.e(r3)
                if (r2 == 0) goto L5c
                boolean r2 = p202ja.C5143u0.a()
                if (r2 != 0) goto L5c
                r2 = 1
                goto L5d
            L5c:
                r2 = 0
            L5d:
                if (r0 != 0) goto L67
                int r4 = r4.getType()
                p144gc.d.j(r3, r4, r1)
                return
            L67:
                if (r2 == 0) goto L6c
                p144gc.d.k(r3)
            L6c:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public final class C3463d implements J4.C1483x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41467a;

        public C3463d(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f41467a = r1
                return
        }

        @Override // J4.B.a
        public final Zf.q<J4.v4> i(J4.B r6, J4.r4 r7, android.os.Bundle r8) {
                r5 = this;
                r0 = 1
                r1 = 6
                java.lang.String r2 = "mediaController"
                kotlin.jvm.internal.l.g(r6, r2)
                java.lang.String r2 = "args"
                kotlin.jvm.internal.l.g(r8, r2)
                java.lang.String r7 = r7.f8990b
                int r2 = r7.hashCode()
                com.apple.android.music.common.fragment.MusicContentFragment r5 = r5.f41467a
                r3 = 0
                r4 = 1146745843(0x4459f3f3, float:871.8117)
                if (r2 == r4) goto Laf
                r4 = 1407071861(0x53de3675, float:1.9087928E12)
                if (r2 == r4) goto L50
                r8 = 1538136545(0x5bae19e1, float:9.80102E16)
                if (r2 == r8) goto L26
                goto Le7
            L26:
                java.lang.String r8 = "com.apple.android.music.playback.event.EVENT_OVERWRITE_CAST_REMOTE_QUEUE"
                boolean r7 = r7.equals(r8)
                if (r7 != 0) goto L30
                goto Le7
            L30:
                androidx.fragment.app.t r7 = r5.getActivity()
                boolean r8 = r7 instanceof com.apple.android.music.common.activity.BaseActivity
                if (r8 == 0) goto L3b
                r3 = r7
                com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            L3b:
                if (r3 == 0) goto L47
                C2.a r5 = new C2.a
                r5.<init>(r6, r1)
                r3.H0(r5)
                goto Le7
            L47:
                androidx.fragment.app.t r5 = r5.getActivity()
                java.util.Objects.toString(r5)
                goto Le7
            L50:
                java.lang.String r6 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
                boolean r6 = r7.equals(r6)
                if (r6 != 0) goto L5a
                goto Le7
            L5a:
                java.lang.String r6 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_TYPE"
                int r6 = r8.getInt(r6)
                java.lang.String r7 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_CONTAINER_TYPE"
                int r7 = r8.getInt(r7)
                java.lang.String r2 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE"
                int r2 = r8.getInt(r2)
                r4 = 2
                if (r2 != r4) goto Le7
                if (r7 == r1) goto Le7
                java.lang.String r1 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_ITEM_TYPE"
                int r8 = r8.getInt(r1)
                int r7 = com.apple.android.music.playback.queue.UtilsKt.convertTypesForQueueItemsAdded(r7, r8)
                r8 = 3
                java.lang.String r1 = "binding"
                if (r6 == r8) goto L9a
                r8 = 10
                if (r6 == r8) goto L85
                goto Le7
            L85:
                q8.Q4 r6 = r5.f41442a
                if (r6 == 0) goto L96
                W7.d$c r8 = W7.d.c.ADDED_TO_QUEUE
                Gf.m r1 = new Gf.m
                r1.<init>(r5, r0)
                android.view.View r5 = r6.f30564d
                W7.d.e(r5, r7, r8, r1)
                goto Le7
            L96:
                kotlin.jvm.internal.l.m(r1)
                throw r3
            L9a:
                q8.Q4 r6 = r5.f41442a
                if (r6 == 0) goto Lab
                W7.d$c r8 = W7.d.c.PLAY_NEXT
                D9.b r1 = new D9.b
                r1.<init>(r5, r0)
                android.view.View r5 = r6.f30564d
                W7.d.e(r5, r7, r8, r1)
                goto Le7
            Lab:
                kotlin.jvm.internal.l.m(r1)
                throw r3
            Laf:
                java.lang.String r6 = "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"
                boolean r6 = r7.equals(r6)
                if (r6 != 0) goto Lb8
                goto Le7
            Lb8:
                androidx.fragment.app.t r6 = r5.getActivity()
                boolean r7 = r6 instanceof com.apple.android.music.common.activity.BaseActivity
                if (r7 == 0) goto Lc3
                r3 = r6
                com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            Lc3:
                if (r3 == 0) goto Le0
                java.lang.String r5 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
                java.lang.Class<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r6 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.class
                android.os.Parcelable r5 = com.apple.android.music.utils.ExtensionsKt.j(r8, r5, r6)
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r5
                if (r5 == 0) goto Le7
                java.lang.String r6 = "com.apple.android.music.playback.event.EXTRA_QUEUE_REPLACE_REMAINING_COUNT"
                int r6 = r8.getInt(r6)
                com.apple.android.music.playback.model.PlaybackQueueReplaceException r7 = new com.apple.android.music.playback.model.PlaybackQueueReplaceException
                r7.<init>(r5, r6)
                com.apple.android.music.player.L0.S(r3, r7)
                goto Le7
            Le0:
                androidx.fragment.app.t r5 = r5.getActivity()
                java.util.Objects.toString(r5)
            Le7:
                r5 = 0
                Zf.o r5 = F9.i.e(r5)
                return r5
        }

        @Override // J4.B.a
        public final void l(J4.B r1) {
                r0 = this;
                java.lang.String r0 = "controller"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
                r1.m(r0)
                return
        }

        @Override // J4.B.a
        public final void u(J4.B r3, android.os.Bundle r4) {
                r2 = this;
                java.lang.String r0 = "controller"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r3 = "extras"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"
                boolean r0 = r4.containsKey(r3)
                if (r0 == 0) goto L37
                boolean r3 = r4.getBoolean(r3)
                com.apple.android.music.common.fragment.MusicContentFragment r2 = r2.f41467a
                androidx.fragment.app.t r4 = r2.getActivity()
                boolean r0 = r4 instanceof com.apple.android.music.common.activity.BaseActivity
                if (r0 == 0) goto L23
                com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
                goto L24
            L23:
                r4 = 0
            L24:
                if (r4 == 0) goto L30
                Aa.f r0 = new Aa.f
                r1 = 6
                r0.<init>(r2, r1)
                r4.M0(r0, r3)
                return
            L30:
                androidx.fragment.app.t r2 = r2.getActivity()
                java.util.Objects.toString(r2)
            L37:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends M9.e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41468c;

        public e(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41468c = r1
                r0.<init>()
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r1.f41444c
                r0.f12330a = r1
                return
        }

        @Override // M9.e
        public final boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // M9.e
        public final void b(float r7) {
                r6 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r6.f41468c
                q8.Q4 r1 = r0.f41442a
                if (r1 != 0) goto L8
                goto L88
            L8:
                r1 = 0
                float r7 = java.lang.Math.max(r1, r7)
                float r1 = r6.f12331b
                float r1 = r1 * r7
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r6 = r6.f12330a
                r2 = 0
                java.lang.String r3 = "binding"
                if (r6 == 0) goto L26
                q8.Q4 r6 = r0.f41442a
                if (r6 == 0) goto L22
                if (r6 == 0) goto L1e
                goto L26
            L1e:
                kotlin.jvm.internal.l.m(r3)
                throw r2
            L22:
                kotlin.jvm.internal.l.m(r3)
                throw r2
            L26:
                r6 = 255(0xff, float:3.57E-43)
                float r6 = (float) r6
                float r1 = r1 * r6
                int r6 = p347qi.a.b(r1)
                r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                int r6 = p272n2.a.i(r1, r6)
                q8.Q4 r1 = r0.f41442a
                if (r1 == 0) goto L91
                androidx.coordinatorlayout.widget.CoordinatorLayout r1 = r1.f70870c0
                r1.setBackgroundColor(r6)
                r6 = 1
                float r6 = (float) r6
                r1 = -20
                float r1 = (float) r1
                float r1 = r1 * r7
                double r4 = (double) r1
                double r4 = java.lang.Math.exp(r4)
                float r7 = (float) r4
                float r6 = r6 - r7
                com.apple.android.music.common.MainActivityViewModel r7 = r0.r1()
                androidx.lifecycle.MutableLiveData r7 = r7.getLiveNavBarHeight()
                java.lang.Object r7 = r7.getValue()
                java.lang.Integer r7 = (java.lang.Integer) r7
                if (r7 == 0) goto L5f
                int r7 = r7.intValue()
                goto L60
            L5f:
                r7 = 0
            L60:
                q8.Q4 r1 = r0.f41442a
                if (r1 == 0) goto L8d
                com.google.android.material.bottomnavigation.BottomNavigationView r1 = r1.f70867Z
                if (r1 == 0) goto L74
                int r4 = r1.getHeight()
                int r4 = r4 + r7
                float r4 = (float) r4
                float r4 = r4 * r6
                r1.setTranslationY(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
            L74:
                q8.Q4 r0 = r0.f41442a
                if (r0 == 0) goto L89
                eightbitlab.com.blurview.BlurView r0 = r0.f70866Y
                if (r0 == 0) goto L88
                int r1 = r0.getHeight()
                int r1 = r1 + r7
                float r7 = (float) r1
                float r6 = r6 * r7
                r0.setTranslationY(r6)
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L88:
                return
            L89:
                kotlin.jvm.internal.l.m(r3)
                throw r2
            L8d:
                kotlin.jvm.internal.l.m(r3)
                throw r2
            L91:
                kotlin.jvm.internal.l.m(r3)
                throw r2
        }

        @Override // M9.e
        public final void c(int r5) {
                r4 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r4 = r4.f41468c
                androidx.fragment.app.t r0 = r4.getActivity()
                if (r0 != 0) goto L9
                goto L22
            L9:
                android.view.Window r1 = r0.getWindow()
                android.view.Window r0 = r0.getWindow()
                android.view.View r0 = r0.getDecorView()
                x2.W r2 = new x2.W
                r2.<init>(r1, r0)
                r0 = 3
                com.apple.android.music.common.fragment.MusicContentFragment$f r1 = r4.f41440Q
                if (r5 == r0) goto L42
                r0 = 4
                if (r5 == r0) goto L23
            L22:
                return
            L23:
                r1.e()
                java.lang.Boolean r5 = r4.f41448g
                if (r5 == 0) goto L31
                boolean r5 = r5.booleanValue()
                r2.b(r5)
            L31:
                java.lang.Boolean r5 = r4.f41449h
                if (r5 == 0) goto L3c
                boolean r5 = r5.booleanValue()
                r2.a(r5)
            L3c:
                r5 = 0
                r4.f41448g = r5
                r4.f41449h = r5
                return
            L42:
                androidx.fragment.app.t r5 = r4.getActivity()
                if (r5 == 0) goto L5a
                e.y r5 = r5.m0()
                if (r5 == 0) goto L5a
                androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r0, r3)
                r5.a(r0, r1)
            L5a:
                java.lang.Boolean r5 = r4.f41448g
                if (r5 != 0) goto L74
                x2.W$a r5 = r2.f82834a
                boolean r0 = r5.b()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                r4.f41448g = r0
                boolean r5 = r5.a()
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r4.f41449h = r5
            L74:
                r4 = 0
                r2.b(r4)
                r2.a(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41469d;

        public f(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41469d = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r3 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r3.f41469d
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r0.f41444c
                if (r1 == 0) goto Lf
                int r1 = r1.f54409n0
                r2 = 3
                if (r1 != r2) goto Lf
                com.apple.android.music.common.fragment.MusicContentFragment.i1(r0)
                return
            Lf:
                r0 = 0
                r3.f(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$expandPlayerBottomSheetAndShowLyrics$1", f = "MusicContentFragment.kt", l = {1602}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41471b;

        public g(com.apple.android.music.common.fragment.MusicContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.MusicContentFragment.g> r2) {
                r0 = this;
                r0.f41471b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$g r1 = new com.apple.android.music.common.fragment.MusicContentFragment$g
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41471b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.MusicContentFragment$g r0 = (com.apple.android.music.common.fragment.MusicContentFragment.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41470a
                com.apple.android.music.common.fragment.MusicContentFragment r2 = r4.f41471b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L23
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                r4.f41470a = r3
                java.lang.Object r4 = com.apple.android.music.common.views.G.d(r2, r4)
                if (r4 != r0) goto L23
                return r0
            L23:
                com.apple.android.music.player.fragment.PlayerMainFragment r4 = r2.q1()
                if (r4 == 0) goto L2f
                com.apple.android.music.player.fragment.PlayerMainFragment$l r5 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
                r0 = 0
                r4.s1(r5, r0)
            L2f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$expandPlayerBottomSheetAndShowPlayerQueue$1", f = "MusicContentFragment.kt", l = {1582}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41473b;

        public h(com.apple.android.music.common.fragment.MusicContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.MusicContentFragment.h> r2) {
                r0 = this;
                r0.f41473b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$h r1 = new com.apple.android.music.common.fragment.MusicContentFragment$h
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41473b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.MusicContentFragment$h r0 = (com.apple.android.music.common.fragment.MusicContentFragment.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41472a
                com.apple.android.music.common.fragment.MusicContentFragment r2 = r4.f41473b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L23
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                r4.f41472a = r3
                java.lang.Object r4 = com.apple.android.music.common.views.G.d(r2, r4)
                if (r4 != r0) goto L23
                return r0
            L23:
                com.apple.android.music.player.fragment.PlayerMainFragment r4 = r2.q1()
                if (r4 == 0) goto L2f
                com.apple.android.music.player.fragment.PlayerMainFragment$l r5 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
                r0 = 0
                r4.s1(r5, r0)
            L2f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements androidx.fragment.app.G.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.ref.WeakReference<android.view.Menu> f41474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f41476c;

        public i(java.lang.ref.WeakReference<android.view.Menu> r1, com.apple.android.music.common.fragment.MusicContentFragment r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f41474a = r1
                r0.f41475b = r2
                r0.f41476c = r3
                return
        }

        @Override // androidx.fragment.app.G.p
        public final void c() {
                r4 = this;
                java.lang.ref.WeakReference<android.view.Menu> r0 = r4.f41474a
                java.lang.Object r0 = r0.get()
                android.view.Menu r0 = (android.view.Menu) r0
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r4.f41475b
                if (r0 != 0) goto L18
                androidx.fragment.app.G r0 = r1.getChildFragmentManager()
                java.util.ArrayList<androidx.fragment.app.G$p> r0 = r0.f30892m
                if (r0 == 0) goto L3b
                r0.remove(r4)
                return
            L18:
                androidx.fragment.app.G r2 = r1.getChildFragmentManager()
                androidx.fragment.app.o r2 = r2.f30903y
                java.util.Objects.toString(r2)
                boolean r3 = r2 instanceof androidx.fragment.app.DialogFragment
                if (r3 != 0) goto L3b
                if (r2 == 0) goto L38
                java.lang.String r3 = r2.getTag()
                if (r3 == 0) goto L38
                com.apple.android.music.common.NavTabsViewModel r1 = r1.s1()
                com.apple.android.music.common.z r3 = com.apple.android.music.common.EnumC3570z.valueOf(r3)
                r1.setSelectedTab(r3)
            L38:
                r4.d(r0, r2)
            L3b:
                return
        }

        public final void d(android.view.Menu r7, androidx.fragment.app.ComponentCallbacksC2867o r8) {
                r6 = this;
                int r0 = r7.size()
                r1 = 0
            L5:
                if (r1 >= r0) goto L5e
                android.view.MenuItem r2 = r7.getItem(r1)
                boolean r3 = r2.hasSubMenu()
                if (r3 == 0) goto L1b
                android.view.SubMenu r2 = r2.getSubMenu()
                if (r2 == 0) goto L5b
                r6.d(r2, r8)
                goto L5b
            L1b:
                android.content.Intent r3 = r2.getIntent()
                r4 = 0
                if (r3 == 0) goto L27
                java.lang.String r3 = r3.getAction()
                goto L28
            L27:
                r3 = r4
            L28:
                if (r8 == 0) goto L2f
                java.lang.String r5 = r8.getTag()
                goto L30
            L2f:
                r5 = r4
            L30:
                boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
                if (r3 == 0) goto L5b
                boolean r3 = r6.f41476c
                if (r3 != 0) goto L3f
                r3 = 1
                r2.setChecked(r3)
                goto L5b
            L3f:
                com.apple.android.music.common.fragment.MusicContentFragment r3 = r6.f41475b
                androidx.fragment.app.t r3 = r3.getActivity()
                boolean r5 = r3 instanceof com.apple.android.music.common.MainActivity
                if (r5 == 0) goto L4c
                r4 = r3
                com.apple.android.music.common.MainActivity r4 = (com.apple.android.music.common.MainActivity) r4
            L4c:
                if (r4 == 0) goto L5b
                com.google.android.material.navigation.NavigationView r3 = r4.g1()
                if (r3 == 0) goto L5b
                int r2 = r2.getItemId()
                r3.setCheckedItem(r2)
            L5b:
                int r1 = r1 + 1
                goto L5
            L5e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f41483a;

        public j(com.apple.android.music.common.BaseActivityFragment r1) {
                r0 = this;
                r0.f41483a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r0 = r0.f41483a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment.j f41484a;

        public k(com.apple.android.music.common.fragment.MusicContentFragment.j r1) {
                r0 = this;
                r0.f41484a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$j r0 = r0.f41484a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41485a;

        public l(p020ai.k r1) {
                r0 = this;
                r0.f41485a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f41485a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41486a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f41486a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f41486a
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
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f41487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f41488b;

        public n(com.apple.android.music.common.BaseActivityFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f41487a = r1
                r0.f41488b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f41488b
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
                com.apple.android.music.common.BaseActivityFragment r2 = r2.f41487a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41489a;

        public o(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f41489a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41489a
                com.apple.android.music.common.MainActivityViewModel r0 = r0.r1()
                androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavTabsHeight()
                int r1 = r1.getHeight()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$1", f = "MusicContentFragment.kt", l = {494}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41491b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$1$1", f = "MusicContentFragment.kt", l = {497}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41492a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41493b;

            /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0501a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41494a;

                public C0501a(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f41494a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                        r2 = 0
                        com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r2)
                        com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41494a
                        android.content.Context r0 = r0.requireContext()
                        java.lang.String r2 = "requireContext(...)"
                        kotlin.jvm.internal.l.f(r0, r2)
                        r2 = 1
                        com.apple.android.music.player.L0.G(r0, r1, r2)
                        kotlin.Unit r0 = kotlin.Unit.f62964a
                        return r0
                }
            }

            public a(com.apple.android.music.common.fragment.MusicContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.MusicContentFragment.p.a> r2) {
                    r0 = this;
                    r0.f41493b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.fragment.MusicContentFragment$p$a r1 = new com.apple.android.music.common.fragment.MusicContentFragment$p$a
                    com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41493b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.fragment.MusicContentFragment$p$a r0 = (com.apple.android.music.common.fragment.MusicContentFragment.p.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f41492a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L3e
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    com.apple.android.music.common.fragment.MusicContentFragment r5 = r4.f41493b
                    androidx.lifecycle.d0 r1 = r5.f41437H
                    java.lang.Object r1 = r1.getValue()
                    com.apple.android.music.radio3.RadioViewModel r1 = (com.apple.android.music.radio3.RadioViewModel) r1
                    Qj.n0 r1 = r1.getPersonalGenreStationResult()
                    com.apple.android.music.common.fragment.MusicContentFragment$p$a$a r3 = new com.apple.android.music.common.fragment.MusicContentFragment$p$a$a
                    r3.<init>(r5)
                    r4.f41492a = r2
                    Qj.a0$a r5 = new Qj.a0$a
                    r5.<init>(r3)
                    java.lang.Object r4 = r1.collect(r5, r4)
                    if (r4 != r0) goto L39
                    goto L3b
                L39:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                L3b:
                    if (r4 != r0) goto L3e
                    return r0
                L3e:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public p(com.apple.android.music.common.fragment.MusicContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.MusicContentFragment.p> r2) {
                r0 = this;
                r0.f41491b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$p r1 = new com.apple.android.music.common.fragment.MusicContentFragment$p
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41491b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.MusicContentFragment$p r0 = (com.apple.android.music.common.fragment.MusicContentFragment.p) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41490a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.android.music.common.fragment.MusicContentFragment r7 = r6.f41491b
                androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
                com.apple.android.music.common.fragment.MusicContentFragment$p$a r4 = new com.apple.android.music.common.fragment.MusicContentFragment$p$a
                r5 = 0
                r4.<init>(r7, r5)
                r6.f41490a = r2
                java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$onViewCreated$2", f = "MusicContentFragment.kt", l = {504}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41496b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41497a;

            public a(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41497a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.common.MainActivityViewModel$b r1 = (com.apple.android.music.common.MainActivityViewModel.b) r1
                    com.apple.android.music.common.MainActivityViewModel$b r2 = com.apple.android.music.common.MainActivityViewModel.b.COLLAPSE
                    com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41497a
                    if (r1 != r2) goto Lc
                    com.apple.android.music.common.fragment.MusicContentFragment.i1(r0)
                    goto Lf
                Lc:
                    r0.n1()
                Lf:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public q(com.apple.android.music.common.fragment.MusicContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.MusicContentFragment.q> r2) {
                r0 = this;
                r0.f41496b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$q r1 = new com.apple.android.music.common.fragment.MusicContentFragment$q
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41496b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.MusicContentFragment$q r0 = (com.apple.android.music.common.fragment.MusicContentFragment.q) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41495a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L30
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.common.fragment.MusicContentFragment r5 = r4.f41496b
                com.apple.android.music.common.MainActivityViewModel r1 = r5.r1()
                Qj.n0 r1 = r1.getPlayerSheetSignalChannel()
                com.apple.android.music.common.fragment.MusicContentFragment$q$a r3 = new com.apple.android.music.common.fragment.MusicContentFragment$q$a
                r3.<init>(r5)
                r4.f41495a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L30
                return r0
            L30:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41498a;

        public r(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41498a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41498a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41499a;

        public s(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41499a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41499a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41500a;

        public t(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41500a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r1.f41500a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41501a;

        public u(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41501a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41501a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41502a;

        public v(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41502a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41502a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41503a;

        public w(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41503a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r1.f41503a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41504a;

        public x(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41504a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41504a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41505a;

        public y(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41505a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41505a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41506a;

        public z(com.apple.android.music.common.fragment.MusicContentFragment r1) {
                r0 = this;
                r0.f41506a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r1.f41506a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public MusicContentFragment() {
            r5 = this;
            r5.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f41447f = r0
            Nj.s r0 = new Nj.s
            r0.<init>()
            r5.f41450j = r0
            com.apple.android.music.common.fragment.MusicContentFragment$c r0 = new com.apple.android.music.common.fragment.MusicContentFragment$c
            r0.<init>(r5)
            r5.f41451k = r0
            com.apple.android.music.common.fragment.MusicContentFragment$d r0 = new com.apple.android.music.common.fragment.MusicContentFragment$d
            r0.<init>(r5)
            r5.l = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r1 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.fragment.MusicContentFragment$u r2 = new com.apple.android.music.common.fragment.MusicContentFragment$u
            r2.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$v r3 = new com.apple.android.music.common.fragment.MusicContentFragment$v
            r3.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$w r4 = new com.apple.android.music.common.fragment.MusicContentFragment$w
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f41452x = r1
            java.lang.Class<com.apple.android.music.common.NavTabsViewModel> r1 = com.apple.android.music.common.NavTabsViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.fragment.MusicContentFragment$x r2 = new com.apple.android.music.common.fragment.MusicContentFragment$x
            r2.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$y r3 = new com.apple.android.music.common.fragment.MusicContentFragment$y
            r3.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$z r4 = new com.apple.android.music.common.fragment.MusicContentFragment$z
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f41453y = r1
            java.lang.Class<com.apple.android.music.radio3.RadioViewModel> r1 = com.apple.android.music.radio3.RadioViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.fragment.MusicContentFragment$A r2 = new com.apple.android.music.common.fragment.MusicContentFragment$A
            r2.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$B r3 = new com.apple.android.music.common.fragment.MusicContentFragment$B
            r3.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$C r4 = new com.apple.android.music.common.fragment.MusicContentFragment$C
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f41437H = r1
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r1 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.common.fragment.MusicContentFragment$r r1 = new com.apple.android.music.common.fragment.MusicContentFragment$r
            r1.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$s r2 = new com.apple.android.music.common.fragment.MusicContentFragment$s
            r2.<init>(r5)
            com.apple.android.music.common.fragment.MusicContentFragment$t r3 = new com.apple.android.music.common.fragment.MusicContentFragment$t
            r3.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r2, r3)
            r5.f41438L = r0
            com.apple.android.music.common.fragment.MusicContentFragment$f r0 = new com.apple.android.music.common.fragment.MusicContentFragment$f
            r0.<init>(r5)
            r5.f41440Q = r0
            i.f r0 = new i.f
            r0.<init>()
            I3.v r1 = new I3.v
            r2 = 6
            r1.<init>(r5, r2)
            h.c r0 = r5.registerForActivityResult(r0, r1)
            java.lang.String r1 = "registerForActivityResult(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r5.f41441T = r0
            return
    }

    public static final void i1(com.apple.android.music.common.fragment.MusicContentFragment r3) {
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r3 = r3.f41444c
            r0 = 4
            if (r3 == 0) goto La
            int r1 = r3.f54409n0
            if (r1 != r0) goto La
            goto L17
        La:
            if (r3 == 0) goto L12
            int r1 = r3.f54409n0
            r2 = 5
            if (r1 != r2) goto L12
            goto L17
        L12:
            if (r3 == 0) goto L17
            r3.M(r0)
        L17:
            return
    }

    public static final void j1(com.apple.android.music.common.fragment.MusicContentFragment r5, boolean r6) {
            q8.Q4 r0 = r5.f41442a
            r1 = 0
            java.lang.String r2 = "binding"
            if (r0 == 0) goto L76
            java.lang.String r3 = "miniPlayerBlur"
            eightbitlab.com.blurview.BlurView r0 = r0.f70869b0
            kotlin.jvm.internal.l.f(r0, r3)
            r3 = 0
            if (r6 == 0) goto L13
            r4 = r3
            goto L15
        L13:
            r4 = 8
        L15:
            r0.setVisibility(r4)
            q8.Q4 r0 = r5.f41442a
            if (r0 == 0) goto L72
            r1 = 0
            if (r6 == 0) goto L22
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L23
        L22:
            r2 = r1
        L23:
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.f70870c0
            r0.setAlpha(r2)
            boolean r2 = r0.isLaidOut()
            if (r2 == 0) goto L40
            boolean r2 = r0.isLayoutRequested()
            if (r2 != 0) goto L40
            if (r6 == 0) goto L37
            goto L3c
        L37:
            int r1 = r0.getHeight()
            float r1 = (float) r1
        L3c:
            r0.setTranslationY(r1)
            goto L48
        L40:
            com.apple.android.music.common.fragment.w r1 = new com.apple.android.music.common.fragment.w
            r1.<init>(r6)
            r0.addOnLayoutChangeListener(r1)
        L48:
            com.apple.android.music.common.MainActivityViewModel r0 = r5.r1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveMiniPlayerHeight()
            if (r6 == 0) goto L6a
            android.content.res.Resources r6 = r5.getResources()
            r1 = 2131166214(0x7f070406, float:1.7946667E38)
            int r6 = r6.getDimensionPixelSize(r1)
            android.content.res.Resources r5 = r5.getResources()
            r1 = 2131166215(0x7f070407, float:1.794667E38)
            int r5 = r5.getDimensionPixelSize(r1)
            int r3 = r5 + r6
        L6a:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r5)
            return
        L72:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L76:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    public static final void k1(com.apple.android.music.common.fragment.MusicContentFragment r3, com.apple.android.music.common.EnumC3570z r4) {
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131034144(0x7f050020, float:1.7678797E38)
            boolean r0 = r0.getBoolean(r1)
            r1 = 0
            if (r0 == 0) goto L3f
            androidx.fragment.app.t r0 = r3.getActivity()
            boolean r2 = r0 instanceof com.apple.android.music.common.MainActivity
            if (r2 == 0) goto L19
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 == 0) goto L29
            com.google.android.material.navigation.NavigationView r2 = r0.g1()
            if (r2 == 0) goto L29
            int r4 = r4.n()
            r2.setCheckedItem(r4)
        L29:
            if (r0 == 0) goto L35
            com.google.android.material.navigation.NavigationView r4 = r0.g1()
            if (r4 == 0) goto L35
            android.view.MenuItem r1 = r4.getCheckedItem()
        L35:
            if (r1 == 0) goto L4e
            com.apple.android.music.common.fragment.k r3 = r3.f41439M
            if (r3 == 0) goto L4e
            r3.a(r1)
            return
        L3f:
            q8.Q4 r3 = r3.f41442a
            if (r3 == 0) goto L4f
            com.google.android.material.bottomnavigation.BottomNavigationView r3 = r3.f70867Z
            if (r3 == 0) goto L4e
            int r4 = r4.n()
            r3.setSelectedItemId(r4)
        L4e:
            return
        L4f:
            java.lang.String r3 = "binding"
            kotlin.jvm.internal.l.m(r3)
            throw r1
    }

    @Override // p161ha.e
    public final java.util.List<android.view.View> D0() {
            r0 = this;
            q8.Q4 r0 = r0.f41442a
            if (r0 == 0) goto Lb
            eightbitlab.com.blurview.BlurView r0 = r0.f70869b0
            java.util.List r0 = Bd.c.l(r0)
            return r0
        Lb:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // p161ha.e
    public final java.util.Map<android.view.View, java.lang.String> O(com.apple.android.music.player.fragment.PlayerMainFragment.l r1) {
            r0 = this;
            bi.y r0 = p042bi.y.f36259a
            return r0
    }

    public final void f1(p506z0.InterfaceC6988n r11, int r12) {
            r10 = this;
            r0 = 1627628292(0x6103a304, float:1.5176687E20)
            z0.q r7 = r11.i(r0)
            boolean r11 = r7.C(r10)
            r0 = 2
            if (r11 == 0) goto L10
            r11 = 4
            goto L11
        L10:
            r11 = r0
        L11:
            r11 = r11 | r12
            r11 = r11 & 3
            if (r11 != r0) goto L21
            boolean r11 = r7.j()
            if (r11 != 0) goto L1d
            goto L21
        L1d:
            r7.I()
            goto L52
        L21:
            r11 = 526939210(0x1f68744a, float:4.9224103E-20)
            r7.P(r11)
            boolean r11 = r7.C(r10)
            java.lang.Object r0 = r7.A()
            if (r11 != 0) goto L35
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r11) goto L3e
        L35:
            O4.u r0 = new O4.u
            r11 = 2
            r0.<init>(r10, r11)
            r7.t(r0)
        L3e:
            r1 = r0
            oi.a r1 = (p308oi.a) r1
            r11 = 0
            r7.Y(r11)
            H0.h r6 = com.apple.android.music.common.fragment.C3465b.f41536c
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r8 = 1572864(0x180000, float:2.204052E-39)
            r9 = 62
            p446w0.N1.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L52:
            z0.S0 r11 = r7.a0()
            if (r11 == 0) goto L5f
            com.apple.android.music.common.fragment.g r0 = new com.apple.android.music.common.fragment.g
            r0.<init>(r10, r12)
            r11.f85921d = r0
        L5f:
            return
    }

    public final void g1(com.apple.android.music.common.C3569y r17, long r18, p308oi.l<? super com.apple.android.music.common.C3569y, kotlin.Unit> r20, p506z0.InterfaceC6988n r21, int r22) {
            r16 = this;
            r1 = r16
            r2 = r17
            r5 = r20
            r0 = 2061103877(0x7ad9f305, float:5.6582872E35)
            r3 = r21
            z0.q r13 = r3.i(r0)
            boolean r0 = r13.O(r2)
            r3 = 2
            r4 = 4
            if (r0 == 0) goto L19
            r0 = r4
            goto L1a
        L19:
            r0 = r3
        L1a:
            r0 = r22 | r0
            r7 = r18
            boolean r6 = r13.f(r7)
            if (r6 == 0) goto L27
            r6 = 32
            goto L29
        L27:
            r6 = 16
        L29:
            r0 = r0 | r6
            boolean r6 = r13.C(r5)
            r9 = 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L34
            r6 = r9
            goto L36
        L34:
            r6 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r6
            boolean r6 = r13.C(r1)
            if (r6 == 0) goto L40
            r6 = 2048(0x800, float:2.87E-42)
            goto L42
        L40:
            r6 = 1024(0x400, float:1.435E-42)
        L42:
            r0 = r0 | r6
            r6 = r0 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r6 != r10) goto L55
            boolean r6 = r13.j()
            if (r6 != 0) goto L50
            goto L55
        L50:
            r13.I()
            goto L11e
        L55:
            com.apple.android.music.common.z r6 = r2.f42696a
            com.apple.android.music.common.NavTabsViewModel r10 = r1.s1()
            com.apple.android.music.common.z r10 = r10.getSelectedTab()
            r15 = 0
            r11 = 1
            if (r6 != r10) goto L65
            r6 = r11
            goto L66
        L65:
            r6 = r15
        L66:
            com.apple.android.music.common.z r10 = com.apple.android.music.common.EnumC3570z.SEARCH
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            com.apple.android.music.common.z r14 = r2.f42696a
            if (r14 != r10) goto Lbc
            r3 = 1788678945(0x6a9d1321, float:9.494584E25)
            r13.P(r3)
            r3 = 334798628(0x13f49f24, float:6.1751184E-27)
            r13.P(r3)
            r3 = r0 & 896(0x380, float:1.256E-42)
            if (r3 != r9) goto L80
            r3 = r11
            goto L81
        L80:
            r3 = r15
        L81:
            r9 = r0 & 14
            if (r9 != r4) goto L87
            r4 = r11
            goto L88
        L87:
            r4 = r15
        L88:
            r3 = r3 | r4
            java.lang.Object r4 = r13.A()
            if (r3 != 0) goto L91
            if (r4 != r12) goto L9a
        L91:
            com.apple.android.music.common.fragment.e r4 = new com.apple.android.music.common.fragment.e
            r3 = 0
            r4.<init>(r5, r2, r3)
            r13.t(r4)
        L9a:
            r9 = r4
            oi.a r9 = (p308oi.a) r9
            r13.Y(r15)
            com.apple.android.music.common.fragment.MusicContentFragment$a r3 = new com.apple.android.music.common.fragment.MusicContentFragment$a
            r3.<init>(r6)
            r4 = -80072929(0xfffffffffb3a2f1f, float:-9.6672295E35)
            H0.h r12 = H0.i.c(r4, r11, r3, r13)
            r3 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r14 = r0 | r3
            r10 = 0
            r11 = 0
            Sb.C2217j1.a(r6, r7, r9, r10, r11, r12, r13, r14)
            r13.Y(r15)
            goto L11e
        Lbc:
            r7 = 1789352854(0x6aa75b96, float:1.0116156E26)
            r13.P(r7)
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r13.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r7 = r7.f35818c
            S.T0 r3 = S.O0.a(r7, r3)
            r7 = 334824260(0x13f50344, float:6.1849915E-27)
            r13.P(r7)
            r7 = r0 & 896(0x380, float:1.256E-42)
            if (r7 != r9) goto Ldc
            r7 = r11
            goto Ldd
        Ldc:
            r7 = r15
        Ldd:
            r8 = r0 & 14
            if (r8 != r4) goto Le3
            r4 = r11
            goto Le4
        Le3:
            r4 = r15
        Le4:
            r4 = r4 | r7
            java.lang.Object r7 = r13.A()
            if (r4 != 0) goto Led
            if (r7 != r12) goto Lf6
        Led:
            b9.i r7 = new b9.i
            r4 = 2
            r7.<init>(r5, r4, r2)
            r13.t(r7)
        Lf6:
            r9 = r7
            oi.a r9 = (p308oi.a) r9
            r13.Y(r15)
            com.apple.android.music.common.fragment.MusicContentFragment$b r4 = new com.apple.android.music.common.fragment.MusicContentFragment$b
            r4.<init>(r1, r2, r6)
            r7 = -1565632550(0xffffffffa2ae57da, float:-4.725581E-18)
            H0.h r4 = H0.i.c(r7, r11, r4, r13)
            r7 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r7
            r10 = 0
            r11 = 0
            r7 = r15
            r15 = r0
            r0 = r7
            r7 = r18
            r12 = r3
            r14 = r13
            r13 = r4
            Sb.C2231l1.a(r6, r7, r9, r10, r11, r12, r13, r14, r15)
            r13 = r14
            r13.Y(r0)
        L11e:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto L12f
            com.apple.android.music.common.fragment.f r0 = new com.apple.android.music.common.fragment.f
            r3 = r18
            r6 = r22
            r0.<init>(r1, r2, r3, r5, r6)
            r7.f85921d = r0
        L12f:
            return
    }

    public final void h1(O4.H r11, F7.p r12, p506z0.InterfaceC6988n r13, int r14) {
            r10 = this;
            r0 = 1708350711(0x65d35cf7, float:1.2476678E23)
            z0.q r0 = r13.i(r0)
            boolean r1 = r0.C(r11)
            if (r1 == 0) goto Lf
            r1 = 4
            goto L10
        Lf:
            r1 = 2
        L10:
            r1 = r1 | r14
            boolean r2 = r0.C(r12)
            if (r2 == 0) goto L1a
            r2 = 32
            goto L1c
        L1a:
            r2 = 16
        L1c:
            r1 = r1 | r2
            boolean r5 = r0.C(r10)
            if (r5 == 0) goto L26
            r5 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r5 = 128(0x80, float:1.8E-43)
        L28:
            r1 = r1 | r5
            r1 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r1 != r5) goto L3b
            boolean r1 = r0.j()
            if (r1 != 0) goto L36
            goto L3b
        L36:
            r0.I()
            goto Lb8
        L3b:
            r1 = -351148074(0xffffffffeb11e7d6, float:-1.7638906E26)
            r0.P(r1)
            z0.J r1 = p110f.g.f57458a
            java.lang.Object r1 = r0.y(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r5 = r1 instanceof p089e.i
            if (r5 == 0) goto Lcb
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            boolean r5 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r5 == 0) goto L5b
            r5 = r1
            androidx.lifecycle.q r5 = (androidx.lifecycle.InterfaceC2919q) r5
            s3.a r5 = r5.getDefaultViewModelCreationExtras()
            goto L5d
        L5b:
            s3.a$a r5 = p374s3.a.C0822a.f75177b
        L5d:
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.NavTabsViewModel> r7 = com.apple.android.music.common.NavTabsViewModel.class
            vi.d r6 = r6.b(r7)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r6, r1, r5, r0)
            r7 = 0
            r0.Y(r7)
            com.apple.android.music.common.NavTabsViewModel r1 = (com.apple.android.music.common.NavTabsViewModel) r1
            com.apple.android.music.common.MainActivityViewModel r5 = r10.r1()
            androidx.lifecycle.MutableLiveData r5 = r5.getFloatingElementColorScheme()
            Ba.l0 r6 = Ba.l0.f1160c
            r8 = 48
            z0.t0 r5 = com.apple.android.music.library3.librarypin.j.f(r5, r6, r0, r8)
            r9 = -963072522(0xffffffffc698adf6, float:-19542.98)
            r0.P(r9)
            java.lang.Object r9 = r5.getValue()
            Ba.l0 r9 = (Ba.l0) r9
            boolean r6 = kotlin.jvm.internal.l.c(r9, r6)
            if (r6 == 0) goto L97
            boolean r6 = B3.h.m(r0)
        L95:
            r9 = r6
            goto La0
        L97:
            java.lang.Object r6 = r5.getValue()
            Ba.l0 r6 = (Ba.l0) r6
            boolean r6 = r6.f1161a
            goto L95
        La0:
            r0.Y(r7)
            r2 = r1
            com.apple.android.music.common.fragment.o r1 = new com.apple.android.music.common.fragment.o
            r3 = r10
            r6 = r12
            r4 = r5
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r2 = 420752165(0x19142b25, float:7.660134E-24)
            r3 = 1
            H0.h r1 = H0.i.c(r2, r3, r1, r0)
            p036bc.e.b(r9, r1, r0, r8, r7)
        Lb8:
            z0.S0 r0 = r0.a0()
            if (r0 == 0) goto Lca
            com.apple.android.music.collection2.fragment.a r1 = new com.apple.android.music.collection2.fragment.a
            r6 = 1
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            r0.f85921d = r1
        Lca:
            return
        Lcb:
            android.content.ActivityNotFoundException r0 = new android.content.ActivityNotFoundException
            if (r1 == 0) goto Ld4
            java.lang.String r1 = C3.C0984b.f(r1)
            goto Ld5
        Ld4:
            r1 = 0
        Ld5:
            java.lang.String r2 = "Activity ("
            java.lang.String r3 = ") is not a ViewModelStoreOwner"
            java.lang.String r1 = F9.j.c(r2, r1, r3)
            r0.<init>(r1)
            throw r0
    }

    @Override // com.apple.android.music.player.D0
    public final void i(J4.C1483x r5) {
            r4 = this;
            java.lang.String r0 = "browser"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.common.fragment.MusicContentFragment$c r0 = r4.f41451k
            r0.getClass()
            com.apple.android.music.common.fragment.MusicContentFragment r1 = r0.f41466d
            androidx.lifecycle.d0 r1 = r1.f41438L
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.viewmodel.PlayerActivityViewModel r1 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r1
            int r2 = r5.getPlaybackState()
            boolean r3 = r5.getPlayWhenReady()
            int r2 = com.apple.android.music.player.f1.b(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 40
            r1.setAttributeValue(r3, r2)
            z3.y r1 = r5.i0()
            java.lang.String r2 = "getMediaMetadata(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.j(r1)
            androidx.lifecycle.H r0 = r4.getViewLifecycleOwnerLiveData()
            com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1 r1 = new com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1
            r1.<init>(r4, r5)
            r0.observe(r4, r1)
            return
    }

    public final androidx.fragment.app.C2853a l1(android.view.MenuItem r3, O4.H r4, androidx.fragment.app.G r5) {
            r2 = this;
            com.apple.android.music.common.z$a r0 = com.apple.android.music.common.EnumC3570z.Companion
            int r1 = r3.getItemId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.getClass()
            com.apple.android.music.common.z r0 = com.apple.android.music.common.EnumC3570z.a.a(r1)
            if (r0 == 0) goto L18
            androidx.fragment.app.a r2 = r2.m1(r0, r4, r5)
            return r2
        L18:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            android.content.res.Resources r2 = r2.getResources()
            int r3 = r3.getItemId()
            java.lang.String r2 = r2.getResourceName(r3)
            java.lang.String r3 = "Unrecognized navigation destination id: "
            java.lang.String r2 = A.b.e(r3, r2)
            r4.<init>(r2)
            throw r4
    }

    public final androidx.fragment.app.C2853a m1(com.apple.android.music.common.EnumC3570z r6, O4.H r7, androidx.fragment.app.G r8) {
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            M9.p r1 = M9.p.f12358a
            r1.getClass()
            java.lang.String r1 = M9.p.f12361d
            r0.putSerializable(r1, r6)
            java.lang.String r1 = M9.p.f12360c
            java.lang.String r2 = r6.p()
            r0.putString(r1, r2)
            java.lang.String r6 = r6.name()
            r1 = 2131363886(0x7f0a082e, float:1.8347593E38)
            O4.q r2 = r7.f(r1)
            r3 = 0
            if (r2 == 0) goto L37
            android.os.Bundle r1 = r2.f14715c
            int r2 = r2.f14713a
            if (r1 == 0) goto L36
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r4.putAll(r1)
            r1 = r2
            goto L38
        L36:
            r1 = r2
        L37:
            r4 = r3
        L38:
            O4.G r7 = r7.y(r1)
            boolean r1 = r7 instanceof androidx.navigation.fragment.FragmentNavigator.a
            if (r1 == 0) goto L44
            r1 = r7
            androidx.navigation.fragment.FragmentNavigator$a r1 = (androidx.navigation.fragment.FragmentNavigator.a) r1
            goto L45
        L44:
            r1 = r3
        L45:
            if (r1 == 0) goto Lf9
            if (r4 != 0) goto L4e
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
        L4e:
            android.os.Bundle r7 = r1.d(r4)
            if (r7 == 0) goto L57
            r7.putAll(r0)
        L57:
            java.lang.String r0 = r1.u()
            r1 = 0
            char r1 = r0.charAt(r1)
            r2 = 46
            if (r1 != r2) goto L72
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r0 = A.c.d(r1, r0)
        L72:
            androidx.fragment.app.a r1 = new androidx.fragment.app.a
            r1.<init>(r8)
            r2 = 2130837538(0x7f020022, float:1.7280033E38)
            r1.f30980b = r2
            r2 = 2130837539(0x7f020023, float:1.7280035E38)
            r1.f30981c = r2
            r2 = 2130837540(0x7f020024, float:1.7280037E38)
            r1.f30982d = r2
            r2 = 2130837541(0x7f020025, float:1.728004E38)
            r1.f30983e = r2
            androidx.fragment.app.o r2 = r8.f30903y
            if (r2 == 0) goto L92
            r1.l(r2)
        L92:
            androidx.fragment.app.o r2 = r8.E(r6)
            r4 = 1
            if (r2 == 0) goto L9d
            r1.p(r2)
            goto Lb4
        L9d:
            androidx.fragment.app.x r8 = r8.K()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r2.getClassLoader()
            androidx.fragment.app.o r2 = r8.a(r0)
            r8 = 2131364509(0x7f0a0a9d, float:1.8348857E38)
            r1.d(r8, r2, r6, r4)
        Lb4:
            r2.setArguments(r7)
            r1.o(r2)
            r1.f30993p = r4
            com.apple.android.music.common.NavTabsViewModel r7 = r5.s1()
            java.lang.String r7 = r7.getLastSeenBottomTabIdentifier()
            boolean r7 = kotlin.jvm.internal.l.c(r6, r7)
            if (r7 != 0) goto Lf8
            gc.d r7 = p144gc.d.d()
            android.content.Context r8 = r5.requireContext()
            r7.getClass()
            boolean r7 = p144gc.d.f(r8)
            if (r7 == 0) goto Lf8
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            java.lang.String r8 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            androidx.lifecycle.x r7 = E.a.g(r7)
            com.apple.android.music.common.fragment.u r8 = new com.apple.android.music.common.fragment.u
            r8.<init>(r5, r6, r3)
            r0 = 3
            Nj.C1699g.c(r7, r3, r3, r8, r0)
            com.apple.android.music.common.NavTabsViewModel r5 = r5.s1()
            r5.setLastSeenBottomTabIdentifier(r6)
        Lf8:
            return r1
        Lf9:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "destination is not an instance of FragmentNavigator.Destination! "
            r5.<init>(r6)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final boolean n1() {
            r3 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r3 = r3.f41444c
            r0 = 3
            if (r3 == 0) goto La
            int r1 = r3.f54409n0
            if (r1 != r0) goto La
            goto L11
        La:
            if (r3 == 0) goto L13
            int r1 = r3.f54409n0
            r2 = 5
            if (r1 != r2) goto L13
        L11:
            r3 = 0
            return r3
        L13:
            if (r3 == 0) goto L18
            r3.M(r0)
        L18:
            r3 = 1
            return r3
    }

    public final void o1() {
            r4 = this;
            boolean r0 = r4.n1()
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = r4.q1()
            r2 = 0
            if (r1 == 0) goto L16
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.fragment.PlayerMainFragment$l> r1 = r1.f46642X
            if (r1 == 0) goto L16
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = (com.apple.android.music.player.fragment.PlayerMainFragment.l) r1
            goto L17
        L16:
            r1 = r2
        L17:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r1 == r3) goto L3d
            if (r0 == 0) goto L34
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.common.fragment.MusicContentFragment$g r1 = new com.apple.android.music.common.fragment.MusicContentFragment$g
            r1.<init>(r4, r2)
            r4 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r4)
            goto L3d
        L34:
            com.apple.android.music.player.fragment.PlayerMainFragment r4 = r4.q1()
            if (r4 == 0) goto L3d
            r4.s1(r3, r2)
        L3d:
            W7.d.a()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            p182ia.a.f(r1)
            p182ia.a.a(r1)
            J4.x r2 = r1.getMediaBrowser()
            if (r2 == 0) goto L1f
            J4.B$b r0 = r2.f7996c
            boolean r0 = r0.k()
            if (r0 == 0) goto L1b
            r1.onBrowserConnected(r2)
            goto L22
        L1b:
            p182ia.a.b()
            goto L22
        L1f:
            p182ia.a.b()
        L22:
            com.apple.android.music.common.fragment.MusicContentFragment$c r2 = r1.f41451k
            com.apple.android.music.player.C3890e.E(r2)
            com.apple.android.music.common.fragment.MusicContentFragment$d r1 = r1.l
            com.apple.android.music.player.C3890e.F(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
            r10 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r11, r0)
            Nj.s r11 = new Nj.s
            r11.<init>()
            r10.f41450j = r11
            android.view.LayoutInflater r11 = r10.getLayoutInflater()
            q8.W2 r0 = androidx.databinding.g.f30585b
            r1 = 2131558987(0x7f0d024b, float:1.8743305E38)
            r2 = 0
            androidx.databinding.ViewDataBinding r11 = androidx.databinding.g.d(r11, r1, r12, r2, r0)
            q8.Q4 r11 = (p338q8.Q4) r11
            androidx.lifecycle.C r12 = r10.getViewLifecycleOwner()
            r11.g0(r12)
            com.apple.android.music.common.MainActivityViewModel r12 = r10.r1()
            androidx.lifecycle.MutableLiveData r12 = r12.getLiveStatusBarHeight()
            r11.r0(r12)
            com.apple.android.music.common.MainActivityViewModel r12 = r10.r1()
            androidx.lifecycle.MutableLiveData r12 = r12.getLiveNavBarHeight()
            r11.p0(r12)
            com.apple.android.music.common.MainActivityViewModel r12 = r10.r1()
            androidx.lifecycle.MutableLiveData r12 = r12.getLiveNavTabsHeight()
            r11.q0(r12)
            androidx.fragment.app.FragmentContainerView r12 = r11.f70871d0
            com.google.android.material.bottomsheet.BottomSheetBehavior r12 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r12)
            r10.f41444c = r12
            r0 = 1
            if (r12 == 0) goto L51
            r12.f54375H = r0
        L51:
            r12 = 0
            com.google.android.material.bottomnavigation.BottomNavigationView r1 = r11.f70867Z
            if (r1 == 0) goto L61
            android.graphics.drawable.Drawable r3 = r1.getBackground()
            if (r3 == 0) goto L61
            android.graphics.drawable.Drawable r3 = r3.mutate()
            goto L62
        L61:
            r3 = r12
        L62:
            boolean r4 = r3 instanceof android.graphics.drawable.LayerDrawable
            if (r4 == 0) goto L69
            android.graphics.drawable.LayerDrawable r3 = (android.graphics.drawable.LayerDrawable) r3
            goto L6a
        L69:
            r3 = r12
        L6a:
            r10.f41443b = r3
            if (r1 == 0) goto L97
            boolean r2 = r1.isLaidOut()
            if (r2 == 0) goto L8e
            boolean r2 = r1.isLayoutRequested()
            if (r2 != 0) goto L8e
            com.apple.android.music.common.MainActivityViewModel r2 = r10.r1()
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveNavTabsHeight()
            int r1 = r1.getHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r2, r1)
            goto La6
        L8e:
            com.apple.android.music.common.fragment.MusicContentFragment$o r2 = new com.apple.android.music.common.fragment.MusicContentFragment$o
            r2.<init>(r10)
            r1.addOnLayoutChangeListener(r2)
            goto La6
        L97:
            com.apple.android.music.common.MainActivityViewModel r1 = r10.r1()
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveNavTabsHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
        La6:
            r10.f41442a = r11
            android.content.res.Resources r11 = r10.getResources()
            r1 = 2131034144(0x7f050020, float:1.7678797E38)
            boolean r11 = r11.getBoolean(r1)
            androidx.fragment.app.t r1 = r10.getActivity()
            boolean r2 = r1 instanceof com.apple.android.music.common.MainActivity
            if (r2 == 0) goto Lbe
            com.apple.android.music.common.MainActivity r1 = (com.apple.android.music.common.MainActivity) r1
            goto Lbf
        Lbe:
            r1 = r12
        Lbf:
            java.lang.String r2 = "binding"
            if (r11 != 0) goto Ld6
            q8.Q4 r3 = r10.f41442a
            if (r3 == 0) goto Ld2
            com.google.android.material.bottomnavigation.BottomNavigationView r3 = r3.f70867Z
            if (r3 == 0) goto Ld0
            android.view.Menu r3 = r3.getMenu()
            goto Le2
        Ld0:
            r3 = r12
            goto Le2
        Ld2:
            kotlin.jvm.internal.l.m(r2)
            throw r12
        Ld6:
            if (r1 == 0) goto Ld0
            com.google.android.material.navigation.NavigationView r3 = r1.g1()
            if (r3 == 0) goto Ld0
            android.view.Menu r3 = r3.getMenu()
        Le2:
            com.apple.android.music.common.NavTabsViewModel r4 = r10.s1()
            androidx.lifecycle.H r4 = r4.getGetBottomTabsLiveData()
            androidx.lifecycle.C r5 = r10.getViewLifecycleOwner()
            com.apple.android.music.common.fragment.i r6 = new com.apple.android.music.common.fragment.i
            r6.<init>(r10, r3, r13, r11)
            com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0 r13 = new com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0
            r13.<init>(r6)
            r4.observe(r5, r13)
            O4.w r13 = new O4.w
            android.content.Context r4 = r10.requireContext()
            java.lang.String r5 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r13.<init>(r4)
            R4.m r4 = r13.f14735b
            O4.T r4 = r4.f16906s
            androidx.navigation.fragment.FragmentNavigator r6 = new androidx.navigation.fragment.FragmentNavigator
            android.content.Context r7 = r10.requireContext()
            kotlin.jvm.internal.l.f(r7, r5)
            androidx.fragment.app.G r5 = r10.getChildFragmentManager()
            java.lang.String r8 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.l.f(r5, r8)
            r8 = 2131364509(0x7f0a0a9d, float:1.8348857E38)
            r6.<init>(r7, r5, r8)
            r4.a(r6)
            O4.K r13 = r13.c()
            r4 = 2131820551(0x7f110007, float:1.927382E38)
            O4.H r13 = r13.b(r4)
            F7.p r4 = new F7.p
            r5 = 3
            r4.<init>(r10, r5)
            if (r11 != 0) goto L16c
            q8.Q4 r0 = r10.f41442a
            if (r0 == 0) goto L168
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r0.f70867Z
            if (r0 == 0) goto L14b
            com.apple.android.music.common.fragment.j r1 = new com.apple.android.music.common.fragment.j
            r1.<init>(r10, r13)
            r0.setOnItemSelectedListener(r1)
        L14b:
            q8.Q4 r13 = r10.f41442a
            if (r13 == 0) goto L164
            com.google.android.material.bottomnavigation.BottomNavigationView r13 = r13.f70867Z
            if (r13 == 0) goto L15c
            G4.E r0 = new G4.E
            r1 = 4
            r0.<init>(r4, r1)
            r13.setOnItemReselectedListener(r0)
        L15c:
            com.apple.android.music.common.NavTabsViewModel r13 = r10.s1()
            r13.setTopNavTabsCoordinates(r12)
            goto L1bf
        L164:
            kotlin.jvm.internal.l.m(r2)
            throw r12
        L168:
            kotlin.jvm.internal.l.m(r2)
            throw r12
        L16c:
            q8.Q4 r5 = r10.f41442a
            if (r5 == 0) goto L1f9
            androidx.compose.ui.platform.ComposeView r6 = r5.f70874g0
            if (r6 == 0) goto L189
            p1.i1$c r7 = p1.i1.c.f67935a
            r6.setViewCompositionStrategy(r7)
            com.apple.android.music.common.fragment.s r7 = new com.apple.android.music.common.fragment.s
            r7.<init>(r10, r13, r4)
            H0.h r8 = new H0.h
            r9 = 712600207(0x2a796a8f, float:2.2152613E-13)
            r8.<init>(r9, r7, r0)
            r6.setContent(r8)
        L189:
            androidx.fragment.app.t r0 = r10.getActivity()
            boolean r7 = r0 instanceof com.apple.android.music.common.MainActivity
            if (r7 == 0) goto L194
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            goto L195
        L194:
            r0 = r12
        L195:
            if (r0 == 0) goto L1a7
            androidx.drawerlayout.widget.DrawerLayout r0 = r0.f1()
            if (r0 == 0) goto L1a7
            com.apple.android.music.common.fragment.t r7 = new com.apple.android.music.common.fragment.t
            eightbitlab.com.blurview.BlurView r5 = r5.f70873f0
            r7.<init>(r6, r5)
            r0.a(r7)
        L1a7:
            com.apple.android.music.common.fragment.k r0 = r10.f41439M
            if (r0 != 0) goto L1b2
            com.apple.android.music.common.fragment.k r0 = new com.apple.android.music.common.fragment.k
            r0.<init>(r10, r13, r4, r1)
            r10.f41439M = r0
        L1b2:
            if (r1 == 0) goto L1bf
            com.google.android.material.navigation.NavigationView r13 = r1.g1()
            if (r13 == 0) goto L1bf
            com.apple.android.music.common.fragment.k r0 = r10.f41439M
            r13.setNavigationItemSelectedListener(r0)
        L1bf:
            java.lang.ref.WeakReference r13 = new java.lang.ref.WeakReference
            r13.<init>(r3)
            com.apple.android.music.common.fragment.MusicContentFragment$i r0 = new com.apple.android.music.common.fragment.MusicContentFragment$i
            r0.<init>(r13, r10, r11)
            r0.c()
            androidx.fragment.app.G r11 = r10.getChildFragmentManager()
            r11.b(r0)
            r10.f41445d = r0
            q8.Q4 r11 = r10.f41442a
            if (r11 == 0) goto L1f5
            com.google.android.material.bottomnavigation.BottomNavigationView r11 = r11.f70867Z
            if (r11 == 0) goto L1e5
            I.B0 r13 = new I.B0
            r13.<init>()
            p365rf.A.b(r11, r13)
        L1e5:
            q8.Q4 r10 = r10.f41442a
            if (r10 == 0) goto L1f1
            android.view.View r10 = r10.f30564d
            java.lang.String r11 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            return r10
        L1f1:
            kotlin.jvm.internal.l.m(r2)
            throw r12
        L1f5:
            kotlin.jvm.internal.l.m(r2)
            throw r12
        L1f9:
            kotlin.jvm.internal.l.m(r2)
            throw r12
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            com.apple.android.music.common.fragment.MusicContentFragment$c r0 = r1.f41451k
            com.apple.android.music.player.C3890e.G(r0)
            com.apple.android.music.common.fragment.MusicContentFragment$d r0 = r1.l
            com.apple.android.music.player.C3890e.H(r0)
            p182ia.a.f(r1)
            J4.x r1 = r1.getMediaBrowser()
            if (r1 == 0) goto L1b
            com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
            r1.m(r0)
        L1b:
            com.apple.android.music.player.C3890e.release()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r9 = this;
            super.onDestroyView()
            com.apple.android.music.common.MainActivityViewModel r0 = r9.r1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveMiniPlayerHeight()
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r2)
            com.apple.android.music.common.MainActivityViewModel r0 = r9.r1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavTabsHeight()
            com.apple.android.music.utils.ExtensionsKt.x(r0, r2)
            com.apple.android.music.common.NavTabsViewModel r0 = r9.s1()
            r2 = 0
            r0.setTopNavTabsCoordinates(r2)
            androidx.fragment.app.t r0 = r9.getActivity()
            boolean r3 = r0 instanceof com.apple.android.music.common.MainActivity
            if (r3 == 0) goto L31
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            goto L32
        L31:
            r0 = r2
        L32:
            if (r0 == 0) goto Lc0
            androidx.drawerlayout.widget.DrawerLayout r3 = r0.f1()
            r4 = 1
            if (r3 == 0) goto L3e
            r3.setDrawerLockMode(r4)
        L3e:
            com.google.android.material.navigation.NavigationView r0 = r0.g1()
            if (r0 == 0) goto Lc0
            int r3 = r0.getHeaderCount()
            r5 = r1
        L49:
            if (r5 >= r3) goto L6f
            rf.l r6 = r0.f54921j
            android.widget.LinearLayout r7 = r6.f75066b
            android.view.View r7 = r7.getChildAt(r5)
            android.widget.LinearLayout r8 = r6.f75066b
            r8.removeView(r7)
            android.widget.LinearLayout r7 = r6.f75066b
            int r7 = r7.getChildCount()
            if (r7 <= 0) goto L61
            goto L6c
        L61:
            com.google.android.material.internal.NavigationMenuView r7 = r6.f75064a
            int r6 = r6.f75067b0
            int r8 = r7.getPaddingBottom()
            r7.setPadding(r1, r6, r1, r8)
        L6c:
            int r5 = r5 + 1
            goto L49
        L6f:
            android.view.Menu r3 = r0.getMenu()
            java.lang.String r5 = "getMenu(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            int r3 = r3.size()
            int r3 = r3 - r4
        L7d:
            r4 = -1
            if (r4 >= r3) goto La3
            android.view.Menu r4 = r0.getMenu()
            kotlin.jvm.internal.l.f(r4, r5)
            android.view.MenuItem r6 = r4.getItem(r3)
            if (r6 == 0) goto L97
            int r6 = r6.getItemId()
            r4.removeItem(r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L98
        L97:
            r4 = r2
        L98:
            if (r4 == 0) goto L9d
            int r3 = r3 + (-1)
            goto L7d
        L9d:
            java.lang.IndexOutOfBoundsException r9 = new java.lang.IndexOutOfBoundsException
            r9.<init>()
            throw r9
        La3:
            int r3 = r0.getChildCount()
            if (r3 == 0) goto Lc0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r1 == 0) goto Lc0
            com.apple.android.music.common.fragment.p r1 = r9.f41446e
            if (r1 == 0) goto Lc0
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            if (r0 == 0) goto Lc0
            r0.v(r1)
        Lc0:
            java.util.ArrayList r0 = r9.f41447f
            r0.clear()
            r9.f41446e = r2
            r9.f41439M = r2
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.player.fragment.PlayerMainFragment r0 = r0.q1()
            if (r0 == 0) goto Ld
            r0.r1()
            return
        Ld:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r5, android.os.Bundle r6) {
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onViewCreated(r5, r6)
            q8.Q4 r6 = r4.f41442a
            java.lang.String r0 = "binding"
            r1 = 0
            if (r6 == 0) goto La9
            p1.i1$c r2 = p1.i1.c.f67935a
            androidx.compose.ui.platform.ComposeView r6 = r6.f70872e0
            r6.setViewCompositionStrategy(r2)
            H0.h r2 = com.apple.android.music.common.fragment.C3465b.f41535b
            r6.setContent(r2)
            q8.Q4 r6 = r4.f41442a
            if (r6 == 0) goto La5
            androidx.fragment.app.t r0 = r4.requireActivity()
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r2 = "getDecorView(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            com.apple.android.music.common.fragment.h r2 = new com.apple.android.music.common.fragment.h
            r3 = 0
            r2.<init>(r6, r3, r0)
            eightbitlab.com.blurview.BlurView r0 = r6.f70866Y
            if (r0 == 0) goto L3d
            r2.invoke(r0)
        L3d:
            eightbitlab.com.blurview.BlurView r0 = r6.f70873f0
            if (r0 == 0) goto L44
            r2.invoke(r0)
        L44:
            java.lang.String r0 = "miniPlayerBlur"
            eightbitlab.com.blurview.BlurView r6 = r6.f70869b0
            kotlin.jvm.internal.l.f(r6, r0)
            r2.invoke(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r4.r1()
            androidx.lifecycle.MutableLiveData r6 = r6.getFloatingElementColorScheme()
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            O4.v r2 = new O4.v
            r3 = 1
            r2.<init>(r4, r3, r5)
            com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r6.observe(r0, r3)
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            androidx.lifecycle.x r6 = E.a.g(r6)
            com.apple.android.music.common.fragment.v r2 = new com.apple.android.music.common.fragment.v
            r2.<init>(r4, r5, r1)
            r5 = 3
            Nj.C1699g.c(r6, r1, r1, r2, r5)
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r6, r0)
            androidx.lifecycle.x r6 = E.a.g(r6)
            com.apple.android.music.common.fragment.MusicContentFragment$p r2 = new com.apple.android.music.common.fragment.MusicContentFragment$p
            r2.<init>(r4, r1)
            Nj.C1699g.c(r6, r1, r1, r2, r5)
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r6, r0)
            androidx.lifecycle.x r6 = E.a.g(r6)
            com.apple.android.music.common.fragment.MusicContentFragment$q r0 = new com.apple.android.music.common.fragment.MusicContentFragment$q
            r0.<init>(r4, r1)
            Nj.C1699g.c(r6, r1, r1, r0, r5)
            return
        La5:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        La9:
            kotlin.jvm.internal.l.m(r0)
            throw r1
    }

    public final void p1() {
            r4 = this;
            boolean r0 = r4.n1()
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = r4.q1()
            r2 = 0
            if (r1 == 0) goto L16
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.fragment.PlayerMainFragment$l> r1 = r1.f46642X
            if (r1 == 0) goto L16
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = (com.apple.android.music.player.fragment.PlayerMainFragment.l) r1
            goto L17
        L16:
            r1 = r2
        L17:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
            if (r1 == r3) goto L3d
            if (r0 == 0) goto L34
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.common.fragment.MusicContentFragment$h r1 = new com.apple.android.music.common.fragment.MusicContentFragment$h
            r1.<init>(r4, r2)
            r4 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r4)
            goto L3d
        L34:
            com.apple.android.music.player.fragment.PlayerMainFragment r4 = r4.q1()
            if (r4 == 0) goto L3d
            r4.s1(r3, r2)
        L3d:
            W7.d.a()
            return
    }

    public final com.apple.android.music.player.fragment.PlayerMainFragment q1() {
            r1 = this;
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            r0 = 2131364037(0x7f0a08c5, float:1.83479E38)
            androidx.fragment.app.o r1 = r1.D(r0)
            boolean r0 = r1 instanceof com.apple.android.music.player.fragment.PlayerMainFragment
            if (r0 == 0) goto L12
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = (com.apple.android.music.player.fragment.PlayerMainFragment) r1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.common.MainActivityViewModel r1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f41452x
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            return r0
    }

    public final com.apple.android.music.common.NavTabsViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f41453y
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.NavTabsViewModel r0 = (com.apple.android.music.common.NavTabsViewModel) r0
            return r0
    }
}
