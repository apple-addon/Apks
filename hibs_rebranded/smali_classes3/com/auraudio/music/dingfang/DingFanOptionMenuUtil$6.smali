.class Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$list_AudioInfo:Ljava/util/List;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;->val$list_AudioInfo:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    new-instance p2, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6$1;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6$1;-><init>(Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;)V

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
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;->val$list_AudioInfo:Ljava/util/List;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    .line 26
    .line 27
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;->val$context:Landroid/content/Context;

    .line 30
    .line 31
    check-cast v2, Landroid/app/Activity;

    .line 32
    .line 33
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method
