.class public final Lru/rustore/sdk/pay/internal/qq;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/rq;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/rq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qq;->a:Lru/rustore/sdk/pay/internal/rq;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/ej;

    .line 2
    .line 3
    const-string v0, "purchaseResult"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 13
    .line 14
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$b$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 15
    .line 16
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 28
    .line 29
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->c:Lru/rustore/sdk/pay/model/OrderId;

    .line 30
    .line 31
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 32
    .line 33
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->e:Lru/rustore/sdk/pay/model/ProductId;

    .line 34
    .line 35
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 36
    .line 37
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->d:Lru/rustore/sdk/pay/model/Quantity;

    .line 38
    .line 39
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->f:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 40
    .line 41
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->g:Lru/rustore/sdk/pay/model/ProductType;

    .line 42
    .line 43
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->h:Ljava/lang/Boolean;

    .line 44
    .line 45
    iget-object v9, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 46
    .line 47
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;

    .line 48
    .line 49
    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string v0, "Incorrect type of purchase result: "

    .line 62
    .line 63
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    const/4 v2, 0x2

    .line 71
    invoke-direct {v0, p1, v1, v2, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/qq;->a:Lru/rustore/sdk/pay/internal/rq;

    .line 75
    .line 76
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rq;->f:Lru/rustore/sdk/pay/internal/r9;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 82
    .line 83
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :cond_2
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseCancelled;

    .line 88
    .line 89
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 90
    .line 91
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ej$b$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 92
    .line 93
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$b$a;->b:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 94
    .line 95
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$b$a;->c:Lru/rustore/sdk/pay/model/ProductType;

    .line 96
    .line 97
    invoke-direct {v0, v1, v2, p1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseCancelled;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ProductType;)V

    .line 98
    .line 99
    .line 100
    throw v0
.end method
