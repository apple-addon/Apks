.class public Lcom/auraudio/music/online/sony/BillInfoV3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private billNo:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private optional:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private orderInfo:Ljava/lang/String;

.field private qrCode:Ljava/lang/String;

.field private realPay:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getBillNo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->billNo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOptional()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->optional:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object v0
.end method

.method public getOrderInfo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->orderInfo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getQrCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->qrCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRealPay()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->realPay:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBillNo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->billNo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOptional(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->optional:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setOrderInfo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->orderInfo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setQrCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->qrCode:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRealPay(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/BillInfoV3;->realPay:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
