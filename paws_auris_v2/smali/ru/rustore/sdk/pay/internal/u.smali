.class public final Lru/rustore/sdk/pay/internal/u;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/v;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/util/Map;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/v;Ljava/lang/String;Ljava/util/Map;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/u;->a:Lru/rustore/sdk/pay/internal/v;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/u;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/u;->c:Ljava/util/Map;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/u;->a:Lru/rustore/sdk/pay/internal/v;

    .line 2
    .line 3
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v;->a:Lru/rustore/sdk/analytics/AnalyticsEventProvider;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v;->d:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/u;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/u;->c:Ljava/util/Map;

    .line 10
    .line 11
    invoke-virtual {v1, v0, v2, v3}, Lru/rustore/sdk/analytics/AnalyticsEventProvider;->postAnalyticsEvent(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 15
    .line 16
    return-object v0
.end method
