.class public final Lru/rustore/sdk/pay/internal/s0;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/t0;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/s0;->a:Lru/rustore/sdk/pay/internal/t0;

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
    .locals 4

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
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Success;

    .line 13
    .line 14
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 15
    .line 16
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$a$c;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 17
    .line 18
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 19
    .line 20
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 21
    .line 22
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2, p1}, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Success;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    new-instance v0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Cancelled;

    .line 33
    .line 34
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 35
    .line 36
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ej$a$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 37
    .line 38
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$a$a;->b:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 39
    .line 40
    invoke-direct {v0, v1, p1}, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Cancelled;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 41
    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    new-instance v0, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;

    .line 49
    .line 50
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 51
    .line 52
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ej$a$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 53
    .line 54
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$a$b;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 55
    .line 56
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/ej$a$b;->a:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 57
    .line 58
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$a$b;->d:Ljava/lang/Throwable;

    .line 59
    .line 60
    invoke-direct {v0, v1, v2, v3, p1}, Lru/rustore/sdk/pay/model/ApplicationPurchaseResult$Failure;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v0, "Incorrect type of purchase result: "

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 79
    .line 80
    const/4 v1, 0x0

    .line 81
    const/4 v2, 0x2

    .line 82
    invoke-direct {v0, p1, v1, v2, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/s0;->a:Lru/rustore/sdk/pay/internal/t0;

    .line 86
    .line 87
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t0;->f:Lru/rustore/sdk/pay/internal/r9;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 93
    .line 94
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw v0
.end method
