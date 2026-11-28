.class Lcom/auraudio/music/tools/AudioOptionTool$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool;

.field final synthetic val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$mContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$3;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$3;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$3;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public toDoAdd(ILjava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$3;->val$mContext:Landroid/content/Context;

    .line 12
    .line 13
    new-instance p2, Lcom/auraudio/music/tools/AudioOptionTool$3$1;

    .line 14
    .line 15
    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/tools/AudioOptionTool$3$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$3;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-static {p1, p2, v0, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showCreatePlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;ZZ)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 24
    .line 25
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$3;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$3;->val$mContext:Landroid/content/Context;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$3;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 36
    .line 37
    invoke-static {p2, v1, v0, v2, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->access$000(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method
