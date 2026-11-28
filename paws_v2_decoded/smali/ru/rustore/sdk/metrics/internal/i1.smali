.class public final Lru/rustore/sdk/metrics/internal/i1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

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
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/i1;->a:Landroid/content/Context;

    .line 10
    .line 11
    new-instance p1, Lru/rustore/sdk/metrics/internal/i1$a;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Lru/rustore/sdk/metrics/internal/i1$a;-><init>(Lru/rustore/sdk/metrics/internal/i1;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/i1;->b:Lkotlin/Lazy;

    .line 21
    .line 22
    return-void
.end method
