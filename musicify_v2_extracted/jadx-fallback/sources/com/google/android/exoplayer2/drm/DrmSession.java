package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
    public static final int STATE_ERROR = 1;
    public static final int STATE_OPENED = 3;
    public static final int STATE_OPENED_WITH_KEYS = 4;
    public static final int STATE_OPENING = 2;
    public static final int STATE_RELEASED = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static class DrmSessionException extends java.io.IOException {
        public DrmSessionException(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface State {
    }

    static <T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> void replaceSession(com.google.android.exoplayer2.drm.DrmSession<T> r0, com.google.android.exoplayer2.drm.DrmSession<T> r1) {
            if (r0 != r1) goto L3
            goto Ld
        L3:
            if (r1 == 0) goto L8
            r1.acquire()
        L8:
            if (r0 == 0) goto Ld
            r0.release()
        Ld:
            return
    }

    void acquire();

    com.google.android.exoplayer2.drm.DrmSession.DrmSessionException getError();

    T getMediaCrypto();

    byte[] getOfflineLicenseKeySetId();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
            r0 = this;
            r0 = 0
            return r0
    }

    java.util.Map<java.lang.String, java.lang.String> queryKeyStatus();

    void release();
}
