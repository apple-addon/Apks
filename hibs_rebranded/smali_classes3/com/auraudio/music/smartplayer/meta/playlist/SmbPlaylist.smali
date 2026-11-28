.class public Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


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

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;-><init>(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;LLb/P;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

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
    if-nez v0, :cond_2

    .line 12
    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow_media_name:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p2}, LLb/P;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 33
    .line 34
    :cond_2
    :goto_0
    invoke-virtual {p2}, LLb/P;->length()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 39
    .line 40
    :cond_3
    return-object p1
.end method

.method private generateFakeNetFileAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;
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

.method private getCueAudioFile(Lvd/c;LLb/P;)LLb/P;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            LLb/O;
        }
    .end annotation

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
    new-instance v2, LLb/P;

    .line 64
    .line 65
    new-instance v3, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, LLb/P;->X()Ljava/lang/String;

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
    invoke-direct {v2, v0}, LLb/P;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, LLb/P;->exists()Z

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
    new-instance v2, LLb/P;

    .line 110
    .line 111
    invoke-virtual {p2}, LLb/P;->p()Ljava/lang/String;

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
    invoke-direct {v2, v0}, LLb/P;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2}, LLb/P;->exists()Z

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
    new-instance v0, LLb/P;

    .line 130
    .line 131
    invoke-virtual {p2}, LLb/P;->p()Ljava/lang/String;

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
    invoke-direct {v0, p1}, LLb/P;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, LLb/P;->exists()Z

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

