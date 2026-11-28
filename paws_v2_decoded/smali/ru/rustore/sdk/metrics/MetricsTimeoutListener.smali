.class public final Lru/rustore/sdk/metrics/MetricsTimeoutListener;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lru/rustore/sdk/metrics/MetricsTimeoutListener;

.field public static В:Lkotlin/jvm/functions/Function2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/metrics/MetricsTimeoutListener;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/metrics/MetricsTimeoutListener;->INSTANCE:Lru/rustore/sdk/metrics/MetricsTimeoutListener;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onHandleTimeout$sdk_public_metrics_release(II)V
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/metrics/MetricsTimeoutListener;->В:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final setTimeoutListener(Lkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lru/rustore/sdk/metrics/MetricsTimeoutListener;->В:Lkotlin/jvm/functions/Function2;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    sput-object p1, Lru/rustore/sdk/metrics/MetricsTimeoutListener;->В:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    return-void
.end method
