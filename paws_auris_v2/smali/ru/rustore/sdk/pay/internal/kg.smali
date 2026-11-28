.class public final Lru/rustore/sdk/pay/internal/kg;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/kt;

.field public final b:Lru/rustore/sdk/pay/internal/n6;

.field public final c:Lru/rustore/sdk/pay/internal/sf;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/n6;Lru/rustore/sdk/pay/internal/sf;)V
    .locals 1

    .line 1
    const-string v0, "updateDiscountSelectionUseCase"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "discountSelectionParamsFactory"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "analytics"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/kg;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/kg;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/kg;->c:Lru/rustore/sdk/pay/internal/sf;

    .line 24
    .line 25
    return-void
.end method

.method public static a(Lru/rustore/sdk/pay/internal/v4;)Z
    .locals 1

    .line 92
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/v4$d;

    if-eqz v0, :cond_0

    check-cast p0, Lru/rustore/sdk/pay/internal/v4$d;

    .line 93
    iget-boolean p0, p0, Lru/rustore/sdk/pay/internal/v4$d;->b:Z

    return p0

    .line 94
    :cond_0
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/v4$b;

    if-eqz v0, :cond_1

    check-cast p0, Lru/rustore/sdk/pay/internal/v4$b;

    .line 95
    iget-boolean p0, p0, Lru/rustore/sdk/pay/internal/v4$b;->b:Z

    return p0

    .line 96
    :cond_1
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/v4$a;

    if-eqz v0, :cond_2

    const/4 p0, 0x1

    goto :goto_0

    :cond_2
    instance-of p0, p0, Lru/rustore/sdk/pay/internal/v4$c;

    :goto_0
    if-eqz p0, :cond_3

    const/4 p0, 0x0

    return p0

    :cond_3
    new-instance p0, Lׅ/zm;

    .line 97
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 98
    throw p0
.end method

