package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(18)
public final class OfflineLicenseHelper<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
    private static final com.google.android.exoplayer2.drm.DrmInitData DUMMY_DRM_INIT_DATA = null;
    private final android.os.ConditionVariable conditionVariable;
    private final com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T> drmSessionManager;
    private final android.os.HandlerThread handlerThread;


    static {
            com.google.android.exoplayer2.drm.DrmInitData r0 = new com.google.android.exoplayer2.drm.DrmInitData
            r1 = 0
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r1 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[r1]
            r0.<init>(r1)
            com.google.android.exoplayer2.drm.OfflineLicenseHelper.DUMMY_DRM_INIT_DATA = r0
            return
    }

    public OfflineLicenseHelper(java.util.UUID r4, com.google.android.exoplayer2.drm.ExoMediaDrm.Provider<T> r5, com.google.android.exoplayer2.drm.MediaDrmCallback r6, java.util.Map<java.lang.String, java.lang.String> r7) {
            r3 = this;
            r3.<init>()
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "OfflineLicenseHelper"
            r0.<init>(r1)
            r3.handlerThread = r0
            r0.start()
            android.os.ConditionVariable r1 = new android.os.ConditionVariable
            r1.<init>()
            r3.conditionVariable = r1
            com.google.android.exoplayer2.drm.OfflineLicenseHelper$1 r1 = new com.google.android.exoplayer2.drm.OfflineLicenseHelper$1
            r1.<init>(r3)
            if (r7 != 0) goto L1f
            java.util.Map r7 = java.util.Collections.EMPTY_MAP
        L1f:
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$Builder r2 = new com.google.android.exoplayer2.drm.DefaultDrmSessionManager$Builder
            r2.<init>()
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$Builder r4 = r2.setUuidAndExoMediaDrmProvider(r4, r5)
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$Builder r4 = r4.setKeyRequestParameters(r7)
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager r4 = r4.build(r6)
            r3.drmSessionManager = r4
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r5 = r0.getLooper()
            r3.<init>(r5)
            r4.addListener(r3, r1)
            return
    }

    public static /* synthetic */ android.os.ConditionVariable access$000(com.google.android.exoplayer2.drm.OfflineLicenseHelper r0) {
            android.os.ConditionVariable r0 = r0.conditionVariable
            return r0
    }

    private byte[] blockingKeyRequest(int r2, byte[] r3, com.google.android.exoplayer2.drm.DrmInitData r4) throws com.google.android.exoplayer2.drm.DrmSession.DrmSessionException {
            r1 = this;
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r1.drmSessionManager
            r0.prepare()
            com.google.android.exoplayer2.drm.DrmSession r2 = r1.openBlockingKeyRequest(r2, r3, r4)
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r3 = r2.getError()
            byte[] r4 = r2.getOfflineLicenseKeySetId()
            r2.release()
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r1.drmSessionManager
            r1.release()
            if (r3 != 0) goto L22
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            byte[] r1 = (byte[]) r1
            return r1
        L22:
            throw r3
    }

    public static com.google.android.exoplayer2.drm.OfflineLicenseHelper<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> newWidevineInstance(java.lang.String r2, com.google.android.exoplayer2.upstream.HttpDataSource.Factory r3) throws com.google.android.exoplayer2.drm.UnsupportedDrmException {
            r0 = 0
            r1 = 0
            com.google.android.exoplayer2.drm.OfflineLicenseHelper r2 = newWidevineInstance(r2, r0, r3, r1)
            return r2
    }

    public static com.google.android.exoplayer2.drm.OfflineLicenseHelper<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> newWidevineInstance(java.lang.String r1, boolean r2, com.google.android.exoplayer2.upstream.HttpDataSource.Factory r3) throws com.google.android.exoplayer2.drm.UnsupportedDrmException {
            r0 = 0
            com.google.android.exoplayer2.drm.OfflineLicenseHelper r1 = newWidevineInstance(r1, r2, r3, r0)
            return r1
    }

    public static com.google.android.exoplayer2.drm.OfflineLicenseHelper<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> newWidevineInstance(java.lang.String r4, boolean r5, com.google.android.exoplayer2.upstream.HttpDataSource.Factory r6, java.util.Map<java.lang.String, java.lang.String> r7) throws com.google.android.exoplayer2.drm.UnsupportedDrmException {
            com.google.android.exoplayer2.drm.OfflineLicenseHelper r0 = new com.google.android.exoplayer2.drm.OfflineLicenseHelper
            java.util.UUID r1 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            com.google.android.exoplayer2.drm.ExoMediaDrm$Provider<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r2 = com.google.android.exoplayer2.drm.FrameworkMediaDrm.DEFAULT_PROVIDER
            com.google.android.exoplayer2.drm.HttpMediaDrmCallback r3 = new com.google.android.exoplayer2.drm.HttpMediaDrmCallback
            r3.<init>(r4, r5, r6)
            r0.<init>(r1, r2, r3, r7)
            return r0
    }

    private com.google.android.exoplayer2.drm.DrmSession<T> openBlockingKeyRequest(int r2, byte[] r3, com.google.android.exoplayer2.drm.DrmInitData r4) {
            r1 = this;
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r1.drmSessionManager
            r0.setMode(r2, r3)
            android.os.ConditionVariable r2 = r1.conditionVariable
            r2.close()
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r1.drmSessionManager
            android.os.HandlerThread r3 = r1.handlerThread
            android.os.Looper r3 = r3.getLooper()
            com.google.android.exoplayer2.drm.DrmSession r2 = r2.acquireSession(r3, r4)
            android.os.ConditionVariable r1 = r1.conditionVariable
            r1.block()
            return r2
    }

    public synchronized byte[] downloadLicense(com.google.android.exoplayer2.drm.DrmInitData r3) throws com.google.android.exoplayer2.drm.DrmSession.DrmSessionException {
            r2 = this;
            monitor-enter(r2)
            if (r3 == 0) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)     // Catch: java.lang.Throwable -> L11
            r0 = 2
            r1 = 0
            byte[] r3 = r2.blockingKeyRequest(r0, r1, r3)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r2)
            return r3
        L11:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r3
    }

    public synchronized android.util.Pair<java.lang.Long, java.lang.Long> getLicenseDurationRemainingSec(byte[] r3) throws com.google.android.exoplayer2.drm.DrmSession.DrmSessionException {
            r2 = this;
            monitor-enter(r2)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)     // Catch: java.lang.Throwable -> L3a
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r2.drmSessionManager     // Catch: java.lang.Throwable -> L3a
            r0.prepare()     // Catch: java.lang.Throwable -> L3a
            com.google.android.exoplayer2.drm.DrmInitData r0 = com.google.android.exoplayer2.drm.OfflineLicenseHelper.DUMMY_DRM_INIT_DATA     // Catch: java.lang.Throwable -> L3a
            r1 = 1
            com.google.android.exoplayer2.drm.DrmSession r3 = r2.openBlockingKeyRequest(r1, r3, r0)     // Catch: java.lang.Throwable -> L3a
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r0 = r3.getError()     // Catch: java.lang.Throwable -> L3a
            android.util.Pair r1 = com.google.android.exoplayer2.drm.WidevineUtil.getLicenseDurationRemainingSec(r3)     // Catch: java.lang.Throwable -> L3a
            r3.release()     // Catch: java.lang.Throwable -> L3a
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r3 = r2.drmSessionManager     // Catch: java.lang.Throwable -> L3a
            r3.release()     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L3d
            java.lang.Throwable r3 = r0.getCause()     // Catch: java.lang.Throwable -> L3a
            boolean r3 = r3 instanceof com.google.android.exoplayer2.drm.KeysExpiredException     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L3c
            r0 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L3a
            android.util.Pair r3 = android.util.Pair.create(r3, r0)     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r2)
            return r3
        L3a:
            r3 = move-exception
            goto L45
        L3c:
            throw r0     // Catch: java.lang.Throwable -> L3a
        L3d:
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L3a
            android.util.Pair r3 = (android.util.Pair) r3     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r2)
            return r3
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3a
            throw r3
    }

    public void release() {
            r0 = this;
            android.os.HandlerThread r0 = r0.handlerThread
            r0.quit()
            return
    }

    public synchronized void releaseLicense(byte[] r3) throws com.google.android.exoplayer2.drm.DrmSession.DrmSessionException {
            r2 = this;
            monitor-enter(r2)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)     // Catch: java.lang.Throwable -> Lc
            com.google.android.exoplayer2.drm.DrmInitData r0 = com.google.android.exoplayer2.drm.OfflineLicenseHelper.DUMMY_DRM_INIT_DATA     // Catch: java.lang.Throwable -> Lc
            r1 = 3
            r2.blockingKeyRequest(r1, r3, r0)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        Lc:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3
    }

    public synchronized byte[] renewLicense(byte[] r3) throws com.google.android.exoplayer2.drm.DrmSession.DrmSessionException {
            r2 = this;
            monitor-enter(r2)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)     // Catch: java.lang.Throwable -> Ld
            com.google.android.exoplayer2.drm.DrmInitData r0 = com.google.android.exoplayer2.drm.OfflineLicenseHelper.DUMMY_DRM_INIT_DATA     // Catch: java.lang.Throwable -> Ld
            r1 = 2
            byte[] r3 = r2.blockingKeyRequest(r1, r3, r0)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r2)
            return r3
        Ld:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            throw r3
    }
}
