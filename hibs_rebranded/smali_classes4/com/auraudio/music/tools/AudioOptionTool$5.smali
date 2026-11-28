.class Lcom/auraudio/music/tools/AudioOptionTool$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool;

.field final synthetic val$from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

.field final synthetic val$indexes:Ljava/util/List;

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$indexes:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mContext:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public toDoAdd(ILjava/util/List;)V
    .locals 6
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
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$indexes:Ljava/util/List;

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$5$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/AudioOptionTool$5$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$5;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioMapInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 17
    .line 18
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    move-object v3, p1

    .line 23
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mContext:Landroid/content/Context;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object v4, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$indexes:Ljava/util/List;

    .line 32
    .line 33
    iget-object v5, p0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 34
    .line 35
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/tools/AudioOptionTool;->access$100(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method
