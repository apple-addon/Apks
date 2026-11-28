.class public final Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\u0008\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u000cJ\r\u0010\u0018\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u000cJ)\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ)\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008 \u0010!J!\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016\u00a2\u0006\u0004\u0008\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010%R&\u0010\u0008\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R(\u00101\u001a\u0004\u0018\u00010\r2\u0008\u00100\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=\u00a8\u0006?"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;",
        "Landroidx/media3/exoplayer/drm/j;",
        "Landroid/content/Context;",
        "context",
        "",
        "pssh",
        "Lkotlin/Function1;",
        "",
        "callback",
        "<init>",
        "(Landroid/content/Context;[BLoi/l;)V",
        "releaseDrm",
        "()V",
        "Ljava/lang/Exception;",
        "error",
        "fail",
        "(Ljava/lang/Exception;)V",
        "Lz3/r;",
        "createFormatWithDRMData",
        "([B)Lz3/r;",
        "Lz3/w;",
        "createFPDIMediaItem",
        "()Lz3/w;",
        "generateChallenge",
        "release",
        "",
        "windowIndex",
        "LR3/v$b;",
        "mediaPeriodId",
        "state",
        "onDrmSessionAcquired",
        "(ILR3/v$b;I)V",
        "onDrmSessionManagerError",
        "(ILR3/v$b;Ljava/lang/Exception;)V",
        "onDrmSessionReleased",
        "(ILR3/v$b;)V",
        "Landroid/content/Context;",
        "[B",
        "Loi/l;",
        "Landroidx/media3/exoplayer/drm/k;",
        "drmSessionManager",
        "Landroidx/media3/exoplayer/drm/k;",
        "Landroidx/media3/exoplayer/drm/f;",
        "drmSession",
        "Landroidx/media3/exoplayer/drm/f;",
        "",
        "certEvicted",
        "Z",
        "value",
        "lastFailure",
        "Ljava/lang/Exception;",
        "getLastFailure",
        "()Ljava/lang/Exception;",
        "Landroid/os/HandlerThread;",
        "handlerThread",
        "Landroid/os/HandlerThread;",
        "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;",
        "playbackCertificateManager",
        "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;",
        "Landroid/os/Handler;",
        "handler",
        "Landroid/os/Handler;",
        "Companion",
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


# static fields
.field private static final BLAME_CLASS:Ljava/lang/String; = "com.apple.android.music.playback.player.drm.fpdi.FpdiFailure"

.field private static final CERT_PARSE_FAILURE:Ljava/lang/String; = "Failed to parse signed service certificate"

.field public static final Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;

.field private static final DEFAULT_LICENSE_URL:Ljava/lang/String; = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/fpsRequest"

.field private static final DRM_SCHEME_UUID:Ljava/util/UUID;

.field private static final ID:Ljava/lang/String; = "FPDIFullMode"

.field private static final MAX_CAUSE_DEPTH:I = 0xa

.field private static final TAG:Ljava/lang/String;

.field private static final TITLE:Ljava/lang/String; = "fpdi"

.field private static final URL:Ljava/lang/String; = "https://fpdi-fullmode.com"


# instance fields
.field private callback:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-[B",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private certEvicted:Z

.field private final context:Landroid/content/Context;

.field private drmSession:Landroidx/media3/exoplayer/drm/f;

.field private drmSessionManager:Landroidx/media3/exoplayer/drm/k;

.field private handler:Landroid/os/Handler;

.field private handlerThread:Landroid/os/HandlerThread;

.field private volatile lastFailure:Ljava/lang/Exception;

.field private playbackCertificateManager:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

.field private final pssh:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;

    .line 8
    .line 9
    const-string v0, "FPDILicenseRequest"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v0, Lz3/k;->e:Ljava/util/UUID;

    .line 14
    .line 15
    const-string v1, "WIDEVINE_UUID"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->DRM_SCHEME_UUID:Ljava/util/UUID;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;[BLoi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "[B",
            "Loi/l<",
            "-[B",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pssh"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->context:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->pssh:[B

    .line 17
    .line 18
    iput-object p3, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->callback:Loi/l;

    .line 19
    .line 20
    new-instance p1, Landroid/os/HandlerThread;

    .line 21
    .line 22
    const-string p2, "FPDILicenseRequest:Handler"

    .line 23
    .line 24
    const/16 p3, 0xa

    .line 25
    .line 26
    invoke-direct {p1, p2, p3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 30
    .line 31
    .line 32
    new-instance p2, Landroid/os/Handler;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handler:Landroid/os/Handler;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handlerThread:Landroid/os/HandlerThread;

    .line 44
    .line 45
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private final createFPDIMediaItem()Lz3/w;
    .locals 18

    .line 1
    new-instance v0, Lz3/w$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lz3/w$e$a;

    .line 7
    .line 8
    invoke-direct {v1}, Lz3/w$e$a;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v7, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 12
    .line 13
    sget-object v9, LUf/l0;->e:LUf/l0;

    .line 14
    .line 15
    new-instance v1, Lz3/w$f$a;

    .line 16
    .line 17
    invoke-direct {v1}, Lz3/w$f$a;-><init>()V

    .line 18
    .line 19
    .line 20
    sget-object v16, Lz3/w$h;->d:Lz3/w$h;

    .line 21
    .line 22
    const-string v2, "https://fpdi-fullmode.com"

    .line 23
    .line 24
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v2, Lz3/y$a;

    .line 29
    .line 30
    invoke-direct {v2}, Lz3/y$a;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v4, "fpdi"

    .line 34
    .line 35
    iput-object v4, v2, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    iput-object v5, v2, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 43
    .line 44
    new-instance v15, Lz3/y;

    .line 45
    .line 46
    invoke-direct {v15, v2}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lz3/w$e$a;

    .line 50
    .line 51
    sget-object v5, Lz3/k;->e:Ljava/util/UUID;

    .line 52
    .line 53
    invoke-direct {v2, v5}, Lz3/w$e$a;-><init>(Ljava/util/UUID;)V

    .line 54
    .line 55
    .line 56
    const/4 v5, 0x1

    .line 57
    iput-boolean v5, v2, Lz3/w$e$a;->e:Z

    .line 58
    .line 59
    iput-boolean v5, v2, Lz3/w$e$a;->d:Z

    .line 60
    .line 61
    const-string v6, "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/fpsRequest"

    .line 62
    .line 63
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    iput-object v6, v2, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 68
    .line 69
    new-instance v6, Lz3/w$e;

    .line 70
    .line 71
    invoke-direct {v6, v2}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6}, Lz3/w$e;->a()Lz3/w$e$a;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iget-object v6, v2, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 79
    .line 80
    if-eqz v6, :cond_0

    .line 81
    .line 82
    iget-object v6, v2, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 83
    .line 84
    if-eqz v6, :cond_1

    .line 85
    .line 86
    :cond_0
    move v4, v5

    .line 87
    :cond_1
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 88
    .line 89
    .line 90
    const/4 v4, 0x0

    .line 91
    if-eqz v3, :cond_3

    .line 92
    .line 93
    new-instance v5, Lz3/w$g;

    .line 94
    .line 95
    iget-object v6, v2, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 96
    .line 97
    if-eqz v6, :cond_2

    .line 98
    .line 99
    new-instance v4, Lz3/w$e;

    .line 100
    .line 101
    invoke-direct {v4, v2}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    const/4 v2, 0x0

    .line 105
    const/4 v6, 0x0

    .line 106
    const/4 v8, 0x0

    .line 107
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    move-object/from16 v17, v4

    .line 113
    .line 114
    move-object v4, v2

    .line 115
    move-object v2, v5

    .line 116
    move-object/from16 v5, v17

    .line 117
    .line 118
    invoke-direct/range {v2 .. v11}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 119
    .line 120
    .line 121
    move-object v13, v2

    .line 122
    goto :goto_0

    .line 123
    :cond_3
    move-object v13, v4

    .line 124
    :goto_0
    new-instance v10, Lz3/w;

    .line 125
    .line 126
    new-instance v12, Lz3/w$d;

    .line 127
    .line 128
    invoke-direct {v12, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 129
    .line 130
    .line 131
    new-instance v14, Lz3/w$f;

    .line 132
    .line 133
    invoke-direct {v14, v1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 134
    .line 135
    .line 136
    const-string v11, "FPDIFullMode"

    .line 137
    .line 138
    invoke-direct/range {v10 .. v16}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 139
    .line 140
    .line 141
    return-object v10
.end method

.method private final createFormatWithDRMData([B)Lz3/r;
    .locals 3

    .line 1
    new-instance p0, Lz3/p;

    .line 2
    .line 3
    new-instance v0, Lz3/p$b;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->DRM_SCHEME_UUID:Ljava/util/UUID;

    .line 6
    .line 7
    const-string v2, "video/mp4"

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p1}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p0, p1}, Lz3/p;-><init>(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Lz3/r$a;

    .line 20
    .line 21
    invoke-direct {p1}, Lz3/r$a;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p0, p1, Lz3/r$a;->r:Lz3/p;

    .line 25
    .line 26
    new-instance p0, Lz3/r;

    .line 27
    .line 28
    invoke-direct {p0, p1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 29
    .line 30
    .line 31
    return-object p0
.end method

.method private final fail(Ljava/lang/Exception;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->lastFailure:Ljava/lang/Exception;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->context:Landroid/content/Context;

    .line 6
    .line 7
    const/4 v4, 0x4

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v2, p1

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;->recordNonFatal$default(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;Landroid/content/Context;Ljava/lang/Exception;Lrg/b$a;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->callback:Loi/l;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->callback:Loi/l;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->release()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private static final generateChallenge$lambda$5(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V
    .locals 5

    .line 1
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->playbackCertificateManager:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->context:Landroid/content/Context;

    .line 13
    .line 14
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v3, p0, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/g;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v1, v2, v0, v3}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;-><init>(Landroid/content/Context;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;Loi/l;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->createFPDIMediaItem()Lz3/w;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->get(Lz3/w;)Landroidx/media3/exoplayer/drm/k;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSessionManager:Landroidx/media3/exoplayer/drm/k;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handler:Landroid/os/Handler;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget-object v2, LJ3/R0;->c:LJ3/R0;

    .line 42
    .line 43
    invoke-interface {v0, v1, v2}, Landroidx/media3/exoplayer/drm/k;->d(Landroid/os/Looper;LJ3/R0;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v0

    .line 48
    goto :goto_2

    .line 49
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSessionManager:Landroidx/media3/exoplayer/drm/k;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/k;->prepare()V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSessionManager:Landroidx/media3/exoplayer/drm/k;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    new-instance v1, Landroidx/media3/exoplayer/drm/j$a;

    .line 61
    .line 62
    invoke-direct {v1}, Landroidx/media3/exoplayer/drm/j$a;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handler:Landroid/os/Handler;

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    new-instance v3, Landroidx/media3/exoplayer/drm/j$a$a;

    .line 71
    .line 72
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v2, v3, Landroidx/media3/exoplayer/drm/j$a$a;->a:Landroid/os/Handler;

    .line 76
    .line 77
    iput-object p0, v3, Landroidx/media3/exoplayer/drm/j$a$a;->b:Landroidx/media3/exoplayer/drm/j;

    .line 78
    .line 79
    iget-object v2, v1, Landroidx/media3/exoplayer/drm/j$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    iget-object v2, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->pssh:[B

    .line 87
    .line 88
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->createFormatWithDRMData([B)Lz3/r;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-interface {v0, v1, v2}, Landroidx/media3/exoplayer/drm/k;->b(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/f;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    const/4 v0, 0x0

    .line 98
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSession:Landroidx/media3/exoplayer/drm/f;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    return-void

    .line 101
    :goto_2
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->fail(Ljava/lang/Exception;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method private static final generateChallenge$lambda$5$lambda$4$lambda$2(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;[B)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "challenge"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->callback:Loi/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-static {p1, v1}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->callback:Loi/l;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->release()V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;[B)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->generateChallenge$lambda$5$lambda$4$lambda$2(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;[B)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->onDrmSessionManagerError$lambda$7(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->release$lambda$6(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->generateChallenge$lambda$5(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final onDrmSessionManagerError$lambda$7(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->playbackCertificateManager:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;->Widevine:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;->removeCertFile(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->releaseDrm()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->generateChallenge()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private static final release$lambda$6(Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->releaseDrm()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handlerThread:Landroid/os/HandlerThread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handlerThread:Landroid/os/HandlerThread;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->playbackCertificateManager:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

    .line 15
    .line 16
    return-void
.end method

.method private final releaseDrm()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSession:Landroidx/media3/exoplayer/drm/f;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception v1

    .line 11
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2, v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSession:Landroidx/media3/exoplayer/drm/f;

    .line 19
    .line 20
    :try_start_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSessionManager:Landroidx/media3/exoplayer/drm/k;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/k;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :catch_1
    move-exception v1

    .line 29
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->drmSessionManager:Landroidx/media3/exoplayer/drm/k;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final generateChallenge()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LX3/d;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, LX3/d;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final getLastFailure()Ljava/lang/Exception;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->lastFailure:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic onDrmKeysLoaded(ILR3/v$b;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic onDrmKeysLoaded(ILR3/v$b;Landroidx/media3/exoplayer/drm/v;)V
    .locals 0

    .line 2
    return-void
.end method

.method public bridge synthetic onDrmKeysRemoved(ILR3/v$b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onDrmKeysRestored(ILR3/v$b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDrmSessionAcquired(ILR3/v$b;I)V
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDrmSessionManagerError(ILR3/v$b;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string p1, "error"

    .line 2
    .line 3
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-boolean p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->certEvicted:Z

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 p2, 0x0

    .line 21
    const/4 v0, 0x1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const-string v1, "Failed to parse signed service certificate"

    .line 25
    .line 26
    invoke-static {p1, v1, p2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-ne p1, v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    instance-of p1, p3, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    const-string v1, "BAD_VALUE"

    .line 44
    .line 45
    invoke-static {p1, v1, p2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-ne p1, v0, :cond_1

    .line 50
    .line 51
    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->certEvicted:Z

    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handler:Landroid/os/Handler;

    .line 54
    .line 55
    new-instance p2, LF6/f;

    .line 56
    .line 57
    const/4 p3, 0x4

    .line 58
    invoke-direct {p2, p0, p3}, LF6/f;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->fail(Ljava/lang/Exception;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public onDrmSessionReleased(ILR3/v$b;)V
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final release()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LM5/n;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, LM5/n;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method
