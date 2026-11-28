package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0006]^_`a\\B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bH\u0082@¢\u0006\u0004\b \u0010\nJ\u0015\u0010\"\u001a\u00020!*\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020!0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR\u0018\u0010F\u001a\u00060ER\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0013\u0010Q\u001a\u0004\u0018\u00010N8F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0011\u0010T\u001a\u00020A8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020A0\u000b8F¢\u0006\u0006\u001a\u0004\bU\u0010\u000fR\u0011\u0010Y\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020!0\u000b8F¢\u0006\u0006\u001a\u0004\bZ\u0010\u000f¨\u0006b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager;", "", "Landroid/content/Context;", "context", "LNj/C;", "mainDispatcher", "<init>", "(Landroid/content/Context;LNj/C;)V", "Lce/b;", "getCastContext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "", "LN4/m$g;", "getActiveRoutesFlow", "()LQj/g;", "", "id", "", "selectRoute", "(Ljava/lang/String;)V", "", "reason", "unselectRoute", "(I)V", "release", "()V", "retryCount", "", "delayMillis", "createCastContextWithRetry", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCastContext", "Lca/b;", "toMediaRouteState", "(LN4/m$g;)Lca/b;", "deviceType", "", "isSupported", "(I)Z", "LN4/m;", "mediaRouter", "observeConnectedRoute", "(LN4/m;)V", "Landroid/content/Context;", "LNj/C;", "LNj/G;", "coroutineScope", "LNj/G;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "mediaRouterCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "remoteMediaClientCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "LN4/l;", "mediaRouteSelector", "LN4/l;", "LN4/m;", "castContext", "Lce/b;", "LZj/a;", "castContextMutex", "LZj/a;", "LQj/j0;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "connectionState", "LQj/j0;", "selectedRouteState", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "sessionManagerListener", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "transferCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "Lbe/e$c;", "castListener", "Lbe/e$c;", "Lce/e;", "getCurrentCastSession", "()Lce/e;", "currentCastSession", "getSessionState", "()Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "sessionState", "getSessionStateFlow", "sessionStateFlow", "getRouteState", "()Lca/b;", "routeState", "getRouteStateFlow", "routeStateFlow", "Companion", "SessionListener", "TransferCallback", "CastListener", "MediaRouterCallback", "RemoteMediaClientCallback", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastManager {
    public static final int $stable = 0;
    public static final com.apple.android.music.player.mediarouter.cast.CastManager.Companion Companion = null;
    private static final java.lang.String TAG = null;

    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static com.apple.android.music.player.mediarouter.cast.CastManager instance;
    private volatile p060ce.C3202b castContext;
    private final Zj.a castContextMutex;
    private final p038be.C3116e.c castListener;
    private final Qj.j0<com.apple.android.music.player.mediarouter.cast.CastSessionState> connectionState;
    private final android.content.Context context;
    private final Nj.G coroutineScope;
    private final Nj.C mainDispatcher;
    private final N4.l mediaRouteSelector;
    private final N4.m mediaRouter;
    private final com.apple.android.music.player.mediarouter.cast.CastManager.MediaRouterCallback mediaRouterCallback;
    private final com.apple.android.music.player.mediarouter.cast.CastManager.RemoteMediaClientCallback remoteMediaClientCallback;
    private final Qj.j0<p056ca.b> selectedRouteState;
    private final com.apple.android.music.player.mediarouter.cast.CastManager.SessionListener sessionManagerListener;
    private final com.apple.android.music.player.mediarouter.cast.CastManager.TransferCallback transferCallback;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;", "Lbe/e$c;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V", "", "activeInputState", "", "activeInputStateString", "(I)Ljava/lang/String;", "", "onActiveInputStateChanged", "(I)V", "statusCode", "onApplicationDisconnected", "Lbe/d;", "applicationMetadata", "onApplicationMetadataChanged", "(Lbe/d;)V", "onApplicationStatusChanged", "()V", "onDeviceNameChanged", "standbyState", "onStandbyStateChanged", "onVolumeChanged", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class CastListener extends p038be.C3116e.c {
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager this$0;

        public CastListener(com.apple.android.music.player.mediarouter.cast.CastManager r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        private final java.lang.String activeInputStateString(int r1) {
                r0 = this;
                if (r1 == 0) goto Lb
                r0 = 1
                if (r1 == r0) goto L8
                java.lang.String r0 = "UNKNOWN"
                return r0
            L8:
                java.lang.String r0 = "YES"
                return r0
            Lb:
                java.lang.String r0 = "NO"
                return r0
        }

        @Override // p038be.C3116e.c
        public void onActiveInputStateChanged(int r1) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r0.activeInputStateString(r1)
                return
        }

        @Override // p038be.C3116e.c
        public void onApplicationDisconnected(int r2) {
                r1 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r1 = -999(0xfffffffffffffc19, float:NaN)
                if (r2 < r1) goto L1d
                r1 = 999(0x3e7, float:1.4E-42)
                if (r2 > r1) goto L1d
                if (r2 == 0) goto L16b
                r1 = 7
                if (r2 == r1) goto L16b
                r1 = 14
                if (r2 == r1) goto L16b
                r1 = 15
                if (r2 == r1) goto L16b
                p227ke.d.a(r2)
                goto L16b
            L1d:
                r1 = 2000(0x7d0, float:2.803E-42)
                if (r2 < r1) goto L3a
                r1 = 2049(0x801, float:2.871E-42)
                if (r2 > r1) goto L3a
                r1 = 2015(0x7df, float:2.824E-42)
                if (r2 == r1) goto L16b
                switch(r2) {
                    case 2000: goto L16b;
                    case 2001: goto L16b;
                    case 2002: goto L16b;
                    case 2003: goto L16b;
                    case 2004: goto L16b;
                    case 2005: goto L16b;
                    case 2006: goto L16b;
                    case 2007: goto L16b;
                    default: goto L2c;
                }
            L2c:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Common cast status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L3a:
                r1 = 2050(0x802, float:2.873E-42)
                if (r2 < r1) goto L51
                r1 = 2059(0x80b, float:2.885E-42)
                if (r2 <= r1) goto L43
                goto L51
            L43:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast controller status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L51:
                r1 = 2100(0x834, float:2.943E-42)
                if (r2 < r1) goto L68
                r1 = 2109(0x83d, float:2.955E-42)
                if (r2 <= r1) goto L5a
                goto L68
            L5a:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Media control channel status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L68:
                r1 = 2150(0x866, float:3.013E-42)
                if (r2 < r1) goto L7f
                r1 = 2169(0x879, float:3.04E-42)
                if (r2 <= r1) goto L71
                goto L7f
            L71:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast session status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L7f:
                r1 = 2200(0x898, float:3.083E-42)
                if (r2 < r1) goto L96
                r1 = 2219(0x8ab, float:3.11E-42)
                if (r2 <= r1) goto L88
                goto L96
            L88:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast remote display status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L96:
                r1 = 2250(0x8ca, float:3.153E-42)
                if (r2 < r1) goto Lad
                r1 = 2299(0x8fb, float:3.222E-42)
                if (r2 <= r1) goto L9f
                goto Lad
            L9f:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast socket status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            Lad:
                r1 = 2300(0x8fc, float:3.223E-42)
                if (r2 < r1) goto Lc4
                r1 = 2309(0x905, float:3.236E-42)
                if (r2 <= r1) goto Lb6
                goto Lc4
            Lb6:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast service status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            Lc4:
                r1 = 2310(0x906, float:3.237E-42)
                if (r2 < r1) goto Ldb
                r1 = 2319(0x90f, float:3.25E-42)
                if (r2 <= r1) goto Lcd
                goto Ldb
            Lcd:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Endpoint switch status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            Ldb:
                r1 = 2350(0x92e, float:3.293E-42)
                if (r2 < r1) goto Lf2
                r1 = 2359(0x937, float:3.306E-42)
                if (r2 <= r1) goto Le4
                goto Lf2
            Le4:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast multizone device status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            Lf2:
                r1 = 2400(0x960, float:3.363E-42)
                if (r2 < r1) goto L108
                r1 = 2419(0x973, float:3.39E-42)
                if (r2 <= r1) goto Lfb
                goto L108
            Lfb:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast relay casting status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L108:
                r1 = 2450(0x992, float:3.433E-42)
                if (r2 < r1) goto L11e
                r1 = 2469(0x9a5, float:3.46E-42)
                if (r2 <= r1) goto L111
                goto L11e
            L111:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast nearby casting status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L11e:
                r1 = 2420(0x974, float:3.391E-42)
                if (r2 < r1) goto L134
                r1 = 2439(0x987, float:3.418E-42)
                if (r2 <= r1) goto L127
                goto L134
            L127:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Remote connection status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L134:
                r1 = 2470(0x9a6, float:3.461E-42)
                if (r2 < r1) goto L14a
                r1 = 2479(0x9af, float:3.474E-42)
                if (r2 <= r1) goto L13d
                goto L14a
            L13d:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast application status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L14a:
                r1 = 2490(0x9ba, float:3.489E-42)
                if (r2 < r1) goto L15f
                r1 = 2499(0x9c3, float:3.502E-42)
                if (r2 > r1) goto L15f
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Cast media loading status code "
                r1.<init>(r0)
                r1.append(r2)
                goto L16b
            L15f:
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Unknown cast status code "
                r1.<init>(r0)
                r1.append(r2)
            L16b:
                return
        }

        @Override // p038be.C3116e.c
        public void onApplicationMetadataChanged(p038be.C3115d r1) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                java.util.Objects.toString(r1)
                return
        }

        @Override // p038be.C3116e.c
        public void onApplicationStatusChanged() {
                r1 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                ce.e r1 = r1.getCurrentCastSession()
                if (r1 == 0) goto L1d
                java.lang.String r0 = "Must be called from the main thread."
                p283ne.C5538m.d(r0)
                be.Q r1 = r1.f37264i
                if (r1 == 0) goto L1d
                boolean r0 = r1.j()
                if (r0 == 0) goto L1d
                r1.i()
            L1d:
                return
        }

        @Override // p038be.C3116e.c
        public void onDeviceNameChanged() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r0 = r0.this$0
                ce.e r0 = r0.getCurrentCastSession()
                if (r0 == 0) goto Le
                r0.j()
            Le:
                return
        }

        @Override // p038be.C3116e.c
        public void onStandbyStateChanged(int r1) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r0 = r0.this$0
                ce.e r0 = r0.getCurrentCastSession()
                if (r0 == 0) goto Le
                r0.j()
            Le:
                return
        }

        @Override // p038be.C3116e.c
        public void onVolumeChanged() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r0 = r0.this$0
                ce.e r0 = r0.getCurrentCastSession()
                if (r0 == 0) goto Le
                r0.l()
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u00020\t8\u0002@\u0002X\u0083.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "instance", "Lcom/apple/android/music/player/mediarouter/cast/CastManager;", "getInstance", "context", "Landroid/content/Context;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.player.mediarouter.cast.CastManager getInstance(android.content.Context r4) {
                r3 = this;
                java.lang.String r3 = "context"
                kotlin.jvm.internal.l.g(r4, r3)
                com.apple.android.music.player.mediarouter.cast.CastManager r3 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getInstance$cp()
                r0 = 0
                if (r3 != 0) goto L36
                java.lang.Class<com.apple.android.music.player.mediarouter.cast.CastManager> r3 = com.apple.android.music.player.mediarouter.cast.CastManager.class
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.d r3 = r1.b(r3)
                monitor-enter(r3)
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getInstance$cp()     // Catch: java.lang.Throwable -> L2e
                if (r1 != 0) goto L30
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = new com.apple.android.music.player.mediarouter.cast.CastManager     // Catch: java.lang.Throwable -> L2e
                android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L2e
                java.lang.String r2 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r4, r2)     // Catch: java.lang.Throwable -> L2e
                r2 = 2
                r1.<init>(r4, r0, r2, r0)     // Catch: java.lang.Throwable -> L2e
                com.apple.android.music.player.mediarouter.cast.CastManager.access$setInstance$cp(r1)     // Catch: java.lang.Throwable -> L2e
                goto L30
            L2e:
                r4 = move-exception
                goto L34
            L30:
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2e
                monitor-exit(r3)
                goto L36
            L34:
                monitor-exit(r3)
                throw r4
            L36:
                com.apple.android.music.player.mediarouter.cast.CastManager r3 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getInstance$cp()
                if (r3 == 0) goto L3d
                return r3
            L3d:
                java.lang.String r3 = "instance"
                kotlin.jvm.internal.l.m(r3)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0010J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0014\u0010\u000fJ'\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ!\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "LN4/m$a;", "<init>", "()V", "", "reason", "", "unselectReasonString", "(I)Ljava/lang/String;", "LN4/m;", "router", "LN4/m$g;", "route", "", "onRouteSelected", "(LN4/m;LN4/m$g;)V", "(LN4/m;LN4/m$g;I)V", "selectedRoute", "requestedRoute", "(LN4/m;LN4/m$g;ILN4/m$g;)V", "onRouteUnselected", "onRouteAdded", "onRouteRemoved", "onRouteChanged", "onRouteVolumeChanged", "onRoutePresentationDisplayChanged", "LN4/m$f;", "provider", "onProviderAdded", "(LN4/m;LN4/m$f;)V", "onProviderRemoved", "onProviderChanged", "LN4/q;", "params", "onRouterParamsChanged", "(LN4/m;LN4/q;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MediaRouterCallback extends N4.m.a {
        public static final int $stable = 0;

        public MediaRouterCallback() {
                r0 = this;
                r0.<init>()
                return
        }

        private final java.lang.String unselectReasonString(int r1) {
                r0 = this;
                r0 = 1
                if (r1 == r0) goto L12
                r0 = 2
                if (r1 == r0) goto Lf
                r0 = 3
                if (r1 == r0) goto Lc
                java.lang.String r0 = "UNKNOWN"
                return r0
            Lc:
                java.lang.String r0 = "ROUTE_CHANGED"
                return r0
            Lf:
                java.lang.String r0 = "STOPPED"
                return r0
            L12:
                java.lang.String r0 = "DISCONNECTED"
                return r0
        }

        @Override // N4.m.a
        public void onProviderAdded(N4.m r1, N4.m.f r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "provider"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onProviderChanged(N4.m r1, N4.m.f r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "provider"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onProviderRemoved(N4.m r1, N4.m.f r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "provider"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onRouteAdded(N4.m r1, N4.m.g r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "route"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onRouteChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "route"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onRoutePresentationDisplayChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "route"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onRouteRemoved(N4.m r1, N4.m.g r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "route"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        @p020ai.InterfaceC2824d
        public void onRouteSelected(N4.m r1, N4.m.g r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "route"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onRouteSelected(N4.m r2, N4.m.g r3, int r4) {
                r1 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "route"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r1.unselectReasonString(r4)
                r3.toString()
                return
        }

        @Override // N4.m.a
        public void onRouteSelected(N4.m r2, N4.m.g r3, int r4, N4.m.g r5) {
                r1 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "selectedRoute"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "requestedRoute"
                kotlin.jvm.internal.l.g(r5, r2)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r1.unselectReasonString(r4)
                r3.toString()
                r5.toString()
                return
        }

        @Override // N4.m.a
        @p020ai.InterfaceC2824d
        public void onRouteUnselected(N4.m r1, N4.m.g r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "route"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        public void onRouteUnselected(N4.m r2, N4.m.g r3, int r4) {
                r1 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "route"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r1.unselectReasonString(r4)
                r3.toString()
                return
        }

        @Override // N4.m.a
        public void onRouteVolumeChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "route"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r2.toString()
                return
        }

        @Override // N4.m.a
        @android.annotation.SuppressLint({"RestrictedApi"})
        public void onRouterParamsChanged(N4.m r1, N4.q r2) {
                r0 = this;
                java.lang.String r0 = "router"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                java.util.Objects.toString(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "Lde/h$a;", "<init>", "()V", "", "onAdBreakStatusUpdated", "Lcom/google/android/gms/cast/MediaError;", "mediaError", "onMediaError", "(Lcom/google/android/gms/cast/MediaError;)V", "onMetadataUpdated", "onPreloadStatusUpdated", "onQueueStatusUpdated", "onSendingRemoteMediaRequest", "onStatusUpdated", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RemoteMediaClientCallback extends p082de.C4929h.a {
        public static final int $stable = 0;

        public RemoteMediaClientCallback() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p082de.C4929h.a
        public void onAdBreakStatusUpdated() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                return
        }

        @Override // p082de.C4929h.a
        public void onMediaError(com.google.android.gms.cast.MediaError r1) {
                r0 = this;
                java.lang.String r0 = "mediaError"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                return
        }

        @Override // p082de.C4929h.a
        public void onMetadataUpdated() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                return
        }

        @Override // p082de.C4929h.a
        public void onPreloadStatusUpdated() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                return
        }

        @Override // p082de.C4929h.a
        public void onQueueStatusUpdated() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                return
        }

        @Override // p082de.C4929h.a
        public void onSendingRemoteMediaRequest() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                return
        }

        @Override // p082de.C4929h.a
        public void onStatusUpdated() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "Lce/k;", "Lce/e;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V", "", "reason", "", "reasonString", "(Ljava/lang/Integer;)Ljava/lang/String;", "session", "error", "", "onSessionEnded", "(Lce/e;I)V", "onSessionEnding", "(Lce/e;)V", "onSessionResumeFailed", "", "wasSuspended", "onSessionResumed", "(Lce/e;Z)V", "sesionId", "onSessionResuming", "(Lce/e;Ljava/lang/String;)V", "onSessionStartFailed", "sessionId", "onSessionStarted", "onSessionStarting", "onSessionSuspended", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class SessionListener implements p060ce.InterfaceC3211k<p060ce.C3205e> {
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager this$0;

        public SessionListener(com.apple.android.music.player.mediarouter.cast.CastManager r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        private final java.lang.String reasonString(java.lang.Integer r2) {
                r1 = this;
                if (r2 != 0) goto L3
                goto Lc
            L3:
                int r1 = r2.intValue()
                if (r1 != 0) goto Lc
                java.lang.String r1 = "UNKNOWN_REASON"
                return r1
            Lc:
                if (r2 != 0) goto Lf
                goto L19
            Lf:
                int r1 = r2.intValue()
                r0 = 1
                if (r1 != r0) goto L19
                java.lang.String r1 = "CAST_INTERNAL_ERROR"
                return r1
            L19:
                if (r2 != 0) goto L1c
                goto L26
            L1c:
                int r1 = r2.intValue()
                r0 = 2
                if (r1 != r0) goto L26
                java.lang.String r1 = "CASTING_STOPPED"
                return r1
            L26:
                if (r2 != 0) goto L29
                goto L33
            L29:
                int r1 = r2.intValue()
                r0 = 3
                if (r1 != r0) goto L33
                java.lang.String r1 = "RECEIVER_APP_NOT_RUNNING"
                return r1
            L33:
                if (r2 != 0) goto L36
                goto L40
            L36:
                int r1 = r2.intValue()
                r0 = 4
                if (r1 != r0) goto L40
                java.lang.String r1 = "SESSION_START_FAILED"
                return r1
            L40:
                if (r2 != 0) goto L43
                goto L4d
            L43:
                int r1 = r2.intValue()
                r0 = 5
                if (r1 != r0) goto L4d
                java.lang.String r1 = "SESSION_RESUME_FAILED"
                return r1
            L4d:
                if (r2 != 0) goto L50
                goto L5a
            L50:
                int r1 = r2.intValue()
                r0 = 6
                if (r1 != r0) goto L5a
                java.lang.String r1 = "CAST_SOCKET_ERROR"
                return r1
            L5a:
                if (r2 != 0) goto L5d
                goto L67
            L5d:
                int r1 = r2.intValue()
                r0 = 7
                if (r1 != r0) goto L67
                java.lang.String r1 = "CAST_TIMEOUT"
                return r1
            L67:
                if (r2 != 0) goto L6a
                goto L75
            L6a:
                int r1 = r2.intValue()
                r0 = 8
                if (r1 != r0) goto L75
                java.lang.String r1 = "NETWORK_ERROR"
                return r1
            L75:
                if (r2 != 0) goto L78
                goto L83
            L78:
                int r1 = r2.intValue()
                r0 = 9
                if (r1 != r0) goto L83
                java.lang.String r1 = "CASTING_ROUTE_CHANGED"
                return r1
            L83:
                if (r2 != 0) goto L86
                goto L91
            L86:
                int r1 = r2.intValue()
                r0 = 10
                if (r1 != r0) goto L91
                java.lang.String r1 = "APPLICATION_LAUNCH_ERROR"
                return r1
            L91:
                if (r2 != 0) goto L94
                goto L9f
            L94:
                int r1 = r2.intValue()
                r2 = 11
                if (r1 != r2) goto L9f
                java.lang.String r1 = "CAST_CANCELLED"
                return r1
            L9f:
                r1 = 0
                return r1
        }

        public void onSessionEnded(p060ce.C3205e r2, int r3) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager r0 = r1.this$0
                ce.b r0 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getCastContext$p(r0)
                if (r0 == 0) goto L16
                int r0 = r0.a(r3)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L17
            L16:
                r0 = 0
            L17:
                java.lang.String r0 = r1.reasonString(r0)
                if (r0 != 0) goto L20
                java.lang.String.valueOf(r3)
            L20:
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r3 = r1.this$0
                be.e$c r3 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getCastListener$p(r3)
                r2.m(r3)
                de.h r2 = r2.k()
                if (r2 == 0) goto L44
                com.apple.android.music.player.mediarouter.cast.CastManager r3 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastManager$RemoteMediaClientCallback r3 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getRemoteMediaClientCallback$p(r3)
                java.lang.String r0 = "Must be called from the main thread."
                p283ne.C5538m.d(r0)
                if (r3 == 0) goto L44
                java.util.concurrent.CopyOnWriteArrayList r2 = r2.f56840j
                r2.remove(r3)
            L44:
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected r2 = com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected.INSTANCE
                r1.setValue(r2)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionEnded(p060ce.AbstractC3209i r1, int r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionEnded(r1, r2)
                return
        }

        public void onSessionEnding(p060ce.C3205e r2) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnecting r0 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnecting
                r0.<init>(r2)
                r1.setValue(r0)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionEnding(p060ce.AbstractC3209i r1) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionEnding(r1)
                return
        }

        public void onSessionResumeFailed(p060ce.C3205e r2, int r3) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager r2 = r1.this$0
                ce.b r2 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getCastContext$p(r2)
                if (r2 == 0) goto L16
                int r2 = r2.a(r3)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                goto L17
            L16:
                r2 = 0
            L17:
                java.lang.String r2 = r1.reasonString(r2)
                if (r2 != 0) goto L20
                java.lang.String.valueOf(r3)
            L20:
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected r2 = com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected.INSTANCE
                r1.setValue(r2)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionResumeFailed(p060ce.AbstractC3209i r1, int r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionResumeFailed(r1, r2)
                return
        }

        public void onSessionResumed(p060ce.C3205e r2, boolean r3) {
                r1 = this;
                java.lang.String r3 = "session"
                kotlin.jvm.internal.l.g(r2, r3)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                de.h r3 = r2.k()
                if (r3 == 0) goto L17
                com.apple.android.music.player.mediarouter.cast.CastManager r0 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastManager$RemoteMediaClientCallback r0 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getRemoteMediaClientCallback$p(r0)
                r3.t(r0)
            L17:
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected r3 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected
                r3.<init>(r2)
                r1.setValue(r3)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionResumed(p060ce.AbstractC3209i r1, boolean r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionResumed(r1, r2)
                return
        }

        public void onSessionResuming(p060ce.C3205e r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "sesionId"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting r3 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting
                r3.<init>(r2)
                r1.setValue(r3)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionResuming(p060ce.AbstractC3209i r1, java.lang.String r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionResuming(r1, r2)
                return
        }

        public void onSessionStartFailed(p060ce.C3205e r2, int r3) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager r2 = r1.this$0
                ce.b r2 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getCastContext$p(r2)
                if (r2 == 0) goto L16
                int r2 = r2.a(r3)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                goto L17
            L16:
                r2 = 0
            L17:
                java.lang.String r2 = r1.reasonString(r2)
                if (r2 != 0) goto L20
                java.lang.String.valueOf(r3)
            L20:
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected r2 = com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected.INSTANCE
                r1.setValue(r2)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionStartFailed(p060ce.AbstractC3209i r1, int r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionStartFailed(r1, r2)
                return
        }

        public void onSessionStarted(p060ce.C3205e r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "sessionId"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r3 = r1.this$0
                be.e$c r3 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getCastListener$p(r3)
                java.lang.String r0 = "Must be called from the main thread."
                p283ne.C5538m.d(r0)
                if (r3 == 0) goto L1f
                java.util.HashSet r0 = r2.f37259d
                r0.add(r3)
            L1f:
                de.h r3 = r2.k()
                if (r3 == 0) goto L2e
                com.apple.android.music.player.mediarouter.cast.CastManager r0 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastManager$RemoteMediaClientCallback r0 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getRemoteMediaClientCallback$p(r0)
                r3.t(r0)
            L2e:
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected r3 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected
                r3.<init>(r2)
                r1.setValue(r3)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionStarted(p060ce.AbstractC3209i r1, java.lang.String r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionStarted(r1, r2)
                return
        }

        public void onSessionStarting(p060ce.C3205e r2) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting r0 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting
                r0.<init>(r2)
                r1.setValue(r0)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionStarting(p060ce.AbstractC3209i r1) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionStarting(r1)
                return
        }

        public void onSessionSuspended(p060ce.C3205e r2, int r3) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r1.reasonString(r3)
                de.h r2 = r2.k()
                if (r2 == 0) goto L27
                com.apple.android.music.player.mediarouter.cast.CastManager r3 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastManager$RemoteMediaClientCallback r3 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getRemoteMediaClientCallback$p(r3)
                java.lang.String r0 = "Must be called from the main thread."
                p283ne.C5538m.d(r0)
                if (r3 == 0) goto L27
                java.util.concurrent.CopyOnWriteArrayList r2 = r2.f56840j
                r2.remove(r3)
            L27:
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getConnectionState$p(r1)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected r2 = com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected.INSTANCE
                r1.setValue(r2)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public /* bridge */ /* synthetic */ void onSessionSuspended(p060ce.AbstractC3209i r1, int r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                r0.onSessionSuspended(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "Lce/m;", "<init>", "()V", "", "transferFailedReason", "", "failedString", "(I)Ljava/lang/String;", "transferType", "typeString", "", "onTransferFailed", "(II)V", "Lbe/q;", "sessionState", "onTransferred", "(ILbe/q;)V", "onTransferring", "(I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TransferCallback extends p060ce.AbstractC3213m {
        public static final int $stable = 0;

        public TransferCallback() {
                r0 = this;
                r0.<init>()
                return
        }

        private final java.lang.String failedString(int r1) {
                r0 = this;
                r0 = 100
                if (r1 == r0) goto Le
                r0 = 101(0x65, float:1.42E-43)
                if (r1 == r0) goto Lb
                java.lang.String r0 = "UNKNOWN"
                return r0
            Lb:
                java.lang.String r0 = "TIMEOUT"
                return r0
            Le:
                java.lang.String r0 = "STORE_SESSION_STATE"
                return r0
        }

        private final java.lang.String typeString(int r1) {
                r0 = this;
                r0 = 1
                if (r1 != r0) goto L6
                java.lang.String r0 = "REMOTE_TO_LOCAL"
                return r0
            L6:
                java.lang.String r0 = "UNKNOWN"
                return r0
        }

        @Override // p060ce.AbstractC3213m
        public void onTransferFailed(int r1, int r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r0.typeString(r1)
                r0.failedString(r2)
                return
        }

        @Override // p060ce.AbstractC3213m
        public void onTransferred(int r2, p038be.C3128q r3) {
                r1 = this;
                java.lang.String r0 = "sessionState"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r1.typeString(r2)
                return
        }

        @Override // p060ce.AbstractC3213m
        public void onTransferring(int r1) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                r0.typeString(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lce/b;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2", f = "CastManager.kt", l = {205, 205}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super p060ce.C3202b>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager this$0;

        public AnonymousClass2(com.apple.android.music.player.mediarouter.cast.CastManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass2> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super p060ce.C3202b> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2 r0 = (com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super p060ce.C3202b> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r5)
                goto L41
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                java.lang.Object r1 = r4.L$0
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r5)
                goto L35
            L20:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                r1 = r5
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                com.apple.android.music.player.mediarouter.cast.CastManager r5 = r4.this$0
                r4.L$0 = r1
                r4.label = r3
                java.lang.Object r5 = com.apple.android.music.player.mediarouter.cast.CastManager.access$createCastContext(r5, r4)
                if (r5 != r0) goto L35
                goto L40
            L35:
                r3 = 0
                r4.L$0 = r3
                r4.label = r2
                java.lang.Object r4 = r1.emit(r5, r4)
                if (r4 != r0) goto L41
            L40:
                return r0
            L41:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"LQj/h;", "Lce/b;", "", "cause", "", "attempt", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3", f = "CastManager.kt", l = {208}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends p150gi.i implements p308oi.r<Qj.InterfaceC1833h<? super p060ce.C3202b>, java.lang.Throwable, java.lang.Long, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ int $retryCount;
        /* synthetic */ long J$0;
        /* synthetic */ java.lang.Object L$0;
        int label;

        public AnonymousClass3(long r1, int r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass3> r4) {
                r0 = this;
                r0.$delayMillis = r1
                r0.$retryCount = r3
                r1 = 4
                r0.<init>(r1, r4)
                return
        }

        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super p060ce.C3202b> r3, java.lang.Throwable r4, long r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
                r2 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3 r3 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3
                long r0 = r2.$delayMillis
                int r2 = r2.$retryCount
                r3.<init>(r0, r2, r7)
                r3.L$0 = r4
                r3.J$0 = r5
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r3.invokeSuspend(r2)
                return r2
        }

        @Override // p308oi.r
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super p060ce.C3202b> r7, java.lang.Throwable r8, java.lang.Long r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
                r6 = this;
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                r2 = r8
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.Number r9 = (java.lang.Number) r9
                long r3 = r9.longValue()
                r5 = r10
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r0 = r6
                java.lang.Object r6 = r0.invoke(r1, r2, r3, r5)
                return r6
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                long r0 = r7.J$0
                p020ai.r.b(r8)
                goto L31
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L17:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.L$0
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                long r3 = r7.J$0
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                long r5 = r7.$delayMillis
                r7.J$0 = r3
                r7.label = r2
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L30
                return r0
            L30:
                r0 = r3
            L31:
                int r7 = r7.$retryCount
                long r7 = (long) r7
                int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r7 >= 0) goto L39
                goto L3a
            L39:
                r2 = 0
            L3a:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LQj/h;", "Lce/b;", "", "cause", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4", f = "CastManager.kt", l = {213}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super p060ce.C3202b>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        /* synthetic */ java.lang.Object L$1;
        int label;

        public AnonymousClass4(kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass4> r2) {
                r1 = this;
                r0 = 3
                r1.<init>(r0, r2)
                return
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super p060ce.C3202b> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4
                r0.<init>(r3)
                r0.L$0 = r1
                r0.L$1 = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super p060ce.C3202b> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                java.lang.Object r0 = r0.invoke2(r1, r2, r3)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L3d
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                java.lang.Object r1 = r6.L$1
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                com.apple.android.music.player.mediarouter.cast.CastManager.access$getTAG$cp()
                com.google.firebase.crashlytics.FirebaseCrashlytics r3 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
                java.lang.Exception r4 = new java.lang.Exception
                java.lang.String r5 = "Error creating cast context"
                r4.<init>(r5, r1)
                r3.recordException(r4)
                r1 = 0
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r6 = r7.emit(r1, r6)
                if (r6 != r0) goto L3d
                return r0
            L3d:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LPj/t;", "", "LN4/m$g;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1", f = "CastManager.kt", l = {165, 167}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Pj.t<? super java.util.List<? extends N4.m.g>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager this$0;

        public AnonymousClass1(com.apple.android.music.player.mediarouter.cast.CastManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        public static final /* synthetic */ java.util.List access$invokeSuspend$getRoutes(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
                java.util.List r0 = invokeSuspend$getRoutes(r0)
                return r0
        }

        public static /* synthetic */ kotlin.Unit c(com.apple.android.music.player.mediarouter.cast.CastManager r0, com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1 r1) {
                kotlin.Unit r0 = invokeSuspend$lambda$2(r0, r1)
                return r0
        }

        private static final java.util.List<N4.m.g> invokeSuspend$getRoutes(com.apple.android.music.player.mediarouter.cast.CastManager r5) {
                N4.m r0 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouter$p(r5)
                r0.getClass()
                java.util.ArrayList r0 = N4.m.f()
                java.lang.String r1 = "getRoutes(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Iterator r0 = r0.iterator()
            L19:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L59
                java.lang.Object r2 = r0.next()
                r3 = r2
                N4.m$g r3 = (N4.m.g) r3
                r3.getClass()
                N4.m.b()
                N4.a r4 = N4.m.c()
                N4.m$g r4 = r4.w
                if (r4 == 0) goto L51
                if (r4 != r3) goto L37
                goto L19
            L37:
                boolean r4 = r3.f12857g
                if (r4 == 0) goto L19
                N4.l r4 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouteSelector$p(r5)
                boolean r4 = r3.h(r4)
                if (r4 == 0) goto L19
                int r3 = r3.f12863n
                boolean r3 = com.apple.android.music.player.mediarouter.cast.CastManager.access$isSupported(r5, r3)
                if (r3 == 0) goto L19
                r1.add(r2)
                goto L19
            L51:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "There is no default route.  The media router has not yet been fully initialized."
                r5.<init>(r0)
                throw r5
            L59:
                com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$invokeSuspend$getRoutes$$inlined$sortedBy$1 r5 = new com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$invokeSuspend$getRoutes$$inlined$sortedBy$1
                r5.<init>()
                java.util.List r5 = p042bi.v.E0(r1, r5)
                return r5
        }

        private static final kotlin.Unit invokeSuspend$lambda$2(com.apple.android.music.player.mediarouter.cast.CastManager r0, com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1 r1) {
                N4.m r0 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouter$p(r0)
                r0.j(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Pj.t<? super java.util.List<? extends N4.m.g>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Pj.t<? super java.util.List<? extends N4.m.g>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Pj.t r1 = (Pj.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L6a
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                java.lang.Object r1 = r6.L$1
                com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1 r1 = (com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1) r1
                java.lang.Object r3 = r6.L$0
                Pj.t r3 = (Pj.t) r3
                p020ai.r.b(r7)
                goto L55
            L24:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Pj.t r7 = (Pj.t) r7
                com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1
                com.apple.android.music.player.mediarouter.cast.CastManager r4 = r6.this$0
                r1.<init>(r7, r4)
                com.apple.android.music.player.mediarouter.cast.CastManager r4 = r6.this$0
                N4.m r4 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouter$p(r4)
                com.apple.android.music.player.mediarouter.cast.CastManager r5 = r6.this$0
                N4.l r5 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouteSelector$p(r5)
                r4.a(r5, r1, r3)
                com.apple.android.music.player.mediarouter.cast.CastManager r4 = r6.this$0
                java.util.List r4 = invokeSuspend$getRoutes(r4)
                r6.L$0 = r7
                r6.L$1 = r1
                r6.label = r3
                java.lang.Object r3 = r7.I(r4, r6)
                if (r3 != r0) goto L54
                goto L69
            L54:
                r3 = r7
            L55:
                com.apple.android.music.player.mediarouter.cast.CastManager r7 = r6.this$0
                com.apple.android.music.player.mediarouter.cast.b r4 = new com.apple.android.music.player.mediarouter.cast.b
                r4.<init>(r7, r1)
                r7 = 0
                r6.L$0 = r7
                r6.L$1 = r7
                r6.label = r2
                java.lang.Object r6 = Pj.r.a(r3, r4, r6)
                if (r6 != r0) goto L6a
            L69:
                return r0
            L6a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$getCastContext$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager", f = "CastManager.kt", l = {549, 121}, m = "getCastContext")
    public static final class C39471 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager this$0;

        public C39471(com.apple.android.music.player.mediarouter.cast.CastManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastManager.C39471> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.player.mediarouter.cast.CastManager r2 = r1.this$0
                java.lang.Object r1 = r2.getCastContext(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lca/b;", "it", "", "<anonymous>", "(Lca/b;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2", f = "CastManager.kt", l = {}, m = "invokeSuspend")
    public static final class C39482 extends p150gi.i implements p308oi.p<p056ca.b, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager this$0;

        public C39482(com.apple.android.music.player.mediarouter.cast.CastManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastManager.C39482> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(p056ca.b r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2 r0 = (com.apple.android.music.player.mediarouter.cast.CastManager.C39482) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(p056ca.b r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                ca.b r1 = (p056ca.b) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.label
                if (r0 != 0) goto L19
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.L$0
                ca.b r2 = (p056ca.b) r2
                com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.this$0
                Qj.j0 r1 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getSelectedRouteState$p(r1)
                r1.setValue(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L19:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    static {
            com.apple.android.music.player.mediarouter.cast.CastManager$Companion r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.player.mediarouter.cast.CastManager.Companion = r0
            r0 = 8
            com.apple.android.music.player.mediarouter.cast.CastManager.$stable = r0
            java.lang.String r0 = "CastManager"
            com.apple.android.music.player.mediarouter.cast.CastManager.TAG = r0
            return
    }

    private CastManager(android.content.Context r5, Nj.C r6) {
            r4 = this;
            r4.<init>()
            r4.context = r5
            r4.mainDispatcher = r6
            Nj.L0 r0 = Gj.p.c()
            ei.e r6 = ei.e.a.C0675a.c(r0, r6)
            Uj.d r6 = Nj.H.a(r6)
            r4.coroutineScope = r6
            com.apple.android.music.player.mediarouter.cast.CastManager$MediaRouterCallback r6 = new com.apple.android.music.player.mediarouter.cast.CastManager$MediaRouterCallback
            r6.<init>()
            r4.mediaRouterCallback = r6
            com.apple.android.music.player.mediarouter.cast.CastManager$RemoteMediaClientCallback r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$RemoteMediaClientCallback
            r0.<init>()
            r4.remoteMediaClientCallback = r0
            java.lang.String r0 = "android.media.intent.category.REMOTE_PLAYBACK"
            java.util.List r0 = Bd.c.l(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 != 0) goto L5d
            java.util.Iterator r0 = r0.iterator()
        L36:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5d
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L55
            if (r2 != 0) goto L4b
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L4b:
            boolean r3 = r2.contains(r1)
            if (r3 != 0) goto L36
            r2.add(r1)
            goto L36
        L55:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "category must not be null"
            r4.<init>(r5)
            throw r4
        L5d:
            if (r2 != 0) goto L62
            N4.l r0 = N4.l.f12822c
            goto L72
        L62:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "controlCategories"
            r0.putStringArrayList(r1, r2)
            N4.l r1 = new N4.l
            r1.<init>(r0, r2)
            r0 = r1
        L72:
            java.lang.String r1 = "build(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r4.mediaRouteSelector = r0
            N4.m r5 = N4.m.d(r5)
            r1 = 4
            r5.a(r0, r6, r1)
            r4.observeConnectedRoute(r5)
            r4.mediaRouter = r5
            Zj.c r5 = Zj.d.a()
            r4.castContextMutex = r5
            com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected r5 = com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected.INSTANCE
            Qj.y0 r5 = Qj.z0.a(r5)
            r4.connectionState = r5
            N4.m$g r5 = N4.m.g()
            ca.b r5 = r4.toMediaRouteState(r5)
            Qj.y0 r5 = Qj.z0.a(r5)
            r4.selectedRouteState = r5
            com.apple.android.music.player.mediarouter.cast.CastManager$SessionListener r5 = new com.apple.android.music.player.mediarouter.cast.CastManager$SessionListener
            r5.<init>(r4)
            r4.sessionManagerListener = r5
            com.apple.android.music.player.mediarouter.cast.CastManager$TransferCallback r5 = new com.apple.android.music.player.mediarouter.cast.CastManager$TransferCallback
            r5.<init>()
            r4.transferCallback = r5
            com.apple.android.music.player.mediarouter.cast.CastManager$CastListener r5 = new com.apple.android.music.player.mediarouter.cast.CastManager$CastListener
            r5.<init>(r4)
            r4.castListener = r5
            return
    }

    public CastManager(android.content.Context r1, Nj.C r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            Oj.e r2 = r2.z0()
        Lc:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$createCastContext(com.apple.android.music.player.mediarouter.cast.CastManager r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.createCastContext(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$createCastContextWithRetry(com.apple.android.music.player.mediarouter.cast.CastManager r0, int r1, long r2, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.createCastContextWithRetry(r1, r2, r4)
            return r0
    }

    public static final /* synthetic */ p060ce.C3202b access$getCastContext$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            ce.b r0 = r0.castContext
            return r0
    }

    public static final /* synthetic */ p038be.C3116e.c access$getCastListener$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            be.e$c r0 = r0.castListener
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$getConnectionState$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            Qj.j0<com.apple.android.music.player.mediarouter.cast.CastSessionState> r0 = r0.connectionState
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getContext$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            android.content.Context r0 = r0.context
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager access$getInstance$cp() {
            com.apple.android.music.player.mediarouter.cast.CastManager r0 = com.apple.android.music.player.mediarouter.cast.CastManager.instance
            return r0
    }

    public static final /* synthetic */ N4.l access$getMediaRouteSelector$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            N4.l r0 = r0.mediaRouteSelector
            return r0
    }

    public static final /* synthetic */ N4.m access$getMediaRouter$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            N4.m r0 = r0.mediaRouter
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager.RemoteMediaClientCallback access$getRemoteMediaClientCallback$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            com.apple.android.music.player.mediarouter.cast.CastManager$RemoteMediaClientCallback r0 = r0.remoteMediaClientCallback
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$getSelectedRouteState$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            Qj.j0<ca.b> r0 = r0.selectedRouteState
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager.SessionListener access$getSessionManagerListener$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            com.apple.android.music.player.mediarouter.cast.CastManager$SessionListener r0 = r0.sessionManagerListener
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.player.mediarouter.cast.CastManager.TAG
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastManager.TransferCallback access$getTransferCallback$p(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            com.apple.android.music.player.mediarouter.cast.CastManager$TransferCallback r0 = r0.transferCallback
            return r0
    }

    public static final /* synthetic */ boolean access$isSupported(com.apple.android.music.player.mediarouter.cast.CastManager r0, int r1) {
            boolean r0 = r0.isSupported(r1)
            return r0
    }

    public static final /* synthetic */ void access$setInstance$cp(com.apple.android.music.player.mediarouter.cast.CastManager r0) {
            com.apple.android.music.player.mediarouter.cast.CastManager.instance = r0
            return
    }

    public static final /* synthetic */ p056ca.b access$toMediaRouteState(com.apple.android.music.player.mediarouter.cast.CastManager r0, N4.m.g r1) {
            ca.b r0 = r0.toMediaRouteState(r1)
            return r0
    }

    private final java.lang.Object createCastContext(kotlin.coroutines.Continuation<? super p060ce.C3202b> r4) {
            r3 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            java.util.concurrent.ScheduledExecutorService r4 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor()
            android.content.Context r1 = access$getContext$p(r3)     // Catch: java.lang.IllegalStateException -> L41
            Ve.F r1 = p060ce.C3202b.d(r1, r4)     // Catch: java.lang.IllegalStateException -> L41
            com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$1 r2 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$1     // Catch: java.lang.IllegalStateException -> L41
            r2.<init>(r3, r0)     // Catch: java.lang.IllegalStateException -> L41
            com.apple.android.music.player.mediarouter.cast.CastManager$sam$com_google_android_gms_tasks_OnSuccessListener$0 r3 = new com.apple.android.music.player.mediarouter.cast.CastManager$sam$com_google_android_gms_tasks_OnSuccessListener$0     // Catch: java.lang.IllegalStateException -> L41
            r3.<init>(r2)     // Catch: java.lang.IllegalStateException -> L41
            Ve.E r2 = Ve.m.f24188a     // Catch: java.lang.IllegalStateException -> L41
            r1.g(r2, r3)     // Catch: java.lang.IllegalStateException -> L41
            com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$2 r3 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$2     // Catch: java.lang.IllegalStateException -> L41
            r3.<init>(r0)     // Catch: java.lang.IllegalStateException -> L41
            r1.a(r2, r3)     // Catch: java.lang.IllegalStateException -> L41
            com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$3 r3 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$3     // Catch: java.lang.IllegalStateException -> L41
            r3.<init>(r0)     // Catch: java.lang.IllegalStateException -> L41
            r1.d(r3)     // Catch: java.lang.IllegalStateException -> L41
            com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$4 r3 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$4     // Catch: java.lang.IllegalStateException -> L41
            r3.<init>(r4)     // Catch: java.lang.IllegalStateException -> L41
            r0.u(r3)     // Catch: java.lang.IllegalStateException -> L41
            goto L55
        L41:
            r3 = move-exception
            access$getTAG$cp()
            r4.shutdown()
            boolean r4 = r0.isActive()
            if (r4 == 0) goto L55
            ai.q$a r3 = p020ai.r.a(r3)
            r0.resumeWith(r3)
        L55:
            java.lang.Object r3 = r0.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r3
    }

    private final java.lang.Object createCastContextWithRetry(int r3, long r4, kotlin.coroutines.Continuation<? super p060ce.C3202b> r6) {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2
            r1 = 0
            r0.<init>(r2, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r0)
            com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3
            r0.<init>(r4, r3, r1)
            Qj.C r3 = new Qj.C
            r3.<init>(r2, r0)
            com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4 r2 = new com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4
            r2.<init>(r1)
            Qj.z r4 = new Qj.z
            r4.<init>(r3, r2)
            java.lang.Object r2 = com.apple.android.music.library3.Q0.x(r4, r6)
            return r2
    }

    public static /* synthetic */ java.lang.Object createCastContextWithRetry$default(com.apple.android.music.player.mediarouter.cast.CastManager r0, int r1, long r2, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L5
            r1 = 3
        L5:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r2 = 1000(0x3e8, double:4.94E-321)
        Lb:
            java.lang.Object r0 = r0.createCastContextWithRetry(r1, r2, r4)
            return r0
    }

    private final boolean isSupported(int r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    private final void observeConnectedRoute(N4.m r4) {
            r3 = this;
            com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1
            r1 = 0
            r0.<init>(r4, r3, r1)
            Qj.b r0 = com.apple.android.music.library3.Q0.h(r0)
            Qj.r r2 = new Qj.r
            r2.<init>(r0, r1)
            E7.l r0 = new E7.l
            r0.<init>(r2)
            com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1 r2 = new com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1
            r2.<init>(r0, r3, r4)
            com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2 r4 = new com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2
            r4.<init>(r3, r1)
            Qj.b0 r0 = new Qj.b0
            r0.<init>(r2, r4)
            Nj.G r3 = r3.coroutineScope
            com.apple.android.music.library3.Q0.B(r0, r3)
            return
    }

    private final p056ca.b toMediaRouteState(N4.m.g r2) {
            r1 = this;
            if (r2 != 0) goto L5
            ca.b$c r1 = ca.b.c.f36643a
            return r1
        L5:
            N4.m.b()
            N4.a r1 = N4.m.c()
            N4.m$g r1 = r1.w
            if (r1 == 0) goto L38
            if (r1 != r2) goto L13
            goto L1e
        L13:
            N4.m.b()
            N4.a r1 = N4.m.c()
            N4.m$g r1 = r1.f12738x
            if (r1 != r2) goto L21
        L1e:
            ca.b$c r1 = ca.b.c.f36643a
            return r1
        L21:
            int r1 = r2.f12859i
            r0 = 1
            if (r1 == r0) goto L32
            r0 = 2
            if (r1 == r0) goto L2c
            ca.b$c r1 = ca.b.c.f36643a
            return r1
        L2c:
            ca.b$a r1 = new ca.b$a
            r1.<init>(r2)
            return r1
        L32:
            ca.b$b r1 = new ca.b$b
            r1.<init>(r2)
            return r1
        L38:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "There is no default route.  The media router has not yet been fully initialized."
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ void unselectRoute$default(com.apple.android.music.player.mediarouter.cast.CastManager r0, int r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            r0.unselectRoute(r1)
            return
    }

    public final Qj.InterfaceC1832g<java.util.List<N4.m.g>> getActiveRoutesFlow() {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1
            r1 = 0
            r0.<init>(r2, r1)
            Qj.b r0 = com.apple.android.music.library3.Q0.h(r0)
            Nj.C r2 = r2.mainDispatcher
            Qj.g r2 = com.apple.android.music.library3.Q0.z(r0, r2)
            return r2
    }

    public final java.lang.Object getCastContext(kotlin.coroutines.Continuation<? super p060ce.C3202b> r11) {
            r10 = this;
            boolean r0 = r11 instanceof com.apple.android.music.player.mediarouter.cast.CastManager.C39471
            if (r0 == 0) goto L14
            r0 = r11
            com.apple.android.music.player.mediarouter.cast.CastManager$getCastContext$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastManager.C39471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.apple.android.music.player.mediarouter.cast.CastManager$getCastContext$1 r0 = new com.apple.android.music.player.mediarouter.cast.CastManager$getCastContext$1
            r0.<init>(r10, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r5.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            r8 = 0
            if (r1 == 0) goto L52
            if (r1 == r3) goto L46
            if (r1 != r2) goto L3e
            java.lang.Object r10 = r5.L$2
            com.apple.android.music.player.mediarouter.cast.CastManager r10 = (com.apple.android.music.player.mediarouter.cast.CastManager) r10
            java.lang.Object r0 = r5.L$1
            r1 = r0
            Zj.a r1 = (Zj.a) r1
            java.lang.Object r0 = r5.L$0
            com.apple.android.music.player.mediarouter.cast.CastManager r0 = (com.apple.android.music.player.mediarouter.cast.CastManager) r0
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L3a
            goto L85
        L3a:
            r0 = move-exception
            r10 = r0
            goto Lad
        L3e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L46:
            java.lang.Object r10 = r5.L$1
            Zj.a r10 = (Zj.a) r10
            java.lang.Object r1 = r5.L$0
            com.apple.android.music.player.mediarouter.cast.CastManager r1 = (com.apple.android.music.player.mediarouter.cast.CastManager) r1
            p020ai.r.b(r11)
            goto L6a
        L52:
            p020ai.r.b(r11)
            ce.b r11 = r10.castContext
            if (r11 != 0) goto Lb1
            Zj.a r11 = r10.castContextMutex
            r5.L$0 = r10
            r5.L$1 = r11
            r5.label = r3
            java.lang.Object r1 = r11.a(r5)
            if (r1 != r0) goto L68
            goto L81
        L68:
            r1 = r10
            r10 = r11
        L6a:
            ce.b r11 = r1.castContext     // Catch: java.lang.Throwable -> L9f
            if (r11 != 0) goto La4
            r5.L$0 = r1     // Catch: java.lang.Throwable -> L9f
            r5.L$1 = r10     // Catch: java.lang.Throwable -> L9f
            r5.L$2 = r1     // Catch: java.lang.Throwable -> L9f
            r5.label = r2     // Catch: java.lang.Throwable -> L9f
            r6 = 3
            r7 = 0
            r2 = 0
            r3 = 0
            java.lang.Object r11 = createCastContextWithRetry$default(r1, r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L9f
            if (r11 != r0) goto L82
        L81:
            return r0
        L82:
            r0 = r1
            r1 = r10
            r10 = r0
        L85:
            ce.b r11 = (p060ce.C3202b) r11     // Catch: java.lang.Throwable -> L3a
            if (r11 == 0) goto L9a
            ce.j r2 = r11.c()     // Catch: java.lang.Throwable -> L3a
            ce.e r2 = r2.c()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L9b
            com.apple.android.music.player.mediarouter.cast.CastManager$SessionListener r3 = r0.sessionManagerListener     // Catch: java.lang.Throwable -> L3a
            r4 = 0
            r3.onSessionResumed(r2, r4)     // Catch: java.lang.Throwable -> L3a
            goto L9b
        L9a:
            r11 = r8
        L9b:
            r10.castContext = r11     // Catch: java.lang.Throwable -> L3a
            r10 = r0
            goto La7
        L9f:
            r0 = move-exception
            r11 = r0
            r1 = r10
            r10 = r11
            goto Lad
        La4:
            r9 = r1
            r1 = r10
            r10 = r9
        La7:
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3a
            r1.b(r8)
            goto Lb1
        Lad:
            r1.b(r8)
            throw r10
        Lb1:
            ce.b r10 = r10.castContext
            return r10
    }

    public final p060ce.C3205e getCurrentCastSession() {
            r0 = this;
            ce.b r0 = r0.castContext
            if (r0 == 0) goto Lf
            ce.j r0 = r0.c()
            if (r0 == 0) goto Lf
            ce.e r0 = r0.c()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public final p056ca.b getRouteState() {
            r0 = this;
            Qj.j0<ca.b> r0 = r0.selectedRouteState
            java.lang.Object r0 = r0.getValue()
            ca.b r0 = (p056ca.b) r0
            return r0
    }

    public final Qj.InterfaceC1832g<p056ca.b> getRouteStateFlow() {
            r0 = this;
            Qj.j0<ca.b> r0 = r0.selectedRouteState
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            return r0
    }

    public final com.apple.android.music.player.mediarouter.cast.CastSessionState getSessionState() {
            r0 = this;
            Qj.j0<com.apple.android.music.player.mediarouter.cast.CastSessionState> r0 = r0.connectionState
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.player.mediarouter.cast.CastSessionState r0 = (com.apple.android.music.player.mediarouter.cast.CastSessionState) r0
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.player.mediarouter.cast.CastSessionState> getSessionStateFlow() {
            r0 = this;
            Qj.j0<com.apple.android.music.player.mediarouter.cast.CastSessionState> r0 = r0.connectionState
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            return r0
    }

    public final void release() {
            r3 = this;
            ce.b r0 = r3.castContext
            if (r0 == 0) goto L11
            ce.j r0 = r0.c()
            if (r0 == 0) goto L11
            com.apple.android.music.player.mediarouter.cast.CastManager$SessionListener r1 = r3.sessionManagerListener
            java.lang.Class<ce.e> r2 = p060ce.C3205e.class
            r0.e(r1, r2)
        L11:
            ce.b r0 = r3.castContext
            if (r0 == 0) goto L1a
            com.apple.android.music.player.mediarouter.cast.CastManager$TransferCallback r1 = r3.transferCallback
            r0.f(r1)
        L1a:
            r0 = 0
            r1 = 1
            r2 = 0
            unselectRoute$default(r3, r0, r1, r2)
            N4.m r0 = r3.mediaRouter
            com.apple.android.music.player.mediarouter.cast.CastManager$MediaRouterCallback r1 = r3.mediaRouterCallback
            r0.j(r1)
            Qj.j0<com.apple.android.music.player.mediarouter.cast.CastSessionState> r0 = r3.connectionState
            com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected r1 = com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected.INSTANCE
            r0.setValue(r1)
            Nj.G r3 = r3.coroutineScope
            Nj.H.d(r3, r2)
            return
    }

    public final void selectRoute(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r4, r0)
            N4.m r0 = r3.mediaRouter
            r0.getClass()
            java.util.ArrayList r0 = N4.m.f()
            java.lang.String r1 = "getRoutes(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()
            r2 = r1
            N4.m$g r2 = (N4.m.g) r2
            java.lang.String r2 = r2.f12853c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L17
            goto L2e
        L2d:
            r1 = 0
        L2e:
            N4.m$g r1 = (N4.m.g) r1
            if (r1 == 0) goto L3b
            N4.m r3 = r3.mediaRouter
            r3.getClass()
            r3 = 1
            r1.l(r3)
        L3b:
            return
    }

    public final void unselectRoute() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            unselectRoute$default(r3, r2, r0, r1)
            return
    }

    public final void unselectRoute(int r1) {
            r0 = this;
            N4.m r0 = r0.mediaRouter
            r0.getClass()
            N4.m.m(r1)
            return
    }
}
