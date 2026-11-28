.class public interface abstract Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;,
        Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;,
        Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008f\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fJ\u0012\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0008H&J\u0012\u0010\t\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0008H&J\u0012\u0010\n\u001a\u00020\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH&J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH&J\u0008\u0010\u0010\u001a\u00020\u0011H&JN\u0010\u0012\u001a\u00020\u000f2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u001a\u001a\u00020\u00032\u0008\u0010\u0013\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u001b\u001a\u00020\u00032\u0008\u0010\u0013\u001a\u0004\u0018\u00010\rH&J\u0008\u0010\u001c\u001a\u00020\u0003H&\u00a8\u0006 "
    }
    d2 = {
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;",
        "",
        "addLicenseKeyListener",
        "",
        "listener",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;",
        "removeLicenseKeyListener",
        "addStatusListener",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;",
        "removeStatusListener",
        "hasNewLicense",
        "",
        "key",
        "",
        "obtainNewLicense",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "currentStatus",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;",
        "provisionKey",
        "assetId",
        "licenseServerUrl",
        "licenseKeyUri",
        "keyServerProtocol",
        "keyVersion",
        "certificateUrl",
        "licenseKeyDir",
        "acquireSource",
        "releaseSource",
        "release",
        "Status",
        "LicenseKeyListener",
        "StatusListener",
        "ExoPlayerCore_release"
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
.method public abstract acquireSource(Ljava/lang/String;)V
.end method

.method public abstract addLicenseKeyListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V
.end method

.method public abstract addStatusListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;)V
.end method

.method public abstract currentStatus()Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;
.end method

.method public abstract hasNewLicense(Ljava/lang/String;)Z
.end method

.method public abstract obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
.end method

.method public abstract provisionKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract release()V
.end method

.method public abstract releaseSource(Ljava/lang/String;)V
.end method

.method public abstract removeLicenseKeyListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V
.end method

.method public abstract removeStatusListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;)V
.end method
