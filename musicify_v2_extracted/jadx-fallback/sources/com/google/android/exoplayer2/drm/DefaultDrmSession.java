package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(18)
class DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> implements com.google.android.exoplayer2.drm.DrmSession<T> {
    private static final int MAX_LICENSE_DURATION_TO_RENEW_SECONDS = 60;
    private static final int MSG_KEYS = 1;
    private static final int MSG_PROVISION = 0;
    private static final java.lang.String TAG = "DefaultDrmSession";
    final com.google.android.exoplayer2.drm.MediaDrmCallback callback;
    private com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest currentKeyRequest;
    private com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest currentProvisionRequest;
    private final com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> eventDispatcher;
    private final boolean isPlaceholderSession;
    private final java.util.HashMap<java.lang.String, java.lang.String> keyRequestParameters;
    private com.google.android.exoplayer2.drm.DrmSession.DrmSessionException lastException;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private T mediaCrypto;
    private final com.google.android.exoplayer2.drm.ExoMediaDrm<T> mediaDrm;
    private final int mode;
    private byte[] offlineLicenseKeySetId;
    private final boolean playClearSamplesWithoutKeys;
    private final com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager<T> provisioningManager;
    private int referenceCount;
    private final com.google.android.exoplayer2.drm.DefaultDrmSession.ReleaseCallback<T> releaseCallback;
    private com.google.android.exoplayer2.drm.DefaultDrmSession<T>.RequestHandler requestHandler;
    private android.os.HandlerThread requestHandlerThread;
    final com.google.android.exoplayer2.drm.DefaultDrmSession<T>.ResponseHandler responseHandler;
    public final java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> schemeDatas;
    private byte[] sessionId;
    private int state;
    final java.util.UUID uuid;

    /* JADX INFO: compiled from: MusicApp */
    public interface ProvisioningManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
        void onProvisionCompleted();

        void onProvisionError(java.lang.Exception r1);

