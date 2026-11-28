package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\u0006\u008a\u0001\u008b\u0001\u008c\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u000eJ\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u000eJ#\u0010\"\u001a\u00020\b2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010\nJ\u0015\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\b¢\u0006\u0004\b/\u0010\u0011J\r\u00100\u001a\u00020\b¢\u0006\u0004\b0\u0010\u0011J!\u00103\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010+2\b\u00102\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0012¢\u0006\u0004\b6\u00107J#\u00109\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u00108\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b9\u0010.J\u0017\u0010:\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010\u000eJ\u001f\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0012H\u0002¢\u0006\u0004\b?\u0010@J\u001d\u0010C\u001a\u00020\b2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\bH\u0002¢\u0006\u0004\bG\u0010\u0011J\u0017\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010N\u001a\u0004\bO\u0010F\"\u0004\bP\u0010\nR\"\u0010Q\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010@\"\u0004\bT\u00107R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010NR\u0018\u0010W\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010NR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00060X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R$\u0010]\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010N\u001a\u0004\b^\u0010F\"\u0004\b_\u0010\nR$\u0010`\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\b0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010M\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010g\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010M\u001a\u0004\bh\u0010d\"\u0004\bi\u0010fR\"\u0010j\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010M\u001a\u0004\bk\u0010d\"\u0004\bl\u0010fR$\u0010m\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010N\u001a\u0004\bn\u0010F\"\u0004\bo\u0010\nR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010RR\u0016\u0010\u007f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010RR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008d\u0001"}, d2 = {"Lcom/apple/android/music/mli/MLIViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "data", "", "parseData", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mli/MLIViewModel$a;", "listener", "startMliWithDelay", "(Lcom/apple/android/music/mli/MLIViewModel$a;)V", "onNetworkRestarted", "onNoNetwork", "()V", "", "hasNetwork", "onNetworkStateChanged", "(ZLcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mli/o;", "evaluateStartupAction", "()Lcom/apple/android/music/mli/o;", "evaluateResumeAction", "postInitialTransferBanner", "sessionId", "startProgressBanner", "(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V", "startFlow", "Lkotlin/Function1;", "LQ7/e;", "action", "setBannerHandler", "(Loi/l;)V", "params", "setServiceAuthParams", "Lcom/apple/android/music/mli/MLIViewModel$c;", "callback", "setCallbacks", "(Lcom/apple/android/music/mli/MLIViewModel$c;)V", "replyId", "", "reply", "sendCloseButtonClickNotification", "(Ljava/lang/String;Ljava/lang/Integer;)V", "reset", "close", "response", "replyIdentifier", "setSimpleResponse", "(Ljava/lang/Integer;Ljava/lang/String;)V", "isStarted", "notifyLifecycleStarted", "(Z)V", "payloadReason", "presentErrorAlert", "startMli", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "result", "showCompletionBanner", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V", "shouldShowInitialTransferBanner", "()Z", "Lkotlin/Function0;", "block", "whenLibraryReady", "(Loi/a;)V", "getLang", "()Ljava/lang/String;", "deleteSessionId", "", "payload", "callBridgeReply", "(Ljava/lang/Object;)V", "closeReason", "I", "Ljava/lang/String;", "getSessionId", "setSessionId", "closeButtonWithAlert", "Z", "getCloseButtonWithAlert", "setCloseButtonWithAlert", "Lcom/apple/android/music/mli/MLIViewModel$c;", "authenticatonSessionFinishedReplyId", "closeButtonReplyId", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "postJsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPostJsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "metricsRefUrl", "getMetricsRefUrl", "setMetricsRefUrl", "postBannerAction", "Loi/l;", "songs", "getSongs", "()I", "setSongs", "(I)V", "albums", "getAlbums", "setAlbums", "callLog", "getCallLog", "setCallLog", "metricsActionUrl", "getMetricsActionUrl", "setMetricsActionUrl", "Lcom/apple/android/music/mli/n;", "progressStatus", "Lcom/apple/android/music/mli/n;", "getProgressStatus", "()Lcom/apple/android/music/mli/n;", "setProgressStatus", "(Lcom/apple/android/music/mli/n;)V", "", "progress", "F", "getProgress", "()F", "setProgress", "(F)V", "isLifecycleStarted", "isInNeedForDelay", "LNj/r0;", "progressStartBannerTimer", "LNj/r0;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Companion", "b", "c", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MLIViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.mli.MLIViewModel.b Companion = null;
    private static final long PROGRESS_START_BANNER_DELAY = 2000;
    private static final java.lang.String TAG = "MLIViewModel";
    private static final gk.AbstractC5005c parseJson = null;
    private static final gk.AbstractC5005c replyJson = null;
    private int albums;
    private java.lang.String authenticatonSessionFinishedReplyId;
    private int callLog;
    private com.apple.android.music.mli.MLIViewModel.c callback;
    private java.lang.String closeButtonReplyId;
    private boolean closeButtonWithAlert;
    private int closeReason;
    private boolean isInNeedForDelay;
    private boolean isLifecycleStarted;
    private final p020ai.k mediaApi$delegate;
    private java.lang.String metricsActionUrl;
    private java.lang.String metricsRefUrl;
    private p308oi.l<? super Q7.e, kotlin.Unit> postBannerAction;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> postJsLiveData;
    private float progress;
    private Nj.InterfaceC1721r0 progressStartBannerTimer;
    private com.apple.android.music.mli.n progressStatus;
    private java.lang.String sessionId;
    private int songs;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void C(java.lang.String r1);

        void j();

        void l();

        void m();

        void t();

        void x(java.lang.String r1, java.lang.String r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();

        void g(java.lang.String r1);

        void h(java.lang.String r1, java.lang.Integer r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45439a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45440b = null;

        static {
                com.apple.android.music.mli.f$b[] r0 = com.apple.android.music.mli.f.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.mli.f$b r2 = com.apple.android.music.mli.f.b.generateAuthorizationCode     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.mli.f$b r3 = com.apple.android.music.mli.f.b.dismissWebView     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.android.music.mli.f$b r4 = com.apple.android.music.mli.f.b.listenToAuthenticationSessionDidDismiss     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.mli.f$b r4 = com.apple.android.music.mli.f.b.listenToDismissSelected     // Catch: java.lang.NoSuchFieldError -> L2b
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r5 = 4
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.mli.f$b r4 = com.apple.android.music.mli.f.b.showAlert     // Catch: java.lang.NoSuchFieldError -> L34
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r5 = 5
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.mli.MLIViewModel.d.f45439a = r0
                com.apple.android.music.mediaapi.models.mli.ProgressAction[] r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.mediaapi.models.mli.ProgressAction r4 = com.apple.android.music.mediaapi.models.mli.ProgressAction.start     // Catch: java.lang.NoSuchFieldError -> L45
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L45
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L45
            L45:
                com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = com.apple.android.music.mediaapi.models.mli.ProgressAction.close     // Catch: java.lang.NoSuchFieldError -> L4d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
            L4d:
                com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = com.apple.android.music.mediaapi.models.mli.ProgressAction.review     // Catch: java.lang.NoSuchFieldError -> L55
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L55
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L55
            L55:
                com.apple.android.music.mli.MLIViewModel.d.f45440b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel", f = "MLIViewModel.kt", l = {565}, m = "onNetworkStateChanged")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mli.MLIViewModel f45441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.mli.MLIViewModel.a f45442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f45443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIViewModel f45445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f45446f;

        public e(com.apple.android.music.mli.MLIViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mli.MLIViewModel.e> r2) {
                r0 = this;
                r0.f45445e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f45444d = r3
                int r3 = r2.f45446f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f45446f = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.mli.MLIViewModel r1 = r2.f45445e
                java.lang.Object r2 = r1.onNetworkStateChanged(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$parseData$1", f = "MLIViewModel.kt", l = {114}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl f45448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45449c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIViewModel f45453g;

        public f(com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mli.MLIViewModel r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mli.MLIViewModel.f> r7) {
                r0 = this;
                r0.f45448b = r1
                r0.f45449c = r2
                r0.f45450d = r3
                r0.f45451e = r4
                r0.f45452f = r5
                r0.f45453g = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.android.music.mli.MLIViewModel$f r0 = new com.apple.android.music.mli.MLIViewModel$f
                java.lang.String r5 = r8.f45452f
                com.apple.android.music.mli.MLIViewModel r6 = r8.f45453g
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r1 = r8.f45448b
                java.lang.String r2 = r8.f45449c
                java.lang.String r3 = r8.f45450d
                java.lang.String r4 = r8.f45451e
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mli.MLIViewModel$f r0 = (com.apple.android.music.mli.MLIViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45447a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f45447a = r2
                com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r4 = r3.f45448b
                java.lang.String r1 = r3.f45449c
                java.lang.String r2 = r3.f45450d
                java.lang.Object r4 = r4.getBabyToken(r1, r2, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse r4 = (com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse) r4
                r0 = 0
                if (r4 == 0) goto L31
                java.lang.String r1 = r4.getError()
                goto L32
            L31:
                r1 = r0
            L32:
                if (r1 != 0) goto L62
                if (r4 == 0) goto L3a
                java.lang.String r0 = r4.getCode()
            L3a:
                com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                if (r0 == 0) goto L7f
                int r4 = r0.length()
                if (r4 != 0) goto L46
                goto L7f
            L46:
                com.apple.android.music.mli.g r4 = new com.apple.android.music.mli.g
                r4.<init>()
                com.apple.android.music.mli.g$c r1 = new com.apple.android.music.mli.g$c
                r1.<init>()
                r4.f45493a = r1
                r1.f45496a = r0
                java.lang.String r0 = r3.f45451e
                r1.f45497b = r0
                java.lang.String r0 = r3.f45452f
                r4.f45494b = r0
                com.apple.android.music.mli.MLIViewModel r3 = r3.f45453g
                com.apple.android.music.mli.MLIViewModel.access$callBridgeReply(r3, r4)
                goto L7f
            L62:
                java.lang.String r3 = com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                java.lang.String r4 = r4.getError()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Itunes auth = getBaby token error "
                r0.<init>(r1)
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                int r3 = android.util.Log.i(r3, r4)
                Nj.K.c(r3)
            L7f:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$reset$1", f = "MLIViewModel.kt", l = {865}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIViewModel f45456c;

        public g(java.lang.String r1, com.apple.android.music.mli.MLIViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mli.MLIViewModel.g> r3) {
                r0 = this;
                r0.f45455b = r1
                r0.f45456c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mli.MLIViewModel$g r2 = new com.apple.android.music.mli.MLIViewModel$g
                java.lang.String r0 = r1.f45455b
                com.apple.android.music.mli.MLIViewModel r1 = r1.f45456c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mli.MLIViewModel$g r0 = (com.apple.android.music.mli.MLIViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45454a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2f
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r4 = 0
                p202ja.Y.v(r4)
                java.lang.String r4 = r3.f45455b
                if (r4 == 0) goto L2f
                com.apple.android.music.mli.MLIViewModel r1 = r3.f45456c
                w9.a r1 = com.apple.android.music.mli.MLIViewModel.access$getMediaApi(r1)
                r3.f45454a = r2
                java.lang.Object r3 = r1.W(r4, r3)
                if (r3 != r0) goto L2f
                return r0
            L2f:
                ja.Y r3 = p202ja.Y.f60604a
                r3.getClass()
                ja.E0 r3 = p202ja.Y.j()
                O2.e$a<java.lang.String> r4 = p202ja.Y.f60627z
                r0 = 0
                r3.h(r4, r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$startMli$1$1", f = "MLIViewModel.kt", l = {344, 393}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mli.MLIViewModel f45457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.mli.MLIViewModel.a f45458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult f45459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f45460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45461e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIViewModel f45462f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIViewModel.a f45463g;

        public h(java.lang.String r1, com.apple.android.music.mli.MLIViewModel r2, com.apple.android.music.mli.MLIViewModel.a r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mli.MLIViewModel.h> r4) {
                r0 = this;
                r0.f45461e = r1
                r0.f45462f = r2
                r0.f45463g = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mli.MLIViewModel$h r3 = new com.apple.android.music.mli.MLIViewModel$h
                com.apple.android.music.mli.MLIViewModel r0 = r2.f45462f
                com.apple.android.music.mli.MLIViewModel$a r1 = r2.f45463g
                java.lang.String r2 = r2.f45461e
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mli.MLIViewModel$h r0 = (com.apple.android.music.mli.MLIViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
                r24 = this;
                r0 = r24
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f45460d
                com.apple.android.music.mli.MLIViewModel r3 = r0.f45462f
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L2b
                if (r2 == r5) goto L25
                if (r2 != r4) goto L1d
                com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r1 = r0.f45459c
                com.apple.android.music.mli.MLIViewModel$a r2 = r0.f45458b
                com.apple.android.music.mli.MLIViewModel r3 = r0.f45457a
                p020ai.r.b(r25)
                r0 = r25
                goto L1cf
            L1d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L25:
                p020ai.r.b(r25)
                r2 = r25
                goto L77
            L2b:
                p020ai.r.b(r25)
                ja.Y r2 = p202ja.Y.f60604a
                r2.getClass()
                ja.E0 r2 = p202ja.Y.j()
                O2.e$a<java.lang.String> r6 = p202ja.Y.f60627z
                java.lang.String r7 = r0.f45461e
                r2.h(r6, r7)
                java.lang.String r2 = com.apple.android.music.mli.MLIViewModel.access$getLang(r3)
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.String r8 = "l"
                r6.<init>(r8, r2)
                java.util.Locale r2 = java.util.Locale.getDefault()
                java.lang.String r2 = r2.toLanguageTag()
                kotlin.Pair r8 = new kotlin.Pair
                java.lang.String r9 = "acceptLanguage"
                r8.<init>(r9, r2)
                kotlin.Pair r2 = new kotlin.Pair
                java.lang.String r9 = "platform"
                java.lang.String r10 = "android"
                r2.<init>(r9, r10)
                kotlin.Pair[] r2 = new kotlin.Pair[]{r6, r8, r2}
                java.util.LinkedHashMap r2 = p042bi.H.t(r2)
                w9.a r6 = com.apple.android.music.mli.MLIViewModel.access$getMediaApi(r3)
                r0.f45460d = r5
                java.lang.Object r2 = r6.K(r7, r2, r0)
                if (r2 != r1) goto L77
                goto L1cc
            L77:
                com.apple.android.music.mediaapi.models.mli.MliProgress r2 = (com.apple.android.music.mediaapi.models.mli.MliProgress) r2
                if (r2 == 0) goto L2b9
                com.apple.android.music.mediaapi.models.Error[] r6 = r2.getErrors()
                r7 = 0
                if (r6 == 0) goto L8a
                r8 = 0
                java.lang.Object r6 = p042bi.n.W(r8, r6)
                com.apple.android.music.mediaapi.models.Error r6 = (com.apple.android.music.mediaapi.models.Error) r6
                goto L8b
            L8a:
                r6 = r7
            L8b:
                if (r6 == 0) goto Laa
                Nj.r0 r0 = com.apple.android.music.mli.MLIViewModel.access$getProgressStartBannerTimer$p(r3)
                if (r0 == 0) goto L98
                java.lang.String r1 = "Transfer error received."
                J3.I.a(r0, r1)
            L98:
                com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                r6.getStatus()
                com.apple.android.music.mli.MLIViewModel.access$deleteSessionId(r3)
                oi.l r0 = com.apple.android.music.mli.MLIViewModel.access$getPostBannerAction$p(r3)
                r0.invoke(r7)
                goto L2b9
            Laa:
                com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r2 = r2.getResults()
                if (r2 == 0) goto L2b9
                com.apple.android.music.mediaapi.models.mli.ProgressAction r6 = r2.getAction()
                java.lang.String r7 = r2.getTitle()
                int r7 = r7.length()
                java.lang.String r8 = "message"
                r9 = 0
                com.apple.android.music.mli.MLIViewModel$a r10 = r0.f45463g
                if (r7 <= 0) goto Lf6
                float r7 = r2.getProgress()
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 > 0) goto Lf6
                if (r6 != 0) goto Lf6
                oi.l r0 = com.apple.android.music.mli.MLIViewModel.access$getPostBannerAction$p(r3)
                java.lang.String r13 = r2.getTitle()
                kotlin.jvm.internal.l.g(r13, r8)
                Q7.e r11 = new Q7.e
                Q7.e$a r12 = Q7.e.a.MLI_PROGRESS_INDICATOR
                java.lang.Float r16 = java.lang.Float.valueOf(r9)
                r19 = 0
                r22 = 2012(0x7dc, float:2.82E-42)
                r14 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r20 = 0
                r21 = 0
                r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                r0.invoke(r11)
                goto L292
            Lf6:
                java.lang.String r7 = r2.getTitle()
                int r7 = r7.length()
                java.lang.String r11 = "Positive transfer progress received."
                if (r7 <= 0) goto L159
                float r7 = r2.getProgress()
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 <= 0) goto L159
                com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                r2.getProgress()
                com.apple.android.music.mli.n r0 = com.apple.android.music.mli.n.TRANSFERRING
                r3.setProgressStatus(r0)
                Nj.r0 r0 = com.apple.android.music.mli.MLIViewModel.access$getProgressStartBannerTimer$p(r3)
                if (r0 == 0) goto L11e
                J3.I.a(r0, r11)
            L11e:
                float r0 = r2.getProgress()
                r3.setProgress(r0)
                oi.l r0 = com.apple.android.music.mli.MLIViewModel.access$getPostBannerAction$p(r3)
                java.lang.String r13 = r2.getTitle()
                float r1 = r3.getProgress()
                r4 = 100
                float r4 = (float) r4
                float r1 = r1 * r4
                java.lang.Float r4 = new java.lang.Float
                r4.<init>(r1)
                kotlin.jvm.internal.l.g(r13, r8)
                Q7.e r11 = new Q7.e
                Q7.e$a r12 = Q7.e.a.MLI_PROGRESS_INDICATOR
                r19 = 0
                r22 = 2012(0x7dc, float:2.82E-42)
                r14 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r20 = 0
                r21 = 0
                r16 = r4
                r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                r0.invoke(r11)
                goto L292
            L159:
                if (r6 == 0) goto L292
                com.apple.android.music.mediaapi.models.mli.ProgressAction r7 = com.apple.android.music.mediaapi.models.mli.ProgressAction.review
                if (r6 == r7) goto L163
                com.apple.android.music.mediaapi.models.mli.ProgressAction r9 = com.apple.android.music.mediaapi.models.mli.ProgressAction.close
                if (r6 != r9) goto L19d
            L163:
                float r9 = r3.getProgress()
                r12 = 1065353216(0x3f800000, float:1.0)
                int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
                if (r9 >= 0) goto L19d
                oi.l r9 = com.apple.android.music.mli.MLIViewModel.access$getPostBannerAction$p(r3)
                java.lang.String r14 = r2.getTitle()
                java.lang.Float r12 = new java.lang.Float
                r13 = 1120403456(0x42c80000, float:100.0)
                r12.<init>(r13)
                kotlin.jvm.internal.l.g(r14, r8)
                r17 = r12
                Q7.e r12 = new Q7.e
                Q7.e$a r13 = Q7.e.a.MLI_PROGRESS_INDICATOR
                r20 = 0
                r23 = 2012(0x7dc, float:2.82E-42)
                r15 = 0
                r16 = 0
                r18 = 0
                r19 = 0
                r21 = 0
                r22 = 0
                r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                r9.invoke(r12)
                com.apple.android.music.mli.MLIViewModel.access$setInNeedForDelay$p(r3, r5)
            L19d:
                Nj.r0 r8 = com.apple.android.music.mli.MLIViewModel.access$getProgressStartBannerTimer$p(r3)
                if (r8 == 0) goto L1a6
                J3.I.a(r8, r11)
            L1a6:
                if (r7 != r6) goto L267
                p202ja.Y.v(r5)
                com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                com.apple.android.music.utils.C4153i.g()
                ja.Y r5 = p202ja.Y.f60604a
                r0.f45457a = r3
                r0.f45458b = r10
                r0.f45459c = r2
                r0.f45460d = r4
                r5.getClass()
                ja.E0 r4 = p202ja.Y.j()
                O2.e$a<java.lang.String> r5 = p202ja.Y.f60626y
                java.lang.String r6 = ""
                java.lang.Object r0 = r4.e(r5, r6, r0)
                if (r0 != r1) goto L1cd
            L1cc:
                return r1
            L1cd:
                r1 = r2
                r2 = r10
            L1cf:
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                int r0 = r0.length()
                if (r0 != 0) goto L1e9
                java.lang.String r0 = com.apple.android.music.utils.C4153i.g()
                ja.Y r4 = p202ja.Y.f60604a
                r4.getClass()
                ja.E0 r4 = p202ja.Y.j()
                O2.e$a<java.lang.String> r5 = p202ja.Y.f60626y
                r4.h(r5, r0)
            L1e9:
                com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems r0 = r1.getItemsToReview()
                if (r0 == 0) goto L252
                int r4 = r0.getMusicVideos()
                int r5 = r0.getSongs()
                int r5 = r5 + r4
                r3.setSongs(r5)
                int r0 = r0.getAlbums()
                r3.setAlbums(r0)
                int r0 = r3.getSongs()
                ja.Y r4 = p202ja.Y.f60604a
                r4.getClass()
                ja.E0 r4 = p202ja.Y.j()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                O2.e$a<java.lang.Integer> r5 = p202ja.Y.f60589A
                r4.h(r5, r0)
                int r0 = r3.getAlbums()
                ja.E0 r4 = p202ja.Y.j()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                O2.e$a<java.lang.Integer> r5 = p202ja.Y.f60623u
                r4.h(r5, r0)
                java.lang.String r0 = com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                int r4 = r3.getSongs()
                int r5 = r3.getAlbums()
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "Songs "
                r6.<init>(r7)
                r6.append(r4)
                java.lang.String r4 = " Albums "
                r6.append(r4)
                r6.append(r5)
                java.lang.String r4 = r6.toString()
                int r0 = android.util.Log.d(r0, r4)
                Nj.K.c(r0)
            L252:
                com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
                if (r0 == 0) goto L25f
                java.lang.String r0 = r0.getMliReviewMatchesUrl()
                r3.setMetricsActionUrl(r0)
            L25f:
                com.apple.android.music.mli.n r0 = com.apple.android.music.mli.n.REQUIRES_REVIEW
                r3.setProgressStatus(r0)
                r10 = r2
                r2 = r1
                goto L274
            L267:
                com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.close
                com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = r2.getAction()
                if (r0 != r1) goto L274
                com.apple.android.music.mli.n r0 = com.apple.android.music.mli.n.COMPLETE
                r3.setProgressStatus(r0)
            L274:
                boolean r0 = com.apple.android.music.mli.MLIViewModel.access$isInNeedForDelay$p(r3)
                if (r0 == 0) goto L28f
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                r0.<init>(r1)
                androidx.work.impl.utils.a r1 = new androidx.work.impl.utils.a
                r4 = 1
                r1.<init>(r3, r2, r10, r4)
                r4 = 1000(0x3e8, double:4.94E-321)
                r0.postDelayed(r1, r4)
                goto L292
            L28f:
                com.apple.android.music.mli.MLIViewModel.access$showCompletionBanner(r3, r2, r10)
            L292:
                com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                r2.getNextRefreshInSeconds()
                java.lang.Integer r0 = r2.getNextRefreshInSeconds()
                if (r0 == 0) goto L2b9
                int r0 = r0.intValue()
                android.os.Handler r1 = new android.os.Handler
                android.os.Looper r2 = android.os.Looper.getMainLooper()
                r1.<init>(r2)
                C3.f0 r2 = new C3.f0
                r4 = 2
                r2.<init>(r3, r4, r10)
                long r3 = (long) r0
                r0 = 1000(0x3e8, float:1.401E-42)
                long r5 = (long) r0
                long r3 = r3 * r5
                r1.postDelayed(r2, r3)
            L2b9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$startMliWithDelay$1", f = "MLIViewModel.kt", l = {298}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIViewModel f45465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45466c;

        public i(com.apple.android.music.mli.MLIViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mli.MLIViewModel.i> r3) {
                r0 = this;
                r0.f45465b = r1
                r0.f45466c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mli.MLIViewModel$i r2 = new com.apple.android.music.mli.MLIViewModel$i
                com.apple.android.music.mli.MLIViewModel r0 = r1.f45465b
                boolean r1 = r1.f45466c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mli.MLIViewModel$i r0 = (com.apple.android.music.mli.MLIViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.f45464a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r15)
                goto L23
            Ld:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L15:
                p020ai.r.b(r15)
                r14.f45464a = r2
                r1 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r15 = Nj.S.b(r1, r14)
                if (r15 != r0) goto L23
                return r0
            L23:
                com.apple.android.music.storeapi.model.BagConfig r15 = H.C1151a.b()
                com.apple.android.music.mli.MLIViewModel r0 = r14.f45465b
                if (r15 == 0) goto L62
                oi.l r1 = com.apple.android.music.mli.MLIViewModel.access$getPostBannerAction$p(r0)
                boolean r14 = r14.f45466c
                if (r14 != 0) goto L42
                com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
                r15 = 2132018931(0x7f1406f3, float:1.9676183E38)
                java.lang.String r14 = r14.getString(r15)
            L40:
                r4 = r14
                goto L47
            L42:
                java.lang.String r14 = r15.getMliProgressText()
                goto L40
            L47:
                kotlin.jvm.internal.l.d(r4)
                Q7.e r2 = new Q7.e
                Q7.e$a r3 = Q7.e.a.MLI_PROGRESS_INDICATOR
                r14 = 0
                java.lang.Float r7 = java.lang.Float.valueOf(r14)
                r10 = 0
                r13 = 2012(0x7dc, float:2.82E-42)
                r5 = 0
                r6 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                r1.invoke(r2)
            L62:
                com.apple.android.music.mli.n r14 = com.apple.android.music.mli.n.STARTED
                r0.setProgressStatus(r14)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mli.MLIViewModel$whenLibraryReady$1", f = "MLIViewModel.kt", l = {786}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary f45468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f45469c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.mli.MLIViewModel.j.a<T> f45470a = null;

            static {
                    com.apple.android.music.mli.MLIViewModel$j$a r0 = new com.apple.android.music.mli.MLIViewModel$j$a
                    r0.<init>()
                    com.apple.android.music.mli.MLIViewModel.j.a.f45470a = r0
                    return
            }

            @Override // Dh.h
            public final boolean test(java.lang.Object r1) {
                    r0 = this;
                    com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.l.g(r1, r0)
                    com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
                    if (r1 != r0) goto Ld
                    r0 = 1
                    return r0
                Ld:
                    r0 = 0
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Dh.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.mli.MLIViewModel.j.b<T> f45471a = null;

            static {
                    com.apple.android.music.mli.MLIViewModel$j$b r0 = new com.apple.android.music.mli.MLIViewModel$j$b
                    r0.<init>()
                    com.apple.android.music.mli.MLIViewModel.j.b.f45471a = r0
                    return
            }

            @Override // Dh.h
            public final boolean test(java.lang.Object r1) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    kotlin.jvm.internal.l.d(r1)
                    boolean r0 = r1.booleanValue()
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c<T, R> implements Dh.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.mli.MLIViewModel.j.c<T, R> f45472a = null;

            static {
                    com.apple.android.music.mli.MLIViewModel$j$c r0 = new com.apple.android.music.mli.MLIViewModel$j$c
                    r0.<init>()
                    com.apple.android.music.mli.MLIViewModel.j.c.f45472a = r0
                    return
            }

            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final java.lang.Object mo3apply(java.lang.Object r1) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d<T, R> implements Dh.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.mli.MLIViewModel.j.d<T, R> f45473a = null;

            static {
                    com.apple.android.music.mli.MLIViewModel$j$d r0 = new com.apple.android.music.mli.MLIViewModel$j$d
                    r0.<init>()
                    com.apple.android.music.mli.MLIViewModel.j.d.f45473a = r0
                    return
            }

            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final java.lang.Object mo3apply(java.lang.Object r1) {
                    r0 = this;
                    com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r1
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    return r0
            }
        }

        public j(com.apple.android.medialibrary.library.MediaLibrary r1, p308oi.a<kotlin.Unit> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mli.MLIViewModel.j> r3) {
                r0 = this;
                r0.f45468b = r1
                r0.f45469c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mli.MLIViewModel$j r2 = new com.apple.android.music.mli.MLIViewModel$j
                com.apple.android.medialibrary.library.MediaLibrary r0 = r1.f45468b
                oi.a<kotlin.Unit> r1 = r1.f45469c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mli.MLIViewModel$j r0 = (com.apple.android.music.mli.MLIViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r0 = 2
                r1 = 1
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r6.f45467a
                if (r3 == 0) goto L16
                if (r3 != r1) goto Le
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> L8c
                goto L6d
            Le:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L16:
                p020ai.r.b(r7)
                com.apple.android.medialibrary.library.MediaLibrary r7 = r6.f45468b
                Xh.c r3 = r7.f()
                com.apple.android.music.mli.MLIViewModel$j$a<T> r4 = com.apple.android.music.mli.MLIViewModel.j.a.f45470a
                Kh.j r3 = r3.f(r4)
                com.apple.android.music.library.a r4 = new com.apple.android.music.library.a
                r4.<init>(r7, r1)
                Kh.m r7 = new Kh.m
                r7.<init>(r4)
                com.apple.android.music.mli.MLIViewModel$j$b<T> r4 = com.apple.android.music.mli.MLIViewModel.j.b.f45471a
                Kh.j r7 = r7.f(r4)
                com.apple.android.music.mli.MLIViewModel$j$c<T, R> r4 = com.apple.android.music.mli.MLIViewModel.j.c.f45472a
                Kh.o r5 = new Kh.o
                r5.<init>(r7, r4)
                zh.j[] r7 = new p522zh.j[r0]
                r4 = 0
                r7[r4] = r3
                r7[r1] = r5
                Kh.l r3 = new Kh.l
                r3.<init>(r7)
                Fh.a$h r7 = Fh.a.f4428a
                zh.i r7 = r3.g(r7, r0)
                r7.getClass()
                Kh.w r0 = new Kh.w
                r0.<init>(r7)
                com.apple.android.music.mli.MLIViewModel$j$d<T, R> r7 = com.apple.android.music.mli.MLIViewModel.j.d.f45473a
                Kh.o r3 = new Kh.o
                r3.<init>(r0, r7)
                java.lang.Boolean r7 = java.lang.Boolean.FALSE
                Kh.t r0 = new Kh.t
                r0.<init>(r3, r7)
                r6.f45467a = r1     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> L8c
                java.lang.Object r7 = com.apple.android.music.utils.P0.a(r0, r6)     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> L8c
                if (r7 != r2) goto L6d
                return r2
            L6d:
                java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> L8c
                kotlin.jvm.internal.l.d(r7)
                boolean r7 = r7.booleanValue()
                if (r7 != 0) goto L7e
                com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L7e:
                oi.a<kotlin.Unit> r6 = r6.f45469c
                r6.invoke()
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L86:
                com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L8c:
                r6 = move-exception
                throw r6
        }
    }

    static {
            com.apple.android.music.mli.MLIViewModel$b r0 = new com.apple.android.music.mli.MLIViewModel$b
            r0.<init>()
            com.apple.android.music.mli.MLIViewModel.Companion = r0
            Q9.k r0 = new Q9.k
            r1 = 6
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.mli.MLIViewModel.parseJson = r0
            b0.x1 r0 = new b0.x1
            r1 = 1
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.mli.MLIViewModel.replyJson = r0
            return
    }

    public MLIViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r2 = -1
            r1.closeReason = r2
            com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r2.<init>()
            r1.postJsLiveData = r2
            O4.a r2 = new O4.a
            r0 = 2
            r2.<init>(r0)
            r1.postBannerAction = r2
            com.apple.android.music.mli.n r2 = com.apple.android.music.mli.n.UNKNOWN
            r1.progressStatus = r2
            r2 = 1
            r1.isLifecycleStarted = r2
            Rb.f r2 = new Rb.f
            r0 = 3
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mediaApi$delegate = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.ref.WeakReference r0, java.lang.String r1, com.apple.android.music.mli.MLIViewModel r2) {
            kotlin.Unit r0 = startProgressBanner$lambda$12(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$callBridgeReply(com.apple.android.music.mli.MLIViewModel r0, java.lang.Object r1) {
            r0.callBridgeReply(r1)
            return
    }

    public static final /* synthetic */ void access$deleteSessionId(com.apple.android.music.mli.MLIViewModel r0) {
            r0.deleteSessionId()
            return
    }

    public static final /* synthetic */ java.lang.String access$getLang(com.apple.android.music.mli.MLIViewModel r0) {
            java.lang.String r0 = r0.getLang()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.mli.MLIViewModel r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ p308oi.l access$getPostBannerAction$p(com.apple.android.music.mli.MLIViewModel r0) {
            oi.l<? super Q7.e, kotlin.Unit> r0 = r0.postBannerAction
            return r0
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$getProgressStartBannerTimer$p(com.apple.android.music.mli.MLIViewModel r0) {
            Nj.r0 r0 = r0.progressStartBannerTimer
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.mli.MLIViewModel.TAG
            return r0
    }

    public static final /* synthetic */ boolean access$isInNeedForDelay$p(com.apple.android.music.mli.MLIViewModel r0) {
            boolean r0 = r0.isInNeedForDelay
            return r0
    }

    public static final /* synthetic */ void access$setInNeedForDelay$p(com.apple.android.music.mli.MLIViewModel r0, boolean r1) {
            r0.isInNeedForDelay = r1
            return
    }

    public static final /* synthetic */ void access$showCompletionBanner(com.apple.android.music.mli.MLIViewModel r0, com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r1, com.apple.android.music.mli.MLIViewModel.a r2) {
            r0.showCompletionBanner(r1, r2)
            return
    }

    public static final /* synthetic */ void access$startMli(com.apple.android.music.mli.MLIViewModel r0, com.apple.android.music.mli.MLIViewModel.a r1) {
            r0.startMli(r1)
            return
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.mediaapi.models.mli.ProgressAction r0, com.apple.android.music.mli.MLIViewModel.a r1, com.apple.android.music.mli.MLIViewModel r2, com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r3) {
            kotlin.Unit r0 = showCompletionBanner$lambda$6(r0, r2, r1, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(java.lang.ref.WeakReference r0, com.apple.android.music.mli.MLIViewModel r1) {
            kotlin.Unit r0 = postInitialTransferBanner$lambda$11(r0, r1)
            return r0
    }

    private final void callBridgeReply(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.mli.g
            if (r0 == 0) goto L11
            gk.c r0 = com.apple.android.music.mli.MLIViewModel.replyJson
            com.apple.android.music.mli.g$b r1 = com.apple.android.music.mli.g.Companion
            bk.c r1 = r1.serializer()
            java.lang.String r3 = r0.d(r1, r3)
            goto L29
        L11:
            boolean r0 = r3 instanceof com.apple.android.music.mli.e
            if (r0 == 0) goto L22
            gk.c r0 = com.apple.android.music.mli.MLIViewModel.replyJson
            com.apple.android.music.mli.e$b r1 = com.apple.android.music.mli.e.Companion
            bk.c r1 = r1.serializer()
            java.lang.String r3 = r0.d(r1, r3)
            goto L29
        L22:
            r3.getClass()
            java.lang.String r3 = r3.toString()
        L29:
            java.lang.String r0 = "javascript:bridgeReply('"
            java.lang.String r1 = "');"
            java.lang.String r3 = F9.j.c(r0, r3, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> r2 = r2.postJsLiveData
            r2.postValue(r3)
            return
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.android.music.mli.MLIViewModel r0, boolean r1, com.apple.android.music.mli.MLIViewModel.a r2, java.lang.Throwable r3) {
            kotlin.Unit r0 = startMliWithDelay$lambda$3$lambda$2(r0, r1, r2, r3)
            return r0
    }

    private final void deleteSessionId() {
            r2 = this;
            r0 = 0
            r2.sessionId = r0
            ja.Y r2 = p202ja.Y.f60604a
            r2.getClass()
            ja.E0 r2 = p202ja.Y.j()
            O2.e$a<java.lang.String> r1 = p202ja.Y.f60627z
            r2.h(r1, r0)
            return
    }

    public static /* synthetic */ kotlin.Unit e(com.apple.android.music.mli.MLIViewModel.a r0) {
            kotlin.Unit r0 = postInitialTransferBanner$lambda$11$lambda$9(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(gk.g r0) {
            kotlin.Unit r0 = replyJson$lambda$15(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(com.apple.android.music.mediaapi.models.mli.ProgressAction r0, com.apple.android.music.mli.MLIViewModel.a r1, com.apple.android.music.mli.MLIViewModel r2, com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r3) {
            kotlin.Unit r0 = showCompletionBanner$lambda$7(r0, r1, r2, r3)
            return r0
    }

    private final java.lang.String getLang() {
            r0 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            java.lang.String r0 = r0.storeFrontLanguageOrDefault()
            return r0
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r0 = this;
            ai.k r0 = r0.mediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    public static /* synthetic */ kotlin.Unit h(Q7.e r0) {
            kotlin.Unit r0 = postBannerAction$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(gk.g r0) {
            kotlin.Unit r0 = parseJson$lambda$14(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.android.music.mli.MLIViewModel r0) {
            kotlin.Unit r0 = postInitialTransferBanner$lambda$11$lambda$10(r0)
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a k() {
            w9.a r0 = mediaApi_delegate$lambda$1()
            return r0
    }

    private static final p455w9.InterfaceC6589a mediaApi_delegate$lambda$1() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    private static final kotlin.Unit parseJson$lambda$14(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            r1.f58913d = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit postBannerAction$lambda$0(Q7.e r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit postInitialTransferBanner$lambda$11(java.lang.ref.WeakReference r14, com.apple.android.music.mli.MLIViewModel r15) {
            java.lang.Object r14 = r14.get()
            com.apple.android.music.mli.MLIViewModel$a r14 = (com.apple.android.music.mli.MLIViewModel.a) r14
            if (r14 != 0) goto Lb
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        Lb:
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 != 0) goto L14
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L14:
            boolean r1 = r0.isMliEnabled()
            if (r1 != 0) goto L1d
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L1d:
            java.lang.String r1 = r0.getMliEntryUrl()
            r15.metricsActionUrl = r1
            oi.l<? super Q7.e, kotlin.Unit> r1 = r15.postBannerAction
            java.lang.String r4 = r0.getMliEntryBannerTitle()
            I.Q r8 = new I.Q
            r0 = 4
            r8.<init>(r14, r0)
            Ck.h0 r9 = new Ck.h0
            r14 = 6
            r9.<init>(r15, r14)
            java.lang.String r11 = r15.metricsActionUrl
            java.lang.String r14 = "title"
            kotlin.jvm.internal.l.g(r4, r14)
            Q7.e r2 = new Q7.e
            Q7.e$a r3 = Q7.e.a.MLI_INITIATE_IMPORT
            com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
            r15 = 2132018918(0x7f1406e6, float:1.9676156E38)
            java.lang.String r6 = r14.getString(r15)
            r7 = 0
            r13 = 1312(0x520, float:1.839E-42)
            r5 = 0
            r10 = 0
            r12 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1.invoke(r2)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }

    private static final kotlin.Unit postInitialTransferBanner$lambda$11$lambda$10(com.apple.android.music.mli.MLIViewModel r3) {
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60621s
            r0.h(r2, r1)
            oi.l<? super Q7.e, kotlin.Unit> r3 = r3.postBannerAction
            r0 = 0
            r3.invoke(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit postInitialTransferBanner$lambda$11$lambda$9(com.apple.android.music.mli.MLIViewModel.a r2) {
            r2.t()
            ja.Y r2 = p202ja.Y.f60604a
            r2.getClass()
            ja.E0 r2 = p202ja.Y.j()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r1 = p202ja.Y.f60621s
            r2.h(r1, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private final void presentErrorAlert(java.lang.String r2, java.lang.Integer r3) {
            r1 = this;
            boolean r0 = r1.isLifecycleStarted
            if (r0 == 0) goto Lb
            com.apple.android.music.mli.MLIViewModel$c r1 = r1.callback
            if (r1 == 0) goto Lb
            r1.h(r2, r3)
        Lb:
            return
    }

    private static final kotlin.Unit replyJson$lambda$15(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58910a = r0
            r1.f58912c = r0
            r1.f58913d = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final boolean shouldShowInitialTransferBanner() {
            r7 = this;
            android.app.Application r7 = r7.getApplication()
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = com.apple.android.music.utils.C4153i.w(r7)
            r1 = 0
            if (r0 == 0) goto L2e
            ja.b r0 = p202ja.C5105b.f60694a
            r0.getClass()
            ja.E0 r0 = p202ja.C5105b.a()
            r2 = -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r4 = p202ja.C5105b.f60699f
            java.lang.Object r0 = r0.d(r4, r3)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == r2) goto Lf8
        L2e:
            boolean r7 = com.apple.android.music.utils.C4153i.y(r7)
            if (r7 == 0) goto L36
            goto Lf8
        L36:
            com.apple.android.music.storeapi.model.BagConfig r7 = H.C1151a.b()
            if (r7 != 0) goto L3e
            goto Lf8
        L3e:
            boolean r0 = r7.getMliShowInitialBanner()
            if (r0 != 0) goto L46
            goto Lf8
        L46:
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.Y.f60621s
            java.lang.Object r0 = r0.d(r3, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 != 0) goto L9a
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            Qj.y0 r0 = p202ja.a1.f60657H
            java.lang.Object r0 = r0.getValue()
            O2.e r0 = (O2.e) r0
            if (r0 == 0) goto L83
            O2.e$a<java.lang.Boolean> r3 = p202ja.a1.f60679v
            java.lang.Object r0 = r0.c(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L83
            boolean r0 = r0.booleanValue()
            goto L84
        L83:
            r0 = r1
        L84:
            if (r0 != 0) goto L95
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L93
            boolean r0 = p202ja.a1.d()
            if (r0 == 0) goto L93
            goto L95
        L93:
            r0 = r1
            goto L96
        L95:
            r0 = r2
        L96:
            if (r0 == 0) goto L9a
            r0 = r2
            goto L9b
        L9a:
            r0 = r1
        L9b:
            if (r0 != 0) goto L9e
            goto Lf8
        L9e:
            ja.E0 r0 = p202ja.Y.j()
            O2.e$a<java.lang.String> r3 = p202ja.Y.f60625x
            java.lang.String r4 = ""
            java.lang.Object r0 = r0.d(r3, r4)
            java.lang.String r0 = (java.lang.String) r0
            int r4 = r0.length()
            if (r4 <= 0) goto Lb4
            r4 = r2
            goto Lb5
        Lb4:
            r4 = r1
        Lb5:
            if (r4 == 0) goto Lcb
            java.time.temporal.ChronoUnit r3 = java.time.temporal.ChronoUnit.DAYS     // Catch: java.lang.Exception -> Lf8
            java.time.LocalDate r0 = com.apple.android.music.utils.C4153i.h(r0)     // Catch: java.lang.Exception -> Lf8
            java.time.LocalDate r4 = java.time.LocalDate.now()     // Catch: java.lang.Exception -> Lf8
            java.lang.String r5 = "now(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> Lf8
            long r3 = r3.between(r0, r4)     // Catch: java.lang.Exception -> Lf8
            goto Ld8
        Lcb:
            java.lang.String r0 = com.apple.android.music.utils.C4153i.g()
            ja.E0 r4 = p202ja.Y.j()
            r4.h(r3, r0)
            r3 = 0
        Ld8:
            int r7 = r7.getMliBannerDays()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            if (r7 == 0) goto Le4
            r7 = r2
            goto Le5
        Le4:
            r7 = r1
        Le5:
            if (r7 == 0) goto Le8
            goto Le9
        Le8:
            r0 = 0
        Le9:
            if (r0 == 0) goto Lf0
            int r7 = r0.intValue()
            goto Lf2
        Lf0:
            r7 = 30
        Lf2:
            long r5 = (long) r7
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 > 0) goto Lf8
            return r2
        Lf8:
            return r1
    }

    private final void showCompletionBanner(com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r20, com.apple.android.music.mli.MLIViewModel.a r21) {
            r19 = this;
            r2 = r19
            com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = r20.getAction()
            oi.l<? super Q7.e, kotlin.Unit> r6 = r2.postBannerAction
            java.lang.String r9 = r20.getTitle()
            java.lang.String r10 = r20.getSubtitle()
            java.lang.String r11 = r20.getActionString()
            com.apple.android.music.mli.i r13 = new com.apple.android.music.mli.i
            r5 = 0
            r4 = r20
            r3 = r21
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            com.apple.android.music.mli.j r14 = new com.apple.android.music.mli.j
            r14.<init>(r1, r3, r2, r4)
            r0 = -1
            if (r1 != 0) goto L29
            r1 = r0
            goto L31
        L29:
            int[] r3 = com.apple.android.music.mli.MLIViewModel.d.f45440b
            int r1 = r1.ordinal()
            r1 = r3[r1]
        L31:
            r3 = 3
            r5 = 2
            r7 = 1
            r8 = 0
            if (r1 == r7) goto L3b
            if (r1 == r5) goto L41
            if (r1 == r3) goto L3d
        L3b:
            r15 = r8
            goto L44
        L3d:
            java.lang.String r1 = "ReviewNow"
        L3f:
            r15 = r1
            goto L44
        L41:
            java.lang.String r1 = "OK"
            goto L3f
        L44:
            com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = r4.getAction()
            com.apple.android.music.mediaapi.models.mli.ProgressAction r12 = com.apple.android.music.mediaapi.models.mli.ProgressAction.review
            if (r1 != r12) goto L51
            java.lang.String r1 = r2.metricsActionUrl
            r16 = r1
            goto L53
        L51:
            r16 = r8
        L53:
            com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = r4.getAction()
            if (r1 != 0) goto L5a
            goto L62
        L5a:
            int[] r0 = com.apple.android.music.mli.MLIViewModel.d.f45440b
            int r1 = r1.ordinal()
            r0 = r0[r1]
        L62:
            if (r0 == r7) goto L71
            if (r0 == r5) goto L6e
            if (r0 == r3) goto L6b
        L68:
            r17 = r8
            goto L74
        L6b:
            java.lang.String r8 = "mli_review"
            goto L68
        L6e:
            java.lang.String r8 = "mli_complete"
            goto L68
        L71:
            java.lang.String r8 = "mli_error"
            goto L68
        L74:
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "actionStr"
            kotlin.jvm.internal.l.g(r11, r0)
            Q7.e r7 = new Q7.e
            Q7.e$a r8 = Q7.e.a.MLI_COMPLETION
            r12 = 0
            r18 = 36
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r6.invoke(r7)
            return
    }

    private static final kotlin.Unit showCompletionBanner$lambda$6(com.apple.android.music.mediaapi.models.mli.ProgressAction r1, com.apple.android.music.mli.MLIViewModel r2, com.apple.android.music.mli.MLIViewModel.a r3, com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r4) {
            if (r1 != 0) goto L4
            r1 = -1
            goto Lc
        L4:
            int[] r0 = com.apple.android.music.mli.MLIViewModel.d.f45440b
            int r1 = r1.ordinal()
            r1 = r0[r1]
        Lc:
            r0 = 1
            if (r1 == r0) goto L2b
            r0 = 2
            if (r1 == r0) goto L20
            r0 = 3
            if (r1 == r0) goto L16
            goto L31
        L16:
            com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems r1 = r4.getItemsToReview()
            if (r1 == 0) goto L31
            r3.j()
            goto L31
        L20:
            r1 = 0
            p202ja.Y.t(r1)
            r3.l()
            r2.deleteSessionId()
            goto L31
        L2b:
            r2.reset()
            r3.t()
        L31:
            oi.l<? super Q7.e, kotlin.Unit> r1 = r2.postBannerAction
            r2 = 0
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit showCompletionBanner$lambda$7(com.apple.android.music.mediaapi.models.mli.ProgressAction r1, com.apple.android.music.mli.MLIViewModel.a r2, com.apple.android.music.mli.MLIViewModel r3, com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r4) {
            com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.close
            if (r1 != r0) goto Lb
            r2.l()
            r3.deleteSessionId()
            goto L12
        Lb:
            com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.start
            if (r1 != r0) goto L12
            r3.reset()
        L12:
            boolean r1 = p202ja.Y.p()
            if (r1 == 0) goto L24
            java.lang.String r1 = r4.getDismissTitle()
            java.lang.String r3 = r4.getDismissSubtitle()
            r2.x(r1, r3)
            goto L2a
        L24:
            oi.l<? super Q7.e, kotlin.Unit> r1 = r3.postBannerAction
            r2 = 0
            r1.invoke(r2)
        L2a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final void startMli(com.apple.android.music.mli.MLIViewModel.a r5) {
            r4 = this;
            java.lang.String r0 = r4.sessionId
            if (r0 == 0) goto L28
            lb.a r1 = Oc.c.h()
            mb.a r1 = r1.f()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            mb.b r1 = (p262mb.b) r1
            boolean r1 = r1.h(r2)
            if (r1 == 0) goto L28
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.mli.MLIViewModel$h r2 = new com.apple.android.music.mli.MLIViewModel$h
            r3 = 0
            r2.<init>(r0, r4, r5, r3)
            r4 = 3
            Nj.C1699g.c(r1, r3, r3, r2, r4)
        L28:
            return
    }

    private static final kotlin.Unit startMliWithDelay$lambda$3$lambda$2(com.apple.android.music.mli.MLIViewModel r1, boolean r2, com.apple.android.music.mli.MLIViewModel.a r3, java.lang.Throwable r4) {
            r0 = 0
            r1.progressStartBannerTimer = r0
            if (r2 == 0) goto L8
            r1.startMli(r3)
        L8:
            if (r4 == 0) goto Lc
            boolean r1 = r4 instanceof java.util.concurrent.CancellationException
        Lc:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit startProgressBanner$lambda$12(java.lang.ref.WeakReference r1, java.lang.String r2, com.apple.android.music.mli.MLIViewModel r3) {
            java.lang.Object r1 = r1.get()
            com.apple.android.music.mli.MLIViewModel$a r1 = (com.apple.android.music.mli.MLIViewModel.a) r1
            if (r1 != 0) goto Lb
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lb:
            r3.sessionId = r2
            oi.l<? super Q7.e, kotlin.Unit> r2 = r3.postBannerAction
            r0 = 0
            r2.invoke(r0)
            r3.startMliWithDelay(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final void whenLibraryReady(p308oi.a<kotlin.Unit> r4) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L7
            return
        L7:
            r1 = r0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.isReady()
            if (r1 == 0) goto L14
            r4.invoke()
            return
        L14:
            u3.a r3 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.mli.MLIViewModel$j r1 = new com.apple.android.music.mli.MLIViewModel$j
            r2 = 0
            r1.<init>(r0, r4, r2)
            r4 = 3
            Nj.C1699g.c(r3, r2, r2, r1, r4)
            return
    }

    public final void close() {
            r1 = this;
            boolean r0 = r1.isLifecycleStarted
            if (r0 == 0) goto Lb
            com.apple.android.music.mli.MLIViewModel$c r0 = r1.callback
            if (r0 == 0) goto Lb
            r0.a()
        Lb:
            r0 = -1
            r1.closeReason = r0
            return
    }

    public final com.apple.android.music.mli.o evaluateResumeAction() {
            r2 = this;
            java.lang.String r2 = p202ja.Y.k()
            boolean r0 = p202ja.Y.p()
            int r1 = r2.length()
            if (r1 <= 0) goto L16
            if (r0 != 0) goto L16
            com.apple.android.music.mli.o$c r0 = new com.apple.android.music.mli.o$c
            r0.<init>(r2)
            return r0
        L16:
            com.apple.android.music.mli.o$a r2 = com.apple.android.music.mli.o.a.f45519a
            return r2
    }

    public final com.apple.android.music.mli.o evaluateStartupAction() {
            r11 = this;
            java.lang.String r0 = p202ja.Y.k()
            boolean r1 = p202ja.Y.p()
            int r2 = r0.length()
            com.apple.android.music.mli.o$a r3 = com.apple.android.music.mli.o.a.f45519a
            if (r2 != 0) goto L19
            boolean r11 = r11.shouldShowInitialTransferBanner()
            if (r11 == 0) goto La2
            com.apple.android.music.mli.o$b r11 = com.apple.android.music.mli.o.b.f45520a
            return r11
        L19:
            if (r1 != 0) goto L21
            com.apple.android.music.mli.o$c r11 = new com.apple.android.music.mli.o$c
            r11.<init>(r0)
            return r11
        L21:
            ja.Y r1 = p202ja.Y.f60604a
            r1.getClass()
            ja.E0 r2 = p202ja.Y.j()
            O2.e$a<java.lang.String> r4 = p202ja.Y.f60626y
            java.lang.String r5 = ""
            java.lang.Object r2 = r2.d(r4, r5)
            java.lang.String r2 = (java.lang.String) r2
            int r5 = r2.length()
            if (r5 != 0) goto L3b
            goto La2
        L3b:
            com.apple.android.music.storeapi.model.BagConfig r5 = H.C1151a.b()
            if (r5 != 0) goto L42
            goto La2
        L42:
            java.time.temporal.ChronoUnit r6 = java.time.temporal.ChronoUnit.DAYS     // Catch: java.lang.Exception -> La2
            java.time.LocalDate r2 = com.apple.android.music.utils.C4153i.h(r2)     // Catch: java.lang.Exception -> La2
            java.time.LocalDate r7 = java.time.LocalDate.now()     // Catch: java.lang.Exception -> La2
            java.lang.String r8 = "now(...)"
            kotlin.jvm.internal.l.f(r7, r8)     // Catch: java.lang.Exception -> La2
            long r6 = r6.between(r2, r7)     // Catch: java.lang.Exception -> La2
            int r2 = r5.getMliReviewDays()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r8 = 0
            if (r2 == 0) goto L61
            goto L62
        L61:
            r5 = r8
        L62:
            if (r5 == 0) goto L69
            int r2 = r5.intValue()
            goto L6b
        L69:
            r2 = 30
        L6b:
            long r9 = (long) r2
            int r2 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r2 <= 0) goto L84
            r1.getClass()
            ja.E0 r1 = p202ja.Y.j()
            r1.h(r4, r8)
            r1 = 0
            p202ja.Y.v(r1)
            r11.sessionId = r0
            r11.reset()
            return r3
        L84:
            r1.getClass()
            ja.E0 r11 = p202ja.Y.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60622t
            java.lang.Object r11 = r11.d(r2, r1)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L9c
            goto La2
        L9c:
            com.apple.android.music.mli.o$c r11 = new com.apple.android.music.mli.o$c
            r11.<init>(r0)
            return r11
        La2:
            return r3
    }

    public final int getAlbums() {
            r0 = this;
            int r0 = r0.albums
            return r0
    }

    public final int getCallLog() {
            r0 = this;
            int r0 = r0.callLog
            return r0
    }

    public final boolean getCloseButtonWithAlert() {
            r0 = this;
            boolean r0 = r0.closeButtonWithAlert
            return r0
    }

    public final java.lang.String getMetricsActionUrl() {
            r0 = this;
            java.lang.String r0 = r0.metricsActionUrl
            return r0
    }

    public final java.lang.String getMetricsRefUrl() {
            r0 = this;
            java.lang.String r0 = r0.metricsRefUrl
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> getPostJsLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> r0 = r0.postJsLiveData
            return r0
    }

    public final float getProgress() {
            r0 = this;
            float r0 = r0.progress
            return r0
    }

    public final com.apple.android.music.mli.n getProgressStatus() {
            r0 = this;
            com.apple.android.music.mli.n r0 = r0.progressStatus
            return r0
    }

    public final java.lang.String getSessionId() {
            r0 = this;
            java.lang.String r0 = r0.sessionId
            return r0
    }

    public final int getSongs() {
            r0 = this;
            int r0 = r0.songs
            return r0
    }

    public final void notifyLifecycleStarted(boolean r1) {
            r0 = this;
            r0.isLifecycleStarted = r1
            return
    }

    public final void onNetworkRestarted(com.apple.android.music.mli.MLIViewModel.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.startMli(r2)
            return
    }

    public final java.lang.Object onNetworkStateChanged(boolean r5, com.apple.android.music.mli.MLIViewModel.a r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.mli.MLIViewModel.e
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.mli.MLIViewModel$e r0 = (com.apple.android.music.mli.MLIViewModel.e) r0
            int r1 = r0.f45446f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45446f = r1
            goto L18
        L13:
            com.apple.android.music.mli.MLIViewModel$e r0 = new com.apple.android.music.mli.MLIViewModel$e
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f45444d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f45446f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            boolean r5 = r0.f45443c
            com.apple.android.music.mli.MLIViewModel$a r6 = r0.f45442b
            com.apple.android.music.mli.MLIViewModel r4 = r0.f45441a
            p020ai.r.b(r7)
            goto L54
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r7)
            ja.Y r7 = p202ja.Y.f60604a
            r0.f45441a = r4
            r0.f45442b = r6
            r0.f45443c = r5
            r0.f45446f = r3
            r7.getClass()
            ja.E0 r7 = p202ja.Y.j()
            O2.e$a<java.lang.String> r2 = p202ja.Y.f60627z
            java.lang.String r3 = ""
            java.lang.Object r7 = r7.e(r2, r3, r0)
            if (r7 != r1) goto L54
            return r1
        L54:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r7 = r7.length()
            if (r7 != 0) goto L5f
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L5f:
            if (r5 == 0) goto L65
            r4.onNetworkRestarted(r6)
            goto L68
        L65:
            r4.onNoNetwork()
        L68:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final void onNoNetwork() {
            r14 = this;
            oi.l<? super Q7.e, kotlin.Unit> r14 = r14.postBannerAction
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            r0 = 2132018928(0x7f1406f0, float:1.9676176E38)
            java.lang.String r1 = "getString(...)"
            java.lang.String r4 = J3.r.e(r0, r1)
            r0 = 2132018927(0x7f1406ef, float:1.9676174E38)
            java.lang.String r5 = J3.r.e(r0, r1)
            Q7.e r2 = new Q7.e
            Q7.e$a r3 = Q7.e.a.MLI_CONNECTIVITY
            r10 = 0
            r13 = 2036(0x7f4, float:2.853E-42)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.invoke(r2)
            return
    }

    public final void parseData(java.lang.String r11) {
            r10 = this;
            com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl r1 = new com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            B9.h r2 = new B9.h
            r2.<init>()
            r1.<init>(r0, r2)
            if (r11 == 0) goto L10b
            int r0 = r11.length()
            if (r0 != 0) goto L1a
            goto L10b
        L1a:
            gk.c r0 = com.apple.android.music.mli.MLIViewModel.parseJson
            r0.getClass()
            com.apple.android.music.mli.f$c r2 = com.apple.android.music.mli.f.Companion
            bk.c r2 = r2.serializer()
            java.lang.Object r11 = r0.b(r2, r11)
            com.apple.android.music.mli.f r11 = (com.apple.android.music.mli.f) r11
            com.apple.android.music.mli.f$b r0 = r11.f45485a
            java.util.Objects.toString(r0)
            com.apple.android.music.mli.f$b r0 = r11.f45485a
            r2 = -1
            if (r0 != 0) goto L37
            r0 = r2
            goto L3f
        L37:
            int[] r3 = com.apple.android.music.mli.MLIViewModel.d.f45439a
            int r0 = r0.ordinal()
            r0 = r3[r0]
        L3f:
            java.lang.String r5 = r11.f45487c
            r8 = 3
            r3 = 1
            if (r0 == r3) goto Lf6
            java.lang.Integer r1 = r11.f45488d
            r4 = 4
            r6 = 2
            if (r0 == r6) goto Lb6
            if (r0 == r8) goto Lb3
            if (r0 == r4) goto Lb0
            r11 = 5
            if (r0 == r11) goto L54
            goto L10b
        L54:
            if (r1 != 0) goto L57
            goto L61
        L57:
            int r0 = r1.intValue()
            if (r0 != r3) goto L61
            r10.presentErrorAlert(r5, r1)
            return
        L61:
            if (r1 != 0) goto L64
            goto L6e
        L64:
            int r0 = r1.intValue()
            if (r0 != r6) goto L6e
            r10.presentErrorAlert(r5, r1)
            return
        L6e:
            if (r1 != 0) goto L71
            goto L7b
        L71:
            int r0 = r1.intValue()
            if (r0 != r8) goto L7b
            r10.presentErrorAlert(r5, r1)
            return
        L7b:
            if (r1 != 0) goto L7e
            goto L88
        L7e:
            int r0 = r1.intValue()
            if (r0 != r4) goto L88
            r10.presentErrorAlert(r5, r1)
            return
        L88:
            if (r1 != 0) goto L8b
            goto L95
        L8b:
            int r0 = r1.intValue()
            if (r0 != r11) goto L95
            r10.presentErrorAlert(r5, r1)
            return
        L95:
            if (r1 != 0) goto L99
            goto L10b
        L99:
            int r11 = r1.intValue()
            r0 = 20
            if (r11 != r0) goto L10b
            boolean r11 = r10.isLifecycleStarted
            if (r11 == 0) goto L10b
            com.apple.android.music.mli.MLIViewModel$c r10 = r10.callback
            if (r10 == 0) goto L10b
            kotlin.jvm.internal.l.d(r5)
            r10.g(r5)
            return
        Lb0:
            r10.closeButtonReplyId = r5
            return
        Lb3:
            r10.authenticatonSessionFinishedReplyId = r5
            return
        Lb6:
            if (r1 == 0) goto Lbc
            int r2 = r1.intValue()
        Lbc:
            r10.closeReason = r2
            java.lang.String r11 = r11.f45486b
            if (r11 != 0) goto Lca
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.l.c(r11, r0)
            if (r0 != 0) goto Lcc
        Lca:
            r10.sessionId = r11
        Lcc:
            int r11 = r10.closeReason
            r0 = 0
            if (r11 == r3) goto Le8
            if (r11 == r6) goto Ldd
            if (r11 == r4) goto Ld6
            goto Lf2
        Ld6:
            p202ja.Y.v(r0)
            p202ja.Y.t(r3)
            goto Lf2
        Ldd:
            com.apple.android.music.mli.n r11 = com.apple.android.music.mli.n.REVIEWED
            r10.progressStatus = r11
            p202ja.Y.v(r0)
            p202ja.Y.t(r3)
            goto Lf2
        Le8:
            com.apple.android.music.mli.n r11 = com.apple.android.music.mli.n.REVIEWED
            r10.progressStatus = r11
            p202ja.Y.v(r0)
            p202ja.Y.t(r3)
        Lf2:
            r10.close()
            return
        Lf6:
            u3.a r9 = androidx.lifecycle.c0.a(r10)
            com.apple.android.music.mli.MLIViewModel$f r0 = new com.apple.android.music.mli.MLIViewModel$f
            java.lang.String r2 = r11.f45490f
            java.lang.String r3 = r11.f45491g
            java.lang.String r4 = r11.f45489e
            r7 = 0
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10 = 0
            Nj.C1699g.c(r9, r10, r10, r0, r8)
        L10b:
            return
    }

    public final void postInitialTransferBanner(com.apple.android.music.mli.MLIViewModel.a r3) {
            r2 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            Sa.a0 r3 = new Sa.a0
            r1 = 1
            r3.<init>(r0, r1, r2)
            r2.whenLibraryReady(r3)
            return
    }

    public final void reset() {
            r4 = this;
            java.lang.String r0 = r4.sessionId
            r1 = 0
            r4.sessionId = r1
            u3.a r2 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.mli.MLIViewModel$g r3 = new com.apple.android.music.mli.MLIViewModel$g
            r3.<init>(r0, r4, r1)
            r4 = 3
            Nj.C1699g.c(r2, r1, r1, r3, r4)
            return
    }

    public final void sendCloseButtonClickNotification(java.lang.String r1, java.lang.Integer r2) {
            r0 = this;
            r0.setSimpleResponse(r2, r1)
            return
    }

    public final void setAlbums(int r1) {
            r0 = this;
            r0.albums = r1
            return
    }

    public final void setBannerHandler(p308oi.l<? super Q7.e, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.postBannerAction = r2
            return
    }

    public final void setCallLog(int r1) {
            r0 = this;
            r0.callLog = r1
            return
    }

    public final void setCallbacks(com.apple.android.music.mli.MLIViewModel.c r2) {
            r1 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.callback = r2
            return
    }

    public final void setCloseButtonWithAlert(boolean r1) {
            r0 = this;
            r0.closeButtonWithAlert = r1
            return
    }

    public final void setMetricsActionUrl(java.lang.String r1) {
            r0 = this;
            r0.metricsActionUrl = r1
            return
    }

    public final void setMetricsRefUrl(java.lang.String r1) {
            r0 = this;
            r0.metricsRefUrl = r1
            return
    }

    public final void setProgress(float r1) {
            r0 = this;
            r0.progress = r1
            return
    }

    public final void setProgressStatus(com.apple.android.music.mli.n r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.progressStatus = r2
            return
    }

    public final void setServiceAuthParams(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = r3.authenticatonSessionFinishedReplyId
            if (r0 == 0) goto L1f
            com.apple.android.music.mli.g r0 = new com.apple.android.music.mli.g
            r0.<init>()
            com.apple.android.music.mli.g$c r1 = new com.apple.android.music.mli.g$c
            r1.<init>()
            r0.f45493a = r1
            java.lang.String r2 = "?"
            java.lang.String r4 = A.b.e(r2, r4)
            r1.f45498c = r4
            java.lang.String r4 = r3.authenticatonSessionFinishedReplyId
            r0.f45494b = r4
            r3.callBridgeReply(r0)
        L1f:
            return
    }

    public final void setSessionId(java.lang.String r1) {
            r0 = this;
            r0.sessionId = r1
            return
    }

    public final void setSimpleResponse(java.lang.Integer r2, java.lang.String r3) {
            r1 = this;
            com.apple.android.music.mli.e r0 = new com.apple.android.music.mli.e
            r0.<init>()
            if (r2 != 0) goto Lc
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        Lc:
            r0.f45480a = r2
            if (r3 != 0) goto L12
            java.lang.String r3 = ""
        L12:
            r0.f45481b = r3
            r1.callBridgeReply(r0)
            return
    }

    public final void setSongs(int r1) {
            r0 = this;
            r0.songs = r1
            return
    }

    public final void startFlow(com.apple.android.music.mli.MLIViewModel.a r4) {
            r3 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r4, r0)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            if (r0 == 0) goto L4f
            boolean r1 = r0.isMliEnabled()
            r2 = 1
            if (r1 != r2) goto L4f
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 != 0) goto L33
            java.lang.String r3 = r0.getMliKBArticleLink()
            if (r3 == 0) goto L2f
            r4.C(r3)
            return
        L2f:
            r4.m()
            return
        L33:
            java.lang.String r0 = p202ja.Y.k()
            int r1 = r0.length()
            if (r1 != 0) goto L41
            r4.t()
            return
        L41:
            boolean r1 = p202ja.Y.p()
            if (r1 == 0) goto L4b
            r4.j()
            return
        L4b:
            r3.startProgressBanner(r0, r4)
            return
        L4f:
            r4.m()
            return
    }

    public final void startMliWithDelay(com.apple.android.music.mli.MLIViewModel.a r7) {
            r6 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = r6.sessionId
            if (r0 == 0) goto L4b
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60622t
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 != 0) goto L26
            p202ja.Y.v(r1)
        L26:
            Nj.r0 r2 = r6.progressStartBannerTimer
            if (r2 != 0) goto L43
            u3.a r2 = androidx.lifecycle.c0.a(r6)
            com.apple.android.music.mli.MLIViewModel$i r3 = new com.apple.android.music.mli.MLIViewModel$i
            r4 = 0
            r3.<init>(r6, r0, r4)
            r5 = 3
            Nj.J0 r2 = Nj.C1699g.c(r2, r4, r4, r3, r5)
            com.apple.android.music.mli.h r3 = new com.apple.android.music.mli.h
            r3.<init>(r6, r0, r7)
            r2.G(r3)
            r6.progressStartBannerTimer = r2
        L43:
            if (r0 != 0) goto L48
            r6.startMli(r7)
        L48:
            p202ja.Y.t(r1)
        L4b:
            return
    }

    public final void startProgressBanner(java.lang.String r3, com.apple.android.music.mli.MLIViewModel.a r4) {
            r2 = this;
            java.lang.String r0 = "sessionId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r4)
            O.y r4 = new O.y
            r1 = 1
            r4.<init>(r0, r3, r2, r1)
            r2.whenLibraryReady(r4)
            return
    }
}
