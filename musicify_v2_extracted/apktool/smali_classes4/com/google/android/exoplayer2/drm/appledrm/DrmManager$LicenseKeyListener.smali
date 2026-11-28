.class public interface abstract Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "LicenseKeyListener"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008f\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;",
        "",
        "onKeyRefreshed",
        "",
        "licenseKeyData",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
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
.method public abstract onKeyRefreshed(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
.end method
