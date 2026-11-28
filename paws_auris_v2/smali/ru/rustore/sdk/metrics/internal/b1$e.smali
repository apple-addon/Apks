.class public final Lru/rustore/sdk/metrics/internal/b1$e;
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

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/b1;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/b1$e;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/metrics/internal/b1$e;->b:Landroid/content/Context;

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
    .locals 5

    .line 1
    new-instance v0, Lru/rustore/sdk/metrics/internal/v0;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/metrics/internal/f1;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/metrics/internal/b1$e;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 6
    .line 7
    iget-object v2, v2, Lru/rustore/sdk/metrics/internal/b1;->c:Lru/rustore/sdk/metrics/internal/c1;

    .line 8
    .line 9
    new-instance v3, Lru/rustore/sdk/metrics/internal/g1;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1, v2, v3}, Lru/rustore/sdk/metrics/internal/f1;-><init>(Lru/rustore/sdk/metrics/internal/c1;Lru/rustore/sdk/metrics/internal/g1;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lru/rustore/sdk/metrics/internal/g0;

    .line 18
    .line 19
    iget-object v3, p0, Lru/rustore/sdk/metrics/internal/b1$e;->b:Landroid/content/Context;

    .line 20
    .line 21
    invoke-direct {v2, v3}, Lru/rustore/sdk/metrics/internal/g0;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    iget-object v3, p0, Lru/rustore/sdk/metrics/internal/b1$e;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 25
    .line 26
    iget-object v3, v3, Lru/rustore/sdk/metrics/internal/b1;->f:Lkotlin/Lazy;

    .line 27
    .line 28
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lru/rustore/sdk/metrics/internal/s0;

    .line 33
    .line 34
    iget-object v4, p0, Lru/rustore/sdk/metrics/internal/b1$e;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 35
    .line 36
    iget-object v4, v4, Lru/rustore/sdk/metrics/internal/b1;->g:Lru/rustore/sdk/metrics/internal/i1;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2, v3, v4}, Lru/rustore/sdk/metrics/internal/v0;-><init>(Lru/rustore/sdk/metrics/internal/f1;Lru/rustore/sdk/metrics/internal/g0;Lru/rustore/sdk/metrics/internal/s0;Lru/rustore/sdk/metrics/internal/i1;)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method
