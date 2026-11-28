.class public final Lru/rustore/sdk/pay/internal/cp$e;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/cp;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/cp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/cp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/cp$e;->a:Lru/rustore/sdk/pay/internal/cp;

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
    .locals 6

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/RuStorePayClient;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/pay/internal/dp;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/cp$e;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/dp;-><init>(Lru/rustore/sdk/pay/internal/cp;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Lru/rustore/sdk/pay/internal/ep;

    .line 15
    .line 16
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/cp$e;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 17
    .line 18
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/internal/ep;-><init>(Lru/rustore/sdk/pay/internal/cp;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v2}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Lru/rustore/sdk/pay/internal/fp;

    .line 26
    .line 27
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/cp$e;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 28
    .line 29
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/internal/fp;-><init>(Lru/rustore/sdk/pay/internal/cp;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v3}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    new-instance v4, Lru/rustore/sdk/pay/internal/gp;

    .line 37
    .line 38
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/cp$e;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 39
    .line 40
    invoke-direct {v4, v5}, Lru/rustore/sdk/pay/internal/gp;-><init>(Lru/rustore/sdk/pay/internal/cp;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v4}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-direct {v0, v1, v2, v3, v4}, Lru/rustore/sdk/pay/RuStorePayClient;-><init>(Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method
