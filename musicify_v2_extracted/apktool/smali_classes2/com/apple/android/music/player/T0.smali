.class public final Lcom/apple/android/music/player/T0;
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
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:LN8/f;

.field public final synthetic e:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

.field public final synthetic f:Ljava/util/ArrayList;

.field public final synthetic g:[Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN8/f;Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;[Landroid/util/Pair;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lcom/apple/android/music/player/T0;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput-object p5, p0, Lcom/apple/android/music/player/T0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/player/T0;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/player/T0;->d:LN8/f;

    .line 11
    .line 12
    iput-object p3, p0, Lcom/apple/android/music/player/T0;->e:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player/T0;->f:Ljava/util/ArrayList;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/player/T0;->g:[Landroid/util/Pair;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 5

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
    new-instance v0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player/T0;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v2, p0, Lcom/apple/android/music/player/T0;->c:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/player/T0;->b:Ljava/lang/String;

    .line 21
    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :cond_0
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v3, "build(...)"

    .line 45
    .line 46
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v3, p0, Lcom/apple/android/music/player/T0;->d:LN8/f;

    .line 50
    .line 51
    iget-boolean v3, v3, LN8/f;->b:Z

    .line 52
    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    iget-object v3, p0, Lcom/apple/android/music/player/T0;->g:[Landroid/util/Pair;

    .line 56
    .line 57
    array-length v4, v3

    .line 58
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, [Landroid/util/Pair;

    .line 63
    .line 64
    iget-object v4, p0, Lcom/apple/android/music/player/T0;->f:Ljava/util/ArrayList;

    .line 65
    .line 66
    iget-object p0, p0, Lcom/apple/android/music/player/T0;->e:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 67
    .line 68
    invoke-static {v2, v1, p0, v4, v3}, Lcom/apple/android/music/metrics/b;->E(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/List;[Landroid/util/Pair;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    invoke-static {}, LM9/p;->l()V

    .line 72
    .line 73
    .line 74
    const/4 p0, 0x0

    .line 75
    const/16 v1, 0x18

    .line 76
    .line 77
    invoke-static {p0, v1, v2, v0, p1}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
