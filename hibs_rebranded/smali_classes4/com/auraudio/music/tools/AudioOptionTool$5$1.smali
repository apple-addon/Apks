.class Lcom/auraudio/music/tools/AudioOptionTool$5$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$5;->toDoAdd(ILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/AudioOptionTool$5;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$5;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$5$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$5;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(Landroid/util/SparseArray;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$5$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$5;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$indexes:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 30
    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isOnlineSourcePlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_0

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$5$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$5;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mContext:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$5$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$5;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mContext:Landroid/content/Context;

    .line 57
    .line 58
    const v1, 0x7f130048

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$5$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$5;

    .line 70
    .line 71
    iget-object p1, p1, Lcom/auraudio/music/tools/AudioOptionTool$5;->val$mContext:Landroid/content/Context;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$5$1$1;

    .line 74
    .line 75
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/AudioOptionTool$5$1$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$5$1;)V

    .line 76
    .line 77
    .line 78
    const/4 v1, 0x1

    .line 79
    invoke-static {p1, v0, v1, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->showCreatePlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;ZZ)V

    .line 80
    .line 81
    .line 82
    return-void
.end method
