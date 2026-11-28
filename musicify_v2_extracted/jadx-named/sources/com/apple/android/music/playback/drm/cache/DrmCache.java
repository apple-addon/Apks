package com.apple.android.music.playback.drm.cache;

import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.model.CertificateData;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\bH&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\rH&J\b\u0010\u0010\u001a\u00020\bH&J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&J$\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/cache/DrmCache;", "", "readAssetCertificateData", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "writeAssetCertificateData", "Ljava/io/File;", "certificateData", "clearAssetCertificateData", "", "readRadioCertificateData", "writeRadioCertificateData", "clearRadioCertificateData", "readSharedLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "writeSharedLicenseKeyData", "licenseKeyData", "clearSharedLicenseKeyData", "readContentLicenseKeyData", "assetId", "", "licenseKeyDir", "writeContentLicenseKeyData", "clearContentLicenseKeyData", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface DrmCache {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ LicenseKeyData readContentLicenseKeyData$default(DrmCache drmCache, String str, String str2, int i10, Object obj) throws DrmLicenseKeyException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readContentLicenseKeyData");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return drmCache.readContentLicenseKeyData(str, str2);
        }

        public static /* synthetic */ File writeContentLicenseKeyData$default(DrmCache drmCache, LicenseKeyData licenseKeyData, String str, String str2, int i10, Object obj) throws DrmLicenseKeyException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: writeContentLicenseKeyData");
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            return drmCache.writeContentLicenseKeyData(licenseKeyData, str, str2);
        }
    }

    void clearAssetCertificateData();

    void clearContentLicenseKeyData(String assetId);

    void clearRadioCertificateData();

    void clearSharedLicenseKeyData();

    CertificateData readAssetCertificateData() throws DrmCertificateException;

    LicenseKeyData readContentLicenseKeyData(String assetId, String licenseKeyDir) throws DrmLicenseKeyException;

    CertificateData readRadioCertificateData() throws DrmCertificateException;

    LicenseKeyData readSharedLicenseKeyData() throws DrmLicenseKeyException;

    File writeAssetCertificateData(CertificateData certificateData) throws DrmCertificateException;

    File writeContentLicenseKeyData(LicenseKeyData licenseKeyData, String assetId, String licenseKeyDir) throws DrmLicenseKeyException;

    File writeRadioCertificateData(CertificateData certificateData) throws DrmCertificateException;

    File writeSharedLicenseKeyData(LicenseKeyData licenseKeyData) throws DrmLicenseKeyException;
}
