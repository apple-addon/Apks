.class Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer$1;
.super Lcom/auraudio/music/smartplayer/medialist/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->audioListInPosition(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

.field final synthetic val$position:I

.field final synthetic val$result:Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;ILcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer$1;->val$position:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer$1;->val$result:Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListOnChangeListener;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer$1;->val$position:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;->filePositionToAudioPosition(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer$1;->val$position:I

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;->audioListAtPosition(I)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer$1;->val$result:Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 31
    .line 32
    invoke-virtual {v2, v1, v0}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->setData(II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
