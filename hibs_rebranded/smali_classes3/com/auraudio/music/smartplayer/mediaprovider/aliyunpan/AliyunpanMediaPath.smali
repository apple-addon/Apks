.class public Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaPath;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
.source "SourceFile"


# static fields
.field public static final META_EMBEDDED_CUE_STRING:Ljava/lang/String; = "meta_embedded_cue_string"


# direct methods
.method public constructor <init>(Le4/a;)V
    .locals 3

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Ljava/util/Map;)V

    .line 9
    invoke-virtual {p1}, Le4/a;->f()Ljava/lang/String;

    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v2, "meta_path"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    invoke-virtual {p1}, Le4/a;->d()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v2, "meta_name"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    new-instance v0, Ljava/io/File;

    invoke-virtual {p1}, Le4/a;->f()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaPath;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaPath;-><init>(Ljava/lang/String;)V

    const-string v0, "meta_parent"

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    :cond_0
    invoke-virtual {p1}, Le4/a;->k()Z

    move-result v0

    const-string v1, "meta_is_directory"

    if-eqz v0, :cond_1

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 17
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    invoke-virtual {p1}, Le4/a;->g()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string v1, "meta_size"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Ljava/util/Map;)V

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v1, "meta_path"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v2, "meta_name"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "meta_is_directory"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaPath;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaPath;-><init>(Ljava/lang/String;)V

    const-string p1, "meta_parent"

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method


# virtual methods
.method public audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 10
    .line 11
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v2, "path"

    .line 20
    .line 21
    invoke-virtual {v0, v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public downloadUrl()Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    const-string v1, "meta_path"

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const-string v3, ""

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    move-object v0, v3

    .line 39
    :goto_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Ld4/g;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    return-object v0

    .line 48
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-object v3
.end method

.method public equals(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 5

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 8
    .line 9
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Ljava/lang/String;

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    const-string v3, "meta_path"

    .line 19
    .line 20
    invoke-virtual {p0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ljava/lang/String;

    .line 25
    .line 26
    instance-of v4, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 27
    .line 28
    if-eqz v4, :cond_2

    .line 29
    .line 30
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 31
    .line 32
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COMMENT:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 33
    .line 34
    invoke-virtual {p1, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Ljava/lang/String;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const-string p1, ""

    .line 42
    .line 43
    :goto_0
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_3

    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_4

    .line 55
    .line 56
    return v1

    .line 57
    :cond_4
    const-string v4, ".cue"

    .line 58
    .line 59
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_5

    .line 64
    .line 65
    :try_start_0
    invoke-virtual {v3, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    invoke-virtual {v3, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v2, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-virtual {v2, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 85
    return p1

    .line 86
    :catch_0
    move-exception v0

    .line 87
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    invoke-virtual {p1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    return p1
.end method

.method public parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 2
    .line 3
    const-string v1, "meta_parent"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 10
    .line 11
    return-object v0
.end method

.method public setEmbeddedCueString(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaPath;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 2
    .line 3
    const-string v1, "meta_embedded_cue_string"

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
