.class Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->albumList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;)V"
        }
    .end annotation

    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->mAlbumCount:I

    .line 8
    .line 9
    return-void
.end method

.method public onChangedError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
