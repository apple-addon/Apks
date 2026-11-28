.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/online/sony/CouponBean;

.field public b:Lorg/json/JSONArray;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/sony/CouponBean;Lorg/json/JSONArray;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->a:Lcom/auraudio/music/online/sony/CouponBean;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->b:Lorg/json/JSONArray;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Lcom/auraudio/music/online/sony/CouponBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->a:Lcom/auraudio/music/online/sony/CouponBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lorg/json/JSONArray;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->b:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Lcom/auraudio/music/online/sony/CouponBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->a:Lcom/auraudio/music/online/sony/CouponBean;

    .line 2
    .line 3
    return-void
.end method

.method public d(Lorg/json/JSONArray;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->b:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-void
.end method
