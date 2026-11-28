.class public final Lru/rustore/sdk/metrics/MetricsClient;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/metrics/MetricsClient$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lru/rustore/sdk/metrics/MetricsClient$Companion;


# instance fields
.field public final В:Lru/rustore/sdk/metrics/internal/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/metrics/MetricsClient$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/metrics/MetricsClient;->Companion:Lru/rustore/sdk/metrics/MetricsClient$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/metrics/internal/q;)V
    .locals 1

    .line 1
    const-string v0, "metricsClientController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/metrics/MetricsClient;->В:Lru/rustore/sdk/metrics/internal/q;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final send(Lru/rustore/sdk/metrics/MetricsEvent;)Lru/rustore/sdk/reactive/single/Single;
    .locals 3

    .line 1
    const-string v0, "metricsEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/metrics/MetricsClient;->В:Lru/rustore/sdk/metrics/internal/q;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 12
    .line 13
    new-instance v2, Lru/rustore/sdk/metrics/internal/p;

    .line 14
    .line 15
    invoke-direct {v2, v0, p1}, Lru/rustore/sdk/metrics/internal/p;-><init>(Lru/rustore/sdk/metrics/internal/q;Lru/rustore/sdk/metrics/MetricsEvent;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/q;->d:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