.method public static getCueInfo(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, LLb/P;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLb/P;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;->getCueSheet(LLb/P;)Lvd/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lvd/c;->c()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lvd/p;

    .line 34
    .line 35
    invoke-virtual {v1}, Lvd/p;->m()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v0

    .line 44
    :catch_0
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 45
    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v1, "ERROR : "

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/4 p0, 0x0

    .line 68
    return-object p0
.end method

.method private static getCueSheet(LLb/P;)Lvd/c;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            LLb/O;,
            Ljava/net/UnknownHostException;,
            Ljava/io/IOException;,
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/T;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLb/T;-><init>(LLb/P;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/io/BufferedInputStream;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0xc8

    .line 12
    .line 13
    invoke-static {p0, v1}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v1, ","

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lvd/b;->c()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string v1, "Big5"

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const-string v2, "GB18030"

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    move-object p0, v2

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const-string v1, "GBK"

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    const-string v1, "gbk"

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_2

    .line 63
    .line 64
    const-string v1, "gb18030"

    .line 65
    .line 66
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_2

    .line 71
    .line 72
    const-string v1, "UTF"

    .line 73
    .line 74
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    const-string v1, "utf"

    .line 81
    .line 82
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_2

    .line 87
    .line 88
    const-string v1, "Unicode"

    .line 89
    .line 90
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_2

    .line 95
    .line 96
    const-string v1, "GB2312"

    .line 97
    .line 98
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_2

    .line 103
    .line 104
    invoke-static {}, Lvd/b;->c()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    :cond_2
    :goto_0
    invoke-virtual {v0}, Ljava/io/InputStream;->reset()V

    .line 109
    .line 110
    .line 111
    new-instance v1, Ljava/io/LineNumberReader;

    .line 112
    .line 113
    new-instance v2, Ljava/io/InputStreamReader;

    .line 114
    .line 115
    invoke-direct {v2, v0, p0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-direct {v1, v2}, Ljava/io/LineNumberReader;-><init>(Ljava/io/Reader;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v1}, Lvd/b;->o(Ljava/io/LineNumberReader;)Lvd/c;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0
.end method

.method public static getIsoInfo(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/hiby/music/sdk/MediaInfo;

    .line 31
    .line 32
    iget-object v1, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-object v0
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
    .locals 26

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
    move-result v0

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v12

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v10, 0x0

    .line 15
    const/4 v14, 0x0

    .line 16
    :goto_0
    if-ge v14, v0, :cond_b

    .line 17
    .line 18
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mUriList:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    move-object v15, v1

    .line 25
    check-cast v15, Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v15}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    const-string v2, "iso"

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1, v15}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez v1, :cond_0

    .line 54
    .line 55
    new-instance v1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-direct {v11, v10}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;->generateFakeNetFileAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    iget-object v3, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {v3, v15, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 73
    .line 74
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    add-int/lit8 v10, v10, 0x1

    .line 82
    .line 83
    move/from16 v18, v0

    .line 84
    .line 85
    move-wide/from16 v24, v12

    .line 86
    .line 87
    goto/16 :goto_c

    .line 88
    .line 89
    :cond_0
    new-instance v9, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v16

    .line 98
    move/from16 v17, v10

    .line 99
    .line 100
    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_1

    .line 105
    .line 106
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Lcom/hiby/music/sdk/MediaInfo;

    .line 111
    .line 112
    new-instance v10, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 113
    .line 114
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    const/16 v18, 0x0

    .line 119
    .line 120
    const/16 v19, 0x0

    .line 121
    .line 122
    const/16 v7, 0x10

    .line 123
    .line 124
    move-object v1, v10

    .line 125
    move-object/from16 v2, p0

    .line 126
    .line 127
    move-object v3, v15

    .line 128
    move/from16 v5, v17

    .line 129
    .line 130
    move v6, v14

    .line 131
    move-object v8, v15

    .line 132
    move-object/from16 v20, v9

    .line 133
    .line 134
    move-object/from16 v9, v18

    .line 135
    .line 136
    move/from16 v18, v0

    .line 137
    .line 138
    move-object v0, v10

    .line 139
    move-object/from16 v10, v19

    .line 140
    .line 141
    invoke-direct/range {v1 .. v10}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    move-object/from16 v1, v20

    .line 145
    .line 146
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    iget-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 150
    .line 151
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    add-int/lit8 v17, v17, 0x1

    .line 159
    .line 160
    move-object v9, v1

    .line 161
    move/from16 v0, v18

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_1
    move/from16 v18, v0

    .line 165
    .line 166
    move-object v1, v9

    .line 167
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 168
    .line 169
    invoke-virtual {v0, v15, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-wide/from16 v24, v12

    .line 173
    .line 174
    move/from16 v10, v17

    .line 175
    .line 176
    goto/16 :goto_c

    .line 177
    .line 178
    :cond_2
    move/from16 v18, v0

    .line 179
    .line 180
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    const/16 v16, 0x0

    .line 185
    .line 186
    if-nez v0, :cond_9

    .line 187
    .line 188
    const-string v0, "cue"

    .line 189
    .line 190
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_9

    .line 195
    .line 196
    const/4 v0, 0x1

    .line 197
    :try_start_0
    new-instance v1, LLb/P;

    .line 198
    .line 199
    const/16 v2, 0x8

    .line 200
    .line 201
    invoke-virtual {v15, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-direct {v1, v2}, LLb/P;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;->getCueSheet(LLb/P;)Lvd/c;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    invoke-virtual {v9}, Lvd/c;->c()Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-nez v2, :cond_8

    .line 221
    .line 222
    invoke-direct {v11, v9, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;->getCueAudioFile(Lvd/c;LLb/P;)LLb/P;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    new-instance v7, Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v9}, Lvd/c;->c()Ljava/util/List;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 236
    .line 237
    .line 238
    move-result-object v17
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_b
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_a
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_9
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_8
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 239
    move/from16 v19, v10

    .line 240
    .line 241
    move-object/from16 v1, v16

    .line 242
    .line 243
    move-object v2, v1

    .line 244
    :goto_2
    :try_start_1
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v3

    .line 248
    if-eqz v3, :cond_6

    .line 249
    .line 250
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    check-cast v1, Lvd/p;

    .line 255
    .line 256
    new-instance v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 257
    .line 258
    invoke-direct {v3}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 259
    .line 260
    .line 261
    iput-object v15, v3, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 262
    .line 263
    invoke-virtual {v1}, Lvd/p;->m()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v9}, Lvd/c;->n()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v9}, Lvd/c;->l()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 280
    .line 281
    iget-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 282
    .line 283
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 284
    .line 285
    if-eqz v8, :cond_3

    .line 286
    .line 287
    new-instance v4, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 290
    .line 291
    .line 292
    const-string v5, "[common]"

    .line 293
    .line 294
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v8}, LLb/P;->p()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    goto :goto_3

    .line 309
    :catchall_0
    move-exception v0

    .line 310
    goto/16 :goto_4

    .line 311
    .line 312
    :catch_0
    move-wide/from16 v24, v12

    .line 313
    .line 314
    :catch_1
    move/from16 v10, v19

    .line 315
    .line 316
    goto/16 :goto_5

    .line 317
    .line 318
    :catch_2
    move-wide/from16 v24, v12

    .line 319
    .line 320
    :catch_3
    move/from16 v10, v19

    .line 321
    .line 322
    goto/16 :goto_7

    .line 323
    .line 324
    :catch_4
    move-wide/from16 v24, v12

    .line 325
    .line 326
    :catch_5
    move/from16 v10, v19

    .line 327
    .line 328
    goto/16 :goto_8

    .line 329
    .line 330
    :catch_6
    move-wide/from16 v24, v12

    .line 331
    .line 332
    :catch_7
    move/from16 v10, v19

    .line 333
    .line 334
    goto/16 :goto_9

    .line 335
    .line 336
    :cond_3
    move-object/from16 v4, v16

    .line 337
    .line 338
    :goto_3
    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 339
    .line 340
    invoke-direct {v11, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;->getStartLocationOfCueTrack(Lvd/p;)I

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    iput v1, v3, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 345
    .line 346
    iput v0, v3, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 347
    .line 348
    if-eqz v2, :cond_4

    .line 349
    .line 350
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudioDirect()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    iget v4, v3, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 355
    .line 356
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getAudioDirect()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 361
    .line 362
    sub-int/2addr v4, v2

    .line 363
    iput v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 364
    .line 365
    :cond_4
    if-eqz v8, :cond_5

    .line 366
    .line 367
    invoke-direct {v11, v3, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;->fix(Lcom/hiby/music/sdk/MediaInfo;LLb/P;)Lcom/hiby/music/sdk/MediaInfo;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    :cond_5
    new-instance v10, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 372
    .line 373
    iget-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 374
    .line 375
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 376
    .line 377
    .line 378
    move-result-object v5
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_6
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 379
    const/16 v20, 0x0

    .line 380
    .line 381
    const/16 v21, 0x0

    .line 382
    .line 383
    const/16 v22, 0x1

    .line 384
    .line 385
    move-object v1, v10

    .line 386
    move-object/from16 v2, p0

    .line 387
    .line 388
    move-object v3, v4

    .line 389
    move-object v4, v5

    .line 390
    move/from16 v5, v19

    .line 391
    .line 392
    move v6, v14

    .line 393
    move-object v0, v7

    .line 394
    move/from16 v7, v22

    .line 395
    .line 396
    move-object/from16 v22, v8

    .line 397
    .line 398
    move-object v8, v15

    .line 399
    move-object/from16 v23, v9

    .line 400
    .line 401
    move-object/from16 v9, v20

    .line 402
    .line 403
    move-wide/from16 v24, v12

    .line 404
    .line 405
    move-object v12, v10

    .line 406
    move-object/from16 v10, v21

    .line 407
    .line 408
    :try_start_2
    invoke-direct/range {v1 .. v10}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    invoke-interface {v0, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 415
    .line 416
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    invoke-virtual {v1, v2, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    add-int/lit8 v19, v19, 0x1

    .line 424
    .line 425
    move-object v7, v0

    .line 426
    move-object v1, v12

    .line 427
    move-object v2, v1

    .line 428
    move-object/from16 v8, v22

    .line 429
    .line 430
    move-object/from16 v9, v23

    .line 431
    .line 432
    move-wide/from16 v12, v24

    .line 433
    .line 434
    const/4 v0, 0x1

    .line 435
    goto/16 :goto_2

    .line 436
    .line 437
    :cond_6
    move-object v0, v7

    .line 438
    move-wide/from16 v24, v12

    .line 439
    .line 440
    if-eqz v1, :cond_7

    .line 441
    .line 442
    const/4 v2, 0x1

    .line 443
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->setCueInfo(Z)V

    .line 444
    .line 445
    .line 446
    :cond_7
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 447
    .line 448
    invoke-virtual {v1, v15, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_7
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/net/UnknownHostException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 449
    .line 450
    .line 451
    goto :goto_a

    .line 452
    :catch_8
    move-wide/from16 v24, v12

    .line 453
    .line 454
    goto :goto_5

    .line 455
    :catch_9
    move-wide/from16 v24, v12

    .line 456
    .line 457
    goto :goto_7

    .line 458
    :catch_a
    move-wide/from16 v24, v12

    .line 459
    .line 460
    goto :goto_8

    .line 461
    :catch_b
    move-wide/from16 v24, v12

    .line 462
    .line 463
    goto :goto_9

    .line 464
    :cond_8
    move-wide/from16 v24, v12

    .line 465
    .line 466
    :try_start_3
    new-instance v0, Ljava/io/IOException;

    .line 467
    .line 468
    const-string v1, "!!! Fuck That !!!"

    .line 469
    .line 470
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    throw v0
    :try_end_3
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_f
    .catch LLb/O; {:try_start_3 .. :try_end_3} :catch_e
    .catch Ljava/net/UnknownHostException; {:try_start_3 .. :try_end_3} :catch_d
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_c
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 474
    :goto_4
    throw v0

    .line 475
    :catch_c
    :goto_5
    new-instance v0, Ljava/util/ArrayList;

    .line 476
    .line 477
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 478
    .line 479
    .line 480
    :goto_6
    invoke-direct {v11, v10}, Lcom/auraudio/music/smartplayer/meta/playlist/SmbPlaylist;->generateFakeNetFileAudio(I)Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    iget-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 488
    .line 489
    invoke-virtual {v2, v15, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 493
    .line 494
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    const/4 v0, 0x1

    .line 502
    add-int/lit8 v19, v10, 0x1

    .line 503
    .line 504
    goto :goto_a

    .line 505
    :catch_d
    :goto_7
    new-instance v0, Ljava/util/ArrayList;

    .line 506
    .line 507
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 508
    .line 509
    .line 510
    goto :goto_6

    .line 511
    :catch_e
    :goto_8
    new-instance v0, Ljava/util/ArrayList;

    .line 512
    .line 513
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 514
    .line 515
    .line 516
    goto :goto_6

    .line 517
    :catch_f
    :goto_9
    new-instance v0, Ljava/util/ArrayList;

    .line 518
    .line 519
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 520
    .line 521
    .line 522
    goto :goto_6

    .line 523
    :goto_a
    move/from16 v10, v19

    .line 524
    .line 525
    goto :goto_c

    .line 526
    :cond_9
    move-wide/from16 v24, v12

    .line 527
    .line 528
    new-instance v0, Ljava/util/ArrayList;

    .line 529
    .line 530
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 531
    .line 532
    .line 533
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mDefNameList:Ljava/util/List;

    .line 534
    .line 535
    if-eqz v1, :cond_a

    .line 536
    .line 537
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 538
    .line 539
    .line 540
    move-result v1

    .line 541
    if-le v1, v14, :cond_a

    .line 542
    .line 543
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mDefNameList:Ljava/util/List;

    .line 544
    .line 545
    invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v1

    .line 549
    check-cast v1, Ljava/lang/String;

    .line 550
    .line 551
    move-object v8, v1

    .line 552
    goto :goto_b

    .line 553
    :cond_a
    move-object/from16 v8, v16

    .line 554
    .line 555
    :goto_b
    new-instance v12, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;

    .line 556
    .line 557
    const/4 v7, 0x0

    .line 558
    const/4 v9, 0x0

    .line 559
    const/4 v6, 0x0

    .line 560
    move-object v1, v12

    .line 561
    move-object/from16 v2, p0

    .line 562
    .line 563
    move-object v3, v15

    .line 564
    move v4, v10

    .line 565
    move v5, v14

    .line 566
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    invoke-interface {v0, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    iget-object v1, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mFile2Item:Ljava/util/HashMap;

    .line 573
    .line 574
    invoke-virtual {v1, v15, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    iget-object v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mIndex2FileAudio:Ljava/util/HashMap;

    .line 578
    .line 579
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 580
    .line 581
    .line 582
    move-result-object v1

    .line 583
    invoke-virtual {v0, v1, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    add-int/lit8 v10, v10, 0x1

    .line 587
    .line 588
    :goto_c
    add-int/lit8 v14, v14, 0x1

    .line 589
    .line 590
    move/from16 v0, v18

    .line 591
    .line 592
    move-wide/from16 v12, v24

    .line 593
    .line 594
    goto/16 :goto_0

    .line 595
    .line 596
    :cond_b
    move-wide/from16 v24, v12

    .line 597
    .line 598
    new-instance v0, Ljava/lang/StringBuilder;

    .line 599
    .line 600
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 601
    .line 602
    .line 603
    const-string v1, "preProcessFiles time = "

    .line 604
    .line 605
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 606
    .line 607
    .line 608
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 609
    .line 610
    .line 611
    move-result-wide v1

    .line 612
    sub-long v1, v1, v24

    .line 613
    .line 614
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 615
    .line 616
    .line 617
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    const-string v1, "PathBasePlaylist"

    .line 622
    .line 623
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 624
    .line 625
    .line 626
    iput v10, v11, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size:I

    .line 627
    .line 628
    return-void
.end method
