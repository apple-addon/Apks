.class public Lcom/auraudio/music/online/sony/PriceInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private cid:Ljava/lang/String;

.field private couponId:Ljava/lang/String;

.field private money:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private number:I

.field private type:Ljava/lang/String;

.field private wid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->wid:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/online/sony/PriceInfo;->cid:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/online/sony/PriceInfo;->name:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/auraudio/music/online/sony/PriceInfo;->money:Ljava/lang/String;

    .line 7
    iput p5, p0, Lcom/auraudio/music/online/sony/PriceInfo;->number:I

    .line 8
    iput-object p6, p0, Lcom/auraudio/music/online/sony/PriceInfo;->type:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getCid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/PriceInfo;->cid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCouponId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/PriceInfo;->couponId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMoney()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/PriceInfo;->money:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/PriceInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/online/sony/PriceInfo;->number:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/PriceInfo;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/PriceInfo;->wid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->cid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCouponId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->couponId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMoney(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->money:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->number:I

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setWid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/PriceInfo;->wid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
