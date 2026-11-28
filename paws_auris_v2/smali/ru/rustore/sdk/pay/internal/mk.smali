.class public final Lru/rustore/sdk/pay/internal/mk;
.super Lׅ/s72;
.source "_"


# static fields
.field public static final synthetic o:I


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/es;

.field public final b:Lru/rustore/sdk/pay/internal/b7;

.field public final c:Lru/rustore/sdk/pay/internal/h7;

.field public final d:Lru/rustore/sdk/pay/internal/u7;

.field public final e:Lru/rustore/sdk/pay/internal/n7;

.field public final f:Lru/rustore/sdk/pay/internal/om;

.field public final g:Lru/rustore/sdk/pay/internal/zc;

.field public final h:Lru/rustore/sdk/pay/internal/ek;

.field public final i:Lru/rustore/sdk/pay/internal/gk;

.field public final j:Lru/rustore/sdk/pay/internal/r9;

.field public final k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final l:Lru/rustore/sdk/reactive/subject/Subject;

.field public final m:Ljava/util/ArrayList;

.field public n:I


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
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->a2:Lkotlin/Lazy;

    .line 9
    .line 10
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lru/rustore/sdk/pay/internal/es;

    .line 15
    .line 16
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->a:Lru/rustore/sdk/pay/internal/es;

    .line 17
    .line 18
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->b2:Lkotlin/Lazy;

    .line 19
    .line 20
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lru/rustore/sdk/pay/internal/b7;

    .line 25
    .line 26
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 27
    .line 28
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lru/rustore/sdk/pay/internal/h7;

    .line 35
    .line 36
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->c:Lru/rustore/sdk/pay/internal/h7;

    .line 37
    .line 38
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 39
    .line 40
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lru/rustore/sdk/pay/internal/u7;

    .line 45
    .line 46
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->d:Lru/rustore/sdk/pay/internal/u7;

    .line 47
    .line 48
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 49
    .line 50
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 55
    .line 56
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 57
    .line 58
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->Q2:Lkotlin/Lazy;

    .line 59
    .line 60
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lru/rustore/sdk/pay/internal/om;

    .line 65
    .line 66
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->f:Lru/rustore/sdk/pay/internal/om;

    .line 67
    .line 68
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->d3:Lkotlin/Lazy;

    .line 69
    .line 70
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lru/rustore/sdk/pay/internal/zc;

    .line 75
    .line 76
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->g:Lru/rustore/sdk/pay/internal/zc;

    .line 77
    .line 78
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->h4:Lkotlin/Lazy;

    .line 79
    .line 80
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lru/rustore/sdk/pay/internal/ek;

    .line 85
    .line 86
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->h:Lru/rustore/sdk/pay/internal/ek;

    .line 87
    .line 88
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->f4:Lkotlin/Lazy;

    .line 89
    .line 90
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lru/rustore/sdk/pay/internal/gk;

    .line 95
    .line 96
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/mk;->i:Lru/rustore/sdk/pay/internal/gk;

    .line 97
    .line 98
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 99
    .line 100
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lru/rustore/sdk/pay/internal/r9;

    .line 105
    .line 106
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->j:Lru/rustore/sdk/pay/internal/r9;

    .line 107
    .line 108
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 109
    .line 110
    sget-object v1, Lru/rustore/sdk/pay/internal/e9$a;->a:Lru/rustore/sdk/pay/internal/e9$a;

    .line 111
    .line 112
    invoke-direct {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 116
    .line 117
    invoke-static {v0}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->l:Lru/rustore/sdk/reactive/subject/Subject;

    .line 122
    .line 123
    new-instance v0, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    .line 128
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->m:Ljava/util/ArrayList;

    .line 129
    .line 130
    return-void

    .line 131
    :cond_0
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 132
    .line 133
    const-string v1, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 134
    .line 135
    const/4 v2, 0x2

    .line 136
    const/4 v3, 0x0

    .line 137
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 138
    .line 139
    .line 140
    throw v0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 4

    const-string v0, "errorMessage"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->j:Lru/rustore/sdk/pay/internal/r9;

    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-direct {v1, p1, v2, v3, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v0, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 3
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/mk;->b(Ljava/lang/String;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V
    .locals 11

    .line 4
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$b$b;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    .line 5
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz p1, :cond_1

    .line 6
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v4, v3

    goto :goto_1

    :cond_1
    move-object v4, v1

    :goto_1
    if-eqz p1, :cond_2

    .line 7
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    goto :goto_2

    :cond_2
    move-object v3, v1

    :goto_2
    if-eqz p1, :cond_3

    .line 8
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v5, :cond_3

    .line 9
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v5

    goto :goto_3

    :cond_3
    move-object v5, v1

    :goto_3
    if-eqz p1, :cond_4

    .line 10
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    goto :goto_4

    :cond_4
    move-object v6, v1

    :goto_4
    if-eqz p1, :cond_5

    .line 11
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_5

    :cond_5
    move-object v7, v1

    :goto_5
    if-eqz p1, :cond_6

    .line 12
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    goto :goto_6

    :cond_6
    move-object v8, v1

    :goto_6
    if-eqz p1, :cond_7

    .line 13
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 14
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_7

    :cond_7
    move-object p1, v1

    .line 15
    :goto_7
    new-instance v9, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    const/4 v10, 0x2

    invoke-direct {v9, p2, v1, v10, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v1, v3

    move-object v3, v6

    move-object v6, v7

    move-object v7, p1

    .line 16
    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 17
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/mk;->i:Lru/rustore/sdk/pay/internal/gk;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/gk;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 p2, 0x0

    .line 19
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->c:Lru/rustore/sdk/pay/internal/h7;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 6
    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 8
    .line 9
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->d:Lru/rustore/sdk/pay/internal/u7;

    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 17
    .line 18
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 19
    .line 20
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v1, v2

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v3, v2

    .line 34
    :goto_1
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v0, v2

    .line 40
    :goto_2
    new-instance v4, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 41
    .line 42
    const/4 v5, 0x2

    .line 43
    invoke-direct {v4, p1, v2, v5, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 44
    .line 45
    .line 46
    new-instance p1, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 47
    .line 48
    invoke-direct {p1, v1, v3, v0, v4}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->i:Lru/rustore/sdk/pay/internal/gk;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {v0, p1, v1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 64
    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 68
    .line 69
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 70
    .line 71
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 72
    .line 73
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 74
    .line 75
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/mk;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    .line 80
    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 84
    .line 85
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 86
    .line 87
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 88
    .line 89
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 90
    .line 91
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/mk;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_5
    if-nez v0, :cond_6

    .line 96
    .line 97
    invoke-virtual {p0, v2, p1}, Lru/rustore/sdk/pay/internal/mk;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    return-void
.end method

.method public final onCleared()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mk;->m:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 17
    .line 18
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method
