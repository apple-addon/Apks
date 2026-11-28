.class Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2$1;->this$1:Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;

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
    .locals 0

    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2$1;->this$1:Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$400(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getNormal()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const v0, 0x7f080492

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2$1;->this$1:Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$200(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/widget/ImageView;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 39
    .line 40
    .line 41
    return-void
.end method
