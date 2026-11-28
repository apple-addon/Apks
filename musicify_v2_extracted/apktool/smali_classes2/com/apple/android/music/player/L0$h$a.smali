.class public final Lcom/apple/android/music/player/L0$h$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic e:[Landroid/util/Pair;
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
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "Z",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;[",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/L0$h$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/L0$h$a;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/player/L0$h$a;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/L0$h$a;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/L0$h$a;->e:[Landroid/util/Pair;

    .line 13
    .line 14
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
    iget-object v0, p0, Lcom/apple/android/music/player/L0$h$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    instance-of v1, v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, Lcom/apple/android/music/model/PlaybackItem;

    .line 15
    .line 16
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v3, p0, Lcom/apple/android/music/player/L0$h$a;->b:Landroid/content/Context;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 25
    .line 26
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v3}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    new-instance v2, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 56
    .line 57
    invoke-direct {v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->item(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v3}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v2, v4}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    sget-object v2, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :goto_0
    iget-boolean v2, p0, Lcom/apple/android/music/player/L0$h$a;->c:Z

    .line 98
    .line 99
    if-nez v2, :cond_1

    .line 100
    .line 101
    iget-object v2, p0, Lcom/apple/android/music/player/L0$h$a;->e:[Landroid/util/Pair;

    .line 102
    .line 103
    array-length v4, v2

    .line 104
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    check-cast v2, [Landroid/util/Pair;

    .line 109
    .line 110
    sget-object v4, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 111
    .line 112
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 113
    .line 114
    iget-object p0, p0, Lcom/apple/android/music/player/L0$h$a;->d:Ljava/util/List;

    .line 115
    .line 116
    invoke-static {v3, v0, v4, p0, v2}, Lcom/apple/android/music/metrics/b;->E(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/List;[Landroid/util/Pair;)V

    .line 117
    .line 118
    .line 119
    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    const/4 p0, 0x0

    .line 123
    const/16 v0, 0x18

    .line 124
    .line 125
    invoke-static {p0, v0, v3, v1, p1}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 126
    .line 127
    .line 128
    :cond_2
    return-void
.end method
