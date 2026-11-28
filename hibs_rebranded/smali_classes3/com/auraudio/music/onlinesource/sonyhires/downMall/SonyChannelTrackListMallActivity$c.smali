.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 4
    .line 5
    const-class p4, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 6
    .line 7
    invoke-direct {p1, p2, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    new-instance p2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 16
    .line 17
    invoke-static {p4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    check-cast p4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 26
    .line 27
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbumId()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string p4, ""

    .line 35
    .line 36
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const-string p4, "id"

    .line 44
    .line 45
    invoke-virtual {p1, p4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 49
    .line 50
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 59
    .line 60
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    const-string p3, "tracks"

    .line 65
    .line 66
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyChannelTrackListMallActivity;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
