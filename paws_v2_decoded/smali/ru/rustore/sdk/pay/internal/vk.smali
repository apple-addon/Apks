.class public final Lru/rustore/sdk/pay/internal/vk;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/wk;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/ej;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/wk;Lru/rustore/sdk/pay/internal/ej;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/vk;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/vk;->b:Lru/rustore/sdk/pay/internal/ej;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/zi;

    .line 2
    .line 3
    const-string v0, "purchasePaymentResult"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lru/rustore/sdk/pay/internal/zi$b;->a:Lru/rustore/sdk/pay/internal/zi$b;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/vk;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 17
    .line 18
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 19
    .line 20
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->C2:Lkotlin/Lazy;

    .line 21
    .line 22
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lru/rustore/sdk/pay/internal/rk;

    .line 27
    .line 28
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/vk;->b:Lru/rustore/sdk/pay/internal/ej;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v1, "result"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {p1, v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-object v0, Lru/rustore/sdk/pay/internal/zi$a;->a:Lru/rustore/sdk/pay/internal/zi$a;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/vk;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 54
    .line 55
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 56
    .line 57
    const-string v1, "Error occurred during payment by saved card"

    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p1
.end method
