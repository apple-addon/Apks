package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(18)
public interface ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
    public static final int EVENT_KEY_EXPIRED = 3;
    public static final int EVENT_KEY_REQUIRED = 2;
    public static final int EVENT_PROVISION_REQUIRED = 1;
    public static final int KEY_TYPE_OFFLINE = 2;
    public static final int KEY_TYPE_RELEASE = 3;
    public static final int KEY_TYPE_STREAMING = 1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class AppManagedProvider<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> implements com.google.android.exoplayer2.drm.ExoMediaDrm.Provider<T> {
        private final com.google.android.exoplayer2.drm.ExoMediaDrm<T> exoMediaDrm;

        public AppManagedProvider(com.google.android.exoplayer2.drm.ExoMediaDrm<T> r1) {
                r0 = this;
                r0.<init>()
                r0.exoMediaDrm = r1
                return
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.Provider
        public com.google.android.exoplayer2.drm.ExoMediaDrm<T> acquireExoMediaDrm(java.util.UUID r1) {
                r0 = this;
                com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaDrm
                r1.acquire()
                com.google.android.exoplayer2.drm.ExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r0.exoMediaDrm
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class KeyRequest {
        private final byte[] data;
        private final java.lang.String licenseServerUrl;

        public KeyRequest(byte[] r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.data = r1
                r0.licenseServerUrl = r2
                return
        }

        public byte[] getData() {
                r0 = this;
                byte[] r0 = r0.data
                return r0
        }

        public java.lang.String getLicenseServerUrl() {
                r0 = this;
                java.lang.String r0 = r0.licenseServerUrl
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class KeyStatus {
        private final byte[] keyId;
        private final int statusCode;

        public KeyStatus(int r1, byte[] r2) {
                r0 = this;
                r0.<init>()
                r0.statusCode = r1
                r0.keyId = r2
                return
        }

        public byte[] getKeyId() {
                r0 = this;
                byte[] r0 = r0.keyId
                return r0
        }

        public int getStatusCode() {
                r0 = this;
                int r0 = r0.statusCode
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface OnEventListener<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
        void onEvent(com.google.android.exoplayer2.drm.ExoMediaDrm<? extends T> r1, byte[] r2, int r3, int r4, byte[] r5);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface OnKeyStatusChangeListener<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
        void onKeyStatusChange(com.google.android.exoplayer2.drm.ExoMediaDrm<? extends T> r1, byte[] r2, java.util.List<com.google.android.exoplayer2.drm.ExoMediaDrm.KeyStatus> r3, boolean r4);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Provider<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> {
        com.google.android.exoplayer2.drm.ExoMediaDrm<T> acquireExoMediaDrm(java.util.UUID r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProvisionRequest {
        private final byte[] data;
        private final java.lang.String defaultUrl;

        public ProvisionRequest(byte[] r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.data = r1
                r0.defaultUrl = r2
                return
        }

        public byte[] getData() {
                r0 = this;
                byte[] r0 = r0.data
                return r0
        }

        public java.lang.String getDefaultUrl() {
                r0 = this;
                java.lang.String r0 = r0.defaultUrl
                return r0
        }
    }

    void acquire();

    void closeSession(byte[] r1);

    T createMediaCrypto(byte[] r1) throws android.media.MediaCryptoException;

    java.lang.Class<T> getExoMediaCryptoType();

    com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest getKeyRequest(byte[] r1, java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> r2, int r3, java.util.HashMap<java.lang.String, java.lang.String> r4) throws android.media.NotProvisionedException;

    android.os.PersistableBundle getMetrics();

    byte[] getPropertyByteArray(java.lang.String r1);

    java.lang.String getPropertyString(java.lang.String r1);

    com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest getProvisionRequest();

    byte[] openSession() throws android.media.MediaDrmException;

    byte[] provideKeyResponse(byte[] r1, byte[] r2) throws android.media.NotProvisionedException, android.media.DeniedByServerException;

    void provideProvisionResponse(byte[] r1) throws android.media.DeniedByServerException;

    java.util.Map<java.lang.String, java.lang.String> queryKeyStatus(byte[] r1);

    void release();

    void restoreKeys(byte[] r1, byte[] r2);

    void setOnEventListener(com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener<? super T> r1);

    void setOnKeyStatusChangeListener(com.google.android.exoplayer2.drm.ExoMediaDrm.OnKeyStatusChangeListener<? super T> r1);

    void setPropertyByteArray(java.lang.String r1, byte[] r2);

    void setPropertyString(java.lang.String r1, java.lang.String r2);
}
