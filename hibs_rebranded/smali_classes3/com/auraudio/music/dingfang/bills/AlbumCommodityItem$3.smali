.class Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->getMusicInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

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

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onLoad()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$700(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$100(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getArtist()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$200(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getTrackList()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, ""

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$000(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getNormal()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const v0, 0x7f080492

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$300(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/ImageView;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p1, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_0

    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_0

    .line 116
    .line 117
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$3;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 118
    .line 119
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 124
    .line 125
    .line 126
    :cond_0
    return-void
.end method
