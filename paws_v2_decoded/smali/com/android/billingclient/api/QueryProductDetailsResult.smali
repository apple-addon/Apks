.class public final Lcom/android/billingclient/api/QueryProductDetailsResult;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation build Lcom/android/billingclient/api/zzo;
.end annotation


# instance fields
.field public final B:Ljava/util/List;

.field public final В:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/QueryProductDetailsResult;->В:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/billingclient/api/QueryProductDetailsResult;->B:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public static create(Ljava/util/List;Ljava/util/List;)Lcom/android/billingclient/api/QueryProductDetailsResult;
    .locals 1

    .line 1
    new-instance v0, Lcom/android/billingclient/api/QueryProductDetailsResult;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/QueryProductDetailsResult;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public getProductDetailsList()Ljava/util/List;
    .locals 1
    .annotation build Lcom/android/billingclient/api/zzo;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/QueryProductDetailsResult;->В:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUnfetchedProductList()Ljava/util/List;
    .locals 1
    .annotation build Lcom/android/billingclient/api/zzo;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/QueryProductDetailsResult;->B:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
