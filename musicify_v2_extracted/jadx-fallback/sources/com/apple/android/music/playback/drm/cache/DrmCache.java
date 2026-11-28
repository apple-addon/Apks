package com.apple.android.music.playback.drm.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\bH&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\rH&J\b\u0010\u0010\u001a\u00020\bH&J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&J$\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/drm/cache/DrmCache;", "", "readAssetCertificateData", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "writeAssetCertificateData", "Ljava/io/File;", "certificateData", "clearAssetCertificateData", "", "readRadioCertificateData", "writeRadioCertificateData", "clearRadioCertificateData", "readSharedLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "writeSharedLicenseKeyData", "licenseKeyData", "clearSharedLicenseKeyData", "readContentLicenseKeyData", "assetId", "", "licenseKeyDir", "writeContentLicenseKeyData", "clearContentLicenseKeyData", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DrmCache {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ com.google.android.exoplayer2.drm.appledrm.LicenseKeyData readContentLicenseKeyData$default(com.apple.android.music.playback.drm.cache.DrmCache r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException {
                if (r4 != 0) goto Lc
                r3 = r3 & 2
                if (r3 == 0) goto L7
                r2 = 0
            L7:
                com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.readContentLicenseKeyData(r1, r2)
                return r0
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: readContentLicenseKeyData"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ java.io.File writeContentLicenseKeyData$default(com.apple.android.music.playback.drm.cache.DrmCache r0, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException {
                if (r5 != 0) goto Lc
                r4 = r4 & 4
                if (r4 == 0) goto L7
                r3 = 0
            L7:
                java.io.File r0 = r0.writeContentLicenseKeyData(r1, r2, r3)
                return r0
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: writeContentLicenseKeyData"
                r0.<init>(r1)
                throw r0
        }
    }

    void clearAssetCertificateData();

    void clearContentLicenseKeyData(java.lang.String r1);

    void clearRadioCertificateData();

    void clearSharedLicenseKeyData();

    com.apple.android.music.playback.drm.model.CertificateData readAssetCertificateData() throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException;

    com.google.android.exoplayer2.drm.appledrm.LicenseKeyData readContentLicenseKeyData(java.lang.String r1, java.lang.String r2) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;

    com.apple.android.music.playback.drm.model.CertificateData readRadioCertificateData() throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException;

    com.google.android.exoplayer2.drm.appledrm.LicenseKeyData readSharedLicenseKeyData() throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;

    java.io.File writeAssetCertificateData(com.apple.android.music.playback.drm.model.CertificateData r1) throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException;

    java.io.File writeContentLicenseKeyData(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1, java.lang.String r2, java.lang.String r3) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;

    java.io.File writeRadioCertificateData(com.apple.android.music.playback.drm.model.CertificateData r1) throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException;

    java.io.File writeSharedLicenseKeyData(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
}
