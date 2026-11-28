.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V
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
        "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
        ">;",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field final synthetic val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$6;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$6;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Ljava/util/List;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    if-eqz p1, :cond_1

    .line 2
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_1

    const/4 v0, 0x0

    .line 3
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v2

    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    const-wide/16 v3, -0x1

    invoke-direct {v1, v2, v3, v4, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$6;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 8
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    .line 9
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    iput-object p1, v1, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 11
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 12
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$6;->apply(Ljava/util/List;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object p1

    return-object p1
.end method
