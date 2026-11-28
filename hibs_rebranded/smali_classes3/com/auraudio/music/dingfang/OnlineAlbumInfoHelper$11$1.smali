.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;->toDoAdd(ILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f1302af

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;->val$list_AudioInfo:Ljava/util/List;

    .line 6
    .line 7
    new-instance v2, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    .line 8
    .line 9
    new-instance v3, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;

    .line 12
    .line 13
    iget-object v4, v4, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;->val$context:Landroid/content/Context;

    .line 14
    .line 15
    check-cast v4, Landroid/app/Activity;

    .line 16
    .line 17
    invoke-direct {v3, v4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v1, p1, v0, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$200(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
