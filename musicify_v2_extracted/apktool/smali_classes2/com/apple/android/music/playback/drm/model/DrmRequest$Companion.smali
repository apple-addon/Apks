.class public final Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/drm/model/DrmRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0008\u001a\u00020\tX\u0086D\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;",
        "",
        "<init>",
        "()V",
        "MAX_RETRY_DELAY_MS",
        "",
        "getMAX_RETRY_DELAY_MS",
        "()J",
        "MAX_RETRY_COUNT",
        "",
        "getMAX_RETRY_COUNT",
        "()I",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/drm/model/DrmRequest$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getMAX_RETRY_COUNT()I
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->access$getMAX_RETRY_COUNT$cp()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final getMAX_RETRY_DELAY_MS()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->access$getMAX_RETRY_DELAY_MS$cp()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
