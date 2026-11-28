.class public final Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService$a;->a:Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService;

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
    .locals 2

    .line 1
    sget-object v0, Lru/rustore/sdk/metrics/internal/a1;->o:Lru/rustore/sdk/metrics/internal/a1$a;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService$a;->a:Lru/rustore/sdk/metrics/internal/presentation/SendMetricsEventJobService;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lru/rustore/sdk/metrics/internal/a1$a;->a(Landroid/content/Context;)Lru/rustore/sdk/metrics/internal/a1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
