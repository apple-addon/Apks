package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DrmSessionManager<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
    public static final com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> DUMMY = null;


    static {
            com.google.android.exoplayer2.drm.DrmSessionManager$1 r0 = new com.google.android.exoplayer2.drm.DrmSessionManager$1
            r0.<init>()
            com.google.android.exoplayer2.drm.DrmSessionManager.DUMMY = r0
            return
    }

    static <T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> com.google.android.exoplayer2.drm.DrmSessionManager<T> getDummyDrmSessionManager() {
            com.google.android.exoplayer2.drm.DrmSessionManager<com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = com.google.android.exoplayer2.drm.DrmSessionManager.DUMMY
            return r0
    }

    default com.google.android.exoplayer2.drm.DrmSession<T> acquirePlaceholderSession(android.os.Looper r1, int r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    com.google.android.exoplayer2.drm.DrmSession<T> acquireSession(android.os.Looper r1, com.google.android.exoplayer2.drm.DrmInitData r2);

    boolean canAcquireSession(com.google.android.exoplayer2.drm.DrmInitData r1);

    java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> getExoMediaCryptoType(com.google.android.exoplayer2.drm.DrmInitData r1);

    default void prepare() {
            r0 = this;
            return
    }

    default void release() {
            r0 = this;
            return
    }
}
