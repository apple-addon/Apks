.class public Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = -0x7d39a5df47338d6cL


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;-><init>(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;",
            "ZZ)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZ)V

    return-void
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/io/File;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_1
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 24
    .line 25
    :cond_2
    return-object p1
.end method

.method private generateAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;
    .locals 11

    .line 1
    new-instance v10, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    const/4 v9, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    move-object v0, v10

    .line 11
    move-object v1, p0

    .line 12
    move v4, p1

    .line 13
    invoke-direct/range {v0 .. v9}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v10
.end method

.method private getCueAudioFile(Lvd/c;Ljava/io/File;)Ljava/io/File;
    .locals 5

    .line 1
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_0

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lvd/j;

    .line 30
    .line 31
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 64
    .line 65
    new-instance v3, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v4, "/"

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    return-object v2

    .line 99
    :cond_2
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    new-instance v2, Ljava/io/File;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-static {v3, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    return-object v2

    .line 129
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 136
    .line 137
    invoke-virtual {p1}, Lvd/j;->c()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Ljava/lang/String;

    .line 146
    .line 147
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_4

    .line 159
    .line 160
    return-object v0

    .line 161
    :cond_4
    :goto_0
    return-object v1
.end method

.method private getStartLocationOfCueTrack(Lvd/p;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Lvd/p;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lvd/k;

    .line 25
    .line 26
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lvd/o;->b()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    mul-int/lit8 v0, v0, 0x3c

    .line 35
    .line 36
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lvd/o;->c()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    add-int/2addr v0, p1

    .line 45
    mul-int/lit16 v0, v0, 0x3e8

    .line 46
    .line 47
    return v0

    .line 48
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 49
    return p1
.end method


# virtual methods
.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public preProcessFiles()V
    .locals 27

    .line 1
    move-object/from16 v11, p0

    .line 2
    .line 3
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v12

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v13

    .line 13
    const/4 v9, 0x0

    .line 14
    const/4 v10, 0x0

    .line 15
    :goto_0
    if-ge v10, v12, :cond_12

    .line 16
    .line 17
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    move-object v8, v0

    .line 24
    check-cast v8, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v8}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const-string v7, "\\."

    .line 35
    .line 36
    const-string v6, "."

    .line 37
    .line 38
    const-string v5, "/"

    .line 39
    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    const-string v1, "m3u"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    const-string v1, "m3u8"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    move-object/from16 v23, v5

    .line 60
    .line 61
    move-object/from16 v24, v7

    .line 62
    .line 63
    move/from16 v16, v12

    .line 64
    .line 65
    move-object v12, v6

    .line 66
    goto/16 :goto_b

    .line 67
    .line 68
    :cond_1
    :goto_1
    new-instance v0, Ljava/io/File;

    .line 69
    .line 70
    invoke-direct {v0, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    new-instance v3, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    :try_start_0
    new-instance v1, Ljava/io/FileInputStream;

    .line 79
    .line 80
    invoke-direct {v1, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 81
    .line 82
    .line 83
    new-instance v2, Ljava/io/BufferedReader;

    .line 84
    .line 85
    new-instance v15, Ljava/io/InputStreamReader;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v16

    .line 91
    invoke-static/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/utils/Util;->converfile(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-direct {v15, v1, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {v2, v15}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    .line 99
    .line 100
    .line 101
    move v15, v9

    .line 102
    :goto_2
    :try_start_1
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-eqz v1, :cond_6

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    const-string v9, "#"

    .line 113
    .line 114
    invoke-virtual {v4, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-nez v4, :cond_5

    .line 119
    .line 120
    const-string v4, "\\\\"

    .line 121
    .line 122
    invoke-virtual {v1, v4, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_2

    .line 131
    .line 132
    :goto_3
    move-object v4, v1

    .line 133
    goto :goto_5

    .line 134
    :cond_2
    invoke-virtual {v1, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-eqz v4, :cond_3

    .line 139
    .line 140
    const-string v4, "./"

    .line 141
    .line 142
    invoke-virtual {v1, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    add-int/lit8 v4, v4, 0x2

    .line 147
    .line 148
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    new-instance v4, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    goto :goto_3

    .line 175
    :catch_0
    move-exception v0

    .line 176
    move-object v1, v3

    .line 177
    move-object/from16 v18, v8

    .line 178
    .line 179
    move/from16 v16, v12

    .line 180
    .line 181
    :goto_4
    move v9, v15

    .line 182
    goto/16 :goto_7

    .line 183
    .line 184
    :cond_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    goto :goto_3

    .line 207
    :goto_5
    invoke-virtual {v4, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    array-length v9, v1

    .line 212
    const/16 v16, 0x1

    .line 213
    .line 214
    add-int/lit8 v9, v9, -0x1

    .line 215
    .line 216
    if-ltz v9, :cond_4

    .line 217
    .line 218
    array-length v9, v1

    .line 219
    add-int/lit8 v9, v9, -0x1

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_4
    const/4 v9, 0x0

    .line 223
    :goto_6
    aget-object v1, v1, v9

    .line 224
    .line 225
    invoke-virtual {v1, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    const/4 v9, 0x0

    .line 230
    aget-object v17, v1, v9

    .line 231
    .line 232
    new-instance v9, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 233
    .line 234
    const/16 v18, 0x100

    .line 235
    .line 236
    const/16 v19, 0x0

    .line 237
    .line 238
    move-object v1, v9

    .line 239
    move-object/from16 v20, v2

    .line 240
    .line 241
    move-object/from16 v2, p0

    .line 242
    .line 243
    move-object/from16 v21, v3

    .line 244
    .line 245
    move-object v3, v4

    .line 246
    move v4, v15

    .line 247
    move-object/from16 v23, v5

    .line 248
    .line 249
    move v5, v10

    .line 250
    move/from16 v16, v12

    .line 251
    .line 252
    move-object v12, v6

    .line 253
    move/from16 v6, v18

    .line 254
    .line 255
    move-object/from16 v24, v7

    .line 256
    .line 257
    move-object/from16 v7, v19

    .line 258
    .line 259
    move-object/from16 v18, v8

    .line 260
    .line 261
    move-object/from16 v8, v17

    .line 262
    .line 263
    move-object/from16 v17, v0

    .line 264
    .line 265
    move-object v0, v9

    .line 266
    move-object/from16 v9, v18

    .line 267
    .line 268
    :try_start_2
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 269
    .line 270
    .line 271
    move-object/from16 v1, v21

    .line 272
    .line 273
    :try_start_3
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    iget-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 277
    .line 278
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 283
    .line 284
    .line 285
    add-int/lit8 v15, v15, 0x1

    .line 286
    .line 287
    move-object v3, v1

    .line 288
    move-object v6, v12

    .line 289
    move/from16 v12, v16

    .line 290
    .line 291
    move-object/from16 v0, v17

    .line 292
    .line 293
    move-object/from16 v8, v18

    .line 294
    .line 295
    move-object/from16 v2, v20

    .line 296
    .line 297
    move-object/from16 v5, v23

    .line 298
    .line 299
    move-object/from16 v7, v24

    .line 300
    .line 301
    goto/16 :goto_2

    .line 302
    .line 303
    :catch_1
    move-exception v0

    .line 304
    goto :goto_4

    .line 305
    :catch_2
    move-exception v0

    .line 306
    move-object/from16 v1, v21

    .line 307
    .line 308
    goto :goto_4

    .line 309
    :cond_5
    move/from16 v16, v12

    .line 310
    .line 311
    goto/16 :goto_2

    .line 312
    .line 313
    :cond_6
    move-object v1, v3

    .line 314
    move-object/from16 v18, v8

    .line 315
    .line 316
    move/from16 v16, v12

    .line 317
    .line 318
    goto :goto_8

    .line 319
    :catch_3
    move-exception v0

    .line 320
    move-object v1, v3

    .line 321
    move-object/from16 v18, v8

    .line 322
    .line 323
    move/from16 v16, v12

    .line 324
    .line 325
    :goto_7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 326
    .line 327
    .line 328
    move v15, v9

    .line 329
    :goto_8
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 330
    .line 331
    move-object/from16 v8, v18

    .line 332
    .line 333
    invoke-virtual {v0, v8, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move/from16 v19, v10

    .line 337
    .line 338
    :goto_9
    move-wide/from16 v21, v13

    .line 339
    .line 340
    move v9, v15

    .line 341
    :goto_a
    const/4 v14, 0x0

    .line 342
    goto/16 :goto_25

    .line 343
    .line 344
    :goto_b
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-nez v1, :cond_9

    .line 349
    .line 350
    const-string v1, "iso"

    .line 351
    .line 352
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-eqz v1, :cond_9

    .line 357
    .line 358
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-interface {v0, v8}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    if-nez v0, :cond_7

    .line 367
    .line 368
    new-instance v0, Ljava/util/ArrayList;

    .line 369
    .line 370
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 371
    .line 372
    .line 373
    invoke-direct {v11, v9}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;->generateAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    iget-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 381
    .line 382
    invoke-virtual {v2, v8, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 386
    .line 387
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    add-int/lit8 v9, v9, 0x1

    .line 395
    .line 396
    move/from16 v19, v10

    .line 397
    .line 398
    move-wide/from16 v21, v13

    .line 399
    .line 400
    goto :goto_a

    .line 401
    :cond_7
    new-instance v12, Ljava/util/ArrayList;

    .line 402
    .line 403
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 404
    .line 405
    .line 406
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    move v15, v9

    .line 411
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-eqz v1, :cond_8

    .line 416
    .line 417
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    check-cast v1, Lcom/hiby/music/sdk/MediaInfo;

    .line 422
    .line 423
    new-instance v9, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 424
    .line 425
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    iget-object v7, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 430
    .line 431
    const/16 v17, 0x0

    .line 432
    .line 433
    const/16 v18, 0x10

    .line 434
    .line 435
    move-object v1, v9

    .line 436
    move-object/from16 v2, p0

    .line 437
    .line 438
    move-object v3, v8

    .line 439
    move v5, v15

    .line 440
    move v6, v10

    .line 441
    move-object/from16 v19, v7

    .line 442
    .line 443
    move/from16 v7, v18

    .line 444
    .line 445
    move-object/from16 v18, v8

    .line 446
    .line 447
    move-object/from16 v25, v9

    .line 448
    .line 449
    move-object/from16 v9, v19

    .line 450
    .line 451
    move/from16 v19, v10

    .line 452
    .line 453
    move-object/from16 v10, v17

    .line 454
    .line 455
    invoke-direct/range {v1 .. v10}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v1, v25

    .line 459
    .line 460
    invoke-interface {v12, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    iget-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 464
    .line 465
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 466
    .line 467
    .line 468
    move-result-object v3

    .line 469
    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    add-int/lit8 v15, v15, 0x1

    .line 473
    .line 474
    move/from16 v10, v19

    .line 475
    .line 476
    goto :goto_c

    .line 477
    :cond_8
    move-object/from16 v18, v8

    .line 478
    .line 479
    move/from16 v19, v10

    .line 480
    .line 481
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 482
    .line 483
    move-object/from16 v10, v18

    .line 484
    .line 485
    invoke-virtual {v0, v10, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    goto/16 :goto_9

    .line 489
    .line 490
    :cond_9
    move/from16 v19, v10

    .line 491
    .line 492
    move-object v10, v8

    .line 493
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 494
    .line 495
    .line 496
    move-result v1

    .line 497
    if-nez v1, :cond_f

    .line 498
    .line 499
    const-string v1, "cue"

    .line 500
    .line 501
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 502
    .line 503
    .line 504
    move-result v0

    .line 505
    if-eqz v0, :cond_f

    .line 506
    .line 507
    :try_start_4
    new-instance v0, Ljava/io/File;

    .line 508
    .line 509
    invoke-direct {v0, v10}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 513
    .line 514
    .line 515
    move-result-object v1

    .line 516
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v1

    .line 520
    invoke-static {v0, v1}, Lvd/b;->m(Ljava/io/File;Ljava/lang/String;)Lvd/c;

    .line 521
    .line 522
    .line 523
    move-result-object v12

    .line 524
    if-eqz v12, :cond_e

    .line 525
    .line 526
    invoke-virtual {v12}, Lvd/c;->c()Ljava/util/List;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 531
    .line 532
    .line 533
    move-result v1

    .line 534
    if-nez v1, :cond_e

    .line 535
    .line 536
    invoke-direct {v11, v12, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;->getCueAudioFile(Lvd/c;Ljava/io/File;)Ljava/io/File;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    if-eqz v0, :cond_d

    .line 541
    .line 542
    new-instance v15, Ljava/util/ArrayList;

    .line 543
    .line 544
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v12}, Lvd/c;->c()Ljava/util/List;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 552
    .line 553
    .line 554
    move-result-object v17
    :try_end_4
    .catch Ljava/net/MalformedURLException; {:try_start_4 .. :try_end_4} :catch_1b
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_1a
    .catch Ljava/net/UnknownHostException; {:try_start_4 .. :try_end_4} :catch_19
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_18
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 555
    const/4 v1, 0x0

    .line 556
    move-object v2, v1

    .line 557
    move/from16 v18, v9

    .line 558
    .line 559
    :goto_d
    :try_start_5
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 560
    .line 561
    .line 562
    move-result v3
    :try_end_5
    .catch Ljava/net/MalformedURLException; {:try_start_5 .. :try_end_5} :catch_17
    .catch LLb/O; {:try_start_5 .. :try_end_5} :catch_16
    .catch Ljava/net/UnknownHostException; {:try_start_5 .. :try_end_5} :catch_15
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_14
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 563
    if-eqz v3, :cond_b

    .line 564
    .line 565
    :try_start_6
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    check-cast v1, Lvd/p;

    .line 570
    .line 571
    new-instance v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 572
    .line 573
    invoke-direct {v3}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 574
    .line 575
    .line 576
    invoke-virtual {v1}, Lvd/p;->m()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v4

    .line 580
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 581
    .line 582
    invoke-virtual {v12}, Lvd/c;->n()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v4

    .line 586
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 587
    .line 588
    invoke-virtual {v12}, Lvd/c;->l()Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v4

    .line 592
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 593
    .line 594
    iget-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 595
    .line 596
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 597
    .line 598
    invoke-virtual {v0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v4

    .line 602
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 603
    .line 604
    invoke-direct {v11, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;->getStartLocationOfCueTrack(Lvd/p;)I

    .line 605
    .line 606
    .line 607
    move-result v1

    .line 608
    iput v1, v3, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 609
    .line 610
    const/4 v9, 0x1

    .line 611
    iput v9, v3, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 612
    .line 613
    iput-object v10, v3, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;
    :try_end_6
    .catch Ljava/net/MalformedURLException; {:try_start_6 .. :try_end_6} :catch_f
    .catch LLb/O; {:try_start_6 .. :try_end_6} :catch_e
    .catch Ljava/net/UnknownHostException; {:try_start_6 .. :try_end_6} :catch_d
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_c
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 614
    .line 615
    if-eqz v2, :cond_a

    .line 616
    .line 617
    :try_start_7
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudioDirect()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 618
    .line 619
    .line 620
    move-result-object v1

    .line 621
    iget v4, v3, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 622
    .line 623
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudioDirect()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 628
    .line 629
    sub-int/2addr v4, v2

    .line 630
    iput v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I
    :try_end_7
    .catch Ljava/net/MalformedURLException; {:try_start_7 .. :try_end_7} :catch_7
    .catch LLb/O; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/net/UnknownHostException; {:try_start_7 .. :try_end_7} :catch_5
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 631
    .line 632
    goto :goto_12

    .line 633
    :catchall_0
    move-exception v0

    .line 634
    goto/16 :goto_1c

    .line 635
    .line 636
    :catch_4
    move-wide/from16 v21, v13

    .line 637
    .line 638
    move/from16 v9, v18

    .line 639
    .line 640
    :goto_e
    const/4 v0, 0x1

    .line 641
    move-object v13, v10

    .line 642
    goto/16 :goto_1d

    .line 643
    .line 644
    :catch_5
    move-wide/from16 v21, v13

    .line 645
    .line 646
    move/from16 v9, v18

    .line 647
    .line 648
    :goto_f
    const/4 v0, 0x1

    .line 649
    move-object v13, v10

    .line 650
    goto/16 :goto_1f

    .line 651
    .line 652
    :catch_6
    move-wide/from16 v21, v13

    .line 653
    .line 654
    move/from16 v9, v18

    .line 655
    .line 656
    :goto_10
    const/4 v0, 0x1

    .line 657
    move-object v13, v10

    .line 658
    goto/16 :goto_20

    .line 659
    .line 660
    :catch_7
    move-wide/from16 v21, v13

    .line 661
    .line 662
    move/from16 v9, v18

    .line 663
    .line 664
    :goto_11
    const/4 v0, 0x1

    .line 665
    move-object v13, v10

    .line 666
    goto/16 :goto_21

    .line 667
    .line 668
    :cond_a
    :goto_12
    :try_start_8
    invoke-direct {v11, v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/io/File;)Lcom/hiby/music/sdk/MediaInfo;

    .line 669
    .line 670
    .line 671
    move-result-object v1

    .line 672
    new-instance v8, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 673
    .line 674
    iget-object v3, v1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 675
    .line 676
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 677
    .line 678
    .line 679
    move-result-object v4

    .line 680
    iget-object v7, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;
    :try_end_8
    .catch Ljava/net/MalformedURLException; {:try_start_8 .. :try_end_8} :catch_f
    .catch LLb/O; {:try_start_8 .. :try_end_8} :catch_e
    .catch Ljava/net/UnknownHostException; {:try_start_8 .. :try_end_8} :catch_d
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_c
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 681
    .line 682
    const/16 v20, 0x0

    .line 683
    .line 684
    const/16 v21, 0x1

    .line 685
    .line 686
    move-object v1, v8

    .line 687
    move-object/from16 v2, p0

    .line 688
    .line 689
    move/from16 v5, v18

    .line 690
    .line 691
    move/from16 v6, v19

    .line 692
    .line 693
    move-object/from16 v22, v7

    .line 694
    .line 695
    move/from16 v7, v21

    .line 696
    .line 697
    move-object/from16 v26, v8

    .line 698
    .line 699
    move-object v8, v10

    .line 700
    move-object/from16 v9, v22

    .line 701
    .line 702
    move-wide/from16 v21, v13

    .line 703
    .line 704
    move-object v13, v10

    .line 705
    move-object/from16 v10, v20

    .line 706
    .line 707
    :try_start_9
    invoke-direct/range {v1 .. v10}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    move-object/from16 v1, v26

    .line 711
    .line 712
    invoke-interface {v15, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    iget-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 716
    .line 717
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 718
    .line 719
    .line 720
    move-result-object v3

    .line 721
    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_9
    .catch Ljava/net/MalformedURLException; {:try_start_9 .. :try_end_9} :catch_b
    .catch LLb/O; {:try_start_9 .. :try_end_9} :catch_a
    .catch Ljava/net/UnknownHostException; {:try_start_9 .. :try_end_9} :catch_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_8
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 722
    .line 723
    .line 724
    add-int/lit8 v18, v18, 0x1

    .line 725
    .line 726
    move-object v2, v1

    .line 727
    move-object v10, v13

    .line 728
    move-wide/from16 v13, v21

    .line 729
    .line 730
    goto/16 :goto_d

    .line 731
    .line 732
    :catch_8
    :goto_13
    move/from16 v9, v18

    .line 733
    .line 734
    const/4 v0, 0x1

    .line 735
    goto/16 :goto_1d

    .line 736
    .line 737
    :catch_9
    :goto_14
    move/from16 v9, v18

    .line 738
    .line 739
    const/4 v0, 0x1

    .line 740
    goto/16 :goto_1f

    .line 741
    .line 742
    :catch_a
    :goto_15
    move/from16 v9, v18

    .line 743
    .line 744
    const/4 v0, 0x1

    .line 745
    goto/16 :goto_20

    .line 746
    .line 747
    :catch_b
    :goto_16
    move/from16 v9, v18

    .line 748
    .line 749
    const/4 v0, 0x1

    .line 750
    goto/16 :goto_21

    .line 751
    .line 752
    :catch_c
    move-wide/from16 v21, v13

    .line 753
    .line 754
    move-object v13, v10

    .line 755
    goto :goto_13

    .line 756
    :catch_d
    move-wide/from16 v21, v13

    .line 757
    .line 758
    move-object v13, v10

    .line 759
    goto :goto_14

    .line 760
    :catch_e
    move-wide/from16 v21, v13

    .line 761
    .line 762
    move-object v13, v10

    .line 763
    goto :goto_15

    .line 764
    :catch_f
    move-wide/from16 v21, v13

    .line 765
    .line 766
    move-object v13, v10

    .line 767
    goto :goto_16

    .line 768
    :cond_b
    move-wide/from16 v21, v13

    .line 769
    .line 770
    move-object v13, v10

    .line 771
    if-eqz v1, :cond_c

    .line 772
    .line 773
    const/4 v0, 0x1

    .line 774
    :try_start_a
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setCueInfo(Z)V

    .line 775
    .line 776
    .line 777
    goto :goto_1b

    .line 778
    :catch_10
    :goto_17
    move/from16 v9, v18

    .line 779
    .line 780
    goto/16 :goto_1d

    .line 781
    .line 782
    :catch_11
    :goto_18
    move/from16 v9, v18

    .line 783
    .line 784
    goto/16 :goto_1f

    .line 785
    .line 786
    :catch_12
    :goto_19
    move/from16 v9, v18

    .line 787
    .line 788
    goto/16 :goto_20

    .line 789
    .line 790
    :catch_13
    :goto_1a
    move/from16 v9, v18

    .line 791
    .line 792
    goto/16 :goto_21

    .line 793
    .line 794
    :cond_c
    const/4 v0, 0x1

    .line 795
    :goto_1b
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 796
    .line 797
    invoke-virtual {v1, v13, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_a
    .catch Ljava/net/MalformedURLException; {:try_start_a .. :try_end_a} :catch_13
    .catch LLb/O; {:try_start_a .. :try_end_a} :catch_12
    .catch Ljava/net/UnknownHostException; {:try_start_a .. :try_end_a} :catch_11
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_10
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 798
    .line 799
    .line 800
    goto/16 :goto_22

    .line 801
    .line 802
    :catch_14
    move-wide/from16 v21, v13

    .line 803
    .line 804
    const/4 v0, 0x1

    .line 805
    move-object v13, v10

    .line 806
    goto :goto_17

    .line 807
    :catch_15
    move-wide/from16 v21, v13

    .line 808
    .line 809
    const/4 v0, 0x1

    .line 810
    move-object v13, v10

    .line 811
    goto :goto_18

    .line 812
    :catch_16
    move-wide/from16 v21, v13

    .line 813
    .line 814
    const/4 v0, 0x1

    .line 815
    move-object v13, v10

    .line 816
    goto :goto_19

    .line 817
    :catch_17
    move-wide/from16 v21, v13

    .line 818
    .line 819
    const/4 v0, 0x1

    .line 820
    move-object v13, v10

    .line 821
    goto :goto_1a

    .line 822
    :catch_18
    move-wide/from16 v21, v13

    .line 823
    .line 824
    goto/16 :goto_e

    .line 825
    .line 826
    :catch_19
    move-wide/from16 v21, v13

    .line 827
    .line 828
    goto/16 :goto_f

    .line 829
    .line 830
    :catch_1a
    move-wide/from16 v21, v13

    .line 831
    .line 832
    goto/16 :goto_10

    .line 833
    .line 834
    :catch_1b
    move-wide/from16 v21, v13

    .line 835
    .line 836
    goto/16 :goto_11

    .line 837
    .line 838
    :cond_d
    move-wide/from16 v21, v13

    .line 839
    .line 840
    const/4 v0, 0x1

    .line 841
    move-object v13, v10

    .line 842
    :try_start_b
    new-instance v1, Ljava/io/IOException;

    .line 843
    .line 844
    new-instance v2, Ljava/lang/StringBuilder;

    .line 845
    .line 846
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 847
    .line 848
    .line 849
    const-string v3, "AudioFile no found for cue  "

    .line 850
    .line 851
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 852
    .line 853
    .line 854
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 855
    .line 856
    .line 857
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 858
    .line 859
    .line 860
    move-result-object v2

    .line 861
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 862
    .line 863
    .line 864
    throw v1

    .line 865
    :cond_e
    move-wide/from16 v21, v13

    .line 866
    .line 867
    const/4 v0, 0x1

    .line 868
    move-object v13, v10

    .line 869
    new-instance v1, Ljava/io/IOException;

    .line 870
    .line 871
    new-instance v2, Ljava/lang/StringBuilder;

    .line 872
    .line 873
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 874
    .line 875
    .line 876
    const-string v3, "Parse cue "

    .line 877
    .line 878
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 879
    .line 880
    .line 881
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 882
    .line 883
    .line 884
    const-string v3, " failed."

    .line 885
    .line 886
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 887
    .line 888
    .line 889
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v2

    .line 893
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    throw v1
    :try_end_b
    .catch Ljava/net/MalformedURLException; {:try_start_b .. :try_end_b} :catch_1f
    .catch LLb/O; {:try_start_b .. :try_end_b} :catch_1e
    .catch Ljava/net/UnknownHostException; {:try_start_b .. :try_end_b} :catch_1d
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_1c
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 897
    :goto_1c
    throw v0

    .line 898
    :catch_1c
    :goto_1d
    new-instance v1, Ljava/util/ArrayList;

    .line 899
    .line 900
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 901
    .line 902
    .line 903
    :goto_1e
    invoke-direct {v11, v9}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;->generateAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 904
    .line 905
    .line 906
    move-result-object v2

    .line 907
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 908
    .line 909
    .line 910
    iget-object v3, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 911
    .line 912
    invoke-virtual {v3, v13, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 913
    .line 914
    .line 915
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 916
    .line 917
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 918
    .line 919
    .line 920
    move-result-object v3

    .line 921
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    add-int/lit8 v18, v9, 0x1

    .line 925
    .line 926
    goto :goto_22

    .line 927
    :catch_1d
    :goto_1f
    new-instance v1, Ljava/util/ArrayList;

    .line 928
    .line 929
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 930
    .line 931
    .line 932
    goto :goto_1e

    .line 933
    :catch_1e
    :goto_20
    new-instance v1, Ljava/util/ArrayList;

    .line 934
    .line 935
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 936
    .line 937
    .line 938
    goto :goto_1e

    .line 939
    :catch_1f
    :goto_21
    new-instance v1, Ljava/util/ArrayList;

    .line 940
    .line 941
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 942
    .line 943
    .line 944
    goto :goto_1e

    .line 945
    :goto_22
    move/from16 v9, v18

    .line 946
    .line 947
    goto/16 :goto_a

    .line 948
    .line 949
    :cond_f
    move-wide/from16 v21, v13

    .line 950
    .line 951
    const/4 v0, 0x1

    .line 952
    move-object v13, v10

    .line 953
    new-instance v10, Ljava/util/ArrayList;

    .line 954
    .line 955
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 956
    .line 957
    .line 958
    move-object/from16 v1, v23

    .line 959
    .line 960
    invoke-virtual {v13, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    move-result-object v1

    .line 964
    array-length v2, v1

    .line 965
    sub-int/2addr v2, v0

    .line 966
    if-ltz v2, :cond_10

    .line 967
    .line 968
    array-length v2, v1

    .line 969
    sub-int/2addr v2, v0

    .line 970
    goto :goto_23

    .line 971
    :cond_10
    const/4 v2, 0x0

    .line 972
    :goto_23
    aget-object v1, v1, v2

    .line 973
    .line 974
    move-object/from16 v2, v24

    .line 975
    .line 976
    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 977
    .line 978
    .line 979
    move-result-object v1

    .line 980
    const/4 v14, 0x0

    .line 981
    aget-object v2, v1, v14

    .line 982
    .line 983
    move-object v8, v2

    .line 984
    const/4 v4, 0x1

    .line 985
    :goto_24
    array-length v2, v1

    .line 986
    sub-int/2addr v2, v0

    .line 987
    if-ge v4, v2, :cond_11

    .line 988
    .line 989
    new-instance v2, Ljava/lang/StringBuilder;

    .line 990
    .line 991
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 992
    .line 993
    .line 994
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 995
    .line 996
    .line 997
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 998
    .line 999
    .line 1000
    aget-object v3, v1, v4

    .line 1001
    .line 1002
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v8

    .line 1009
    add-int/lit8 v4, v4, 0x1

    .line 1010
    .line 1011
    goto :goto_24

    .line 1012
    :cond_11
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 1013
    .line 1014
    const/4 v7, 0x0

    .line 1015
    const/4 v12, 0x0

    .line 1016
    const/4 v6, 0x0

    .line 1017
    move-object v1, v0

    .line 1018
    move-object/from16 v2, p0

    .line 1019
    .line 1020
    move-object v3, v13

    .line 1021
    move v4, v9

    .line 1022
    move/from16 v5, v19

    .line 1023
    .line 1024
    move v15, v9

    .line 1025
    move-object v9, v12

    .line 1026
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1027
    .line 1028
    .line 1029
    invoke-interface {v10, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1030
    .line 1031
    .line 1032
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 1033
    .line 1034
    invoke-virtual {v1, v13, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1035
    .line 1036
    .line 1037
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 1038
    .line 1039
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v2

    .line 1043
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    add-int/lit8 v9, v15, 0x1

    .line 1047
    .line 1048
    :goto_25
    add-int/lit8 v10, v19, 0x1

    .line 1049
    .line 1050
    move/from16 v12, v16

    .line 1051
    .line 1052
    move-wide/from16 v13, v21

    .line 1053
    .line 1054
    goto/16 :goto_0

    .line 1055
    .line 1056
    :cond_12
    move v15, v9

    .line 1057
    move-wide/from16 v21, v13

    .line 1058
    .line 1059
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1060
    .line 1061
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1062
    .line 1063
    .line 1064
    const-string v1, "preProcessFiles time = "

    .line 1065
    .line 1066
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1067
    .line 1068
    .line 1069
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1070
    .line 1071
    .line 1072
    move-result-wide v1

    .line 1073
    sub-long v1, v1, v21

    .line 1074
    .line 1075
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v0

    .line 1082
    const-string v1, "PathBasePlaylist"

    .line 1083
    .line 1084
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 1085
    .line 1086
    .line 1087
    iput v15, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 1088
    .line 1089
    return-void
.end method
