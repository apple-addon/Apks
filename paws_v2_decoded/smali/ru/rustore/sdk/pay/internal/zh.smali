.class public final Lru/rustore/sdk/pay/internal/zh;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gh;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/zh;->a:Lru/rustore/sdk/pay/internal/gh;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/qb;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/zh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/qb;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p1
.end method
