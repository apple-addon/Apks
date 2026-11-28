.class public final Lcom/apple/android/music/player/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw2/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field public final synthetic b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Landroid/content/Context;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/N0;->a:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/N0;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/N0;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/player/N0;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/N0;->a:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 12
    .line 13
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-ne v1, v0, :cond_1

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    :goto_0
    return-void

    .line 34
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    sget v1, Lcom/apple/android/music/common/u0;->a:I

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    packed-switch p1, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    move v0, v1

    .line 45
    goto :goto_1

    .line 46
    :pswitch_0
    const/16 v0, 0xe

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :pswitch_1
    const/16 v0, 0x2a

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :pswitch_2
    const/16 v0, 0x1b

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :pswitch_3
    const/16 v0, 0x1e

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :pswitch_4
    const/4 v0, 0x1

    .line 59
    :goto_1
    :pswitch_5
    invoke-static {v0}, Lcom/apple/android/music/common/r;->T(I)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    invoke-static {}, LM9/p;->l()V

    .line 66
    .line 67
    .line 68
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/player/N0;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 69
    .line 70
    iget-boolean v0, p0, Lcom/apple/android/music/player/N0;->d:Z

    .line 71
    .line 72
    const/16 v2, 0x18

    .line 73
    .line 74
    iget-object p0, p0, Lcom/apple/android/music/player/N0;->c:Landroid/content/Context;

    .line 75
    .line 76
    invoke-static {v1, v2, p0, p1, v0}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
