.class public final Lru/rustore/sdk/pay/internal/hp$k;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/hp;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/hp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/hp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$k;->a:Lru/rustore/sdk/pay/internal/hp;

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
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/v;

    .line 2
    .line 3
    sget-object v1, Lru/rustore/sdk/analytics/AnalyticsEventProvider;->INSTANCE:Lru/rustore/sdk/analytics/AnalyticsEventProvider;

    .line 4
    .line 5
    new-instance v2, Lru/rustore/sdk/pay/internal/ln;

    .line 6
    .line 7
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/hp$k;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 8
    .line 9
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/internal/ln;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/hp$k;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 15
    .line 16
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->K3:Lkotlin/Lazy;

    .line 17
    .line 18
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lru/rustore/sdk/metrics/MetricsClient;

    .line 23
    .line 24
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/hp$k;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 25
    .line 26
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->a:Landroid/content/Context;

    .line 27
    .line 28
    invoke-direct {v0, v1, v2, v3, v4}, Lru/rustore/sdk/pay/internal/v;-><init>(Lru/rustore/sdk/analytics/AnalyticsEventProvider;Lru/rustore/sdk/pay/internal/ln;Lru/rustore/sdk/metrics/MetricsClient;Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method
