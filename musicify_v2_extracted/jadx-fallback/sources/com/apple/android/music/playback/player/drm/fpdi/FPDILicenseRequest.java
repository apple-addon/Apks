package com.apple.android.music.playback.player.drm.fpdi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\fJ\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\fJ)\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R&\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R(\u00101\u001a\u0004\u0018\u00010\r2\b\u00100\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;", "Landroidx/media3/exoplayer/drm/j;", "Landroid/content/Context;", "context", "", "pssh", "Lkotlin/Function1;", "", "callback", "<init>", "(Landroid/content/Context;[BLoi/l;)V", "releaseDrm", "()V", "Ljava/lang/Exception;", "error", "fail", "(Ljava/lang/Exception;)V", "Lz3/r;", "createFormatWithDRMData", "([B)Lz3/r;", "Lz3/w;", "createFPDIMediaItem", "()Lz3/w;", "generateChallenge", "release", "", "windowIndex", "LR3/v$b;", "mediaPeriodId", "state", "onDrmSessionAcquired", "(ILR3/v$b;I)V", "onDrmSessionManagerError", "(ILR3/v$b;Ljava/lang/Exception;)V", "onDrmSessionReleased", "(ILR3/v$b;)V", "Landroid/content/Context;", "[B", "Loi/l;", "Landroidx/media3/exoplayer/drm/k;", "drmSessionManager", "Landroidx/media3/exoplayer/drm/k;", "Landroidx/media3/exoplayer/drm/f;", "drmSession", "Landroidx/media3/exoplayer/drm/f;", "", "certEvicted", "Z", "value", "lastFailure", "Ljava/lang/Exception;", "getLastFailure", "()Ljava/lang/Exception;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "playbackCertificateManager", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FPDILicenseRequest implements androidx.media3.exoplayer.drm.j {
    private static final java.lang.String BLAME_CLASS = "com.apple.android.music.playback.player.drm.fpdi.FpdiFailure";
    private static final java.lang.String CERT_PARSE_FAILURE = "Failed to parse signed service certificate";
    public static final com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion Companion = null;
    private static final java.lang.String DEFAULT_LICENSE_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/fpsRequest";
    private static final java.util.UUID DRM_SCHEME_UUID = null;
    private static final java.lang.String ID = "FPDIFullMode";
    private static final int MAX_CAUSE_DEPTH = 10;
    private static final java.lang.String TAG = null;
    private static final java.lang.String TITLE = "fpdi";
    private static final java.lang.String URL = "https://fpdi-fullmode.com";
    private p308oi.l<? super byte[], kotlin.Unit> callback;
    private boolean certEvicted;
    private final android.content.Context context;
    private androidx.media3.exoplayer.drm.f drmSession;
    private androidx.media3.exoplayer.drm.k drmSessionManager;
    private android.os.Handler handler;
    private android.os.HandlerThread handlerThread;
    private volatile java.lang.Exception lastFailure;
    private com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager playbackCertificateManager;
    private final byte[] pssh;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0014\u0010&\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010(\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001c¨\u0006,"}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;", "", "<init>", "()V", "", "t", "Ljava/lang/StackTraceElement;", "marker", "(Ljava/lang/Throwable;)Ljava/lang/StackTraceElement;", "LFj/i;", "causes", "(Ljava/lang/Throwable;)LFj/i;", "", "causeChain", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "isTransportFault", "(Ljava/lang/Throwable;)Z", "Landroid/content/Context;", "context", "Ljava/lang/Exception;", "cause", "Lrg/b$a;", "customKeysAndValues", "", "recordNonFatal", "(Landroid/content/Context;Ljava/lang/Exception;Lrg/b$a;)V", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Ljava/util/UUID;", "DRM_SCHEME_UUID", "Ljava/util/UUID;", "ID", "URL", "TITLE", "DEFAULT_LICENSE_URL", "CERT_PARSE_FAILURE", "", "MAX_CAUSE_DEPTH", "I", "BLAME_CLASS", "FpdiException", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @androidx.annotation.Keep
        @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion$FpdiException;", "Ljava/lang/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class FpdiException extends java.lang.Exception {
            public FpdiException(java.lang.Throwable r5) {
                    r4 = this;
                    java.lang.String r0 = "cause"
                    kotlin.jvm.internal.l.g(r5, r0)
                    com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion r0 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion
                    java.lang.String r1 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion.access$causeChain(r0, r5)
                    r4.<init>(r1)
                    Fj.i r5 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion.access$causes(r0, r5)
                    java.util.List r5 = Fj.t.M(r5)
                    java.lang.Object r1 = p042bi.v.l0(r5)
                    java.lang.Throwable r1 = (java.lang.Throwable) r1
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.lang.StackTraceElement r0 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion.access$marker(r0, r1)
                    r2.add(r0)
                    java.lang.StackTraceElement[] r0 = r1.getStackTrace()
                    java.lang.String r1 = "getStackTrace(...)"
                    kotlin.jvm.internal.l.f(r0, r1)
                    java.util.List r0 = p242la.C5335f0.d(r0)
                    java.util.Collection r0 = (java.util.Collection) r0
                    r2.addAll(r0)
                    java.util.List r5 = p042bi.v.W(r5)
                    bi.J r5 = p042bi.s.F(r5)
                    java.util.Iterator r5 = r5.iterator()
                L46:
                    r0 = r5
                    bi.J$a r0 = (bi.J.a) r0
                    java.util.ListIterator<T> r0 = r0.f36218a
                    boolean r3 = r0.hasPrevious()
                    if (r3 == 0) goto L71
                    java.lang.Object r0 = r0.previous()
                    java.lang.Throwable r0 = (java.lang.Throwable) r0
                    com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion r3 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion
                    java.lang.StackTraceElement r3 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion.access$marker(r3, r0)
                    r2.add(r3)
                    java.lang.StackTraceElement[] r0 = r0.getStackTrace()
                    kotlin.jvm.internal.l.f(r0, r1)
                    java.util.List r0 = p242la.C5335f0.d(r0)
                    java.util.Collection r0 = (java.util.Collection) r0
                    r2.addAll(r0)
                    goto L46
                L71:
                    r5 = 0
                    java.lang.StackTraceElement[] r5 = new java.lang.StackTraceElement[r5]
                    java.lang.Object[] r5 = r2.toArray(r5)
                    java.lang.StackTraceElement[] r5 = (java.lang.StackTraceElement[]) r5
                    r4.setStackTrace(r5)
                    return
            }
        }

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

        public static /* synthetic */ java.lang.Throwable a(java.lang.Throwable r0) {
                java.lang.Throwable r0 = causes$lambda$0(r0)
                return r0
        }

        public static final /* synthetic */ java.lang.String access$causeChain(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion r0, java.lang.Throwable r1) {
                java.lang.String r0 = r0.causeChain(r1)
                return r0
        }

        public static final /* synthetic */ Fj.i access$causes(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion r0, java.lang.Throwable r1) {
                Fj.i r0 = r0.causes(r1)
                return r0
        }

        public static final /* synthetic */ java.lang.StackTraceElement access$marker(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion r0, java.lang.Throwable r1) {
                java.lang.StackTraceElement r0 = r0.marker(r1)
                return r0
        }

        private final java.lang.String causeChain(java.lang.Throwable r3) {
                r2 = this;
                Fj.i r2 = r2.causes(r3)
                java.lang.String r3 = " <- "
                r0 = 0
                r1 = 62
                java.lang.String r2 = Fj.t.F(r2, r3, r0, r1)
                return r2
        }

        private final Fj.i<java.lang.Throwable> causes(java.lang.Throwable r2) {
                r1 = this;
                Sa.D r1 = new Sa.D
                r0 = 3
                r1.<init>(r0)
                Fj.i r1 = Fj.p.x(r1, r2)
                r2 = 10
                Fj.i r1 = Fj.t.L(r1, r2)
                return r1
        }

        private static final java.lang.Throwable causes$lambda$0(java.lang.Throwable r1) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Throwable r1 = r1.getCause()
                return r1
        }

        private final boolean isTransportFault(java.lang.Throwable r2) {
                r1 = this;
                Fj.i r1 = r1.causes(r2)
                java.util.Iterator r1 = r1.iterator()
            L8:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L2a
                java.lang.Object r2 = r1.next()
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                boolean r0 = r2 instanceof java.net.UnknownHostException
                if (r0 != 0) goto L28
                boolean r0 = r2 instanceof java.net.SocketException
                if (r0 != 0) goto L28
                boolean r0 = r2 instanceof java.net.SocketTimeoutException
                if (r0 != 0) goto L28
                boolean r0 = r2 instanceof javax.net.ssl.SSLException
                if (r0 != 0) goto L28
                boolean r2 = r2 instanceof java.io.EOFException
                if (r2 == 0) goto L8
            L28:
                r1 = 1
                return r1
            L2a:
                r1 = 0
                return r1
        }

        private final java.lang.StackTraceElement marker(java.lang.Throwable r4) {
                r3 = this;
                java.lang.StackTraceElement r3 = new java.lang.StackTraceElement
                java.lang.Class r4 = r4.getClass()
                java.lang.String r4 = r4.getSimpleName()
                java.lang.String r0 = "FPDILicenseRequest.kt"
                r1 = 0
                java.lang.String r2 = "com.apple.android.music.playback.player.drm.fpdi.FpdiFailure"
                r3.<init>(r2, r4, r0, r1)
                return r3
        }

        public static /* synthetic */ void recordNonFatal$default(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion r0, android.content.Context r1, java.lang.Exception r2, rg.b.a r3, int r4, java.lang.Object r5) {
                r4 = r4 & 4
                if (r4 == 0) goto L9
                rg.b$a r3 = new rg.b$a
                r3.<init>()
            L9:
                r0.recordNonFatal(r1, r2, r3)
                return
        }

        private static final void recordNonFatal$lambda$3(java.lang.Exception r1) {
                com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion$FpdiException r0 = new com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion$FpdiException
                r0.<init>(r1)
                throw r0
        }

        public final java.lang.String getTAG() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.access$getTAG$cp()
                return r0
        }

        public final void recordNonFatal(android.content.Context r8, java.lang.Exception r9, rg.b.a r10) {
                r7 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "cause"
                kotlin.jvm.internal.l.g(r9, r0)
                java.lang.String r0 = "customKeysAndValues"
                kotlin.jvm.internal.l.g(r10, r0)
                r7.getTAG()
                java.lang.Class<android.os.PowerManager> r7 = android.os.PowerManager.class
                java.lang.Object r7 = r8.getSystemService(r7)
                android.os.PowerManager r7 = (android.os.PowerManager) r7
                r0 = 0
                if (r7 == 0) goto L22
                boolean r1 = r7.isPowerSaveMode()
                goto L23
            L22:
                r1 = r0
            L23:
                if (r7 == 0) goto L2a
                boolean r2 = r7.isDeviceIdleMode()
                goto L2b
            L2a:
                r2 = r0
            L2b:
                int r3 = android.os.Build.VERSION.SDK_INT
                r4 = 33
                if (r3 < r4) goto L38
                if (r7 == 0) goto L38
                boolean r7 = com.apple.android.music.common.views.I.b(r7)
                goto L39
            L38:
                r7 = r0
            L39:
                java.lang.String r3 = r8.getPackageName()
                java.lang.Class<android.app.ActivityManager> r4 = android.app.ActivityManager.class
                java.lang.Object r8 = r8.getSystemService(r4)
                android.app.ActivityManager r8 = (android.app.ActivityManager) r8
                if (r8 == 0) goto L7c
                java.util.List r8 = r8.getRunningAppProcesses()
                if (r8 == 0) goto L7c
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                boolean r4 = r8 instanceof java.util.Collection
                if (r4 == 0) goto L5d
                r4 = r8
                java.util.Collection r4 = (java.util.Collection) r4
                boolean r4 = r4.isEmpty()
                if (r4 == 0) goto L5d
                goto L7c
            L5d:
                java.util.Iterator r8 = r8.iterator()
            L61:
                boolean r4 = r8.hasNext()
                if (r4 == 0) goto L7c
                java.lang.Object r4 = r8.next()
                android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4
                int r5 = r4.importance
                r6 = 100
                if (r5 != r6) goto L61
                java.lang.String r4 = r4.processName
                boolean r4 = kotlin.jvm.internal.l.c(r4, r3)
                if (r4 == 0) goto L61
                r0 = 1
            L7c:
                com.google.firebase.crashlytics.FirebaseCrashlytics r8 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
                com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion$FpdiException r3 = new com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion$FpdiException
                r3.<init>(r9)
                java.lang.String r4 = "fpdi_is_foreground"
                r10.a(r4, r0)
                java.lang.String r0 = "fpdi_power_save"
                r10.a(r0, r1)
                java.lang.String r0 = "fpdi_device_idle"
                r10.a(r0, r2)
                java.lang.String r0 = "fpdi_device_light_idle"
                r10.a(r0, r7)
                java.lang.Class r7 = r9.getClass()
                java.lang.String r7 = r7.getSimpleName()
                java.lang.String r9 = "fpdi_cause"
                r10.c(r9, r7)
                rg.b r7 = new rg.b
                r7.<init>(r10)
                r8.recordException(r3, r7)
                return
        }
    }

    static {
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion r0 = new com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion = r0
            java.lang.String r0 = "FPDILicenseRequest"
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.TAG = r0
            java.util.UUID r0 = p509z3.C7048k.f86768e
            java.lang.String r1 = "WIDEVINE_UUID"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.DRM_SCHEME_UUID = r0
            return
    }

    public FPDILicenseRequest(android.content.Context r2, byte[] r3, p308oi.l<? super byte[], kotlin.Unit> r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "pssh"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.pssh = r3
            r1.callback = r4
            android.os.HandlerThread r2 = new android.os.HandlerThread
            java.lang.String r3 = "FPDILicenseRequest:Handler"
            r4 = 10
            r2.<init>(r3, r4)
            r2.start()
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = r2.getLooper()
            r3.<init>(r4)
            r1.handler = r3
            r1.handlerThread = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.TAG
            return r0
    }

    private final p509z3.C7059w createFPDIMediaItem() {
            r18 = this;
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            z3.w$e$a r1 = new z3.w$e$a
            r1.<init>()
            java.util.List r7 = java.util.Collections.EMPTY_LIST
            Uf.l0 r9 = Uf.l0.f22820e
            z3.w$f$a r1 = new z3.w$f$a
            r1.<init>()
            z3.w$h r16 = p509z3.C7059w.h.f87090d
            java.lang.String r2 = "https://fpdi-fullmode.com"
            android.net.Uri r3 = android.net.Uri.parse(r2)
            z3.y$a r2 = new z3.y$a
            r2.<init>()
            java.lang.String r4 = "fpdi"
            r2.f87203a = r4
            r4 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r2.f87200H = r5
            z3.y r15 = new z3.y
            r15.<init>(r2)
            z3.w$e$a r2 = new z3.w$e$a
            java.util.UUID r5 = p509z3.C7048k.f86768e
            r2.<init>(r5)
            r5 = 1
            r2.f87055e = r5
            r2.f87054d = r5
            java.lang.String r6 = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/fpsRequest"
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r2.f87052b = r6
            z3.w$e r6 = new z3.w$e
            r6.<init>(r2)
            z3.w$e$a r2 = r6.a()
            android.net.Uri r6 = r2.f87052b
            if (r6 == 0) goto L55
            java.util.UUID r6 = r2.f87051a
            if (r6 == 0) goto L56
        L55:
            r4 = r5
        L56:
            F3.m.y(r4)
            r4 = 0
            if (r3 == 0) goto L7a
            z3.w$g r5 = new z3.w$g
            java.util.UUID r6 = r2.f87051a
            if (r6 == 0) goto L67
            z3.w$e r4 = new z3.w$e
            r4.<init>(r2)
        L67:
            r2 = 0
            r6 = 0
            r8 = 0
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r17 = r4
            r4 = r2
            r2 = r5
            r5 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r13 = r2
            goto L7b
        L7a:
            r13 = r4
        L7b:
            z3.w r10 = new z3.w
            z3.w$d r12 = new z3.w$d
            r12.<init>(r0)
            z3.w$f r14 = new z3.w$f
            r14.<init>(r1)
            java.lang.String r11 = "FPDIFullMode"
            r10.<init>(r11, r12, r13, r14, r15, r16)
            return r10
    }

    private final p509z3.r createFormatWithDRMData(byte[] r4) {
            r3 = this;
            z3.p r3 = new z3.p
            z3.p$b r0 = new z3.p$b
            java.util.UUID r1 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.DRM_SCHEME_UUID
            java.lang.String r2 = "video/mp4"
            r0.<init>(r1, r2, r4)
            java.util.List r4 = Bd.c.l(r0)
            r3.<init>(r4)
            z3.r$a r4 = new z3.r$a
            r4.<init>()
            r4.f86963r = r3
            z3.r r3 = new z3.r
            r3.<init>(r4)
            return r3
    }

    private final void fail(java.lang.Exception r7) {
            r6 = this;
            r6.lastFailure = r7
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest$Companion r0 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion
            android.content.Context r1 = r6.context
            r4 = 4
            r5 = 0
            r3 = 0
            r2 = r7
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.Companion.recordNonFatal$default(r0, r1, r2, r3, r4, r5)
            oi.l<? super byte[], kotlin.Unit> r7 = r6.callback
            r0 = 0
            if (r7 == 0) goto L15
            r7.invoke(r0)
        L15:
            r6.callback = r0
            r6.release()
            return
    }

    private static final void generateChallenge$lambda$5(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r5) {
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager r0 = new com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager     // Catch: java.lang.Exception -> L2e
            android.content.Context r1 = r5.context     // Catch: java.lang.Exception -> L2e
            r0.<init>(r1)     // Catch: java.lang.Exception -> L2e
            r5.playbackCertificateManager = r0     // Catch: java.lang.Exception -> L2e
            com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider r1 = new com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider     // Catch: java.lang.Exception -> L2e
            android.content.Context r2 = r5.context     // Catch: java.lang.Exception -> L2e
            com.apple.android.music.collection.mediaapi.fragment.g r3 = new com.apple.android.music.collection.mediaapi.fragment.g     // Catch: java.lang.Exception -> L2e
            r4 = 2
            r3.<init>(r5, r4)     // Catch: java.lang.Exception -> L2e
            r1.<init>(r2, r0, r3)     // Catch: java.lang.Exception -> L2e
            z3.w r0 = r5.createFPDIMediaItem()     // Catch: java.lang.Exception -> L2e
            androidx.media3.exoplayer.drm.k r0 = r1.get(r0)     // Catch: java.lang.Exception -> L2e
            r5.drmSessionManager = r0     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto L30
            android.os.Handler r1 = r5.handler     // Catch: java.lang.Exception -> L2e
            android.os.Looper r1 = r1.getLooper()     // Catch: java.lang.Exception -> L2e
            J3.R0 r2 = J3.R0.f7944c     // Catch: java.lang.Exception -> L2e
            r0.d(r1, r2)     // Catch: java.lang.Exception -> L2e
            goto L30
        L2e:
            r0 = move-exception
            goto L64
        L30:
            androidx.media3.exoplayer.drm.k r0 = r5.drmSessionManager     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto L37
            r0.prepare()     // Catch: java.lang.Exception -> L2e
        L37:
            androidx.media3.exoplayer.drm.k r0 = r5.drmSessionManager     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto L60
            androidx.media3.exoplayer.drm.j$a r1 = new androidx.media3.exoplayer.drm.j$a     // Catch: java.lang.Exception -> L2e
            r1.<init>()     // Catch: java.lang.Exception -> L2e
            android.os.Handler r2 = r5.handler     // Catch: java.lang.Exception -> L2e
            r2.getClass()     // Catch: java.lang.Exception -> L2e
            androidx.media3.exoplayer.drm.j$a$a r3 = new androidx.media3.exoplayer.drm.j$a$a     // Catch: java.lang.Exception -> L2e
            r3.<init>()     // Catch: java.lang.Exception -> L2e
            r3.f31944a = r2     // Catch: java.lang.Exception -> L2e
            r3.f31945b = r5     // Catch: java.lang.Exception -> L2e
            java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r2 = r1.f31943c     // Catch: java.lang.Exception -> L2e
            r2.add(r3)     // Catch: java.lang.Exception -> L2e
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L2e
            byte[] r2 = r5.pssh     // Catch: java.lang.Exception -> L2e
            z3.r r2 = r5.createFormatWithDRMData(r2)     // Catch: java.lang.Exception -> L2e
            androidx.media3.exoplayer.drm.f r0 = r0.b(r1, r2)     // Catch: java.lang.Exception -> L2e
            goto L61
        L60:
            r0 = 0
        L61:
            r5.drmSession = r0     // Catch: java.lang.Exception -> L2e
            return
        L64:
            r5.fail(r0)
            return
    }

    private static final kotlin.Unit generateChallenge$lambda$5$lambda$4$lambda$2(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r2, byte[] r3) {
            java.lang.String r0 = "challenge"
            kotlin.jvm.internal.l.g(r3, r0)
            oi.l<? super byte[], kotlin.Unit> r0 = r2.callback
            if (r0 == 0) goto L10
            r1 = 2
            android.util.Base64.encodeToString(r3, r1)
            r0.invoke(r3)
        L10:
            r3 = 0
            r2.callback = r3
            r2.release()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static /* synthetic */ kotlin.Unit i(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r0, byte[] r1) {
            kotlin.Unit r0 = generateChallenge$lambda$5$lambda$4$lambda$2(r0, r1)
            return r0
    }

    public static /* synthetic */ void j(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r0) {
            onDrmSessionManagerError$lambda$7(r0)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r0) {
            release$lambda$6(r0)
            return
    }

    public static /* synthetic */ void m(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r0) {
            generateChallenge$lambda$5(r0)
            return
    }

    private static final void onDrmSessionManagerError$lambda$7(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r2) {
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager r0 = r2.playbackCertificateManager
            if (r0 == 0) goto L9
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r1 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.Widevine
            r0.removeCertFile(r1)
        L9:
            r2.releaseDrm()
            r2.generateChallenge()
            return
    }

    private static final void release$lambda$6(com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r1) {
            r1.releaseDrm()
            android.os.HandlerThread r0 = r1.handlerThread
            if (r0 == 0) goto La
            r0.quit()
        La:
            r0 = 0
            r1.handlerThread = r0
            r1.playbackCertificateManager = r0
            return
    }

    private final void releaseDrm() {
            r3 = this;
            r0 = 0
            androidx.media3.exoplayer.drm.f r1 = r3.drmSession     // Catch: java.lang.Exception -> L9
            if (r1 == 0) goto L11
            r1.d(r0)     // Catch: java.lang.Exception -> L9
            goto L11
        L9:
            r1 = move-exception
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r2.recordException(r1)
        L11:
            r3.drmSession = r0
            androidx.media3.exoplayer.drm.k r1 = r3.drmSessionManager     // Catch: java.lang.Exception -> L1b
            if (r1 == 0) goto L23
            r1.release()     // Catch: java.lang.Exception -> L1b
            goto L23
        L1b:
            r1 = move-exception
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r2.recordException(r1)
        L23:
            r3.drmSessionManager = r0
            return
    }

    public final void generateChallenge() {
            r3 = this;
            android.os.Handler r0 = r3.handler
            X3.d r1 = new X3.d
            r2 = 1
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    public final java.lang.Exception getLastFailure() {
            r0 = this;
            java.lang.Exception r0 = r0.lastFailure
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.j
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(int r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(int r1, R3.InterfaceC1871v.b r2, androidx.media3.exoplayer.drm.v r3) {
            r0 = this;
            return
    }

    public /* bridge */ /* synthetic */ void onDrmKeysRemoved(int r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public /* bridge */ /* synthetic */ void onDrmKeysRestored(int r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public void onDrmSessionAcquired(int r1, R3.InterfaceC1871v.b r2, int r3) {
            r0 = this;
            java.util.Objects.toString(r2)
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public void onDrmSessionManagerError(int r3, R3.InterfaceC1871v.b r4, java.lang.Exception r5) {
            r2 = this;
            java.lang.String r3 = "error"
            kotlin.jvm.internal.l.g(r5, r3)
            r5.getMessage()
            java.util.Objects.toString(r4)
            boolean r3 = r2.certEvicted
            if (r3 != 0) goto L40
            java.lang.String r3 = r5.getMessage()
            r4 = 0
            r0 = 1
            if (r3 == 0) goto L20
            java.lang.String r1 = "Failed to parse signed service certificate"
            boolean r3 = Gj.A.F(r3, r1, r4)
            if (r3 != r0) goto L20
            goto L32
        L20:
            boolean r3 = r5 instanceof java.lang.IllegalArgumentException
            if (r3 == 0) goto L40
            java.lang.String r3 = r5.getMessage()
            if (r3 == 0) goto L40
            java.lang.String r1 = "BAD_VALUE"
            boolean r3 = Gj.A.F(r3, r1, r4)
            if (r3 != r0) goto L40
        L32:
            r2.certEvicted = r0
            android.os.Handler r3 = r2.handler
            F6.f r4 = new F6.f
            r5 = 4
            r4.<init>(r2, r5)
            r3.post(r4)
            return
        L40:
            r2.fail(r5)
            return
    }

    @Override // androidx.media3.exoplayer.drm.j
    public void onDrmSessionReleased(int r1, R3.InterfaceC1871v.b r2) {
            r0 = this;
            java.util.Objects.toString(r2)
            return
    }

    public final void release() {
            r3 = this;
            android.os.Handler r0 = r3.handler
            M5.n r1 = new M5.n
            r2 = 1
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }
}
