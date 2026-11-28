.class public final Lru/rustore/sdk/pay/RuStorePayClientProvider;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic provide$default(Lru/rustore/sdk/pay/RuStorePayClientProvider;Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;ILjava/lang/Object;)Lru/rustore/sdk/pay/RuStorePayClient;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lru/rustore/sdk/pay/RuStorePayClientProvider;->provide(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)Lru/rustore/sdk/pay/RuStorePayClient;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final provide(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)Lru/rustore/sdk/pay/RuStorePayClient;
    .locals 3

    .line 1
    const-string v0, "applicationContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-class v0, Lru/rustore/sdk/pay/internal/cp$a;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lru/rustore/sdk/pay/internal/cp;

    .line 15
    .line 16
    invoke-direct {v1, p1, p2, p3}, Lru/rustore/sdk/pay/internal/cp;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    monitor-exit v0

    .line 22
    sget-object p1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 23
    .line 24
    new-instance p2, Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$1;

    .line 25
    .line 26
    invoke-direct {p2, v1}, Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$1;-><init>(Lru/rustore/sdk/pay/internal/cp;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 34
    .line 35
    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object p2, Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$2;->INSTANCE:Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$2;

    .line 44
    .line 45
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    sget-object p2, Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$3;->INSTANCE:Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$3;

    .line 50
    .line 51
    const/4 p3, 0x1

    .line 52
    invoke-static {p1, v2, p2, p3, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 53
    .line 54
    .line 55
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/cp;->t4:Lkotlin/Lazy;

    .line 56
    .line 57
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lru/rustore/sdk/pay/RuStorePayClient;

    .line 62
    .line 63
    return-object p1

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    :try_start_1
    const-string p1, "SDK Pay already initialized. If you want manual initialization, add tools:node=\"remove\" to RuStorePayContentProvider <provider> tag in your AndroidManifest.xml. "

    .line 67
    .line 68
    new-instance p2, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientAlreadyExist;

    .line 69
    .line 70
    const/4 p3, 0x2

    .line 71
    invoke-direct {p2, p1, v2, p3, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientAlreadyExist;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 72
    .line 73
    .line 74
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    :goto_0
    monitor-exit v0

    .line 76
    throw p1
.end method
