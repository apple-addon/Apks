.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestAlbumTrackListSync(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetAlbumResult:Z

    .line 5
    .line 6
    return-void
.end method

.method public onLoad()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$602(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$602(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->isGetAlbumResult:Z

    .line 12
    .line 13
    return-void
.end method
