.class public final synthetic Lru/rustore/sdk/pay/internal/tc;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6

    .line 1
    const-string v4, "mapToPaymentWithSbpBinding"

    .line 2
    .line 3
    const-string v5, "mapToPaymentWithSbpBinding(Lru/rustore/sdk/pay/internal/payment/data/PaymentDto;)Lru/rustore/sdk/pay/internal/payment/domain/Payment$SbpBinding;"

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
    new-instance v1, Lru/rustore/sdk/pay/internal/ha;

    .line 16
    .line 17
    new-instance v2, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 18
    .line 19
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/qa;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 25
    .line 26
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/qa;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pb;->a:Lru/rustore/sdk/pay/internal/uj;

    .line 32
    .line 33
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qa;->e:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {v1, v2, v3, p1}, Lru/rustore/sdk/pay/internal/ha;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 40
    .line 41
    .line 42
    return-object v1
.end method
