.class public final Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;
.super Landroidx/media3/exoplayer/drm/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0096\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0016R\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0017R\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;",
        "Landroidx/media3/exoplayer/drm/d;",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;",
        "certManager",
        "Lkotlin/Function1;",
        "",
        "",
        "callback",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;Loi/l;)V",
        "Lz3/w;",
        "mediaItem",
        "Landroidx/media3/exoplayer/drm/k;",
        "get",
        "(Lz3/w;)Landroidx/media3/exoplayer/drm/k;",
        "Lz3/w$e;",
        "drmConfiguration",
        "createManager",
        "(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;",
        "Loi/l;",
        "Lz3/w;",
        "Landroidx/media3/exoplayer/drm/u;",
        "provisioningDelegate$delegate",
        "Lai/k;",
        "getProvisioningDelegate",
        "()Landroidx/media3/exoplayer/drm/u;",
        "provisioningDelegate",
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
.field public static final Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$Companion;

.field private static final MIN_LOADABLE_RETRY_COUNT:I = 0x1

.field private static final TAG:Ljava/lang/String; = "FPDISessionMgrProvider"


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

.field private final certManager:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

.field private final context:Landroid/content/Context;

.field private mediaItem:Lz3/w;

.field private final provisioningDelegate$delegate:Lai/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;",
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
    const-string v0, "certManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "callback"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Landroidx/media3/exoplayer/drm/d;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->context:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->certManager:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->callback:Loi/l;

    .line 24
    .line 25
    new-instance p1, LQa/b;

    .line 26
    .line 27
    const/4 p2, 0x3

    .line 28
    invoke-direct {p1, p2}, LQa/b;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->provisioningDelegate$delegate:Lai/k;

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic a()Landroidx/media3/exoplayer/drm/u;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->provisioningDelegate_delegate$lambda$0()Landroidx/media3/exoplayer/drm/u;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getCallback$p(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Loi/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->callback:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCertManager$p(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->certManager:Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaItem$p(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Lz3/w;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->mediaItem:Lz3/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getProvisioningDelegate(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)Landroidx/media3/exoplayer/drm/u;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->getProvisioningDelegate()Landroidx/media3/exoplayer/drm/u;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getProvisioningDelegate()Landroidx/media3/exoplayer/drm/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->provisioningDelegate$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/media3/exoplayer/drm/u;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final provisioningDelegate_delegate$lambda$0()Landroidx/media3/exoplayer/drm/u;
    .locals 4

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/u;

    .line 2
    .line 3
    new-instance v1, LF3/p$a;

    .line 4
    .line 5
    invoke-direct {v1}, LF3/p$a;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v3, v2, v1}, Landroidx/media3/exoplayer/drm/u;-><init>(Ljava/lang/String;ZLF3/f$a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method


# virtual methods
.method public createManager(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;
    .locals 9

    .line 1
    const-string v0, "drmConfiguration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lz3/w$e;->b()Landroid/os/Bundle;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v3, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;

    .line 14
    .line 15
    invoke-direct {v3, p0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1;-><init>(Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;)V

    .line 16
    .line 17
    .line 18
    new-instance v4, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    sget p0, Lz3/k;->a:I

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    new-array v6, p0, [I

    .line 27
    .line 28
    new-instance v8, LV3/h;

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    invoke-direct {v8, p0}, LV3/h;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p1, Lz3/w$e;->a:Ljava/util/UUID;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    new-instance v1, Landroidx/media3/exoplayer/drm/b;

    .line 40
    .line 41
    iget-boolean v5, p1, Lz3/w$e;->d:Z

    .line 42
    .line 43
    iget-boolean v7, p1, Lz3/w$e;->e:Z

    .line 44
    .line 45
    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/drm/b;-><init>(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x;Ljava/util/HashMap;Z[IZLV3/i;)V

    .line 46
    .line 47
    .line 48
    iget-object p0, p1, Lz3/w$e;->h:[B

    .line 49
    .line 50
    if-eqz p0, :cond_0

    .line 51
    .line 52
    array-length p1, p0

    .line 53
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 p0, 0x0

    .line 59
    :goto_0
    iget-object p1, v1, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 66
    .line 67
    .line 68
    iput-object p0, v1, Landroidx/media3/exoplayer/drm/b;->v:[B

    .line 69
    .line 70
    return-object v1
.end method

.method public get(Lz3/w;)Landroidx/media3/exoplayer/drm/k;
    .locals 1

    .line 1
    const-string v0, "mediaItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;->mediaItem:Lz3/w;

    .line 7
    .line 8
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/drm/d;->get(Lz3/w;)Landroidx/media3/exoplayer/drm/k;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "get(...)"

    .line 13
    .line 14
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
