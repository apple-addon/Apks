.class Lcom/auraudio/music/tools/AudioOptionTool$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool;

.field final synthetic val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

.field final synthetic val$indexes:Ljava/util/List;

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field final synthetic val$tagetName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$indexes:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$tagetName:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public toDoAdd(ILjava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    new-instance p2, Lcom/auraudio/music/tools/AudioOptionTool$6$1;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/AudioOptionTool$6$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$6;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {p1, p2, v0, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showCreatePlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;ZZ)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 16
    .line 17
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    move-object v3, p1

    .line 22
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$mContext:Landroid/content/Context;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$indexes:Ljava/util/List;

    .line 31
    .line 32
    iget-object v5, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$tagetName:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v6, p0, Lcom/auraudio/music/tools/AudioOptionTool$6;->val$comeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 35
    .line 36
    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/tools/AudioOptionTool;->access$200(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method
