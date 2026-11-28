.class public final Lru/rustore/sdk/pay/internal/hu;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/iu;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/iu;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hu;->a:Lru/rustore/sdk/pay/internal/iu;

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
    .locals 3

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hu;->a:Lru/rustore/sdk/pay/internal/iu;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/iu;->g:Lru/rustore/sdk/pay/internal/bu;

    .line 11
    .line 12
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/bu;->b:Lru/rustore/sdk/pay/internal/v;

    .line 13
    .line 14
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/bu;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 20
    .line 21
    invoke-virtual {p1}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v1, p1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 26
    .line 27
    .line 28
    const-string p1, "rustore_payment"

    .line 29
    .line 30
    const-string v2, "3"

    .line 31
    .line 32
    invoke-virtual {v1, p1, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v1, "payAuthSuccess"

    .line 40
    .line 41
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hu;->a:Lru/rustore/sdk/pay/internal/iu;

    .line 45
    .line 46
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/iu;->d:Lru/rustore/sdk/pay/internal/eu;

    .line 47
    .line 48
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eu;->a:Lru/rustore/sdk/pay/internal/an;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    new-instance v0, Lru/rustore/sdk/pay/internal/lg;

    .line 54
    .line 55
    invoke-direct {v0}, Lru/rustore/sdk/pay/internal/lg;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance v1, Lru/rustore/sdk/pay/internal/dn;

    .line 59
    .line 60
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/dn;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p1
.end method
