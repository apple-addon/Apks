.class public final Lcom/apple/android/music/player/Q0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:LZ6/f;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZ6/f;ZZLcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ6/f;",
            "ZZ",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/Q0$a;->a:LZ6/f;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/Q0$a;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/player/Q0$a;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/Q0$a;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/Q0$a;->e:Landroid/content/Context;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player/Q0$a;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/player/Q0$a;->g:Loi/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 13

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
    iget-object v0, p0, Lcom/apple/android/music/player/Q0$a;->a:LZ6/f;

    .line 8
    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    invoke-interface {v0}, LZ6/f;->getItemCount()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-lez v1, :cond_6

    .line 16
    .line 17
    iget-boolean v1, p0, Lcom/apple/android/music/player/Q0$a;->c:Z

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    move v1, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, -0x1

    .line 25
    :goto_0
    instance-of v3, v0, Lf9/b;

    .line 26
    .line 27
    iget-object v4, p0, Lcom/apple/android/music/player/Q0$a;->e:Landroid/content/Context;

    .line 28
    .line 29
    iget-object v5, p0, Lcom/apple/android/music/player/Q0$a;->f:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v6, p0, Lcom/apple/android/music/player/Q0$a;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    const/4 v7, 0x0

    .line 34
    iget-boolean v8, p0, Lcom/apple/android/music/player/Q0$a;->b:Z

    .line 35
    .line 36
    if-nez v3, :cond_4

    .line 37
    .line 38
    instance-of v3, v0, Lp7/a;

    .line 39
    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    move-object v3, v0

    .line 43
    check-cast v3, Lp7/a;

    .line 44
    .line 45
    const-wide/16 v9, 0x0

    .line 46
    .line 47
    iget-object v3, v3, Lp7/a;->b:Landroid/os/Bundle;

    .line 48
    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    const-string v11, "medialibrary_pid"

    .line 52
    .line 53
    invoke-virtual {v3, v11, v9, v10}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 54
    .line 55
    .line 56
    move-result-wide v11

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-wide v11, v9

    .line 59
    :goto_1
    cmp-long v3, v11, v9

    .line 60
    .line 61
    if-eqz v3, :cond_2

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    new-instance v3, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 65
    .line 66
    invoke-direct {v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v8}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v3, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-eqz v8, :cond_3

    .line 78
    .line 79
    move-object v6, v7

    .line 80
    :cond_3
    invoke-virtual {v1, v0, v6}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->dataSource(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v4}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sget-object v1, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    goto :goto_3

    .line 114
    :cond_4
    :goto_2
    new-instance v3, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;

    .line 115
    .line 116
    invoke-direct {v3}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3, v8}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v3, v1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-eqz v8, :cond_5

    .line 128
    .line 129
    move-object v6, v7

    .line 130
    :cond_5
    invoke-virtual {v1, v0, v6}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->dataSource(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-static {v4}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/player/Q0$a;->g:Loi/a;

    .line 151
    .line 152
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    const/16 p0, 0x18

    .line 156
    .line 157
    invoke-static {v2, p0, v4, v0, p1}, Lcom/apple/android/music/player/L0;->E(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 158
    .line 159
    .line 160
    :cond_6
    return-void
.end method
