.class public final Lru/rustore/sdk/pay/internal/fn;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/o60;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/A;

.field public final synthetic b:Ljava/lang/ref/WeakReference;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/ej;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/A;Ljava/lang/ref/WeakReference;Lru/rustore/sdk/pay/internal/ej;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fn;->a:Landroidx/fragment/app/A;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/fn;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/fn;->c:Lru/rustore/sdk/pay/internal/ej;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final bridge synthetic onBackStackChangeCancelled()V
    .locals 0

    .line 1
    return-void
.end method

.method public final bridge synthetic onBackStackChangeCommitted(Landroidx/fragment/app/B;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final bridge synthetic onBackStackChangeProgressed(Lׅ/ac;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final bridge synthetic onBackStackChangeStarted(Landroidx/fragment/app/B;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onBackStackChanged()V
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fn;->a:Landroidx/fragment/app/A;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fn;->b:Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lru/rustore/sdk/pay/internal/an;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fn;->c:Lru/rustore/sdk/pay/internal/ej;

    .line 19
    .line 20
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fn;->a:Landroidx/fragment/app/A;

    .line 21
    .line 22
    const-string v2, "result"

    .line 23
    .line 24
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Lru/rustore/sdk/pay/internal/hj;

    .line 28
    .line 29
    invoke-direct {v2}, Lru/rustore/sdk/pay/internal/hj;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v3, Lkotlin/Pair;

    .line 33
    .line 34
    const-string v4, "purchaseResult"

    .line 35
    .line 36
    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    new-array v4, v0, [Lkotlin/Pair;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    aput-object v3, v4, v5

    .line 44
    .line 45
    invoke-static {v4}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    new-instance v3, Lׅ/bc;

    .line 56
    .line 57
    invoke-direct {v3, v1}, Lׅ/bc;-><init>(Landroidx/fragment/app/A;)V

    .line 58
    .line 59
    .line 60
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_pay_container:I

    .line 61
    .line 62
    const-string v4, "hj"

    .line 63
    .line 64
    invoke-virtual {v3, v1, v2, v4}, Lׅ/c70;->A(ILandroidx/fragment/app/B;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, v0, v0}, Lׅ/bc;->X(ZZ)I

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method
