.class public final Lru/rustore/sdk/pay/internal/ik;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/mk;

.field public final synthetic b:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/mk;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ik;->a:Lru/rustore/sdk/pay/internal/mk;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ik;->b:Lru/rustore/sdk/pay/model/PurchaseId;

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
    .locals 10

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "error"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ik;->a:Lru/rustore/sdk/pay/internal/mk;

    .line 9
    .line 10
    iget v1, v0, Lru/rustore/sdk/pay/internal/mk;->n:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    add-int/2addr v1, v2

    .line 14
    iput v1, v0, Lru/rustore/sdk/pay/internal/mk;->n:I

    .line 15
    .line 16
    instance-of v3, p1, Ljava/net/UnknownHostException;

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    instance-of v3, p1, Ljava/net/ConnectException;

    .line 21
    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    instance-of v3, p1, Ljava/net/SocketTimeoutException;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    :cond_0
    const/4 v3, 0x5

    .line 29
    if-ge v1, v3, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ik;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 32
    .line 33
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 34
    .line 35
    sget-object v3, Lru/rustore/sdk/pay/internal/kk;->a:Lru/rustore/sdk/pay/internal/kk;

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const/4 v8, 0x2

    .line 42
    const/4 v9, 0x0

    .line 43
    const-wide/16 v5, 0x1388

    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    invoke-static/range {v4 .. v9}, Lru/rustore/sdk/reactive/single/SingleDelayKt;->delay$default(Lru/rustore/sdk/reactive/single/Single;JLru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v3, Lru/rustore/sdk/pay/internal/lk;

    .line 51
    .line 52
    invoke-direct {v3, v0, p1}, Lru/rustore/sdk/pay/internal/lk;-><init>(Lru/rustore/sdk/pay/internal/mk;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 53
    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    invoke-static {v1, p1, v3, v2, p1}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mk;->m:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-nez p1, :cond_2

    .line 71
    .line 72
    const-string p1, "Error occurred during payment by mobile phone account"

    .line 73
    .line 74
    :cond_2
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/mk;->b(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p1
.end method
