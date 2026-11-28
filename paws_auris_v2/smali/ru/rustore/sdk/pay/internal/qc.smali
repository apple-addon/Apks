.class public final synthetic Lru/rustore/sdk/pay/internal/qc;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6

    .line 1
    const-string v4, "mapToPaymentWithSavedCard"

    .line 2
    .line 3
    const-string v5, "mapToPaymentWithSavedCard(Lru/rustore/sdk/pay/internal/payment/data/PaymentDto;)Lru/rustore/sdk/pay/internal/payment/domain/Payment$SavedCard;"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/pb;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/qa;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lru/rustore/sdk/pay/internal/pb;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    new-instance v1, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 16
    .line 17
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/qa;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 23
    .line 24
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/qa;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/qa;->c:Ljava/lang/String;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v5, 0x1

    .line 39
    if-eq v3, v5, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 43
    .line 44
    const-string v1, "The payment URL for saved card is invalid"

    .line 45
    .line 46
    const/4 v2, 0x2

    .line 47
    invoke-direct {p1, v1, v4, v2, v4}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pb;->b:Lru/rustore/sdk/pay/internal/r9;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 56
    .line 57
    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    throw p1

    .line 61
    :cond_1
    :goto_0
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/qa;->c:Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    new-instance v4, Lru/rustore/sdk/pay/model/Url;

    .line 66
    .line 67
    invoke-direct {v4, v3}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pb;->a:Lru/rustore/sdk/pay/internal/uj;

    .line 71
    .line 72
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qa;->e:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    new-instance v0, Lru/rustore/sdk/pay/internal/ea;

    .line 79
    .line 80
    invoke-direct {v0, v4, v1, v2, p1}, Lru/rustore/sdk/pay/internal/ea;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method
