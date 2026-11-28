.class public Lk5/x;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# instance fields
.field public a:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lt4/w0;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(Lk5/x;Lp4/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lk5/x;->S1(Lp4/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(Lk5/x;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lk5/x;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(Lk5/x;)LK6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lk5/x;->a:LK6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(Lk5/x;Ljava/util/List;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lk5/x;->W1(Ljava/util/List;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static Q1(Lt4/w0;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;
    .locals 5

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbum(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lt4/w0;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setArtist(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbumId(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setBitrate(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setCdNo(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDuration(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {p0}, Lt4/w0;->g()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Lp4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIcon(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lt4/w0;->j()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDescription(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lt4/w0;->g()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setId(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lt4/w0;->j()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setName(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setSize(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setTrackNo(I)V

    .line 71
    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setResourceExists(Z)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {p0}, Lt4/w0;->g()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {v2, p0}, Lp4/b;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setUrl(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setComposer(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setFormat(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIsrc(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setWorkName(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object v0
.end method

.method private S1(Lp4/c;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp4/c<",
            "Ljava/util/List<",
            "Lt4/w0;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Lp4/c;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lp4/b;->i()Lt4/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lp4/b;->i()Lt4/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lt4/e;->e()Lt4/b3;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lp4/b;->i()Lt4/e;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lt4/e;->e()Lt4/b3;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lt4/b3;->j()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :goto_0
    move-object v2, v0

    .line 45
    goto :goto_1

    .line 46
    :catch_0
    move-exception v0

    .line 47
    goto :goto_2

    .line 48
    :cond_0
    const/4 v0, 0x0

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    if-nez v2, :cond_1

    .line 51
    .line 52
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, Lk5/x$d;

    .line 57
    .line 58
    invoke-direct {v1, p0, p1}, Lk5/x$d;-><init>(Lk5/x;Lp4/c;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lp4/b;->d(Lp4/b$n;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v10, Lk5/x$e;

    .line 70
    .line 71
    invoke-direct {v10, p0, p1}, Lk5/x$e;-><init>(Lk5/x;Lp4/c;)V

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    const/4 v4, 0x0

    .line 76
    const/4 v5, 0x0

    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v7, 0x0

    .line 79
    const/16 v8, 0x1e

    .line 80
    .line 81
    const/4 v9, 0x0

    .line 82
    invoke-virtual/range {v1 .. v10}, Lp4/b;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lp4/b$p;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    const-string v1, "error"

    .line 90
    .line 91
    invoke-interface {p1, v0, v1}, Lp4/c;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :goto_3
    return-void
.end method

.method private T1(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt4/w0;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lt4/w0;

    .line 61
    .line 62
    invoke-static {v2}, Lk5/x;->Q1(Lt4/w0;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1
.end method

.method private U1(Landroid/view/View;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a06ee

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    new-instance v0, Lk5/x$a;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    new-instance v2, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    const v3, 0x7f0d01d4

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, p0, v1, v3, v2}, Lk5/x$a;-><init>(Lk5/x;Landroid/content/Context;ILjava/util/List;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lk5/x;->a:LK6/a;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-direct {v0, v1, v2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lk5/x;->a:LK6/a;

    .line 45
    .line 46
    new-instance v0, Lk5/x$b;

    .line 47
    .line 48
    invoke-direct {v0, p0}, Lk5/x$b;-><init>(Lk5/x;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, LK6/b;->setOnItemClickListener(LK6/b$c;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private W1(Ljava/util/List;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt4/w0;",
            ">;I)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-ltz p2, :cond_5

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lt4/w0;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    invoke-direct {p0, p1}, Lk5/x;->T1(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_3

    .line 27
    .line 28
    return-void

    .line 29
    :cond_3
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_4

    .line 43
    .line 44
    new-instance p1, Landroid/content/Intent;

    .line 45
    .line 46
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 47
    .line 48
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 49
    .line 50
    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 62
    .line 63
    .line 64
    :cond_5
    :goto_0
    return-void
.end method

.method public static synthetic y1(Lk5/x;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk5/x;->V1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Lk5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final synthetic V1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lk5/x;->a:LK6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public X1(Lp4/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp4/c<",
            "Ljava/util/List<",
            "Lt4/w0;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lk5/x$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lk5/x$c;-><init>(Lk5/x;Lp4/c;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lk5/x;->S1(Lp4/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public m(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk5/x;->b:Ljava/lang/String;

    .line 2
    .line 3
    new-instance p1, Lk5/w;

    .line 4
    .line 5
    invoke-direct {p1, p0}, Lk5/w;-><init>(Lk5/x;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p3, 0x7f0d01c5

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const p2, 0x7f0a0981

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroid/widget/TextView;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    const p3, 0x7f130259

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-direct {p0, p1}, Lk5/x;->U1(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method
