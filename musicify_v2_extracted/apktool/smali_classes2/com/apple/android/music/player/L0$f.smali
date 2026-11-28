.class public final Lcom/apple/android/music/player/L0$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0;->n(Landroid/app/Activity;Lcom/apple/android/music/model/CollectionItemView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw2/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/L0$f;->a:Landroid/app/Activity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/L0$f;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/L0$f;->a:Landroid/app/Activity;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/L0$f;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    invoke-virtual {v0}, LJ4/B;->c()Lz3/w;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v0, v0, Lz3/w;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-ne v0, v3, :cond_0

    .line 34
    .line 35
    move v0, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v0, v2

    .line 38
    :goto_0
    invoke-static {v1}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    instance-of v5, v1, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 43
    .line 44
    if-eqz v5, :cond_1

    .line 45
    .line 46
    move-object v5, v1

    .line 47
    check-cast v5, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 48
    .line 49
    iget-object v5, v5, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 50
    .line 51
    if-eqz v5, :cond_1

    .line 52
    .line 53
    iget v5, v5, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 54
    .line 55
    const/4 v6, 0x3

    .line 56
    if-ne v5, v6, :cond_1

    .line 57
    .line 58
    const-string v4, "now_playing"

    .line 59
    .line 60
    :cond_1
    new-instance v5, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 61
    .line 62
    invoke-direct {v5}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5, p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {v5, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->continuePlayback(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5, v4}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const-string v5, "build(...)"

    .line 82
    .line 83
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    sget-object v5, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 87
    .line 88
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 89
    .line 90
    new-array v2, v2, [Landroid/util/Pair;

    .line 91
    .line 92
    const/4 v6, 0x0

    .line 93
    invoke-static {v1, p0, v5, v6, v2}, Lcom/apple/android/music/metrics/b;->E(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/List;[Landroid/util/Pair;)V

    .line 94
    .line 95
    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    const/4 v3, 0x7

    .line 99
    :cond_2
    const/16 p0, 0x10

    .line 100
    .line 101
    invoke-static {v3, p0, v1, v4, p1}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 102
    .line 103
    .line 104
    :cond_3
    return-void
.end method