.method public static b(Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;
    .locals 5

    .line 1
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/v4$d;

    .line 2
    .line 3
    const-string v1, "coupons"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/v4$d;

    .line 8
    .line 9
    iget-boolean v0, p0, Lru/rustore/sdk/pay/internal/v4$d;->a:Z

    .line 10
    .line 11
    xor-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    iget-boolean v2, p0, Lru/rustore/sdk/pay/internal/v4$d;->b:Z

    .line 14
    .line 15
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 16
    .line 17
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/v4$d;->d:Ljava/util/List;

    .line 18
    .line 19
    const-string v4, "selectedCoupon"

    .line 20
    .line 21
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lru/rustore/sdk/pay/internal/v4$d;

    .line 28
    .line 29
    invoke-direct {v1, v0, v2, v3, p0}, Lru/rustore/sdk/pay/internal/v4$d;-><init>(ZZLru/rustore/sdk/pay/internal/a5;Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_0
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/v4$b;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    check-cast p0, Lru/rustore/sdk/pay/internal/v4$b;

    .line 38
    .line 39
    iget-boolean v0, p0, Lru/rustore/sdk/pay/internal/v4$b;->a:Z

    .line 40
    .line 41
    xor-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    iget-boolean v2, p0, Lru/rustore/sdk/pay/internal/v4$b;->b:Z

    .line 44
    .line 45
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/v4$b;->c:Ljava/util/List;

    .line 46
    .line 47
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lru/rustore/sdk/pay/internal/v4$b;

    .line 51
    .line 52
    invoke-direct {v1, p0, v0, v2}, Lru/rustore/sdk/pay/internal/v4$b;-><init>(Ljava/util/List;ZZ)V

    .line 53
    .line 54
    .line 55
    return-object v1

    .line 56
    :cond_1
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/v4$c;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/v4$a;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_3
    new-instance p0, Lׅ/zm;

    .line 67
    .line 68
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 69
    .line 70
    .line 71
    throw p0
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/fh;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 17

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v3, p3

    move-object/from16 v7, p4

    const-string v2, "state"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "setState"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "emitDiscountError"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "addDisposable"

    invoke-static {v7, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/fh$a;

    sget-object v8, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    if-eqz v2, :cond_3

    .line 2
    move-object v2, v0

    check-cast v2, Lru/rustore/sdk/pay/internal/fh$a;

    .line 3
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 4
    instance-of v4, v0, Lru/rustore/sdk/pay/internal/v4$d;

    if-nez v4, :cond_0

    goto/16 :goto_2

    .line 5
    :cond_0
    check-cast v0, Lru/rustore/sdk/pay/internal/v4$d;

    .line 6
    iget-boolean v4, v0, Lru/rustore/sdk/pay/internal/v4$d;->b:Z

    if-nez v4, :cond_2

    .line 7
    iget-boolean v4, v2, Lru/rustore/sdk/pay/internal/fh$a;->e:Z

    if-eqz v4, :cond_1

    goto/16 :goto_0

    .line 8
    :cond_1
    new-instance v11, Lru/rustore/sdk/pay/internal/v4$c;

    .line 9
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/v4$d;->a:Z

    .line 10
    invoke-direct {v11, v0}, Lru/rustore/sdk/pay/internal/v4$c;-><init>(Z)V

    const/4 v14, 0x0

    const/16 v15, 0xfd

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object v9, v2

    invoke-static/range {v9 .. v15}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    move-result-object v0

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 12
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 13
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 14
    check-cast v5, Lru/rustore/sdk/pay/internal/v4$d;

    .line 15
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 16
    iget-object v6, v5, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 17
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 18
    sget-object v10, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 19
    iget-object v11, v5, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 20
    iget-object v12, v2, Lru/rustore/sdk/pay/internal/fh$a;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 21
    new-instance v0, Lru/rustore/sdk/pay/internal/hg;

    move-object v5, v4

    move-object/from16 v4, p0

    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/pay/internal/hg;-><init>(Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/pay/internal/fh$a;Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/pay/internal/kg;Lru/rustore/sdk/pay/model/InvoiceId;)V

    move-object v1, v4

    move-object v4, v5

    .line 22
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/kg;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9, v8, v12}, Lru/rustore/sdk/pay/internal/n6;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/m6;

    move-result-object v2

    .line 24
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/kg;->a:Lru/rustore/sdk/pay/internal/kt;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    sget-object v5, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v8, Lru/rustore/sdk/pay/internal/ht;

    invoke-direct {v8, v3, v2}, Lru/rustore/sdk/pay/internal/ht;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-virtual {v5, v8}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v5

    .line 26
    new-instance v8, Lru/rustore/sdk/pay/internal/jt;

    invoke-direct {v8, v3, v2}, Lru/rustore/sdk/pay/internal/jt;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-static {v5, v8}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v2

    .line 27
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v3

    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v8

    .line 28
    new-instance v9, Lru/rustore/sdk/pay/internal/cg;

    invoke-direct {v9, v0}, Lru/rustore/sdk/pay/internal/cg;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v0, Lru/rustore/sdk/pay/internal/dg;

    move-object v2, v6

    move-object v3, v10

    move-object v5, v11

    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/pay/internal/dg;-><init>(Lru/rustore/sdk/pay/internal/kg;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/b5;)V

    invoke-static {v8, v9, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object v0

    .line 29
    invoke-interface {v7, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 30
    :cond_2
    :goto_0
    sget-object v0, Lru/rustore/sdk/pay/internal/a6;->a:Lru/rustore/sdk/pay/internal/a6;

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 31
    :cond_3
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/fh$b;

    if-eqz v2, :cond_7

    .line 32
    move-object v2, v0

    check-cast v2, Lru/rustore/sdk/pay/internal/fh$b;

    .line 33
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 34
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/v4$d;

    if-nez v0, :cond_4

    goto/16 :goto_2

    .line 35
    :cond_4
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 36
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 37
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v5

    .line 38
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 39
    move-object v4, v0

    check-cast v4, Lru/rustore/sdk/pay/internal/v4$d;

    .line 40
    iget-boolean v4, v4, Lru/rustore/sdk/pay/internal/v4$d;->b:Z

    if-nez v4, :cond_6

    .line 41
    iget-boolean v4, v2, Lru/rustore/sdk/pay/internal/fh$b;->e:Z

    if-eqz v4, :cond_5

    goto/16 :goto_1

    .line 42
    :cond_5
    new-instance v11, Lru/rustore/sdk/pay/internal/v4$c;

    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/v4;->a()Z

    move-result v0

    invoke-direct {v11, v0}, Lru/rustore/sdk/pay/internal/v4$c;-><init>(Z)V

    const/4 v15, 0x0

    const/16 v16, 0xffd

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v9, v2

    invoke-static/range {v9 .. v16}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    move-result-object v0

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 44
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 45
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 46
    check-cast v6, Lru/rustore/sdk/pay/internal/v4$d;

    .line 47
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 48
    iget-object v9, v6, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 49
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 50
    iget-object v11, v6, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 51
    iget-object v12, v2, Lru/rustore/sdk/pay/internal/fh$b;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 52
    new-instance v0, Lru/rustore/sdk/pay/internal/ig;

    move-object v6, v4

    move-object/from16 v4, p0

    invoke-direct/range {v0 .. v6}, Lru/rustore/sdk/pay/internal/ig;-><init>(Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/pay/internal/fh$b;Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/pay/internal/kg;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;)V

    move-object v1, v4

    move-object v3, v5

    move-object v4, v6

    .line 53
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/kg;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 54
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10, v8, v12}, Lru/rustore/sdk/pay/internal/n6;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/m6;

    move-result-object v2

    .line 55
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/kg;->a:Lru/rustore/sdk/pay/internal/kt;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    sget-object v6, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v8, Lru/rustore/sdk/pay/internal/ht;

    invoke-direct {v8, v5, v2}, Lru/rustore/sdk/pay/internal/ht;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-virtual {v6, v8}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v6

    .line 57
    new-instance v8, Lru/rustore/sdk/pay/internal/jt;

    invoke-direct {v8, v5, v2}, Lru/rustore/sdk/pay/internal/jt;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-static {v6, v8}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v2

    .line 58
    sget-object v5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v5

    invoke-static {v2, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v6

    .line 59
    new-instance v8, Lru/rustore/sdk/pay/internal/cg;

    invoke-direct {v8, v0}, Lru/rustore/sdk/pay/internal/cg;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v0, Lru/rustore/sdk/pay/internal/dg;

    move-object v2, v9

    move-object v5, v11

    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/pay/internal/dg;-><init>(Lru/rustore/sdk/pay/internal/kg;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/b5;)V

    invoke-static {v6, v8, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object v0

    .line 60
    invoke-interface {v7, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 61
    :cond_6
    :goto_1
    sget-object v0, Lru/rustore/sdk/pay/internal/a6;->a:Lru/rustore/sdk/pay/internal/a6;

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 62
    :cond_7
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/fh$d;

    if-eqz v2, :cond_a

    .line 63
    move-object v2, v0

    check-cast v2, Lru/rustore/sdk/pay/internal/fh$d;

    .line 64
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 65
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/v4$d;

    if-nez v0, :cond_8

    goto/16 :goto_2

    .line 66
    :cond_8
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 67
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 68
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v5

    .line 69
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 70
    move-object v4, v0

    check-cast v4, Lru/rustore/sdk/pay/internal/v4$d;

    .line 71
    iget-boolean v4, v4, Lru/rustore/sdk/pay/internal/v4$d;->b:Z

    if-eqz v4, :cond_9

    .line 72
    sget-object v0, Lru/rustore/sdk/pay/internal/a6;->a:Lru/rustore/sdk/pay/internal/a6;

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 73
    :cond_9
    new-instance v11, Lru/rustore/sdk/pay/internal/v4$c;

    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/v4;->a()Z

    move-result v0

    invoke-direct {v11, v0}, Lru/rustore/sdk/pay/internal/v4$c;-><init>(Z)V

    const/4 v15, 0x0

    const/16 v16, 0xffd

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v9, v2

    invoke-static/range {v9 .. v16}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    move-result-object v0

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 75
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 76
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 77
    check-cast v6, Lru/rustore/sdk/pay/internal/v4$d;

    .line 78
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 79
    iget-object v9, v6, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 80
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 81
    iget-object v11, v6, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 82
    iget-object v12, v2, Lru/rustore/sdk/pay/internal/fh$d;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 83
    new-instance v0, Lru/rustore/sdk/pay/internal/jg;

    move-object v6, v4

    move-object/from16 v4, p0

    invoke-direct/range {v0 .. v6}, Lru/rustore/sdk/pay/internal/jg;-><init>(Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/pay/internal/fh$d;Lkotlin/jvm/functions/Function1;Lru/rustore/sdk/pay/internal/kg;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;)V

    move-object v1, v4

    move-object v3, v5

    move-object v4, v6

    .line 84
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/kg;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 85
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10, v8, v12}, Lru/rustore/sdk/pay/internal/n6;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/m6;

    move-result-object v2

    .line 86
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/kg;->a:Lru/rustore/sdk/pay/internal/kt;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    sget-object v6, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v8, Lru/rustore/sdk/pay/internal/ht;

    invoke-direct {v8, v5, v2}, Lru/rustore/sdk/pay/internal/ht;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-virtual {v6, v8}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v6

    .line 88
    new-instance v8, Lru/rustore/sdk/pay/internal/jt;

    invoke-direct {v8, v5, v2}, Lru/rustore/sdk/pay/internal/jt;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-static {v6, v8}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v2

    .line 89
    sget-object v5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v5

    invoke-static {v2, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v6

    .line 90
    new-instance v8, Lru/rustore/sdk/pay/internal/cg;

    invoke-direct {v8, v0}, Lru/rustore/sdk/pay/internal/cg;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v0, Lru/rustore/sdk/pay/internal/dg;

    move-object v2, v9

    move-object v5, v11

    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/pay/internal/dg;-><init>(Lru/rustore/sdk/pay/internal/kg;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/b5;)V

    invoke-static {v6, v8, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object v0

    .line 91
    invoke-interface {v7, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    :goto_2
    return-void
.end method
