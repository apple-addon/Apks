package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(18)
public class DefaultDrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> implements com.google.android.exoplayer2.drm.DrmSessionManager<T> {
    private static final java.lang.String CENC_SCHEME_MIME_TYPE = "cenc";
    public static final int INITIAL_DRM_REQUEST_RETRY_COUNT = 3;
    public static final int MODE_DOWNLOAD = 2;
    public static final int MODE_PLAYBACK = 0;
    public static final int MODE_QUERY = 1;
    public static final int MODE_RELEASE = 3;
    public static final java.lang.String PLAYREADY_CUSTOM_DATA_KEY = "PRCustomData";
    private static final java.lang.String TAG = "DefaultDrmSessionMgr";
    private final com.google.android.exoplayer2.drm.MediaDrmCallback callback;
    private final com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> eventDispatcher;
    private com.google.android.exoplayer2.drm.ExoMediaDrm<T> exoMediaDrm;
    private final com.google.android.exoplayer2.drm.ExoMediaDrm.Provider<T> exoMediaDrmProvider;
    private final java.util.HashMap<java.lang.String, java.lang.String> keyRequestParameters;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    volatile com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T>.MediaDrmHandler mediaDrmHandler;
    private int mode;
    private final boolean multiSession;
    private com.google.android.exoplayer2.drm.DefaultDrmSession<T> noMultiSessionDrmSession;
    private byte[] offlineLicenseKeySetId;
    private com.google.android.exoplayer2.drm.DefaultDrmSession<T> placeholderDrmSession;
    private final boolean playClearSamplesWithoutKeys;
    private android.os.Looper playbackLooper;
    private int prepareCallsCount;
    private final com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T>.ProvisioningManagerImpl provisioningManagerImpl;
    private final java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T>> provisioningSessions;
    private final java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T>> sessions;
    private final int[] useDrmSessionsForClearContentTrackTypes;
    private final java.util.UUID uuid;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private com.google.android.exoplayer2.drm.ExoMediaDrm.Provider<com.google.android.exoplayer2.drm.ExoMediaCrypto> exoMediaDrmProvider;
        private final java.util.HashMap<java.lang.String, java.lang.String> keyRequestParameters;
        private com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
        private boolean multiSession;
        private boolean playClearSamplesWithoutKeys;
        private int[] useDrmSessionsForClearContentTrackTypes;
        private java.util.UUID uuid;

        public Builder() {
                r1 = this;
                r1.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.keyRequestParameters = r0
                java.util.UUID r0 = com.google.android.exoplayer2.C.WIDEVINE_UUID
                r1.uuid = r0
                com.google.android.exoplayer2.drm.ExoMediaDrm$Provider<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = com.google.android.exoplayer2.drm.FrameworkMediaDrm.DEFAULT_PROVIDER
                r1.exoMediaDrmProvider = r0
                com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r0 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
                r0.<init>()
                r1.loadErrorHandlingPolicy = r0
                r0 = 0
                int[] r0 = new int[r0]
                r1.useDrmSessionsForClearContentTrackTypes = r0
                return
        }

        public com.google.android.exoplayer2.drm.DefaultDrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> build(com.google.android.exoplayer2.drm.MediaDrmCallback r11) {
                r10 = this;
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0 = new com.google.android.exoplayer2.drm.DefaultDrmSessionManager
                java.util.UUID r1 = r10.uuid
                com.google.android.exoplayer2.drm.ExoMediaDrm$Provider<com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r10.exoMediaDrmProvider
                java.util.HashMap<java.lang.String, java.lang.String> r4 = r10.keyRequestParameters
                boolean r5 = r10.multiSession
                int[] r6 = r10.useDrmSessionsForClearContentTrackTypes
                boolean r7 = r10.playClearSamplesWithoutKeys
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r8 = r10.loadErrorHandlingPolicy
                r9 = 0
                r3 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }

