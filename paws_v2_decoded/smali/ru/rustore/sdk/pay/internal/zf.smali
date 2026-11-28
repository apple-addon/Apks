.class public final Lru/rustore/sdk/pay/internal/zf;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/kt;

.field public final b:Lru/rustore/sdk/pay/internal/n6;

.field public final c:Lru/rustore/sdk/pay/internal/u3;

.field public final d:Lru/rustore/sdk/pay/internal/sf;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/n6;Lru/rustore/sdk/pay/internal/u3;Lru/rustore/sdk/pay/internal/sf;)V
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
    const-string v0, "bonusesStateMapper"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "analytics"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/zf;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 25
    .line 26
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/zf;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 27
    .line 28
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/zf;->c:Lru/rustore/sdk/pay/internal/u3;

    .line 29
    .line 30
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/zf;->d:Lru/rustore/sdk/pay/internal/sf;

    .line 31
    .line 32
    return-void
.end method

.method public static a(Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/t3;
    .locals 2

    .line 14
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$c$c;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    check-cast p0, Lru/rustore/sdk/pay/internal/t3$c$c;

    .line 15
    iget p0, p0, Lru/rustore/sdk/pay/internal/t3$c$c;->c:I

    .line 16
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$c;

    invoke-direct {v0, v1, v1, p0}, Lru/rustore/sdk/pay/internal/t3$c$c;-><init>(ZZI)V

    return-object v0

    .line 17
    :cond_0
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$c$d;

    if-eqz v0, :cond_1

    check-cast p0, Lru/rustore/sdk/pay/internal/t3$c$d;

    .line 18
    iget p0, p0, Lru/rustore/sdk/pay/internal/t3$c$d;->c:I

    .line 19
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$d;

    invoke-direct {v0, v1, v1, p0}, Lru/rustore/sdk/pay/internal/t3$c$d;-><init>(ZZI)V

    return-object v0

    .line 20
    :cond_1
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$c$e;

    if-eqz v0, :cond_2

    check-cast p0, Lru/rustore/sdk/pay/internal/t3$c$e;

    .line 21
    iget p0, p0, Lru/rustore/sdk/pay/internal/t3$c$e;->c:I

    .line 22
    new-instance v0, Lru/rustore/sdk/pay/internal/t3$c$e;

    invoke-direct {v0, v1, v1, p0}, Lru/rustore/sdk/pay/internal/t3$c$e;-><init>(ZZI)V

    return-object v0

    .line 23
    :cond_2
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$c$b;

    if-eqz v0, :cond_3

    const/4 v0, 0x1

    goto :goto_0

    .line 24
    :cond_3
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$c$f;

    :goto_0
    if-eqz v0, :cond_4

    const/4 v0, 0x1

    goto :goto_1

    .line 25
    :cond_4
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$c$a;

    :goto_1
    if-eqz v0, :cond_5

    const/4 v0, 0x1

    goto :goto_2

    .line 26
    :cond_5
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$d;

    :goto_2
    if-eqz v0, :cond_6

    const/4 v0, 0x1

    goto :goto_3

    .line 27
    :cond_6
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/t3$a;

    :goto_3
    if-eqz v0, :cond_7

    goto :goto_4

    .line 28
    :cond_7
    instance-of v1, p0, Lru/rustore/sdk/pay/internal/t3$b;

    :goto_4
    if-eqz v1, :cond_8

    return-object p0

    .line 29
    :cond_8
    new-instance p0, Lׅ/zm;

    .line 30
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 31
    throw p0
.end method

.method public static a(Lru/rustore/sdk/pay/internal/fh;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/jh;)V
    .locals 8

    .line 1
    instance-of v0, p0, Lru/rustore/sdk/pay/internal/fh$a;

    if-eqz v0, :cond_0

    move-object v1, p0

    check-cast v1, Lru/rustore/sdk/pay/internal/fh$a;

    const/4 v6, 0x0

    const/16 v7, 0xfb

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    move-object v4, p1

    invoke-static/range {v1 .. v7}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object v3, p1

    .line 2
    instance-of p1, p0, Lru/rustore/sdk/pay/internal/fh$b;

    if-eqz p1, :cond_1

    move-object v0, p0

    check-cast v0, Lru/rustore/sdk/pay/internal/fh$b;

    const/4 v6, 0x0

    const/16 v7, 0xffb

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v7}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    move-result-object p1

    goto :goto_0

    .line 3
    :cond_1
    instance-of p1, p0, Lru/rustore/sdk/pay/internal/fh$d;

    if-eqz p1, :cond_2

    move-object v0, p0

    check-cast v0, Lru/rustore/sdk/pay/internal/fh$d;

    const/4 v6, 0x0

    const/16 v7, 0xffb

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v7}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    move-result-object p1

    goto :goto_0

    .line 4
    :cond_2
    instance-of p1, p0, Lru/rustore/sdk/pay/internal/fh$c;

    if-eqz p1, :cond_3

    move-object p1, p0

    .line 5
    :goto_0
    invoke-virtual {p2, p1}, Lru/rustore/sdk/pay/internal/hh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    sget-object p1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    sget-object v0, Lru/rustore/sdk/pay/internal/wf;->a:Lru/rustore/sdk/pay/internal/wf;

    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v1

    const/4 v5, 0x2

    const/4 v6, 0x0

    const-wide/16 v2, 0x3e8

    const/4 v4, 0x0

    .line 7
    invoke-static/range {v1 .. v6}, Lru/rustore/sdk/reactive/single/SingleDelayKt;->delay$default(Lru/rustore/sdk/reactive/single/Single;JLru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 8
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v0

    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 9
    new-instance v0, Lru/rustore/sdk/pay/internal/xf;

    invoke-direct {v0, p2, p0}, Lru/rustore/sdk/pay/internal/xf;-><init>(Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/fh;)V

    new-instance v1, Lru/rustore/sdk/pay/internal/yf;

    invoke-direct {v1, p2, p0}, Lru/rustore/sdk/pay/internal/yf;-><init>(Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/fh;)V

    invoke-static {p1, v0, v1}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p0

    .line 10
    invoke-virtual {p3, p0}, Lru/rustore/sdk/pay/internal/jh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 11
    :cond_3
    new-instance p0, Lׅ/zm;

    .line 12
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 13
    throw p0
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/internal/s3;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/fh;ZLru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/ih;Lru/rustore/sdk/pay/internal/jh;)V
    .locals 9

    .line 32
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/zf;->b:Lru/rustore/sdk/pay/internal/n6;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    const-string v0, "purchaseId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "targetBonusesSelectionState"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentCouponState"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    new-instance v0, Lru/rustore/sdk/pay/internal/m6;

    .line 35
    instance-of v1, p5, Lru/rustore/sdk/pay/internal/v4$d;

    if-eqz v1, :cond_0

    check-cast p5, Lru/rustore/sdk/pay/internal/v4$d;

    .line 36
    iget-object p5, p5, Lru/rustore/sdk/pay/internal/v4$d;->c:Lru/rustore/sdk/pay/internal/a5;

    .line 37
    iget-object p5, p5, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 38
    invoke-static {p5}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p5

    goto :goto_1

    .line 39
    :cond_0
    instance-of v1, p5, Lru/rustore/sdk/pay/internal/v4$b;

    if-eqz v1, :cond_1

    sget-object p5, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    goto :goto_1

    .line 40
    :cond_1
    instance-of v1, p5, Lru/rustore/sdk/pay/internal/v4$a;

    if-eqz v1, :cond_2

    const/4 p5, 0x1

    goto :goto_0

    :cond_2
    instance-of p5, p5, Lru/rustore/sdk/pay/internal/v4$c;

    :goto_0
    if-eqz p5, :cond_3

    const/4 p5, 0x0

    .line 41
    :goto_1
    invoke-direct {v0, p1, p5, p4}, Lru/rustore/sdk/pay/internal/m6;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/s3;)V

    .line 42
    iget-object p4, p0, Lru/rustore/sdk/pay/internal/zf;->a:Lru/rustore/sdk/pay/internal/kt;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    sget-object p5, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v1, Lru/rustore/sdk/pay/internal/ht;

    invoke-direct {v1, p4, v0}, Lru/rustore/sdk/pay/internal/ht;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-virtual {p5, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p5

    .line 44
    new-instance v1, Lru/rustore/sdk/pay/internal/jt;

    invoke-direct {v1, p4, v0}, Lru/rustore/sdk/pay/internal/jt;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    invoke-static {p5, v1}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p4

    .line 45
    sget-object p5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {p5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object p5

    invoke-static {p4, p5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p4

    .line 46
    new-instance v0, Lru/rustore/sdk/pay/internal/uf;

    move-object v3, p0

    move-object v7, p1

    move-object v6, p2

    move-object v5, p3

    move-object v2, p6

    move/from16 v4, p7

    move-object/from16 v1, p8

    move-object/from16 v8, p9

    invoke-direct/range {v0 .. v8}, Lru/rustore/sdk/pay/internal/uf;-><init>(Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/fh;Lru/rustore/sdk/pay/internal/zf;ZLru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/ih;)V

    sget-object p1, Lru/rustore/sdk/pay/internal/vf;->a:Lru/rustore/sdk/pay/internal/vf;

    invoke-static {p4, v0, p1}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    move-object/from16 p2, p10

    .line 47
    invoke-virtual {p2, p1}, Lru/rustore/sdk/pay/internal/jh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 48
    :cond_3
    new-instance p1, Lׅ/zm;

    .line 49
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 50
    throw p1
.end method
