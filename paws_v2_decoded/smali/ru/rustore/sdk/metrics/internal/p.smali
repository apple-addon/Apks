.class public final Lru/rustore/sdk/metrics/internal/p;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/metrics/internal/q;

.field public final synthetic b:Lru/rustore/sdk/metrics/MetricsEvent;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/q;Lru/rustore/sdk/metrics/MetricsEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/p;->a:Lru/rustore/sdk/metrics/internal/q;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/metrics/internal/p;->b:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/p;->a:Lru/rustore/sdk/metrics/internal/q;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/q;->e:Lru/rustore/sdk/metrics/internal/h;

    .line 4
    .line 5
    new-instance v1, Lru/rustore/sdk/metrics/internal/o;

    .line 6
    .line 7
    iget-object v2, p0, Lru/rustore/sdk/metrics/internal/p;->b:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 8
    .line 9
    invoke-direct {v1, v2}, Lru/rustore/sdk/metrics/internal/o;-><init>(Lru/rustore/sdk/metrics/MetricsEvent;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Lru/rustore/sdk/metrics/internal/h;->a(Lkotlin/jvm/functions/Function0;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/p;->a:Lru/rustore/sdk/metrics/internal/q;

    .line 16
    .line 17
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/q;->b:Lru/rustore/sdk/metrics/internal/c;

    .line 18
    .line 19
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/p;->b:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 20
    .line 21
    const-string v2, "metricsEvent"

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/c;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object v2, v0, Lru/rustore/sdk/metrics/internal/r0;->b:Lru/rustore/sdk/metrics/internal/o0;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Lru/rustore/sdk/metrics/internal/o0;->a(Lru/rustore/sdk/metrics/MetricsEvent;)Lru/rustore/sdk/metrics/internal/n0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/r0;->a:Lru/rustore/sdk/metrics/internal/m0;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lru/rustore/sdk/metrics/internal/m0;->a(Lru/rustore/sdk/metrics/internal/n0;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/p;->a:Lru/rustore/sdk/metrics/internal/q;

    .line 43
    .line 44
    iget-boolean v1, v0, Lru/rustore/sdk/metrics/internal/q;->f:Z

    .line 45
    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 49
    .line 50
    new-instance v2, Lru/rustore/sdk/metrics/internal/j;

    .line 51
    .line 52
    invoke-direct {v2, v0}, Lru/rustore/sdk/metrics/internal/j;-><init>(Lru/rustore/sdk/metrics/internal/q;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 60
    .line 61
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v2, Lru/rustore/sdk/metrics/internal/l;

    .line 70
    .line 71
    invoke-direct {v2, v0}, Lru/rustore/sdk/metrics/internal/l;-><init>(Lru/rustore/sdk/metrics/internal/q;)V

    .line 72
    .line 73
    .line 74
    new-instance v3, Lru/rustore/sdk/metrics/internal/n;

    .line 75
    .line 76
    invoke-direct {v3, v0}, Lru/rustore/sdk/metrics/internal/n;-><init>(Lru/rustore/sdk/metrics/internal/q;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 80
    .line 81
    .line 82
    iget-object v1, v0, Lru/rustore/sdk/metrics/internal/q;->c:Lru/rustore/sdk/metrics/internal/y0;

    .line 83
    .line 84
    invoke-virtual {v1}, Lru/rustore/sdk/metrics/internal/y0;->a()V

    .line 85
    .line 86
    .line 87
    const/4 v1, 0x1

    .line 88
    iput-boolean v1, v0, Lru/rustore/sdk/metrics/internal/q;->f:Z

    .line 89
    .line 90
    :cond_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 91
    .line 92
    return-object v0
.end method
