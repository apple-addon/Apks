.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->E3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/online/sony/CouponBean;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/sony/CouponBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Landroid/widget/ProgressBar;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/16 v1, 0x8

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_0

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Landroid/widget/TextView;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/4 v0, 0x0

    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)Landroid/widget/TextView;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$a;->a(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
