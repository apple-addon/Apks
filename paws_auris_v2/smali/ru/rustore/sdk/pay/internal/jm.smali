.class public final Lru/rustore/sdk/pay/internal/jm;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/es;

.field public final b:Lru/rustore/sdk/pay/internal/b7;

.field public final c:Lru/rustore/sdk/pay/internal/n;

.field public final d:Lru/rustore/sdk/pay/internal/h7;

.field public final e:Lru/rustore/sdk/pay/internal/u7;

.field public final f:Lru/rustore/sdk/pay/internal/n7;

.field public final g:Lru/rustore/sdk/pay/internal/om;

.field public final h:Lru/rustore/sdk/pay/internal/mm;

.field public final i:Lru/rustore/sdk/pay/internal/km;

.field public final j:Lru/rustore/sdk/pay/internal/cd;

.field public final k:Lru/rustore/sdk/pay/internal/r9;

.field public final l:Ljava/util/ArrayList;

.field public m:I

.field public final n:Lru/rustore/sdk/reactive/subject/MutableStateSubject;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/es;Lru/rustore/sdk/pay/internal/b7;Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/h7;Lru/rustore/sdk/pay/internal/u7;Lru/rustore/sdk/pay/internal/n7;Lru/rustore/sdk/pay/internal/om;Lru/rustore/sdk/pay/internal/mm;Lru/rustore/sdk/pay/internal/km;Lru/rustore/sdk/pay/internal/cd;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "successUrlRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "failureUrlRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "activePurchaseStateRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "getActivePurchaseUseCase"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "getPurchaseApplicationUseCase"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "getProductPurchaseUseCase"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "rejectPurchaseUseCase"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "router"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "analytics"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "postMessageFactory"

    .line 47
    .line 48
    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "logger"

    .line 52
    .line 53
    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 60
    .line 61
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 62
    .line 63
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/jm;->c:Lru/rustore/sdk/pay/internal/n;

    .line 64
    .line 65
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/jm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 66
    .line 67
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/jm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 68
    .line 69
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 70
    .line 71
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/jm;->g:Lru/rustore/sdk/pay/internal/om;

    .line 72
    .line 73
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    .line 74
    .line 75
    iput-object p9, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 76
    .line 77
    iput-object p10, p0, Lru/rustore/sdk/pay/internal/jm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 78
    .line 79
    iput-object p11, p0, Lru/rustore/sdk/pay/internal/jm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 80
    .line 81
    new-instance p1, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->l:Ljava/util/ArrayList;

    .line 87
    .line 88
    new-instance p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 89
    .line 90
    sget-object p2, Lru/rustore/sdk/pay/internal/nm$a;->a:Lru/rustore/sdk/pay/internal/nm$a;

    .line 91
    .line 92
    invoke-direct {p1, p2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->n:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 96
    .line 97
    invoke-static {p1}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public static a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;
    .locals 5

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    .line 1
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    if-eqz p0, :cond_1

    .line 2
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_1

    :cond_1
    move-object v2, v0

    :goto_1
    if-eqz p0, :cond_2

    .line 3
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_2

    :cond_2
    move-object p0, v0

    .line 4
    :goto_2
    new-instance v3, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    const/4 v4, 0x2

    invoke-direct {v3, p1, v0, v4, v0}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    new-instance p1, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {p1, v1, v2, p0, v3}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    return-object p1
.end method

.method public static a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$b$b;
    .locals 11

    .line 63
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$b$b;

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    .line 64
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz p0, :cond_1

    .line 65
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v4, v3

    goto :goto_1

    :cond_1
    move-object v4, v1

    :goto_1
    if-eqz p0, :cond_2

    .line 66
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    goto :goto_2

    :cond_2
    move-object v3, v1

    :goto_2
    if-eqz p0, :cond_3

    .line 67
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v5, :cond_3

    .line 68
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v5

    goto :goto_3

    :cond_3
    move-object v5, v1

    :goto_3
    if-eqz p0, :cond_4

    .line 69
    iget-object v6, p0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    goto :goto_4

    :cond_4
    move-object v6, v1

    :goto_4
    if-eqz p0, :cond_5

    .line 70
    iget-object v7, p0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_5

    :cond_5
    move-object v7, v1

    :goto_5
    if-eqz p0, :cond_6

    .line 71
    iget-object v8, p0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    goto :goto_6

    :cond_6
    move-object v8, v1

    :goto_6
    if-eqz p0, :cond_7

    .line 72
    iget-boolean p0, p0, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 73
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    goto :goto_7

    :cond_7
    move-object p0, v1

    .line 74
    :goto_7
    new-instance v9, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    const/4 v10, 0x2

    invoke-direct {v9, p1, v1, v10, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v1, v3

    move-object v3, v6

    move-object v6, v7

    move-object v7, p0

    .line 75
    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    return-object v0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 5

    .line 238
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 239
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 240
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 241
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 242
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 243
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 244
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 245
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 246
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 247
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    .line 248
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mm;->a:Lru/rustore/sdk/pay/internal/an;

    .line 250
    invoke-virtual {v0, p1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 251
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    .line 252
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 253
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 254
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 255
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 256
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v0, :cond_1

    .line 257
    invoke-static {v3, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    .line 258
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mm;->a:Lru/rustore/sdk/pay/internal/an;

    .line 260
    invoke-virtual {v0, p1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 261
    :cond_1
    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/jm;->b(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    return-void

    .line 262
    :cond_2
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_5

    .line 263
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 264
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 265
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 266
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 267
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v4, :cond_3

    .line 268
    invoke-static {v3, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    .line 269
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mm;->a:Lru/rustore/sdk/pay/internal/an;

    .line 271
    invoke-virtual {v0, p1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 272
    :cond_3
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v0, :cond_4

    .line 273
    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/jm;->b(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    return-void

    .line 274
    :cond_4
    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/jm;->b(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    return-void

    :cond_5
    if-nez v0, :cond_6

    .line 275
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 276
    const-string v1, "No active purchase found"

    const/4 v2, 0x2

    invoke-static {v1, v3, v2, v3, v0}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    move-result-object v1

    .line 277
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v0, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 278
    invoke-virtual {p0, v3, p1}, Lru/rustore/sdk/pay/internal/jm;->b(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    return-void

    .line 279
    :cond_6
    new-instance p1, Lׅ/zm;

    .line 280
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 281
    throw p1
.end method

.method public final a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/j;Lru/rustore/sdk/pay/internal/v0;Lru/rustore/sdk/pay/internal/rd;)V
    .locals 6

    .line 6
    instance-of v0, p2, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    if-eqz p3, :cond_2

    .line 7
    iget-object v2, p3, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    .line 8
    :cond_0
    instance-of v2, p2, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v2, :cond_1

    if-eqz p4, :cond_2

    .line 9
    iget-object v2, p4, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    .line 10
    :cond_1
    instance-of v2, p2, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v2, :cond_f

    if-eqz p4, :cond_2

    .line 11
    iget-object v2, p4, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_2
    move-object v2, v1

    .line 12
    :goto_0
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/jm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 13
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/es;->a:Lru/rustore/sdk/pay/internal/ds;

    .line 14
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    new-instance v3, Lru/rustore/sdk/pay/model/Url;

    const-string v4, "https://api-m.rustore.ru/payment/redirect/success"

    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, p1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_a

    if-eqz v2, :cond_3

    .line 17
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/mm;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {p1, v2}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    :cond_3
    if-eqz v0, :cond_4

    .line 19
    const-string p1, "Application purchase details not found on success redirect"

    goto :goto_1

    .line 20
    :cond_4
    instance-of p1, p2, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz p1, :cond_5

    const-string p1, "Product purchase details not found on success redirect"

    goto :goto_1

    .line 21
    :cond_5
    instance-of p1, p2, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz p1, :cond_9

    const-string p1, "Subscription update purchase details not found on success redirect"

    .line 22
    :goto_1
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/jm;->k:Lru/rustore/sdk/pay/internal/r9;

    new-instance v3, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    const/4 v5, 0x2

    invoke-direct {v3, p1, v1, v5, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v1, v3}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    if-eqz v0, :cond_6

    .line 24
    invoke-static {p3, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    goto :goto_2

    .line 25
    :cond_6
    instance-of p3, p2, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz p3, :cond_7

    invoke-static {p4, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    goto :goto_2

    .line 26
    :cond_7
    instance-of p2, p2, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz p2, :cond_8

    invoke-static {p4, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    .line 27
    :goto_2
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/mm;->a:Lru/rustore/sdk/pay/internal/an;

    .line 29
    invoke-virtual {p2, p1, v4}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 30
    :cond_8
    new-instance p1, Lׅ/zm;

    .line 31
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 32
    throw p1

    .line 33
    :cond_9
    new-instance p1, Lׅ/zm;

    .line 34
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 35
    throw p1

    .line 36
    :cond_a
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 37
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/b7;->a:Lru/rustore/sdk/pay/internal/a7;

    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    new-instance v1, Lru/rustore/sdk/pay/model/Url;

    const-string v3, "https://api-m.rustore.ru/payment/redirect/fail"

    invoke-direct {v1, v3}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 40
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_e

    if-eqz v2, :cond_b

    .line 41
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->n:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    sget-object p2, Lru/rustore/sdk/pay/internal/nm$b;->a:Lru/rustore/sdk/pay/internal/nm$b;

    .line 42
    invoke-virtual {p1, p2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 43
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->g:Lru/rustore/sdk/pay/internal/om;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/om;->a:Lru/rustore/sdk/pay/internal/dj;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/dj;->a:Lru/rustore/sdk/pay/internal/hi;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hi;->a:Lru/rustore/sdk/pay/internal/ti;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    sget-object p2, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance p3, Lru/rustore/sdk/pay/internal/pi;

    invoke-direct {p3, v2}, Lru/rustore/sdk/pay/internal/pi;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    invoke-virtual {p2, p3}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p2

    .line 48
    sget-object p3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {p3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object p4

    invoke-static {p2, p4}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p2

    .line 49
    new-instance p4, Lru/rustore/sdk/pay/internal/si;

    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ti;->a:Lru/rustore/sdk/pay/internal/h1;

    invoke-direct {p4, p1}, Lru/rustore/sdk/pay/internal/si;-><init>(Ljava/lang/Object;)V

    invoke-static {p2, p4}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 50
    sget-object p2, Lru/rustore/sdk/pay/internal/gi;->a:Lru/rustore/sdk/pay/internal/gi;

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 51
    invoke-virtual {p3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object p2

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 52
    new-instance p2, Lru/rustore/sdk/pay/internal/fm;

    invoke-direct {p2, p0, v2}, Lru/rustore/sdk/pay/internal/fm;-><init>(Lru/rustore/sdk/pay/internal/jm;Lru/rustore/sdk/pay/model/PurchaseId;)V

    new-instance p3, Lru/rustore/sdk/pay/internal/gm;

    invoke-direct {p3, p0}, Lru/rustore/sdk/pay/internal/gm;-><init>(Lru/rustore/sdk/pay/internal/jm;)V

    invoke-static {p1, p2, p3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    .line 53
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->l:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_b
    const-string p1, "Error occurred during payment by card"

    if-eqz v0, :cond_c

    .line 54
    invoke-static {p3, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    .line 55
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/mm;->a:Lru/rustore/sdk/pay/internal/an;

    .line 57
    invoke-virtual {p2, p1, v4}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 58
    :cond_c
    instance-of p3, p2, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz p3, :cond_d

    invoke-virtual {p0, p4, p1}, Lru/rustore/sdk/pay/internal/jm;->b(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    return-void

    .line 59
    :cond_d
    instance-of p2, p2, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz p2, :cond_e

    invoke-virtual {p0, p4, p1}, Lru/rustore/sdk/pay/internal/jm;->b(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V

    :cond_e
    return-void

    .line 60
    :cond_f
    new-instance p1, Lׅ/zm;

    .line 61
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 62
    throw p1
.end method

.method public final a(Lru/rustore/sdk/pay/internal/ad;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 8

    .line 76
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$b;

    const-string v1, "rustore_payment"

    const-string v2, "type"

    const-string v3, "invoiceId"

    if-eqz v0, :cond_0

    .line 77
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    new-instance p4, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {p4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 80
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v0

    .line 81
    invoke-virtual {p4, v0}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 82
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 83
    invoke-static {p4, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 84
    invoke-virtual {p4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p2

    .line 85
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaymentSdkSheetDsPage"

    invoke-virtual {p1, p3, p2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 86
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$a;

    if-eqz v0, :cond_1

    .line 87
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    new-instance p4, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {p4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 90
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v0

    .line 91
    invoke-virtual {p4, v0}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 92
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 93
    invoke-static {p4, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 94
    invoke-virtual {p4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p2

    .line 95
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaymentSdkSheetDsFinish"

    invoke-virtual {p1, p3, p2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 96
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$g;

    if-eqz v0, :cond_2

    .line 97
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    new-instance p4, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {p4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 100
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v0

    .line 101
    invoke-virtual {p4, v0}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 102
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 103
    invoke-static {p4, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 104
    invoke-virtual {p4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p2

    .line 105
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaymentSdkSheetSessionFail"

    invoke-virtual {p1, p3, p2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 106
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$d;

    const-string v4, "purchaseId"

    if-eqz v0, :cond_a

    .line 107
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 108
    check-cast p1, Lru/rustore/sdk/pay/internal/ad$d;

    .line 109
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/ad$d;->a:Ljava/lang/String;

    .line 110
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/ad$d;->b:Ljava/lang/String;

    .line 111
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p4, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "errorCode"

    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "errorDescription"

    invoke-static {v6, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 114
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v7

    .line 115
    invoke-virtual {v2, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 116
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 117
    invoke-static {v2, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 118
    invoke-virtual {p4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, v4, p2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    const-string p2, "error_code"

    invoke-virtual {v2, p2, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    const-string p2, "error_description"

    invoke-virtual {v2, p2, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p2

    .line 122
    iget-object p3, v0, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p4, "PaymentSdkSheetError"

    invoke-virtual {p3, p4, p2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 123
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ad$d;->b:Ljava/lang/String;

    .line 124
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 125
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 126
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 127
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 128
    instance-of p3, p2, Lru/rustore/sdk/pay/internal/j$a;

    const-string p4, "Error application payment. Description: "

    if-eqz p3, :cond_3

    .line 129
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 130
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 131
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 132
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 133
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 134
    invoke-static {p2, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    .line 135
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->c:Lru/rustore/sdk/pay/internal/n;

    new-instance p3, Lru/rustore/sdk/pay/internal/m$a;

    invoke-direct {p3, p1}, Lru/rustore/sdk/pay/internal/m$a;-><init>(Lru/rustore/sdk/pay/internal/ej;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    iput-object p3, p2, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    return-void

    .line 137
    :cond_3
    instance-of p3, p2, Lru/rustore/sdk/pay/internal/j$b;

    const-string v0, "Error product payment. Description: "

    const/4 v1, 0x0

    if-eqz p3, :cond_5

    .line 138
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 139
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 140
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 141
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 142
    instance-of p2, p2, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz p2, :cond_4

    .line 143
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 144
    invoke-static {v1, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    goto :goto_0

    .line 145
    :cond_4
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 146
    invoke-static {p3, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    .line 147
    :goto_0
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->c:Lru/rustore/sdk/pay/internal/n;

    new-instance p3, Lru/rustore/sdk/pay/internal/m$a;

    invoke-direct {p3, p1}, Lru/rustore/sdk/pay/internal/m$a;-><init>(Lru/rustore/sdk/pay/internal/ej;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    iput-object p3, p2, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    return-void

    .line 149
    :cond_5
    instance-of p3, p2, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz p3, :cond_8

    .line 150
    iget-object p3, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 151
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 152
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 153
    iget-object p3, p3, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 154
    instance-of v2, p2, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v2, :cond_6

    .line 155
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 156
    invoke-static {v1, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/v0;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$a$b;

    move-result-object p1

    goto :goto_1

    .line 157
    :cond_6
    instance-of p2, p2, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz p2, :cond_7

    .line 158
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 159
    invoke-static {p3, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    goto :goto_1

    .line 160
    :cond_7
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p4, "Error subscription update payment. Description: "

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 161
    invoke-static {p3, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    .line 162
    :goto_1
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->c:Lru/rustore/sdk/pay/internal/n;

    new-instance p3, Lru/rustore/sdk/pay/internal/m$a;

    invoke-direct {p3, p1}, Lru/rustore/sdk/pay/internal/m$a;-><init>(Lru/rustore/sdk/pay/internal/ej;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    iput-object p3, p2, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    return-void

    :cond_8
    if-nez p2, :cond_9

    .line 164
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 165
    const-string p2, "No active purchase found"

    const/4 p3, 0x2

    invoke-static {p2, v1, p3, v1, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    move-result-object p2

    .line 166
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {p1, p2}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 167
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "No active purchase"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    new-instance p1, Lׅ/zm;

    .line 168
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 169
    throw p1

    .line 170
    :cond_a
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$j;

    if-eqz v0, :cond_b

    .line 171
    iget-object p4, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 172
    check-cast p1, Lru/rustore/sdk/pay/internal/ad$j;

    .line 173
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ad$j;->a:Lru/rustore/sdk/pay/internal/wt;

    .line 174
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    .line 175
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 178
    iget-object v2, p4, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v2

    .line 179
    invoke-virtual {v0, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 180
    const-string v2, "source_error"

    invoke-virtual {v0, v2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    iget-object p1, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 182
    invoke-static {v0, v1, p1, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 183
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 184
    iget-object p2, p4, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaymentSdkSheetPayClientError"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 185
    :cond_b
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$h;

    if-eqz v0, :cond_c

    .line 186
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    new-instance p4, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {p4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 189
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v0

    .line 190
    invoke-virtual {p4, v0}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 191
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 192
    invoke-static {p4, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 193
    invoke-virtual {p4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p2

    .line 194
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaymentSdkSheetPaySendForm"

    invoke-virtual {p1, p3, p2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 195
    :cond_c
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$e;

    if-eqz v0, :cond_d

    .line 196
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    new-instance p4, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {p4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 199
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v0

    .line 200
    invoke-virtual {p4, v0}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 201
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 202
    invoke-static {p4, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 203
    invoke-virtual {p4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p2

    .line 204
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaymentSdkSheetPayRetry"

    invoke-virtual {p1, p3, p2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 205
    :cond_d
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/ad$f;

    const-string v5, "new_card"

    const-string v6, "method_type"

    if-eqz v0, :cond_10

    .line 206
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 207
    check-cast p1, Lru/rustore/sdk/pay/internal/ad$f;

    .line 208
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/ad$f;->a:Z

    .line 209
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p4, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x1

    if-ne p1, v2, :cond_e

    .line 211
    const-string p1, "1"

    goto :goto_2

    :cond_e
    if-nez p1, :cond_f

    .line 212
    const-string p1, "0"

    .line 213
    :goto_2
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 214
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v7

    .line 215
    invoke-virtual {v2, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 216
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 217
    invoke-static {v2, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 218
    invoke-virtual {p4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, v4, p2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    invoke-virtual {v2, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    const-string p2, "isSaveCardSelected"

    invoke-virtual {v2, p2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p1

    .line 222
    iget-object p2, v0, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaySheetSaveCardSelected"

    invoke-virtual {p2, p3, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    .line 223
    :cond_f
    new-instance p1, Lׅ/zm;

    .line 224
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 225
    throw p1

    .line 226
    :cond_10
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/ad$c;

    if-eqz p1, :cond_11

    .line 227
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->i:Lru/rustore/sdk/pay/internal/km;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p4, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 229
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 230
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/km;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v2

    .line 231
    invoke-virtual {v0, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 232
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 233
    invoke-static {v0, v1, p2, p3, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 234
    invoke-virtual {p4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, v4, p2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    invoke-virtual {v0, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object p2

    .line 237
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/km;->b:Lru/rustore/sdk/pay/internal/v;

    const-string p3, "PaySheetPaymentPay"

    invoke-virtual {p1, p3, p2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    :cond_11
    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 3

    const-string v0, "redirectUrl"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 6
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 9
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 11
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 12
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 13
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 14
    invoke-virtual {p0, p1, v0, v1, v2}, Lru/rustore/sdk/pay/internal/jm;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/j;Lru/rustore/sdk/pay/internal/v0;Lru/rustore/sdk/pay/internal/rd;)V

    return-void

    .line 15
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_1

    .line 16
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 17
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 18
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 19
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 20
    invoke-virtual {p0, p1, v0, v2, v1}, Lru/rustore/sdk/pay/internal/jm;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/j;Lru/rustore/sdk/pay/internal/v0;Lru/rustore/sdk/pay/internal/rd;)V

    return-void

    .line 21
    :cond_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_2

    .line 22
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 23
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 24
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 25
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 26
    invoke-virtual {p0, p1, v0, v2, v1}, Lru/rustore/sdk/pay/internal/jm;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/j;Lru/rustore/sdk/pay/internal/v0;Lru/rustore/sdk/pay/internal/rd;)V

    return-void

    :cond_2
    if-nez v0, :cond_3

    .line 27
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 28
    const-string v0, "No active purchase found"

    const/4 v1, 0x2

    invoke-static {v0, v2, v1, v2, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    move-result-object v0

    .line 29
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 30
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    const-string v0, "No active purchase found when proceeding with redirect url."

    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 31
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->k:Lru/rustore/sdk/pay/internal/r9;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 33
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/jm;->a(Ljava/lang/String;)V

    return-void

    .line 34
    :cond_3
    new-instance p1, Lׅ/zm;

    .line 35
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 36
    throw p1
.end method

.method public final b(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    .line 2
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/jm;->h:Lru/rustore/sdk/pay/internal/mm;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/mm;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p2, p1, v0}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void
.end method

.method public final c(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    const-string v1, "message"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lorg/json/JSONObject;

    .line 14
    .line 15
    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :try_start_0
    const-string p1, "type"

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v2, "billing"

    .line 25
    .line 26
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$i;->a:Lru/rustore/sdk/pay/internal/ad$i;

    .line 33
    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_0
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string v2, "3dsPage"

    .line 44
    .line 45
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$b;->a:Lru/rustore/sdk/pay/internal/ad$b;

    .line 52
    .line 53
    goto/16 :goto_1

    .line 54
    .line 55
    :cond_1
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const-string v2, "3dsFinish"

    .line 60
    .line 61
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$a;->a:Lru/rustore/sdk/pay/internal/ad$a;

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_2
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string v2, "session_fail"

    .line 76
    .line 77
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$g;->a:Lru/rustore/sdk/pay/internal/ad$g;

    .line 84
    .line 85
    goto/16 :goto_1

    .line 86
    .line 87
    :cond_3
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v2, "payError"

    .line 92
    .line 93
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    const-string v2, "action_params"

    .line 98
    .line 99
    if-eqz p1, :cond_4

    .line 100
    .line 101
    :try_start_1
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-instance v0, Lru/rustore/sdk/pay/internal/ad$d;

    .line 106
    .line 107
    const-string v1, "code"

    .line 108
    .line 109
    const-string v2, "error code is not present"

    .line 110
    .line 111
    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const-string v2, "descr"

    .line 116
    .line 117
    const-string v3, "error description is not present"

    .line 118
    .line 119
    invoke-virtual {p1, v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-direct {v0, v1, p1}, Lru/rustore/sdk/pay/internal/ad$d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    move-object p1, v0

    .line 127
    goto :goto_1

    .line 128
    :cond_4
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    const-string v3, "fireEvent"

    .line 133
    .line 134
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_5

    .line 139
    .line 140
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/cd;->a(Lorg/json/JSONObject;)Lru/rustore/sdk/pay/internal/ad;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    goto :goto_1

    .line 145
    :cond_5
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    const-string v3, "paySendForm"

    .line 150
    .line 151
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_6

    .line 156
    .line 157
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$h;->a:Lru/rustore/sdk/pay/internal/ad$h;

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_6
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    const-string v3, "payRetry"

    .line 165
    .line 166
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    if-eqz p1, :cond_7

    .line 171
    .line 172
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$e;->a:Lru/rustore/sdk/pay/internal/ad$e;

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_7
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    const-string v0, "addCard"

    .line 180
    .line 181
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-eqz p1, :cond_8

    .line 186
    .line 187
    new-instance p1, Lru/rustore/sdk/pay/internal/ad$f;

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    invoke-direct {p1, v0}, Lru/rustore/sdk/pay/internal/ad$f;-><init>(Z)V

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_8
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$i;->a:Lru/rustore/sdk/pay/internal/ad$i;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :goto_0
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    :goto_1
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    if-nez v0, :cond_9

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_9
    sget-object p1, Lru/rustore/sdk/pay/internal/ad$i;->a:Lru/rustore/sdk/pay/internal/ad$i;

    .line 212
    .line 213
    :goto_2
    check-cast p1, Lru/rustore/sdk/pay/internal/ad;

    .line 214
    .line 215
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 216
    .line 217
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 218
    .line 219
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 220
    .line 221
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 222
    .line 223
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 224
    .line 225
    if-eqz v1, :cond_b

    .line 226
    .line 227
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 228
    .line 229
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 230
    .line 231
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 232
    .line 233
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 234
    .line 235
    if-nez v0, :cond_a

    .line 236
    .line 237
    goto/16 :goto_3

    .line 238
    .line 239
    :cond_a
    sget-object v1, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 240
    .line 241
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 242
    .line 243
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 244
    .line 245
    invoke-virtual {p0, p1, v1, v2, v0}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/ad;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_3

    .line 249
    .line 250
    :cond_b
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 251
    .line 252
    if-eqz v1, :cond_e

    .line 253
    .line 254
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 255
    .line 256
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 257
    .line 258
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 259
    .line 260
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 261
    .line 262
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 263
    .line 264
    if-eqz v0, :cond_c

    .line 265
    .line 266
    goto :goto_3

    .line 267
    :cond_c
    if-nez v1, :cond_d

    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_d
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 271
    .line 272
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 277
    .line 278
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 279
    .line 280
    invoke-virtual {p0, p1, v0, v2, v1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/ad;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 281
    .line 282
    .line 283
    goto :goto_3

    .line 284
    :cond_e
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    .line 285
    .line 286
    if-eqz v1, :cond_13

    .line 287
    .line 288
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 289
    .line 290
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 291
    .line 292
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 293
    .line 294
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 295
    .line 296
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 297
    .line 298
    if-eqz v2, :cond_f

    .line 299
    .line 300
    goto :goto_3

    .line 301
    :cond_f
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 302
    .line 303
    if-eqz v0, :cond_11

    .line 304
    .line 305
    if-nez v1, :cond_10

    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_10
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 309
    .line 310
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 315
    .line 316
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 317
    .line 318
    invoke-virtual {p0, p1, v0, v2, v1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/ad;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 319
    .line 320
    .line 321
    goto :goto_3

    .line 322
    :cond_11
    if-nez v1, :cond_12

    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_12
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 326
    .line 327
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 332
    .line 333
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 334
    .line 335
    invoke-virtual {p0, p1, v0, v2, v1}, Lru/rustore/sdk/pay/internal/jm;->a(Lru/rustore/sdk/pay/internal/ad;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 336
    .line 337
    .line 338
    goto :goto_3

    .line 339
    :cond_13
    if-nez v0, :cond_14

    .line 340
    .line 341
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 342
    .line 343
    const-string v0, "No active purchase found"

    .line 344
    .line 345
    const/4 v1, 0x0

    .line 346
    const/4 v2, 0x2

    .line 347
    invoke-static {v0, v1, v2, v1, p1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 352
    .line 353
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    :goto_3
    return-void

    .line 357
    :cond_14
    new-instance p1, Lׅ/zm;

    .line 358
    .line 359
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 360
    .line 361
    .line 362
    throw p1
.end method
