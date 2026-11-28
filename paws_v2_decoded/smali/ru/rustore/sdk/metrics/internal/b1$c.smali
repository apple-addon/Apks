.class public final Lru/rustore/sdk/metrics/internal/b1$c;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/metrics/internal/b1;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/metrics/internal/b1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/b1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/b1$c;->a:Lru/rustore/sdk/metrics/internal/b1;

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
    .locals 8

    .line 1
    new-instance v0, Lru/rustore/sdk/metrics/MetricsClient;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/b1$c;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/metrics/internal/b1;->k:Lkotlin/Lazy;

    .line 6
    .line 7
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    move-object v3, v1

    .line 12
    check-cast v3, Lru/rustore/sdk/metrics/internal/x0;

    .line 13
    .line 14
    new-instance v4, Lru/rustore/sdk/metrics/internal/c;

    .line 15
    .line 16
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/b1$c;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 17
    .line 18
    iget-object v1, v1, Lru/rustore/sdk/metrics/internal/b1;->d:Lru/rustore/sdk/metrics/internal/r0;

    .line 19
    .line 20
    invoke-direct {v4, v1}, Lru/rustore/sdk/metrics/internal/c;-><init>(Lru/rustore/sdk/metrics/internal/r0;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/b1$c;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 24
    .line 25
    iget-object v6, v1, Lru/rustore/sdk/metrics/internal/b1;->a:Lru/rustore/sdk/metrics/internal/d1;

    .line 26
    .line 27
    iget-object v5, v1, Lru/rustore/sdk/metrics/internal/b1;->l:Lru/rustore/sdk/metrics/internal/y0;

    .line 28
    .line 29
    iget-object v7, v1, Lru/rustore/sdk/metrics/internal/b1;->b:Lru/rustore/sdk/metrics/internal/b1$b;

    .line 30
    .line 31
    new-instance v2, Lru/rustore/sdk/metrics/internal/q;

    .line 32
    .line 33
    invoke-direct/range {v2 .. v7}, Lru/rustore/sdk/metrics/internal/q;-><init>(Lru/rustore/sdk/metrics/internal/x0;Lru/rustore/sdk/metrics/internal/c;Lru/rustore/sdk/metrics/internal/y0;Lru/rustore/sdk/metrics/internal/d1;Lru/rustore/sdk/metrics/internal/b1$b;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {v0, v2}, Lru/rustore/sdk/metrics/MetricsClient;-><init>(Lru/rustore/sdk/metrics/internal/q;)V

    .line 37
    .line 38
    .line 39
    return-object v0
.end method
