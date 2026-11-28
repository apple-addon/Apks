package com.google.android.exoplayer2.drm.appledrm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u0010\u001a\u00020\u0011H&JN\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\rH&J\b\u0010\u001c\u001a\u00020\u0003H&¨\u0006 "}, d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "", "addLicenseKeyListener", "", "listener", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;", "removeLicenseKeyListener", "addStatusListener", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;", "removeStatusListener", "hasNewLicense", "", "key", "", "obtainNewLicense", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "currentStatus", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "provisionKey", "assetId", "licenseServerUrl", "licenseKeyUri", "keyServerProtocol", "keyVersion", "certificateUrl", "licenseKeyDir", "acquireSource", "releaseSource", "release", "Status", "LicenseKeyListener", "StatusListener", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DrmManager {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;", "", "onKeyRefreshed", "", "licenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface LicenseKeyListener {
        void onKeyRefreshed(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "INITIALIZING", "INITIALIZED", "READY", "RELEASED", "ERROR", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Status extends java.lang.Enum<com.google.android.exoplayer2.drm.appledrm.DrmManager.Status> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.google.android.exoplayer2.drm.appledrm.DrmManager.Status[] $VALUES = null;
        public static final com.google.android.exoplayer2.drm.appledrm.DrmManager.Status ERROR = null;
        public static final com.google.android.exoplayer2.drm.appledrm.DrmManager.Status IDLE = null;
        public static final com.google.android.exoplayer2.drm.appledrm.DrmManager.Status INITIALIZED = null;
        public static final com.google.android.exoplayer2.drm.appledrm.DrmManager.Status INITIALIZING = null;
        public static final com.google.android.exoplayer2.drm.appledrm.DrmManager.Status READY = null;
        public static final com.google.android.exoplayer2.drm.appledrm.DrmManager.Status RELEASED = null;

        private static final /* synthetic */ com.google.android.exoplayer2.drm.appledrm.DrmManager.Status[] $values() {
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.IDLE
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r1 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.INITIALIZING
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r2 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.INITIALIZED
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r3 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.READY
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r4 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.RELEASED
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r5 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.ERROR
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status[] r0 = new com.google.android.exoplayer2.drm.appledrm.DrmManager.Status[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = new com.google.android.exoplayer2.drm.appledrm.DrmManager$Status
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.IDLE = r0
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = new com.google.android.exoplayer2.drm.appledrm.DrmManager$Status
                java.lang.String r1 = "INITIALIZING"
                r2 = 1
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.INITIALIZING = r0
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = new com.google.android.exoplayer2.drm.appledrm.DrmManager$Status
                java.lang.String r1 = "INITIALIZED"
                r2 = 2
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.INITIALIZED = r0
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = new com.google.android.exoplayer2.drm.appledrm.DrmManager$Status
                java.lang.String r1 = "READY"
                r2 = 3
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.READY = r0
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = new com.google.android.exoplayer2.drm.appledrm.DrmManager$Status
                java.lang.String r1 = "RELEASED"
                r2 = 4
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.RELEASED = r0
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r0 = new com.google.android.exoplayer2.drm.appledrm.DrmManager$Status
                java.lang.String r1 = "ERROR"
                r2 = 5
                r0.<init>(r1, r2)
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.ERROR = r0
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status[] r0 = $values()
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.$ENTRIES = r0
                return
        }

        private Status(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.google.android.exoplayer2.drm.appledrm.DrmManager.Status> getEntries() {
                hi.a r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.$ENTRIES
                return r0
        }

        public static com.google.android.exoplayer2.drm.appledrm.DrmManager.Status valueOf(java.lang.String r1) {
                java.lang.Class<com.google.android.exoplayer2.drm.appledrm.DrmManager$Status> r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status r1 = (com.google.android.exoplayer2.drm.appledrm.DrmManager.Status) r1
                return r1
        }

        public static com.google.android.exoplayer2.drm.appledrm.DrmManager.Status[] values() {
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status[] r0 = com.google.android.exoplayer2.drm.appledrm.DrmManager.Status.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.android.exoplayer2.drm.appledrm.DrmManager$Status[] r0 = (com.google.android.exoplayer2.drm.appledrm.DrmManager.Status[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;", "", "onDrmStatusChanged", "", "status", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface StatusListener {
        void onDrmStatusChanged(com.google.android.exoplayer2.drm.appledrm.DrmManager.Status r1);
    }

    void acquireSource(java.lang.String r1);

    void addLicenseKeyListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener r1);

    void addStatusListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.StatusListener r1);

    com.google.android.exoplayer2.drm.appledrm.DrmManager.Status currentStatus();

    boolean hasNewLicense(java.lang.String r1);

    com.google.android.exoplayer2.drm.appledrm.LicenseKeyData obtainNewLicense(java.lang.String r1);

    com.google.android.exoplayer2.drm.appledrm.LicenseKeyData provisionKey(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) throws java.io.IOException;

    void release();

    void releaseSource(java.lang.String r1);

    void removeLicenseKeyListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener r1);

    void removeStatusListener(com.google.android.exoplayer2.drm.appledrm.DrmManager.StatusListener r1);
}
