.class public Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/HibyPayTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CheckCoupon"
.end annotation


# instance fields
.field private childPost:I

.field private couponBean:Lcom/auraudio/music/online/sony/CouponBean;

.field private groupPost:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/sony/CouponBean;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->couponBean:Lcom/auraudio/music/online/sony/CouponBean;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->childPost:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->groupPost:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getChildPost()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->childPost:I

    .line 2
    .line 3
    return v0
.end method

.method public getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->couponBean:Lcom/auraudio/music/online/sony/CouponBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGroupPost()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->groupPost:I

    .line 2
    .line 3
    return v0
.end method

.method public setChildPost(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->childPost:I

    .line 2
    .line 3
    return-void
.end method

.method public setCouponBean(Lcom/auraudio/music/online/sony/CouponBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->couponBean:Lcom/auraudio/music/online/sony/CouponBean;

    .line 2
    .line 3
    return-void
.end method

.method public setGroupPost(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->groupPost:I

    .line 2
    .line 3
    return-void
.end method
