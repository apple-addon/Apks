.class public final Lru/rustore/sdk/pay/internal/ll;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ml;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ml;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ll;->a:Lru/rustore/sdk/pay/internal/ml;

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
    .locals 5

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/ha;

    .line 2
    .line 3
    const-string v0, "purchaseWithSbpBinding"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ll;->a:Lru/rustore/sdk/pay/internal/ml;

    .line 9
    .line 10
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ml;->g:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 11
    .line 12
    iget-object v1, v1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lru/rustore/sdk/pay/internal/wn;

    .line 15
    .line 16
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/wn$b;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 21
    .line 22
    const-string v2, "Unsupported purchase type during purchase with sbp binding"

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v1, v2, v3, v4, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/ml;->f:Lru/rustore/sdk/pay/internal/r9;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 35
    .line 36
    invoke-static {v2, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/ml;->a(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/wn$a;

    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ml;->c:Lru/rustore/sdk/pay/internal/gt;

    .line 48
    .line 49
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ha;->c:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/gt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/wn$c;

    .line 56
    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ml;->d:Lru/rustore/sdk/pay/internal/mt;

    .line 60
    .line 61
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ha;->c:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ll;->a:Lru/rustore/sdk/pay/internal/ml;

    .line 67
    .line 68
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ml;->b:Lru/rustore/sdk/pay/internal/zp;

    .line 69
    .line 70
    sget-object v1, Lru/rustore/sdk/pay/internal/vc$g;->a:Lru/rustore/sdk/pay/internal/vc$g;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ll;->a:Lru/rustore/sdk/pay/internal/ml;

    .line 76
    .line 77
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ml;->e:Lru/rustore/sdk/pay/internal/hl;

    .line 78
    .line 79
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ha;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    const-string v1, "purchaseId"

    .line 85
    .line 86
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hl;->a:Lru/rustore/sdk/pay/internal/an;

    .line 90
    .line 91
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 92
    .line 93
    .line 94
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 95
    .line 96
    return-object p1
.end method
