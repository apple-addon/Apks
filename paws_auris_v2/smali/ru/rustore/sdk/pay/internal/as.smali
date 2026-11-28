.class public final Lru/rustore/sdk/pay/internal/as;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/bs;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/bs;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/as;->a:Lru/rustore/sdk/pay/internal/bs;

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
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/as;->a:Lru/rustore/sdk/pay/internal/bs;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/bs;->a:Lru/rustore/sdk/pay/internal/xr;

    .line 11
    .line 12
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/xr;->a:Lru/rustore/sdk/pay/internal/an;

    .line 13
    .line 14
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lׅ/qh;->dismissAllowingStateLoss()V

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p1
.end method
