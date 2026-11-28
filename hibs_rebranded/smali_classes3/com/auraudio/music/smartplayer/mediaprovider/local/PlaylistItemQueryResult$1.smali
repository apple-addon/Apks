.class Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->loadPlaylist()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 3
    .param p1    # Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iput-object p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mTarget:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 3
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ChangeObserver;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    invoke-direct {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ChangeObserver;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;)V

    iput-object p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mChangeObserver:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ChangeObserver;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$MyDataSetObserver;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$MyDataSetObserver;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;)V

    iput-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mDataSetObserver:Landroid/database/DataSetObserver;

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mCursor:Landroid/database/Cursor;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mChangeObserver:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$ChangeObserver;

    invoke-interface {v0, p1}, Landroid/database/Cursor;->registerContentObserver(Landroid/database/ContentObserver;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mCursor:Landroid/database/Cursor;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mDataSetObserver:Landroid/database/DataSetObserver;

    invoke-interface {v0, p1}, Landroid/database/Cursor;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;)V

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;)V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mPendingLoadRequest:Z

    if-eqz p1, :cond_0

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->access$400()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "reload because of mPendingLoadRequest is true"

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->loadAsync()V

    :cond_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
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
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$1;->accept(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method
