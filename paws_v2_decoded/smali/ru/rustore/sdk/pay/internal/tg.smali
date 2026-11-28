.class public final Lru/rustore/sdk/pay/internal/tg;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/lg;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/lg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/tg;->a:Lru/rustore/sdk/pay/internal/lg;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/tg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lg;->a:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/gh;

    .line 10
    .line 11
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/gh;->b()V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 15
    .line 16
    return-object v0
.end method
