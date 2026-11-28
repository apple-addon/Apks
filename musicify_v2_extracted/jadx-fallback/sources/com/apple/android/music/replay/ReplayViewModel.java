package com.apple.android.music.replay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 22\u00020\u0001:\u0003345B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001aR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/apple/android/music/replay/ReplayViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "getDevToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payload", "callbackFn", "", "callBridgeReply", "(Ljava/lang/String;Ljava/lang/String;)V", "js", "getJSParameter", "(Ljava/lang/String;)Ljava/lang/String;", "url", "fetchPageData", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "callback", "setCallbacks", "(Lcom/apple/android/music/replay/ReplayViewModel$b;)V", "close", "()V", "openURLInApp", "(Ljava/lang/String;)V", "openURLInBrowser", "base64String", "type", "shareFromWebView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "shareMetricsData", "LPj/h;", "_postJsChannel", "LPj/h;", "LPj/v;", "postJsChannel", "LPj/v;", "getPostJsChannel", "()LPj/v;", "Lcom/apple/android/music/replay/ReplayViewModel$b;", "devToken", "Ljava/lang/String;", "LB9/a;", "tokenProvider", "LB9/a;", "LNj/D;", "exceptionHandler", "LNj/D;", "Companion", "a", "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.replay.ReplayViewModel.a Companion = null;
    private static final java.lang.String TAG = "ReplayViewModel";
    private final Pj.h<java.lang.String> _postJsChannel;
    private com.apple.android.music.replay.ReplayViewModel.b callback;
    private java.lang.String devToken;
    private final Nj.D exceptionHandler;
    private final Pj.v<java.lang.String> postJsChannel;
    private B9.a tokenProvider;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void J(java.lang.String r1);

        void R(java.lang.String r1);

        void a();

        void s0(android.graphics.Bitmap r1);

        void w0(android.net.Uri r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.apple.android.music.replay.ReplayViewModel.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.replay.ReplayViewModel.c[] $VALUES = null;
        public static final com.apple.android.music.replay.ReplayViewModel.c IMAGE = null;
        public static final com.apple.android.music.replay.ReplayViewModel.c VIDEO = null;
        private final java.lang.String value;

        static {
                com.apple.android.music.replay.ReplayViewModel$c r0 = new com.apple.android.music.replay.ReplayViewModel$c
                java.lang.String r1 = "image"
                java.lang.String r2 = "IMAGE"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.replay.ReplayViewModel.c.IMAGE = r0
                com.apple.android.music.replay.ReplayViewModel$c r1 = new com.apple.android.music.replay.ReplayViewModel$c
                java.lang.String r2 = "video"
                java.lang.String r3 = "VIDEO"
                r4 = 1
                r1.<init>(r3, r4, r2)
                com.apple.android.music.replay.ReplayViewModel.c.VIDEO = r1
                com.apple.android.music.replay.ReplayViewModel$c[] r0 = new com.apple.android.music.replay.ReplayViewModel.c[]{r0, r1}
                com.apple.android.music.replay.ReplayViewModel.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.replay.ReplayViewModel.c.$ENTRIES = r0
                return
        }

        public c(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.replay.ReplayViewModel.c valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.replay.ReplayViewModel$c> r0 = com.apple.android.music.replay.ReplayViewModel.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.replay.ReplayViewModel$c r1 = (com.apple.android.music.replay.ReplayViewModel.c) r1
                return r1
        }

        public static com.apple.android.music.replay.ReplayViewModel.c[] values() {
                com.apple.android.music.replay.ReplayViewModel$c[] r0 = com.apple.android.music.replay.ReplayViewModel.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.replay.ReplayViewModel$c[] r0 = (com.apple.android.music.replay.ReplayViewModel.c[]) r0
                return r0
        }

        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel$callBridgeReply$1", f = "ReplayViewModel.kt", l = {170}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayViewModel f48365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48366c;

        public d(com.apple.android.music.replay.ReplayViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.replay.ReplayViewModel.d> r3) {
                r0 = this;
                r0.f48365b = r1
                r0.f48366c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.replay.ReplayViewModel$d r2 = new com.apple.android.music.replay.ReplayViewModel$d
                com.apple.android.music.replay.ReplayViewModel r0 = r1.f48365b
                java.lang.String r1 = r1.f48366c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replay.ReplayViewModel$d r0 = (com.apple.android.music.replay.ReplayViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48364a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.replay.ReplayViewModel r4 = r3.f48365b
                Pj.h r4 = com.apple.android.music.replay.ReplayViewModel.access$get_postJsChannel$p(r4)
                r3.f48364a = r2
                java.lang.String r1 = r3.f48366c
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel$fetchPageData$1", f = "ReplayViewModel.kt", l = {54, 55}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayViewModel f48368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48370d;

        public e(com.apple.android.music.replay.ReplayViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.replay.ReplayViewModel.e> r4) {
                r0 = this;
                r0.f48368b = r1
                r0.f48369c = r2
                r0.f48370d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.replay.ReplayViewModel$e r3 = new com.apple.android.music.replay.ReplayViewModel$e
                java.lang.String r0 = r2.f48369c
                java.lang.String r1 = r2.f48370d
                com.apple.android.music.replay.ReplayViewModel r2 = r2.f48368b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replay.ReplayViewModel$e r0 = (com.apple.android.music.replay.ReplayViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f48367a
                com.apple.android.music.replay.ReplayViewModel r2 = r5.f48368b
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L3f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2a
            L1e:
                p020ai.r.b(r6)
                r5.f48367a = r4
                java.lang.Object r6 = com.apple.android.music.replay.ReplayViewModel.access$getDevToken(r2, r5)
                if (r6 != r0) goto L2a
                goto L3e
            L2a:
                java.lang.String r6 = (java.lang.String) r6
                if (r6 != 0) goto L31
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L31:
                D1.v.e()
                r5.f48367a = r3
                java.lang.String r1 = r5.f48369c
                java.lang.Object r6 = Jb.b.a(r1, r6, r5)
                if (r6 != r0) goto L3f
            L3e:
                return r0
            L3f:
                java.lang.String r6 = (java.lang.String) r6
                java.lang.String r5 = r5.f48370d
                com.apple.android.music.replay.ReplayViewModel.access$callBridgeReply(r2, r6, r5)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel", f = "ReplayViewModel.kt", l = {68}, m = "getDevToken")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.replay.ReplayViewModel f48371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.replay.ReplayViewModel f48372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayViewModel f48374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48375e;

        public f(com.apple.android.music.replay.ReplayViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replay.ReplayViewModel.f> r2) {
                r0 = this;
                r0.f48374d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48373c = r2
                int r2 = r1.f48375e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48375e = r2
                com.apple.android.music.replay.ReplayViewModel r2 = r1.f48374d
                java.lang.Object r1 = com.apple.android.music.replay.ReplayViewModel.access$getDevToken(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replay.ReplayViewModel$shareFromWebView$1", f = "ReplayViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replay.ReplayViewModel f48378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48379d;

        public g(java.lang.String r1, java.lang.String r2, com.apple.android.music.replay.ReplayViewModel r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.replay.ReplayViewModel.g> r5) {
                r0 = this;
                r0.f48376a = r1
                r0.f48377b = r2
                r0.f48378c = r3
                r0.f48379d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.replay.ReplayViewModel$g r0 = new com.apple.android.music.replay.ReplayViewModel$g
                com.apple.android.music.replay.ReplayViewModel r3 = r6.f48378c
                java.lang.String r4 = r6.f48379d
                java.lang.String r1 = r6.f48376a
                java.lang.String r2 = r6.f48377b
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replay.ReplayViewModel$g r0 = (com.apple.android.music.replay.ReplayViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                java.lang.String r0 = r7.f48376a
                java.lang.String r1 = "REPLAY_SHARE_VIDEO_"
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r8)
                com.apple.android.music.replay.ReplayViewModel$c r8 = com.apple.android.music.replay.ReplayViewModel.c.IMAGE     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r8 = r8.a()     // Catch: java.lang.IllegalArgumentException -> Lb3
                boolean r8 = r0.equals(r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r2 = r7.f48377b
                com.apple.android.music.replay.ReplayViewModel r7 = r7.f48378c
                java.lang.String r3 = "decode(...)"
                r4 = 0
                if (r8 == 0) goto L38
                byte[] r8 = android.util.Base64.decode(r2, r4)     // Catch: java.lang.IllegalArgumentException -> Lb3
                kotlin.jvm.internal.l.f(r8, r3)     // Catch: java.lang.IllegalArgumentException -> Lb3
                int r0 = r8.length     // Catch: java.lang.IllegalArgumentException -> Lb3
                android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeByteArray(r8, r4, r0)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r0 = "decodeByteArray(...)"
                kotlin.jvm.internal.l.f(r8, r0)     // Catch: java.lang.IllegalArgumentException -> Lb3
                com.apple.android.music.replay.ReplayViewModel$b r7 = com.apple.android.music.replay.ReplayViewModel.access$getCallback$p(r7)     // Catch: java.lang.IllegalArgumentException -> Lb3
                if (r7 == 0) goto Lba
                r7.s0(r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                goto Lba
            L38:
                com.apple.android.music.replay.ReplayViewModel$c r8 = com.apple.android.music.replay.ReplayViewModel.c.VIDEO     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r8 = r8.a()     // Catch: java.lang.IllegalArgumentException -> Lb3
                boolean r8 = r0.equals(r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                if (r8 == 0) goto Lba
                byte[] r8 = android.util.Base64.decode(r2, r4)     // Catch: java.lang.IllegalArgumentException -> Lb3
                kotlin.jvm.internal.l.f(r8, r3)     // Catch: java.lang.IllegalArgumentException -> Lb3
                android.app.Application r0 = r7.getApplication()     // Catch: java.lang.IllegalArgumentException -> Lb3
                android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.io.File r2 = new java.io.File     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.io.File r3 = r0.getExternalCacheDir()     // Catch: java.lang.IllegalArgumentException -> Lb3
                long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> Lb3
                r6.<init>(r1)     // Catch: java.lang.IllegalArgumentException -> Lb3
                r6.append(r4)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r1 = ".mp4"
                r6.append(r1)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r1 = r6.toString()     // Catch: java.lang.IllegalArgumentException -> Lb3
                r2.<init>(r3, r1)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L86 java.lang.IllegalArgumentException -> Lb3
                r1.<init>(r2)     // Catch: java.io.IOException -> L86 java.lang.IllegalArgumentException -> Lb3
                r1.write(r8)     // Catch: java.lang.Throwable -> L7f
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L7f
                r1.close()     // Catch: java.io.IOException -> L86 java.lang.IllegalArgumentException -> Lb3
                goto L8d
            L7f:
                r8 = move-exception
                throw r8     // Catch: java.lang.Throwable -> L81
            L81:
                r3 = move-exception
                Bd.c.g(r1, r8)     // Catch: java.io.IOException -> L86 java.lang.IllegalArgumentException -> Lb3
                throw r3     // Catch: java.io.IOException -> L86 java.lang.IllegalArgumentException -> Lb3
            L86:
                r8 = move-exception
                com.apple.android.music.replay.ReplayViewModel.access$getTAG$cp()     // Catch: java.lang.IllegalArgumentException -> Lb3
                r8.getMessage()     // Catch: java.lang.IllegalArgumentException -> Lb3
            L8d:
                java.lang.String r8 = r0.getPackageName()     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> Lb3
                r1.<init>()     // Catch: java.lang.IllegalArgumentException -> Lb3
                r1.append(r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r8 = ".provider"
                r1.append(r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                java.lang.String r8 = r1.toString()     // Catch: java.lang.IllegalArgumentException -> Lb3
                android.net.Uri r8 = androidx.core.content.FileProvider.d(r0, r2, r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                com.apple.android.music.replay.ReplayViewModel$b r7 = com.apple.android.music.replay.ReplayViewModel.access$getCallback$p(r7)     // Catch: java.lang.IllegalArgumentException -> Lb3
                if (r7 == 0) goto Lba
                kotlin.jvm.internal.l.d(r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                r7.w0(r8)     // Catch: java.lang.IllegalArgumentException -> Lb3
                goto Lba
            Lb3:
                r7 = move-exception
                com.apple.android.music.replay.ReplayViewModel.access$getTAG$cp()
                r7.getMessage()
            Lba:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.replay.ReplayViewModel.access$getTAG$cp()
                r2.getStackTrace()
                return
        }
    }

    static {
            com.apple.android.music.replay.ReplayViewModel$a r0 = new com.apple.android.music.replay.ReplayViewModel$a
            r0.<init>()
            com.apple.android.music.replay.ReplayViewModel.Companion = r0
            return
    }

    public ReplayViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r0 = 0
            r1 = 6
            Pj.c r3 = Pj.k.a(r3, r1, r0)
            r2._postJsChannel = r3
            r2.postJsChannel = r3
            B9.h r3 = new B9.h
            r3.<init>()
            r2.tokenProvider = r3
            Nj.D$a r3 = Nj.D.a.f13561a
            com.apple.android.music.replay.ReplayViewModel$h r0 = new com.apple.android.music.replay.ReplayViewModel$h
            r0.<init>(r3)
            r2.exceptionHandler = r0
            return
    }

    public static final /* synthetic */ void access$callBridgeReply(com.apple.android.music.replay.ReplayViewModel r0, java.lang.String r1, java.lang.String r2) {
            r0.callBridgeReply(r1, r2)
            return
    }

    public static final /* synthetic */ com.apple.android.music.replay.ReplayViewModel.b access$getCallback$p(com.apple.android.music.replay.ReplayViewModel r0) {
            com.apple.android.music.replay.ReplayViewModel$b r0 = r0.callback
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getDevToken(com.apple.android.music.replay.ReplayViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getDevToken(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.replay.ReplayViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Pj.h access$get_postJsChannel$p(com.apple.android.music.replay.ReplayViewModel r0) {
            Pj.h<java.lang.String> r0 = r0._postJsChannel
            return r0
    }

    private final void callBridgeReply(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r4 = r3.getJSParameter(r4)
            java.lang.String r0 = "javascript:"
            java.lang.String r1 = "('"
            java.lang.String r2 = "');"
            java.lang.String r4 = J3.C1344j.e(r0, r5, r1, r4, r2)
            u3.a r5 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.replay.ReplayViewModel$d r0 = new com.apple.android.music.replay.ReplayViewModel$d
            r1 = 0
            r0.<init>(r3, r4, r1)
            r3 = 3
            Nj.C1699g.c(r5, r1, r1, r0, r3)
            return
    }

    private final java.lang.Object getDevToken(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.replay.ReplayViewModel.f
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.replay.ReplayViewModel$f r0 = (com.apple.android.music.replay.ReplayViewModel.f) r0
            int r1 = r0.f48375e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48375e = r1
            goto L18
        L13:
            com.apple.android.music.replay.ReplayViewModel$f r0 = new com.apple.android.music.replay.ReplayViewModel$f
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f48373c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f48375e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            com.apple.android.music.replay.ReplayViewModel r4 = r0.f48372b
            com.apple.android.music.replay.ReplayViewModel r0 = r0.f48371a
            p020ai.r.b(r5)
            goto L4a
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r5)
            java.lang.String r5 = r4.devToken
            if (r5 != 0) goto L53
            B9.a r5 = r4.tokenProvider
            r0.f48371a = r4
            r0.f48372b = r4
            r0.f48375e = r3
            java.lang.Object r5 = r5.b(r0)
            if (r5 != r1) goto L49
            return r1
        L49:
            r0 = r4
        L4a:
            java.lang.String r1 = "Bearer "
            java.lang.String r5 = G4.A.b(r5, r1)
            r4.devToken = r5
            r4 = r0
        L53:
            java.lang.String r4 = r4.devToken
            return r4
    }

    private final java.lang.String getJSParameter(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "\\"
            java.lang.String r0 = "\\\\"
            java.lang.String r1 = Gj.w.B(r2, r1, r0)
            java.lang.String r2 = "'"
            java.lang.String r0 = "\\'"
            java.lang.String r1 = Gj.w.B(r1, r2, r0)
            return r1
    }

    public final void close() {
            r0 = this;
            com.apple.android.music.replay.ReplayViewModel$b r0 = r0.callback
            if (r0 == 0) goto L7
            r0.a()
        L7:
            return
    }

    public final void fetchPageData(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "callbackFn"
            kotlin.jvm.internal.l.g(r6, r0)
            if (r5 == 0) goto L1e
            int r0 = r5.length()
            if (r0 != 0) goto Le
            goto L1e
        Le:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D r1 = r4.exceptionHandler
            com.apple.android.music.replay.ReplayViewModel$e r2 = new com.apple.android.music.replay.ReplayViewModel$e
            r3 = 0
            r2.<init>(r4, r5, r6, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
        L1e:
            return
    }

    public final Pj.v<java.lang.String> getPostJsChannel() {
            r0 = this;
            Pj.v<java.lang.String> r0 = r0.postJsChannel
            return r0
    }

    public final void openURLInApp(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.replay.ReplayViewModel$b r1 = r1.callback
            if (r1 == 0) goto Lc
            r1.J(r2)
        Lc:
            return
    }

    public final void openURLInBrowser(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.replay.ReplayViewModel$b r1 = r1.callback
            if (r1 == 0) goto Lc
            r1.R(r2)
        Lc:
            return
    }

    public final void setCallbacks(com.apple.android.music.replay.ReplayViewModel.b r2) {
            r1 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.callback = r2
            return
    }

    public final void shareFromWebView(java.lang.String r8, java.lang.String r9, java.lang.String r10) {
            r7 = this;
            java.lang.String r0 = "base64String"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r9, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r7)
            com.apple.android.music.replay.ReplayViewModel$g r1 = new com.apple.android.music.replay.ReplayViewModel$g
            r6 = 0
            r4 = r7
            r3 = r8
            r2 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            return
    }

    public final void shareMetricsData(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "callbackFn"
            kotlin.jvm.internal.l.g(r4, r0)
            va.c r0 = new va.c
            r0.<init>()
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            long r1 = r1.dsid()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.f77583a = r1
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            boolean r1 = r1.isLoggedIn()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f77585c = r1
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.j()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f77584b = r1
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r1.d()
            java.lang.String r1 = r1.countryCodeOrDefault()
            r0.f77586d = r1
            java.lang.String r0 = com.apple.android.music.utils.B0.v(r0)
            r3.callBridgeReply(r0, r4)
            return
    }
}
