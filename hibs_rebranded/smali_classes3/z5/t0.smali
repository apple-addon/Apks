.class public Lz5/t0;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lz5/d1;


# static fields
.field public static final e:I = 0x1e


# instance fields
.field public a:Lz5/d1$a;

.field public b:Landroid/app/Activity;

.field public c:I

.field public d:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lz5/t0;->c:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lz5/t0;->lambda$showOptionMenu$2(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Lz5/t0;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C(Lz5/t0;)Lz5/d1$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lz5/t0;->a:Lz5/d1$a;

    .line 2
    .line 3
    return-object p0
.end method

.method private getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 8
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
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lz5/t0;->d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_3

    .line 16
    .line 17
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, ""

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Ly4/d;

    .line 66
    .line 67
    new-instance v4, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 68
    .line 69
    invoke-direct {v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Ly4/d;->i0()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbum(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3}, Ly4/d;->j0()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setArtist(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3}, Ly4/d;->l0()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbumId(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string v5, "1"

    .line 97
    .line 98
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setBitrate(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const/4 v5, 0x0

    .line 102
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setCdNo(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDuration(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3}, Ly4/d;->H0()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIcon(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Ly4/d;->getName()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDescription(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3}, Ly4/d;->getId()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setId(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3}, Ly4/d;->getName()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setName(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3}, Ly4/d;->f2()Ljava/lang/Long;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-eqz v6, :cond_1

    .line 141
    .line 142
    new-instance v6, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3}, Ly4/d;->f2()Ljava/lang/Long;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    goto :goto_1

    .line 162
    :cond_1
    move-object v6, v2

    .line 163
    :goto_1
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setSize(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setTrackNo(I)V

    .line 167
    .line 168
    .line 169
    const/4 v5, 0x1

    .line 170
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setResourceExists(Z)V

    .line 171
    .line 172
    .line 173
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-virtual {v5, v3}, Lu4/b;->G(Ly4/d;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setUrl(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :cond_2
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 187
    .line 188
    .line 189
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iput-object p1, p0, Lz5/t0;->d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 198
    .line 199
    :cond_3
    iget-object p1, p0, Lz5/t0;->d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 200
    .line 201
    return-object p1
.end method

.method private static synthetic lambda$showOptionMenu$0(Landroid/app/Activity;)V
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

.method private static synthetic lambda$showOptionMenu$1(Landroid/app/Activity;Ljava/util/List;)V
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

.method private static synthetic lambda$showOptionMenu$2(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    new-instance v0, Lz5/o0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lz5/o0;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    new-instance p1, Lz5/p0;

    .line 18
    .line 19
    invoke-direct {p1, p0, v0}, Lz5/p0;-><init>(Landroid/app/Activity;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$3(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll6/b;->e(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$4(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    new-instance p0, Lz5/q0;

    .line 10
    .line 11
    invoke-direct {p0, p1, v0}, Lz5/q0;-><init>(Landroid/app/Activity;Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$5(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    check-cast p4, Ljava/lang/String;

    .line 6
    .line 7
    const/4 p5, 0x0

    .line 8
    invoke-interface {p0, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p5

    .line 12
    invoke-virtual {p4, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p5

    .line 16
    if-eqz p5, :cond_0

    .line 17
    .line 18
    new-instance p0, Ljava/lang/Thread;

    .line 19
    .line 20
    new-instance p4, Lz5/l0;

    .line 21
    .line 22
    invoke-direct {p4, p1, p2}, Lz5/l0;-><init>(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, p4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p5, 0x1

    .line 33
    invoke-interface {p0, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    new-instance p0, Ljava/lang/Thread;

    .line 44
    .line 45
    new-instance p4, Lz5/m0;

    .line 46
    .line 47
    invoke-direct {p4, p2, p1}, Lz5/m0;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, p4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private playSongWhenItemClick(Ljava/util/List;I)V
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
    const/4 v0, -0x1

    .line 5
    if-ne v0, p2, :cond_1

    .line 6
    .line 7
    return-void

    .line 8
    :cond_1
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ly4/d;

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    return-void

    .line 17
    :cond_2
    invoke-direct {p0, p1}, Lz5/t0;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_3

    .line 22
    .line 23
    return-void

    .line 24
    :cond_3
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_4

    .line 38
    .line 39
    new-instance p2, Landroid/content/Intent;

    .line 40
    .line 41
    iget-object v0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 42
    .line 43
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 44
    .line 45
    invoke-direct {p2, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 49
    .line 50
    invoke-virtual {v0, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    iget-object p2, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 55
    .line 56
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    iget-object p2, p0, Lz5/t0;->a:Lz5/d1$a;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p2, p1}, Lz5/d1$a;->m(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method private static showOptionMenu(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 6

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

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
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const v4, 0x7f130054

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const v4, 0x7f0a0258

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Landroid/widget/ListView;

    .line 55
    .line 56
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    new-instance v4, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    invoke-direct {v4, p0, v2, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 72
    .line 73
    .line 74
    new-instance v1, Lz5/n0;

    .line 75
    .line 76
    invoke-direct {v1, v2, p0, p1, v0}, Lz5/n0;-><init>(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, LP6/A;->show()V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static synthetic v(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lz5/t0;->lambda$showOptionMenu$3(Landroid/app/Activity;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lz5/t0;->lambda$showOptionMenu$5(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lz5/t0;->lambda$showOptionMenu$4(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lz5/t0;->lambda$showOptionMenu$0(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lz5/t0;->lambda$showOptionMenu$1(Landroid/app/Activity;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final D(Ljava/lang/String;Lu4/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu4/a<",
            "Ly4/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p2}, Lu4/a;->onStart()V

    .line 9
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
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lu4/b;->o()Ly4/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ly4/c;->e()Ly4/u;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lu4/b;->o()Ly4/c;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ly4/c;->e()Ly4/u;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Ly4/u;->f()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_0
    move-object v2, v0

    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    goto :goto_0

    .line 57
    :goto_1
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget v0, p0, Lz5/t0;->c:I

    .line 62
    .line 63
    mul-int/lit8 v5, v0, 0x1e

    .line 64
    .line 65
    new-instance v7, Lz5/t0$b;

    .line 66
    .line 67
    invoke-direct {v7, p0, p2}, Lz5/t0$b;-><init>(Lz5/t0;Lu4/a;)V

    .line 68
    .line 69
    .line 70
    const/16 v6, 0x1e

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    move-object v3, p1

    .line 74
    invoke-virtual/range {v1 .. v7}, Lu4/b;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILu4/b$G;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_3

    .line 78
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-interface {p2, p1, v0}, Lu4/a;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :goto_3
    return-void
.end method

.method public final E(Ljava/lang/String;Lu4/a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu4/a<",
            "Ly4/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p2}, Lu4/a;->onStart()V

    .line 9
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
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lu4/b;->o()Ly4/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ly4/c;->e()Ly4/u;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lu4/b;->o()Ly4/c;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ly4/c;->e()Ly4/u;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Ly4/u;->f()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_0
    move-object v2, v0

    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    goto :goto_0

    .line 57
    :goto_1
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v3, "SortName"

    .line 62
    .line 63
    const-string v4, "Ascending"

    .line 64
    .line 65
    iget v0, p0, Lz5/t0;->c:I

    .line 66
    .line 67
    mul-int/lit8 v7, v0, 0x1e

    .line 68
    .line 69
    new-instance v9, Lz5/t0$c;

    .line 70
    .line 71
    invoke-direct {v9, p0, p2}, Lz5/t0$c;-><init>(Lz5/t0;Lu4/a;)V

    .line 72
    .line 73
    .line 74
    const/16 v8, 0x1e

    .line 75
    .line 76
    const/4 v6, 0x0

    .line 77
    move-object v5, p1

    .line 78
    invoke-virtual/range {v1 .. v9}, Lu4/b;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILu4/b$G;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-interface {p2, p1, v0}, Lu4/a;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :goto_3
    return-void
.end method

.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/t0;->a:Lz5/d1$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/d1$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lz5/t0;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public d(Lz5/d1$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/t0;->a:Lz5/d1$a;

    .line 2
    .line 3
    iput-object p2, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 4
    .line 5
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 0

    .line 1
    return-void
.end method

.method public onClickChangeSortButton()V
    .locals 0

    .line 1
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lz5/t0;->a:Lz5/d1$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lz5/d1$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Lz5/t0;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    invoke-static {v0, p1}, Lz5/t0;->showOptionMenu(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public onClickPlayRandomButton()V
    .locals 0

    .line 1
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 5
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, Lz5/t0;->a:Lz5/d1$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lz5/d1$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$c;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$d;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 3
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$e;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 4
    invoke-virtual {p0}, Lz5/t0;->updateDatas()V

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
    iget-object p1, p0, Lz5/t0;->a:Lz5/d1$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lz5/d1$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p3}, Lz5/t0;->playSongWhenItemClick(Ljava/util/List;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onListViewScrolledBottom()V
    .locals 1

    .line 1
    iget v0, p0, Lz5/t0;->c:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lz5/t0;->c:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lz5/t0;->updateDatas()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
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
    iput v0, p0, Lz5/t0;->c:I

    .line 3
    .line 4
    invoke-virtual {p0}, Lz5/t0;->updateDatas()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public updateDatas()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz5/t0;->b:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    check-cast v0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->E3()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lz5/t0;->a:Lz5/d1$a;

    .line 15
    .line 16
    const-string v2, ""

    .line 17
    .line 18
    invoke-interface {v1, v2, v2, v2, v2}, Lz5/d1$a;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lz5/t0$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lz5/t0$a;-><init>(Lz5/t0;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, Lz5/t0;->E(Ljava/lang/String;Lu4/a;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public updateUI()V
    .locals 0

    .line 1
    return-void
.end method
