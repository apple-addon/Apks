package com.apple.android.music.replay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/replay/ReplayFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "Lcom/apple/android/music/replay/a$c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayFragment extends com.google.android.material.bottomsheet.c implements com.apple.android.music.replay.ReplayViewModel.b, com.apple.android.music.replay.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.d f48335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.replay.a f48336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f48340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.actionsheet.DialogC3430v> f48341g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.apple.android.music.replay.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48342a;

        public a(com.apple.android.music.replay.ReplayFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f48342a = r1
                return
        }

        @Override // com.apple.android.music.replay.a.d
        public final void a(int r1) {
                r0 = this;
                com.apple.android.music.replay.ReplayFragment r0 = r0.f48342a
                r0.f48338d = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.webkit.WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final android.graphics.Bitmap getDefaultVideoPoster() {
                r2 = this;
                r2 = 1
                android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r2, r2, r0)
                java.lang.String r0 = "createBitmap(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                android.graphics.Canvas r0 = new android.graphics.Canvas
                r0.<init>(r2)
                r1 = 0
                r0.drawColor(r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayFragment$onCreateView$4$1", f = "ReplayFragment.kt", l = {133}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48344b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48345a;

            public a(com.apple.android.music.replay.ReplayFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f48345a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.String r1 = (java.lang.String) r1
                    com.apple.android.music.replay.ReplayFragment r0 = r0.f48345a
                    com.apple.android.music.replay.a r0 = r0.f48336b
                    if (r0 == 0) goto L10
                    com.apple.android.music.mli.c r2 = new com.apple.android.music.mli.c
                    r2.<init>()
                    r0.evaluateJavascript(r1, r2)
                L10:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public c(com.apple.android.music.replay.ReplayFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replay.ReplayFragment.c> r2) {
                r0 = this;
                r0.f48344b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.replay.ReplayFragment$c r1 = new com.apple.android.music.replay.ReplayFragment$c
                com.apple.android.music.replay.ReplayFragment r0 = r0.f48344b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replay.ReplayFragment$c r0 = (com.apple.android.music.replay.ReplayFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f48343a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L34
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.replay.ReplayFragment r5 = r4.f48344b
                com.apple.android.music.replay.ReplayViewModel r1 = r5.d1()
                Pj.v r1 = r1.getPostJsChannel()
                Qj.c r1 = com.apple.android.music.library3.Q0.D(r1)
                com.apple.android.music.replay.ReplayFragment$c$a r3 = new com.apple.android.music.replay.ReplayFragment$c$a
                r3.<init>(r5)
                r4.f48343a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f48346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48347b;

        public d(com.apple.android.music.replay.ReplayFragment r2) {
                r1 = this;
                r1.<init>()
                r1.f48347b = r2
                android.os.Handler r2 = new android.os.Handler
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                r2.<init>(r0)
                r1.f48346a = r2
                return
        }

        @android.webkit.JavascriptInterface
        public final void dismissWebSheet() {
                r0 = this;
                com.apple.android.music.replay.ReplayFragment r0 = r0.f48347b
                r0.a()
                return
        }

        @android.webkit.JavascriptInterface
        public final void lookupMediaWithURL(java.lang.String r4, java.lang.String r5) {
                r3 = this;
                java.lang.String r0 = "requestURL"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "callbackFn"
                kotlin.jvm.internal.l.g(r5, r0)
                android.os.Handler r0 = r3.f48346a
                com.apple.android.music.player.d r1 = new com.apple.android.music.player.d
                com.apple.android.music.replay.ReplayFragment r3 = r3.f48347b
                r2 = 1
                r1.<init>(r3, r4, r5, r2)
                r0.post(r1)
                return
        }

        @android.webkit.JavascriptInterface
        public final void openURLInApp(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.replay.ReplayFragment r1 = r1.f48347b
                com.apple.android.music.replay.ReplayViewModel r1 = r1.d1()
                r1.openURLInApp(r2)
                return
        }

        @android.webkit.JavascriptInterface
        public final void openURLInBrowser(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.replay.ReplayFragment r1 = r1.f48347b
                com.apple.android.music.replay.ReplayViewModel r1 = r1.d1()
                r1.openURLInBrowser(r2)
                return
        }

        @android.webkit.JavascriptInterface
        public final void shareFromReplayWeb(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "base64EncodedString"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.replay.ReplayFragment r1 = r1.f48347b
                com.apple.android.music.replay.ReplayViewModel r1 = r1.d1()
                r1.shareFromWebView(r2, r3, r4)
                return
        }

        @android.webkit.JavascriptInterface
        public final void shareMetricsDataForReplayWeb(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "callbackFn"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.replay.ReplayFragment r1 = r1.f48347b
                com.apple.android.music.replay.ReplayViewModel r1 = r1.d1()
                r1.shareMetricsData(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f48348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48349b;

        public e(android.view.View r1, com.apple.android.music.replay.ReplayFragment r2) {
                r0 = this;
                r0.<init>()
                r0.f48348a = r1
                r0.f48349b = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
                r0.<init>()
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
                r1.<init>()
                com.apple.android.music.replay.ReplayFragment r5 = r5.f48349b
                androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                androidx.lifecycle.x r2 = E.a.g(r2)
                com.apple.android.music.replay.ReplayFragment$f r3 = new com.apple.android.music.replay.ReplayFragment$f
                r4 = 0
                r3.<init>(r0, r5, r1, r4)
                r5 = 3
                Nj.C1699g.c(r2, r4, r4, r3, r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayFragment$onViewCreated$1$1", f = "ReplayFragment.kt", l = {215}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f48350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> f48352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior.c> f48354e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48355a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> f48356b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior.c> f48357c;

            public a(com.apple.android.music.replay.ReplayFragment r1, kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> r2, kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior.c> r3) {
                    r0 = this;
                    r0.f48355a = r1
                    r0.f48356b = r2
                    r0.f48357c = r3
                    r0.<init>()
                    return
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void b(android.view.View r1, float r2) {
                    r0 = this;
                    return
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void c(android.view.View r3, int r4) {
                    r2 = this;
                    kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r3 = r2.f48356b
                    com.apple.android.music.replay.ReplayFragment r0 = r2.f48355a
                    r1 = 1
                    if (r4 != r1) goto L1a
                    int r1 = r0.f48338d
                    if (r1 <= 0) goto L1a
                    T r2 = r3.f62969a
                    com.apple.android.music.common.actionsheet.v r2 = (com.apple.android.music.common.actionsheet.DialogC3430v) r2
                    if (r2 == 0) goto L35
                    com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r2 = r2.f41127U
                    if (r2 == 0) goto L35
                    r3 = 3
                    r2.M(r3)
                    return
                L1a:
                    r1 = 5
                    if (r4 != r1) goto L35
                    kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r2 = r2.f48357c
                    T r2 = r2.f62969a
                    com.google.android.material.bottomsheet.BottomSheetBehavior$c r2 = (com.google.android.material.bottomsheet.BottomSheetBehavior.c) r2
                    if (r2 == 0) goto L32
                    T r3 = r3.f62969a
                    com.apple.android.music.common.actionsheet.v r3 = (com.apple.android.music.common.actionsheet.DialogC3430v) r3
                    if (r3 == 0) goto L32
                    com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r3 = r3.f41127U
                    if (r3 == 0) goto L32
                    r3.I(r2)
                L32:
                    r0.a()
                L35:
                    return
            }
        }

        public f(kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.DialogC3430v> r1, com.apple.android.music.replay.ReplayFragment r2, kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior.c> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.replay.ReplayFragment.f> r4) {
                r0 = this;
                r0.f48352c = r1
                r0.f48353d = r2
                r0.f48354e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.replay.ReplayFragment$f r3 = new com.apple.android.music.replay.ReplayFragment$f
                com.apple.android.music.replay.ReplayFragment r0 = r2.f48353d
                kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r1 = r2.f48354e
                kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r2 = r2.f48352c
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replay.ReplayFragment$f r0 = (com.apple.android.music.replay.ReplayFragment.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f48351b
                com.apple.android.music.replay.ReplayFragment r2 = r5.f48353d
                kotlin.jvm.internal.F<com.apple.android.music.common.actionsheet.v> r3 = r5.f48352c
                r4 = 1
                if (r1 == 0) goto L1b
                if (r1 != r4) goto L13
                kotlin.jvm.internal.F r0 = r5.f48350a
                p020ai.r.b(r6)
                goto L30
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1b:
                p020ai.r.b(r6)
                androidx.lifecycle.MutableLiveData<com.apple.android.music.common.actionsheet.v> r6 = r2.f48341g
                androidx.lifecycle.C r1 = r2.getViewLifecycleOwner()
                r5.f48350a = r3
                r5.f48351b = r4
                java.lang.Object r6 = com.apple.android.music.common.views.G.g(r6, r1, r5)
                if (r6 != r0) goto L2f
                return r0
            L2f:
                r0 = r3
            L30:
                r0.f62969a = r6
                com.apple.android.music.replay.ReplayFragment$f$a r6 = new com.apple.android.music.replay.ReplayFragment$f$a
                kotlin.jvm.internal.F<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r5 = r5.f48354e
                r6.<init>(r2, r3, r5)
                T r0 = r3.f62969a
                com.apple.android.music.common.actionsheet.v r0 = (com.apple.android.music.common.actionsheet.DialogC3430v) r0
                if (r0 == 0) goto L46
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r0.f41127U
                if (r0 == 0) goto L46
                r0.x(r6)
            L46:
                r5.f62969a = r6
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48358a;

        public g(com.apple.android.music.replay.ReplayFragment r1) {
                r0 = this;
                r0.f48358a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.replay.ReplayFragment r0 = r0.f48358a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment.g f48359a;

        public h(com.apple.android.music.replay.ReplayFragment.g r1) {
                r0 = this;
                r0.f48359a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.replay.ReplayFragment$g r0 = r0.f48359a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48360a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f48360a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48360a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48361a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f48361a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48361a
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
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayFragment f48362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48363b;

        public k(com.apple.android.music.replay.ReplayFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f48362a = r1
                r0.f48363b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f48363b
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
                com.apple.android.music.replay.ReplayFragment r2 = r2.f48362a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public ReplayFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.replay.ReplayFragment$g r0 = new com.apple.android.music.replay.ReplayFragment$g
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.replay.ReplayFragment$h r2 = new com.apple.android.music.replay.ReplayFragment$h
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.replay.ReplayViewModel> r2 = com.apple.android.music.replay.ReplayViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.replay.ReplayFragment$i r2 = new com.apple.android.music.replay.ReplayFragment$i
            r2.<init>(r0)
            com.apple.android.music.replay.ReplayFragment$j r3 = new com.apple.android.music.replay.ReplayFragment$j
            r3.<init>(r0)
            com.apple.android.music.replay.ReplayFragment$k r4 = new com.apple.android.music.replay.ReplayFragment$k
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f48337c = r0
            r0 = 1
            r5.f48339e = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r5.f48341g = r0
            return
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void J(java.lang.String r10) {
            r9 = this;
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            J3.p r1 = new J3.p
            r2 = 1
            r1.<init>(r9, r2)
            r0.post(r1)
            int r0 = r10.length()
            if (r0 != 0) goto L19
            return
        L19:
            android.net.Uri r0 = android.net.Uri.parse(r10)
            com.apple.android.music.utils.d1 r1 = new com.apple.android.music.utils.d1
            r1.<init>()
            android.content.UriMatcher r1 = r1.f51245a
            int r1 = r1.match(r0)
            r2 = -1
            if (r1 != r2) goto L54
            java.lang.String r1 = r0.getPath()
            r3 = 0
        L30:
            java.util.regex.Pattern[] r4 = com.apple.android.music.utils.d1.f51244b
            int r5 = r4.length
            if (r3 >= r5) goto L53
            r4 = r4[r3]
            java.util.regex.Matcher r4 = r4.matcher(r1)
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            boolean r6 = r4.find()
            if (r6 == 0) goto L50
            com.apple.android.music.utils.d1.a(r3, r4, r5)
            java.lang.String r1 = "page_code"
            int r1 = r5.getInt(r1)
            goto L54
        L50:
            int r3 = r3 + 1
            goto L30
        L53:
            r1 = r2
        L54:
            if (r1 == r2) goto L8a
            r2 = 14
            if (r1 == r2) goto L5e
            com.apple.android.music.utils.ExtensionsKt.w(r9)
            goto L8a
        L5e:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.util.List r0 = r0.getPathSegments()
            java.lang.String r1 = "getPathSegments(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p042bi.v.l0(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "adamId"
            r5.putString(r1, r0)
            java.lang.String r0 = "url"
            r5.putString(r0, r10)
            O4.w r3 = E1.M.g(r9)
            r6 = 0
            r7 = 0
            r4 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r8 = 12
            M9.p.p(r3, r4, r5, r6, r7, r8)
        L8a:
            com.apple.android.music.utils.ExtensionsKt.w(r9)
            return
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void R(java.lang.String r2) {
            r1 = this;
            u.a$d r0 = new u.a$d
            r0.<init>()
            u.a r0 = r0.a()
            android.content.Context r1 = r1.getContext()
            if (r1 == 0) goto L16
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r0.a(r1, r2)
        L16:
            return
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void a() {
            r3 = this;
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            R1.a r1 = new R1.a
            r2 = 7
            r1.<init>(r3, r2)
            r0.post(r1)
            boolean r0 = r3.f48340f
            if (r0 == 0) goto L1e
            androidx.fragment.app.t r3 = r3.getActivity()
            r0 = 0
            com.apple.android.music.player.L0.R(r3, r0)
        L1e:
            return
    }

    @Override // com.apple.android.music.replay.a.c
    public final void b() {
            r7 = this;
            va.b r0 = new va.b
            r0.<init>(r7)
            r1 = 2132018923(0x7f1406eb, float:1.9676166E38)
            java.lang.String r1 = r7.getString(r1)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r3 = 2132018926(0x7f1406ee, float:1.9676172E38)
            java.lang.String r3 = r7.getString(r3)
            kotlin.jvm.internal.l.f(r3, r2)
            r4 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r4 = r7.getString(r4)
            kotlin.jvm.internal.l.f(r4, r2)
            android.content.Context r2 = r7.getContext()
            if (r2 == 0) goto L54
            androidx.appcompat.app.d r5 = r7.f48335a
            if (r5 == 0) goto L3d
            boolean r5 = r5.isShowing()
            r6 = 1
            if (r5 != r6) goto L3d
            androidx.appcompat.app.d r5 = r7.f48335a
            if (r5 == 0) goto L3d
            r5.dismiss()
        L3d:
            androidx.appcompat.app.d$a r5 = new androidx.appcompat.app.d$a
            r5.<init>(r2)
            androidx.appcompat.app.d$a r1 = r5.setTitle(r1)
            androidx.appcompat.app.AlertController$b r2 = r1.f29340a
            r2.f29317f = r3
            r1.c(r4, r0)
            androidx.appcompat.app.d r0 = r1.d()
            r7.f48335a = r0
            return
        L54:
            r7 = 0
            r1 = -1
            r0.onClick(r7, r1)
            return
    }

    public final com.apple.android.music.replay.ReplayViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48337c
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.replay.ReplayViewModel r0 = (com.apple.android.music.replay.ReplayViewModel) r0
            return r0
    }

    public final void e1() {
            r2 = this;
            com.apple.android.music.replay.a r0 = r2.f48336b
            if (r0 == 0) goto L9
            java.lang.String r1 = "ReplayBridge"
            r0.removeJavascriptInterface(r1)
        L9:
            com.apple.android.music.replay.a r0 = r2.f48336b
            if (r0 == 0) goto L12
            java.lang.String r1 = "about:blank"
            r0.loadUrl(r1)
        L12:
            com.apple.android.music.replay.a r0 = r2.f48336b
            if (r0 == 0) goto L1a
            r1 = 0
            r0.setTag(r1)
        L1a:
            com.apple.android.music.replay.a r0 = r2.f48336b
            if (r0 == 0) goto L21
            r0.clearHistory()
        L21:
            com.apple.android.music.replay.a r0 = r2.f48336b
            if (r0 == 0) goto L28
            r0.removeAllViews()
        L28:
            com.apple.android.music.replay.a r2 = r2.f48336b
            if (r2 == 0) goto L2f
            r2.destroy()
        L2f:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L10
            java.lang.String r0 = "intent_key_media_playback_requires_user_gesture"
            boolean r2 = r2.getBoolean(r0)
            goto L11
        L10:
            r2 = 1
        L11:
            r1.f48339e = r2
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L20
            java.lang.String r0 = "intent_key_disable_screen_timeout"
            boolean r2 = r2.getBoolean(r0)
            goto L21
        L20:
            r2 = 0
        L21:
            r1.f48340f = r2
            return
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            com.apple.android.music.common.actionsheet.v r3 = new com.apple.android.music.common.actionsheet.v
            android.content.Context r0 = r2.requireContext()
            int r1 = r2.getTheme()
            r3.<init>(r0, r1)
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r3.f41125Q = r1
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.f41126T = r1
            r3.setCanceledOnTouchOutside(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.actionsheet.v> r2 = r2.f48341g
            r2.setValue(r3)
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r7 = "inflater"
            kotlin.jvm.internal.l.g(r5, r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131559727(0x7f0d052f, float:1.8744806E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            q8.Ub r5 = (p338q8.Ub) r5
            com.apple.android.music.replay.a r6 = r4.f48336b
            if (r6 != 0) goto L26
            com.apple.android.music.replay.a r6 = new com.apple.android.music.replay.a
            android.content.Context r7 = r4.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            r6.<init>(r7)
            r4.f48336b = r6
            goto L31
        L26:
            java.util.LinkedHashSet r6 = r6.f48382b
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L31
            r6.clear()
        L31:
            com.apple.android.music.replay.a r6 = r4.f48336b
            if (r6 == 0) goto L40
            android.webkit.WebSettings r6 = r6.getSettings()
            if (r6 == 0) goto L40
            boolean r7 = r4.f48339e
            r6.setMediaPlaybackRequiresUserGesture(r7)
        L40:
            com.apple.android.music.replay.a r6 = r4.f48336b
            if (r6 == 0) goto L51
            java.util.LinkedHashSet r7 = r6.f48382b
            monitor-enter(r7)
            java.util.LinkedHashSet r6 = r6.f48382b     // Catch: java.lang.Throwable -> L4e
            r6.add(r4)     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r7)
            goto L51
        L4e:
            r4 = move-exception
            monitor-exit(r7)
            throw r4
        L51:
            com.apple.android.music.replay.a r6 = r4.f48336b
            if (r6 == 0) goto L5d
            com.apple.android.music.replay.ReplayFragment$a r7 = new com.apple.android.music.replay.ReplayFragment$a
            r7.<init>(r4)
            r6.setOnScrollChangedCallback(r7)
        L5d:
            com.apple.android.music.replay.ReplayViewModel r6 = r4.d1()
            r6.setCallbacks(r4)
            com.apple.android.music.replay.a r6 = r4.f48336b
            if (r6 == 0) goto L70
            com.apple.android.music.replay.ReplayFragment$b r7 = new com.apple.android.music.replay.ReplayFragment$b
            r7.<init>()
            r6.setWebChromeClient(r7)
        L70:
            android.widget.FrameLayout r6 = r5.f71260a0
            com.apple.android.music.replay.a r7 = r4.f48336b
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            r6.addView(r7, r0)
            android.widget.FrameLayout r6 = r5.f71259Z
            va.a r7 = new va.a
            r7.<init>(r4)
            r6.setOnClickListener(r7)
            android.os.Bundle r6 = r4.getArguments()
            if (r6 == 0) goto L95
            java.lang.String r7 = "metrics_page_url"
            java.lang.String r6 = r6.getString(r7)
            if (r6 != 0) goto L97
        L95:
            java.lang.String r6 = ""
        L97:
            com.apple.android.music.replay.a r7 = r4.f48336b
            if (r7 == 0) goto Lbf
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.replay.ReplayFragment$c r1 = new com.apple.android.music.replay.ReplayFragment$c
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            r7.loadUrl(r6)
            com.apple.android.music.replay.ReplayFragment$d r6 = new com.apple.android.music.replay.ReplayFragment$d
            r6.<init>(r4)
            java.lang.String r4 = "ReplayBridge"
            r7.addJavascriptInterface(r6, r4)
        Lbf:
            android.view.View r4 = r5.f30564d
            java.lang.String r6 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            C3.J r6 = new C3.J
            r6.<init>()
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            x2.E.d.m(r4, r6)
            android.view.View r4 = r5.f30564d
            java.lang.String r5 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @android.annotation.SuppressLint({"ResourceType"})
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.replay.ReplayFragment$e r3 = new com.apple.android.music.replay.ReplayFragment$e
            r3.<init>(r2, r1)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r2, r3)
            boolean r2 = r1.f48340f
            if (r2 == 0) goto L1c
            androidx.fragment.app.t r1 = r1.getActivity()
            r2 = 1
            com.apple.android.music.player.L0.R(r1, r2)
        L1c:
            return
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void s0(android.graphics.Bitmap r6) {
            r5 = this;
            android.content.Context r0 = r5.getContext()
            r1 = 0
            if (r0 == 0) goto Lc
            android.content.ContentResolver r0 = r0.getContentResolver()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = "IMG_"
            java.lang.String r2 = C3.J.b(r2, r4)
            java.lang.String r6 = android.provider.MediaStore.Images.Media.insertImage(r0, r6, r2, r1)
            java.lang.String r0 = "insertImage(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            android.net.Uri r6 = android.net.Uri.parse(r6)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.SEND"
            r0.<init>(r1)
            java.lang.String r1 = "image/png"
            r0.setType(r1)
            java.lang.String r1 = "android.intent.extra.STREAM"
            r0.putExtra(r1, r6)
            java.lang.String r6 = "Share"
            android.content.Intent r6 = android.content.Intent.createChooser(r0, r6)
            r5.startActivity(r6)
            return
    }

    @Override // com.apple.android.music.replay.ReplayViewModel.b
    public final void w0(android.net.Uri r3) {
            r2 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.SEND"
            r0.<init>(r1)
            java.lang.String r1 = "video/mp4"
            r0.setType(r1)
            java.lang.String r1 = "android.intent.extra.STREAM"
            r0.putExtra(r1, r3)
            r3 = 1
            r0.addFlags(r3)
            java.lang.String r3 = "Share"
            android.content.Intent r3 = android.content.Intent.createChooser(r0, r3)
            r2.startActivity(r3)
            return
    }
}
