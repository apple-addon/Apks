.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;
    }
.end annotation


# static fields
.field private static instance:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static execCook(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;Z)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isCooked()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->isExpired()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->findCooker(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-nez p0, :cond_2

    .line 33
    .line 34
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->logger:Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    new-instance p2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string p4, "playIndex error, can\'t find cooker for type : "

    .line 42
    .line 43
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;->onError()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    invoke-interface {p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;->cookMode(I)I

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    and-int/lit8 v0, p2, 0x1

    .line 73
    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-interface {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_3
    and-int/lit8 p2, p2, 0x2

    .line 90
    .line 91
    if-eqz p2, :cond_4

    .line 92
    .line 93
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;

    .line 94
    .line 95
    invoke-direct {p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;Z)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_4
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->logger:Lorg/apache/log4j/Logger;

    .line 103
    .line 104
    new-instance p2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string p4, "exec error,  can\'t cook audio "

    .line 110
    .line 111
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;->onError()V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->instance:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->instance:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->instance:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;

    .line 2
    .line 3
    invoke-direct {v0, p0, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;II)V

    .line 4
    .line 5
    .line 6
    const/4 p4, 0x1

    .line 7
    invoke-static {p1, p2, p3, v0, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->execCook(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;Z)V

    .line 8
    .line 9
    .line 10
    return p4
.end method

.method public playInternal(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z
    .locals 10

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance p3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v0, "playInternal error, no AudioInfo found at index "

    .line 15
    .line 16
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->logger:Lorg/apache/log4j/Logger;

    .line 37
    .line 38
    new-instance p3, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v0, "playInternal error, no cooked audio found at index "

    .line 44
    .line 45
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return v1

    .line 59
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->audioEntry()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getUri()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    const-string v5, "smb"

    .line 72
    .line 73
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_2

    .line 78
    .line 79
    const-string v5, "http"

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_3

    .line 86
    .line 87
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v6, "[common]"

    .line 93
    .line 94
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    :cond_3
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 112
    .line 113
    const/4 v5, -0x1

    .line 114
    if-eqz p1, :cond_9

    .line 115
    .line 116
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 127
    .line 128
    if-ne p1, v6, :cond_4

    .line 129
    .line 130
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 135
    .line 136
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->index()I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    move v5, p3

    .line 141
    move v7, v1

    .line 142
    const/4 v6, -0x1

    .line 143
    goto :goto_2

    .line 144
    :cond_4
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 145
    .line 146
    if-ne p1, v6, :cond_7

    .line 147
    .line 148
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-ge p3, p1, :cond_5

    .line 159
    .line 160
    move p3, p1

    .line 161
    :cond_5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 166
    .line 167
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-lez v0, :cond_6

    .line 172
    .line 173
    add-int v5, v0, p1

    .line 174
    .line 175
    :cond_6
    move v6, v5

    .line 176
    const/4 v7, 0x0

    .line 177
    move v5, p3

    .line 178
    goto :goto_2

    .line 179
    :cond_7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_9

    .line 190
    .line 191
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    check-cast p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 196
    .line 197
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length()I

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    if-lez p3, :cond_8

    .line 202
    .line 203
    add-int/2addr p3, p1

    .line 204
    move v5, p1

    .line 205
    move v6, p3

    .line 206
    :goto_0
    const/4 v7, 0x0

    .line 207
    goto :goto_2

    .line 208
    :cond_8
    move v5, p1

    .line 209
    :goto_1
    const/4 v6, -0x1

    .line 210
    goto :goto_0

    .line 211
    :cond_9
    move v5, p3

    .line 212
    goto :goto_1

    .line 213
    :goto_2
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getExtra()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    const/4 v9, 0x0

    .line 218
    move-object v3, p2

    .line 219
    invoke-virtual/range {v3 .. v9}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)Z

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 224
    .line 225
    .line 226
    move-result-object p3

    .line 227
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyMeta(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 228
    .line 229
    .line 230
    return p1
.end method
