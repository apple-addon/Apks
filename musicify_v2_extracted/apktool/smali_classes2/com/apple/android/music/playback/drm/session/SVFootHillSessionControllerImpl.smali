.class public final Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008(\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001BC\u0008\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0008\u0010!\u001a\u00020\"H\u0016J0\u0010#\u001a\u00020$2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0008\u0010%\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\'\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0016J\u001e\u0010-\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010.J*\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00112\u0008\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020\"H\u0016JP\u00104\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0008\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00107\u001a\u00020\"H\u0096@\u00a2\u0006\u0002\u00108JH\u00104\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0008\u00102\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u00109J\n\u0010:\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010;\u001a\u0004\u0018\u00010\u001e2\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010=\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010>\u001a\u00020$2\u0006\u00100\u001a\u00020\u0011H\u0016J\u0010\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020\u0011H\u0016J\u0008\u0010A\u001a\u00020$H\u0016J\u0008\u0010B\u001a\u00020\u0011H\u0016J\u0012\u0010C\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020\u0011H\u0002J(\u0010D\u001a\u00020$2\u0006\u00100\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u0010F\u001a\u00020\"H\u0002J,\u0010G\u001a\u0004\u0018\u00010\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00112\u0008\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020\"H\u0002J\u0012\u0010H\u001a\u0004\u0018\u00010\u001e2\u0006\u00103\u001a\u00020\"H\u0002J\u0010\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u001eH\u0002J\u0018\u0010K\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u0011H\u0002J\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110M2\u0006\u0010@\u001a\u00020\u0011H\u0002J\u0010\u0010N\u001a\u00020$2\u0006\u00100\u001a\u00020\u0011H\u0002J\u0010\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020 H\u0002JX\u0010Q\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\"2\u0008\u00102\u001a\u0004\u0018\u00010\u0011H\u0082@\u00a2\u0006\u0002\u0010SJN\u0010T\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\"H\u0082@\u00a2\u0006\u0002\u00108J\u0018\u0010U\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u001cH\u0002J\u0010\u0010W\u001a\u00020$2\u0006\u0010+\u001a\u00020\u0011H\u0002J\u001a\u0010X\u001a\u00020$2\u0006\u0010J\u001a\u00020\u001e2\u0008\u00102\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010Y\u001a\u00020$2\u0006\u0010J\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006Z"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;",
        "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "leaseManager",
        "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;",
        "footHillLibraryPtr",
        "Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;",
        "drmCache",
        "Lcom/apple/android/music/playback/drm/cache/DrmCache;",
        "drmNetworking",
        "Lcom/apple/android/music/playback/drm/network/DrmNetworking;",
        "playbackStoreConfiguration",
        "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED",
        "",
        "assetCertificateUrl",
        "radioCertificateUrl",
        "sharedLicenseKeyServerUrl",
        "sharedLicenseKeyUri",
        "certificateUrlToCertificateData",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "Lcom/apple/android/music/playback/drm/model/CertificateData;",
        "assetIdLicenseKeyUriToLicenseKeyData",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "expiredLicenseKeyHashToNewLicenseKeyData",
        "",
        "hasInitAssetUrls",
        "",
        "saveInitAssetUrls",
        "",
        "licenseServerUrl",
        "getAssetCertificateUrl",
        "getRadioCertificateUrl",
        "getSharedLicenseKeyServerUrl",
        "getSharedLicenseKeyUri",
        "hasValidCertificateData",
        "certificateUrl",
        "keyVersion",
        "provisionCertificate",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "hasValidLocalLicenseKey",
        "assetId",
        "keyUri",
        "licenseKeyDir",
        "canUseOfflineKey",
        "provisionLicenseKey",
        "licenseKeyUri",
        "keyServerProtocol",
        "ignoreCache",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "checkExpiredDecryptionKeys",
        "obtainNewLicense",
        "key",
        "hasNewLicense",
        "releaseSource",
        "clear",
        "assetIdLicenseKeyUri",
        "release",
        "toString",
        "getCertificate",
        "prepareLeaseOrThrow",
        "certificate",
        "hasValidLocalData",
        "getValidLocalLicenseKeyData",
        "getSharedLicenseKeyData",
        "isLicenseScheduledForRefresh",
        "licenseKeyData",
        "composeLicenseDataMapKey",
        "decomposeLicenseDataMapKey",
        "Lkotlin/Pair;",
        "clearKeysInMemory",
        "removeExpiredKeysIfAvailable",
        "keyHashCode",
        "prepareLicenseKeyData",
        "isOfflineKey",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "fetchLicenseKeyDataFromNetwork",
        "writeCertificateToMemoryAndCache",
        "certData",
        "clearCertificateFromMemoryAndCache",
        "writeLicenseKeyDataToDirectory",
        "clearLicenseKeyDataFromCache",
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


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED:D

.field private assetCertificateUrl:Ljava/lang/String;

.field private final assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;"
        }
    .end annotation
.end field

.field private final certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/drm/model/CertificateData;",
            ">;"
        }
    .end annotation
.end field

.field private final drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

.field private final drmNetworking:Lcom/apple/android/music/playback/drm/network/DrmNetworking;

.field private final expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Integer;",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;"
        }
    .end annotation
.end field

.field private final footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

.field private final leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

.field private final playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private radioCertificateUrl:Ljava/lang/String;

.field private sharedLicenseKeyServerUrl:Ljava/lang/String;

.field private sharedLicenseKeyUri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 10

    .line 1
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v8, 0x3e

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;)V
    .locals 10

    .line 2
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v8, 0x3c

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;)V
    .locals 10

    .line 3
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "footHillLibraryPtr"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v8, 0x38

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;)V
    .locals 10

    .line 4
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "footHillLibraryPtr"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "drmCache"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v8, 0x30

    const/4 v9, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;)V
    .locals 10

    .line 5
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "footHillLibraryPtr"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "drmCache"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "drmNetworking"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v8, 0x20

    const/4 v9, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V
    .locals 1

    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "footHillLibraryPtr"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "drmCache"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "drmNetworking"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "playbackStoreConfiguration"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 8
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 9
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 10
    iput-object p4, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 11
    iput-object p5, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmNetworking:Lcom/apple/android/music/playback/drm/network/DrmNetworking;

    .line 12
    iput-object p6, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 13
    const-string p1, "SVFootHillSessionControllerImpl"

    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;

    const-wide/high16 p1, 0x3fd0000000000000L    # 0.25

    .line 14
    iput-wide p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED:D

    .line 15
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 16
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_0

    .line 18
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V

    move-object p2, v0

    :cond_0
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_1

    .line 19
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->instance()Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    move-result-object p3

    :cond_1
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_2

    .line 20
    new-instance p4, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;

    invoke-direct {p4, p1}, Lcom/apple/android/music/playback/drm/cache/PlayerDrmCache;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    :cond_2
    and-int/lit8 p8, p7, 0x10

    if-eqz p8, :cond_3

    .line 21
    sget-object p5, Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;->INSTANCE:Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;

    invoke-virtual {p5, p1, p2}, Lcom/apple/android/music/playback/drm/network/DrmNetworkingFactory;->create(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;)Lcom/apple/android/music/playback/drm/network/DrmNetworking;

    move-result-object p5

    :cond_3
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_4

    .line 22
    sget-object p6, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    invoke-virtual {p6}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;->getInstance()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    move-result-object p6

    .line 23
    :cond_4
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V

    return-void
.end method

