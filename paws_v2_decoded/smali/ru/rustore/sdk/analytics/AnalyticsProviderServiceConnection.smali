.class public final Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final A:Lkotlin/jvm/functions/Function0;

.field public final B:Ljava/lang/String;

.field public final А:Ljava/util/Map;

.field public final В:Ljava/lang/String;

.field public final х:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "applicationId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "eventData"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onSuccess"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "onError"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->В:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->B:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->А:Ljava/util/Map;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->A:Lkotlin/jvm/functions/Function0;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->х:Lkotlin/jvm/functions/Function1;

    .line 38
    .line 39
    return-void
.end method

.method public static final synthetic access$getOnError$p(Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->х:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOnSuccess$p(Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->A:Lkotlin/jvm/functions/Function0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    .line 1
    :try_start_0
    sget p1, Lׅ/m4;->A:I

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-string p1, "ru.vk.store.provider.analytics.AnalyticsProvider"

    .line 8
    .line 9
    invoke-interface {p2, p1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    instance-of v0, p1, Lru/vk/store/provider/analytics/AnalyticsProvider;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast p1, Lru/vk/store/provider/analytics/AnalyticsProvider;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    new-instance p1, Lׅ/l4;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p2, p1, Lׅ/l4;->A:Landroid/os/IBinder;

    .line 28
    .line 29
    :goto_0
    new-instance p2, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection$onServiceConnected$callback$1;

    .line 30
    .line 31
    invoke-direct {p2, p0}, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection$onServiceConnected$callback$1;-><init>(Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->В:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v1, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->B:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v2, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->А:Ljava/util/Map;

    .line 39
    .line 40
    invoke-static {v2}, Lru/rustore/sdk/analytics/MappingExtKt;->toBundle(Ljava/util/Map;)Landroid/os/Bundle;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast p1, Lׅ/l4;

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1, v2, p2}, Lׅ/l4;->О(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection$onServiceConnected$callback$1;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :catch_0
    move-exception p1

    .line 51
    new-instance p2, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-nez p1, :cond_2

    .line 58
    .line 59
    const-string p1, ""

    .line 60
    .line 61
    :cond_2
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->х:Lkotlin/jvm/functions/Function1;

    .line 65
    .line 66
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 2
    .line 3
    const-string v0, "onServiceDisconnected"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/analytics/AnalyticsProviderServiceConnection;->х:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method
