.class Lcom/auraudio/music/tools/AudioOptionTool$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$3;->toDoAdd(ILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/AudioOptionTool$3;

.field final synthetic val$playlistName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$3;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$3$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$3;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$3$1;->val$playlistName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError()V
    .locals 0

    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$3$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$3;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/tools/AudioOptionTool$3;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/auraudio/music/tools/AudioOptionTool$3;->val$mContext:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/tools/AudioOptionTool$3$1;->val$playlistName:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$3;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    invoke-static {v1, v2, v3, v0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->access$000(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
