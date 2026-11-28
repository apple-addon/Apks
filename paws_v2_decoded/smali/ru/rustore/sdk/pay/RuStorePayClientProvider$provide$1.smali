.class final Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/RuStorePayClientProvider;->provide(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)Lru/rustore/sdk/pay/RuStorePayClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic B:Lru/rustore/sdk/pay/internal/cp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/cp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$1;->B:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/pay/RuStorePayClientProvider$provide$1;->B:Lru/rustore/sdk/pay/internal/cp;

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->J3:Lkotlin/Lazy;

    .line 4
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/go;

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 7
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/go;->b:Lru/rustore/sdk/pay/internal/g7;

    .line 8
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/g7;->a:Lru/rustore/sdk/pay/internal/ho;

    .line 9
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/ho;->a()Lru/rustore/sdk/pay/internal/co;

    move-result-object v2

    .line 10
    new-instance v3, Lkotlin/Pair;

    const-string v4, "sdkName"

    const-string v5, "ru.rustore.sdk:pay"

    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/co;->a:Ljava/lang/String;

    .line 12
    new-instance v4, Lkotlin/Pair;

    const-string v5, "sdkType"

    invoke-direct {v4, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    new-instance v2, Lkotlin/Pair;

    const-string v5, "sdkVersion"

    const-string v6, "11.1.0"

    invoke-direct {v2, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x3

    .line 14
    new-array v5, v5, [Lkotlin/Pair;

    const/4 v6, 0x0

    aput-object v3, v5, v6

    const/4 v3, 0x1

    aput-object v4, v5, v3

    const/4 v4, 0x2

    aput-object v2, v5, v4

    .line 15
    invoke-static {v5}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 17
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/go;->a:Lru/rustore/sdk/pay/internal/q0;

    .line 18
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/q0;->a:Lru/rustore/sdk/pay/internal/p0;

    .line 19
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/p0;->b:Lkotlin/Lazy;

    .line 20
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v4

    :goto_0
    if-eqz v2, :cond_1

    .line 21
    const-string v5, "appVersion"

    invoke-virtual {v1, v5, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 22
    :cond_1
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/go;->d:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const-string v5, "package_name"

    invoke-virtual {v1, v5, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v1

    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/go;->c:Lru/rustore/sdk/metrics/MetricsClient;

    .line 25
    new-instance v2, Lru/rustore/sdk/metrics/MetricsEvent;

    const-string v5, "sdkInfo"

    invoke-direct {v2, v5, v1}, Lru/rustore/sdk/metrics/MetricsEvent;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 26
    invoke-virtual {v0, v2}, Lru/rustore/sdk/metrics/MetricsClient;->send(Lru/rustore/sdk/metrics/MetricsEvent;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 27
    sget-object v1, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v1

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 28
    new-instance v1, Lru/rustore/sdk/pay/internal/eo;

    .line 29
    invoke-direct {v1, v3}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 30
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 31
    sget-object v1, Lru/rustore/sdk/pay/internal/fo;->a:Lru/rustore/sdk/pay/internal/fo;

    invoke-static {v0, v4, v1, v3, v4}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    return-void
.end method
