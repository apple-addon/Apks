.class public Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
.source "SourceFile"


# static fields
.field public static final META_DLNA:Ljava/lang/String; = "meta_dlna"

.field public static final META_EMBEDDED_CUE_STRING:Ljava/lang/String; = "meta_embedded_cue_string"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)V
    .locals 3

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Ljava/util/Map;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v1, "meta_dlna"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->name()Ljava/lang/String;

    move-result-object v1

    const-string v2, "meta_name"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v1, "meta_path"

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->isDir()Z

    move-result v0

    const-string v1, "meta_is_directory"

    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v1, "meta_embedded_cue_string"

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->getEmbeddedCueString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private initParentPath(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "meta_dlna"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "meta_name"

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "meta_is_directory"

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "meta_path"

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_0
    const/4 p1, 0x0

    .line 43
    return-object p1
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

.method public dlnaItem()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 2
    .line 3
    const-string v1, "meta_dlna"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 10
    .line 11
    return-object v0
.end method

.method public downloadUrl()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;->dlnaItem()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->fileUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public equals(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "[common]"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;->dlnaItem()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->fileUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    return v0

    .line 44
    :cond_2
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x1

    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    return v3

    .line 52
    :cond_3
    const-string v2, "meta_embedded_cue_string"

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_4

    .line 65
    .line 66
    invoke-virtual {p1, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    return v3

    .line 73
    :cond_4
    return v0
.end method

.method public parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;->dlnaItem()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->getParentItem()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;->initParentPath(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method
