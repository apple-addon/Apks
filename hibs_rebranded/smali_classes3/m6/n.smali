.class public Lm6/n;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm6/n$h;
    }
.end annotation


# static fields
.field public static final v:Ljava/lang/String; = "TidalFavInfoFragment"


# instance fields
.field public a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public b:Lo6/e;

.field public c:Z

.field public d:Z

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public f:I

.field public g:Z

.field public h:Landroid/widget/ProgressBar;

.field public i:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public j:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/lang/String;

.field public m:Landroid/os/Handler;

.field public n:Lcom/auraudio/music/online/onlinesource/b;

.field public o:Lm6/n$h;

.field public p:I

.field public q:I

.field public final r:I

.field public final s:I

.field public final t:I

.field public u:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lm6/n;->c:Z

    const/4 v1, 0x0

    .line 3
    iput-boolean v1, p0, Lm6/n;->d:Z

    const/16 v2, 0x1e

    .line 4
    iput v2, p0, Lm6/n;->f:I

    .line 5
    iput-boolean v1, p0, Lm6/n;->g:Z

    .line 6
    const-string v1, ""

    iput-object v1, p0, Lm6/n;->l:Ljava/lang/String;

    .line 7
    new-instance v1, Lm6/n$h;

    invoke-direct {v1, p0}, Lm6/n$h;-><init>(Lm6/n;)V

    iput-object v1, p0, Lm6/n;->o:Lm6/n$h;

    const/4 v1, -0x1

    .line 8
    iput v1, p0, Lm6/n;->p:I

    .line 9
    iput v1, p0, Lm6/n;->q:I

    .line 10
    iput v0, p0, Lm6/n;->r:I

    const/4 v0, 0x2

    .line 11
    iput v0, p0, Lm6/n;->s:I

    const/4 v0, 0x3

    .line 12
    iput v0, p0, Lm6/n;->t:I

    .line 13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lm6/n;->u:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ValidFragment"
        }
    .end annotation

    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lm6/n;->c:Z

    const/4 v1, 0x0

    .line 16
    iput-boolean v1, p0, Lm6/n;->d:Z

    const/16 v2, 0x1e

    .line 17
    iput v2, p0, Lm6/n;->f:I

    .line 18
    iput-boolean v1, p0, Lm6/n;->g:Z

    .line 19
    const-string v1, ""

    iput-object v1, p0, Lm6/n;->l:Ljava/lang/String;

    .line 20
    new-instance v1, Lm6/n$h;

    invoke-direct {v1, p0}, Lm6/n$h;-><init>(Lm6/n;)V

    iput-object v1, p0, Lm6/n;->o:Lm6/n$h;

    const/4 v1, -0x1

    .line 21
    iput v1, p0, Lm6/n;->p:I

    .line 22
    iput v1, p0, Lm6/n;->q:I

    .line 23
    iput v0, p0, Lm6/n;->r:I

    const/4 v0, 0x2

    .line 24
    iput v0, p0, Lm6/n;->s:I

    const/4 v0, 0x3

    .line 25
    iput v0, p0, Lm6/n;->t:I

    .line 26
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lm6/n;->u:Ljava/util/List;

    .line 27
    iput-object p1, p0, Lm6/n;->l:Ljava/lang/String;

    return-void
.end method

