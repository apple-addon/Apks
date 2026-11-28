.class public Lz5/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz5/Y0;


# static fields
.field public static final f:I = 0x64


# instance fields
.field public a:Lz5/Y0$a;

.field public b:Landroid/app/Activity;

.field public c:Landroid/app/Activity;

.field public d:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public e:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A(Lz5/P;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lz5/P;->V(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Lz5/P;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/P;->W()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lz5/P;Ly4/d;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lz5/P;->R(Ly4/d;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Lz5/P;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz5/P;->U(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E(Lz5/P;Ljava/util/List;Landroid/content/Context;Ly4/d;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p9}, Lz5/P;->a0(Ljava/util/List;Landroid/content/Context;Ly4/d;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F(Lz5/P;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lz5/P;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G(Lz5/P;)Lz5/Y0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H(Lz5/P;)I
    .locals 0

    .line 1
    iget p0, p0, Lz5/P;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic I(Lz5/P;Ly4/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz5/P;->M(Ly4/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J(Lz5/P;Lu4/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz5/P;->N(Lu4/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static K(Ly4/d;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v1, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, Lz5/P;->L(Ly4/d;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-interface {v1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const/4 v0, 0x0

    .line 61
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 66
    .line 67
    return-object p0
.end method

.method public static L(Ly4/d;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;
    .locals 5

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ly4/d;->i0()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbum(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Ly4/d;->j0()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setArtist(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Ly4/d;->l0()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbumId(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Ly4/d;->s0()Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v2, ""

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setBitrate(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setCdNo(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDuration(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {p0}, Ly4/d;->getId()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v3, v4}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIcon(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Ly4/d;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDescription(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Ly4/d;->getId()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setId(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Ly4/d;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setName(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Ly4/d;->f2()Ljava/lang/Long;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    if-eqz v3, :cond_0

    .line 99
    .line 100
    new-instance v3, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Ly4/d;->f2()Ljava/lang/Long;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    goto :goto_0

    .line 120
    :cond_0
    const-string v3, "0"

    .line 121
    .line 122
    :goto_0
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setSize(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setTrackNo(I)V

    .line 126
    .line 127
    .line 128
    const/4 v1, 0x1

    .line 129
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setResourceExists(Z)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v1, p0}, Lu4/b;->G(Ly4/d;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setUrl(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setComposer(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setFormat(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIsrc(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setWorkName(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-object v0
.end method

.method private P(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly4/d;",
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
    iget-object p1, p0, Lz5/P;->d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, ""

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Ly4/d;

    .line 62
    .line 63
    invoke-static {v2}, Lz5/P;->L(Ly4/d;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lz5/P;->d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 83
    .line 84
    return-object p1
.end method

.method public static synthetic Z(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll6/b;->j(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    instance-of p1, p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    check-cast p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public static synthetic b0(Landroid/content/Context;)V
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 6
    .line 7
    const-string v0, "loading..."

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private d0()V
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

.method private e0(Landroid/content/Context;Ly4/d;)V
    .locals 9

    .line 1
    new-instance v6, LP6/A;

    .line 2
    .line 3
    const v0, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x62

    .line 7
    .line 8
    invoke-direct {v6, p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v6, v1}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const v3, 0x7f130054

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const v3, 0x7f130631

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2}, Ly4/d;->w2()Ly4/w$a$d;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    invoke-virtual {p2}, Ly4/d;->w2()Ly4/w$a$d;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Ly4/w$a$d;->a()Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_0

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const v3, 0x7f130588

    .line 82
    .line 83
    .line 84
    :goto_0
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    goto :goto_1

    .line 89
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const v3, 0x7f130487

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :goto_1
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6}, LP6/A;->s()Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const v3, 0x7f0a0258

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    move-object v7, v1

    .line 112
    check-cast v7, Landroid/widget/ListView;

    .line 113
    .line 114
    iget-object v1, v6, LP6/A;->f:Landroid/widget/TextView;

    .line 115
    .line 116
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 124
    .line 125
    const/4 v3, 0x0

    .line 126
    invoke-direct {v1, p1, v2, v3, v0}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 130
    .line 131
    .line 132
    new-instance v8, Lz5/L;

    .line 133
    .line 134
    move-object v0, v8

    .line 135
    move-object v1, p0

    .line 136
    move-object v3, p1

    .line 137
    move-object v4, p2

    .line 138
    move-object v5, v6

    .line 139
    invoke-direct/range {v0 .. v5}, Lz5/L;-><init>(Lz5/P;Ljava/util/List;Landroid/content/Context;Ly4/d;LP6/A;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7, v8}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v6}, LP6/A;->show()V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method private f0()V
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

.method public static synthetic g(Lz5/P;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lz5/P;->X(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lz5/P;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/P;->T()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lz5/P;->b0(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Lz5/P;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/P;->Q()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lz5/P;Ly4/d;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lz5/P;->S(Ly4/d;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lz5/P;->Z(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final M(Ly4/d;)V
    .locals 5

    .line 1
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lu4/b;->o()Ly4/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lu4/b;->o()Ly4/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ly4/c;->e()Ly4/u;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lu4/b;->o()Ly4/c;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ly4/c;->e()Ly4/u;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Ly4/u;->f()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    :goto_0
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Lz5/P$b;

    .line 50
    .line 51
    invoke-direct {v1, p0, p1}, Lz5/P$b;-><init>(Lz5/P;Ly4/d;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Lu4/b;->f(Lu4/b$E;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual {p1}, Ly4/d;->w2()Ly4/w$a$d;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    invoke-virtual {p1}, Ly4/d;->w2()Ly4/w$a$d;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Ly4/w$a$d;->a()Ljava/lang/Boolean;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    const/4 v1, 0x0

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    :goto_1
    const/4 v1, 0x1

    .line 82
    :goto_2
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {p1}, Ly4/d;->getId()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    new-instance v4, Lz5/P$c;

    .line 91
    .line 92
    invoke-direct {v4, p0, p1, v1}, Lz5/P$c;-><init>(Lz5/P;Ly4/d;Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v0, v3, v1, v4}, Lu4/b;->K(Ljava/lang/String;Ljava/lang/String;ZLu4/b$G;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final N(Lu4/a;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu4/a<",
            "Ly4/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Lu4/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lz5/P$d;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lz5/P$d;-><init>(Lz5/P;Lu4/a;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lu4/b;->w(Lu4/a;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "Album,SortName"

    .line 25
    .line 26
    const-string v5, "Ascending"

    .line 27
    .line 28
    iget v0, p0, Lz5/P;->e:I

    .line 29
    .line 30
    mul-int/lit8 v8, v0, 0x64

    .line 31
    .line 32
    new-instance v10, Lz5/P$e;

    .line 33
    .line 34
    invoke-direct {v10, p0, p1}, Lz5/P$e;-><init>(Lz5/P;Lu4/a;)V

    .line 35
    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    const/16 v9, 0x64

    .line 40
    .line 41
    invoke-virtual/range {v2 .. v10}, Lu4/b;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILu4/b$G;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception v0

    .line 46
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    const-string v1, "error"

    .line 50
    .line 51
    invoke-interface {p1, v0, v1}, Lu4/a;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public final O(Ly4/d;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    new-instance v0, Lz5/H;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lz5/H;-><init>(Lz5/P;Ly4/d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic Q()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/P;->updateUI()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic R(Ly4/d;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 7

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lz5/P;->c:Landroid/app/Activity;

    .line 4
    .line 5
    const v1, 0x7f130737

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iget-object v3, p0, Lz5/P;->c:Landroid/app/Activity;

    .line 22
    .line 23
    const v4, 0x7f1301d8

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    iget-object v2, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move-object v2, v0

    .line 40
    :goto_0
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object v3, p2, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object v3, v0

    .line 49
    :goto_1
    iget-object v4, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    iget-object v5, p0, Lz5/P;->c:Landroid/app/Activity;

    .line 54
    .line 55
    const v6, 0x7f1301d7

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_2

    .line 67
    .line 68
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 69
    .line 70
    :cond_2
    invoke-virtual {p1, v3}, Ly4/d;->x3(Ljava/lang/String;)Ly4/d;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1, v1}, Ly4/d;->t(Ljava/util/List;)Ly4/d;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1, v0}, Ly4/d;->m(Ljava/lang/String;)Ly4/d;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, v2}, Ly4/d;->n(Ljava/lang/String;)Ly4/d;

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lz5/P;->c:Landroid/app/Activity;

    .line 86
    .line 87
    new-instance p2, Lz5/C;

    .line 88
    .line 89
    invoke-direct {p2, p0}, Lz5/C;-><init>(Lz5/P;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    return-void
.end method

.method public final synthetic S(Ly4/d;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 1

    .line 1
    if-ltz p2, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, Lz5/E;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lz5/E;-><init>(Lz5/P;Ly4/d;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p3, p4, v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getOnlineAudioMeta(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final synthetic T()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/Y0$a;->P0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic U(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lz5/Y0$a;->m(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 11
    .line 12
    invoke-interface {p1}, Lz5/Y0$a;->I()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic V(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    new-instance v0, Lz5/F;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lz5/F;-><init>(Lz5/P;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 16
    .line 17
    .line 18
    new-instance p2, Lz5/G;

    .line 19
    .line 20
    invoke-direct {p2, p0, p1}, Lz5/G;-><init>(Lz5/P;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final synthetic W()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/Y0$a;->P0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic X(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lz5/Y0$a;->m(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 11
    .line 12
    invoke-interface {p1}, Lz5/Y0$a;->I()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 16
    .line 17
    invoke-interface {p1}, Lz5/Y0$a;->q0()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final synthetic Y(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lz5/P;->b:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lz5/B;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lz5/B;-><init>(Lz5/P;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    :goto_0
    if-ge v2, v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 37
    .line 38
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->checkSameWithPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_1

    .line 53
    .line 54
    const-string p1, "\u5f53\u524d\u6b4c\u66f2\u64ad\u653e\u5217\u8868\u4e0d\u4e00\u81f4,\u521b\u5efa"

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->invalidCurrentList()V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->disable()V

    .line 78
    .line 79
    .line 80
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_2

    .line 85
    .line 86
    new-instance p1, Landroid/content/Intent;

    .line 87
    .line 88
    iget-object v0, p0, Lz5/P;->c:Landroid/app/Activity;

    .line 89
    .line 90
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 91
    .line 92
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lz5/P;->c:Landroid/app/Activity;

    .line 96
    .line 97
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    iget-object p1, p0, Lz5/P;->b:Landroid/app/Activity;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 104
    .line 105
    .line 106
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object v0, p0, Lz5/P;->b:Landroid/app/Activity;

    .line 111
    .line 112
    new-instance v1, Lz5/D;

    .line 113
    .line 114
    invoke-direct {v1, p0, p2, p1}, Lz5/D;-><init>(Lz5/P;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/Y0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lz5/P;->P(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic a0(Ljava/util/List;Landroid/content/Context;Ly4/d;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 2

    .line 1
    invoke-interface {p1, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p5

    .line 11
    const p6, 0x7f130054

    .line 12
    .line 13
    .line 14
    invoke-virtual {p5, p6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p5

    .line 18
    invoke-virtual {p1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p5

    .line 22
    const-string p6, ""

    .line 23
    .line 24
    const/4 p7, 0x0

    .line 25
    if-eqz p5, :cond_1

    .line 26
    .line 27
    move-object p1, p2

    .line 28
    check-cast p1, Landroid/app/Activity;

    .line 29
    .line 30
    new-instance p5, Lz5/I;

    .line 31
    .line 32
    invoke-direct {p5, p2}, Lz5/I;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p5}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    new-instance p5, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 39
    .line 40
    invoke-direct {p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance p8, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {p8}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p8, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    invoke-virtual {p8, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p6

    .line 62
    invoke-virtual {p5, p6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p6

    .line 69
    invoke-virtual {p5, p6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance p6, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {p6}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-static {p3}, Lz5/P;->L(Ly4/d;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-interface {p6, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    invoke-virtual {p5, p6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    invoke-virtual {p3, p5}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    new-instance p5, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 98
    .line 99
    .line 100
    move-result p6

    .line 101
    invoke-direct {p5, p6}, Ljava/util/ArrayList;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 105
    .line 106
    .line 107
    move-result p6

    .line 108
    :goto_0
    if-ge p7, p6, :cond_0

    .line 109
    .line 110
    invoke-virtual {p3, p7}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 111
    .line 112
    .line 113
    move-result-object p8

    .line 114
    check-cast p8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 115
    .line 116
    invoke-interface {p5, p8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    add-int/lit8 p7, p7, 0x1

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_0
    new-instance p3, Lz5/J;

    .line 123
    .line 124
    invoke-direct {p3, p2, p5}, Lz5/J;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, p3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 128
    .line 129
    .line 130
    goto/16 :goto_2

    .line 131
    .line 132
    :cond_1
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 133
    .line 134
    .line 135
    move-result-object p5

    .line 136
    const p8, 0x7f130057

    .line 137
    .line 138
    .line 139
    invoke-virtual {p5, p8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p5

    .line 143
    invoke-virtual {p1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p5

    .line 147
    if-eqz p5, :cond_3

    .line 148
    .line 149
    new-instance p1, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 150
    .line 151
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 152
    .line 153
    .line 154
    new-instance p5, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 163
    .line 164
    .line 165
    move-result-wide p8

    .line 166
    invoke-virtual {p5, p8, p9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p5

    .line 173
    invoke-virtual {p1, p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p5

    .line 180
    invoke-virtual {p1, p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    new-instance p5, Ljava/util/ArrayList;

    .line 184
    .line 185
    invoke-direct {p5}, Ljava/util/ArrayList;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-static {p3}, Lz5/P;->L(Ly4/d;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    invoke-interface {p5, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 196
    .line 197
    .line 198
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 199
    .line 200
    .line 201
    move-result-object p3

    .line 202
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    new-instance p3, Ljava/util/ArrayList;

    .line 207
    .line 208
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 209
    .line 210
    .line 211
    move-result p5

    .line 212
    invoke-direct {p3, p5}, Ljava/util/ArrayList;-><init>(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 216
    .line 217
    .line 218
    move-result p5

    .line 219
    :goto_1
    if-ge p7, p5, :cond_2

    .line 220
    .line 221
    invoke-virtual {p1, p7}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 222
    .line 223
    .line 224
    move-result-object p6

    .line 225
    check-cast p6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 226
    .line 227
    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    add-int/lit8 p7, p7, 0x1

    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_2
    invoke-static {p2, p3}, Ll6/b;->e(Landroid/content/Context;Ljava/util/List;)V

    .line 234
    .line 235
    .line 236
    goto/16 :goto_2

    .line 237
    .line 238
    :cond_3
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 239
    .line 240
    .line 241
    move-result-object p5

    .line 242
    const p8, 0x7f130631

    .line 243
    .line 244
    .line 245
    invoke-virtual {p5, p8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p5

    .line 249
    invoke-virtual {p1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result p5

    .line 253
    if-eqz p5, :cond_4

    .line 254
    .line 255
    new-instance p1, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 256
    .line 257
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 258
    .line 259
    .line 260
    new-instance p5, Ljava/lang/StringBuilder;

    .line 261
    .line 262
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 269
    .line 270
    .line 271
    move-result-wide p8

    .line 272
    invoke-virtual {p5, p8, p9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p5

    .line 279
    invoke-virtual {p1, p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p5

    .line 286
    invoke-virtual {p1, p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    new-instance p5, Ljava/util/ArrayList;

    .line 290
    .line 291
    invoke-direct {p5}, Ljava/util/ArrayList;-><init>()V

    .line 292
    .line 293
    .line 294
    invoke-static {p3}, Lz5/P;->L(Ly4/d;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 295
    .line 296
    .line 297
    move-result-object p3

    .line 298
    invoke-interface {p5, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    invoke-virtual {p1, p5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 302
    .line 303
    .line 304
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 305
    .line 306
    .line 307
    move-result-object p3

    .line 308
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1, p7}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 317
    .line 318
    invoke-static {p7, p2, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->showSongInfo(ILandroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 319
    .line 320
    .line 321
    goto :goto_2

    .line 322
    :cond_4
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 323
    .line 324
    .line 325
    move-result-object p5

    .line 326
    const p6, 0x7f130487

    .line 327
    .line 328
    .line 329
    invoke-virtual {p5, p6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object p5

    .line 333
    invoke-virtual {p5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result p5

    .line 337
    if-nez p5, :cond_5

    .line 338
    .line 339
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    const p5, 0x7f130588

    .line 344
    .line 345
    .line 346
    invoke-virtual {p2, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result p1

    .line 354
    if-eqz p1, :cond_6

    .line 355
    .line 356
    :cond_5
    invoke-virtual {p0, p3}, Lz5/P;->M(Ly4/d;)V

    .line 357
    .line 358
    .line 359
    :cond_6
    :goto_2
    invoke-virtual {p4}, LP6/A;->dismiss()V

    .line 360
    .line 361
    .line 362
    return-void
.end method

.method public final c0(Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly4/d;",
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
    if-ltz p2, :cond_4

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
    check-cast v0, Ly4/d;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    invoke-direct {p0, p1}, Lz5/P;->P(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    new-instance v0, Ljava/lang/Thread;

    .line 30
    .line 31
    new-instance v1, Lz5/K;

    .line 32
    .line 33
    invoke-direct {v1, p0, p1, p2}, Lz5/K;-><init>(Lz5/P;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 34
    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 40
    .line 41
    .line 42
    :cond_4
    :goto_0
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public h(Lz5/Y0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lz5/P;->b:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lz5/P;->c:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {p0}, Lz5/P;->d0()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public onClickBatchModelButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/Y0$a;->s()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lz5/Y0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lz5/P;->b:Landroid/app/Activity;

    .line 15
    .line 16
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 17
    .line 18
    invoke-interface {v0}, Lz5/Y0$a;->q()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, Ly4/d;

    .line 27
    .line 28
    invoke-direct {p0, p1, p2}, Lz5/P;->e0(Landroid/content/Context;Ly4/d;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz5/P;->f0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 3
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lz5/Y0$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$c;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$d;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$e;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 13
    invoke-virtual {p0}, Lz5/P;->updateDatas()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_2

    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/LocalFragmentTool;->getInstance()Lcom/auraudio/music/tools/LocalFragmentTool;

    move-result-object p1

    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/LocalFragmentTool;->isFragmentNowShow(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    iget-object p1, p0, Lz5/P;->c:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/LocalFragmentTool;->getInstance()Lcom/auraudio/music/tools/LocalFragmentTool;

    move-result-object p1

    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/LocalFragmentTool;->isFragmentNowShow(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 11
    iget-object p1, p0, Lz5/P;->c:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    :cond_1
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LH4/D;

    sget-object v1, LH4/D;->c:Ljava/lang/String;

    const/4 v2, -0x1

    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_2
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 5
    invoke-virtual {p1}, Lw6/a;->a()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lw6/a;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    iget-object p1, p0, Lz5/P;->a:Lz5/Y0$a;

    invoke-interface {p1}, Lz5/Y0$a;->v()V

    :cond_1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lz5/Y0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p3}, Lz5/P;->c0(Ljava/util/List;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onListViewScrolledBottom()V
    .locals 1

    .line 1
    const-string v0, "onListViewScrolledBottom"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lz5/P;->e:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    iput v0, p0, Lz5/P;->e:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lz5/P;->updateDatas()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public playByRandomMode()V
    .locals 1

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public refreshData()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lz5/P;->e:I

    .line 3
    .line 4
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 5
    .line 6
    invoke-interface {v0}, Lz5/Y0$a;->clearData()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lz5/P;->updateDatas()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public updateDatas()V
    .locals 3

    .line 1
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx5/a;->a()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lw5/b;->h()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, LA5/a;->d(Ljava/lang/String;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Lx5/a;->m(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 33
    .line 34
    invoke-interface {v0}, Lz5/Y0$a;->clearData()V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lx5/a;->a()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Ly4/d;

    .line 60
    .line 61
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2, v1}, Lu4/b;->G(Ly4/d;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iput-object v2, v1, Ly4/d;->Yb:Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 73
    .line 74
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1}, Lx5/a;->a()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v0, v1}, Lz5/Y0$a;->E(Ljava/util/List;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P;->a:Lz5/Y0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
