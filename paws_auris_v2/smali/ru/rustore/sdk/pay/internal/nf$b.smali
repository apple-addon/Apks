.class public final Lru/rustore/sdk/pay/internal/nf$b;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/nf;->a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/nf;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/nf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/nf$b;->a:Lru/rustore/sdk/pay/internal/nf;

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
    new-instance v1, Lru/rustore/sdk/pay/model/ProductPurchaseResult;

    .line 13
    .line 14
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 15
    .line 16
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/ej$b$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 17
    .line 18
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    .line 19
    .line 20
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 21
    .line 22
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    .line 23
    .line 24
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 25
    .line 26
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 27
    .line 28
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 29
    .line 30
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 31
    .line 32
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    .line 33
    .line 34
    .line 35
    move-result-object v8

    .line 36
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$b$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 37
    .line 38
    iget-boolean v9, p1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 39
    .line 40
    invoke-direct/range {v1 .. v9}, Lru/rustore/sdk/pay/model/ProductPurchaseResult;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/Quantity;Z)V

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 53
    .line 54
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->c:Lru/rustore/sdk/pay/model/OrderId;

    .line 55
    .line 56
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 57
    .line 58
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->e:Lru/rustore/sdk/pay/model/ProductId;

    .line 59
    .line 60
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 61
    .line 62
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->d:Lru/rustore/sdk/pay/model/Quantity;

    .line 63
    .line 64
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->f:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 65
    .line 66
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->g:Lru/rustore/sdk/pay/model/ProductType;

    .line 67
    .line 68
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->h:Ljava/lang/Boolean;

    .line 69
    .line 70
    iget-object v9, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 71
    .line 72
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;

    .line 73
    .line 74
    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const-string v0, "Incorrect type of purchase result: "

    .line 87
    .line 88
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    const/4 v2, 0x2

    .line 96
    invoke-direct {v0, p1, v1, v2, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nf$b;->a:Lru/rustore/sdk/pay/internal/nf;

    .line 100
    .line 101
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nf;->p:Lru/rustore/sdk/pay/internal/r9;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 107
    .line 108
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    throw v0

    .line 112
    :cond_2
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseCancelled;

    .line 113
    .line 114
    check-cast p1, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 115
    .line 116
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ej$b$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 117
    .line 118
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ej$b$a;->b:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 119
    .line 120
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ej$b$a;->c:Lru/rustore/sdk/pay/model/ProductType;

    .line 121
    .line 122
    invoke-direct {v0, v1, v2, p1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseCancelled;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ProductType;)V

    .line 123
    .line 124
    .line 125
    throw v0
.end method