.method public static synthetic A1(Lm6/n;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/n;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lm6/n;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lm6/n;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(Lm6/n;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm6/n;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(Lm6/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm6/n;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(Lm6/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm6/n;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(Lm6/n;)I
    .locals 0

    .line 1
    iget p0, p0, Lm6/n;->q:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic H1(Lm6/n;)Lo6/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/n;->b:Lo6/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(Lm6/n;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lm6/n;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic N1(Lm6/n;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lm6/n;->g:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic O1(Lm6/n;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/n;->h:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P1(Lm6/n;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q1(Lm6/n;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm6/n;->onClickItem(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S1(Lm6/n;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm6/n;->onClickOptionButton(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T1(Lm6/n;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm6/n;->V1(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic U1(Lm6/n;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm6/n;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private V1(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lm6/n;->g:Z

    .line 3
    .line 4
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, "playlists"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const-string v2, ""

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget v4, p0, Lm6/n;->f:I

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    new-instance v4, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    iget-object v2, p0, Lm6/n;->e:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 v2, 0x0

    .line 56
    :goto_0
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    new-instance v4, Lm6/n$a;

    .line 64
    .line 65
    invoke-direct {v4, p0, p1}, Lm6/n$a;-><init>(Lm6/n;Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v3, v2, v4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getAllFavPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v3, p0, Lm6/n;->l:Ljava/lang/String;

    .line 77
    .line 78
    new-instance v4, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget v5, p0, Lm6/n;->f:I

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    new-instance v5, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    iget-object v2, p0, Lm6/n;->e:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    const/4 v2, 0x0

    .line 113
    :goto_1
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    new-instance v5, Lm6/n$b;

    .line 121
    .line 122
    invoke-direct {v5, p0, p1}, Lm6/n$b;-><init>(Lm6/n;Z)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v3, v4, v2, v5}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInfoOnFav(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 126
    .line 127
    .line 128
    :goto_2
    iput-boolean v1, p0, Lm6/n;->d:Z

    .line 129
    .line 130
    return-void
.end method

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lm6/n;->u:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lm6/n;->u:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x3

    .line 23
    invoke-direct {p0, v2, v1}, Lm6/n;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lm6/n;->u:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private checkPlayPosition()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0}, Lm6/n;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-direct {p0}, Lm6/n;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lm6/n;->b:Lo6/e;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lo6/e;->setLoadPlayPosition(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lm6/n;->b:Lo6/e;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lo6/e;->setCurrentPlayPosition(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Lm6/n;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lm6/n;->p:I

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    if-eq v1, v2, :cond_2

    .line 49
    .line 50
    if-eq v1, v0, :cond_2

    .line 51
    .line 52
    const/4 v2, 0x3

    .line 53
    invoke-direct {p0, v2, v1}, Lm6/n;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lm6/n;->p:I

    .line 57
    .line 58
    return-void
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/n;->e:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lm6/n;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lm6/n;->e:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lm6/n;->e:Ljava/util/List;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lm6/n;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lm6/n;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    return-object v0
.end method

.method private initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Lm6/n;->m:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lm6/n$g;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lm6/n$g;-><init>(Lm6/n;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lm6/n;->m:Landroid/os/Handler;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private initRecyclerView()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lm6/n;->i:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    .line 12
    iget-object v0, p0, Lm6/n;->b:Lo6/e;

    .line 13
    .line 14
    new-instance v1, Lm6/n$c;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lm6/n$c;-><init>(Lm6/n;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lo6/e;->setOnItemClickListener(Lo6/e$a;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Lm6/n;->i:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lm6/n;->e:Ljava/util/List;

    .line 35
    .line 36
    iget-object v0, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 37
    .line 38
    iget-object v1, p0, Lm6/n;->b:Lo6/e;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lm6/n;->b:Lo6/e;

    .line 50
    .line 51
    new-instance v1, Lm6/n$d;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Lm6/n$d;-><init>(Lm6/n;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lo6/e;->setOnOptionClickListener(Lo6/e$b;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 60
    .line 61
    new-instance v1, Lm6/n$e;

    .line 62
    .line 63
    invoke-direct {v1, p0}, Lm6/n$e;-><init>(Lm6/n;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a06ee

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 9
    .line 10
    iput-object v0, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 11
    .line 12
    const v0, 0x7f0a06b6

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/widget/ProgressBar;

    .line 20
    .line 21
    iput-object p1, p0, Lm6/n;->h:Landroid/widget/ProgressBar;

    .line 22
    .line 23
    iget-object p1, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Lo6/e;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, Lm6/n;->l:Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {p1, v0, v1}, Lo6/e;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lm6/n;->b:Lo6/e;

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object v0, p0, Lm6/n;->h:Landroid/widget/ProgressBar;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private onClickItem(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "tracks"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lm6/n$f;

    .line 16
    .line 17
    invoke-direct {v1, p0, p1}, Lm6/n$f;-><init>(Lm6/n;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->isSubscriptionHiFi(Lc6/a;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 25
    .line 26
    const-string v1, "albums"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 35
    .line 36
    const-string v1, "playlists"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 46
    .line 47
    const-string v1, "artists"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v0, p0, Lm6/n;->e:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lm6/n;->W1(Lcom/auraudio/music/online/onlinesource/a;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    :goto_0
    iget-object v0, p0, Lm6/n;->e:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lm6/n;->X1(Lcom/auraudio/music/online/onlinesource/a;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    :goto_1
    return-void
.end method

.method private onClickOptionButton(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "tracks"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x5

    .line 16
    invoke-direct {p0}, Lm6/n;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v0, v1, v2, p1}, Lm6/C;->Z(Landroid/content/Context;ILcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 25
    .line 26
    const-string v1, "albums"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v1, 0x6

    .line 39
    iget-object v2, p0, Lm6/n;->e:Ljava/util/List;

    .line 40
    .line 41
    invoke-static {v0, v1, v2, p1}, Lm6/C;->b0(Landroid/content/Context;ILjava/util/List;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 46
    .line 47
    const-string v1, "playlists"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v0, p0, Lm6/n;->e:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean$ItemsBean;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean$ItemsBean;->getPlaylist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->isPublicPlaylist()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_2

    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const/16 v1, 0x8

    .line 78
    .line 79
    iget-object v2, p0, Lm6/n;->e:Ljava/util/List;

    .line 80
    .line 81
    invoke-static {v0, v1, v2, p1}, Lm6/C;->b0(Landroid/content/Context;ILjava/util/List;I)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const/16 v1, 0xb

    .line 90
    .line 91
    iget-object v2, p0, Lm6/n;->e:Ljava/util/List;

    .line 92
    .line 93
    invoke-static {v0, v1, v2, p1}, Lm6/C;->b0(Landroid/content/Context;ILjava/util/List;I)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 98
    .line 99
    const-string v1, "artists"

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v1, 0x7

    .line 112
    iget-object v2, p0, Lm6/n;->e:Ljava/util/List;

    .line 113
    .line 114
    invoke-static {v0, v1, v2, p1}, Lm6/C;->b0(Landroid/content/Context;ILjava/util/List;I)V

    .line 115
    .line 116
    .line 117
    :cond_4
    :goto_0
    return-void
.end method

.method private playSong(I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lm6/n;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lm6/n;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lm6/n;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    invoke-direct {p0, p1}, Lm6/n;->setPlayOrPausePlayAnimation(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lm6/n;->i:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sub-int v0, p2, v0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ltz v0, :cond_3

    .line 14
    .line 15
    iget-object v0, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v2, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    iget-object v2, p0, Lm6/n;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lo6/e$d;

    .line 41
    .line 42
    iget-object v0, v0, Lo6/e$d;->b:Landroid/widget/TextView;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    :goto_0
    return-void

    .line 46
    :cond_3
    move-object v0, v1

    .line 47
    :goto_1
    if-nez v0, :cond_4

    .line 48
    .line 49
    return-void

    .line 50
    :cond_4
    const/4 v2, 0x1

    .line 51
    if-eq p1, v2, :cond_7

    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    if-eq p1, v2, :cond_6

    .line 55
    .line 56
    const/4 p2, 0x3

    .line 57
    if-eq p1, p2, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_5
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_6
    iget-object p1, p0, Lm6/n;->b:Lo6/e;

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Lo6/e;->setLoadPlayPosition(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_7
    iget-object p1, p0, Lm6/n;->b:Lo6/e;

    .line 78
    .line 79
    iget p1, p1, Lo6/e;->c:I

    .line 80
    .line 81
    const/4 p2, -0x1

    .line 82
    if-ne p1, p2, :cond_8

    .line 83
    .line 84
    return-void

    .line 85
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 90
    .line 91
    .line 92
    :goto_2
    iget-object p1, p0, Lm6/n;->b:Lo6/e;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 3

    .line 1
    iput p1, p0, Lm6/n;->q:I

    .line 2
    .line 3
    invoke-direct {p0}, Lm6/n;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lm6/n;->m:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lm6/n;->m:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lm6/n;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lm6/n;->u:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private setPlayOrPausePlayAnimation(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0}, Lm6/n;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget p1, p0, Lm6/n;->p:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lm6/n;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/n;->n:Lcom/auraudio/music/online/onlinesource/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lm6/n;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/n;->n:Lcom/auraudio/music/online/onlinesource/b;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public W1(Lcom/auraudio/music/online/onlinesource/a;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->create(Lcom/auraudio/music/online/onlinesource/a;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 17
    .line 18
    const-string v2, "ClassifyName"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    const-string v1, "Name"

    .line 24
    .line 25
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    const-string v1, "CoverUrl"

    .line 31
    .line 32
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, ""

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const-string v1, "ArtistId"

    .line 57
    .line 58
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public X1(Lcom/auraudio/music/online/onlinesource/a;)V
    .locals 14

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->create(Lcom/auraudio/music/online/onlinesource/a;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, LH4/h;

    .line 24
    .line 25
    new-instance v11, Lp6/d;

    .line 26
    .line 27
    iget-object v3, p0, Lm6/n;->l:Ljava/lang/String;

    .line 28
    .line 29
    iget-wide v4, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 30
    .line 31
    long-to-int v4, v4

    .line 32
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v7, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v8, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDescription:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v9, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 41
    .line 42
    iget-wide v12, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtistId:J

    .line 43
    .line 44
    long-to-int v10, v12

    .line 45
    move-object v2, v11

    .line 46
    invoke-direct/range {v2 .. v10}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    const/16 p1, 0x28

    .line 50
    .line 51
    const/16 v2, 0x27

    .line 52
    .line 53
    invoke-direct {v1, p1, v2, v11}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const p2, 0x7f0d017b

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lm6/n;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lm6/n;->initRecyclerView()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lm6/n;->registerEventBus()V

    .line 16
    .line 17
    .line 18
    iget-object p2, p0, Lm6/n;->h:Landroid/widget/ProgressBar;

    .line 19
    .line 20
    const/4 p3, 0x0

    .line 21
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, p3}, Lm6/n;->V1(Z)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm6/n;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(Ln6/c;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Ln6/c;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-boolean p1, p0, Lm6/n;->c:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Lm6/n;->V1(Z)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lm6/n;->b:Lo6/e;

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    invoke-virtual {p1, v0}, Lo6/e;->setLoadPlayPosition(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, Lm6/n;->d:Z

    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lm6/n;->c:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, Lm6/n;->d:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lm6/n;->V1(Z)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object p1, p0, Lm6/n;->b:Lo6/e;

    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 22
    .line 23
    .line 24
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "tracks"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lm6/n;->b:Lo6/e;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lm6/n;->checkPlayPosition()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lm6/n;->b:Lo6/e;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lm6/n;->o:Lm6/n$h;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lm6/n;->o:Lm6/n$h;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lm6/n;->o:Lm6/n$h;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
