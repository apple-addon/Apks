.class public Lcom/auraudio/music/dingfang/bills/BillInfoEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

.field private priceInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/sony/PriceInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/sony/BillInfoV3;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/online/sony/BillInfoV3;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/sony/PriceInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/BillInfoEvent;->billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/bills/BillInfoEvent;->priceInfos:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getBillInfoV3()Lcom/auraudio/music/online/sony/BillInfoV3;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/BillInfoEvent;->billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPriceInfos()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/sony/PriceInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/BillInfoEvent;->priceInfos:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
