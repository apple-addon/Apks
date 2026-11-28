.class public final Lcom/apple/android/music/player/L0$i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public constructor <init>(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lcom/apple/android/music/player/L0$i$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/player/L0$i$a;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput p1, p0, Lcom/apple/android/music/player/L0$i$a;->c:I

    .line 9
    .line 10
    iput p2, p0, Lcom/apple/android/music/player/L0$i$a;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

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
    iget-object v0, p0, Lcom/apple/android/music/player/L0$i$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    instance-of v1, v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/apple/android/music/player/L0$i$a;->b:Landroid/content/Context;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v1, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v3, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-virtual {v1, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance v1, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 53
    .line 54
    invoke-direct {v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 55
    .line 56
    .line 57
    move-object v3, v0

    .line 58
    check-cast v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->item(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v1, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    sget-object v3, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    invoke-virtual {v1, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :goto_0
    sget-object v3, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 90
    .line 91
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    new-array v4, v4, [Landroid/util/Pair;

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    invoke-static {v2, v0, v3, v5, v4}, Lcom/apple/android/music/metrics/b;->E(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/List;[Landroid/util/Pair;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget v0, p0, Lcom/apple/android/music/player/L0$i$a;->c:I

    .line 104
    .line 105
    iget p0, p0, Lcom/apple/android/music/player/L0$i$a;->d:I

    .line 106
    .line 107
    invoke-static {v0, p0, v2, v1, p1}, Lcom/apple/android/music/player/L0;->D(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 108
    .line 109
    .line 110
    :cond_1
    return-void
.end method
