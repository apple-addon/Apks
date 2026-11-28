.class public Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# static fields
.field public static final b:I = 0x71

.field public static final c:I = 0x4b

.field public static final d:I = 0x4c

.field public static final e:Ljava/lang/String; = "MediaButtonIntentReceiver"


# instance fields
.field public a:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->a:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->f(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;I)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->c(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LJ4/p;->b0()V

    .line 6
    .line 7
    .line 8
    if-gtz p2, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getFavPlaylistName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 21
    .line 22
    .line 23
    const p0, 0x7f130588

    .line 24
    .line 25
    .line 26
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    new-instance p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    .line 31
    .line 32
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->callback(I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final c(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ4/r;

    .line 6
    .line 7
    sget v1, LJ4/r;->e:I

    .line 8
    .line 9
    invoke-direct {v0, v1}, LJ4/r;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final d(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getFavPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-ltz v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getFavPlaylistName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 34
    .line 35
    .line 36
    const p2, 0x7f130588

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, LJ4/p;->b0()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylistName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-instance v3, LS4/c;

    .line 71
    .line 72
    invoke-direct {v3, p2, p1}, LS4/c;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v1, v0, p2, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->addToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    const/4 p1, 0x0

    .line 79
    iput-boolean p1, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->a:Z

    .line 80
    .line 81
    return-void
.end method

.method public final e(Landroid/content/Context;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->a:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const v1, 0x7f1301c8

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    iput-boolean p1, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->a:Z

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsPrivateCloud(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    const v0, 0x7f130048

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->d(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LJ4/p;->L:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_c

    .line 13
    .line 14
    const-string v0, "android.intent.extra.KEY_EVENT"

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Landroid/view/KeyEvent;

    .line 21
    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    const/4 v1, 0x1

    .line 41
    if-eq p2, v1, :cond_a

    .line 42
    .line 43
    const/4 v1, 0x2

    .line 44
    if-eq p2, v1, :cond_9

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    if-eq p2, v1, :cond_8

    .line 48
    .line 49
    const/4 v1, 0x4

    .line 50
    if-eq p2, v1, :cond_4

    .line 51
    .line 52
    const/4 v0, 0x5

    .line 53
    if-eq p2, v0, :cond_2

    .line 54
    .line 55
    goto/16 :goto_0

    .line 56
    .line 57
    :cond_2
    iget-boolean p2, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->a:Z

    .line 58
    .line 59
    if-eqz p2, :cond_3

    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->e(Landroid/content/Context;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 71
    .line 72
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_5

    .line 77
    .line 78
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playOrPause(Z)Z

    .line 79
    .line 80
    .line 81
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHibyProduct()Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    const-wide/16 v0, 0xc8

    .line 86
    .line 87
    if-eqz p2, :cond_6

    .line 88
    .line 89
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkDeviceIsModelN6()Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    if-nez p2, :cond_6

    .line 94
    .line 95
    new-instance p2, Landroid/os/Handler;

    .line 96
    .line 97
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 98
    .line 99
    .line 100
    new-instance v2, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$a;

    .line 101
    .line 102
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$a;-><init>(Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;Landroid/content/Context;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2, v2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-eqz p2, :cond_7

    .line 114
    .line 115
    new-instance p2, Landroid/os/Handler;

    .line 116
    .line 117
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 118
    .line 119
    .line 120
    new-instance v2, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$b;

    .line 121
    .line 122
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$b;-><init>(Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;Landroid/content/Context;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, v2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_7
    new-instance p2, Landroid/os/Handler;

    .line 130
    .line 131
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 132
    .line 133
    .line 134
    new-instance v2, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$c;

    .line 135
    .line 136
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$c;-><init>(Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;Landroid/content/Context;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, v2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playPrevious()Z

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playNext()Z

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_a
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_b

    .line 160
    .line 161
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->playpause()V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_b
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play()Z

    .line 170
    .line 171
    .line 172
    :goto_0
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->isOrderedBroadcast()Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-eqz p1, :cond_11

    .line 177
    .line 178
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->abortBroadcast()V

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_c
    const-string p1, "UPDATE_LHDC_BUTTON"

    .line 183
    .line 184
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_11

    .line 189
    .line 190
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    if-nez p1, :cond_d

    .line 199
    .line 200
    return-void

    .line 201
    :cond_d
    const-string v0, "button_value"

    .line 202
    .line 203
    invoke-virtual {p2, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 204
    .line 205
    .line 206
    move-result p2

    .line 207
    const/16 v0, 0x4b

    .line 208
    .line 209
    if-eq p2, v0, :cond_10

    .line 210
    .line 211
    const/16 v0, 0x4c

    .line 212
    .line 213
    if-eq p2, v0, :cond_f

    .line 214
    .line 215
    const/16 v0, 0x71

    .line 216
    .line 217
    if-eq p2, v0, :cond_e

    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_e
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play()Z

    .line 221
    .line 222
    .line 223
    goto :goto_1

    .line 224
    :cond_f
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playPrevious()Z

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_10
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playNext()Z

    .line 229
    .line 230
    .line 231
    :cond_11
    :goto_1
    return-void
.end method
