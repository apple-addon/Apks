.class Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$OrderPlayMode;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/IPlayMode;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OrderPlayMode"
.end annotation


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


# virtual methods
.method public next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 3
    .line 4
    const-string v2, "tag-t OrderPlayMode next"

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    add-int/2addr v1, v2

    .line 15
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-lt v1, v3, :cond_7

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    sub-int/2addr v5, v2

    .line 34
    invoke-interface {p1, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/Util;->isOnlinePlaylist(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    const/16 v6, 0x205

    .line 43
    .line 44
    if-eqz v4, :cond_6

    .line 45
    .line 46
    if-nez v5, :cond_6

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    sget-object v7, Lcom/auraudio/music/smartplayer/utils/NameString;->file_skip:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-virtual {v5, v7, v8, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    instance-of v7, v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;

    .line 63
    .line 64
    if-eqz v7, :cond_2

    .line 65
    .line 66
    if-eqz v5, :cond_1

    .line 67
    .line 68
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->isActive()Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-nez p2, :cond_1

    .line 73
    .line 74
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    sub-int/2addr p2, v2

    .line 79
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-eqz p1, :cond_0

    .line 84
    .line 85
    new-instance p2, Ljava/io/File;

    .line 86
    .line 87
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 88
    .line 89
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    new-array p2, v2, [Ljava/lang/Object;

    .line 97
    .line 98
    aput-object p1, p2, v0

    .line 99
    .line 100
    invoke-virtual {v4, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    invoke-virtual {v4, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_0
    invoke-virtual {v4, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 109
    .line 110
    .line 111
    :cond_1
    :goto_0
    return v1

    .line 112
    :cond_2
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->isActive()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-nez p1, :cond_3

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_3
    instance-of p1, v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/AlbumMediaListProvider;

    .line 120
    .line 121
    if-eqz p1, :cond_4

    .line 122
    .line 123
    return v1

    .line 124
    :cond_4
    if-eqz p2, :cond_5

    .line 125
    .line 126
    sub-int/2addr v3, v2

    .line 127
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    new-instance p2, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    .line 132
    .line 133
    new-array v0, v0, [Ljava/lang/Object;

    .line 134
    .line 135
    invoke-direct {p2, v6, v0}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    return v3

    .line 142
    :cond_5
    return v1

    .line 143
    :cond_6
    :goto_1
    if-eqz p2, :cond_7

    .line 144
    .line 145
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    new-instance p2, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    .line 150
    .line 151
    new-array v0, v0, [Ljava/lang/Object;

    .line 152
    .line 153
    invoke-direct {p2, v6, v0}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    move v1, v3

    .line 160
    nop

    .line 161
    :cond_7
    return v1
.end method

.method public previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    add-int/lit8 p1, p1, -0x1

    .line 6
    .line 7
    if-gez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    new-instance v0, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    .line 17
    .line 18
    const/16 v1, 0x204

    .line 19
    .line 20
    new-array v2, p1, [Ljava/lang/Object;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return p1
.end method

.method public reset(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
    .locals 0

    return-void
.end method

.method public type()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 2
    .line 3
    return-object v0
.end method
