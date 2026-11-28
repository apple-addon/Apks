.class public Lcom/auraudio/music/broadcast/RemoveFileBroadcast;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public d:I

.field public e:Landroid/content/Context;

.field public f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public h:Z

.field public i:Z

.field public j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

.field public k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

.field public l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

.field public m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

.field public n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

.field public o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

.field public p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

.field public q:Landroid/os/Handler;

.field public r:Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    iput v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a:I

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    iput v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b:I

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    iput v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->c:I

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->g:Ljava/util/ArrayList;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->h:Z

    .line 32
    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->i:Z

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast$a;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast$a;-><init>(Lcom/auraudio/music/broadcast/RemoveFileBroadcast;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->q:Landroid/os/Handler;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 15
    .line 16
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->h:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->i:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->g:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_6

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 31
    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyDataSetChanged()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 63
    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->notifyDataSetChanged()V

    .line 67
    .line 68
    .line 69
    :cond_6
    :goto_0
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->g()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->h()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->i()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->e()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public e()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-le v0, v1, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyDataSetChanged()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyDataSetChanged()V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const/4 v1, 0x0

    .line 116
    iget-object v2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->e:Landroid/content/Context;

    .line 117
    .line 118
    const-string v3, "onclick_type"

    .line 119
    .line 120
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 121
    .line 122
    .line 123
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 124
    .line 125
    new-instance v1, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v2, "\u5220\u9664=="

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-object v2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_4
    return-void
.end method

.method public f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-le v0, v1, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->r:Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;

    .line 102
    .line 103
    const/4 v1, 0x1

    .line 104
    invoke-interface {v0, v1}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;->d1(Z)Z

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 108
    .line 109
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 113
    .line 114
    .line 115
    :cond_2
    :goto_0
    return-void
.end method

.method public g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-le v0, v1, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_0
    return-void
.end method

.method public h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-le v0, v1, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_0
    return-void
.end method

.method public i()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-le v0, v1, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_0
    return-void
.end method

.method public j()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-le v0, v1, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->notifyDataSetChanged()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->notifyDataSetChanged()V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const/4 v1, 0x0

    .line 116
    iget-object v2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->e:Landroid/content/Context;

    .line 117
    .line 118
    const-string v3, "onclick_type"

    .line 119
    .line 120
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 121
    .line 122
    .line 123
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 124
    .line 125
    new-instance v1, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v2, "\u5220\u9664=="

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-object v2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_4
    return-void
.end method

.method public k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-le v0, v1, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_0
    return-void
.end method

.method public l()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_4

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-lez v0, :cond_5

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-lez v0, :cond_5

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 93
    .line 94
    if-eqz v0, :cond_2

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-eqz v0, :cond_5

    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-lez v0, :cond_5

    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 115
    .line 116
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 126
    .line 127
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 131
    .line 132
    .line 133
    goto/16 :goto_0

    .line 134
    .line 135
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 136
    .line 137
    if-eqz v0, :cond_3

    .line 138
    .line 139
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v0, :cond_5

    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 146
    .line 147
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-lez v0, :cond_5

    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iget v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 169
    .line 170
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 178
    .line 179
    if-eqz v0, :cond_5

    .line 180
    .line 181
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    if-eqz v0, :cond_5

    .line 186
    .line 187
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 188
    .line 189
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-lez v0, :cond_5

    .line 198
    .line 199
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 200
    .line 201
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    iget v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 206
    .line 207
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 208
    .line 209
    .line 210
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 211
    .line 212
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;->notifyDataSetChanged()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 216
    .line 217
    .line 218
    goto :goto_0

    .line 219
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 220
    .line 221
    if-eqz v0, :cond_5

    .line 222
    .line 223
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    if-eqz v0, :cond_5

    .line 228
    .line 229
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-lez v0, :cond_5

    .line 240
    .line 241
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 242
    .line 243
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    iget v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 253
    .line 254
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;->notifyDataSetChanged()V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->b()V

    .line 258
    .line 259
    .line 260
    :cond_5
    :goto_0
    return-void
.end method

.method public m(Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->j:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 5
    .line 6
    return-void
.end method

.method public n(Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o:Lcom/auraudio/music/ui/adapters/AlbumMediaListAdapter;

    .line 5
    .line 6
    return-void
.end method

.method public o(Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->k:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 5
    .line 6
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->e:Landroid/content/Context;

    .line 6
    .line 7
    const-string p1, "single"

    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->h:Z

    .line 14
    .line 15
    const-string p1, "position"

    .line 16
    .line 17
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 22
    .line 23
    const-string p1, "isSource"

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput-boolean p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->i:Z

    .line 30
    .line 31
    const-string p1, "setPosition"

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getIntegerArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 38
    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "isRemoveSigle=="

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-boolean v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->h:Z

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v1, "deletePosition=="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d:I

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v0, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v1, "isDeleteSource=="

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-boolean v1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->i:Z

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->f:Ljava/util/ArrayList;

    .line 106
    .line 107
    iget-boolean p2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->i:Z

    .line 108
    .line 109
    if-eqz p2, :cond_0

    .line 110
    .line 111
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->g:Ljava/util/ArrayList;

    .line 112
    .line 113
    new-instance p1, Landroid/os/Message;

    .line 114
    .line 115
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 116
    .line 117
    .line 118
    const/4 p2, 0x4

    .line 119
    iput p2, p1, Landroid/os/Message;->what:I

    .line 120
    .line 121
    iget-object p2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->q:Landroid/os/Handler;

    .line 122
    .line 123
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->h:Z

    .line 128
    .line 129
    if-eqz p1, :cond_1

    .line 130
    .line 131
    new-instance p1, Landroid/os/Message;

    .line 132
    .line 133
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 134
    .line 135
    .line 136
    const/4 p2, 0x2

    .line 137
    iput p2, p1, Landroid/os/Message;->what:I

    .line 138
    .line 139
    iget-object p2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->q:Landroid/os/Handler;

    .line 140
    .line 141
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_1
    new-instance p1, Landroid/os/Message;

    .line 146
    .line 147
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 148
    .line 149
    .line 150
    const/4 p2, 0x3

    .line 151
    iput p2, p1, Landroid/os/Message;->what:I

    .line 152
    .line 153
    iget-object p2, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->q:Landroid/os/Handler;

    .line 154
    .line 155
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 156
    .line 157
    .line 158
    :goto_0
    return-void
.end method

.method public p(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 5
    .line 6
    return-void
.end method

.method public q(Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->r:Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;

    .line 2
    .line 3
    return-void
.end method

.method public r(Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->n:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 5
    .line 6
    return-void
.end method

.method public s(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 5
    .line 6
    return-void
.end method

.method public t(Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p:Lcom/auraudio/music/ui/adapters/StyleMediaListAdapter;

    .line 5
    .line 6
    return-void
.end method
