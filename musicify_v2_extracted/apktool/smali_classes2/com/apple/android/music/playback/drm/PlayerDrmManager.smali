.class public final Lcom/apple/android/music/playback/drm/PlayerDrmManager;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;
.implements Landroid/os/Handler$Callback;
.implements Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;,
        Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;,
        Lcom/apple/android/music/playback/drm/PlayerDrmManager$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u0008\n\u0002\u0008*\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002wxB/\u0008\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001a2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001b\u0010\"\u001a\u0004\u0018\u00010!2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&JU\u0010.\u001a\u00020!2\u0008\u0010\'\u001a\u0004\u0018\u00010\u001d2\u0008\u0010(\u001a\u0004\u0018\u00010\u001d2\u0008\u0010)\u001a\u0004\u0018\u00010\u001d2\u0008\u0010*\u001a\u0004\u0018\u00010\u001d2\u0008\u0010+\u001a\u0004\u0018\u00010\u001d2\u0008\u0010,\u001a\u0004\u0018\u00010\u001d2\u0008\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u0019\u00100\u001a\u00020\u00102\u0008\u0010\'\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u00080\u00101J\u0019\u00102\u001a\u00020\u00102\u0008\u0010\'\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u00082\u00101J\u000f\u00103\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00085\u00104J!\u00109\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\u0008\u00108\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u00089\u0010:J\u000f\u0010;\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008=\u00104J\u000f\u0010>\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008>\u00104J\u001f\u0010@\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008@\u0010AJK\u0010C\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010\'\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d2\n\u0008\u0002\u0010B\u001a\u0004\u0018\u00010!H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u000f\u0010E\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008E\u00104J\u000f\u0010F\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008F\u00104J\u000f\u0010G\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008G\u00104J\u0017\u0010I\u001a\u00020\u00102\u0006\u0010H\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008I\u0010JJ\u0017\u0010L\u001a\u00020\u00102\u0006\u0010K\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010N\u001a\u00020\u00102\u0006\u0010\'\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008N\u00101JK\u0010O\u001a\u00020\u001a2\u0008\u0010(\u001a\u0004\u0018\u00010\u001d2\u0008\u0010)\u001a\u0004\u0018\u00010\u001d2\u0008\u0010\'\u001a\u0004\u0018\u00010\u001d2\u0008\u0010*\u001a\u0004\u0018\u00010\u001d2\u0008\u0010+\u001a\u0004\u0018\u00010\u001d2\u0008\u0010,\u001a\u0004\u0018\u00010\u001dH\u0002\u00a2\u0006\u0004\u0008O\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010RR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010TR\u001c\u0010V\u001a\n U*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0014\u0010X\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0014\u0010Z\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008Z\u0010YR\u0014\u0010[\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008[\u0010YR\u0014\u0010\\\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\\\u0010YR\u0014\u0010]\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008]\u0010YR\u0014\u0010^\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008^\u0010YR\u0014\u0010_\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008_\u0010YR\u0014\u0010`\u001a\u0002068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008`\u0010YR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008e\u0010fR\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u001e\u0010n\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010m8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010m8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008p\u0010oR\u0016\u0010q\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008q\u0010rR\u001a\u0010u\u001a\u0008\u0012\u0004\u0012\u00020t0s8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008u\u0010v\u00a8\u0006y"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/PlayerDrmManager;",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;",
        "Landroid/os/Handler$Callback;",
        "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;",
        "leaseManager",
        "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;",
        "playbackStoreConfiguration",
        "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;",
        "drmSession",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;)V",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;",
        "listener",
        "",
        "addLicenseKeyListener",
        "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V",
        "removeLicenseKeyListener",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;",
        "addStatusListener",
        "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;)V",
        "removeStatusListener",
        "Landroid/os/Message;",
        "msg",
        "",
        "handleMessage",
        "(Landroid/os/Message;)Z",
        "",
        "key",
        "hasNewLicense",
        "(Ljava/lang/String;)Z",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "obtainNewLicense",
        "(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;",
        "currentStatus",
        "()Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;",
        "assetId",
        "licenseServerUrl",
        "licenseKeyUri",
        "keyServerProtocol",
        "keyVersion",
        "certificateUrl",
        "licenseKeyDir",
        "provisionKey",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "acquireSource",
        "(Ljava/lang/String;)V",
        "releaseSource",
        "release",
        "()V",
        "onLeaseAcquired",
        "",
        "errorCode",
        "errorMessage",
        "onLeaseErrorCondition",
        "(ILjava/lang/String;)V",
        "toString",
        "()Ljava/lang/String;",
        "initializeDrm",
        "populateAssetUrlsFromStoreConfiguration",
        "keyFormatVersion",
        "enqueueCertificateDataRequest",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "previousLicenseKeyData",
        "enqueueLicenseKeyRequest",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V",
        "prepareRequestQueueInternal",
        "checkDecryptionKeysExpiryInternal",
        "completeInitializationInternal",
        "status",
        "updateDrmStateListeners",
        "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;)V",
        "licenseKeyData",
        "updateLicenseKeyListeners",
        "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V",
        "releaseSourceInternal",
        "isInvalidKeyProvisioningParams",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;",
        "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;",
        "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "MESSAGE_INITIALIZE",
        "I",
        "MESSAGE_INITIALIZATION_COMPLETE",
        "MESSAGE_PREPARE_REQUEST_QUEUE",
        "MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK",
        "MESSAGE_REQUEST_EXECUTOR",
        "MESSAGE_RELEASE_SOURCE",
        "REQUEST_QUEUE_CHECK_INTERVAL_MS",
        "LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS",
        "Landroid/os/HandlerThread;",
        "drmHandlerThread",
        "Landroid/os/HandlerThread;",
        "Landroid/os/Handler;",
        "drmHandler",
        "Landroid/os/Handler;",
        "LNj/i0;",
        "dispatcher",
        "LNj/i0;",
        "LNj/G;",
        "coroutineScope",
        "LNj/G;",
        "",
        "licenseKeyListeners",
        "Ljava/util/List;",
        "statusListeners",
        "drmManagerStatus",
        "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;",
        "Ljava/util/concurrent/ConcurrentLinkedDeque;",
        "Lcom/apple/android/music/playback/drm/model/DrmRequest;",
        "requestQueue",
        "Ljava/util/concurrent/ConcurrentLinkedDeque;",
        "CertificateDataRequest",
        "LicenseKeyRequest",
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
.field private final LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS:I

