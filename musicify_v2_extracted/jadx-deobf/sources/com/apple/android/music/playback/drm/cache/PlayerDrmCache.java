package com.apple.android.music.playback.drm.cache;

import android.content.Context;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.model.CertificateData;
import com.apple.android.music.playback.drm.model.PersistentKeyData;
import com.apple.android.music.playback.drm.model.PersistentKeyMetadata;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p000A.C0001b;
import p149Gj.C1711b;
import p196J4.C2802w1;
import p660gk.AbstractC18808c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010 \u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u001a\u0010'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;", "Lcom/apple/android/music/playback/drm/cache/DrmCache;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "drmDataStorageFolderName", "assetCertificateDataFileName", "radioCertificateDataFileName", "sharedLicenseKeyDataFileName", "contentLicenseKeyFileName", "readAssetCertificateData", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "writeAssetCertificateData", "Ljava/io/File;", "certificateData", "clearAssetCertificateData", "", "readRadioCertificateData", "writeRadioCertificateData", "clearRadioCertificateData", "readSharedLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "writeSharedLicenseKeyData", "licenseKeyData", "readContentLicenseKeyData", "assetId", "licenseKeyDir", "writeContentLicenseKeyData", "clearSharedLicenseKeyData", "clearContentLicenseKeyData", "getDrmStorage", "context", "Landroid/content/Context;", "getMediaAssetCacheStorage", "convertPersistentKeyDataToLicenseKeyData", "persistentKeyFile", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerDrmCache implements DrmCache {
    private final String TAG;
    private final String assetCertificateDataFileName;
    private final String contentLicenseKeyFileName;
    private final String drmDataStorageFolderName;
    private final MediaPlayerContext playerContext;
    private final String radioCertificateDataFileName;
    private final String sharedLicenseKeyDataFileName;

    public PlayerDrmCache(MediaPlayerContext playerContext) {
        C19981l.m26525g(playerContext, "playerContext");
        this.playerContext = playerContext;
        this.TAG = "PlayerDrmCache";
        this.drmDataStorageFolderName = "foothill";
        this.assetCertificateDataFileName = "fpsCert.nfo";
        this.radioCertificateDataFileName = "radioFpsCert.nfo";
        this.sharedLicenseKeyDataFileName = "sharedKey.nfo";
        this.contentLicenseKeyFileName = "contentKey.nfo";
    }

    private final LicenseKeyData convertPersistentKeyDataToLicenseKeyData(String assetId, File persistentKeyFile) {
        String storeId;
        String keyServerUri;
        String keyUri;
        String keyServerProtocolType;
        String keyFormatVersion;
        String keyCertUri;
        try {
            String strM26884j = C20405d.m26884j(persistentKeyFile, C1711b.f5563b);
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            PersistentKeyData persistentKeyData = (PersistentKeyData) aVar.m25051b(PersistentKeyData.INSTANCE.serializer(), strM26884j);
            PersistentKeyMetadata metadata = persistentKeyData.getMetadata();
            if (metadata == null || (storeId = metadata.getStoreId()) == null) {
                storeId = assetId;
            }
            PersistentKeyMetadata metadata2 = persistentKeyData.getMetadata();
            String str = "";
            if (metadata2 == null || (keyServerUri = metadata2.getKeyServerUri()) == null) {
                keyServerUri = "";
            }
            PersistentKeyMetadata metadata3 = persistentKeyData.getMetadata();
            if (metadata3 == null || (keyUri = metadata3.getKeyUri()) == null) {
                keyUri = "";
            }
            String persistentKey = persistentKeyData.getPersistentKey();
            if (persistentKey == null) {
                persistentKey = "";
            }
            PersistentKeyMetadata metadata4 = persistentKeyData.getMetadata();
            if (metadata4 == null || (keyServerProtocolType = metadata4.getKeyServerProtocolType()) == null) {
                keyServerProtocolType = "";
            }
            PersistentKeyMetadata metadata5 = persistentKeyData.getMetadata();
            if (metadata5 == null || (keyFormatVersion = metadata5.getKeyFormatVersion()) == null) {
                keyFormatVersion = "";
            }
            PersistentKeyMetadata metadata6 = persistentKeyData.getMetadata();
            if (metadata6 != null && (keyCertUri = metadata6.getKeyCertUri()) != null) {
                str = keyCertUri;
            }
            return new LicenseKeyData(storeId, keyServerUri, keyUri, persistentKey, keyServerProtocolType, keyFormatVersion, str, true, 0L, persistentKeyFile.lastModified(), persistentKeyFile.lastModified(), 0L, null);
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    private final File getDrmStorage(Context context) throws DrmLicenseKeyException {
        File file = new File(context.getFilesDir(), this.drmDataStorageFolderName);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        throw new DrmLicenseKeyException(-1, C0001b.m5e("Unable to create directory ", this.drmDataStorageFolderName), null, 4, null);
    }

    private final File getMediaAssetCacheStorage(MediaPlayerContext playerContext, String assetId) throws DrmLicenseKeyException {
        File assetCacheDirectory = playerContext.getAssetCacheDirectory();
        if (assetCacheDirectory == null || !assetCacheDirectory.exists()) {
            throw new DrmLicenseKeyException(-1, C0001b.m5e("getMediaAssetCacheStorage() unable to create asset directory to write key for assetId: ", assetId), null, 4, null);
        }
        try {
            String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            File file = new File(assetCacheDirectory, lowerCase);
            if (!file.exists()) {
                file.mkdir();
            }
            File file2 = new File(file, assetId);
            if (!file2.exists()) {
                file2.mkdir();
            }
            return file2;
        } catch (Exception e10) {
            throw new DrmLicenseKeyException(-1, "getMediaAssetCacheStorage() assetId: " + assetId + ". " + e10, null, 4, null);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearAssetCertificateData() {
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.assetCertificateDataFileName);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearContentLicenseKeyData(String assetId) {
        C19981l.m26525g(assetId, "assetId");
        File file = new File(getMediaAssetCacheStorage(this.playerContext, assetId), this.contentLicenseKeyFileName);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearRadioCertificateData() {
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.radioCertificateDataFileName);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public void clearSharedLicenseKeyData() {
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.sharedLicenseKeyDataFileName);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public CertificateData readAssetCertificateData() throws DrmCertificateException {
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.assetCertificateDataFileName);
        if (!file.exists()) {
            return null;
        }
        try {
            return new CertificateData(C20405d.m26884j(file, C1711b.f5563b));
        } catch (IOException e10) {
            throw new DrmCertificateException(-1, C0001b.m5e("Error reading asset certificate from device. Message: ", e10.getMessage()), null, 4, null);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public LicenseKeyData readContentLicenseKeyData(String assetId, String licenseKeyDir) throws DrmLicenseKeyException {
        LicenseKeyData licenseKeyDataConvertPersistentKeyDataToLicenseKeyData;
        C19981l.m26525g(assetId, "assetId");
        File file = licenseKeyDir != null ? new File(licenseKeyDir) : getMediaAssetCacheStorage(this.playerContext, assetId);
        File file2 = new File(file, this.contentLicenseKeyFileName);
        if (!file2.exists()) {
            File file3 = new File(file, "persistentKey.nfo");
            if (!file3.exists() || (licenseKeyDataConvertPersistentKeyDataToLicenseKeyData = convertPersistentKeyDataToLicenseKeyData(assetId, file3)) == null) {
                return null;
            }
            if (writeContentLicenseKeyData(licenseKeyDataConvertPersistentKeyDataToLicenseKeyData, assetId, file != null ? file.getAbsolutePath() : null).exists()) {
                file3.delete();
            }
            return licenseKeyDataConvertPersistentKeyDataToLicenseKeyData;
        }
        try {
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            String strM26884j = C20405d.m26884j(file2, C1711b.f5563b);
            aVar.getClass();
            return (LicenseKeyData) aVar.m25051b(LicenseKeyData.INSTANCE.serializer(), strM26884j);
        } catch (IOException e10) {
            throw new DrmLicenseKeyException(-1, C2802w1.m4655d("Error reading content license key data with assetId: ", assetId, ". Message: ", e10.getMessage()), null, 4, null);
        } catch (IllegalArgumentException e11) {
            throw new DrmLicenseKeyException(-1, C2802w1.m4655d("Error parsing content license key file with assetId: ", assetId, ". Message: ", e11.getMessage()), e11);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public CertificateData readRadioCertificateData() throws DrmCertificateException {
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.radioCertificateDataFileName);
        if (!file.exists()) {
            return null;
        }
        try {
            return new CertificateData(C20405d.m26884j(file, C1711b.f5563b));
        } catch (IOException e10) {
            throw new DrmCertificateException(-1, C0001b.m5e("Error reading radio certificate from device. Message: ", e10.getMessage()), null, 4, null);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public LicenseKeyData readSharedLicenseKeyData() throws DrmLicenseKeyException {
        LicenseKeyData licenseKeyDataConvertPersistentKeyDataToLicenseKeyData;
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File drmStorage = getDrmStorage(applicationContext);
        File file = new File(drmStorage, this.sharedLicenseKeyDataFileName);
        if (!file.exists()) {
            File file2 = new File(drmStorage, "persistentKey.nfo");
            if (!file2.exists() || (licenseKeyDataConvertPersistentKeyDataToLicenseKeyData = convertPersistentKeyDataToLicenseKeyData("0", file2)) == null) {
                return null;
            }
            if (writeSharedLicenseKeyData(licenseKeyDataConvertPersistentKeyDataToLicenseKeyData).exists()) {
                file2.delete();
            }
            return licenseKeyDataConvertPersistentKeyDataToLicenseKeyData;
        }
        try {
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            String strM26884j = C20405d.m26884j(file, C1711b.f5563b);
            aVar.getClass();
            return (LicenseKeyData) aVar.m25051b(LicenseKeyData.INSTANCE.serializer(), strM26884j);
        } catch (IOException e10) {
            throw new DrmLicenseKeyException(-1, C0001b.m5e("Error reading shared license key data. Message: ", e10.getMessage()), null, 4, null);
        } catch (IllegalArgumentException e11) {
            throw new DrmLicenseKeyException(-1, C0001b.m5e("Error parsing shared license key data. Message: ", e11.getMessage()), e11);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public File writeAssetCertificateData(CertificateData certificateData) throws DrmCertificateException {
        C19981l.m26525g(certificateData, "certificateData");
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.assetCertificateDataFileName);
        try {
            C20405d.m26886l(file, certificateData.getCertificate());
            return file;
        } catch (IOException e10) {
            throw new DrmCertificateException(-1, C0001b.m5e("Error writing asset certificate to device. Message: ", e10.getMessage()), null, 4, null);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public File writeContentLicenseKeyData(LicenseKeyData licenseKeyData, String assetId, String licenseKeyDir) throws DrmLicenseKeyException {
        C19981l.m26525g(licenseKeyData, "licenseKeyData");
        C19981l.m26525g(assetId, "assetId");
        File file = new File(licenseKeyDir != null ? new File(licenseKeyDir) : getMediaAssetCacheStorage(this.playerContext, assetId), this.contentLicenseKeyFileName);
        try {
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            C20405d.m26886l(file, aVar.m25053d(LicenseKeyData.INSTANCE.serializer(), licenseKeyData));
            return file;
        } catch (IOException e10) {
            throw new DrmLicenseKeyException(-1, C2802w1.m4655d("Error writing content license key data to device with assetId: ", assetId, ". Message: ", e10.getMessage()), null, 4, null);
        } catch (IllegalArgumentException e11) {
            throw new DrmLicenseKeyException(-1, C2802w1.m4655d("Error writing content license key data to device with assetId: ", assetId, ". Message: ", e11.getMessage()), null, 4, null);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public File writeRadioCertificateData(CertificateData certificateData) throws DrmCertificateException {
        C19981l.m26525g(certificateData, "certificateData");
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.radioCertificateDataFileName);
        try {
            C20405d.m26886l(file, certificateData.getCertificate());
            return file;
        } catch (IOException e10) {
            throw new DrmCertificateException(-1, C0001b.m5e("Error writing radio certificate to device. Message: ", e10.getMessage()), null, 4, null);
        }
    }

    @Override // com.apple.android.music.playback.drm.cache.DrmCache
    public File writeSharedLicenseKeyData(LicenseKeyData licenseKeyData) throws DrmLicenseKeyException {
        C19981l.m26525g(licenseKeyData, "licenseKeyData");
        Context applicationContext = this.playerContext.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        File file = new File(getDrmStorage(applicationContext), this.sharedLicenseKeyDataFileName);
        try {
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            C20405d.m26886l(file, aVar.m25053d(LicenseKeyData.INSTANCE.serializer(), licenseKeyData));
            return file;
        } catch (IOException e10) {
            throw new DrmLicenseKeyException(-1, C0001b.m5e("Error writing shared license key data to device. Message: ", e10.getMessage()), null, 4, null);
        } catch (IllegalArgumentException e11) {
            throw new DrmLicenseKeyException(-1, C0001b.m5e("Error writing shared license key data to device. Message: ", e11.getMessage()), null, 4, null);
        }
    }
}
