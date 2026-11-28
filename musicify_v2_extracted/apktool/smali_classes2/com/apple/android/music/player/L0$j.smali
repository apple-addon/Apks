.class public final Lcom/apple/android/music/player/L0$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0;->A(Lcom/apple/android/music/model/CollectionItemView;IZLF9/a;Landroid/content/Context;Ljava/lang/String;)V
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
.field public final synthetic a:LF9/a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Z

.field public final synthetic e:I


# direct methods
.method public constructor <init>(LF9/a;Ljava/lang/String;Landroid/content/Context;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/L0$j;->a:LF9/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/L0$j;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/L0$j;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/player/L0$j;->d:Z

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/player/L0$j;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 8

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
    iget-object v0, p0, Lcom/apple/android/music/player/L0$j;->a:LF9/a;

    .line 8
    .line 9
    iget v1, v0, LF9/a;->b:I

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x1

    .line 15
    :goto_0
    invoke-static {v1}, Lcom/apple/android/music/common/r;->T(I)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v3, v0, LF9/a;->c:I

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    invoke-static {v3}, Lcom/apple/android/music/common/r;->T(I)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    :cond_1
    invoke-static {}, LM9/p;->l()V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/player/L0$j;->c:Landroid/content/Context;

    .line 33
    .line 34
    iget-object v4, p0, Lcom/apple/android/music/player/L0$j;->b:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v4, :cond_3

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-nez v5, :cond_4

    .line 43
    .line 44
    :cond_3
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    :cond_4
    new-instance v5, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 49
    .line 50
    iget-wide v6, v0, LF9/a;->d:J

    .line 51
    .line 52
    invoke-direct {v5, v1, v6, v7}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;-><init>(IJ)V

    .line 53
    .line 54
    .line 55
    iget-boolean v1, p0, Lcom/apple/android/music/player/L0$j;->d:Z

    .line 56
    .line 57
    invoke-virtual {v5, v1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget p0, p0, Lcom/apple/android/music/player/L0$j;->e:I

    .line 62
    .line 63
    invoke-virtual {v1, p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->startItemIndex(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    iget-boolean v1, v0, LF9/a;->a:Z

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0, v3}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterSubType(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    iget-object v1, v0, LF9/a;->f:Ljava/util/List;

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterByEntities(Ljava/util/List;)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0, v4}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    iget-boolean v0, v0, LF9/a;->g:Z

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterFavoriteItems(Z)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    const/16 v1, 0x18

    .line 102
    .line 103
    invoke-static {v0, v1, v2, p0, p1}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 104
    .line 105
    .line 106
    return-void
.end method
