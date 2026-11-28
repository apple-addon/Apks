.class public final Lru/rustore/sdk/pay/internal/l8;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cp;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 12
    .line 13
    const-string v1, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 2

    .line 33
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 34
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 35
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 36
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 37
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 38
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 39
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v1, :cond_0

    .line 40
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 41
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 42
    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lru/rustore/sdk/pay/internal/u7;

    .line 43
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 44
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 45
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 46
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 47
    :cond_0
    instance-of p1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz p1, :cond_1

    .line 48
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 49
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 50
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/n7;

    .line 51
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 52
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 53
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 54
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 55
    :cond_1
    instance-of p1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz p1, :cond_2

    .line 56
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 57
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 58
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/n7;

    .line 59
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 60
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 61
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 62
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_2
    if-nez v0, :cond_3

    .line 63
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 64
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 65
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/r9;

    const/4 v0, 0x3

    const/4 v1, 0x0

    .line 66
    invoke-static {v1, v1, v0, v1, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    move-result-object v0

    .line 67
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 68
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_3
    new-instance p1, Lׅ/zm;

    .line 69
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 70
    throw p1
.end method

.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 4
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 6
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 7
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v1, :cond_0

    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 9
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->a3:Lkotlin/Lazy;

    .line 10
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/e8;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 13
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/e8;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v2

    .line 14
    invoke-virtual {v1, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 15
    const-string v2, "rustore_payment"

    const-string v3, "1"

    invoke-virtual {v1, v2, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v1

    .line 17
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e8;->b:Lru/rustore/sdk/pay/internal/v;

    const-string v2, "appPurchase"

    invoke-virtual {v0, v2, v1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 18
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    const-string v2, "paySheetLoad"

    if-eqz v1, :cond_1

    .line 19
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 20
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->a3:Lkotlin/Lazy;

    .line 21
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/e8;

    .line 22
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/e8;->b:Lru/rustore/sdk/pay/internal/v;

    .line 23
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e8;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v0

    .line 24
    invoke-virtual {v1, v2, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 25
    :cond_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_2

    .line 26
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 27
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->a3:Lkotlin/Lazy;

    .line 28
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/e8;

    .line 29
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/e8;->b:Lru/rustore/sdk/pay/internal/v;

    .line 30
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e8;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v0

    .line 31
    invoke-virtual {v1, v2, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    :cond_2
    if-eqz v0, :cond_3

    return-void

    .line 32
    :cond_3
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {v0, v2, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0
.end method

.method public final a(Lru/rustore/sdk/pay/internal/ej;)V
    .locals 4

    .line 71
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 72
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->x2:Lkotlin/Lazy;

    .line 73
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/p6;

    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    const-string v1, "result"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/ej$a$c;

    if-eqz v1, :cond_0

    .line 77
    new-instance v1, Lru/rustore/sdk/pay/internal/ki$b;

    .line 78
    move-object v2, p1

    check-cast v2, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 79
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ej$a$c;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 80
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 81
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 82
    invoke-direct {v1, v3, v2}, Lru/rustore/sdk/pay/internal/ki$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    goto :goto_0

    .line 83
    :cond_0
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/ej$b$c;

    if-eqz v1, :cond_1

    .line 84
    new-instance v1, Lru/rustore/sdk/pay/internal/ki$b;

    .line 85
    move-object v2, p1

    check-cast v2, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 86
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ej$b$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 87
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 88
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 89
    invoke-direct {v1, v3, v2}, Lru/rustore/sdk/pay/internal/ki$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    goto :goto_0

    .line 90
    :cond_1
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/ej$a$b;

    if-eqz v1, :cond_2

    .line 91
    new-instance v1, Lru/rustore/sdk/pay/internal/ki$d;

    .line 92
    move-object v2, p1

    check-cast v2, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 93
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/ej$a$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 94
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ej$a$b;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 95
    invoke-direct {v1, v3, v2}, Lru/rustore/sdk/pay/internal/ki$d;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    goto :goto_0

    .line 96
    :cond_2
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/ej$b$b;

    if-eqz v1, :cond_3

    .line 97
    new-instance v1, Lru/rustore/sdk/pay/internal/ki$d;

    .line 98
    move-object v2, p1

    check-cast v2, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 99
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 100
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 101
    invoke-direct {v1, v3, v2}, Lru/rustore/sdk/pay/internal/ki$d;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    goto :goto_0

    .line 102
    :cond_3
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/ej$a$a;

    if-eqz v1, :cond_4

    .line 103
    new-instance v1, Lru/rustore/sdk/pay/internal/ki$a;

    .line 104
    move-object v2, p1

    check-cast v2, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 105
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ej$a$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 106
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/ki$a;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    goto :goto_0

    .line 107
    :cond_4
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/ej$b$a;

    if-eqz v1, :cond_5

    .line 108
    new-instance v1, Lru/rustore/sdk/pay/internal/ki$a;

    .line 109
    move-object v2, p1

    check-cast v2, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 110
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ej$b$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 111
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/ki$a;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 112
    :goto_0
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/p6;->b:Lru/rustore/sdk/pay/internal/mi;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    invoke-virtual {v2, v1}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 115
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/p6;->a:Lru/rustore/sdk/pay/internal/ij;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ij;->a:Lru/rustore/sdk/pay/internal/gj;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gj;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 118
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 119
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->r3:Lkotlin/Lazy;

    .line 120
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/xc;

    .line 121
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/xc;->a:Lru/rustore/sdk/pay/internal/wc;

    const/4 v0, 0x0

    .line 122
    iput-object v0, p1, Lru/rustore/sdk/pay/internal/wc;->a:Lru/rustore/sdk/pay/internal/vc;

    .line 123
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/l8;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 124
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->s3:Lkotlin/Lazy;

    .line 125
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/n;

    .line 126
    sget-object v0, Lru/rustore/sdk/pay/internal/m$c;->a:Lru/rustore/sdk/pay/internal/m$c;

    .line 127
    iput-object v0, p1, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    return-void

    .line 128
    :cond_5
    new-instance p1, Lׅ/zm;

    .line 129
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 130
    throw p1
.end method
