.class public final Lru/rustore/sdk/pay/internal/an$b;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/o60;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/A;

.field public final synthetic b:Ljava/lang/ref/WeakReference;

.field public final synthetic c:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/A;Ljava/lang/ref/WeakReference;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/an$b;->a:Landroidx/fragment/app/A;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/an$b;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/an$b;->c:Lru/rustore/sdk/pay/model/PurchaseId;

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
    .locals 5

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/an$b;->a:Landroidx/fragment/app/A;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/an$b;->b:Ljava/lang/ref/WeakReference;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/an$b;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 19
    .line 20
    const-string v2, "purchaseId"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lru/rustore/sdk/pay/internal/t6;

    .line 26
    .line 27
    invoke-direct {v3}, Lru/rustore/sdk/pay/internal/t6;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v4, Lkotlin/Pair;

    .line 31
    .line 32
    invoke-direct {v4, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    new-array v1, v1, [Lkotlin/Pair;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    aput-object v4, v1, v2

    .line 40
    .line 41
    invoke-static {v1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v3, v1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lru/rustore/sdk/pay/internal/kn;

    .line 49
    .line 50
    invoke-direct {v1, v0, v3}, Lru/rustore/sdk/pay/internal/kn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/t6;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v3, v1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method
