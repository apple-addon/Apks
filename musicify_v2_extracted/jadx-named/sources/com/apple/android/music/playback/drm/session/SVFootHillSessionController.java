package com.apple.android.music.playback.drm.session;

import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.model.CertificateData;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J0\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H&J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0014J*\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\bH&JH\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u001eJP\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\bH¦@¢\u0006\u0002\u0010 J\n\u0010!\u001a\u0004\u0018\u00010\u001bH&J\u0012\u0010\"\u001a\u0004\u0018\u00010\u001b2\u0006\u0010#\u001a\u00020\u0003H&J\u0010\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\nH&¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;", "", "getAssetCertificateUrl", "", "getRadioCertificateUrl", "getSharedLicenseKeyServerUrl", "getSharedLicenseKeyUri", "hasInitAssetUrls", "", "saveInitAssetUrls", "", "assetCertificateUrl", "radioCertificateUrl", "licenseServerUrl", "sharedLicenseKeyUri", "hasValidCertificateData", "certificateUrl", "keyVersion", "provisionCertificate", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasValidLocalLicenseKey", "assetId", "keyUri", "licenseKeyDir", "canUseOfflineKey", "provisionLicenseKey", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "licenseKeyUri", "keyServerProtocol", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ignoreCache", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkExpiredDecryptionKeys", "obtainNewLicense", "key", "hasNewLicense", "releaseSource", "clear", "assetIdLicenseKeyUri", "release", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface SVFootHillSessionController {
    LicenseKeyData checkExpiredDecryptionKeys();

    void clear(String assetIdLicenseKeyUri);

    String getAssetCertificateUrl();

    String getRadioCertificateUrl();

    String getSharedLicenseKeyServerUrl();

    String getSharedLicenseKeyUri();

    boolean hasInitAssetUrls();

    boolean hasNewLicense(String key);

    boolean hasValidCertificateData(String certificateUrl, String keyVersion);

    boolean hasValidLocalLicenseKey(String assetId, String keyUri, String licenseKeyDir, boolean canUseOfflineKey);

    LicenseKeyData obtainNewLicense(String key);

    Object provisionCertificate(String str, String str2, Continuation<? super CertificateData> continuation) throws DrmCertificateException;

    Object provisionLicenseKey(String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation<? super LicenseKeyData> continuation) throws DrmCertificateException, DrmLicenseKeyException;

    Object provisionLicenseKey(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, Continuation<? super LicenseKeyData> continuation) throws DrmCertificateException, DrmLicenseKeyException;

    void release();

    void releaseSource(String assetId);

    void saveInitAssetUrls(String assetCertificateUrl, String radioCertificateUrl, String licenseServerUrl, String sharedLicenseKeyUri);
}
