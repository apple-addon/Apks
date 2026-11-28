.class public final Lru/rustore/sdk/pay/RuStorePayClient;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/pay/RuStorePayClient$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lru/rustore/sdk/pay/RuStorePayClient$Companion;


# instance fields
.field public final A:Lkotlin/Lazy;

.field public final B:Lkotlin/Lazy;

.field public final А:Lkotlin/Lazy;

.field public final В:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/RuStorePayClient$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/pay/RuStorePayClient;->Companion:Lru/rustore/sdk/pay/RuStorePayClient$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;)V
    .locals 1

    .line 1
    const-string v0, "purchaseInteractor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "productInteractor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "intentInteractor"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "userInteractor"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/pay/RuStorePayClient;->В:Lkotlin/Lazy;

    .line 25
    .line 26
    iput-object p2, p0, Lru/rustore/sdk/pay/RuStorePayClient;->B:Lkotlin/Lazy;

    .line 27
    .line 28
    iput-object p3, p0, Lru/rustore/sdk/pay/RuStorePayClient;->А:Lkotlin/Lazy;

    .line 29
    .line 30
    iput-object p4, p0, Lru/rustore/sdk/pay/RuStorePayClient;->A:Lkotlin/Lazy;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final getIntentInteractor()Lru/rustore/sdk/pay/IntentInteractor;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/RuStorePayClient;->А:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lru/rustore/sdk/pay/IntentInteractor;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getProductInteractor()Lru/rustore/sdk/pay/ProductInteractor;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/RuStorePayClient;->B:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lru/rustore/sdk/pay/ProductInteractor;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getPurchaseInteractor()Lru/rustore/sdk/pay/PurchaseInteractor;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/RuStorePayClient;->В:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lru/rustore/sdk/pay/PurchaseInteractor;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getUserInteractor()Lru/rustore/sdk/pay/UserInteractor;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/RuStorePayClient;->A:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lru/rustore/sdk/pay/UserInteractor;

    .line 8
    .line 9
    return-object v0
.end method
