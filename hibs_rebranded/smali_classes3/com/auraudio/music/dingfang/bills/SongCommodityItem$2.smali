.class Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->getMusicInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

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

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$100(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/widget/TextView;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbum()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 17
    .line 18
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$000(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/widget/TextView;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_0

    .line 48
    .line 49
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 50
    .line 51
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 56
    .line 57
    .line 58
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    new-instance p3, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbumId()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Ljava/lang/Integer;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p1, ""

    .line 81
    .line 82
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    new-instance p3, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2$1;

    .line 90
    .line 91
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2$1;-><init>(Lcom/auraudio/music/dingfang/bills/SongCommodityItem$2;)V

    .line 92
    .line 93
    .line 94
    const-string v0, "album"

    .line 95
    .line 96
    invoke-virtual {p2, v0, p1, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;)V

    .line 97
    .line 98
    .line 99
    return-void
.end method
