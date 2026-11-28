.class Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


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
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 3
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->access$400()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "loading playlist in thread..."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    if-nez p1, :cond_0

    .line 4
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;-><init>()V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mCursor:Landroid/database/Cursor;

    if-eqz v0, :cond_1

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->access$400()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "warning : PlaylistItemQueryResult has not-null cursor."

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mCursor:Landroid/database/Cursor;

    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v1, v1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->mCursor:Landroid/database/Cursor;

    return-object p1
.end method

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    return-object p1
.end method
