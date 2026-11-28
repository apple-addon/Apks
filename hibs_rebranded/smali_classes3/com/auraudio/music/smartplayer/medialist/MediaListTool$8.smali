.class Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsFakeAsyc(Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;",
        ">;",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

.field final synthetic val$tagetName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;->val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;->val$tagetName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;->apply(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public apply(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .param p1    # Ljava/util/List;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 3
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    .line 4
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;->val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v3, Lcom/auraudio/music/smartplayer/event/ComeFrom;->InnerAlbum_fromStyle:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v2, v3, :cond_1

    instance-of v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-eqz v3, :cond_1

    .line 5
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;->val$tagetName:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioListFromStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v1

    goto :goto_1

    .line 6
    :cond_1
    sget-object v3, Lcom/auraudio/music/smartplayer/event/ComeFrom;->InnerAlbum_fromArtist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v2, v3, :cond_2

    instance-of v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    if-eqz v3, :cond_2

    .line 7
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;->val$tagetName:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioListFromArtsit(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v1

    goto :goto_1

    .line 8
    :cond_2
    sget-object v3, Lcom/auraudio/music/smartplayer/event/ComeFrom;->InnerAlbum_fromAlbumArtist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v2, v3, :cond_3

    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    if-eqz v2, :cond_3

    .line 9
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;->val$tagetName:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioListFromAlbumArtsit(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v1

    goto :goto_1

    .line 10
    :cond_3
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v1

    .line 11
    :goto_1
    :try_start_0
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V

    const/4 v2, 0x0

    .line 12
    :goto_2
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    move-result v3

    if-ge v2, v3, :cond_0

    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :catch_0
    move-exception v1

    .line 14
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_4
    return-object v0
.end method