        void provisionRequired(com.google.android.exoplayer2.drm.DefaultDrmSession<T> r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ReleaseCallback<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
        void onSessionReleased(com.google.android.exoplayer2.drm.DefaultDrmSession<T> r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public class RequestHandler extends android.os.Handler {
        final /* synthetic */ com.google.android.exoplayer2.drm.DefaultDrmSession this$0;

        public RequestHandler(com.google.android.exoplayer2.drm.DefaultDrmSession r1, android.os.Looper r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        private boolean maybeRetryRequest(android.os.Message r12, java.lang.Exception r13) {
                r11 = this;
                java.lang.Object r0 = r12.obj
                com.google.android.exoplayer2.drm.DefaultDrmSession$RequestTask r0 = (com.google.android.exoplayer2.drm.DefaultDrmSession.RequestTask) r0
                boolean r1 = r0.allowRetry
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                int r1 = r0.errorCount
                r3 = 1
                int r1 = r1 + r3
                r0.errorCount = r1
                com.google.android.exoplayer2.drm.DefaultDrmSession r4 = r11.this$0
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r4 = com.google.android.exoplayer2.drm.DefaultDrmSession.access$200(r4)
                r5 = 3
                int r4 = r4.getMinimumLoadableRetryCount(r5)
                if (r1 <= r4) goto L1e
                return r2
            L1e:
                boolean r1 = r13 instanceof java.io.IOException
                if (r1 == 0) goto L26
                java.io.IOException r13 = (java.io.IOException) r13
                r8 = r13
                goto L2c
            L26:
                com.google.android.exoplayer2.drm.DefaultDrmSession$UnexpectedDrmSessionException r1 = new com.google.android.exoplayer2.drm.DefaultDrmSession$UnexpectedDrmSessionException
                r1.<init>(r13)
                r8 = r1
            L2c:
                com.google.android.exoplayer2.drm.DefaultDrmSession r13 = r11.this$0
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r4 = com.google.android.exoplayer2.drm.DefaultDrmSession.access$200(r13)
                long r5 = android.os.SystemClock.elapsedRealtime()
                long r9 = r0.startTimeMs
                long r6 = r5 - r9
                int r9 = r0.errorCount
                r5 = 3
                long r0 = r4.getRetryDelayMsFor(r5, r6, r8, r9)
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r13 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r13 != 0) goto L4b
                return r2
            L4b:
                android.os.Message r12 = android.os.Message.obtain(r12)
                r11.sendMessageDelayed(r12, r0)
                return r3
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message r5) {
                r4 = this;
                java.lang.Object r0 = r5.obj
                com.google.android.exoplayer2.drm.DefaultDrmSession$RequestTask r0 = (com.google.android.exoplayer2.drm.DefaultDrmSession.RequestTask) r0
                int r1 = r5.what     // Catch: java.lang.Exception -> L1a
                if (r1 == 0) goto L22
                r2 = 1
                if (r1 != r2) goto L1c
                com.google.android.exoplayer2.drm.DefaultDrmSession r1 = r4.this$0     // Catch: java.lang.Exception -> L1a
                com.google.android.exoplayer2.drm.MediaDrmCallback r2 = r1.callback     // Catch: java.lang.Exception -> L1a
                java.util.UUID r1 = r1.uuid     // Catch: java.lang.Exception -> L1a
                java.lang.Object r3 = r0.request     // Catch: java.lang.Exception -> L1a
                com.google.android.exoplayer2.drm.ExoMediaDrm$KeyRequest r3 = (com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest) r3     // Catch: java.lang.Exception -> L1a
                byte[] r1 = r2.executeKeyRequest(r1, r3)     // Catch: java.lang.Exception -> L1a
                goto L38
            L1a:
                r1 = move-exception
                goto L31
            L1c:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> L1a
                r1.<init>()     // Catch: java.lang.Exception -> L1a
                throw r1     // Catch: java.lang.Exception -> L1a
            L22:
                com.google.android.exoplayer2.drm.DefaultDrmSession r1 = r4.this$0     // Catch: java.lang.Exception -> L1a
                com.google.android.exoplayer2.drm.MediaDrmCallback r2 = r1.callback     // Catch: java.lang.Exception -> L1a
                java.util.UUID r1 = r1.uuid     // Catch: java.lang.Exception -> L1a
                java.lang.Object r3 = r0.request     // Catch: java.lang.Exception -> L1a
                com.google.android.exoplayer2.drm.ExoMediaDrm$ProvisionRequest r3 = (com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest) r3     // Catch: java.lang.Exception -> L1a
                byte[] r1 = r2.executeProvisionRequest(r1, r3)     // Catch: java.lang.Exception -> L1a
                goto L38
            L31:
                boolean r2 = r4.maybeRetryRequest(r5, r1)
                if (r2 == 0) goto L38
                return
            L38:
                com.google.android.exoplayer2.drm.DefaultDrmSession r4 = r4.this$0
                com.google.android.exoplayer2.drm.DefaultDrmSession<T>$ResponseHandler r4 = r4.responseHandler
                int r5 = r5.what
                java.lang.Object r0 = r0.request
                android.util.Pair r0 = android.util.Pair.create(r0, r1)
                android.os.Message r4 = r4.obtainMessage(r5, r0)
                r4.sendToTarget()
                return
        }

        public void post(int r4, java.lang.Object r5, boolean r6) {
                r3 = this;
                com.google.android.exoplayer2.drm.DefaultDrmSession$RequestTask r0 = new com.google.android.exoplayer2.drm.DefaultDrmSession$RequestTask
                long r1 = android.os.SystemClock.elapsedRealtime()
                r0.<init>(r6, r1, r5)
                android.os.Message r3 = r3.obtainMessage(r4, r0)
                r3.sendToTarget()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class RequestTask {
        public final boolean allowRetry;
        public int errorCount;
        public final java.lang.Object request;
        public final long startTimeMs;

        public RequestTask(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                r0.<init>()
                r0.allowRetry = r1
                r0.startTimeMs = r2
                r0.request = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public class ResponseHandler extends android.os.Handler {
        final /* synthetic */ com.google.android.exoplayer2.drm.DefaultDrmSession this$0;

        public ResponseHandler(com.google.android.exoplayer2.drm.DefaultDrmSession r1, android.os.Looper r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message r4) {
                r3 = this;
                java.lang.Object r0 = r4.obj
                android.util.Pair r0 = (android.util.Pair) r0
                java.lang.Object r1 = r0.first
                java.lang.Object r0 = r0.second
                int r4 = r4.what
                if (r4 == 0) goto L16
                r2 = 1
                if (r4 == r2) goto L10
                return
            L10:
                com.google.android.exoplayer2.drm.DefaultDrmSession r3 = r3.this$0
                com.google.android.exoplayer2.drm.DefaultDrmSession.access$100(r3, r1, r0)
                return
            L16:
                com.google.android.exoplayer2.drm.DefaultDrmSession r3 = r3.this$0
                com.google.android.exoplayer2.drm.DefaultDrmSession.access$000(r3, r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class UnexpectedDrmSessionException extends java.io.IOException {
        public UnexpectedDrmSessionException(java.lang.Throwable r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unexpected "
                r0.<init>(r1)
                java.lang.Class r1 = r3.getClass()
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                java.lang.String r1 = ": "
                r0.append(r1)
                java.lang.String r1 = r3.getMessage()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0, r3)
                return
        }
    }

    public DefaultDrmSession(java.util.UUID r2, com.google.android.exoplayer2.drm.ExoMediaDrm<T> r3, com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager<T> r4, com.google.android.exoplayer2.drm.DefaultDrmSession.ReleaseCallback<T> r5, java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> r6, int r7, boolean r8, boolean r9, byte[] r10, java.util.HashMap<java.lang.String, java.lang.String> r11, com.google.android.exoplayer2.drm.MediaDrmCallback r12, android.os.Looper r13, com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r14, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r15) {
            r1 = this;
            r1.<init>()
            r0 = 1
            if (r7 == r0) goto L9
            r0 = 3
            if (r7 != r0) goto Lc
        L9:
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r10)
        Lc:
            r1.uuid = r2
            r1.provisioningManager = r4
            r1.releaseCallback = r5
            r1.mediaDrm = r3
            r1.mode = r7
            r1.playClearSamplesWithoutKeys = r8
            r1.isPlaceholderSession = r9
            if (r10 == 0) goto L22
            r1.offlineLicenseKeySetId = r10
            r2 = 0
            r1.schemeDatas = r2
            goto L2e
        L22:
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r6)
            java.util.List r2 = (java.util.List) r2
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r1.schemeDatas = r2
        L2e:
            r1.keyRequestParameters = r11
            r1.callback = r12
            r1.eventDispatcher = r14
            r1.loadErrorHandlingPolicy = r15
            r2 = 2
            r1.state = r2
            com.google.android.exoplayer2.drm.DefaultDrmSession$ResponseHandler r2 = new com.google.android.exoplayer2.drm.DefaultDrmSession$ResponseHandler
            r2.<init>(r1, r13)
            r1.responseHandler = r2
            return
    }

    public static /* synthetic */ void a(java.lang.Exception r0, com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1) {
            lambda$onError$0(r0, r1)
            return
    }

    public static /* synthetic */ void access$000(com.google.android.exoplayer2.drm.DefaultDrmSession r0, java.lang.Object r1, java.lang.Object r2) {
            r0.onProvisionResponse(r1, r2)
            return
    }

    public static /* synthetic */ void access$100(com.google.android.exoplayer2.drm.DefaultDrmSession r0, java.lang.Object r1, java.lang.Object r2) {
            r0.onKeyResponse(r1, r2)
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy access$200(com.google.android.exoplayer2.drm.DefaultDrmSession r0) {
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r0 = r0.loadErrorHandlingPolicy
            return r0
    }

    private void doLicense(boolean r9) {
            r8 = this;
            boolean r0 = r8.isPlaceholderSession
            if (r0 == 0) goto L5
            goto L53
        L5:
            byte[] r0 = r8.sessionId
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            byte[] r0 = (byte[]) r0
            int r1 = r8.mode
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L3f
            if (r1 == r2) goto L3f
            if (r1 == r3) goto L31
            r0 = 3
            if (r1 == r0) goto L1b
            goto L53
        L1b:
            byte[] r1 = r8.offlineLicenseKeySetId
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            byte[] r1 = r8.sessionId
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            boolean r1 = r8.restoreKeys()
            if (r1 == 0) goto L53
            byte[] r1 = r8.offlineLicenseKeySetId
            r8.postKeyRequest(r1, r0, r9)
            return
        L31:
            byte[] r1 = r8.offlineLicenseKeySetId
            if (r1 == 0) goto L3b
            boolean r1 = r8.restoreKeys()
            if (r1 == 0) goto L53
        L3b:
            r8.postKeyRequest(r0, r3, r9)
            return
        L3f:
            byte[] r1 = r8.offlineLicenseKeySetId
            if (r1 != 0) goto L47
            r8.postKeyRequest(r0, r2, r9)
            return
        L47:
            int r1 = r8.state
            r2 = 4
            if (r1 == r2) goto L54
            boolean r1 = r8.restoreKeys()
            if (r1 == 0) goto L53
            goto L54
        L53:
            return
        L54:
            long r4 = r8.getLicenseDurationRemainingSec()
            int r1 = r8.mode
            if (r1 != 0) goto L79
            r6 = 60
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L79
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Offline license has expired or will expire soon. Remaining seconds: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "DefaultDrmSession"
            com.google.android.exoplayer2.util.Log.d(r2, r1)
            r8.postKeyRequest(r0, r3, r9)
            return
        L79:
            r0 = 0
            int r9 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r9 > 0) goto L88
            com.google.android.exoplayer2.drm.KeysExpiredException r9 = new com.google.android.exoplayer2.drm.KeysExpiredException
            r9.<init>()
            r8.onError(r9)
            return
        L88:
            r8.state = r2
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r8 = r8.eventDispatcher
            J3.B r9 = new J3.B
            r9.<init>()
            r8.dispatch(r9)
            return
    }

    private long getLicenseDurationRemainingSec() {
            r4 = this;
            java.util.UUID r0 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            java.util.UUID r1 = r4.uuid
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r0
        L10:
            android.util.Pair r4 = com.google.android.exoplayer2.drm.WidevineUtil.getLicenseDurationRemainingSec(r4)
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            android.util.Pair r4 = (android.util.Pair) r4
            java.lang.Object r0 = r4.first
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            java.lang.Object r4 = r4.second
            java.lang.Long r4 = (java.lang.Long) r4
            long r2 = r4.longValue()
            long r0 = java.lang.Math.min(r0, r2)
            return r0
    }

    private boolean isOpen() {
            r1 = this;
            int r1 = r1.state
            r0 = 3
            if (r1 == r0) goto Lb
            r0 = 4
            if (r1 != r0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    private static /* synthetic */ void lambda$onError$0(java.lang.Exception r0, com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1) {
            r1.onDrmSessionManagerError(r0)
            return
    }

    private void onError(java.lang.Exception r3) {
            r2 = this;
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r0 = new com.google.android.exoplayer2.drm.DrmSession$DrmSessionException
            r0.<init>(r3)
            r2.lastException = r0
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r0 = r2.eventDispatcher
            com.google.android.exoplayer2.drm.a r1 = new com.google.android.exoplayer2.drm.a
            r1.<init>(r3)
            r0.dispatch(r1)
            int r3 = r2.state
            r0 = 4
            if (r3 == r0) goto L19
            r3 = 1
            r2.state = r3
        L19:
            return
    }

    private void onKeyResponse(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            com.google.android.exoplayer2.drm.ExoMediaDrm$KeyRequest r0 = r1.currentKeyRequest
            if (r2 != r0) goto L65
            boolean r2 = r1.isOpen()
            if (r2 != 0) goto Lb
            goto L65
        Lb:
            r2 = 0
            r1.currentKeyRequest = r2
            boolean r2 = r3 instanceof java.lang.Exception
            if (r2 == 0) goto L18
            java.lang.Exception r3 = (java.lang.Exception) r3
            r1.onKeysError(r3)
            return
        L18:
            byte[] r3 = (byte[]) r3     // Catch: java.lang.Exception -> L37
            int r2 = r1.mode     // Catch: java.lang.Exception -> L37
            r0 = 3
            if (r2 != r0) goto L39
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r1.mediaDrm     // Catch: java.lang.Exception -> L37
            byte[] r0 = r1.offlineLicenseKeySetId     // Catch: java.lang.Exception -> L37
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)     // Catch: java.lang.Exception -> L37
            byte[] r0 = (byte[]) r0     // Catch: java.lang.Exception -> L37
            r2.provideKeyResponse(r0, r3)     // Catch: java.lang.Exception -> L37
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r2 = r1.eventDispatcher     // Catch: java.lang.Exception -> L37
            J3.B r3 = new J3.B     // Catch: java.lang.Exception -> L37
            r3.<init>()     // Catch: java.lang.Exception -> L37
            r2.dispatch(r3)     // Catch: java.lang.Exception -> L37
            return
        L37:
            r2 = move-exception
            goto L62
        L39:
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r1.mediaDrm     // Catch: java.lang.Exception -> L37
            byte[] r0 = r1.sessionId     // Catch: java.lang.Exception -> L37
            byte[] r2 = r2.provideKeyResponse(r0, r3)     // Catch: java.lang.Exception -> L37
            int r3 = r1.mode     // Catch: java.lang.Exception -> L37
            r0 = 2
            if (r3 == r0) goto L4c
            if (r3 != 0) goto L53
            byte[] r3 = r1.offlineLicenseKeySetId     // Catch: java.lang.Exception -> L37
            if (r3 == 0) goto L53
        L4c:
            if (r2 == 0) goto L53
            int r3 = r2.length     // Catch: java.lang.Exception -> L37
            if (r3 == 0) goto L53
            r1.offlineLicenseKeySetId = r2     // Catch: java.lang.Exception -> L37
        L53:
            r2 = 4
            r1.state = r2     // Catch: java.lang.Exception -> L37
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r2 = r1.eventDispatcher     // Catch: java.lang.Exception -> L37
            Hd.w r3 = new Hd.w     // Catch: java.lang.Exception -> L37
            r0 = 6
            r3.<init>(r0)     // Catch: java.lang.Exception -> L37
            r2.dispatch(r3)     // Catch: java.lang.Exception -> L37
            return
        L62:
            r1.onKeysError(r2)
        L65:
            return
    }

    private void onKeysError(java.lang.Exception r2) {
            r1 = this;
            boolean r0 = r2 instanceof android.media.NotProvisionedException
            if (r0 == 0) goto La
            com.google.android.exoplayer2.drm.DefaultDrmSession$ProvisioningManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r1.provisioningManager
            r2.provisionRequired(r1)
            return
        La:
            r1.onError(r2)
            return
    }

    private void onKeysRequired() {
            r2 = this;
            int r0 = r2.mode
            if (r0 != 0) goto L12
            int r0 = r2.state
            r1 = 4
            if (r0 != r1) goto L12
            byte[] r0 = r2.sessionId
            com.google.android.exoplayer2.util.Util.castNonNull(r0)
            r0 = 0
            r2.doLicense(r0)
        L12:
            return
    }

    private void onProvisionResponse(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            com.google.android.exoplayer2.drm.ExoMediaDrm$ProvisionRequest r0 = r1.currentProvisionRequest
            if (r2 != r0) goto L32
            int r2 = r1.state
            r0 = 2
            if (r2 == r0) goto L10
            boolean r2 = r1.isOpen()
            if (r2 != 0) goto L10
            goto L32
        L10:
            r2 = 0
            r1.currentProvisionRequest = r2
            boolean r2 = r3 instanceof java.lang.Exception
            if (r2 == 0) goto L1f
            com.google.android.exoplayer2.drm.DefaultDrmSession$ProvisioningManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r1.provisioningManager
            java.lang.Exception r3 = (java.lang.Exception) r3
            r1.onProvisionError(r3)
            return
        L1f:
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r1.mediaDrm     // Catch: java.lang.Exception -> L2c
            byte[] r3 = (byte[]) r3     // Catch: java.lang.Exception -> L2c
            r2.provideProvisionResponse(r3)     // Catch: java.lang.Exception -> L2c
            com.google.android.exoplayer2.drm.DefaultDrmSession$ProvisioningManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r1.provisioningManager
            r1.onProvisionCompleted()
            return
        L2c:
            r2 = move-exception
            com.google.android.exoplayer2.drm.DefaultDrmSession$ProvisioningManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r1.provisioningManager
            r1.onProvisionError(r2)
        L32:
            return
    }

    private boolean openInternal(boolean r4) {
            r3 = this;
            boolean r0 = r3.isOpen()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.mediaDrm     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            byte[] r0 = r0.openSession()     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            r3.sessionId = r0     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r3.mediaDrm     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            com.google.android.exoplayer2.drm.ExoMediaCrypto r0 = r2.createMediaCrypto(r0)     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            r3.mediaCrypto = r0     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r0 = r3.eventDispatcher     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            G3.f r2 = new G3.f     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            r2.<init>()     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            r0.dispatch(r2)     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            r0 = 3
            r3.state = r0     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            byte[] r0 = r3.sessionId     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: java.lang.Exception -> L2b android.media.NotProvisionedException -> L2d
            return r1
        L2b:
            r4 = move-exception
            goto L2f
        L2d:
            r0 = move-exception
            goto L33
        L2f:
            r3.onError(r4)
            goto L3e
        L33:
            if (r4 == 0) goto L3b
            com.google.android.exoplayer2.drm.DefaultDrmSession$ProvisioningManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r4 = r3.provisioningManager
            r4.provisionRequired(r3)
            goto L3e
        L3b:
            r3.onError(r0)
        L3e:
            r3 = 0
            return r3
    }

    private void postKeyRequest(byte[] r4, int r5, boolean r6) {
            r3 = this;
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.mediaDrm     // Catch: java.lang.Exception -> L1f
            java.util.List<com.google.android.exoplayer2.drm.DrmInitData$SchemeData> r1 = r3.schemeDatas     // Catch: java.lang.Exception -> L1f
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r3.keyRequestParameters     // Catch: java.lang.Exception -> L1f
            com.google.android.exoplayer2.drm.ExoMediaDrm$KeyRequest r4 = r0.getKeyRequest(r4, r1, r5, r2)     // Catch: java.lang.Exception -> L1f
            r3.currentKeyRequest = r4     // Catch: java.lang.Exception -> L1f
            com.google.android.exoplayer2.drm.DefaultDrmSession<T>$RequestHandler r4 = r3.requestHandler     // Catch: java.lang.Exception -> L1f
            java.lang.Object r4 = com.google.android.exoplayer2.util.Util.castNonNull(r4)     // Catch: java.lang.Exception -> L1f
            com.google.android.exoplayer2.drm.DefaultDrmSession$RequestHandler r4 = (com.google.android.exoplayer2.drm.DefaultDrmSession.RequestHandler) r4     // Catch: java.lang.Exception -> L1f
            com.google.android.exoplayer2.drm.ExoMediaDrm$KeyRequest r5 = r3.currentKeyRequest     // Catch: java.lang.Exception -> L1f
            java.lang.Object r5 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)     // Catch: java.lang.Exception -> L1f
            r0 = 1
            r4.post(r0, r5, r6)     // Catch: java.lang.Exception -> L1f
            return
        L1f:
            r4 = move-exception
            r3.onKeysError(r4)
            return
    }

    private boolean restoreKeys() {
            r3 = this;
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.mediaDrm     // Catch: java.lang.Exception -> Lb
            byte[] r1 = r3.sessionId     // Catch: java.lang.Exception -> Lb
            byte[] r2 = r3.offlineLicenseKeySetId     // Catch: java.lang.Exception -> Lb
            r0.restoreKeys(r1, r2)     // Catch: java.lang.Exception -> Lb
            r3 = 1
            return r3
        Lb:
            r0 = move-exception
            java.lang.String r1 = "DefaultDrmSession"
            java.lang.String r2 = "Error trying to restore keys."
            com.google.android.exoplayer2.util.Log.e(r1, r2, r0)
            r3.onError(r0)
            r3 = 0
            return r3
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void acquire() {
            r4 = this;
            int r0 = r4.referenceCount
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            int r0 = r4.referenceCount
            int r0 = r0 + r2
            r4.referenceCount = r0
            if (r0 != r2) goto L3e
            int r0 = r4.state
            r3 = 2
            if (r0 != r3) goto L19
            r1 = r2
        L19:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "DrmRequestHandler"
            r0.<init>(r1)
            r4.requestHandlerThread = r0
            r0.start()
            com.google.android.exoplayer2.drm.DefaultDrmSession$RequestHandler r0 = new com.google.android.exoplayer2.drm.DefaultDrmSession$RequestHandler
            android.os.HandlerThread r1 = r4.requestHandlerThread
            android.os.Looper r1 = r1.getLooper()
            r0.<init>(r4, r1)
            r4.requestHandler = r0
            boolean r0 = r4.openInternal(r2)
            if (r0 == 0) goto L3e
            r4.doLicense(r2)
        L3e:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final com.google.android.exoplayer2.drm.DrmSession.DrmSessionException getError() {
            r2 = this;
            int r0 = r2.state
            r1 = 1
            if (r0 != r1) goto L8
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r2 = r2.lastException
            return r2
        L8:
            r2 = 0
            return r2
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final T getMediaCrypto() {
            r0 = this;
            T extends com.google.android.exoplayer2.drm.ExoMediaCrypto r0 = r0.mediaCrypto
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public byte[] getOfflineLicenseKeySetId() {
            r0 = this;
            byte[] r0 = r0.offlineLicenseKeySetId
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
            r0 = this;
            int r0 = r0.state
            return r0
    }

    public boolean hasSessionId(byte[] r1) {
            r0 = this;
            byte[] r0 = r0.sessionId
            boolean r0 = java.util.Arrays.equals(r0, r1)
            return r0
    }

    public void onMediaDrmEvent(int r2) {
            r1 = this;
            r0 = 2
            if (r2 == r0) goto L4
            return
        L4:
            r1.onKeysRequired()
            return
    }

    public void onProvisionCompleted() {
            r1 = this;
            r0 = 0
            boolean r0 = r1.openInternal(r0)
            if (r0 == 0) goto Lb
            r0 = 1
            r1.doLicense(r0)
        Lb:
            return
    }

    public void onProvisionError(java.lang.Exception r1) {
            r0 = this;
            r0.onError(r1)
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
            r0 = this;
            boolean r0 = r0.playClearSamplesWithoutKeys
            return r0
    }

    public void provision() {
            r3 = this;
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.mediaDrm
            com.google.android.exoplayer2.drm.ExoMediaDrm$ProvisionRequest r0 = r0.getProvisionRequest()
            r3.currentProvisionRequest = r0
            com.google.android.exoplayer2.drm.DefaultDrmSession<T>$RequestHandler r0 = r3.requestHandler
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.drm.DefaultDrmSession$RequestHandler r0 = (com.google.android.exoplayer2.drm.DefaultDrmSession.RequestHandler) r0
            com.google.android.exoplayer2.drm.ExoMediaDrm$ProvisionRequest r3 = r3.currentProvisionRequest
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            r1 = 1
            r2 = 0
            r0.post(r2, r3, r1)
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public java.util.Map<java.lang.String, java.lang.String> queryKeyStatus() {
            r1 = this;
            byte[] r0 = r1.sessionId
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r1.mediaDrm
            java.util.Map r1 = r1.queryKeyStatus(r0)
            return r1
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void release() {
            r3 = this;
            int r0 = r3.referenceCount
            int r0 = r0 + (-1)
            r3.referenceCount = r0
            if (r0 != 0) goto L54
            r0 = 0
            r3.state = r0
            com.google.android.exoplayer2.drm.DefaultDrmSession<T>$ResponseHandler r0 = r3.responseHandler
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.drm.DefaultDrmSession$ResponseHandler r0 = (com.google.android.exoplayer2.drm.DefaultDrmSession.ResponseHandler) r0
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            com.google.android.exoplayer2.drm.DefaultDrmSession<T>$RequestHandler r0 = r3.requestHandler
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            com.google.android.exoplayer2.drm.DefaultDrmSession$RequestHandler r0 = (com.google.android.exoplayer2.drm.DefaultDrmSession.RequestHandler) r0
            r0.removeCallbacksAndMessages(r1)
            r3.requestHandler = r1
            android.os.HandlerThread r0 = r3.requestHandlerThread
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            android.os.HandlerThread r0 = (android.os.HandlerThread) r0
            r0.quit()
            r3.requestHandlerThread = r1
            r3.mediaCrypto = r1
            r3.lastException = r1
            r3.currentKeyRequest = r1
            r3.currentProvisionRequest = r1
            byte[] r0 = r3.sessionId
            if (r0 == 0) goto L4f
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r3.mediaDrm
            r2.closeSession(r0)
            r3.sessionId = r1
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r0 = r3.eventDispatcher
            J3.z r1 = new J3.z
            r2 = 3
            r1.<init>(r2)
            r0.dispatch(r1)
        L4f:
            com.google.android.exoplayer2.drm.DefaultDrmSession$ReleaseCallback<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.releaseCallback
            r0.onSessionReleased(r3)
        L54:
            return
    }
}
