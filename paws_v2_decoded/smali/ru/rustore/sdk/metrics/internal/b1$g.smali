.class public final Lru/rustore/sdk/metrics/internal/b1$g;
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
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/b1$g;->a:Lru/rustore/sdk/metrics/internal/b1;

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
    .locals 4

    .line 1
    new-instance v0, Lru/rustore/sdk/metrics/internal/x0;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/b1$g;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 4
    .line 5
    iget-object v2, v1, Lru/rustore/sdk/metrics/internal/b1;->d:Lru/rustore/sdk/metrics/internal/r0;

    .line 6
    .line 7
    iget-object v1, v1, Lru/rustore/sdk/metrics/internal/b1;->i:Lkotlin/Lazy;

    .line 8
    .line 9
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lru/rustore/sdk/metrics/internal/w0;

    .line 14
    .line 15
    iget-object v3, p0, Lru/rustore/sdk/metrics/internal/b1$g;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 16
    .line 17
    iget-object v3, v3, Lru/rustore/sdk/metrics/internal/b1;->j:Lkotlin/Lazy;

    .line 18
    .line 19
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lru/rustore/sdk/metrics/internal/e;

    .line 24
    .line 25
    invoke-direct {v0, v2, v1, v3}, Lru/rustore/sdk/metrics/internal/x0;-><init>(Lru/rustore/sdk/metrics/internal/r0;Lru/rustore/sdk/metrics/internal/w0;Lru/rustore/sdk/metrics/internal/e;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method
