.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

.field final synthetic val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;

.field final synthetic val$type:Ljava/lang/String;

.field final synthetic val$value:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;[Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$value:[Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$type:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->onResult(Ljava/lang/String;)V

    return-void
.end method

.method public onResult(Ljava/lang/String;)V
    .locals 2

    .line 2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$value:[Ljava/lang/String;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$value:[Ljava/lang/String;

    aput-object p1, v0, v1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$type:Ljava/lang/String;

    const-string v1, "album"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    invoke-static {p1, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$302(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$300(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;->onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$type:Ljava/lang/String;

    const-string v1, "playlist"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    invoke-static {p1, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$402(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$5;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$400(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;->onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V

    :cond_1
    :goto_0
    return-void
.end method
