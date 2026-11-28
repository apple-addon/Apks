.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/online/sony/CouponBean;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getAlbumId()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const-string p3, ""

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    new-instance p2, Landroid/content/Intent;

    .line 22
    .line 23
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 24
    .line 25
    const-class p5, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 26
    .line 27
    invoke-direct {p2, p4, p5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    new-instance p4, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getAlbumId()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string p3, "id"

    .line 50
    .line 51
    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getMusicId()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_1

    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    new-instance p4, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getMusicId()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c$a;

    .line 90
    .line 91
    invoke-direct {p3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$c;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 95
    .line 96
    .line 97
    :cond_1
    :goto_0
    return-void
.end method
