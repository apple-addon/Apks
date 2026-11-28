.class public final Lru/rustore/sdk/pay/internal/gs;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lkotlin/Lazy;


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
    new-instance v0, Lru/rustore/sdk/pay/internal/gs$a;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/gs$a;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/gs;->a:Lkotlin/Lazy;

    .line 19
    .line 20
    return-void
.end method
