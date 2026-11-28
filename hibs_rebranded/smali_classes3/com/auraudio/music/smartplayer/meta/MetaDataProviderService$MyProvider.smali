.class Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MyProvider"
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

.method private fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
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
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 23
    .line 24
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 29
    .line 30
    :cond_2
    return-object p1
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->access$000()Ljava/util/HashMap;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {p1}, Lvd/j;->c()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Ljava/lang/String;

    .line 148
    .line 149
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_4

    .line 161
    .line 162
    return-object v0

    .line 163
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
.method public getArtwork(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaArtworkData;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMediaArtworkData(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaArtworkData;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getCueAudioFileMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    :try_start_0
    invoke-static {v0}, Lvd/b;->l(Ljava/io/File;)Lvd/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {v1}, Lvd/c;->h()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_4

    .line 19
    .line 20
    invoke-virtual {v1}, Lvd/c;->h()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;->getCueAudioFile(Lvd/c;Ljava/io/File;)Ljava/io/File;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_3
    return-object v0

    .line 54
    :cond_4
    :goto_0
    return-object p1

    .line 55
    :catch_0
    move-exception v0

    .line 56
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    return-object p1
.end method

.method public getCueAudioList(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 40
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 41
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lvd/b;->m(Ljava/io/File;Ljava/lang/String;)Lvd/c;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, 0x0

    .line 42
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;->getCueAudioList(Lvd/c;Ljava/io/File;Z)Ljava/util/List;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    .line 43
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public getCueAudioList(Lvd/c;Ljava/io/File;Z)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/c;",
            "Ljava/io/File;",
            "Z)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 2
    :cond_0
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_c

    .line 3
    invoke-virtual {p1}, Lvd/c;->h()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto/16 :goto_4

    :cond_1
    if-eqz p3, :cond_2

    move-object p3, p2

    goto :goto_0

    .line 4
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;->getCueAudioFile(Lvd/c;Ljava/io/File;)Ljava/io/File;

    move-result-object p3

    :goto_0
    if-nez p3, :cond_3

    return-object v0

    .line 5
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v1

    .line 6
    invoke-virtual {p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v1

    if-nez v1, :cond_4

    return-object v0

    .line 7
    :cond_4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 9
    invoke-virtual {p1}, Lvd/c;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v5, 0x1

    move-object v6, v0

    const/4 v7, 0x1

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lvd/p;

    .line 10
    new-instance v8, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v8}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    add-int/lit8 v9, v7, 0x1

    .line 11
    iput v7, v8, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 12
    invoke-virtual {v0}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    if-nez v7, :cond_5

    .line 14
    iget-object v7, v1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 15
    :cond_5
    invoke-virtual {v0}, Lvd/p;->i()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_6

    .line 16
    invoke-virtual {v0}, Lvd/p;->i()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    goto :goto_2

    .line 17
    :cond_6
    invoke-virtual {p1}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 18
    :goto_2
    iget-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    if-nez v7, :cond_7

    .line 19
    iget-object v7, v1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 20
    :cond_7
    iget-wide v10, v1, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    iput-wide v10, v8, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 21
    iget-wide v10, v1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    iput-wide v10, v8, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 22
    iget v7, v1, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    iput v7, v8, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 23
    iget v7, v1, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    iput v7, v8, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 24
    iget-wide v10, v1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    iput-wide v10, v8, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 25
    iget-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 26
    iget-object v7, v1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 27
    iget v7, v1, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    iput v7, v8, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 28
    iget-object v7, v1, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 29
    iget-object v7, v1, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    iput-object v7, v8, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 30
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v0

    iput v0, v8, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 31
    iput v5, v8, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 32
    iput v5, v8, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 33
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v8, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    if-eqz v6, :cond_8

    .line 34
    iget v0, v8, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    iget v7, v6, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    sub-int/2addr v0, v7

    iput v0, v6, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 35
    :cond_8
    invoke-virtual {p3}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v8, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$MyProvider;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v6

    .line 36
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v0, v6

    move v7, v9

    goto/16 :goto_1

    :cond_9
    if-eqz v0, :cond_a

    .line 37
    iget p1, v1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    iget p2, v0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    sub-int/2addr p1, p2

    iput p1, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 38
    :cond_a
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/hiby/music/sdk/MediaInfo;

    .line 39
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p2

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_b
    return-object v2

    :cond_c
    :goto_4
    return-object v0
.end method

.method public getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getIsoMetaInfo(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 4

    .line 1
    sget-boolean v0, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isUseHttpProxy:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "[common]http://"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getHttpProxyUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_5

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "ignore_mmq_meta_scan"

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_5

    .line 35
    .line 36
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoIgnoreMmqMeta(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    const-string v1, "alicloudccp.com"

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const-string v1, "[common]"

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    const/16 v1, 0x8

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getFileId(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getDownloadUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_2

    .line 85
    .line 86
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoIgnoreMmqMeta(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    :cond_2
    if-eqz v0, :cond_4

    .line 91
    .line 92
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_3

    .line 99
    .line 100
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 101
    .line 102
    const-string v2, "null"

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_4

    .line 109
    .line 110
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameWithoutExt(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iput-object p1, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 115
    .line 116
    :cond_4
    return-object v0

    .line 117
    :cond_5
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1
.end method

.method public getMetaInfoIgnoreMmq(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoIgnoreMmq(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getMetaInfoIgnoreMmqSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoIgnoreMmqSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "ignore_mmq_meta_scan"

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_4

    .line 19
    .line 20
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoIgnoreMmqMetaSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-string v1, "alicloudccp.com"

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const-string v1, "[common]"

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/16 v1, 0x8

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getFileId(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getDownloadUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoIgnoreMmqMetaSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :cond_1
    if-eqz v0, :cond_3

    .line 75
    .line 76
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_2

    .line 83
    .line 84
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 85
    .line 86
    const-string v2, "null"

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_3

    .line 93
    .line 94
    :cond_2
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameWithoutExt(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 99
    .line 100
    :cond_3
    return-object v0

    .line 101
    :cond_4
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method
