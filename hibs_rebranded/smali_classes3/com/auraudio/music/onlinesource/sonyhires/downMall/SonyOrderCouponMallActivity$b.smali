.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/ExpandableListView$OnGroupClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGroupClick(Landroid/widget/ExpandableListView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    const p1, 0x7f0a0213

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/widget/CheckBox;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 p2, 0x1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    :goto_0
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 19
    .line 20
    invoke-static {p4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p4

    .line 24
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result p4

    .line 28
    if-ge p1, p4, :cond_1

    .line 29
    .line 30
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 31
    .line 32
    invoke-static {p4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p4

    .line 36
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    check-cast p4, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 41
    .line 42
    invoke-virtual {p4}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getGroupPost()I

    .line 43
    .line 44
    .line 45
    move-result p4

    .line 46
    if-ne p4, p3, :cond_0

    .line 47
    .line 48
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 49
    .line 50
    invoke-static {p4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p4

    .line 54
    invoke-interface {p4, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    add-int/lit8 p1, p1, -0x1

    .line 58
    .line 59
    :cond_0
    add-int/2addr p1, p2

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Landroid/widget/BaseExpandableListAdapter;->notifyDataSetChanged()V

    .line 68
    .line 69
    .line 70
    return p2
.end method
