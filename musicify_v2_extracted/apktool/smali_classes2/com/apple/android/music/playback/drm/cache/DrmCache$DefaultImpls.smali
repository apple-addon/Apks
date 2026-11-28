.class public final Lcom/apple/android/music/playback/drm/cache/DrmCache$DefaultImpls;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/drm/cache/DrmCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DefaultImpls"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic readContentLicenseKeyData$default(Lcom/apple/android/music/playback/drm/cache/DrmCache;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->readContentLicenseKeyData(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: readContentLicenseKeyData"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic writeContentLicenseKeyData$default(Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/io/File;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;
        }
    .end annotation

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->writeContentLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: writeContentLicenseKeyData"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method
