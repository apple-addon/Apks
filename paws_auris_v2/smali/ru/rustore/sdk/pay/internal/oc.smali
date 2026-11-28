.class public final synthetic Lru/rustore/sdk/pay/internal/oc;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6

    .line 1
    const-string v4, "mapToPaymentWithPhone"

    .line 2
    .line 3
    const-string v5, "mapToPaymentWithPhone(Lru/rustore/sdk/pay/internal/payment/data/PaymentDto;)Lru/rustore/sdk/pay/internal/payment/domain/Payment$MobilePhone;"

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
    .locals 5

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
    if-eqz v3, :cond_0

    .line 32
    .line 33
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    new-instance v3, Lru/rustore/sdk/pay/model/Url;

    .line 40
    .line 41
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/qa;->c:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pb;->a:Lru/rustore/sdk/pay/internal/uj;

    .line 47
    .line 48
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qa;->e:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v0, Lru/rustore/sdk/pay/internal/ca;

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2, p1}, Lru/rustore/sdk/pay/internal/ca;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 61
    .line 62
    const-string v1, "The payment URL for mobile phone account is invalid"

    .line 63
    .line 64
    const/4 v2, 0x0

    .line 65
    const/4 v3, 0x2

    .line 66
    invoke-direct {p1, v1, v2, v3, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pb;->b:Lru/rustore/sdk/pay/internal/r9;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 75
    .line 76
    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    throw p1
.end method
