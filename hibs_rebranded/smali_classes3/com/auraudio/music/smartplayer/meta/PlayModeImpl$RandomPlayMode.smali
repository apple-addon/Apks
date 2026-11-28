.class Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;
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
    name = "RandomPlayMode"
.end annotation


# instance fields
.field mRandom:Ljava/util/Random;

.field old_count:I

.field random_num:I

.field random_songlist:Ljava/util/List;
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
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/Random;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->mRandom:Ljava/util/Random;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->old_count:I

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I
    .locals 10

    .line 1
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "tag-t RandomPlayMode next"

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->old_count:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    const/4 v4, 0x0

    .line 20
    if-ne v2, v1, :cond_0

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_5

    .line 29
    .line 30
    :cond_0
    if-eqz v1, :cond_5

    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->mRandom:Ljava/util/Random;

    .line 38
    .line 39
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v5

    .line 43
    invoke-virtual {v2, v5, v6}, Ljava/util/Random;->setSeed(J)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    new-instance v5, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v6, "mindex:"

    .line 66
    .line 67
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {p2, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 p2, v1, -0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    const-string v2, "Audi null"

    .line 84
    .line 85
    invoke-virtual {p2, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    move p2, v1

    .line 89
    const/4 v2, 0x0

    .line 90
    :goto_0
    new-array v5, p2, [I

    .line 91
    .line 92
    const/4 v6, 0x0

    .line 93
    const/4 v7, 0x0

    .line 94
    :goto_1
    add-int/lit8 v8, v1, -0x1

    .line 95
    .line 96
    if-ge v6, v8, :cond_3

    .line 97
    .line 98
    if-ne v6, v2, :cond_2

    .line 99
    .line 100
    add-int/lit8 v7, v7, 0x1

    .line 101
    .line 102
    :cond_2
    aput v7, v5, v6

    .line 103
    .line 104
    add-int/2addr v7, v3

    .line 105
    add-int/lit8 v6, v6, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    new-array v2, v8, [I

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    :goto_2
    if-ge v6, v8, :cond_4

    .line 112
    .line 113
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->mRandom:Ljava/util/Random;

    .line 114
    .line 115
    invoke-virtual {v7}, Ljava/util/Random;->nextInt()I

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    add-int/lit8 v9, p2, -0x1

    .line 120
    .line 121
    rem-int/2addr v7, p2

    .line 122
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    aget v7, v5, p2

    .line 127
    .line 128
    aput v7, v2, v6

    .line 129
    .line 130
    aget v7, v5, v9

    .line 131
    .line 132
    aput v7, v5, p2

    .line 133
    .line 134
    add-int/lit8 v6, v6, 0x1

    .line 135
    .line 136
    move p2, v9

    .line 137
    goto :goto_2

    .line 138
    :cond_4
    const/4 p2, 0x0

    .line 139
    :goto_3
    if-ge p2, v8, :cond_5

    .line 140
    .line 141
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 142
    .line 143
    aget v6, v2, p2

    .line 144
    .line 145
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    add-int/lit8 p2, p2, 0x1

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_5
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->old_count:I

    .line 156
    .line 157
    if-gt v1, v3, :cond_6

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->access$000()Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    if-eqz p2, :cond_7

    .line 165
    .line 166
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->access$000()Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-interface {p2, p1, v0}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;->nextPos(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    const/4 p2, -0x1

    .line 175
    if-eq p2, p1, :cond_7

    .line 176
    .line 177
    return p1

    .line 178
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 179
    .line 180
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    check-cast p1, Ljava/lang/Integer;

    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 191
    .line 192
    invoke-interface {p2, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move v4, p1

    .line 196
    :goto_4
    return v4
.end method

.method public previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I
    .locals 8

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->lastAudioItemList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x1

    .line 19
    if-lez v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    sub-int/2addr v1, v2

    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    sub-int/2addr p1, v2

    .line 47
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    sub-int/2addr p2, v2

    .line 62
    invoke-interface {v0, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    return p1

    .line 66
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 67
    .line 68
    .line 69
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->old_count:I

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    if-ne v0, p2, :cond_1

    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_6

    .line 81
    .line 82
    :cond_1
    if-eqz p2, :cond_6

    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->mRandom:Ljava/util/Random;

    .line 90
    .line 91
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 92
    .line 93
    .line 94
    move-result-wide v3

    .line 95
    invoke-virtual {v0, v3, v4}, Ljava/util/Random;->setSeed(J)V

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_2

    .line 107
    .line 108
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    add-int/lit8 v0, p2, -0x1

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    move v0, p2

    .line 116
    const/4 p1, 0x0

    .line 117
    :goto_0
    new-array v3, v0, [I

    .line 118
    .line 119
    const/4 v4, 0x0

    .line 120
    const/4 v5, 0x0

    .line 121
    :goto_1
    add-int/lit8 v6, p2, -0x1

    .line 122
    .line 123
    if-ge v4, v6, :cond_4

    .line 124
    .line 125
    if-ne v4, p1, :cond_3

    .line 126
    .line 127
    add-int/lit8 v5, v5, 0x1

    .line 128
    .line 129
    :cond_3
    aput v5, v3, v4

    .line 130
    .line 131
    add-int/2addr v5, v2

    .line 132
    add-int/lit8 v4, v4, 0x1

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_4
    new-array p1, v6, [I

    .line 136
    .line 137
    const/4 v4, 0x0

    .line 138
    :goto_2
    if-ge v4, v6, :cond_5

    .line 139
    .line 140
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->mRandom:Ljava/util/Random;

    .line 141
    .line 142
    invoke-virtual {v5}, Ljava/util/Random;->nextInt()I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    add-int/lit8 v7, v0, -0x1

    .line 147
    .line 148
    rem-int/2addr v5, v0

    .line 149
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    aget v5, v3, v0

    .line 154
    .line 155
    aput v5, p1, v4

    .line 156
    .line 157
    aget v5, v3, v7

    .line 158
    .line 159
    aput v5, v3, v0

    .line 160
    .line 161
    add-int/lit8 v4, v4, 0x1

    .line 162
    .line 163
    move v0, v7

    .line 164
    goto :goto_2

    .line 165
    :cond_5
    const/4 v0, 0x0

    .line 166
    :goto_3
    if-ge v0, v6, :cond_6

    .line 167
    .line 168
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 169
    .line 170
    aget v4, p1, v0

    .line 171
    .line 172
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    add-int/lit8 v0, v0, 0x1

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_6
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->old_count:I

    .line 183
    .line 184
    if-gt p2, v2, :cond_7

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 188
    .line 189
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    check-cast p1, Ljava/lang/Integer;

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$RandomPlayMode;->random_songlist:Ljava/util/List;

    .line 200
    .line 201
    invoke-interface {p2, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move v1, p1

    .line 205
    :goto_4
    return v1
.end method

.method public reset(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
    .locals 0

    return-void
.end method

.method public type()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 2
    .line 3
    return-object v0
.end method
