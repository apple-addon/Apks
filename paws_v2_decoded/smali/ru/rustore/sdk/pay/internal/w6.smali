.class public final synthetic Lru/rustore/sdk/pay/internal/w6;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/y6;)V
    .locals 6

    .line 1
    const-string v4, "handlePurchasePaymentResult"

    .line 2
    .line 3
    const-string v5, "handlePurchasePaymentResult(Lru/rustore/sdk/pay/internal/purchase/domain/PurchasePaymentResult;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/y6;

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
    .locals 4

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/zi;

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
    check-cast v0, Lru/rustore/sdk/pay/internal/y6;

    .line 11
    .line 12
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/zi$b;

    .line 13
    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/y6;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 17
    .line 18
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Lru/rustore/sdk/pay/internal/v6;

    .line 21
    .line 22
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/v6$a;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    new-instance v1, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 28
    .line 29
    check-cast p1, Lru/rustore/sdk/pay/internal/v6$a;

    .line 30
    .line 31
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v6$a;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 32
    .line 33
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/ej$a$c;-><init>(Lru/rustore/sdk/pay/internal/v0;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 37
    .line 38
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 39
    .line 40
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    .line 50
    .line 51
    invoke-virtual {p1, v1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/v6$c;

    .line 56
    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    new-instance v1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 60
    .line 61
    check-cast p1, Lru/rustore/sdk/pay/internal/v6$c;

    .line 62
    .line 63
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 64
    .line 65
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/ej$b$c;-><init>(Lru/rustore/sdk/pay/internal/rd;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 69
    .line 70
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 71
    .line 72
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    .line 82
    .line 83
    invoke-virtual {p1, v1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/v6$d;

    .line 88
    .line 89
    if-eqz v1, :cond_3

    .line 90
    .line 91
    new-instance v1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 92
    .line 93
    check-cast p1, Lru/rustore/sdk/pay/internal/v6$d;

    .line 94
    .line 95
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v6$d;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 96
    .line 97
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/ej$b$c;-><init>(Lru/rustore/sdk/pay/internal/rd;)V

    .line 98
    .line 99
    .line 100
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 101
    .line 102
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 103
    .line 104
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    .line 114
    .line 115
    invoke-virtual {p1, v1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/zi$a;

    .line 123
    .line 124
    if-eqz p1, :cond_3

    .line 125
    .line 126
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 127
    .line 128
    const-string v1, "External payment was rejected"

    .line 129
    .line 130
    const/4 v2, 0x2

    .line 131
    const/4 v3, 0x0

    .line 132
    invoke-direct {p1, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    :cond_3
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p1
.end method
