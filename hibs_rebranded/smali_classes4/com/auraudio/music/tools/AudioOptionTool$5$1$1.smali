.class Lcom/auraudio/music/tools/AudioOptionTool$5$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$5$1;->callback(Landroid/util/SparseArray;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$2:Lcom/auraudio/music/tools/AudioOptionTool$5$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$5$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$5$1$1;->this$2:Lcom/auraudio/music/tools/AudioOptionTool$5$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError()V
    .locals 0

    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$5$1$1;->this$2:Lcom/auraudio/music/tools/AudioOptionTool$5$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$5$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$5;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/auraudio/music/tools/AudioOptionTool$5;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 6
    .line 7
    iget-object v2, v0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mContext:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v3, v0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    iget-object v5, v0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$indexes:Ljava/util/List;

    .line 12
    .line 13
    iget-object v6, v0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 14
    .line 15
    move-object v4, p1

    .line 16
    invoke-static/range {v1 .. v6}, Lcom/auraudio/music/tools/AudioOptionTool;->access$100(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
