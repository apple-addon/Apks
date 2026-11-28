package com.apple.android.music.playback.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002wxB/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&JU\u0010.\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001d2\b\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u00104J!\u00109\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001dH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0010H\u0002¢\u0006\u0004\b=\u00104J\u000f\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b>\u00104J\u001f\u0010@\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001dH\u0002¢\u0006\u0004\b@\u0010AJK\u0010C\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u00104J\u000f\u0010F\u001a\u00020\u0010H\u0002¢\u0006\u0004\bF\u00104J\u000f\u0010G\u001a\u00020\u0010H\u0002¢\u0006\u0004\bG\u00104J\u0017\u0010I\u001a\u00020\u00102\u0006\u0010H\u001a\u00020$H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00102\u0006\u0010K\u001a\u00020!H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\bN\u00101JK\u0010O\u001a\u00020\u001a2\b\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001d2\b\u0010,\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010TR\u001c\u0010V\u001a\n U*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010X\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010Z\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\bZ\u0010YR\u0014\u0010[\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010YR\u0014\u0010\\\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010YR\u0014\u0010]\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b]\u0010YR\u0014\u0010^\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b^\u0010YR\u0014\u0010_\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b_\u0010YR\u0014\u0010`\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b`\u0010YR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001e\u0010n\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010oR\u0016\u0010q\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006y"}, d2 = {"Lcom/apple/android/music/playback/drm/PlayerDrmManager;", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "Landroid/os/Handler$Callback;", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "leaseManager", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "playbackStoreConfiguration", "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;", "drmSession", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;)V", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;", "listener", "", "addLicenseKeyListener", "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V", "removeLicenseKeyListener", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;", "addStatusListener", "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;)V", "removeStatusListener", "Landroid/os/Message;", "msg", "", "handleMessage", "(Landroid/os/Message;)Z", "", "key", "hasNewLicense", "(Ljava/lang/String;)Z", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "obtainNewLicense", "(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "currentStatus", "()Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "assetId", "licenseServerUrl", "licenseKeyUri", "keyServerProtocol", "keyVersion", "certificateUrl", "licenseKeyDir", "provisionKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "acquireSource", "(Ljava/lang/String;)V", "releaseSource", "release", "()V", "onLeaseAcquired", "", "errorCode", "errorMessage", "onLeaseErrorCondition", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "initializeDrm", "populateAssetUrlsFromStoreConfiguration", "keyFormatVersion", "enqueueCertificateDataRequest", "(Ljava/lang/String;Ljava/lang/String;)V", "previousLicenseKeyData", "enqueueLicenseKeyRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "prepareRequestQueueInternal", "checkDecryptionKeysExpiryInternal", "completeInitializationInternal", "status", "updateDrmStateListeners", "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;)V", "licenseKeyData", "updateLicenseKeyListeners", "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "releaseSourceInternal", "isInvalidKeyProvisioningParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "MESSAGE_INITIALIZE", "I", "MESSAGE_INITIALIZATION_COMPLETE", "MESSAGE_PREPARE_REQUEST_QUEUE", "MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK", "MESSAGE_REQUEST_EXECUTOR", "MESSAGE_RELEASE_SOURCE", "REQUEST_QUEUE_CHECK_INTERVAL_MS", "LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS", "Landroid/os/HandlerThread;", "drmHandlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "drmHandler", "Landroid/os/Handler;", "LNj/i0;", "dispatcher", "LNj/i0;", "LNj/G;", "coroutineScope", "LNj/G;", "", "licenseKeyListeners", "Ljava/util/List;", "statusListeners", "drmManagerStatus", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "Lcom/apple/android/music/playback/drm/model/DrmRequest;", "requestQueue", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "CertificateDataRequest", "LicenseKeyRequest", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerDrmManager implements com.google.android.exoplayer2.drm.appledrm.DrmManager, android.os.Handler.Callback, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener {
    private final int LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS;
    private final int MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK;
    private final int MESSAGE_INITIALIZATION_COMPLETE;
    private final int MESSAGE_INITIALIZE;
    private final int MESSAGE_PREPARE_REQUEST_QUEUE;
    private final int MESSAGE_RELEASE_SOURCE;
    private final int MESSAGE_REQUEST_EXECUTOR;
    private final int REQUEST_QUEUE_CHECK_INTERVAL_MS;
    private final java.lang.String TAG;
    private final Nj.G coroutineScope;
    private final Nj.AbstractC1704i0 dispatcher;
    private final android.os.Handler drmHandler;
    private final android.os.HandlerThread drmHandlerThread;
    private com.google.android.exoplayer2.drm.appledrm.DrmManager.Status drmManagerStatus;
    private final com.apple.android.music.playback.drm.session.SVFootHillSessionController drmSession;
    private final com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager leaseManager;
    private java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener> licenseKeyListeners;
    private final com.apple.android.music.playback.configurations.PlaybackStoreConfiguration playbackStoreConfiguration;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> requestQueue;
    private java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager.StatusListener> statusListeners;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\r"}, d2 = {"Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;", "Lcom/apple/android/music/playback/drm/model/DrmRequest;", "certificateUrl", "", "keyFormatVersion", "<init>", "(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;)V", "getCertificateUrl", "()Ljava/lang/String;", "getKeyFormatVersion", "run", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class CertificateDataRequest extends com.apple.android.music.playback.drm.model.DrmRequest {
        private final java.lang.String certificateUrl;
        private final java.lang.String keyFormatVersion;
        final /* synthetic */ com.apple.android.music.playback.drm.PlayerDrmManager this$0;

        public CertificateDataRequest(com.apple.android.music.playback.drm.PlayerDrmManager r2, java.lang.String r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "certificateUrl"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "keyFormatVersion"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.this$0 = r2
                java.lang.String r2 = "0"
                r1.<init>(r2)
                r1.certificateUrl = r3
                r1.keyFormatVersion = r4
                return
        }

        public final java.lang.String getCertificateUrl() {
                r0 = this;
                java.lang.String r0 = r0.certificateUrl
                return r0
        }

        public final java.lang.String getKeyFormatVersion() {
                r0 = this;
                java.lang.String r0 = r0.keyFormatVersion
                return r0
        }

        @Override // com.apple.android.music.playback.drm.model.DrmRequest
        public java.lang.Object run(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r5 = this;
                boolean r0 = r6 instanceof com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest$run$1
                if (r0 == 0) goto L13
                r0 = r6
                com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest$run$1 r0 = (com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest$run$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest$run$1 r0 = new com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest$run$1
                r0.<init>(r5, r6)
            L18:
                java.lang.Object r6 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L35
                if (r2 != r3) goto L2d
                java.lang.Object r5 = r0.L$0
                com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest r5 = (com.apple.android.music.playback.drm.PlayerDrmManager.CertificateDataRequest) r5
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L2b
                goto L5c
            L2b:
                r6 = move-exception
                goto L7f
            L2d:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L35:
                p020ai.r.b(r6)
                com.apple.android.music.playback.drm.PlayerDrmManager r6 = r5.this$0
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r6)
                com.apple.android.music.playback.drm.model.DrmRequest$Status r6 = com.apple.android.music.playback.drm.model.DrmRequest.Status.RUNNING
                r5.setRequestStatus(r6)
                com.apple.android.music.playback.drm.PlayerDrmManager r6 = r5.this$0     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r6)     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.PlayerDrmManager r6 = r5.this$0     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.session.SVFootHillSessionController r6 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getDrmSession$p(r6)     // Catch: java.lang.Exception -> L2b
                java.lang.String r2 = r5.certificateUrl     // Catch: java.lang.Exception -> L2b
                java.lang.String r4 = r5.keyFormatVersion     // Catch: java.lang.Exception -> L2b
                r0.L$0 = r5     // Catch: java.lang.Exception -> L2b
                r0.label = r3     // Catch: java.lang.Exception -> L2b
                java.lang.Object r6 = r6.provisionCertificate(r2, r4, r0)     // Catch: java.lang.Exception -> L2b
                if (r6 != r1) goto L5c
                return r1
            L5c:
                com.apple.android.music.playback.drm.PlayerDrmManager r6 = r5.this$0     // Catch: java.lang.Exception -> L2b
                Nj.G r6 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getCoroutineScope$p(r6)     // Catch: java.lang.Exception -> L2b
                Nj.H.f(r6)     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.PlayerDrmManager r6 = r5.this$0     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r6)     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.PlayerDrmManager r6 = r5.this$0     // Catch: java.lang.Exception -> L2b
                android.os.Handler r6 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getDrmHandler$p(r6)     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r5.this$0     // Catch: java.lang.Exception -> L2b
                int r0 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getMESSAGE_INITIALIZATION_COMPLETE$p(r0)     // Catch: java.lang.Exception -> L2b
                r6.sendEmptyMessage(r0)     // Catch: java.lang.Exception -> L2b
                com.apple.android.music.playback.drm.model.DrmRequest$Status r6 = com.apple.android.music.playback.drm.model.DrmRequest.Status.COMPLETE     // Catch: java.lang.Exception -> L2b
                r5.setRequestStatus(r6)     // Catch: java.lang.Exception -> L2b
                goto L9b
            L7f:
                int r0 = r5.getErrorCount()
                int r0 = r0 + r3
                r5.setErrorCount(r0)
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r5.this$0
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r0)
                r6.getMessage()
                r5.setErrorCause(r6)
                com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.ERROR
                r5.setRequestStatus(r0)
                boolean r5 = r6 instanceof java.util.concurrent.CancellationException
                if (r5 != 0) goto L9e
            L9b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L9e:
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;", "Lcom/apple/android/music/playback/drm/model/DrmRequest;", "licenseServerUrl", "", "licenseKeyUri", "assetId", "keyServerProtocol", "certificateUrl", "keyVersion", "previousLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<init>", "(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "getLicenseServerUrl", "()Ljava/lang/String;", "getLicenseKeyUri", "getAssetId", "getKeyServerProtocol", "getCertificateUrl", "getKeyVersion", "getPreviousLicenseKeyData", "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "run", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class LicenseKeyRequest extends com.apple.android.music.playback.drm.model.DrmRequest {
        private final java.lang.String assetId;
        private final java.lang.String certificateUrl;
        private final java.lang.String keyServerProtocol;
        private final java.lang.String keyVersion;
        private final java.lang.String licenseKeyUri;
        private final java.lang.String licenseServerUrl;
        private final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData previousLicenseKeyData;
        final /* synthetic */ com.apple.android.music.playback.drm.PlayerDrmManager this$0;

        public LicenseKeyRequest(com.apple.android.music.playback.drm.PlayerDrmManager r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r9) {
                r1 = this;
                java.lang.String r0 = "licenseServerUrl"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "licenseKeyUri"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "assetId"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "keyServerProtocol"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "certificateUrl"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "keyVersion"
                kotlin.jvm.internal.l.g(r8, r0)
                r1.this$0 = r2
                r1.<init>(r5)
                r1.licenseServerUrl = r3
                r1.licenseKeyUri = r4
                r1.assetId = r5
                r1.keyServerProtocol = r6
                r1.certificateUrl = r7
                r1.keyVersion = r8
                r1.previousLicenseKeyData = r9
                return
        }

        public /* synthetic */ LicenseKeyRequest(com.apple.android.music.playback.drm.PlayerDrmManager r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r18, int r19, kotlin.jvm.internal.C5263g r20) {
                r10 = this;
                r0 = r19 & 64
                if (r0 == 0) goto L11
                r0 = 0
                r9 = r0
            L6:
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r7 = r16
                r8 = r17
                goto L14
            L11:
                r9 = r18
                goto L6
            L14:
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
                return
        }

        public final java.lang.String getAssetId() {
                r0 = this;
                java.lang.String r0 = r0.assetId
                return r0
        }

        public final java.lang.String getCertificateUrl() {
                r0 = this;
                java.lang.String r0 = r0.certificateUrl
                return r0
        }

        public final java.lang.String getKeyServerProtocol() {
                r0 = this;
                java.lang.String r0 = r0.keyServerProtocol
                return r0
        }

        public final java.lang.String getKeyVersion() {
                r0 = this;
                java.lang.String r0 = r0.keyVersion
                return r0
        }

        public final java.lang.String getLicenseKeyUri() {
                r0 = this;
                java.lang.String r0 = r0.licenseKeyUri
                return r0
        }

        public final java.lang.String getLicenseServerUrl() {
                r0 = this;
                java.lang.String r0 = r0.licenseServerUrl
                return r0
        }

        public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData getPreviousLicenseKeyData() {
                r0 = this;
                com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.previousLicenseKeyData
                return r0
        }

        @Override // com.apple.android.music.playback.drm.model.DrmRequest
        public java.lang.Object run(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
                r14 = this;
                java.lang.String r0 = ", "
                java.lang.String r1 = "Invalid license key provisioning parameters: "
                boolean r2 = r15 instanceof com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest$run$1
                if (r2 == 0) goto L18
                r2 = r15
                com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest$run$1 r2 = (com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest$run$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L18
                int r3 = r3 - r4
                r2.label = r3
            L16:
                r12 = r2
                goto L1e
            L18:
                com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest$run$1 r2 = new com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest$run$1
                r2.<init>(r14, r15)
                goto L16
            L1e:
                java.lang.Object r15 = r12.result
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r12.label
                r13 = 1
                if (r3 == 0) goto L3d
                if (r3 != r13) goto L35
                java.lang.Object r14 = r12.L$0
                com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest r14 = (com.apple.android.music.playback.drm.PlayerDrmManager.LicenseKeyRequest) r14
                p020ai.r.b(r15)     // Catch: java.lang.Exception -> L31
                goto L89
            L31:
                r0 = move-exception
                r15 = r0
                goto Lfd
            L35:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L3d:
                p020ai.r.b(r15)
                com.apple.android.music.playback.drm.PlayerDrmManager r15 = r14.this$0
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r15)
                com.apple.android.music.playback.drm.model.DrmRequest$Status r15 = com.apple.android.music.playback.drm.model.DrmRequest.Status.RUNNING
                r14.setRequestStatus(r15)
                com.apple.android.music.playback.drm.PlayerDrmManager r3 = r14.this$0     // Catch: java.lang.Exception -> L31
                java.lang.String r4 = r14.licenseServerUrl     // Catch: java.lang.Exception -> L31
                java.lang.String r5 = r14.licenseKeyUri     // Catch: java.lang.Exception -> L31
                java.lang.String r6 = r14.assetId     // Catch: java.lang.Exception -> L31
                java.lang.String r7 = r14.keyServerProtocol     // Catch: java.lang.Exception -> L31
                java.lang.String r8 = r14.keyVersion     // Catch: java.lang.Exception -> L31
                java.lang.String r9 = r14.certificateUrl     // Catch: java.lang.Exception -> L31
                boolean r15 = com.apple.android.music.playback.drm.PlayerDrmManager.access$isInvalidKeyProvisioningParams(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L31
                if (r15 != 0) goto Lbd
                java.lang.String r15 = r14.licenseKeyUri     // Catch: java.lang.Exception -> L31
                java.lang.String r0 = "skd://itunes.apple.com/P000000000/s1/e1"
                boolean r11 = kotlin.jvm.internal.l.c(r15, r0)     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager r15 = r14.this$0     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r15)     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager r15 = r14.this$0     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.session.SVFootHillSessionController r3 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getDrmSession$p(r15)     // Catch: java.lang.Exception -> L31
                java.lang.String r4 = r14.assetId     // Catch: java.lang.Exception -> L31
                java.lang.String r5 = r14.licenseServerUrl     // Catch: java.lang.Exception -> L31
                java.lang.String r6 = r14.licenseKeyUri     // Catch: java.lang.Exception -> L31
                java.lang.String r7 = r14.keyServerProtocol     // Catch: java.lang.Exception -> L31
                java.lang.String r8 = r14.keyVersion     // Catch: java.lang.Exception -> L31
                java.lang.String r9 = r14.certificateUrl     // Catch: java.lang.Exception -> L31
                r12.L$0 = r14     // Catch: java.lang.Exception -> L31
                r12.label = r13     // Catch: java.lang.Exception -> L31
                r10 = 0
                java.lang.Object r15 = r3.provisionLicenseKey(r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L31
                if (r15 != r2) goto L89
                return r2
            L89:
                com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r15 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r15     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r14.this$0     // Catch: java.lang.Exception -> L31
                Nj.G r0 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getCoroutineScope$p(r0)     // Catch: java.lang.Exception -> L31
                Nj.H.f(r0)     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r14.this$0     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r0)     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r14.this$0     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager.access$updateLicenseKeyListeners(r0, r15)     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager r15 = r14.this$0     // Catch: java.lang.Exception -> L31
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r15 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getDrmManagerStatus$p(r15)     // Catch: java.lang.Exception -> L31
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.READY     // Catch: java.lang.Exception -> L31
                if (r15 == r0) goto Lb7
                com.apple.android.music.playback.drm.PlayerDrmManager r15 = r14.this$0     // Catch: java.lang.Exception -> L31
                android.os.Handler r15 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getDrmHandler$p(r15)     // Catch: java.lang.Exception -> L31
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r14.this$0     // Catch: java.lang.Exception -> L31
                int r0 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getMESSAGE_INITIALIZATION_COMPLETE$p(r0)     // Catch: java.lang.Exception -> L31
                r15.sendEmptyMessage(r0)     // Catch: java.lang.Exception -> L31
            Lb7:
                com.apple.android.music.playback.drm.model.DrmRequest$Status r15 = com.apple.android.music.playback.drm.model.DrmRequest.Status.COMPLETE     // Catch: java.lang.Exception -> L31
                r14.setRequestStatus(r15)     // Catch: java.lang.Exception -> L31
                goto L119
            Lbd:
                com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r15 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException     // Catch: java.lang.Exception -> L31
                java.lang.String r2 = r14.licenseServerUrl     // Catch: java.lang.Exception -> L31
                java.lang.String r3 = r14.licenseKeyUri     // Catch: java.lang.Exception -> L31
                java.lang.String r4 = r14.assetId     // Catch: java.lang.Exception -> L31
                java.lang.String r5 = r14.keyServerProtocol     // Catch: java.lang.Exception -> L31
                java.lang.String r6 = r14.keyVersion     // Catch: java.lang.Exception -> L31
                java.lang.String r7 = r14.certificateUrl     // Catch: java.lang.Exception -> L31
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L31
                r8.<init>(r1)     // Catch: java.lang.Exception -> L31
                r8.append(r2)     // Catch: java.lang.Exception -> L31
                r8.append(r0)     // Catch: java.lang.Exception -> L31
                r8.append(r3)     // Catch: java.lang.Exception -> L31
                r8.append(r0)     // Catch: java.lang.Exception -> L31
                r8.append(r4)     // Catch: java.lang.Exception -> L31
                r8.append(r0)     // Catch: java.lang.Exception -> L31
                r8.append(r5)     // Catch: java.lang.Exception -> L31
                java.lang.String r1 = " "
                r8.append(r1)     // Catch: java.lang.Exception -> L31
                r8.append(r6)     // Catch: java.lang.Exception -> L31
                r8.append(r0)     // Catch: java.lang.Exception -> L31
                r8.append(r7)     // Catch: java.lang.Exception -> L31
                java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> L31
                r1 = 2
                r2 = 0
                r15.<init>(r0, r2, r1, r2)     // Catch: java.lang.Exception -> L31
                throw r15     // Catch: java.lang.Exception -> L31
            Lfd:
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r14.this$0
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r0)
                r15.toString()
                int r0 = r14.getErrorCount()
                int r0 = r0 + r13
                r14.setErrorCount(r0)
                r14.setErrorCause(r15)
                com.apple.android.music.playback.drm.model.DrmRequest$Status r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.ERROR
                r14.setRequestStatus(r0)
                boolean r14 = r15 instanceof java.util.concurrent.CancellationException
                if (r14 != 0) goto L11c
            L119:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
            L11c:
                throw r15
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.playback.drm.model.DrmRequest$Status[] r0 = com.apple.android.music.playback.drm.model.DrmRequest.Status.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.drm.model.DrmRequest$Status r1 = com.apple.android.music.playback.drm.model.DrmRequest.Status.NOT_STARTED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.playback.drm.model.DrmRequest$Status r1 = com.apple.android.music.playback.drm.model.DrmRequest.Status.RUNNING     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.playback.drm.model.DrmRequest$Status r1 = com.apple.android.music.playback.drm.model.DrmRequest.Status.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.playback.drm.model.DrmRequest$Status r1 = com.apple.android.music.playback.drm.model.DrmRequest.Status.ERROR     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.playback.drm.PlayerDrmManager.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1", f = "PlayerDrmManager.kt", l = {130}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.playback.drm.PlayerDrmManager this$0;

        public AnonymousClass1(com.apple.android.music.playback.drm.PlayerDrmManager r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.PlayerDrmManager.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1 r1 = new com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1 r0 = (com.apple.android.music.playback.drm.PlayerDrmManager.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r4)     // Catch: java.lang.Throwable -> Ld
                goto L29
            Ld:
                r4 = move-exception
                goto L2f
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.android.music.playback.drm.PlayerDrmManager r4 = r3.this$0     // Catch: java.lang.Throwable -> Ld
                com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r4 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getPlaybackStoreConfiguration$p(r4)     // Catch: java.lang.Throwable -> Ld
                r3.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.awaitConfigurationReady(r3)     // Catch: java.lang.Throwable -> Ld
                if (r4 != r0) goto L29
                return r0
            L29:
                com.apple.android.music.playback.drm.PlayerDrmManager r4 = r3.this$0     // Catch: java.lang.Throwable -> Ld
                com.apple.android.music.playback.drm.PlayerDrmManager.access$populateAssetUrlsFromStoreConfiguration(r4)     // Catch: java.lang.Throwable -> Ld
                goto L37
            L2f:
                com.apple.android.music.playback.drm.PlayerDrmManager r0 = r3.this$0
                com.apple.android.music.playback.drm.PlayerDrmManager.access$getTAG$p(r0)
                r4.toString()
            L37:
                com.apple.android.music.playback.drm.PlayerDrmManager r4 = r3.this$0
                android.os.Handler r4 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getDrmHandler$p(r4)
                com.apple.android.music.playback.drm.PlayerDrmManager r3 = r3.this$0
                int r3 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getMESSAGE_INITIALIZE$p(r3)
                android.os.Message r3 = r4.obtainMessage(r3)
                r3.sendToTarget()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2", f = "PlayerDrmManager.kt", l = {150}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.playback.drm.model.DrmRequest $request;
        int label;

        public AnonymousClass2(com.apple.android.music.playback.drm.model.DrmRequest r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.PlayerDrmManager.AnonymousClass2> r2) {
                r0 = this;
                r0.$request = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2 r1 = new com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2
                com.apple.android.music.playback.drm.model.DrmRequest r0 = r0.$request
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2 r0 = (com.apple.android.music.playback.drm.PlayerDrmManager.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.playback.drm.model.DrmRequest r4 = r3.$request
                r3.label = r2
                java.lang.Object r3 = r4.run(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public PlayerDrmManager(com.apple.android.music.playback.player.MediaPlayerContext r9) {
            r8 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r9, r0)
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r8
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public PlayerDrmManager(com.apple.android.music.playback.player.MediaPlayerContext r9, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r10) {
            r8 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r10, r0)
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public PlayerDrmManager(com.apple.android.music.playback.player.MediaPlayerContext r9, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r10, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r11) {
            r8 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "playbackStoreConfiguration"
            kotlin.jvm.internal.l.g(r11, r0)
            r6 = 8
            r7 = 0
            r5 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public PlayerDrmManager(com.apple.android.music.playback.player.MediaPlayerContext r9, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r10, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r11, com.apple.android.music.playback.drm.session.SVFootHillSessionController r12) {
            r8 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "playbackStoreConfiguration"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "drmSession"
            kotlin.jvm.internal.l.g(r12, r0)
            r8.<init>()
            r8.playerContext = r9
            r8.leaseManager = r10
            r8.playbackStoreConfiguration = r11
            r8.drmSession = r12
            java.lang.String r9 = "PlayerDrmManager"
            r8.TAG = r9
            r9 = 1
            r8.MESSAGE_INITIALIZE = r9
            r11 = 2
            r8.MESSAGE_INITIALIZATION_COMPLETE = r11
            r11 = 3
            r8.MESSAGE_PREPARE_REQUEST_QUEUE = r11
            r11 = 4
            r8.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK = r11
            r11 = 5
            r8.MESSAGE_REQUEST_EXECUTOR = r11
            r12 = 6
            r8.MESSAGE_RELEASE_SOURCE = r12
            r12 = 5000(0x1388, float:7.006E-42)
            r8.REQUEST_QUEUE_CHECK_INTERVAL_MS = r12
            r12 = 10000(0x2710, float:1.4013E-41)
            r8.LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS = r12
            android.os.HandlerThread r12 = new android.os.HandlerThread
            java.lang.String r0 = "PlayerDrmManagerHandlerThread"
            r12.<init>(r0)
            r8.drmHandlerThread = r12
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r7 = new java.util.concurrent.LinkedBlockingQueue
            r7.<init>(r11)
            r3 = 2
            r4 = 0
            r2 = 1
            r1.<init>(r2, r3, r4, r6, r7)
            Nj.j0 r11 = new Nj.j0
            r11.<init>(r1)
            r8.dispatcher = r11
            Nj.L0 r0 = Gj.p.c()
            ei.e r11 = r11.plus(r0)
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.playback.drm.PlayerDrmManager$special$$inlined$CoroutineExceptionHandler$1 r1 = new com.apple.android.music.playback.drm.PlayerDrmManager$special$$inlined$CoroutineExceptionHandler$1
            r1.<init>(r0, r8)
            ei.e r11 = r11.plus(r1)
            Uj.d r11 = Nj.H.a(r11)
            r8.coroutineScope = r11
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r11 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.IDLE
            r8.drmManagerStatus = r11
            java.util.concurrent.ConcurrentLinkedDeque r11 = new java.util.concurrent.ConcurrentLinkedDeque
            r11.<init>()
            r8.requestQueue = r11
            r10.addListener(r8)
            r12.start()
            android.os.Handler r10 = new android.os.Handler
            android.os.Looper r11 = r12.getLooper()
            r10.<init>(r11, r8)
            r8.drmHandler = r10
            r10.sendEmptyMessage(r9)
            return
    }

    public /* synthetic */ PlayerDrmManager(com.apple.android.music.playback.player.MediaPlayerContext r17, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r18, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r19, com.apple.android.music.playback.drm.session.SVFootHillSessionController r20, int r21, kotlin.jvm.internal.C5263g r22) {
            r16 = this;
            r0 = r21 & 2
            if (r0 == 0) goto L11
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r1 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r2 = r17
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = r1
            goto L13
        L11:
            r9 = r18
        L13:
            r0 = r21 & 4
            if (r0 == 0) goto L1c
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r17.getPlaybackStoreConfiguration()
            goto L1e
        L1c:
            r0 = r19
        L1e:
            r1 = r21 & 8
            if (r1 == 0) goto L35
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r7 = new com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl
            r14 = 60
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r8 = r17
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
        L30:
            r1 = r16
            r2 = r17
            goto L38
        L35:
            r7 = r20
            goto L30
        L38:
            r1.<init>(r2, r9, r0, r7)
            return
    }

    public static final /* synthetic */ Nj.G access$getCoroutineScope$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            Nj.G r0 = r0.coroutineScope
            return r0
    }

    public static final /* synthetic */ android.os.Handler access$getDrmHandler$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            android.os.Handler r0 = r0.drmHandler
            return r0
    }

    public static final /* synthetic */ com.google.android.exoplayer2.drm.appledrm.DrmManager.Status access$getDrmManagerStatus$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = r0.drmManagerStatus
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.drm.session.SVFootHillSessionController access$getDrmSession$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r0.drmSession
            return r0
    }

    public static final /* synthetic */ int access$getMESSAGE_INITIALIZATION_COMPLETE$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            int r0 = r0.MESSAGE_INITIALIZATION_COMPLETE
            return r0
    }

    public static final /* synthetic */ int access$getMESSAGE_INITIALIZE$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            int r0 = r0.MESSAGE_INITIALIZE
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.configurations.PlaybackStoreConfiguration access$getPlaybackStoreConfiguration$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.playbackStoreConfiguration
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ boolean access$isInvalidKeyProvisioningParams(com.apple.android.music.playback.drm.PlayerDrmManager r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            boolean r0 = r0.isInvalidKeyProvisioningParams(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static final /* synthetic */ void access$populateAssetUrlsFromStoreConfiguration(com.apple.android.music.playback.drm.PlayerDrmManager r0) {
            r0.populateAssetUrlsFromStoreConfiguration()
            return
    }

    public static final /* synthetic */ void access$updateLicenseKeyListeners(com.apple.android.music.playback.drm.PlayerDrmManager r0, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1) {
            r0.updateLicenseKeyListeners(r1)
            return
    }

    private final void checkDecryptionKeysExpiryInternal() {
            r11 = this;
            long r0 = android.os.SystemClock.uptimeMillis()
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r2 = r11.drmSession
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r10 = r2.checkExpiredDecryptionKeys()
            if (r10 == 0) goto L2c
            r10.toString()
            java.lang.String r4 = r10.getServerUrl()
            java.lang.String r5 = r10.getKeyUri()
            java.lang.String r6 = r10.getAssetId()
            java.lang.String r7 = r10.getKeyServerProtocol()
            java.lang.String r8 = r10.getCertificateUrl()
            java.lang.String r9 = r10.getKeyFormatVersion()
            r3 = r11
            r3.enqueueLicenseKeyRequest(r4, r5, r6, r7, r8, r9, r10)
            goto L2d
        L2c:
            r3 = r11
        L2d:
            android.os.Handler r11 = r3.drmHandler
            int r2 = r3.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK
            r11.removeMessages(r2)
            android.os.Handler r11 = r3.drmHandler
            int r2 = r3.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK
            int r3 = r3.LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS
            long r3 = (long) r3
            long r0 = r0 + r3
            r11.sendEmptyMessageAtTime(r2, r0)
            return
    }

    private final void completeInitializationInternal() {
            r5 = this;
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r5.drmSession
            boolean r0 = r0.hasInitAssetUrls()
            if (r0 == 0) goto L29
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r5.drmSession
            java.lang.String r1 = "https://s.mzstatic.com/skdtool_2021_certbundle.bin"
            java.lang.String r2 = "1"
            boolean r0 = r0.hasValidCertificateData(r1, r2)
            if (r0 == 0) goto L29
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r5.drmSession
            java.lang.String r1 = r0.getSharedLicenseKeyUri()
            if (r1 != 0) goto L1e
            java.lang.String r1 = ""
        L1e:
            r2 = 0
            java.lang.String r3 = "0"
            r4 = 1
            boolean r0 = r0.hasValidLocalLicenseKey(r3, r1, r2, r4)
            if (r0 == 0) goto L29
            goto L2a
        L29:
            r4 = 0
        L2a:
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = r5.drmManagerStatus
            java.util.Objects.toString(r0)
            if (r4 == 0) goto L3a
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = r5.drmManagerStatus
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r1 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.RELEASED
            if (r0 == r1) goto L3a
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.READY
            goto L3c
        L3a:
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = r5.drmManagerStatus
        L3c:
            r5.drmManagerStatus = r0
            r5.updateDrmStateListeners(r0)
            return
    }

    private final void enqueueCertificateDataRequest(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest r0 = new com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest
            r0.<init>(r1, r2, r3)
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r1 = r1.requestQueue
            r1.add(r0)
            return
    }

    private final void enqueueLicenseKeyRequest(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r16) {
            r9 = this;
            com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest r0 = new com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r9 = r9.requestQueue
            r9.add(r0)
            return
    }

    public static /* synthetic */ void enqueueLicenseKeyRequest$default(com.apple.android.music.playback.drm.PlayerDrmManager r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r16, int r17, java.lang.Object r18) {
            r0 = r17 & 64
            if (r0 == 0) goto Le
            r0 = 0
            r8 = r0
        L6:
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            goto L11
        Le:
            r8 = r16
            goto L6
        L11:
            r1.enqueueLicenseKeyRequest(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    private final void initializeDrm() {
            r11 = this;
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.INITIALIZING
            r11.drmManagerStatus = r0
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r11.drmSession
            java.lang.String r6 = r0.getAssetCertificateUrl()
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r11.drmSession
            java.lang.String r0 = r0.getRadioCertificateUrl()
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r1 = r11.drmSession
            java.lang.String r2 = r1.getSharedLicenseKeyServerUrl()
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r1 = r11.drmSession
            java.lang.String r3 = r1.getSharedLicenseKeyUri()
            r1 = 0
            if (r6 == 0) goto L8b
            int r4 = r6.length()
            if (r4 == 0) goto L8b
            if (r0 == 0) goto L8b
            int r4 = r0.length()
            if (r4 == 0) goto L8b
            if (r2 == 0) goto L8b
            int r4 = r2.length()
            if (r4 == 0) goto L8b
            if (r3 == 0) goto L8b
            int r4 = r3.length()
            if (r4 == 0) goto L8b
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r4 = r11.drmSession
            java.lang.String r5 = "1"
            boolean r4 = r4.hasValidCertificateData(r6, r5)
            if (r4 != 0) goto L4a
            r11.enqueueCertificateDataRequest(r6, r5)
        L4a:
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r4 = r11.drmSession
            boolean r4 = r4.hasValidCertificateData(r0, r5)
            if (r4 != 0) goto L55
            r11.enqueueCertificateDataRequest(r0, r5)
        L55:
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r11.drmSession
            java.lang.String r4 = "0"
            r5 = 1
            boolean r0 = r0.hasValidLocalLicenseKey(r4, r3, r1, r5)
            if (r0 != 0) goto L6f
            r9 = 64
            r10 = 0
            java.lang.String r4 = "0"
            java.lang.String r5 = "simplified"
            java.lang.String r7 = "1"
            r8 = 0
            r1 = r11
            enqueueLicenseKeyRequest$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L70
        L6f:
            r1 = r11
        L70:
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r11 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.INITIALIZED
            r1.drmManagerStatus = r11
            android.os.Handler r11 = r1.drmHandler
            int r0 = r1.MESSAGE_PREPARE_REQUEST_QUEUE
            android.os.Message r11 = r11.obtainMessage(r0)
            r11.sendToTarget()
            android.os.Handler r11 = r1.drmHandler
            int r0 = r1.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK
            android.os.Message r11 = r11.obtainMessage(r0)
            r11.sendToTarget()
            return
        L8b:
            com.apple.android.music.playback.drm.exceptions.DrmInitializationException r11 = new com.apple.android.music.playback.drm.exceptions.DrmInitializationException
            java.lang.String r4 = "Invalid DRM Authority Urls. assetCertificateUrl url: "
            java.lang.String r5 = ", radioCertificateUrl: "
            java.lang.String r7 = ", licenseServerUrl: "
            java.lang.StringBuilder r0 = A6.m.b(r4, r6, r5, r0, r7)
            java.lang.String r4 = ", sharedLicenseKeyUri: "
            java.lang.String r0 = F9.k.c(r0, r2, r4, r3)
            r2 = 2
            r11.<init>(r0, r1, r2, r1)
            throw r11
    }

    private final boolean isInvalidKeyProvisioningParams(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            if (r1 == 0) goto L38
            int r0 = r1.length()
            if (r0 != 0) goto L9
            goto L38
        L9:
            if (r2 == 0) goto L38
            int r0 = r2.length()
            if (r0 != 0) goto L12
            goto L38
        L12:
            if (r3 == 0) goto L38
            int r0 = r3.length()
            if (r0 != 0) goto L1b
            goto L38
        L1b:
            if (r4 == 0) goto L38
            int r0 = r4.length()
            if (r0 != 0) goto L24
            goto L38
        L24:
            if (r5 == 0) goto L38
            int r0 = r5.length()
            if (r0 != 0) goto L2d
            goto L38
        L2d:
            if (r6 == 0) goto L38
            int r0 = r6.length()
            if (r0 != 0) goto L36
            goto L38
        L36:
            r0 = 0
            return r0
        L38:
            r0 = 1
            return r0
    }

    private final void populateAssetUrlsFromStoreConfiguration() {
            r4 = this;
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r4.playbackStoreConfiguration
            r0.isEnhancedAudioEnabled()
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r4.playbackStoreConfiguration
            r0.isHlsConfigurationValid()
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r4.playbackStoreConfiguration
            boolean r0 = r0.isEnhancedAudioEnabled()
            java.lang.String r1 = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"
            if (r0 == 0) goto L34
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r4.playbackStoreConfiguration
            boolean r0 = r0.isHlsConfigurationValid()
            if (r0 == 0) goto L34
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r4.playbackStoreConfiguration
            java.lang.String r0 = r0.getCertificateUrl()
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r2 = r4.playbackStoreConfiguration
            java.lang.String r2 = r2.getLicenseServerUrl()
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r3 = r4.playbackStoreConfiguration
            java.lang.String r3 = r3.getSharedLicenseKeyUri()
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r4 = r4.drmSession
            r4.saveInitAssetUrls(r0, r1, r2, r3)
            return
        L34:
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r4 = r4.drmSession
            java.lang.String r0 = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"
            java.lang.String r2 = "skd://itunes.apple.com/P000000000/s1/e1"
            java.lang.String r3 = "https://s.mzstatic.com/skdtool_2021_certbundle.bin"
            r4.saveInitAssetUrls(r3, r1, r0, r2)
            return
    }

    private final void prepareRequestQueueInternal() {
            r8 = this;
            long r0 = android.os.SystemClock.uptimeMillis()
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r2 = r8.requestQueue
            java.util.Iterator r2 = r2.iterator()
            java.lang.String r3 = "iterator(...)"
            kotlin.jvm.internal.l.f(r2, r3)
        Lf:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L72
            java.lang.Object r3 = r2.next()
            com.apple.android.music.playback.drm.model.DrmRequest r3 = (com.apple.android.music.playback.drm.model.DrmRequest) r3
            com.apple.android.music.playback.drm.model.DrmRequest$Status r4 = r3.getRequestStatus()
            int[] r5 = com.apple.android.music.playback.drm.PlayerDrmManager.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r5[r4]
            r5 = 1
            if (r4 == r5) goto L5d
            r5 = 2
            if (r4 == r5) goto Lf
            r5 = 3
            if (r4 == r5) goto L57
            r5 = 4
            if (r4 != r5) goto L51
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r4 = r8.requestQueue
            r4.remove(r3)
            boolean r4 = r3.canRetry()
            if (r4 == 0) goto Lf
            r3.getErrorCount()
            r3.getRetryDelayMs()
            java.lang.Throwable r4 = r3.getErrorCause()
            java.util.Objects.toString(r4)
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r4 = r8.requestQueue
            r4.add(r3)
            goto Lf
        L51:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L57:
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r4 = r8.requestQueue
            r4.remove(r3)
            goto Lf
        L5d:
            android.os.Message r4 = new android.os.Message
            r4.<init>()
            int r5 = r8.MESSAGE_REQUEST_EXECUTOR
            r4.what = r5
            r4.obj = r3
            android.os.Handler r5 = r8.drmHandler
            long r6 = r3.getRetryDelayMs()
            r5.sendMessageDelayed(r4, r6)
            goto Lf
        L72:
            android.os.Handler r2 = r8.drmHandler
            int r3 = r8.MESSAGE_PREPARE_REQUEST_QUEUE
            r2.removeMessages(r3)
            android.os.Handler r2 = r8.drmHandler
            int r3 = r8.MESSAGE_PREPARE_REQUEST_QUEUE
            int r8 = r8.REQUEST_QUEUE_CHECK_INTERVAL_MS
            long r4 = (long) r8
            long r0 = r0 + r4
            r2.sendEmptyMessageAtTime(r3, r0)
            return
    }

    private final void releaseSourceInternal(java.lang.String r4) {
            r3 = this;
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r0 = r3.requestQueue
            java.util.Iterator r0 = r0.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.drm.model.DrmRequest r1 = (com.apple.android.music.playback.drm.model.DrmRequest) r1
            java.lang.String r2 = r1.getId()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto Lb
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r2 = r3.requestQueue
            r2.remove(r1)
            goto Lb
        L27:
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r3 = r3.drmSession
            r3.releaseSource(r4)
            return
    }

    private final void updateDrmStateListeners(com.google.android.exoplayer2.drm.appledrm.DrmManager.Status r2) {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$StatusListener> r1 = r1.statusListeners
            if (r1 == 0) goto L18
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            com.google.android.exoplayer2.drm.appledrm.DrmManager$StatusListener r0 = (com.google.android.exoplayer2.drm.appledrm.DrmManager.StatusListener) r0
            r0.onDrmStatusChanged(r2)
            goto L8
        L18:
            return
    }

    private final void updateLicenseKeyListeners(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2) {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$LicenseKeyListener> r1 = r1.licenseKeyListeners
            if (r1 == 0) goto L18
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            com.google.android.exoplayer2.drm.appledrm.DrmManager$LicenseKeyListener r0 = (com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener) r0
            r0.onKeyRefreshed(r2)
            goto L8
        L18:
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void acquireSource(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public synchronized void addLicenseKeyListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$LicenseKeyListener> r0 = r1.licenseKeyListeners     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Lf
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld
            r0.<init>()     // Catch: java.lang.Throwable -> Ld
            r1.licenseKeyListeners = r0     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L1c
        Lf:
            if (r2 != 0) goto L13
            monitor-exit(r1)
            return
        L13:
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$LicenseKeyListener> r0 = r1.licenseKeyListeners     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L1a
            r0.add(r2)     // Catch: java.lang.Throwable -> Ld
        L1a:
            monitor-exit(r1)
            return
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void addStatusListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.StatusListener r2) {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$StatusListener> r0 = r1.statusListeners
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.statusListeners = r0
        Lb:
            if (r2 != 0) goto Le
            return
        Le:
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$StatusListener> r0 = r1.statusListeners
            if (r0 == 0) goto L15
            r0.add(r2)
        L15:
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r1 = r1.drmManagerStatus
            r2.onDrmStatusChanged(r1)
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public com.google.android.exoplayer2.drm.appledrm.DrmManager.Status currentStatus() {
            r0 = this;
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = r0.drmManagerStatus
            return r0
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r7) {
            r6 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 1
            int r1 = r7.what     // Catch: java.io.IOException -> L23
            int r2 = r6.MESSAGE_INITIALIZE     // Catch: java.io.IOException -> L23
            r3 = 3
            r4 = 0
            if (r1 != r2) goto L3c
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r6.playerContext     // Catch: java.io.IOException -> L23
            android.content.Context r1 = r1.getApplicationContext()     // Catch: java.io.IOException -> L23
            com.apple.android.music.playback.player.PlayerDrmConfigurator.configureDrm(r1)     // Catch: java.io.IOException -> L23
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r1 = r6.drmSession     // Catch: java.io.IOException -> L23
            boolean r1 = r1.hasInitAssetUrls()     // Catch: java.io.IOException -> L23
            if (r1 != 0) goto L25
            r6.populateAssetUrlsFromStoreConfiguration()     // Catch: java.io.IOException -> L23
            goto L25
        L23:
            r6 = move-exception
            goto L88
        L25:
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r1 = r6.playbackStoreConfiguration     // Catch: java.io.IOException -> L23
            boolean r1 = r1.isConfigurationReady()     // Catch: java.io.IOException -> L23
            if (r1 != 0) goto L38
            Nj.G r1 = r6.coroutineScope     // Catch: java.io.IOException -> L23
            com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1 r2 = new com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1     // Catch: java.io.IOException -> L23
            r2.<init>(r6, r4)     // Catch: java.io.IOException -> L23
            Nj.C1699g.c(r1, r4, r4, r2, r3)     // Catch: java.io.IOException -> L23
            return r0
        L38:
            r6.initializeDrm()     // Catch: java.io.IOException -> L23
            return r0
        L3c:
            int r2 = r6.MESSAGE_INITIALIZATION_COMPLETE     // Catch: java.io.IOException -> L23
            if (r1 != r2) goto L44
            r6.completeInitializationInternal()     // Catch: java.io.IOException -> L23
            return r0
        L44:
            int r2 = r6.MESSAGE_PREPARE_REQUEST_QUEUE     // Catch: java.io.IOException -> L23
            if (r1 != r2) goto L4c
            r6.prepareRequestQueueInternal()     // Catch: java.io.IOException -> L23
            return r0
        L4c:
            int r2 = r6.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK     // Catch: java.io.IOException -> L23
            if (r1 != r2) goto L54
            r6.checkDecryptionKeysExpiryInternal()     // Catch: java.io.IOException -> L23
            return r0
        L54:
            int r2 = r6.MESSAGE_REQUEST_EXECUTOR     // Catch: java.io.IOException -> L23
            r5 = 0
            if (r1 != r2) goto L71
            java.lang.Object r1 = r7.obj     // Catch: java.io.IOException -> L23
            boolean r2 = r1 instanceof com.apple.android.music.playback.drm.model.DrmRequest     // Catch: java.io.IOException -> L23
            if (r2 == 0) goto L62
            com.apple.android.music.playback.drm.model.DrmRequest r1 = (com.apple.android.music.playback.drm.model.DrmRequest) r1     // Catch: java.io.IOException -> L23
            goto L63
        L62:
            r1 = r4
        L63:
            if (r1 != 0) goto L66
            return r5
        L66:
            Nj.G r6 = r6.coroutineScope     // Catch: java.io.IOException -> L23
            com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2 r2 = new com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2     // Catch: java.io.IOException -> L23
            r2.<init>(r1, r4)     // Catch: java.io.IOException -> L23
            Nj.C1699g.c(r6, r4, r4, r2, r3)     // Catch: java.io.IOException -> L23
            return r0
        L71:
            int r2 = r6.MESSAGE_RELEASE_SOURCE     // Catch: java.io.IOException -> L23
            if (r1 != r2) goto L8e
            java.lang.Object r1 = r7.obj     // Catch: java.io.IOException -> L23
            boolean r2 = r1 instanceof java.lang.String     // Catch: java.io.IOException -> L23
            if (r2 == 0) goto L7e
            r4 = r1
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.io.IOException -> L23
        L7e:
            if (r4 != 0) goto L84
            java.util.Objects.toString(r1)     // Catch: java.io.IOException -> L23
            return r5
        L84:
            r6.releaseSourceInternal(r4)     // Catch: java.io.IOException -> L23
            return r0
        L88:
            r7.toString()
            r6.toString()
        L8e:
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public boolean hasNewLicense(java.lang.String r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r0.drmSession
            boolean r0 = r0.hasNewLicense(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public com.google.android.exoplayer2.drm.appledrm.LicenseKeyData obtainNewLicense(java.lang.String r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r0.drmSession
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.obtainNewLicense(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseAcquired() {
            r4 = this;
            r4.completeInitializationInternal()
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r4 = r4.requestQueue
            java.util.Iterator r4 = r4.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.l.f(r4, r0)
        Le:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r4.next()
            com.apple.android.music.playback.drm.model.DrmRequest r0 = (com.apple.android.music.playback.drm.model.DrmRequest) r0
            java.lang.Throwable r1 = r0.getErrorCause()
            com.apple.android.music.playback.drm.model.DrmRequest$Status r2 = r0.getRequestStatus()
            com.apple.android.music.playback.drm.model.DrmRequest$Status r3 = com.apple.android.music.playback.drm.model.DrmRequest.Status.ERROR
            if (r2 != r3) goto Le
            boolean r2 = r1 instanceof com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            if (r2 == 0) goto Le
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r1 = (com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException) r1
            int r1 = r1.getErrorCode()
            r2 = -84
            if (r1 != r2) goto Le
            com.apple.android.music.playback.drm.model.DrmRequest$Status r1 = com.apple.android.music.playback.drm.model.DrmRequest.Status.NOT_STARTED
            r0.setRequestStatus(r1)
            goto Le
        L3a:
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseErrorCondition(int r1, java.lang.String r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public com.google.android.exoplayer2.drm.appledrm.LicenseKeyData provisionKey(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException, com.apple.android.music.playback.drm.exceptions.DrmCertificateException, com.apple.android.music.playback.drm.exceptions.DrmInitializationException {
            r13 = this;
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = r13.drmManagerStatus
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r1 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.RELEASED
            r7 = 2
            r10 = 0
            if (r0 == r1) goto Lcd
            if (r14 == 0) goto Lc5
            if (r15 == 0) goto Lbd
            if (r16 == 0) goto Lb5
            if (r17 == 0) goto Lad
            if (r18 == 0) goto La5
            if (r19 == 0) goto L9d
            r0 = r13
            r3 = r14
            r1 = r15
            r2 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            boolean r8 = r0.isInvalidKeyProvisioningParams(r1, r2, r3, r4, r5, r6)
            java.lang.String r11 = ", licenseKeyUri: "
            if (r8 != 0) goto L7b
            Nj.G r12 = r13.coroutineScope
            com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1 r0 = new com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1
            r9 = 0
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r15 = r0
            r1 = 3
            Nj.O r15 = Nj.C1699g.a(r12, r10, r10, r15, r1)
            com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1 r1 = new com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1     // Catch: java.util.concurrent.CancellationException -> L60
            r1.<init>(r15, r10)     // Catch: java.util.concurrent.CancellationException -> L60
            ei.f r15 = p108ei.f.f57341a     // Catch: java.util.concurrent.CancellationException -> L60
            java.lang.Object r15 = Nj.C1699g.d(r15, r1)     // Catch: java.util.concurrent.CancellationException -> L60
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r15 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r15     // Catch: java.util.concurrent.CancellationException -> L60
            r13.updateLicenseKeyListeners(r15)
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r14 = r13.drmManagerStatus
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r1 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.READY
            if (r14 == r1) goto L5f
            android.os.Handler r14 = r13.drmHandler
            int r13 = r13.MESSAGE_INITIALIZATION_COMPLETE
            r14.sendEmptyMessage(r13)
        L5f:
            return r15
        L60:
            r0 = move-exception
            r13 = r0
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r15 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r0 = "provisionKey() cancellation exception for assetId: "
            java.lang.String r14 = J4.C1480w1.d(r0, r14, r11, r4)
            r0 = 0
            r1 = 0
            r2 = 1
            r17 = r13
            r16 = r14
            r14 = r15
            r19 = r0
            r15 = r1
            r18 = r2
            r14.<init>(r15, r16, r17, r18, r19)
            throw r14
        L7b:
            r4 = r16
            r5 = r17
            r6 = r18
            com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r13 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException
            java.lang.String r0 = "Invalid provisioning parameters. licenseServerUrl: "
            java.lang.String r3 = ", assetId: "
            java.lang.StringBuilder r15 = A6.m.b(r0, r15, r11, r4, r3)
            java.lang.String r0 = ", keyServerProtocol: "
            java.lang.String r1 = ", keyVersion: "
            G4.A.c(r15, r14, r0, r5, r1)
            r15.append(r6)
            java.lang.String r14 = r15.toString()
            r13.<init>(r14, r10, r7, r10)
            throw r13
        L9d:
            com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r13 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException
            java.lang.String r14 = "certificateUrl is null"
            r13.<init>(r14, r10, r7, r10)
            throw r13
        La5:
            com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r13 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException
            java.lang.String r14 = "keyVersion is null"
            r13.<init>(r14, r10, r7, r10)
            throw r13
        Lad:
            com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r13 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException
            java.lang.String r14 = "keyServerProtocol is null"
            r13.<init>(r14, r10, r7, r10)
            throw r13
        Lb5:
            com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r13 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException
            java.lang.String r14 = "licenseKeyUri is null"
            r13.<init>(r14, r10, r7, r10)
            throw r13
        Lbd:
            com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r13 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException
            java.lang.String r14 = "licenseServerUrl is null"
            r13.<init>(r14, r10, r7, r10)
            throw r13
        Lc5:
            com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException r13 = new com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException
            java.lang.String r14 = "assetId is null"
            r13.<init>(r14, r10, r7, r10)
            throw r13
        Lcd:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "provisionKey() ERROR drmManager has been released! "
            r14.<init>(r15)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            com.apple.android.music.playback.drm.exceptions.DrmInitializationException r14 = new com.apple.android.music.playback.drm.exceptions.DrmInitializationException
            r14.<init>(r13, r10, r7, r10)
            throw r14
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void release() {
            r2 = this;
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.RELEASED
            r2.drmManagerStatus = r0
            Nj.G r0 = r2.coroutineScope
            r1 = 0
            Nj.H.d(r0, r1)
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r0 = r2.leaseManager
            r0.removeListener(r2)
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r0 = r2.drmSession
            r0.release()
            android.os.HandlerThread r0 = r2.drmHandlerThread
            r0.quit()
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$LicenseKeyListener> r0 = r2.licenseKeyListeners
            if (r0 == 0) goto L20
            r0.clear()
        L20:
            r2.licenseKeyListeners = r1
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$StatusListener> r0 = r2.statusListeners
            if (r0 == 0) goto L29
            r0.clear()
        L29:
            r2.statusListeners = r1
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void releaseSource(java.lang.String r2) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            android.os.Handler r0 = r1.drmHandler
            int r1 = r1.MESSAGE_RELEASE_SOURCE
            android.os.Message r1 = r0.obtainMessage(r1, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void removeLicenseKeyListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener r1) {
            r0 = this;
            if (r1 != 0) goto L3
            goto La
        L3:
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$LicenseKeyListener> r0 = r0.licenseKeyListeners
            if (r0 == 0) goto La
            r0.remove(r1)
        La:
            return
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void removeStatusListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.StatusListener r1) {
            r0 = this;
            if (r1 != 0) goto L3
            goto La
        L3:
            java.util.List<com.google.android.exoplayer2.drm.appledrm.DrmManager$StatusListener> r0 = r0.statusListeners
            if (r0 == 0) goto La
            r0.remove(r1)
        La:
            return
    }

    public java.lang.String toString() {
            r5 = this;
            com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = r5.drmManagerStatus
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r1 = r5.requestQueue
            int r1 = r1.size()
            java.util.concurrent.ConcurrentLinkedDeque<com.apple.android.music.playback.drm.model.DrmRequest> r2 = r5.requestQueue
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r5 = r5.drmSession
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "drmManagerStatus: "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = " , requestQueueSize: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = " "
            r3.append(r0)
            r3.append(r2)
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