        public com.google.android.exoplayer2.drm.DefaultDrmSessionManager.Builder setKeyRequestParameters(java.util.Map<java.lang.String, java.lang.String> r2) {
                r1 = this;
                java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.keyRequestParameters
                r0.clear()
                java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.keyRequestParameters
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                java.util.Map r2 = (java.util.Map) r2
                r0.putAll(r2)
                return r1
        }

        public com.google.android.exoplayer2.drm.DefaultDrmSessionManager.Builder setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1) {
                r0 = this;
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r1 = (com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy) r1
                r0.loadErrorHandlingPolicy = r1
                return r0
        }

        public com.google.android.exoplayer2.drm.DefaultDrmSessionManager.Builder setMultiSession(boolean r1) {
                r0 = this;
                r0.multiSession = r1
                return r0
        }

        public com.google.android.exoplayer2.drm.DefaultDrmSessionManager.Builder setPlayClearSamplesWithoutKeys(boolean r1) {
                r0 = this;
                r0.playClearSamplesWithoutKeys = r1
                return r0
        }

        public com.google.android.exoplayer2.drm.DefaultDrmSessionManager.Builder setUseDrmSessionsForClearContent(int... r7) {
                r6 = this;
                int r0 = r7.length
                r1 = 0
                r2 = r1
            L3:
                if (r2 >= r0) goto L15
                r3 = r7[r2]
                r4 = 2
                r5 = 1
                if (r3 == r4) goto Lf
                if (r3 != r5) goto Le
                goto Lf
            Le:
                r5 = r1
            Lf:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r5)
                int r2 = r2 + 1
                goto L3
            L15:
                java.lang.Object r7 = r7.clone()
                int[] r7 = (int[]) r7
                r6.useDrmSessionsForClearContentTrackTypes = r7
                return r6
        }

        public com.google.android.exoplayer2.drm.DefaultDrmSessionManager.Builder setUuidAndExoMediaDrmProvider(java.util.UUID r1, com.google.android.exoplayer2.drm.ExoMediaDrm.Provider r2) {
                r0 = this;
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                java.util.UUID r1 = (java.util.UUID) r1
                r0.uuid = r1
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.drm.ExoMediaDrm$Provider r1 = (com.google.android.exoplayer2.drm.ExoMediaDrm.Provider) r1
                r0.exoMediaDrmProvider = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class MediaDrmEventListener implements com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener<T> {
        final /* synthetic */ com.google.android.exoplayer2.drm.DefaultDrmSessionManager this$0;

        private MediaDrmEventListener(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ MediaDrmEventListener(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r1, com.google.android.exoplayer2.drm.DefaultDrmSessionManager.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener
        public void onEvent(com.google.android.exoplayer2.drm.ExoMediaDrm<? extends T> r1, byte[] r2, int r3, int r4, byte[] r5) {
                r0 = this;
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0 = r0.this$0
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T>$MediaDrmHandler r0 = r0.mediaDrmHandler
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MediaDrmHandler r0 = (com.google.android.exoplayer2.drm.DefaultDrmSessionManager.MediaDrmHandler) r0
                android.os.Message r0 = r0.obtainMessage(r3, r2)
                r0.sendToTarget()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public class MediaDrmHandler extends android.os.Handler {
        final /* synthetic */ com.google.android.exoplayer2.drm.DefaultDrmSessionManager this$0;

        public MediaDrmHandler(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r1, android.os.Looper r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message r4) {
                r3 = this;
                java.lang.Object r0 = r4.obj
                byte[] r0 = (byte[]) r0
                if (r0 != 0) goto L7
                goto L28
            L7:
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r3 = r3.this$0
                java.util.List r3 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$400(r3)
                java.util.Iterator r3 = r3.iterator()
            L11:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L28
                java.lang.Object r1 = r3.next()
                com.google.android.exoplayer2.drm.DefaultDrmSession r1 = (com.google.android.exoplayer2.drm.DefaultDrmSession) r1
                boolean r2 = r1.hasSessionId(r0)
                if (r2 == 0) goto L11
                int r3 = r4.what
                r1.onMediaDrmEvent(r3)
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MissingSchemeDataException extends java.lang.Exception {
        private MissingSchemeDataException(java.util.UUID r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Media does not support uuid: "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                return
        }

        public /* synthetic */ MissingSchemeDataException(java.util.UUID r1, com.google.android.exoplayer2.drm.DefaultDrmSessionManager.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class ProvisioningManagerImpl implements com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager<T> {
        final /* synthetic */ com.google.android.exoplayer2.drm.DefaultDrmSessionManager this$0;

        private ProvisioningManagerImpl(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ ProvisioningManagerImpl(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r1, com.google.android.exoplayer2.drm.DefaultDrmSessionManager.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        public void onProvisionCompleted() {
                r2 = this;
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0 = r2.this$0
                java.util.List r0 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$500(r0)
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1a
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.drm.DefaultDrmSession r1 = (com.google.android.exoplayer2.drm.DefaultDrmSession) r1
                r1.onProvisionCompleted()
                goto La
            L1a:
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r2 = r2.this$0
                java.util.List r2 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$500(r2)
                r2.clear()
                return
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        public void onProvisionError(java.lang.Exception r3) {
                r2 = this;
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0 = r2.this$0
                java.util.List r0 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$500(r0)
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1a
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.drm.DefaultDrmSession r1 = (com.google.android.exoplayer2.drm.DefaultDrmSession) r1
                r1.onProvisionError(r3)
                goto La
            L1a:
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r2 = r2.this$0
                java.util.List r2 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$500(r2)
                r2.clear()
                return
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ProvisioningManager
        public void provisionRequired(com.google.android.exoplayer2.drm.DefaultDrmSession<T> r2) {
                r1 = this;
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0 = r1.this$0
                java.util.List r0 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$500(r0)
                boolean r0 = r0.contains(r2)
                if (r0 == 0) goto Ld
                goto L26
            Ld:
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0 = r1.this$0
                java.util.List r0 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$500(r0)
                r0.add(r2)
                com.google.android.exoplayer2.drm.DefaultDrmSessionManager r1 = r1.this$0
                java.util.List r1 = com.google.android.exoplayer2.drm.DefaultDrmSessionManager.access$500(r1)
                int r1 = r1.size()
                r0 = 1
                if (r1 != r0) goto L26
                r2.provision()
            L26:
                return
        }
    }

    private DefaultDrmSessionManager(java.util.UUID r3, com.google.android.exoplayer2.drm.ExoMediaDrm.Provider<T> r4, com.google.android.exoplayer2.drm.MediaDrmCallback r5, java.util.HashMap<java.lang.String, java.lang.String> r6, boolean r7, int[] r8, boolean r9, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r10) {
            r2 = this;
            r2.<init>()
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            java.util.UUID r0 = com.google.android.exoplayer2.C.COMMON_PSSH_UUID
            boolean r0 = r0.equals(r3)
            r0 = r0 ^ 1
            java.lang.String r1 = "Use C.CLEARKEY_UUID instead"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0, r1)
            r2.uuid = r3
            r2.exoMediaDrmProvider = r4
            r2.callback = r5
            r2.keyRequestParameters = r6
            com.google.android.exoplayer2.util.EventDispatcher r3 = new com.google.android.exoplayer2.util.EventDispatcher
            r3.<init>()
            r2.eventDispatcher = r3
            r2.multiSession = r7
            r2.useDrmSessionsForClearContentTrackTypes = r8
            r2.playClearSamplesWithoutKeys = r9
            r2.loadErrorHandlingPolicy = r10
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$ProvisioningManagerImpl r3 = new com.google.android.exoplayer2.drm.DefaultDrmSessionManager$ProvisioningManagerImpl
            r4 = 0
            r3.<init>(r2, r4)
            r2.provisioningManagerImpl = r3
            r3 = 0
            r2.mode = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.sessions = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.provisioningSessions = r3
            return
    }

    public /* synthetic */ DefaultDrmSessionManager(java.util.UUID r1, com.google.android.exoplayer2.drm.ExoMediaDrm.Provider r2, com.google.android.exoplayer2.drm.MediaDrmCallback r3, java.util.HashMap r4, boolean r5, int[] r6, boolean r7, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r8, com.google.android.exoplayer2.drm.DefaultDrmSessionManager.AnonymousClass1 r9) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @java.lang.Deprecated
    public DefaultDrmSessionManager(java.util.UUID r8, com.google.android.exoplayer2.drm.ExoMediaDrm<T> r9, com.google.android.exoplayer2.drm.MediaDrmCallback r10, java.util.HashMap<java.lang.String, java.lang.String> r11) {
            r7 = this;
            if (r11 != 0) goto L7
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
        L7:
            r4 = r11
            r5 = 0
            r6 = 3
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @java.lang.Deprecated
    public DefaultDrmSessionManager(java.util.UUID r8, com.google.android.exoplayer2.drm.ExoMediaDrm<T> r9, com.google.android.exoplayer2.drm.MediaDrmCallback r10, java.util.HashMap<java.lang.String, java.lang.String> r11, boolean r12) {
            r7 = this;
            if (r11 != 0) goto L7
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
        L7:
            r4 = r11
            r6 = 3
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @java.lang.Deprecated
    public DefaultDrmSessionManager(java.util.UUID r10, com.google.android.exoplayer2.drm.ExoMediaDrm<T> r11, com.google.android.exoplayer2.drm.MediaDrmCallback r12, java.util.HashMap<java.lang.String, java.lang.String> r13, boolean r14, int r15) {
            r9 = this;
            com.google.android.exoplayer2.drm.ExoMediaDrm$AppManagedProvider r2 = new com.google.android.exoplayer2.drm.ExoMediaDrm$AppManagedProvider
            r2.<init>(r11)
            if (r13 != 0) goto Lc
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
        Lc:
            r4 = r13
            r11 = 0
            int[] r6 = new int[r11]
            com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy r8 = new com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy
            r8.<init>(r15)
            r7 = 0
            r0 = r9
            r1 = r10
            r3 = r12
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ void a(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0, com.google.android.exoplayer2.drm.DefaultDrmSession r1) {
            r0.onSessionReleased(r1)
            return
    }

    public static /* synthetic */ java.util.List access$400(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0) {
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r0 = r0.sessions
            return r0
    }

    public static /* synthetic */ java.util.List access$500(com.google.android.exoplayer2.drm.DefaultDrmSessionManager r0) {
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r0 = r0.provisioningSessions
            return r0
    }

    private void assertExpectedPlaybackLooper(android.os.Looper r2) {
            r1 = this;
            android.os.Looper r0 = r1.playbackLooper
            if (r0 == 0) goto L9
            if (r0 != r2) goto L7
            goto L9
        L7:
            r0 = 0
            goto La
        L9:
            r0 = 1
        La:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.playbackLooper = r2
            return
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.drm.DefaultDrmSessionManager.MissingSchemeDataException r0, com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1) {
            lambda$acquireSession$0(r0, r1)
            return
    }

    private com.google.android.exoplayer2.drm.DefaultDrmSession<T> createNewDefaultSession(java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> r18, boolean r19) {
            r17 = this;
            r0 = r17
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaDrm
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            boolean r1 = r0.playClearSamplesWithoutKeys
            r9 = r1 | r19
            com.google.android.exoplayer2.drm.DefaultDrmSession r2 = new com.google.android.exoplayer2.drm.DefaultDrmSession
            java.util.UUID r3 = r0.uuid
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r4 = r0.exoMediaDrm
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T>$ProvisioningManagerImpl r5 = r0.provisioningManagerImpl
            A6.g r6 = new A6.g
            r1 = 7
            r6.<init>(r0, r1)
            int r8 = r0.mode
            byte[] r11 = r0.offlineLicenseKeySetId
            java.util.HashMap<java.lang.String, java.lang.String> r12 = r0.keyRequestParameters
            com.google.android.exoplayer2.drm.MediaDrmCallback r13 = r0.callback
            android.os.Looper r1 = r0.playbackLooper
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            r14 = r1
            android.os.Looper r14 = (android.os.Looper) r14
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r15 = r0.eventDispatcher
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r0 = r0.loadErrorHandlingPolicy
            r7 = r18
            r10 = r19
            r16 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r2
    }

    private static java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> getSchemeDatas(com.google.android.exoplayer2.drm.DrmInitData r4, java.util.UUID r5, boolean r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.schemeDataCount
            r0.<init>(r1)
            r1 = 0
        L8:
            int r2 = r4.schemeDataCount
            if (r1 >= r2) goto L32
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r2 = r4.get(r1)
            boolean r3 = r2.matches(r5)
            if (r3 != 0) goto L26
            java.util.UUID r3 = com.google.android.exoplayer2.C.CLEARKEY_UUID
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L2f
            java.util.UUID r3 = com.google.android.exoplayer2.C.COMMON_PSSH_UUID
            boolean r3 = r2.matches(r3)
            if (r3 == 0) goto L2f
        L26:
            byte[] r3 = r2.data
            if (r3 != 0) goto L2c
            if (r6 == 0) goto L2f
        L2c:
            r0.add(r2)
        L2f:
            int r1 = r1 + 1
            goto L8
        L32:
            return r0
    }

    private static /* synthetic */ void lambda$acquireSession$0(com.google.android.exoplayer2.drm.DefaultDrmSessionManager.MissingSchemeDataException r0, com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1) {
            r1.onDrmSessionManagerError(r0)
            return
    }

    private void maybeCreateMediaDrmHandler(android.os.Looper r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T>$MediaDrmHandler r0 = r1.mediaDrmHandler
            if (r0 != 0) goto Lb
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MediaDrmHandler r0 = new com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MediaDrmHandler
            r0.<init>(r1, r2)
            r1.mediaDrmHandler = r0
        Lb:
            return
    }

    private void onSessionReleased(com.google.android.exoplayer2.drm.DefaultDrmSession<T> r4) {
            r3 = this;
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r0 = r3.sessions
            r0.remove(r4)
            com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.placeholderDrmSession
            r1 = 0
            if (r0 != r4) goto Lc
            r3.placeholderDrmSession = r1
        Lc:
            com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.noMultiSessionDrmSession
            if (r0 != r4) goto L12
            r3.noMultiSessionDrmSession = r1
        L12:
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r0 = r3.provisioningSessions
            int r0 = r0.size()
            r1 = 1
            if (r0 <= r1) goto L2f
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r0 = r3.provisioningSessions
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            if (r0 != r4) goto L2f
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r0 = r3.provisioningSessions
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.drm.DefaultDrmSession r0 = (com.google.android.exoplayer2.drm.DefaultDrmSession) r0
            r0.provision()
        L2f:
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r3 = r3.provisioningSessions
            r3.remove(r4)
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public com.google.android.exoplayer2.drm.DrmSession<T> acquirePlaceholderSession(android.os.Looper r4, int r5) {
            r3 = this;
            r3.assertExpectedPlaybackLooper(r4)
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.exoMediaDrm
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.drm.ExoMediaDrm r0 = (com.google.android.exoplayer2.drm.ExoMediaDrm) r0
            java.lang.Class r1 = r0.getExoMediaCryptoType()
            java.lang.Class<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = com.google.android.exoplayer2.drm.FrameworkMediaCrypto.class
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L1c
            boolean r1 = com.google.android.exoplayer2.drm.FrameworkMediaCrypto.WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC
            if (r1 == 0) goto L1c
            goto L49
        L1c:
            int[] r1 = r3.useDrmSessionsForClearContentTrackTypes
            int r5 = com.google.android.exoplayer2.util.Util.linearSearch(r1, r5)
            r1 = -1
            if (r5 == r1) goto L49
            java.lang.Class r5 = r0.getExoMediaCryptoType()
            if (r5 != 0) goto L2c
            goto L49
        L2c:
            r3.maybeCreateMediaDrmHandler(r4)
            com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r4 = r3.placeholderDrmSession
            if (r4 != 0) goto L41
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            r5 = 1
            com.google.android.exoplayer2.drm.DefaultDrmSession r4 = r3.createNewDefaultSession(r4, r5)
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r5 = r3.sessions
            r5.add(r4)
            r3.placeholderDrmSession = r4
        L41:
            com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r4 = r3.placeholderDrmSession
            r4.acquire()
            com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r3 = r3.placeholderDrmSession
            return r3
        L49:
            r3 = 0
            return r3
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public com.google.android.exoplayer2.drm.DrmSession<T> acquireSession(android.os.Looper r5, com.google.android.exoplayer2.drm.DrmInitData r6) {
            r4 = this;
            r4.assertExpectedPlaybackLooper(r5)
            r4.maybeCreateMediaDrmHandler(r5)
            byte[] r5 = r4.offlineLicenseKeySetId
            r0 = 0
            r1 = 0
            if (r5 != 0) goto L35
            java.util.UUID r5 = r4.uuid
            java.util.List r5 = getSchemeDatas(r6, r5, r0)
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L36
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MissingSchemeDataException r5 = new com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MissingSchemeDataException
            java.util.UUID r6 = r4.uuid
            r5.<init>(r6, r1)
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r4 = r4.eventDispatcher
            I3.F r6 = new I3.F
            r0 = 7
            r6.<init>(r5, r0)
            r4.dispatch(r6)
            com.google.android.exoplayer2.drm.ErrorStateDrmSession r4 = new com.google.android.exoplayer2.drm.ErrorStateDrmSession
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r6 = new com.google.android.exoplayer2.drm.DrmSession$DrmSessionException
            r6.<init>(r5)
            r4.<init>(r6)
            return r4
        L35:
            r5 = r1
        L36:
            boolean r6 = r4.multiSession
            if (r6 != 0) goto L3d
            com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r4.noMultiSessionDrmSession
            goto L58
        L3d:
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r6 = r4.sessions
            java.util.Iterator r6 = r6.iterator()
        L43:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L58
            java.lang.Object r2 = r6.next()
            com.google.android.exoplayer2.drm.DefaultDrmSession r2 = (com.google.android.exoplayer2.drm.DefaultDrmSession) r2
            java.util.List<com.google.android.exoplayer2.drm.DrmInitData$SchemeData> r3 = r2.schemeDatas
            boolean r3 = com.google.android.exoplayer2.util.Util.areEqual(r3, r5)
            if (r3 == 0) goto L43
            r1 = r2
        L58:
            if (r1 != 0) goto L69
            com.google.android.exoplayer2.drm.DefaultDrmSession r1 = r4.createNewDefaultSession(r5, r0)
            boolean r5 = r4.multiSession
            if (r5 != 0) goto L64
            r4.noMultiSessionDrmSession = r1
        L64:
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r4 = r4.sessions
            r4.add(r1)
        L69:
            r1.acquire()
            return r1
    }

    public final void addListener(android.os.Handler r1, com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r2) {
            r0 = this;
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r0 = r0.eventDispatcher
            r0.addListener(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public boolean canAcquireSession(com.google.android.exoplayer2.drm.DrmInitData r5) {
            r4 = this;
            byte[] r0 = r4.offlineLicenseKeySetId
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            java.util.UUID r0 = r4.uuid
            java.util.List r0 = getSchemeDatas(r5, r0, r1)
            boolean r0 = r0.isEmpty()
            r2 = 0
            if (r0 == 0) goto L3a
            int r0 = r5.schemeDataCount
            if (r0 != r1) goto L39
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r0 = r5.get(r2)
            java.util.UUID r3 = com.google.android.exoplayer2.C.COMMON_PSSH_UUID
            boolean r0 = r0.matches(r3)
            if (r0 == 0) goto L39
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "DrmInitData only contains common PSSH SchemeData. Assuming support for: "
            r0.<init>(r3)
            java.util.UUID r4 = r4.uuid
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "DefaultDrmSessionMgr"
            com.google.android.exoplayer2.util.Log.w(r0, r4)
            goto L3a
        L39:
            return r2
        L3a:
            java.lang.String r4 = r5.schemeType
            if (r4 == 0) goto L69
            java.lang.String r5 = "cenc"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L47
            goto L69
        L47:
            java.lang.String r5 = "cbc1"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L61
            java.lang.String r5 = "cbcs"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L61
            java.lang.String r5 = "cens"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L60
            goto L61
        L60:
            return r1
        L61:
            int r4 = com.google.android.exoplayer2.util.Util.SDK_INT
            r5 = 25
            if (r4 < r5) goto L68
            return r1
        L68:
            return r2
        L69:
            return r1
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public java.lang.Class<T> getExoMediaCryptoType(com.google.android.exoplayer2.drm.DrmInitData r1) {
            r0 = this;
            boolean r1 = r0.canAcquireSession(r1)
            if (r1 == 0) goto L13
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r0.exoMediaDrm
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.drm.ExoMediaDrm r0 = (com.google.android.exoplayer2.drm.ExoMediaDrm) r0
            java.lang.Class r0 = r0.getExoMediaCryptoType()
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void prepare() {
            r3 = this;
            int r0 = r3.prepareCallsCount
            int r1 = r0 + 1
            r3.prepareCallsCount = r1
            if (r0 != 0) goto L25
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.exoMediaDrm
            if (r0 != 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            com.google.android.exoplayer2.drm.ExoMediaDrm$Provider<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r3.exoMediaDrmProvider
            java.util.UUID r1 = r3.uuid
            com.google.android.exoplayer2.drm.ExoMediaDrm r0 = r0.acquireExoMediaDrm(r1)
            r3.exoMediaDrm = r0
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MediaDrmEventListener r1 = new com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MediaDrmEventListener
            r2 = 0
            r1.<init>(r3, r2)
            r0.setOnEventListener(r1)
        L25:
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager
    public final void release() {
            r1 = this;
            int r0 = r1.prepareCallsCount
            int r0 = r0 + (-1)
            r1.prepareCallsCount = r0
            if (r0 != 0) goto L16
            com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r1.exoMediaDrm
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.drm.ExoMediaDrm r0 = (com.google.android.exoplayer2.drm.ExoMediaDrm) r0
            r0.release()
            r0 = 0
            r1.exoMediaDrm = r0
        L16:
            return
    }

    public final void removeListener(com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1) {
            r0 = this;
            com.google.android.exoplayer2.util.EventDispatcher<com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener> r0 = r0.eventDispatcher
            r0.removeListener(r1)
            return
    }

    public void setMode(int r2, byte[] r3) {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.drm.DefaultDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto>> r0 = r1.sessions
            boolean r0 = r0.isEmpty()
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r0 = 1
            if (r2 == r0) goto Lf
            r0 = 3
            if (r2 != r0) goto L12
        Lf:
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
        L12:
            r1.mode = r2
            r1.offlineLicenseKeySetId = r3
            return
    }
}
