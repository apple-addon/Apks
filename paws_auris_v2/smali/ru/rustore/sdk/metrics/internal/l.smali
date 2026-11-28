.class public final Lru/rustore/sdk/metrics/internal/l;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/metrics/internal/q;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/l;->a:Lru/rustore/sdk/metrics/internal/q;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lru/rustore/sdk/metrics/internal/l;->a:Lru/rustore/sdk/metrics/internal/q;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/metrics/internal/q;->e:Lru/rustore/sdk/metrics/internal/h;

    .line 11
    .line 12
    sget-object v0, Lru/rustore/sdk/metrics/internal/k;->a:Lru/rustore/sdk/metrics/internal/k;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lru/rustore/sdk/metrics/internal/h;->a(Lkotlin/jvm/functions/Function0;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p1
.end method
