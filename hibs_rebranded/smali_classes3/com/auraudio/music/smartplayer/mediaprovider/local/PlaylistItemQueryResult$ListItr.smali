.class Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;
.super Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;
.source "SourceFile"

# interfaces
.implements Ljava/util/ListIterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ListItr"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;",
        "Ljava/util/ListIterator<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;I)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;)V

    .line 5
    .line 6
    .line 7
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->checkForComodification()V

    .line 3
    :try_start_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    invoke-virtual {v1, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->add(ILcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V

    add-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    const/4 p1, -0x1

    .line 6
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->lastRet:I

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;)I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->expectedModCount:I
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 8
    :catch_0
    new-instance p1, Ljava/util/ConcurrentModificationException;

    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p1
.end method

.method public bridge synthetic add(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->add(Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V

    return-void
.end method

.method public hasPrevious()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public nextIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    .line 2
    .line 3
    return v0
.end method

.method public previous()Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->checkForComodification()V

    .line 3
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    add-int/lit8 v0, v0, -0x1

    if-ltz v0, :cond_1

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mItemList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->lastRet:I

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    move-result-object v0

    return-object v0

    .line 7
    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0

    .line 8
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public bridge synthetic previous()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->previous()Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    move-result-object v0

    return-object v0
.end method

.method public previousIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->cursor:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    return v0
.end method

.method public set(Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V
    .locals 2

    .line 2
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->lastRet:I

    if-ltz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->checkForComodification()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$Itr;->lastRet:I

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->set(ILcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 5
    :catch_0
    new-instance p1, Ljava/util/ConcurrentModificationException;

    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p1

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public bridge synthetic set(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ListItr;->set(Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V

    return-void
.end method
