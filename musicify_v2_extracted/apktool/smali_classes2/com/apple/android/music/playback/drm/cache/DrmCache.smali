.class public interface abstract Lcom/apple/android/music/playback/drm/cache/DrmCache;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/drm/cache/DrmCache$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0008\u0010\u0007\u001a\u00020\u0008H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0008\u0010\u000b\u001a\u00020\u0008H&J\n\u0010\u000c\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\rH&J\u0008\u0010\u0010\u001a\u00020\u0008H&J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00132\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&J$\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\u0016\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u0013H&\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/cache/DrmCache;",
        "",
        "readAssetCertificateData",
        "Lcom/apple/android/music/playback/drm/model/CertificateData;",
        "writeAssetCertificateData",
        "Ljava/io/File;",
        "certificateData",
        "clearAssetCertificateData",
        "",
        "readRadioCertificateData",
        "writeRadioCertificateData",
        "clearRadioCertificateData",
        "readSharedLicenseKeyData",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "writeSharedLicenseKeyData",
        "licenseKeyData",
        "clearSharedLicenseKeyData",
        "readContentLicenseKeyData",
        "assetId",
        "",
        "licenseKeyDir",
        "writeContentLicenseKeyData",
        "clearContentLicenseKeyData",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract clearAssetCertificateData()V
.end method

.method public abstract clearContentLicenseKeyData(Ljava/lang/String;)V
.end method

.method public abstract clearRadioCertificateData()V
.end method

.method public abstract clearSharedLicenseKeyData()V
.end method

.method public abstract readAssetCertificateData()Lcom/apple/android/music/playback/drm/model/CertificateData;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation
.end method

.method public abstract readContentLicenseKeyData(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation
.end method

.method public abstract readRadioCertificateData()Lcom/apple/android/music/playback/drm/model/CertificateData;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation
.end method

.method public abstract readSharedLicenseKeyData()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation
.end method

.method public abstract writeAssetCertificateData(Lcom/apple/android/music/playback/drm/model/CertificateData;)Ljava/io/File;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation
.end method

.method public abstract writeContentLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation
.end method

.method public abstract writeRadioCertificateData(Lcom/apple/android/music/playback/drm/model/CertificateData;)Ljava/io/File;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation
.end method

.method public abstract writeSharedLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Ljava/io/File;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation
.end method
