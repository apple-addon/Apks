.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;


# static fields
.field public static final META_DATA:Ljava/lang/String; = "meta_data"

.field public static final META_FREE_SIZE:Ljava/lang/String; = "meta_free_size"

.field public static final META_INDEX:Ljava/lang/String; = "meta_index"

.field public static final META_IS_DIRECTORY:Ljava/lang/String; = "meta_is_directory"

.field public static final META_IS_ROOT:Ljava/lang/String; = "meta_isroot"

.field public static final META_NAME:Ljava/lang/String; = "meta_name"

.field public static final META_PARENT:Ljava/lang/String; = "meta_parent"

.field public static final META_PATH:Ljava/lang/String; = "meta_path"

.field public static final META_SIZE:Ljava/lang/String; = "meta_size"

.field public static final PATH_TYPE_FILE:I = 0x1

.field public static final PATH_TYPE_FOLDER:I = 0x2

.field public static final PATH_TYPE_UNKNOWN:I = -0x1


# instance fields
.field protected mMetas:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field protected mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

.field protected mUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    return-void
.end method


# virtual methods
.method public Data()I
    .locals 1

    .line 1
    const-string v0, "meta_data"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public downloadUrl()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public freeSize()J
    .locals 2

    .line 1
    const-string v0, "meta_free_size"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public hibyUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mUri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    return-object v0
.end method

.method public index()I
    .locals 1

    .line 1
    const-string v0, "meta_index"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public isDirectory()Z
    .locals 2

    .line 1
    const-string v0, "meta_is_directory"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x2

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return v0
.end method

.method public isRoot()Z
    .locals 1

    .line 1
    const-string v0, "meta_isroot"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public meta(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "meta_name"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0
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

.method public path()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "meta_path"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0
.end method

.method public resolveMetaFromHibyUri()V
    .locals 0

    return-void
.end method

.method public setMeta(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public size()J
    .locals 2

    .line 1
    const-string v0, "meta_size"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method
