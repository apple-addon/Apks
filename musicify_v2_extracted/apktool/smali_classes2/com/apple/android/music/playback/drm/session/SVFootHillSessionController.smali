.class public interface abstract Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008f\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\u0008\u0010\u0007\u001a\u00020\u0008H&J0\u0010\t\u001a\u00020\n2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u00032\u0008\u0010\r\u001a\u0004\u0018\u00010\u00032\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H&J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0014J*\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u0008H&JH\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u001eJP\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u0008H\u00a6@\u00a2\u0006\u0002\u0010 J\n\u0010!\u001a\u0004\u0018\u00010\u001bH&J\u0012\u0010\"\u001a\u0004\u0018\u00010\u001b2\u0006\u0010#\u001a\u00020\u0003H&J\u0010\u0010$\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\n2\u0006\u0010\'\u001a\u00020\u0003H&J\u0008\u0010(\u001a\u00020\nH&\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;",
        "",
        "getAssetCertificateUrl",
        "",
        "getRadioCertificateUrl",
        "getSharedLicenseKeyServerUrl",
        "getSharedLicenseKeyUri",
        "hasInitAssetUrls",
        "",
        "saveInitAssetUrls",
        "",
        "assetCertificateUrl",
        "radioCertificateUrl",
        "licenseServerUrl",
        "sharedLicenseKeyUri",
        "hasValidCertificateData",
        "certificateUrl",
        "keyVersion",
        "provisionCertificate",
        "Lcom/apple/android/music/playback/drm/model/CertificateData;",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "hasValidLocalLicenseKey",
        "assetId",
        "keyUri",
        "licenseKeyDir",
        "canUseOfflineKey",
        "provisionLicenseKey",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "licenseKeyUri",
        "keyServerProtocol",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "ignoreCache",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "checkExpiredDecryptionKeys",
        "obtainNewLicense",
        "key",
        "hasNewLicense",
        "releaseSource",
        "clear",
        "assetIdLicenseKeyUri",
        "release",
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
.method public abstract checkExpiredDecryptionKeys()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
.end method

.method public abstract clear(Ljava/lang/String;)V
.end method

.method public abstract getAssetCertificateUrl()Ljava/lang/String;
.end method

.method public abstract getRadioCertificateUrl()Ljava/lang/String;
.end method

.method public abstract getSharedLicenseKeyServerUrl()Ljava/lang/String;
.end method

.method public abstract getSharedLicenseKeyUri()Ljava/lang/String;
.end method

.method public abstract hasInitAssetUrls()Z
.end method

.method public abstract hasNewLicense(Ljava/lang/String;)Z
.end method

.method public abstract hasValidCertificateData(Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public abstract hasValidLocalLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Z
.end method

.method public abstract obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
.end method

.method public abstract provisionCertificate(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/drm/model/CertificateData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation
.end method

.method public abstract provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;,
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation
.end method

.method public abstract provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;,
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;
        }
    .end annotation
.end method

.method public abstract release()V
.end method

.method public abstract releaseSource(Ljava/lang/String;)V
.end method

.method public abstract saveInitAssetUrls(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end method
