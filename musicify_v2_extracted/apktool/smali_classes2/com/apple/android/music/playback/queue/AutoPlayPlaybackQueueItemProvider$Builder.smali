.class public final Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;
.super Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;",
        "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;",
        "<init>",
        "()V",
        "build",
        "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;",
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
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
