.class public Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist$ItemInfo;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private transient mAutoSaveWhenChanged:Z

.field private mDirty:Z

.field private transient mItemInfo:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist$ItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mItemList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

.field private transient mItemState:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mName:Ljava/lang/String;

.field private transient mPosition:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mAutoSaveWhenChanged:Z

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 5
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemInfo:Landroid/util/SparseArray;

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mName:Ljava/lang/String;

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mDirty:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;",
            "ZZZ)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V

    .line 10
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mAutoSaveWhenChanged:Z

    .line 12
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 13
    new-instance p3, Landroid/util/SparseArray;

    invoke-direct {p3}, Landroid/util/SparseArray;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemInfo:Landroid/util/SparseArray;

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mName:Ljava/lang/String;

    .line 15
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mDirty:Z

    .line 17
    invoke-virtual {p0, p6}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->setAutoSaveWhenChanged(Z)V

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->forceSort()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private declared-synchronized checkDirty()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mDirty:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mDirty:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    monitor-exit p0

    .line 27
    throw v0
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_2

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->checkDirty()V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-result p1

    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->isAutoSaveWhenChanged()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    :cond_0
    if-eqz p1, :cond_1

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->notifyDatasetChanged()V

    :cond_1
    return p1

    .line 7
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_2

    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->checkDirty()V

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    move-result p1

    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->isAutoSaveWhenChanged()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    :cond_0
    if-eqz p1, :cond_1

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->notifyDatasetChanged()V

    :cond_1
    return p1

    .line 14
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public clear()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mDirty:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->isAutoSaveWhenChanged()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->notifyDatasetChanged()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v1, "Playlist already destroyed."

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public clearPlayedState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public destroy()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->destroy()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mDirty:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-object v0
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemInfo:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist$ItemInfo;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist$ItemInfo;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist$ItemInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemInfo:Landroid/util/SparseArray;

    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    move-object v0, v1

    .line 26
    :cond_0
    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return p1

    .line 13
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 14
    return p1
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "Playlist already destroyed."

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public initIfNeeded()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mAutoSaveWhenChanged:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemInfo:Landroid/util/SparseArray;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemInfo:Landroid/util/SparseArray;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    new-instance v0, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 28
    .line 29
    :cond_1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->initIfNeeded()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v0, v2, :cond_0

    .line 19
    .line 20
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 21
    .line 22
    add-int/lit8 v2, v1, -0x1

    .line 23
    .line 24
    if-ne v0, v2, :cond_0

    .line 25
    .line 26
    return v3

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-ne v0, v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x0

    .line 37
    :goto_0
    return v3
.end method

.method public isAutoSaveWhenChanged()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mAutoSaveWhenChanged:Z

    .line 2
    .line 3
    return v0
.end method

.method public items()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return p1

    .line 13
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 14
    return p1
.end method

.method public playIndex(I)Z
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result v0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    if-eqz v0, :cond_1

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    if-nez v1, :cond_1

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return v0
.end method

.method public playIndex(IILjava/lang/String;)Z
    .locals 1

    .line 6
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    move-result-object p3

    invoke-interface {p3, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z

    move-result p2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    if-eqz p2, :cond_1

    .line 9
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    invoke-virtual {p3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    if-nez p3, :cond_1

    .line 10
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p3, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return p2
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->size()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-lt p1, p2, :cond_0

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljava/lang/Boolean;

    .line 41
    .line 42
    if-nez p2, :cond_1

    .line 43
    .line 44
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 45
    .line 46
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    :cond_1
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :cond_2
    return v0

    .line 54
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p2, "Playlist already destroyed."

    .line 57
    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Ljava/lang/Boolean;

    .line 33
    .line 34
    if-nez p2, :cond_0

    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemState:Ljava/util/HashMap;

    .line 37
    .line 38
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_0
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_1
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p2, "Playlist already destroyed."

    .line 50
    .line 51
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public playRealIndex(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->playIndex(I)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public remove([I)I
    .locals 1

    .line 39
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "NetworkPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_5

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->checkDirty()V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 4
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    if-gt p1, v1, :cond_0

    add-int/lit8 v2, v1, -0x1

    .line 5
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 6
    :cond_0
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    if-gez v2, :cond_1

    const/4 v2, 0x0

    .line 7
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    :cond_1
    if-ne p1, v1, :cond_2

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 12
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->isAutoSaveWhenChanged()Z

    move-result p1

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    :cond_3
    if-eqz v0, :cond_4

    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->notifyDatasetChanged()V

    :cond_4
    return-object v0

    .line 15
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_5

    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->checkDirty()V

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    move-result v0

    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->name()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 22
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p1

    .line 23
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    if-gt p1, v1, :cond_0

    add-int/lit8 v2, v1, -0x1

    .line 24
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 25
    :cond_0
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    if-gez v2, :cond_1

    const/4 v2, 0x0

    .line 26
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    :cond_1
    if-ne p1, v1, :cond_2

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->isAutoSaveWhenChanged()Z

    move-result p1

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    .line 29
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    :cond_3
    if-eqz v0, :cond_4

    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->notifyDatasetChanged()V

    :cond_4
    return v0

    .line 31
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_2

    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->checkDirty()V

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    move-result p1

    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->isAutoSaveWhenChanged()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    :cond_0
    if-eqz p1, :cond_1

    .line 37
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->notifyDatasetChanged()V

    :cond_1
    return p1

    .line 38
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->rename(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public setAutoSaveWhenChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mAutoSaveWhenChanged:Z

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;->mItemList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
