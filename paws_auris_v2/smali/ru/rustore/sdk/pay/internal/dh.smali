.class public final Lru/rustore/sdk/pay/internal/dh;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/ok;

.field public final b:Lru/rustore/sdk/pay/internal/hk;

.field public final c:Lru/rustore/sdk/pay/internal/gt;

.field public final d:Lru/rustore/sdk/pay/internal/mt;

.field public final e:Lru/rustore/sdk/pay/internal/zp;

.field public final f:Lru/rustore/sdk/pay/internal/n7;

.field public final g:Lru/rustore/sdk/pay/internal/eh;

.field public final h:Lru/rustore/sdk/pay/internal/sf;

.field public final i:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ok;Lru/rustore/sdk/pay/internal/hk;Lru/rustore/sdk/pay/internal/gt;Lru/rustore/sdk/pay/internal/mt;Lru/rustore/sdk/pay/internal/zp;Lru/rustore/sdk/pay/internal/n7;Lru/rustore/sdk/pay/internal/eh;Lru/rustore/sdk/pay/internal/sf;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "purchaseWithNewCardUseCase"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseWithMobilePhoneUseCase"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "updateApplicationPurchaseTypeUseCase"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "updateProductPurchaseTypeUseCase"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "setPaymentTypeUseCase"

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
    const-string v0, "router"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "analytics"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "logger"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->a:Lru/rustore/sdk/pay/internal/ok;

    .line 50
    .line 51
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/dh;->b:Lru/rustore/sdk/pay/internal/hk;

    .line 52
    .line 53
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/dh;->c:Lru/rustore/sdk/pay/internal/gt;

    .line 54
    .line 55
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/dh;->d:Lru/rustore/sdk/pay/internal/mt;

    .line 56
    .line 57
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/dh;->e:Lru/rustore/sdk/pay/internal/zp;

    .line 58
    .line 59
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/dh;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 60
    .line 61
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 62
    .line 63
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/dh;->h:Lru/rustore/sdk/pay/internal/sf;

    .line 64
    .line 65
    iput-object p9, p0, Lru/rustore/sdk/pay/internal/dh;->i:Lru/rustore/sdk/pay/internal/r9;

    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 13

    .line 38
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dh;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 39
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 41
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 42
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    move-object v5, v2

    goto :goto_0

    :cond_0
    move-object v5, v1

    :goto_0
    if-eqz v0, :cond_1

    .line 43
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v7, v2

    goto :goto_1

    :cond_1
    move-object v7, v1

    :goto_1
    if-eqz v0, :cond_2

    .line 44
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    move-object v4, v2

    goto :goto_2

    :cond_2
    move-object v4, v1

    :goto_2
    if-eqz v0, :cond_3

    .line 45
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    goto :goto_3

    :cond_3
    move-object v2, v1

    .line 46
    :goto_3
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/wi$a;

    if-eqz v3, :cond_4

    check-cast v2, Lru/rustore/sdk/pay/internal/wi$a;

    goto :goto_4

    :cond_4
    move-object v2, v1

    :goto_4
    if-eqz v2, :cond_5

    .line 47
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/wi$a;->e:Lru/rustore/sdk/pay/model/Quantity;

    move-object v8, v2

    goto :goto_5

    :cond_5
    move-object v8, v1

    :goto_5
    if-eqz v0, :cond_6

    .line 48
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    move-object v6, v2

    goto :goto_6

    :cond_6
    move-object v6, v1

    :goto_6
    if-eqz v0, :cond_7

    .line 49
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    move-object v9, v2

    goto :goto_7

    :cond_7
    move-object v9, v1

    :goto_7
    if-eqz v0, :cond_8

    .line 50
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    move-object v11, v2

    goto :goto_8

    :cond_8
    move-object v11, v1

    :goto_8
    if-eqz v0, :cond_9

    .line 51
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 52
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :cond_9
    move-object v10, v1

    .line 53
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$b;

    move-object v12, p1

    invoke-direct/range {v3 .. v12}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 54
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 v0, 0x0

    .line 56
    invoke-virtual {p1, v3, v0}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/b5;Lru/rustore/sdk/pay/internal/gh$b;Lru/rustore/sdk/pay/internal/gh$d;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dh;->h:Lru/rustore/sdk/pay/internal/sf;

    .line 2
    invoke-static {p3}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v1

    move-object v3, p1

    move-object v2, p2

    move-object v4, p4

    move-object v5, p5

    .line 3
    invoke-virtual/range {v0 .. v5}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/b5;)V

    .line 4
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$c;

    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p6}, Lru/rustore/sdk/pay/internal/gh$b;->invoke()Ljava/lang/Object;

    .line 6
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->a:Lru/rustore/sdk/pay/internal/ok;

    invoke-virtual {p1, v3, v2}, Lru/rustore/sdk/pay/internal/ok;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 7
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object p2

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 8
    new-instance p2, Lru/rustore/sdk/pay/internal/bh;

    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/bh;-><init>(Lru/rustore/sdk/pay/internal/dh;)V

    new-instance p4, Lru/rustore/sdk/pay/internal/ch;

    invoke-direct {p4, p0, p3, v2, v3}, Lru/rustore/sdk/pay/internal/ch;-><init>(Lru/rustore/sdk/pay/internal/dh;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    invoke-static {p1, p2, p4}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    .line 9
    invoke-virtual {p7, p1}, Lru/rustore/sdk/pay/internal/gh$d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 10
    :cond_0
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$e;

    const-string p2, "bindingId"

    if-eqz p1, :cond_1

    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    move-object p4, v4

    check-cast p4, Lru/rustore/sdk/pay/internal/qb$e;

    .line 11
    iget-object p3, p4, Lru/rustore/sdk/pay/internal/qb$e;->a:Ljava/lang/String;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {p1, p3}, Lru/rustore/sdk/pay/internal/an;->b(Ljava/lang/String;)V

    return-void

    .line 15
    :cond_1
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$g;

    if-eqz p1, :cond_2

    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {p1, v3}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 17
    :cond_2
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz p1, :cond_3

    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    move-object p4, v4

    check-cast p4, Lru/rustore/sdk/pay/internal/qb$h;

    .line 18
    iget-object p3, p4, Lru/rustore/sdk/pay/internal/qb$h;->a:Ljava/lang/String;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {p1, p3, v3}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 22
    :cond_3
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$f;

    if-eqz p1, :cond_4

    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {p1, v3}, Lru/rustore/sdk/pay/internal/an;->d(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 24
    :cond_4
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$b;

    if-eqz p1, :cond_5

    .line 25
    invoke-virtual {p6}, Lru/rustore/sdk/pay/internal/gh$b;->invoke()Ljava/lang/Object;

    .line 26
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->b:Lru/rustore/sdk/pay/internal/hk;

    invoke-virtual {p1, v3, v2}, Lru/rustore/sdk/pay/internal/hk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 27
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object p2

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 28
    new-instance p2, Lru/rustore/sdk/pay/internal/zg;

    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/zg;-><init>(Lru/rustore/sdk/pay/internal/dh;)V

    new-instance p4, Lru/rustore/sdk/pay/internal/ah;

    invoke-direct {p4, p0, p3, v2, v3}, Lru/rustore/sdk/pay/internal/ah;-><init>(Lru/rustore/sdk/pay/internal/dh;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    invoke-static {p1, p2, p4}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    .line 29
    invoke-virtual {p7, p1}, Lru/rustore/sdk/pay/internal/gh$d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 30
    :cond_5
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$a;

    if-eqz p1, :cond_6

    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {p1, v3}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 32
    :cond_6
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$d;

    if-eqz p1, :cond_7

    const/4 p1, 0x1

    goto :goto_0

    .line 33
    :cond_7
    instance-of p1, v4, Lru/rustore/sdk/pay/internal/qb$i;

    :goto_0
    if-eqz p1, :cond_8

    .line 34
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Unsupported payment method: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 p3, 0x0

    const/4 p4, 0x2

    invoke-direct {p1, p2, p3, p4, p3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 35
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/dh;->i:Lru/rustore/sdk/pay/internal/r9;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {p2, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 37
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/dh;->a(Ljava/lang/Throwable;)V

    :cond_8
    return-void
.end method