.method public static final synthetic access$fetchLicenseKeyDataFromNetwork(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->fetchLicenseKeyDataFromNetwork(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$prepareLicenseKeyData(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p10}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->prepareLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final clearCertificateFromMemoryAndCache(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 15
    .line 16
    invoke-interface {p0}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->clearAssetCertificateData()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 29
    .line 30
    invoke-interface {p0}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->clearRadioCertificateData()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private final clearKeysInMemory(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/String;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 36
    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v3, 0x0

    .line 41
    invoke-static {v1, p1, v3}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->removeExpiredKeysIfAvailable(I)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 59
    .line 60
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return-void
.end method

.method private final clearLicenseKeyDataFromCache(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyUri()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 14
    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->clearSharedLicenseKeyData()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->clearContentLicenseKeyData(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private final composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "__"

    .line 2
    .line 3
    invoke-static {p1, p0, p2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final decomposeLicenseDataMapKey(Ljava/lang/String;)Lkotlin/Pair;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "__"

    .line 2
    .line 3
    filled-new-array {p0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x6

    .line 8
    invoke-static {p1, p0, v0}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x2

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/lang/String;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/lang/String;

    .line 32
    .line 33
    new-instance v0, Lkotlin/Pair;

    .line 34
    .line 35
    invoke-direct {v0, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string v0, "decomposeLicenseDataMapKey() invalid parameter: "

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0
.end method

.method private final fetchLicenseKeyDataFromNetwork(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 18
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

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v0, p7

    .line 8
    .line 9
    move-object/from16 v2, p9

    .line 10
    .line 11
    const-string v3, "Exchange data is invalid. spc: "

    .line 12
    .line 13
    const-string v12, "Error creating decryption key "

    .line 14
    .line 15
    instance-of v5, v2, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    move-object v5, v2

    .line 20
    check-cast v5, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;

    .line 21
    .line 22
    iget v6, v5, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->label:I

    .line 23
    .line 24
    const/high16 v7, -0x80000000

    .line 25
    .line 26
    and-int v8, v6, v7

    .line 27
    .line 28
    if-eqz v8, :cond_0

    .line 29
    .line 30
    sub-int/2addr v6, v7

    .line 31
    iput v6, v5, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->label:I

    .line 32
    .line 33
    :goto_0
    move-object v11, v5

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    new-instance v5, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;

    .line 36
    .line 37
    invoke-direct {v5, v1, v2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;-><init>(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :goto_1
    iget-object v2, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->result:Ljava/lang/Object;

    .line 42
    .line 43
    sget-object v13, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 44
    .line 45
    iget v5, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->label:I

    .line 46
    .line 47
    const-string v14, ", extras: "

    .line 48
    .line 49
    const/4 v15, 0x0

    .line 50
    const/4 v6, 0x1

    .line 51
    if-eqz v5, :cond_2

    .line 52
    .line 53
    if-ne v5, v6, :cond_1

    .line 54
    .line 55
    iget-boolean v0, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->Z$0:Z

    .line 56
    .line 57
    iget-object v1, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$5:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Ljava/lang/String;

    .line 60
    .line 61
    iget-object v3, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$4:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v3, Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeDataPtr;

    .line 64
    .line 65
    iget-object v4, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$3:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v4, Ljava/lang/String;

    .line 68
    .line 69
    iget-object v5, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$2:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v5, Ljava/lang/String;

    .line 72
    .line 73
    iget-object v7, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$1:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v7, Ljava/lang/String;

    .line 76
    .line 77
    iget-object v8, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$0:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v8, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 80
    .line 81
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    move-object/from16 v17, v1

    .line 85
    .line 86
    move v15, v6

    .line 87
    move v1, v0

    .line 88
    move-object v0, v4

    .line 89
    goto/16 :goto_4

    .line 90
    .line 91
    :catchall_0
    move-exception v0

    .line 92
    :goto_2
    move v2, v6

    .line 93
    goto/16 :goto_12

    .line 94
    .line 95
    :catch_0
    move-exception v0

    .line 96
    move v2, v6

    .line 97
    goto/16 :goto_11

    .line 98
    .line 99
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 102
    .line 103
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v0

    .line 107
    :cond_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object v2, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 111
    .line 112
    move-object/from16 v5, p5

    .line 113
    .line 114
    invoke-virtual {v2, v0, v4, v9, v5}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->createServerPlaybackContext(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeDataPtr;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    if-eqz v2, :cond_3

    .line 119
    .line 120
    :try_start_1
    invoke-virtual {v2, v15}, Lorg/bytedeco/javacpp/Pointer;->deallocate(Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 121
    .line 122
    .line 123
    goto :goto_3

    .line 124
    :catchall_1
    move-exception v0

    .line 125
    move-object v3, v2

    .line 126
    goto :goto_2

    .line 127
    :catch_1
    move-exception v0

    .line 128
    move-object v8, v1

    .line 129
    move-object v3, v2

    .line 130
    move v2, v6

    .line 131
    move-object v7, v9

    .line 132
    goto/16 :goto_11

    .line 133
    .line 134
    :cond_3
    :goto_3
    if-eqz v2, :cond_f

    .line 135
    .line 136
    :try_start_2
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeDataPtr;->get()Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeData;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    if-eqz v7, :cond_f

    .line 141
    .line 142
    move-object v8, v7

    .line 143
    invoke-virtual {v8}, Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeData;->spc()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-virtual {v8}, Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeData;->movieId()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    invoke-virtual {v8}, Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeData;->errorCode()I

    .line 152
    .line 153
    .line 154
    move-result v15

    .line 155
    invoke-virtual {v8}, Lcom/apple/android/music/foothill/javanative/SVFootHillPExchangeDataJNI$SVFootHillPExchangeData;->extras()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    if-eqz v7, :cond_e

    .line 160
    .line 161
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 162
    .line 163
    .line 164
    move-result v16

    .line 165
    if-eqz v16, :cond_e

    .line 166
    .line 167
    if-eqz v10, :cond_e

    .line 168
    .line 169
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 170
    .line 171
    .line 172
    move-result v16
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_6
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 173
    if-eqz v16, :cond_e

    .line 174
    .line 175
    if-nez v15, :cond_e

    .line 176
    .line 177
    :try_start_3
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    iget-object v3, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmNetworking:Lcom/apple/android/music/playback/drm/network/DrmNetworking;

    .line 181
    .line 182
    iput-object v1, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$0:Ljava/lang/Object;

    .line 183
    .line 184
    iput-object v9, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$1:Ljava/lang/Object;

    .line 185
    .line 186
    iput-object v4, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$2:Ljava/lang/Object;

    .line 187
    .line 188
    iput-object v0, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$3:Ljava/lang/Object;

    .line 189
    .line 190
    iput-object v2, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$4:Ljava/lang/Object;

    .line 191
    .line 192
    iput-object v10, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->L$5:Ljava/lang/Object;

    .line 193
    .line 194
    move/from16 v8, p8

    .line 195
    .line 196
    iput-boolean v8, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->Z$0:Z

    .line 197
    .line 198
    iput v6, v11, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->label:I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_5
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 199
    .line 200
    move-object/from16 v16, v2

    .line 201
    .line 202
    move-object v2, v3

    .line 203
    move v15, v6

    .line 204
    move-object/from16 v17, v10

    .line 205
    .line 206
    move-object/from16 v3, p2

    .line 207
    .line 208
    move-object/from16 v10, p6

    .line 209
    .line 210
    move-object v6, v5

    .line 211
    move-object/from16 v5, p4

    .line 212
    .line 213
    :try_start_4
    invoke-interface/range {v2 .. v11}, Lcom/apple/android/music/playback/drm/network/DrmNetworking;->getLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 217
    if-ne v2, v13, :cond_4

    .line 218
    .line 219
    return-object v13

    .line 220
    :cond_4
    move-object/from16 v7, p1

    .line 221
    .line 222
    move-object/from16 v5, p3

    .line 223
    .line 224
    move-object v8, v1

    .line 225
    move-object/from16 v3, v16

    .line 226
    .line 227
    move/from16 v1, p8

    .line 228
    .line 229
    :goto_4
    :try_start_5
    check-cast v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 230
    .line 231
    iget-object v4, v8, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getCreationTimeInMillis()J

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getRenewAfterInSecs()J

    .line 240
    .line 241
    .line 242
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getExpiryTimeInMillis()J

    .line 243
    .line 244
    .line 245
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 250
    .line 251
    .line 252
    iget-object v4, v8, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 253
    .line 254
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v6
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 258
    move-object/from16 p1, v0

    .line 259
    .line 260
    move/from16 p6, v1

    .line 261
    .line 262
    move-object/from16 p0, v4

    .line 263
    .line 264
    move-object/from16 p3, v5

    .line 265
    .line 266
    move-object/from16 p2, v6

    .line 267
    .line 268
    move-object/from16 p5, v7

    .line 269
    .line 270
    move-object/from16 p4, v17

    .line 271
    .line 272
    :try_start_6
    invoke-virtual/range {p0 .. p6}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->createLicenseSessionData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKeyPtr;

    .line 273
    .line 274
    .line 275
    move-result-object v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 276
    move-object/from16 v7, p5

    .line 277
    .line 278
    if-eqz v0, :cond_d

    .line 279
    .line 280
    :try_start_7
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKeyPtr;->get()Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    if-eqz v0, :cond_7

    .line 285
    .line 286
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;->errorCode()I

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-nez v1, :cond_7

    .line 291
    .line 292
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;->contextKey()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    if-eqz v1, :cond_7

    .line 297
    .line 298
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-nez v1, :cond_5

    .line 303
    .line 304
    goto :goto_6

    .line 305
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;->extras()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;->contextKey()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    const-string v1, "contextKey(...)"

    .line 313
    .line 314
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getRenewAfterInSecs()J

    .line 318
    .line 319
    .line 320
    move-result-wide v4

    .line 321
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getCreationTimeInMillis()J

    .line 322
    .line 323
    .line 324
    move-result-wide v9

    .line 325
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getExpiryTimeInMillis()J

    .line 326
    .line 327
    .line 328
    move-result-wide v11

    .line 329
    move-object/from16 p1, v0

    .line 330
    .line 331
    move-object/from16 p0, v2

    .line 332
    .line 333
    move-wide/from16 p2, v4

    .line 334
    .line 335
    move-wide/from16 p4, v9

    .line 336
    .line 337
    move-wide/from16 p6, v11

    .line 338
    .line 339
    invoke-virtual/range {p0 .. p7}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copyWithNewDecryptionKey(Ljava/lang/String;JJJ)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 340
    .line 341
    .line 342
    move-result-object v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 343
    if-eqz v3, :cond_6

    .line 344
    .line 345
    invoke-virtual {v3, v15}, Lorg/bytedeco/javacpp/Pointer;->deallocate(Z)V

    .line 346
    .line 347
    .line 348
    :cond_6
    return-object v0

    .line 349
    :catchall_2
    move-exception v0

    .line 350
    move v2, v15

    .line 351
    goto/16 :goto_12

    .line 352
    .line 353
    :catch_2
    move-exception v0

    .line 354
    :goto_5
    move v2, v15

    .line 355
    goto/16 :goto_11

    .line 356
    .line 357
    :cond_7
    :goto_6
    const/4 v1, 0x0

    .line 358
    if-eqz v0, :cond_8

    .line 359
    .line 360
    :try_start_8
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;->errorCode()I

    .line 361
    .line 362
    .line 363
    move-result v2

    .line 364
    new-instance v4, Ljava/lang/Integer;

    .line 365
    .line 366
    invoke-direct {v4, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 367
    .line 368
    .line 369
    goto :goto_7

    .line 370
    :cond_8
    move-object v4, v1

    .line 371
    :goto_7
    if-eqz v0, :cond_9

    .line 372
    .line 373
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;->contextKey()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    goto :goto_8

    .line 378
    :cond_9
    move-object v2, v1

    .line 379
    :goto_8
    if-eqz v2, :cond_b

    .line 380
    .line 381
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 382
    .line 383
    .line 384
    move-result v2

    .line 385
    if-nez v2, :cond_a

    .line 386
    .line 387
    goto :goto_9

    .line 388
    :cond_a
    const/4 v2, 0x0

    .line 389
    goto :goto_a

    .line 390
    :cond_b
    :goto_9
    move v2, v15

    .line 391
    :goto_a
    if-eqz v0, :cond_c

    .line 392
    .line 393
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKey;->extras()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    :cond_c
    new-instance v0, Ljava/lang/StringBuilder;

    .line 398
    .line 399
    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    const-string v4, ". keyIsEmpty: "

    .line 406
    .line 407
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 414
    .line 415
    .line 416
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    new-instance v1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 424
    .line 425
    const/4 v2, 0x4

    .line 426
    const/4 v4, 0x0

    .line 427
    const/4 v5, -0x1

    .line 428
    const/4 v6, 0x0

    .line 429
    move-object/from16 p2, v0

    .line 430
    .line 431
    move-object/from16 p0, v1

    .line 432
    .line 433
    move/from16 p4, v2

    .line 434
    .line 435
    move-object/from16 p5, v4

    .line 436
    .line 437
    move/from16 p1, v5

    .line 438
    .line 439
    move-object/from16 p3, v6

    .line 440
    .line 441
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 442
    .line 443
    .line 444
    move-object/from16 v0, p0

    .line 445
    .line 446
    throw v0

    .line 447
    :cond_d
    const-string v0, "keyPtr is invalid. footHillPKeyPtr is null"

    .line 448
    .line 449
    new-instance v1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 450
    .line 451
    const/4 v2, 0x4

    .line 452
    const/4 v4, 0x0

    .line 453
    const/4 v5, -0x1

    .line 454
    const/4 v6, 0x0

    .line 455
    move-object/from16 p2, v0

    .line 456
    .line 457
    move-object/from16 p0, v1

    .line 458
    .line 459
    move/from16 p4, v2

    .line 460
    .line 461
    move-object/from16 p5, v4

    .line 462
    .line 463
    move/from16 p1, v5

    .line 464
    .line 465
    move-object/from16 p3, v6

    .line 466
    .line 467
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 468
    .line 469
    .line 470
    move-object/from16 v0, p0

    .line 471
    .line 472
    throw v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 473
    :catch_3
    move-exception v0

    .line 474
    move-object/from16 v7, p5

    .line 475
    .line 476
    goto :goto_5

    .line 477
    :catchall_3
    move-exception v0

    .line 478
    :goto_b
    move v2, v15

    .line 479
    :goto_c
    move-object/from16 v3, v16

    .line 480
    .line 481
    goto/16 :goto_12

    .line 482
    .line 483
    :catch_4
    move-exception v0

    .line 484
    :goto_d
    move-object/from16 v7, p1

    .line 485
    .line 486
    move-object v8, v1

    .line 487
    move v2, v15

    .line 488
    :goto_e
    move-object/from16 v3, v16

    .line 489
    .line 490
    goto/16 :goto_11

    .line 491
    .line 492
    :catchall_4
    move-exception v0

    .line 493
    move-object/from16 v16, v2

    .line 494
    .line 495
    move v15, v6

    .line 496
    goto :goto_b

    .line 497
    :catch_5
    move-exception v0

    .line 498
    move-object/from16 v16, v2

    .line 499
    .line 500
    move v15, v6

    .line 501
    goto :goto_d

    .line 502
    :cond_e
    move-object/from16 v16, v2

    .line 503
    .line 504
    move v2, v6

    .line 505
    move-object/from16 v17, v10

    .line 506
    .line 507
    goto :goto_10

    .line 508
    :catchall_5
    move-exception v0

    .line 509
    move-object/from16 v16, v2

    .line 510
    .line 511
    move v2, v6

    .line 512
    goto :goto_c

    .line 513
    :catch_6
    move-exception v0

    .line 514
    move-object/from16 v16, v2

    .line 515
    .line 516
    move v2, v6

    .line 517
    :goto_f
    move-object/from16 v7, p1

    .line 518
    .line 519
    move-object v8, v1

    .line 520
    goto :goto_e

    .line 521
    :goto_10
    :try_start_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 522
    .line 523
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    const-string v3, ", movieId: "

    .line 530
    .line 531
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    move-object/from16 v3, v17

    .line 535
    .line 536
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    const-string v3, ", errorCode: "

    .line 540
    .line 541
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    new-instance v3, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 558
    .line 559
    const/4 v4, 0x4

    .line 560
    const/4 v5, 0x0

    .line 561
    const/16 v6, -0x19

    .line 562
    .line 563
    const/4 v7, 0x0

    .line 564
    move-object/from16 p4, v0

    .line 565
    .line 566
    move-object/from16 p2, v3

    .line 567
    .line 568
    move/from16 p6, v4

    .line 569
    .line 570
    move-object/from16 p7, v5

    .line 571
    .line 572
    move/from16 p3, v6

    .line 573
    .line 574
    move-object/from16 p5, v7

    .line 575
    .line 576
    invoke-direct/range {p2 .. p7}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 577
    .line 578
    .line 579
    move-object/from16 v0, p2

    .line 580
    .line 581
    throw v0

    .line 582
    :catchall_6
    move-exception v0

    .line 583
    goto :goto_c

    .line 584
    :catch_7
    move-exception v0

    .line 585
    goto :goto_f

    .line 586
    :cond_f
    move-object/from16 v16, v2

    .line 587
    .line 588
    move v2, v6

    .line 589
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 590
    .line 591
    const-string v3, "Exchange Data is invalid. exchangeDataPtr is null"

    .line 592
    .line 593
    const/4 v4, 0x4

    .line 594
    const/4 v5, 0x0

    .line 595
    const/16 v6, -0x19

    .line 596
    .line 597
    const/4 v7, 0x0

    .line 598
    move-object/from16 p2, v0

    .line 599
    .line 600
    move-object/from16 p4, v3

    .line 601
    .line 602
    move/from16 p6, v4

    .line 603
    .line 604
    move-object/from16 p7, v5

    .line 605
    .line 606
    move/from16 p3, v6

    .line 607
    .line 608
    move-object/from16 p5, v7

    .line 609
    .line 610
    invoke-direct/range {p2 .. p7}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 611
    .line 612
    .line 613
    throw v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_7
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 614
    :goto_11
    :try_start_a
    iget-object v1, v8, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 615
    .line 616
    invoke-virtual {v1, v7}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->clear(Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 620
    :catchall_7
    move-exception v0

    .line 621
    :goto_12
    if-eqz v3, :cond_10

    .line 622
    .line 623
    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate(Z)V

    .line 624
    .line 625
    .line 626
    :cond_10
    throw v0
.end method

.method private final getCertificate(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->readAssetCertificateData()Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 29
    .line 30
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->readRadioCertificateData()Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 51
    .line 52
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move-object v0, v1

    .line 57
    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/CertificateData;->getCertificate()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_3
    return-object v1
.end method

.method private final getSharedLicenseKeyData(Z)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v2, "0"

    .line 14
    .line 15
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 26
    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 30
    .line 31
    invoke-interface {v2}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->readSharedLicenseKeyData()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    :cond_1
    if-eqz v2, :cond_3

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x1

    .line 42
    if-ne v3, v4, :cond_3

    .line 43
    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_2

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 55
    .line 56
    invoke-interface {p0, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_2
    return-object v2

    .line 60
    :cond_3
    if-eqz v2, :cond_5

    .line 61
    .line 62
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 70
    .line 71
    invoke-interface {p0, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    return-object v2

    .line 75
    :cond_5
    :goto_0
    return-object v1
.end method

.method private final getValidLocalLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0, p4}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->getSharedLicenseKeyData(Z)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    if-eqz p4, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 32
    .line 33
    invoke-interface {v1, p1, p3}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->readContentLicenseKeyData(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    move-object v1, p1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v1, v2

    .line 40
    :cond_2
    :goto_0
    if-eqz v1, :cond_3

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyUri()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyUri()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    return-object v2

    .line 59
    :cond_3
    if-eqz v1, :cond_4

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    const/4 p2, 0x1

    .line 66
    if-ne p1, p2, :cond_4

    .line 67
    .line 68
    if-eqz p4, :cond_4

    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_4
    if-eqz v1, :cond_6

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_5

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 81
    .line 82
    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_6
    :goto_1
    if-eqz v1, :cond_7

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 89
    .line 90
    .line 91
    :cond_7
    return-object v2
.end method

.method private final isLicenseScheduledForRefresh(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 20
    .line 21
    sget-object p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->getEMPTY_LICENSE_KEY_DATA()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
.end method

.method private final prepareLeaseOrThrow(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 6

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 7
    .line 8
    invoke-interface {p2}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->shouldAcquireLeaseFromLicense()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 25
    .line 26
    invoke-interface {p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_7

    .line 31
    .line 32
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 33
    .line 34
    invoke-interface {p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-interface {p2}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->hasValidFairplaySubscriptionStatus()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_3

    .line 43
    .line 44
    if-nez p4, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p2, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    const/4 p2, 0x1

    .line 50
    :goto_1
    if-eqz p2, :cond_6

    .line 51
    .line 52
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 53
    .line 54
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->requestLeaseAwait(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_4

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_4
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 62
    .line 63
    const-string v2, "Unable to prepare Lease"

    .line 64
    .line 65
    const/4 v4, 0x4

    .line 66
    const/4 v5, 0x0

    .line 67
    const/16 v1, -0x54

    .line 68
    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 71
    .line 72
    .line 73
    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    :catch_0
    move-exception v0

    .line 75
    move-object p0, v0

    .line 76
    instance-of p1, p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 77
    .line 78
    const-string p2, "."

    .line 79
    .line 80
    const-string p3, "Unable to prepare Lease msg. "

    .line 81
    .line 82
    if-eqz p1, :cond_5

    .line 83
    .line 84
    new-instance p1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p4

    .line 90
    invoke-static {p3, p4, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    const/16 p3, -0x64

    .line 95
    .line 96
    invoke-direct {p1, p3, p2, p0}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    throw p1

    .line 100
    :cond_5
    new-instance p1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p4

    .line 106
    invoke-static {p3, p4, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    const/4 p3, -0x1

    .line 111
    invoke-direct {p1, p3, p2, p0}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    throw p1

    .line 115
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 116
    .line 117
    const/4 p2, 0x0

    .line 118
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->requestLeaseAsync(Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 119
    .line 120
    .line 121
    :cond_7
    :goto_2
    return-void
.end method

.method private final prepareLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 14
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
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p3

    .line 2
    .line 3
    move-object/from16 v0, p10

    .line 4
    .line 5
    instance-of v1, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;

    .line 11
    .line 12
    iget v2, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v2, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v2, v4

    .line 21
    iput v2, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->label:I

    .line 22
    .line 23
    :goto_0
    move-object v9, v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;

    .line 26
    .line 27
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;-><init>(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v10, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v1, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->label:I

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    if-ne v1, v2, :cond_1

    .line 41
    .line 42
    iget-object p0, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$4:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lkotlin/jvm/internal/F;

    .line 45
    .line 46
    iget-object p1, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$3:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, Lkotlin/jvm/internal/F;

    .line 49
    .line 50
    iget-object v1, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$2:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Ljava/lang/String;

    .line 53
    .line 54
    iget-object v2, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$1:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v2, Ljava/lang/String;

    .line 57
    .line 58
    iget-object v3, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$0:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v3, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 61
    .line 62
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v13, v2

    .line 66
    goto :goto_4

    .line 67
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 70
    .line 71
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    const-string v0, "0"

    .line 87
    .line 88
    invoke-direct {p0, v0, v3}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    :goto_2
    move-object v11, v0

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    invoke-direct {p0, p1, v3}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    goto :goto_2

    .line 99
    :goto_3
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 100
    .line 101
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object p0, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$0:Ljava/lang/Object;

    .line 105
    .line 106
    move-object/from16 v13, p9

    .line 107
    .line 108
    iput-object v13, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$1:Ljava/lang/Object;

    .line 109
    .line 110
    iput-object v11, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$2:Ljava/lang/Object;

    .line 111
    .line 112
    iput-object v12, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$3:Ljava/lang/Object;

    .line 113
    .line 114
    iput-object v12, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->L$4:Ljava/lang/Object;

    .line 115
    .line 116
    iput v2, v9, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$prepareLicenseKeyData$1;->label:I

    .line 117
    .line 118
    move-object v0, p0

    .line 119
    move-object v1, p1

    .line 120
    move-object/from16 v2, p2

    .line 121
    .line 122
    move-object/from16 v4, p4

    .line 123
    .line 124
    move-object/from16 v5, p5

    .line 125
    .line 126
    move-object/from16 v6, p6

    .line 127
    .line 128
    move-object/from16 v7, p7

    .line 129
    .line 130
    move/from16 v8, p8

    .line 131
    .line 132
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->fetchLicenseKeyDataFromNetwork(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    if-ne p1, v10, :cond_4

    .line 137
    .line 138
    return-object v10

    .line 139
    :cond_4
    move-object v3, p0

    .line 140
    move-object v0, p1

    .line 141
    move-object v1, v11

    .line 142
    move-object p0, v12

    .line 143
    move-object p1, p0

    .line 144
    :goto_4
    iput-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 145
    .line 146
    iget-object p0, v3, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 147
    .line 148
    invoke-virtual {p0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    check-cast p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 153
    .line 154
    if-eqz p0, :cond_5

    .line 155
    .line 156
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 159
    .line 160
    invoke-virtual {v0, p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copyWithPreviousLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iput-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 165
    .line 166
    iget-object v0, v3, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    new-instance v4, Ljava/lang/Integer;

    .line 177
    .line 178
    invoke-direct {v4, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 179
    .line 180
    .line 181
    iget-object v2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 182
    .line 183
    invoke-interface {v0, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_5

    .line 191
    .line 192
    invoke-direct {v3, p0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->clearLicenseKeyDataFromCache(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 193
    .line 194
    .line 195
    :cond_5
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 198
    .line 199
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_6

    .line 204
    .line 205
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 208
    .line 209
    invoke-direct {v3, v0, v13}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->writeLicenseKeyDataToDirectory(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_6
    iget-object v0, v3, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 214
    .line 215
    iget-object v2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 216
    .line 217
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    :goto_5
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 221
    .line 222
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 229
    .line 230
    return-object p0
.end method

.method private final removeExpiredKeysIfAvailable(I)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    sget-object v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->getEMPTY_LICENSE_KEY_DATA()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 48
    .line 49
    invoke-virtual {v2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    :goto_1
    return-void
.end method

.method private final writeCertificateToMemoryAndCache(Ljava/lang/String;Lcom/apple/android/music/playback/drm/model/CertificateData;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 15
    .line 16
    invoke-interface {p0, p2}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->writeAssetCertificateData(Lcom/apple/android/music/playback/drm/model/CertificateData;)Ljava/io/File;

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 29
    .line 30
    invoke-interface {p0, p2}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->writeRadioCertificateData(Lcom/apple/android/music/playback/drm/model/CertificateData;)Ljava/io/File;

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private final writeLicenseKeyDataToDirectory(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyUri()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 14
    .line 15
    invoke-interface {p2, p1}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->writeSharedLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Ljava/io/File;

    .line 16
    .line 17
    .line 18
    const-string p2, "0"

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyUri()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 29
    .line 30
    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmCache:Lcom/apple/android/music/playback/drm/cache/DrmCache;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p0, p1, v0, p2}, Lcom/apple/android/music/playback/drm/cache/DrmCache;->writeContentLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 41
    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public checkExpiredDecryptionKeys()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_5

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getSourceReleasedTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v3

    .line 33
    const-wide/16 v5, 0x0

    .line 34
    .line 35
    cmp-long v3, v3, v5

    .line 36
    .line 37
    if-lez v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getSourceReleasedTimeMillis()J

    .line 49
    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->clear(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getSourceReleasedTimeMillis()J

    .line 62
    .line 63
    .line 64
    move-result-wide v3

    .line 65
    cmp-long v3, v3, v5

    .line 66
    .line 67
    if-lez v3, :cond_2

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getRenewAfterInSecs()J

    .line 70
    .line 71
    .line 72
    move-result-wide v3

    .line 73
    cmp-long v3, v3, v5

    .line 74
    .line 75
    if-gez v3, :cond_2

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getSourceReleasedTimeMillis()J

    .line 81
    .line 82
    .line 83
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->clear(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    iget-wide v3, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED:D

    .line 94
    .line 95
    invoke-virtual {v2, v3, v4}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isSourceReleasedTimeAfterHrs(D)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_3

    .line 100
    .line 101
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->clear(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-nez v1, :cond_4

    .line 119
    .line 120
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isUpForDailyUpdate()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_0

    .line 125
    .line 126
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 127
    .line 128
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {v1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-nez v1, :cond_0

    .line 145
    .line 146
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 150
    .line 151
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    sget-object v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 164
    .line 165
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->getEMPTY_LICENSE_KEY_DATA()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    return-object v2

    .line 173
    :cond_5
    const/4 p0, 0x0

    .line 174
    return-object p0
.end method

.method public clear(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "assetIdLicenseKeyUri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->decomposeLicenseDataMapKey(Ljava/lang/String;)Lkotlin/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->clear(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->clearKeysInMemory(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public getAssetCertificateUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRadioCertificateUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSharedLicenseKeyServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSharedLicenseKeyUri()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasInitAssetUrls()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyServerUrl:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v0, :cond_4

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz p0, :cond_4

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_3

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 48
    return p0
.end method

.method public hasNewLicense(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public hasValidCertificateData(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "certificateUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "keyVersion"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->getCertificate(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->isCertificateValid(Ljava/lang/String;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public hasValidLocalLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Z
    .locals 1

    .line 1
    const-string v0, "assetId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "keyUri"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->getValidLocalLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-lez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method public obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "key"

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    move-object v3, v1

    .line 28
    move-object v1, v2

    .line 29
    :goto_0
    if-eqz v3, :cond_0

    .line 30
    .line 31
    sget-object v4, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 32
    .line 33
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;->getEMPTY_LICENSE_KEY_DATA()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v3, v4}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_0

    .line 42
    .line 43
    const/16 v21, 0x1fff

    .line 44
    .line 45
    const/16 v22, 0x0

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    const/4 v5, 0x0

    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x0

    .line 53
    const/4 v10, 0x0

    .line 54
    const/4 v11, 0x0

    .line 55
    const-wide/16 v12, 0x0

    .line 56
    .line 57
    const-wide/16 v14, 0x0

    .line 58
    .line 59
    const-wide/16 v16, 0x0

    .line 60
    .line 61
    const-wide/16 v18, 0x0

    .line 62
    .line 63
    const/16 v20, 0x0

    .line 64
    .line 65
    invoke-static/range {v3 .. v22}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copy$default(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILjava/lang/Object;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget-object v4, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 70
    .line 71
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    check-cast v3, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    if-eqz v1, :cond_2

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    return-object v1

    .line 100
    :cond_2
    :goto_1
    return-object v2
.end method

.method public provisionCertificate(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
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

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;-><init>(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->L$2:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p2, p0

    .line 39
    check-cast p2, Ljava/lang/String;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->L$1:Ljava/lang/Object;

    .line 42
    .line 43
    move-object p1, p0

    .line 44
    check-cast p1, Ljava/lang/String;

    .line 45
    .line 46
    iget-object p0, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catch_0
    move-exception v0

    .line 55
    move-object p1, v0

    .line 56
    goto :goto_3

    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->getCertificate(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    if-eqz p3, :cond_4

    .line 73
    .line 74
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 82
    .line 83
    invoke-virtual {v2, p3, p2}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->isCertificateValid(Ljava/lang/String;Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_4

    .line 88
    .line 89
    new-instance p0, Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 90
    .line 91
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/drm/model/CertificateData;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_4
    :goto_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->clearCertificateFromMemoryAndCache(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :try_start_1
    iget-object p3, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->drmNetworking:Lcom/apple/android/music/playback/drm/network/DrmNetworking;

    .line 99
    .line 100
    iput-object p0, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->L$0:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object p1, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->L$1:Ljava/lang/Object;

    .line 103
    .line 104
    iput-object p2, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->L$2:Ljava/lang/Object;

    .line 105
    .line 106
    iput v3, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionCertificate$1;->label:I

    .line 107
    .line 108
    invoke-interface {p3, p1, v0}, Lcom/apple/android/music/playback/drm/network/DrmNetworking;->getCertificateData(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p3

    .line 112
    if-ne p3, v1, :cond_5

    .line 113
    .line 114
    return-object v1

    .line 115
    :cond_5
    :goto_2
    check-cast p3, Lcom/apple/android/music/playback/drm/model/CertificateData;

    .line 116
    .line 117
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {p3}, Lcom/apple/android/music/playback/drm/model/CertificateData;->getCertificate()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 124
    .line 125
    .line 126
    invoke-virtual {p3}, Lcom/apple/android/music/playback/drm/model/CertificateData;->getCertificate()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-lez v0, :cond_6

    .line 135
    .line 136
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 137
    .line 138
    invoke-virtual {p3}, Lcom/apple/android/music/playback/drm/model/CertificateData;->getCertificate()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v0, v1, p2}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->isCertificateValid(Ljava/lang/String;Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    if-eqz p2, :cond_6

    .line 147
    .line 148
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->writeCertificateToMemoryAndCache(Ljava/lang/String;Lcom/apple/android/music/playback/drm/model/CertificateData;)V

    .line 149
    .line 150
    .line 151
    return-object p3

    .line 152
    :cond_6
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 153
    .line 154
    const-string v2, "provisionCertificate() Invalid Certificate"

    .line 155
    .line 156
    const/4 v4, 0x4

    .line 157
    const/4 v5, 0x0

    .line 158
    const/4 v1, -0x1

    .line 159
    const/4 v3, 0x0

    .line 160
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 161
    .line 162
    .line 163
    throw v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 164
    :goto_3
    instance-of p2, p1, Ljava/util/concurrent/CancellationException;

    .line 165
    .line 166
    if-nez p2, :cond_8

    .line 167
    .line 168
    instance-of p2, p1, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 169
    .line 170
    if-eqz p2, :cond_7

    .line 171
    .line 172
    throw p1

    .line 173
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 179
    .line 180
    new-instance p0, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    const-string p2, "provisionCertificate() Error Provisioning Certificate! "

    .line 183
    .line 184
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    const/4 v4, 0x4

    .line 195
    const/4 v5, 0x0

    .line 196
    const/4 v1, -0x1

    .line 197
    const/4 v3, 0x0

    .line 198
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 199
    .line 200
    .line 201
    throw v0

    .line 202
    :cond_8
    throw p1
.end method

.method public provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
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

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v9, p8

    .line 67
    invoke-virtual/range {v0 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 19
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

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v0, p9

    instance-of v6, v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;

    if-eqz v6, :cond_0

    move-object v6, v0

    check-cast v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;

    iget v7, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->label:I

    const/high16 v8, -0x80000000

    and-int v9, v7, v8

    if-eqz v9, :cond_0

    sub-int/2addr v7, v8

    iput v7, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;

    invoke-direct {v6, v1, v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;-><init>(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object v0, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->result:Ljava/lang/Object;

    .line 1
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v8, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->label:I

    const-string v9, "0"

    const/4 v10, 0x3

    const/4 v11, 0x2

    const/4 v13, 0x1

    if-eqz v8, :cond_4

    if-eq v8, v13, :cond_3

    if-eq v8, v11, :cond_2

    if-ne v8, v10, :cond_1

    iget-boolean v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$0:Z

    iget-object v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$7:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$6:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$5:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$4:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$3:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v7, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$2:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v8, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$1:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v6, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v13, v2

    move-object v12, v3

    move-object v11, v4

    move-object v10, v5

    goto/16 :goto_e

    :catch_0
    move-exception v0

    move-object v13, v2

    move-object v12, v3

    move-object v11, v4

    move-object v10, v5

    move-object v9, v7

    move v3, v1

    move-object v7, v6

    move-object v1, v8

    goto/16 :goto_14

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-boolean v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$0:Z

    iget-object v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$7:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$6:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$5:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$4:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$3:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v7, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$2:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v8, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$1:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v6, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    :try_start_1
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    move-object v13, v2

    move-object v12, v3

    move-object v11, v4

    move-object v10, v5

    goto/16 :goto_a

    :cond_3
    iget v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->I$0:I

    iget-boolean v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$1:Z

    iget-boolean v3, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$0:Z

    iget-object v4, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$8:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$7:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v8, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$6:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v14, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$5:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    iget-object v15, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$4:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v12, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$3:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v10, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$2:Ljava/lang/Object;

    check-cast v10, Ljava/lang/String;

    iget-object v11, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$1:Ljava/lang/Object;

    check-cast v11, Ljava/lang/String;

    iget-object v13, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$0:Ljava/lang/Object;

    check-cast v13, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    :try_start_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    move/from16 v18, v2

    move v2, v1

    move-object v1, v11

    move-object v11, v15

    move-object v15, v9

    move-object v9, v10

    move-object v10, v12

    move-object v12, v14

    move-object v14, v4

    move/from16 v4, v18

    goto/16 :goto_4

    :catch_1
    move-exception v0

    move-object v9, v10

    move-object v1, v11

    move-object v10, v12

    move-object v7, v13

    move-object v12, v14

    move-object v11, v15

    :goto_1
    move-object v13, v8

    goto/16 :goto_14

    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    :try_start_3
    iget-object v0, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    iget-object v0, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isSubscriptionEnabled()Z

    .line 4
    iget-object v0, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    move-object v0, v9

    goto :goto_2

    :cond_5
    move-object/from16 v0, p1

    .line 5
    :goto_2
    iget-object v8, v1, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    invoke-interface {v8}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->deviceHasOfflineSlot()Z

    move-result v8
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_b

    if-eqz v8, :cond_6

    .line 6
    :try_start_4
    const-string v10, "simplified"

    invoke-static {v3, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    if-eqz v10, :cond_6

    const/4 v10, 0x1

    goto :goto_3

    :catch_2
    move-exception v0

    move-object/from16 v9, p2

    move-object v7, v1

    move-object v10, v2

    move-object v11, v3

    move-object v12, v4

    move-object v13, v5

    move-object/from16 v1, p1

    move/from16 v3, p8

    goto/16 :goto_14

    :cond_6
    const/4 v10, 0x0

    .line 7
    :goto_3
    :try_start_5
    iput-object v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$0:Ljava/lang/Object;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_b

    move-object/from16 v11, p1

    :try_start_6
    iput-object v11, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$1:Ljava/lang/Object;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_a

    move-object/from16 v12, p2

    :try_start_7
    iput-object v12, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$2:Ljava/lang/Object;

    iput-object v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$3:Ljava/lang/Object;

    iput-object v3, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$4:Ljava/lang/Object;

    iput-object v4, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$5:Ljava/lang/Object;

    iput-object v5, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$6:Ljava/lang/Object;

    move-object/from16 v13, p7

    iput-object v13, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$7:Ljava/lang/Object;

    iput-object v0, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$8:Ljava/lang/Object;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_9

    move/from16 v14, p8

    :try_start_8
    iput-boolean v14, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$0:Z

    iput-boolean v8, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$1:Z

    iput v10, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->I$0:I

    const/4 v15, 0x1

    iput v15, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->label:I

    invoke-virtual {v1, v5, v4, v6}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->provisionCertificate(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v15
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8

    if-ne v15, v7, :cond_7

    move-object v0, v7

    goto/16 :goto_d

    :cond_7
    move/from16 v18, v14

    move-object v14, v0

    move-object v0, v15

    move-object v15, v9

    move-object v9, v12

    move-object v12, v4

    move v4, v8

    move-object v8, v5

    move-object v5, v13

    move-object v13, v1

    move-object v1, v11

    move-object v11, v3

    move/from16 v3, v18

    move/from16 v18, v10

    move-object v10, v2

    move/from16 v2, v18

    :goto_4
    :try_start_9
    check-cast v0, Lcom/apple/android/music/playback/drm/model/CertificateData;

    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/CertificateData;->getCertificate()Ljava/lang/String;

    move-result-object v0

    move/from16 p0, v2

    if-nez v3, :cond_9

    if-eqz v2, :cond_8

    const/4 v2, 0x1

    goto :goto_5

    :cond_8
    const/4 v2, 0x0

    .line 8
    :goto_5
    invoke-virtual {v13, v14, v10, v5, v2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->hasValidLocalLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_9

    const/4 v2, 0x1

    goto :goto_6

    :catch_3
    move-exception v0

    move-object v7, v13

    goto/16 :goto_1

    :cond_9
    const/4 v2, 0x0

    :goto_6
    if-eqz v4, :cond_a

    if-eqz v3, :cond_b

    .line 9
    :cond_a
    invoke-direct {v13, v14, v0, v10, v2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->prepareLeaseOrThrow(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    :cond_b
    const/4 v2, 0x0

    if-eqz v3, :cond_c

    move-object v4, v2

    goto :goto_8

    :cond_c
    if-eqz p0, :cond_d

    const/4 v4, 0x1

    goto :goto_7

    :cond_d
    const/4 v4, 0x0

    .line 10
    :goto_7
    invoke-direct {v13, v14, v10, v5, v4}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->getValidLocalLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    move-result-object v4

    :goto_8
    if-nez v4, :cond_10

    .line 11
    iget-object v4, v13, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;

    if-eqz p0, :cond_e

    const/4 v15, 0x1

    goto :goto_9

    :cond_e
    const/4 v15, 0x0

    .line 12
    :goto_9
    iput-object v13, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$0:Ljava/lang/Object;

    iput-object v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$1:Ljava/lang/Object;

    iput-object v9, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$2:Ljava/lang/Object;

    iput-object v10, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$3:Ljava/lang/Object;

    iput-object v11, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$4:Ljava/lang/Object;

    iput-object v12, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$5:Ljava/lang/Object;

    iput-object v8, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$6:Ljava/lang/Object;

    iput-object v14, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$7:Ljava/lang/Object;

    iput-object v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$8:Ljava/lang/Object;

    iput-boolean v3, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$0:Z

    const/4 v2, 0x2

    iput v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->label:I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    move-object/from16 v16, v14

    move-object v14, v0

    move-object v0, v7

    move-object v7, v13

    move-object v13, v8

    move-object/from16 v8, v16

    move-object/from16 v16, v5

    move-object/from16 v17, v6

    :try_start_a
    invoke-direct/range {v7 .. v17}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->prepareLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5

    if-ne v2, v0, :cond_f

    goto/16 :goto_d

    :cond_f
    move-object v8, v1

    move-object v0, v2

    move v1, v3

    move-object v6, v7

    move-object v7, v9

    .line 13
    :goto_a
    :try_start_b
    check-cast v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 14
    iget-object v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4

    return-object v0

    :catch_4
    move-exception v0

    move v3, v1

    move-object v9, v7

    move-object v1, v8

    move-object v7, v6

    goto/16 :goto_14

    :catch_5
    move-exception v0

    goto/16 :goto_14

    :cond_10
    move-object/from16 v16, v14

    move-object v14, v0

    move-object v0, v7

    move-object v7, v13

    move-object v13, v8

    move-object/from16 v8, v16

    move-object/from16 v16, v5

    .line 15
    :try_start_c
    iget-object v5, v7, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;

    .line 16
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    move-result v5
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_5

    move/from16 p6, v3

    const-wide/16 v2, 0x0

    if-eqz v5, :cond_11

    .line 17
    :try_start_d
    iget-object v0, v7, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    invoke-virtual {v4}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    move-result-object v5
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_6

    move-object/from16 p0, v0

    move-object/from16 p3, v5

    move-object/from16 p4, v8

    move-object/from16 p5, v10

    move-object/from16 p2, v12

    move-object/from16 p1, v14

    :try_start_e
    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->createLicenseSessionData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/foothill/javanative/SVFootHillPKeyJNI$SVFootHillPKeyPtr;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_7

    move-object/from16 v12, p2

    move-object/from16 v10, p5

    .line 18
    :try_start_f
    invoke-virtual {v4, v2, v3}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copyWithSourceReleaseTime(J)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    move-result-object v0

    goto/16 :goto_10

    :catch_6
    move-exception v0

    :goto_b
    move/from16 v3, p6

    goto/16 :goto_14

    :catch_7
    move-exception v0

    move-object/from16 v12, p2

    move-object/from16 v10, p5

    goto :goto_b

    .line 19
    :cond_11
    iget-object v5, v7, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    invoke-virtual {v4}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v8, v10, v2}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->isLicenseSessionDataAvailable(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_14

    if-eqz p0, :cond_12

    const/4 v15, 0x1

    goto :goto_c

    :cond_12
    const/4 v15, 0x0

    .line 20
    :goto_c
    iput-object v7, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$0:Ljava/lang/Object;

    iput-object v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$1:Ljava/lang/Object;

    iput-object v9, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$2:Ljava/lang/Object;

    iput-object v10, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$3:Ljava/lang/Object;

    iput-object v11, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$4:Ljava/lang/Object;

    iput-object v12, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$5:Ljava/lang/Object;

    iput-object v13, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$6:Ljava/lang/Object;

    iput-object v8, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$7:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->L$8:Ljava/lang/Object;
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_6

    move/from16 v3, p6

    :try_start_10
    iput-boolean v3, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->Z$0:Z

    const/4 v2, 0x3

    iput v2, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$provisionLicenseKey$1;->label:I

    move-object/from16 v17, v6

    invoke-direct/range {v7 .. v17}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->prepareLicenseKeyData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v2
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_5

    if-ne v2, v0, :cond_13

    :goto_d
    return-object v0

    :cond_13
    move-object v8, v1

    move-object v0, v2

    move v1, v3

    move-object v6, v7

    move-object v7, v9

    .line 21
    :goto_e
    :try_start_11
    check-cast v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 22
    iget-object v1, v6, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->TAG:Ljava/lang/String;
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_4

    return-object v0

    :cond_14
    move/from16 v3, p6

    const-wide/16 v5, 0x0

    .line 23
    :try_start_12
    invoke-virtual {v4, v5, v6}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copyWithSourceReleaseTime(J)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    move-result-object v0

    .line 24
    iget-object v2, v7, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_15

    .line 25
    invoke-direct {v7, v15, v10}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_f

    .line 26
    :cond_15
    invoke-direct {v7, v8, v10}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->composeLicenseDataMapKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 27
    :goto_f
    iget-object v4, v7, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v4, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_5

    :goto_10
    return-object v0

    :catch_8
    move-exception v0

    :goto_11
    move-object v7, v1

    move-object v10, v2

    move-object v13, v5

    move-object v1, v11

    move-object v9, v12

    move-object v11, v3

    move-object v12, v4

    move v3, v14

    goto :goto_14

    :catch_9
    move-exception v0

    :goto_12
    move/from16 v14, p8

    goto :goto_11

    :catch_a
    move-exception v0

    :goto_13
    move-object/from16 v12, p2

    goto :goto_12

    :catch_b
    move-exception v0

    move-object/from16 v11, p1

    goto :goto_13

    .line 28
    :goto_14
    instance-of v2, v0, Ljava/util/concurrent/CancellationException;

    if-nez v2, :cond_19

    .line 29
    iget-object v2, v7, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    const-string v4, "provisionLicenseKey() error occurred. assetId: "

    const-string v5, ", licenseKeyUri: "

    const-string v6, ", licenseServerUrl: "

    .line 30
    invoke-static {v4, v1, v5, v10, v6}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 31
    const-string v4, ", keyServerProtocol: "

    const-string v5, ", certificateUrl: "

    .line 32
    invoke-static {v1, v9, v4, v11, v5}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    const-string v4, ", keyVersion: "

    const-string v5, ", ignoreCache: "

    .line 34
    invoke-static {v1, v13, v4, v12, v5}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, ", exception: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", LeaseManagerInformation: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 36
    instance-of v2, v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    if-eqz v2, :cond_17

    move-object v3, v0

    check-cast v3, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;->getErrorCode()I

    move-result v3

    const/16 v4, -0x54

    if-eq v3, v4, :cond_16

    goto :goto_15

    .line 37
    :cond_16
    new-instance v2, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v3, "Could not fetch license key data due to upstream error: "

    const-string v4, ". Extra error info: "

    .line 38
    invoke-static {v3, v0, v4, v1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x4

    const/4 v3, 0x0

    const/16 v4, -0x54

    const/4 v5, 0x0

    move-object/from16 p2, v0

    move/from16 p4, v1

    move-object/from16 p0, v2

    move-object/from16 p5, v3

    move/from16 p1, v4

    move-object/from16 p3, v5

    .line 39
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    move-object/from16 v0, p0

    .line 40
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 41
    throw v0

    :cond_17
    :goto_15
    if-eqz v2, :cond_18

    .line 42
    throw v0

    .line 43
    :cond_18
    new-instance v0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    const-string v2, "Error provisioning license key. "

    .line 44
    invoke-static {v2, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x4

    const/4 v3, 0x0

    const/4 v4, -0x1

    const/4 v5, 0x0

    move-object/from16 p0, v0

    move-object/from16 p2, v1

    move/from16 p4, v2

    move-object/from16 p5, v3

    move/from16 p1, v4

    move-object/from16 p3, v5

    .line 45
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    throw v0

    .line 46
    :cond_19
    throw v0
.end method

.method public release()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->destroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->release()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyServerUrl:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method

.method public releaseSource(Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "assetId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    move v2, v1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/lang/String;

    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    .line 38
    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 43
    .line 44
    if-nez v4, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-static {v3, p1, v1}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_0

    .line 52
    .line 53
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 54
    .line 55
    .line 56
    move-result-wide v5

    .line 57
    invoke-virtual {v4, v5, v6}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copyWithSourceReleaseTime(J)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 62
    .line 63
    invoke-interface {v4, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    if-nez v2, :cond_3

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->footHillLibraryPtr:Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;->clear(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return-void
.end method

.method public saveInitAssetUrls(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyServerUrl:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetCertificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->radioCertificateUrl:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyServerUrl:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    iget-object v5, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->certificateUrlToCertificateData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 16
    .line 17
    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    iget-object v6, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 22
    .line 23
    invoke-virtual {v6}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    iget-object v7, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->assetIdLicenseKeyUriToLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 28
    .line 29
    invoke-virtual {v7}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    iget-object v8, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 34
    .line 35
    invoke-virtual {v8}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    iget-object v9, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->expiredLicenseKeyHashToNewLicenseKeyData:Ljava/util/concurrent/ConcurrentHashMap;

    .line 40
    .line 41
    invoke-virtual {v9}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    iget-object v10, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 46
    .line 47
    invoke-interface {v10}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->getCurrentLeaseInformation()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 52
    .line 53
    invoke-interface {p0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->deviceHasOfflineSlot()Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    const-string v11, " assetCertificateUrl: "

    .line 58
    .line 59
    const-string v12, " radioCertificateUrl: "

    .line 60
    .line 61
    const-string v13, "sharedLicenseKeyServerUrl: "

    .line 62
    .line 63
    invoke-static {v11, v0, v12, v1, v13}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v1, "sharedLicenseKeyUri: "

    .line 68
    .line 69
    const-string v11, "certificateUrlToCertificateData.size: "

    .line 70
    .line 71
    invoke-static {v0, v2, v1, v3, v11}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v1, "certificateUrlToCertificateData.keys: "

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v1, "assetIdLicenseKeyUriToLicenseKeyData.size: "

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, "assetIdLicenseKeyUriToLicenseKeyData.keys: "

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v1, "expiredLicenseKeyHashToNewLicenseKeyData.size: "

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v1, "expiredLicenseKeyHashToNewLicenseKeyData.keys: "

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v1, "offlineSlot: "

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0
.end method
