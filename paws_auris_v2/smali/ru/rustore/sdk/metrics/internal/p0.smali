.class public final Lru/rustore/sdk/metrics/internal/p0;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/x;)V
    .locals 1

    .line 1
    const-string v0, "metricsEventSerializer"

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
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/metrics/internal/h0;)Lru/rustore/sdk/metrics/internal/n0;
    .locals 3

    .line 1
    const-string v0, "model"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/metrics/internal/n0;

    .line 7
    .line 8
    iget-object v1, p1, Lru/rustore/sdk/metrics/internal/h0;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/metrics/internal/h0;->b:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 11
    .line 12
    invoke-static {p1}, Lru/rustore/sdk/metrics/internal/x;->a(Lru/rustore/sdk/metrics/MetricsEvent;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 17
    .line 18
    invoke-virtual {p1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {v0, v1, p1}, Lru/rustore/sdk/metrics/internal/n0;-><init>(Ljava/lang/String;[B)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method
