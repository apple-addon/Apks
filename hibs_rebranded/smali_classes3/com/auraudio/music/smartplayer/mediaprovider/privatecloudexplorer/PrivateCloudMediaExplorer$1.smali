.class Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;
.super Lcom/auraudio/music/smartplayer/medialist/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->audioListInPosition(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;

.field final synthetic val$position:I

.field final synthetic val$result:Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;ILcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->val$position:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->val$result:Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;

    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->val$position:I

    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->filePositionToAudioPosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;

    .line 13
    .line 14
    iget v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->val$position:I

    .line 15
    .line 16
    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer;->audioListAtPosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x0

    .line 28
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudMediaExplorer$1;->val$result:Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 29
    .line 30
    invoke-virtual {v2, v0, v1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->setData(II)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
