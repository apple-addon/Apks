.class public Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static mInstance:Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;


# instance fields
.field mIsCut:Z

.field mList_MediaPaths:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mIsCut:Z

    .line 13
    .line 14
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mInstance:Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mInstance:Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mInstance:Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public clean()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mIsCut:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getCopyMediaPaths()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public isCut()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mIsCut:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPasteState()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    :goto_0
    return v0
.end method

.method public setCopyFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mIsCut:Z

    .line 17
    .line 18
    return-void
.end method

.method public setCopyFileList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mIsCut:Z

    .line 13
    .line 14
    return-void
.end method

.method public setCutFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mIsCut:Z

    .line 17
    .line 18
    return-void
.end method

.method public setCutFileList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mList_MediaPaths:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/FileExplorerFunctionHelper;->mIsCut:Z

    .line 13
    .line 14
    return-void
.end method
