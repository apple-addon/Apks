.class public Le6/D;
.super Ld6/f;
.source "SourceFile"


# static fields
.field public static final n:Ljava/lang/String; = "QobuzSearchFragment"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld6/f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public O1(ILjava/lang/String;)Lcom/auraudio/music/online/onlinesource/b;
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    goto :goto_0

    .line 6
    :pswitch_0
    const-class p1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean;

    .line 7
    .line 8
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    const-class p1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;

    .line 16
    .line 17
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_2
    const-class p1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;

    .line 25
    .line 26
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_3
    const-class p1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean;

    .line 34
    .line 35
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 40
    .line 41
    :goto_0
    return-object p1

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public Q1(ILc6/b;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p2}, Lc6/b;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f2(ILjava/lang/String;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ld6/f;->i:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ""

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    iget v0, p0, Ld6/f;->f:I

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Ld6/f;->P1(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {p0}, Ld6/f;->N1()Lc6/a;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    move-object v3, p2

    .line 54
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public j2(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 13

    .line 1
    iget v0, p0, Ld6/f;->f:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const-string v2, "ALBUMS"

    .line 5
    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    :cond_0
    :goto_0
    move-object v4, v2

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    const/16 v1, 0x9

    .line 11
    .line 12
    if-ne v0, v1, :cond_2

    .line 13
    .line 14
    const-string v2, "PLAYLISTS"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_2
    const/16 v1, 0xa

    .line 18
    .line 19
    if-ne v0, v1, :cond_3

    .line 20
    .line 21
    const-string v2, "ARTISTS"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_3
    const/16 v1, 0x8

    .line 25
    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    const-string v2, "TRACKS"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    new-instance v0, Landroid/content/Intent;

    .line 32
    .line 33
    iget-object v1, p0, Ld6/f;->a:Landroid/content/Context;

    .line 34
    .line 35
    const-class v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 36
    .line 37
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, LH4/h;

    .line 48
    .line 49
    new-instance v2, Lp6/d;

    .line 50
    .line 51
    iget-wide v5, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 52
    .line 53
    long-to-int v5, v5

    .line 54
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v7, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v8, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v9, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDescription:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v10, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 63
    .line 64
    iget-wide v11, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtistId:J

    .line 65
    .line 66
    long-to-int v11, v11

    .line 67
    move-object v3, v2

    .line 68
    invoke-direct/range {v3 .. v11}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    const/16 p1, 0x2f

    .line 72
    .line 73
    const/16 v3, 0x2d

    .line 74
    .line 75
    invoke-direct {v1, p1, v3, v2}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
