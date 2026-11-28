.class public final Lru/rustore/sdk/pay/internal/pf;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/callback/PurchaseEventListener;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/callback/PurchaseEventListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/pf;->a:Lru/rustore/sdk/pay/callback/PurchaseEventListener;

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
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/ki;

    .line 2
    .line 3
    const-string v0, "event"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ki$c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/pf;->a:Lru/rustore/sdk/pay/callback/PurchaseEventListener;

    .line 13
    .line 14
    check-cast p1, Lru/rustore/sdk/pay/internal/ki$c;

    .line 15
    .line 16
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ki$c;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 17
    .line 18
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ki$c;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 19
    .line 20
    invoke-interface {v0, v1, p1}, Lru/rustore/sdk/pay/callback/PurchaseEventListener;->onPurchaseCreated(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ki$e;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/pf;->a:Lru/rustore/sdk/pay/callback/PurchaseEventListener;

    .line 29
    .line 30
    check-cast p1, Lru/rustore/sdk/pay/internal/ki$e;

    .line 31
    .line 32
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ki$e;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 33
    .line 34
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ki$e;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 35
    .line 36
    invoke-interface {v0, v1, p1}, Lru/rustore/sdk/pay/callback/PurchaseEventListener;->onPaymentStarted(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ki$b;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/pf;->a:Lru/rustore/sdk/pay/callback/PurchaseEventListener;

    .line 45
    .line 46
    check-cast p1, Lru/rustore/sdk/pay/internal/ki$b;

    .line 47
    .line 48
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ki$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 49
    .line 50
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ki$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 51
    .line 52
    invoke-interface {v0, v1, p1}, Lru/rustore/sdk/pay/callback/PurchaseEventListener;->onPaymentCompleted(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ki$d;

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/pf;->a:Lru/rustore/sdk/pay/callback/PurchaseEventListener;

    .line 61
    .line 62
    check-cast p1, Lru/rustore/sdk/pay/internal/ki$d;

    .line 63
    .line 64
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ki$d;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 65
    .line 66
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ki$d;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 67
    .line 68
    invoke-interface {v0, v1, p1}, Lru/rustore/sdk/pay/callback/PurchaseEventListener;->onPaymentFailed(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ki$a;

    .line 73
    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/pf;->a:Lru/rustore/sdk/pay/callback/PurchaseEventListener;

    .line 77
    .line 78
    check-cast p1, Lru/rustore/sdk/pay/internal/ki$a;

    .line 79
    .line 80
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ki$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 81
    .line 82
    const/4 v1, 0x0

    .line 83
    invoke-interface {v0, p1, v1}, Lru/rustore/sdk/pay/callback/PurchaseEventListener;->onPurchaseCancelled(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p1
.end method