.field private final MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK:I

.field private final MESSAGE_INITIALIZATION_COMPLETE:I

.field private final MESSAGE_INITIALIZE:I

.field private final MESSAGE_PREPARE_REQUEST_QUEUE:I

.field private final MESSAGE_RELEASE_SOURCE:I

.field private final MESSAGE_REQUEST_EXECUTOR:I

.field private final REQUEST_QUEUE_CHECK_INTERVAL_MS:I

.field private final TAG:Ljava/lang/String;

.field private final coroutineScope:LNj/G;

.field private final dispatcher:LNj/i0;

.field private final drmHandler:Landroid/os/Handler;

.field private final drmHandlerThread:Landroid/os/HandlerThread;

.field private drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

.field private final drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

.field private final leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

.field private licenseKeyListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;",
            ">;"
        }
    .end annotation
.end field

.field private final playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentLinkedDeque<",
            "Lcom/apple/android/music/playback/drm/model/DrmRequest;",
            ">;"
        }
    .end annotation
.end field

.field private statusListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 8

    .line 1
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0xe

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;)V
    .locals 8

    .line 2
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V
    .locals 8

    .line 3
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "playbackStoreConfiguration"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;)V
    .locals 8

    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leaseManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "playbackStoreConfiguration"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "drmSession"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 7
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 8
    iput-object p4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 9
    const-string p1, "PlayerDrmManager"

    iput-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->TAG:Ljava/lang/String;

    const/4 p1, 0x1

    .line 10
    iput p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_INITIALIZE:I

    const/4 p3, 0x2

    .line 11
    iput p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_INITIALIZATION_COMPLETE:I

    const/4 p3, 0x3

    .line 12
    iput p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_PREPARE_REQUEST_QUEUE:I

    const/4 p3, 0x4

    .line 13
    iput p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK:I

    const/4 p3, 0x5

    .line 14
    iput p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_REQUEST_EXECUTOR:I

    const/4 p4, 0x6

    .line 15
    iput p4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_RELEASE_SOURCE:I

    const/16 p4, 0x1388

    .line 16
    iput p4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->REQUEST_QUEUE_CHECK_INTERVAL_MS:I

    const/16 p4, 0x2710

    .line 17
    iput p4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS:I

    .line 18
    new-instance p4, Landroid/os/HandlerThread;

    const-string v0, "PlayerDrmManagerHandlerThread"

    invoke-direct {p4, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandlerThread:Landroid/os/HandlerThread;

    .line 19
    new-instance v1, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v7, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v7, p3}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    const/4 v3, 0x2

    const-wide/16 v4, 0x0

    const/4 v2, 0x1

    invoke-direct/range {v1 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    .line 20
    new-instance p3, LNj/j0;

    invoke-direct {p3, v1}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 21
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->dispatcher:LNj/i0;

    .line 22
    invoke-static {}, LGj/p;->c()LNj/L0;

    move-result-object v0

    invoke-virtual {p3, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    move-result-object p3

    .line 23
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    new-instance v1, Lcom/apple/android/music/playback/drm/PlayerDrmManager$special$$inlined$CoroutineExceptionHandler$1;

    invoke-direct {v1, v0, p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$special$$inlined$CoroutineExceptionHandler$1;-><init>(LNj/D$a;Lcom/apple/android/music/playback/drm/PlayerDrmManager;)V

    .line 24
    invoke-interface {p3, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    move-result-object p3

    invoke-static {p3}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object p3

    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->coroutineScope:LNj/G;

    .line 25
    sget-object p3, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->IDLE:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 26
    new-instance p3, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-direct {p3}, Ljava/util/concurrent/ConcurrentLinkedDeque;-><init>()V

    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 27
    invoke-interface {p2, p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->addListener(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V

    .line 28
    invoke-virtual {p4}, Ljava/lang/Thread;->start()V

    .line 29
    new-instance p2, Landroid/os/Handler;

    invoke-virtual {p4}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p2, p3, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 30
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;ILkotlin/jvm/internal/g;)V
    .locals 16

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    .line 31
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V

    move-object v9, v1

    goto :goto_0

    :cond_0
    move-object/from16 v9, p2

    :goto_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    .line 32
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object/from16 v0, p3

    :goto_1
    and-int/lit8 v1, p5, 0x8

    if-eqz v1, :cond_2

    .line 33
    new-instance v7, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    const/16 v14, 0x3c

    const/4 v15, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object/from16 v8, p1

    invoke-direct/range {v7 .. v15}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V

    :goto_2
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    goto :goto_3

    :cond_2
    move-object/from16 v7, p4

    goto :goto_2

    .line 34
    :goto_3
    invoke-direct {v1, v2, v9, v0, v7}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;)V

    return-void
.end method

.method public static final synthetic access$getCoroutineScope$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->coroutineScope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getDrmHandler$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getDrmManagerStatus$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getDrmSession$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMESSAGE_INITIALIZATION_COMPLETE$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_INITIALIZATION_COMPLETE:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getMESSAGE_INITIALIZE$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_INITIALIZE:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getPlaybackStoreConfiguration$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isInvalidKeyProvisioningParams(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->isInvalidKeyProvisioningParams(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$populateAssetUrlsFromStoreConfiguration(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->populateAssetUrlsFromStoreConfiguration()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$updateLicenseKeyListeners(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->updateLicenseKeyListeners(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final checkDecryptionKeysExpiryInternal()V
    .locals 11

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 6
    .line 7
    invoke-interface {v2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->checkExpiredDecryptionKeys()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 8
    .line 9
    .line 10
    move-result-object v10

    .line 11
    if-eqz v10, :cond_0

    .line 12
    .line 13
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getServerUrl()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyUri()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getAssetId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyServerProtocol()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getCertificateUrl()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v8

    .line 36
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKeyFormatVersion()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    move-object v3, p0

    .line 41
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->enqueueLicenseKeyRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object v3, p0

    .line 46
    :goto_0
    iget-object p0, v3, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 47
    .line 48
    iget v2, v3, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK:I

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 51
    .line 52
    .line 53
    iget-object p0, v3, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 54
    .line 55
    iget v2, v3, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK:I

    .line 56
    .line 57
    iget v3, v3, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS:I

    .line 58
    .line 59
    int-to-long v3, v3

    .line 60
    add-long/2addr v0, v3

    .line 61
    invoke-virtual {p0, v2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageAtTime(IJ)Z

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method private final completeInitializationInternal()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasInitAssetUrls()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 10
    .line 11
    const-string v1, "https://s.mzstatic.com/skdtool_2021_certbundle.bin"

    .line 12
    .line 13
    const-string v2, "1"

    .line 14
    .line 15
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasValidCertificateData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->getSharedLicenseKeyUri()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    const-string v1, ""

    .line 30
    .line 31
    :cond_0
    const/4 v2, 0x0

    .line 32
    const-string v3, "0"

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    invoke-interface {v0, v3, v1, v2, v4}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasValidLocalLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v4, 0x0

    .line 43
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 44
    .line 45
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 51
    .line 52
    sget-object v1, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->RELEASED:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 53
    .line 54
    if-eq v0, v1, :cond_2

    .line 55
    .line 56
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->READY:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 60
    .line 61
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 62
    .line 63
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->updateDrmStateListeners(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method private final enqueueCertificateDataRequest(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/util/concurrent/ConcurrentLinkedDeque;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final enqueueLicenseKeyRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object v7, p6

    .line 10
    move-object/from16 v8, p7

    .line 11
    .line 12
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/util/concurrent/ConcurrentLinkedDeque;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic enqueueLicenseKeyRequest$default(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILjava/lang/Object;)V
    .locals 9

    .line 1
    and-int/lit8 v0, p8, 0x40

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    move-object v8, v0

    .line 7
    :goto_0
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move-object v7, p6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    move-object/from16 v8, p7

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :goto_1
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->enqueueLicenseKeyRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private final initializeDrm()V
    .locals 11

    .line 1
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->INITIALIZING:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->getAssetCertificateUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v6

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->getRadioCertificateUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->getSharedLicenseKeyServerUrl()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 24
    .line 25
    invoke-interface {v1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->getSharedLicenseKeyUri()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz v6, :cond_3

    .line 31
    .line 32
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_3

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_3

    .line 53
    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 63
    .line 64
    const-string v5, "1"

    .line 65
    .line 66
    invoke-interface {v4, v6, v5}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasValidCertificateData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-nez v4, :cond_0

    .line 71
    .line 72
    invoke-direct {p0, v6, v5}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->enqueueCertificateDataRequest(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_0
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 76
    .line 77
    invoke-interface {v4, v0, v5}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasValidCertificateData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_1

    .line 82
    .line 83
    invoke-direct {p0, v0, v5}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->enqueueCertificateDataRequest(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 87
    .line 88
    const-string v4, "0"

    .line 89
    .line 90
    const/4 v5, 0x1

    .line 91
    invoke-interface {v0, v4, v3, v1, v5}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasValidLocalLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_2

    .line 96
    .line 97
    const/16 v9, 0x40

    .line 98
    .line 99
    const/4 v10, 0x0

    .line 100
    const-string v4, "0"

    .line 101
    .line 102
    const-string v5, "simplified"

    .line 103
    .line 104
    const-string v7, "1"

    .line 105
    .line 106
    const/4 v8, 0x0

    .line 107
    move-object v1, p0

    .line 108
    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->enqueueLicenseKeyRequest$default(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_2
    move-object v1, p0

    .line 113
    :goto_0
    sget-object p0, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->INITIALIZED:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 114
    .line 115
    iput-object p0, v1, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 116
    .line 117
    iget-object p0, v1, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 118
    .line 119
    iget v0, v1, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_PREPARE_REQUEST_QUEUE:I

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 126
    .line 127
    .line 128
    iget-object p0, v1, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 129
    .line 130
    iget v0, v1, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK:I

    .line 131
    .line 132
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_3
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmInitializationException;

    .line 141
    .line 142
    const-string v4, "Invalid DRM Authority Urls. assetCertificateUrl url: "

    .line 143
    .line 144
    const-string v5, ", radioCertificateUrl: "

    .line 145
    .line 146
    const-string v7, ", licenseServerUrl: "

    .line 147
    .line 148
    invoke-static {v4, v6, v5, v0, v7}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    const-string v4, ", sharedLicenseKeyUri: "

    .line 153
    .line 154
    invoke-static {v0, v2, v4, v3}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const/4 v2, 0x2

    .line 159
    invoke-direct {p0, v0, v1, v2, v1}, Lcom/apple/android/music/playback/drm/exceptions/DrmInitializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 160
    .line 161
    .line 162
    throw p0
.end method

.method private final isInvalidKeyProvisioningParams(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-eqz p2, :cond_6

    .line 11
    .line 12
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-eqz p3, :cond_6

    .line 20
    .line 21
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    if-eqz p4, :cond_6

    .line 29
    .line 30
    invoke-interface {p4}, Ljava/lang/CharSequence;->length()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_3

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    if-eqz p5, :cond_6

    .line 38
    .line 39
    invoke-interface {p5}, Ljava/lang/CharSequence;->length()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_4

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_4
    if-eqz p6, :cond_6

    .line 47
    .line 48
    invoke-interface {p6}, Ljava/lang/CharSequence;->length()I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-nez p0, :cond_5

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_5
    const/4 p0, 0x0

    .line 56
    return p0

    .line 57
    :cond_6
    :goto_0
    const/4 p0, 0x1

    .line 58
    return p0
.end method

.method private final populateAssetUrlsFromStoreConfiguration()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isEnhancedAudioEnabled()Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isEnhancedAudioEnabled()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-string v1, "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 30
    .line 31
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getCertificateUrl()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 36
    .line 37
    invoke-interface {v2}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getLicenseServerUrl()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    iget-object v3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 42
    .line 43
    invoke-interface {v3}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getSharedLicenseKeyUri()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 48
    .line 49
    invoke-interface {p0, v0, v1, v2, v3}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->saveInitAssetUrls(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 54
    .line 55
    const-string v0, "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"

    .line 56
    .line 57
    const-string v2, "skd://itunes.apple.com/P000000000/s1/e1"

    .line 58
    .line 59
    const-string v3, "https://s.mzstatic.com/skdtool_2021_certbundle.bin"

    .line 60
    .line 61
    invoke-interface {p0, v3, v1, v0, v2}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->saveInitAssetUrls(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method private final prepareRequestQueueInternal()V
    .locals 8

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedDeque;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const-string v3, "iterator(...)"

    .line 12
    .line 13
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_4

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/apple/android/music/playback/drm/model/DrmRequest;

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getRequestStatus()Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    sget-object v5, Lcom/apple/android/music/playback/drm/PlayerDrmManager$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    aget v4, v5, v4

    .line 39
    .line 40
    const/4 v5, 0x1

    .line 41
    if-eq v4, v5, :cond_3

    .line 42
    .line 43
    const/4 v5, 0x2

    .line 44
    if-eq v4, v5, :cond_0

    .line 45
    .line 46
    const/4 v5, 0x3

    .line 47
    if-eq v4, v5, :cond_2

    .line 48
    .line 49
    const/4 v5, 0x4

    .line 50
    if-ne v4, v5, :cond_1

    .line 51
    .line 52
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 53
    .line 54
    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentLinkedDeque;->remove(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->canRetry()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_0

    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getErrorCount()I

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getRetryDelayMs()J

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getErrorCause()Ljava/lang/Throwable;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 77
    .line 78
    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentLinkedDeque;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    new-instance p0, Lai/n;

    .line 83
    .line 84
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 85
    .line 86
    .line 87
    throw p0

    .line 88
    :cond_2
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 89
    .line 90
    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentLinkedDeque;->remove(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    new-instance v4, Landroid/os/Message;

    .line 95
    .line 96
    invoke-direct {v4}, Landroid/os/Message;-><init>()V

    .line 97
    .line 98
    .line 99
    iget v5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_REQUEST_EXECUTOR:I

    .line 100
    .line 101
    iput v5, v4, Landroid/os/Message;->what:I

    .line 102
    .line 103
    iput-object v3, v4, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 104
    .line 105
    iget-object v5, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 106
    .line 107
    invoke-virtual {v3}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getRetryDelayMs()J

    .line 108
    .line 109
    .line 110
    move-result-wide v6

    .line 111
    invoke-virtual {v5, v4, v6, v7}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_4
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 116
    .line 117
    iget v3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_PREPARE_REQUEST_QUEUE:I

    .line 118
    .line 119
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 120
    .line 121
    .line 122
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 123
    .line 124
    iget v3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_PREPARE_REQUEST_QUEUE:I

    .line 125
    .line 126
    iget p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->REQUEST_QUEUE_CHECK_INTERVAL_MS:I

    .line 127
    .line 128
    int-to-long v4, p0

    .line 129
    add-long/2addr v0, v4

    .line 130
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->sendEmptyMessageAtTime(IJ)Z

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method private final releaseSourceInternal(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedDeque;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "iterator(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/apple/android/music/playback/drm/model/DrmRequest;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 35
    .line 36
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentLinkedDeque;->remove(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 41
    .line 42
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->releaseSource(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private final updateDrmStateListeners(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->statusListeners:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;->onDrmStatusChanged(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method private final updateLicenseKeyListeners(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->licenseKeyListeners:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;->onKeyRefreshed(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public acquireSource(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public declared-synchronized addLicenseKeyListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->licenseKeyListeners:Ljava/util/List;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->licenseKeyListeners:Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    if-nez p1, :cond_1

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :cond_1
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->licenseKeyListeners:Ljava/util/List;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    :cond_2
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 30
    throw p1
.end method

.method public addStatusListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->statusListeners:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->statusListeners:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->statusListeners:Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 23
    .line 24
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;->onDrmStatusChanged(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public currentStatus()Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    const-string v0, "msg"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    :try_start_0
    iget v1, p1, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_INITIALIZE:I

    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    const/4 v4, 0x0

    .line 13
    if-ne v1, v2, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 16
    .line 17
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lcom/apple/android/music/playback/player/PlayerDrmConfigurator;->configureDrm(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 25
    .line 26
    invoke-interface {v1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasInitAssetUrls()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->populateAssetUrlsFromStoreConfiguration()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p0

    .line 37
    goto :goto_2

    .line 38
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 39
    .line 40
    invoke-interface {v1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isConfigurationReady()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->coroutineScope:LNj/G;

    .line 47
    .line 48
    new-instance v2, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;

    .line 49
    .line 50
    invoke-direct {v2, p0, v4}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Lkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v1, v4, v4, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->initializeDrm()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :cond_2
    iget v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_INITIALIZATION_COMPLETE:I

    .line 62
    .line 63
    if-ne v1, v2, :cond_3

    .line 64
    .line 65
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->completeInitializationInternal()V

    .line 66
    .line 67
    .line 68
    return v0

    .line 69
    :cond_3
    iget v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_PREPARE_REQUEST_QUEUE:I

    .line 70
    .line 71
    if-ne v1, v2, :cond_4

    .line 72
    .line 73
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->prepareRequestQueueInternal()V

    .line 74
    .line 75
    .line 76
    return v0

    .line 77
    :cond_4
    iget v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK:I

    .line 78
    .line 79
    if-ne v1, v2, :cond_5

    .line 80
    .line 81
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->checkDecryptionKeysExpiryInternal()V

    .line 82
    .line 83
    .line 84
    return v0

    .line 85
    :cond_5
    iget v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_REQUEST_EXECUTOR:I

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    if-ne v1, v2, :cond_8

    .line 89
    .line 90
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 91
    .line 92
    instance-of v2, v1, Lcom/apple/android/music/playback/drm/model/DrmRequest;

    .line 93
    .line 94
    if-eqz v2, :cond_6

    .line 95
    .line 96
    check-cast v1, Lcom/apple/android/music/playback/drm/model/DrmRequest;

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_6
    move-object v1, v4

    .line 100
    :goto_1
    if-nez v1, :cond_7

    .line 101
    .line 102
    return v5

    .line 103
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->coroutineScope:LNj/G;

    .line 104
    .line 105
    new-instance v2, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$2;

    .line 106
    .line 107
    invoke-direct {v2, v1, v4}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$2;-><init>(Lcom/apple/android/music/playback/drm/model/DrmRequest;Lkotlin/coroutines/Continuation;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0, v4, v4, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 111
    .line 112
    .line 113
    return v0

    .line 114
    :cond_8
    iget v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_RELEASE_SOURCE:I

    .line 115
    .line 116
    if-ne v1, v2, :cond_b

    .line 117
    .line 118
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 119
    .line 120
    instance-of v2, v1, Ljava/lang/String;

    .line 121
    .line 122
    if-eqz v2, :cond_9

    .line 123
    .line 124
    move-object v4, v1

    .line 125
    check-cast v4, Ljava/lang/String;

    .line 126
    .line 127
    :cond_9
    if-nez v4, :cond_a

    .line 128
    .line 129
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    return v5

    .line 133
    :cond_a
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->releaseSourceInternal(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 134
    .line 135
    .line 136
    return v0

    .line 137
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    :cond_b
    return v0
.end method

.method public hasNewLicense(Ljava/lang/String;)Z
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->hasNewLicense(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->obtainNewLicense(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public onLeaseAcquired()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->completeInitializationInternal()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedDeque;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "iterator(...)"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/apple/android/music/playback/drm/model/DrmRequest;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getErrorCause()Ljava/lang/Throwable;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getRequestStatus()Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sget-object v3, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->ERROR:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 36
    .line 37
    if-ne v2, v3, :cond_0

    .line 38
    .line 39
    instance-of v2, v1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    check-cast v1, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;->getErrorCode()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const/16 v2, -0x54

    .line 50
    .line 51
    if-ne v1, v2, :cond_0

    .line 52
    .line 53
    sget-object v1, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->NOT_STARTED:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    return-void
.end method

.method public onLeaseErrorCondition(ILjava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public provisionKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;,
            Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;,
            Lcom/apple/android/music/playback/drm/exceptions/DrmInitializationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->RELEASED:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 4
    .line 5
    const/4 v7, 0x2

    .line 6
    const/4 v10, 0x0

    .line 7
    if-eq v0, v1, :cond_8

    .line 8
    .line 9
    if-eqz p1, :cond_7

    .line 10
    .line 11
    if-eqz p2, :cond_6

    .line 12
    .line 13
    if-eqz p3, :cond_5

    .line 14
    .line 15
    if-eqz p4, :cond_4

    .line 16
    .line 17
    if-eqz p5, :cond_3

    .line 18
    .line 19
    if-eqz p6, :cond_2

    .line 20
    .line 21
    move-object v0, p0

    .line 22
    move-object v3, p1

    .line 23
    move-object v1, p2

    .line 24
    move-object/from16 v2, p3

    .line 25
    .line 26
    move-object/from16 v4, p4

    .line 27
    .line 28
    move-object/from16 v5, p5

    .line 29
    .line 30
    move-object/from16 v6, p6

    .line 31
    .line 32
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->isInvalidKeyProvisioningParams(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    const-string v11, ", licenseKeyUri: "

    .line 37
    .line 38
    if-nez v8, :cond_1

    .line 39
    .line 40
    iget-object v12, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->coroutineScope:LNj/G;

    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    move-object v1, p0

    .line 46
    move-object v2, p1

    .line 47
    move-object v3, p2

    .line 48
    move-object/from16 v4, p3

    .line 49
    .line 50
    move-object/from16 v5, p4

    .line 51
    .line 52
    move-object/from16 v6, p5

    .line 53
    .line 54
    move-object/from16 v7, p6

    .line 55
    .line 56
    move-object/from16 v8, p7

    .line 57
    .line 58
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    move-object p2, v0

    .line 62
    const/4 v1, 0x3

    .line 63
    invoke-static {v12, v10, v10, p2, v1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :try_start_0
    new-instance v1, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$licenseKeyData$1;

    .line 68
    .line 69
    invoke-direct {v1, p2, v10}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$provisionKey$licenseKeyData$1;-><init>(LNj/N;Lkotlin/coroutines/Continuation;)V

    .line 70
    .line 71
    .line 72
    sget-object p2, Lei/f;->a:Lei/f;

    .line 73
    .line 74
    invoke-static {p2, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    check-cast p2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->updateLicenseKeyListeners(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 84
    .line 85
    sget-object v1, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->READY:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 86
    .line 87
    if-eq p1, v1, :cond_0

    .line 88
    .line 89
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 90
    .line 91
    iget p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_INITIALIZATION_COMPLETE:I

    .line 92
    .line 93
    invoke-virtual {p1, p0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 94
    .line 95
    .line 96
    :cond_0
    return-object p2

    .line 97
    :catch_0
    move-exception v0

    .line 98
    move-object p0, v0

    .line 99
    new-instance p2, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 100
    .line 101
    const-string v0, "provisionKey() cancellation exception for assetId: "

    .line 102
    .line 103
    invoke-static {v0, p1, v11, v4}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const/4 v0, 0x0

    .line 108
    const/4 v1, 0x0

    .line 109
    const/4 v2, 0x1

    .line 110
    move-object/from16 p4, p0

    .line 111
    .line 112
    move-object/from16 p3, p1

    .line 113
    .line 114
    move-object p1, p2

    .line 115
    move-object/from16 p6, v0

    .line 116
    .line 117
    move p2, v1

    .line 118
    move/from16 p5, v2

    .line 119
    .line 120
    invoke-direct/range {p1 .. p6}, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 121
    .line 122
    .line 123
    throw p1

    .line 124
    :cond_1
    move-object/from16 v4, p3

    .line 125
    .line 126
    move-object/from16 v5, p4

    .line 127
    .line 128
    move-object/from16 v6, p5

    .line 129
    .line 130
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 131
    .line 132
    const-string v0, "Invalid provisioning parameters. licenseServerUrl: "

    .line 133
    .line 134
    const-string v3, ", assetId: "

    .line 135
    .line 136
    invoke-static {v0, p2, v11, v4, v3}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    const-string v0, ", keyServerProtocol: "

    .line 141
    .line 142
    const-string v1, ", keyVersion: "

    .line 143
    .line 144
    invoke-static {p2, p1, v0, v5, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-direct {p0, p1, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 155
    .line 156
    .line 157
    throw p0

    .line 158
    :cond_2
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 159
    .line 160
    const-string p1, "certificateUrl is null"

    .line 161
    .line 162
    invoke-direct {p0, p1, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 163
    .line 164
    .line 165
    throw p0

    .line 166
    :cond_3
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 167
    .line 168
    const-string p1, "keyVersion is null"

    .line 169
    .line 170
    invoke-direct {p0, p1, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 171
    .line 172
    .line 173
    throw p0

    .line 174
    :cond_4
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 175
    .line 176
    const-string p1, "keyServerProtocol is null"

    .line 177
    .line 178
    invoke-direct {p0, p1, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 179
    .line 180
    .line 181
    throw p0

    .line 182
    :cond_5
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 183
    .line 184
    const-string p1, "licenseKeyUri is null"

    .line 185
    .line 186
    invoke-direct {p0, p1, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 187
    .line 188
    .line 189
    throw p0

    .line 190
    :cond_6
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 191
    .line 192
    const-string p1, "licenseServerUrl is null"

    .line 193
    .line 194
    invoke-direct {p0, p1, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 195
    .line 196
    .line 197
    throw p0

    .line 198
    :cond_7
    new-instance p0, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;

    .line 199
    .line 200
    const-string p1, "assetId is null"

    .line 201
    .line 202
    invoke-direct {p0, p1, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 203
    .line 204
    .line 205
    throw p0

    .line 206
    :cond_8
    new-instance p1, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    const-string p2, "provisionKey() ERROR drmManager has been released! "

    .line 209
    .line 210
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    new-instance p1, Lcom/apple/android/music/playback/drm/exceptions/DrmInitializationException;

    .line 221
    .line 222
    invoke-direct {p1, p0, v10, v7, v10}, Lcom/apple/android/music/playback/drm/exceptions/DrmInitializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 223
    .line 224
    .line 225
    throw p1
.end method

.method public release()V
    .locals 2

    .line 1
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;->RELEASED:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->coroutineScope:LNj/G;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->removeListener(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->release()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandlerThread:Landroid/os/HandlerThread;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->licenseKeyListeners:Ljava/util/List;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 31
    .line 32
    .line 33
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->licenseKeyListeners:Ljava/util/List;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->statusListeners:Ljava/util/List;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 40
    .line 41
    .line 42
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->statusListeners:Ljava/util/List;

    .line 43
    .line 44
    return-void
.end method

.method public releaseSource(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmHandler:Landroid/os/Handler;

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->MESSAGE_RELEASE_SOURCE:I

    .line 7
    .line 8
    invoke-virtual {v0, p0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public removeLicenseKeyListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->licenseKeyListeners:Ljava/util/List;

    .line 5
    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    :cond_1
    :goto_0
    return-void
.end method

.method public removeStatusListener(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->statusListeners:Ljava/util/List;

    .line 5
    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    :cond_1
    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmManagerStatus:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedDeque;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->requestQueue:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->drmSession:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 12
    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v4, "drmManagerStatus: "

    .line 16
    .line 17
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, " , requestQueueSize: "

    .line 24
    .line 25
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, " "

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method
