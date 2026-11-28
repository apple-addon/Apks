.class public final synthetic Lru/rustore/sdk/pay/internal/th;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 6

    .line 1
    const-string v4, "proceedSuccessProductPurchase"

    .line 2
    .line 3
    const-string v5, "proceedSuccessProductPurchase(Lru/rustore/sdk/pay/internal/presentation/viewmodel/purchase/creation/PurchaseCreationViewModel$ContentStateProductData;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/gh;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/gh$a;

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
    check-cast v0, Lru/rustore/sdk/pay/internal/gh;

    .line 11
    .line 12
    sget-object v1, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/gh$a;->a:Lru/rustore/sdk/pay/internal/sa;

    .line 18
    .line 19
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/gh$a;->b:Lru/rustore/sdk/pay/internal/rd;

    .line 20
    .line 21
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/gh$a;->c:Z

    .line 22
    .line 23
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 24
    .line 25
    sget-object v4, Lru/rustore/sdk/pay/internal/eb;->a:Lru/rustore/sdk/pay/internal/eb;

    .line 26
    .line 27
    if-ne v3, v4, :cond_0

    .line 28
    .line 29
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 30
    .line 31
    sget-object v4, Lru/rustore/sdk/pay/internal/ue;->c:Lru/rustore/sdk/pay/internal/ue;

    .line 32
    .line 33
    if-ne v3, v4, :cond_0

    .line 34
    .line 35
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 36
    .line 37
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->p:Lkotlin/Lazy;

    .line 38
    .line 39
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lru/rustore/sdk/pay/internal/eh;

    .line 44
    .line 45
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 46
    .line 47
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    const-string v2, "consentStatus"

    .line 53
    .line 54
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v3, "purchaseId"

    .line 58
    .line 59
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    new-instance v4, Lru/rustore/sdk/pay/internal/je;

    .line 68
    .line 69
    invoke-direct {v4}, Lru/rustore/sdk/pay/internal/je;-><init>()V

    .line 70
    .line 71
    .line 72
    new-instance v5, Lkotlin/Pair;

    .line 73
    .line 74
    invoke-direct {v5, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    new-instance v0, Lkotlin/Pair;

    .line 78
    .line 79
    invoke-direct {v0, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/4 v1, 0x2

    .line 83
    new-array v1, v1, [Lkotlin/Pair;

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    aput-object v5, v1, v2

    .line 87
    .line 88
    const/4 v2, 0x1

    .line 89
    aput-object v0, v1, v2

    .line 90
    .line 91
    invoke-static {v1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v4, v0}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Lru/rustore/sdk/pay/internal/cn;

    .line 99
    .line 100
    invoke-direct {v0, p1, v4}, Lru/rustore/sdk/pay/internal/cn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/je;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v4, v0}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_0
    invoke-virtual {v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/sa;Lru/rustore/sdk/pay/internal/rd;Z)V

    .line 108
    .line 109
    .line 110
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p1
.end method
