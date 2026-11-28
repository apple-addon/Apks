.class public final Lru/rustore/sdk/pay/internal/nd;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/od;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/od;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/nd;->a:Lru/rustore/sdk/pay/internal/od;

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
    .locals 2

    .line 1
    check-cast p1, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v0, "<name for destructuring parameter 0>"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lru/rustore/sdk/pay/internal/ym$b;

    .line 19
    .line 20
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/nd;->a:Lru/rustore/sdk/pay/internal/od;

    .line 21
    .line 22
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/od;->b:Lru/rustore/sdk/pay/internal/y9;

    .line 23
    .line 24
    invoke-virtual {v1, v0, p1}, Lru/rustore/sdk/pay/internal/y9;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/ym;)Lru/rustore/sdk/reactive/single/Single;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
