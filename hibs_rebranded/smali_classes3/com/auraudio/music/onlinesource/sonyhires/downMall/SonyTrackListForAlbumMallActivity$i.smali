.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->Q3(Lcom/auraudio/music/online/sony/CouponBean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/online/sony/CouponBean;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;Lcom/auraudio/music/online/sony/CouponBean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->a:Lcom/auraudio/music/online/sony/CouponBean;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->a:Lcom/auraudio/music/online/sony/CouponBean;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/CouponBean;->getId()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->setCouponId(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->a:Lcom/auraudio/music/online/sony/CouponBean;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->setDiscount(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getPrice()F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->a:Lcom/auraudio/music/online/sony/CouponBean;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    int-to-float v1, v1

    .line 54
    mul-float v0, v0, v1

    .line 55
    .line 56
    const/high16 v1, 0x42c80000    # 100.0f

    .line 57
    .line 58
    div-float/2addr v0, v1

    .line 59
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->setDiscountPrice(F)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/HibyPayTool;->requestSonyHiresDownMallAlbumExchange(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 76
    .line 77
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->H:LP6/A;

    .line 78
    .line 79
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 80
    .line 81
    .line 82
    return-void
.end method
