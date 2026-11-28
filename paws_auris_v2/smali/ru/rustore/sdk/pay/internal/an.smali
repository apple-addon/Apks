.class public final Lru/rustore/sdk/pay/internal/an;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Lru/rustore/sdk/pay/internal/g8;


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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/an;->a:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/an;Lׅ/c70;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    sget p0, Lru/rustore/sdk/pay/R$anim;->sdk_pay_anim_fade_in:I

    .line 3
    sget v0, Lru/rustore/sdk/pay/R$anim;->sdk_pay_anim_fade_out:I

    .line 4
    iput p0, p1, Lׅ/c70;->B:I

    .line 5
    iput v0, p1, Lׅ/c70;->А:I

    .line 6
    iput v0, p1, Lׅ/c70;->A:I

    .line 7
    iput v0, p1, Lׅ/c70;->х:I

    return-void
.end method


# virtual methods
.method public final a()Landroidx/fragment/app/A;
    .locals 1

    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/fragment/app/B;->getChildFragmentManager()Landroidx/fragment/app/A;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V
    .locals 2

    .line 32
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/an;->a()Landroidx/fragment/app/A;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 33
    new-instance v1, Lׅ/bc;

    invoke-direct {v1, v0}, Lׅ/bc;-><init>(Landroidx/fragment/app/A;)V

    .line 34
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    .line 36
    iget-boolean p2, v1, Lׅ/c70;->x:Z

    if-eqz p2, :cond_0

    const/4 p2, 0x1

    .line 37
    iput-boolean p2, v1, Lׅ/c70;->X:Z

    .line 38
    iput-object p1, v1, Lׅ/c70;->y:Ljava/lang/String;

    .line 39
    invoke-virtual {v1, p2, p2}, Lׅ/bc;->X(ZZ)I

    return-void

    .line 40
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This FragmentTransaction is not allowed to be added to the back stack."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 2

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const/high16 p1, 0x10000000

    .line 42
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 43
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/an;->a:Landroid/content/Context;

    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 44
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    return-void
.end method

.method public final a(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 4

    const-string v0, "bindingId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "purchaseId"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    new-instance v2, Lru/rustore/sdk/pay/internal/gl;

    invoke-direct {v2}, Lru/rustore/sdk/pay/internal/gl;-><init>()V

    .line 28
    new-instance v3, Lru/rustore/sdk/pay/internal/l3;

    invoke-direct {v3, p1}, Lru/rustore/sdk/pay/internal/l3;-><init>(Ljava/lang/String;)V

    .line 29
    new-instance p1, Lkotlin/Pair;

    invoke-direct {p1, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p2, 0x2

    .line 30
    new-array p2, p2, [Lkotlin/Pair;

    const/4 v1, 0x0

    aput-object p1, p2, v1

    const/4 p1, 0x1

    aput-object v0, p2, p1

    invoke-static {p2}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v2, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 31
    new-instance p1, Lru/rustore/sdk/pay/internal/an$h;

    invoke-direct {p1, p0, v2}, Lru/rustore/sdk/pay/internal/an$h;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/gl;)V

    invoke-virtual {p0, v2, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/ej;Z)V
    .locals 4

    const-string v0, "purchaseResult"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/an;->a()Landroidx/fragment/app/A;

    move-result-object v1

    if-eqz v1, :cond_1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz p2, :cond_0

    .line 15
    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 16
    new-instance v0, Lru/rustore/sdk/pay/internal/fn;

    invoke-direct {v0, v1, p2, p1}, Lru/rustore/sdk/pay/internal/fn;-><init>(Landroidx/fragment/app/A;Ljava/lang/ref/WeakReference;Lru/rustore/sdk/pay/internal/ej;)V

    .line 17
    iget-object p1, v1, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    new-instance p1, Lׅ/q60;

    const/4 p2, -0x1

    invoke-direct {p1, v1, p2, v3}, Lׅ/q60;-><init>(Landroidx/fragment/app/A;II)V

    invoke-virtual {v1, p1, v2}, Landroidx/fragment/app/A;->С(Lׅ/p60;Z)V

    return-void

    .line 19
    :cond_0
    new-instance p2, Lru/rustore/sdk/pay/internal/hj;

    invoke-direct {p2}, Lru/rustore/sdk/pay/internal/hj;-><init>()V

    .line 20
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    new-array p1, v3, [Lkotlin/Pair;

    aput-object v1, p1, v2

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 22
    new-instance p1, Lru/rustore/sdk/pay/internal/gn;

    invoke-direct {p1, p0, p2}, Lru/rustore/sdk/pay/internal/gn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/hj;)V

    invoke-virtual {p0, p2, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    :cond_1
    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 3

    const-string v0, "purchaseId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    new-instance v1, Lru/rustore/sdk/pay/internal/l2;

    invoke-direct {v1}, Lru/rustore/sdk/pay/internal/l2;-><init>()V

    .line 24
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 25
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v0, 0x0

    aput-object v2, p1, v0

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 26
    new-instance p1, Lru/rustore/sdk/pay/internal/an$a;

    invoke-direct {p1, p0, v1}, Lru/rustore/sdk/pay/internal/an$a;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/l2;)V

    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/Url;)V
    .locals 3

    const-string v0, "redirectUrl"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    new-instance v0, Lru/rustore/sdk/pay/internal/fk;

    invoke-direct {v0}, Lru/rustore/sdk/pay/internal/fk;-><init>()V

    .line 10
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object p1

    .line 11
    new-instance v1, Lkotlin/Pair;

    const-string v2, "paymentUrl"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v2, 0x0

    aput-object v1, p1, v2

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 13
    new-instance p1, Lru/rustore/sdk/pay/internal/an$d;

    invoke-direct {p1, p0, v0}, Lru/rustore/sdk/pay/internal/an$d;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/fk;)V

    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 3

    const-string v0, "bindingId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/qk;

    invoke-direct {v0}, Lru/rustore/sdk/pay/internal/qk;-><init>()V

    .line 7
    new-instance v1, Lkotlin/Pair;

    const-string v2, "bindingIdKey"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 8
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v2, 0x0

    aput-object v1, p1, v2

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 9
    new-instance p1, Lru/rustore/sdk/pay/internal/an$f;

    invoke-direct {p1, p0, v0}, Lru/rustore/sdk/pay/internal/an$f;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/qk;)V

    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final b(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 6

    const-string v0, "purchaseId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/an;->a()Landroidx/fragment/app/A;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 11
    iget-object v2, v1, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    iget-object v3, v1, Landroidx/fragment/app/A;->x:Lׅ/bc;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    add-int/2addr v2, v3

    if-nez v2, :cond_1

    .line 12
    new-instance v1, Lru/rustore/sdk/pay/internal/t6;

    invoke-direct {v1}, Lru/rustore/sdk/pay/internal/t6;-><init>()V

    .line 13
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    new-array p1, v5, [Lkotlin/Pair;

    aput-object v2, p1, v4

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 15
    new-instance p1, Lru/rustore/sdk/pay/internal/kn;

    invoke-direct {p1, p0, v1}, Lru/rustore/sdk/pay/internal/kn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/t6;)V

    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 16
    :cond_1
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 17
    new-instance v2, Lru/rustore/sdk/pay/internal/an$b;

    invoke-direct {v2, v1, v0, p1}, Lru/rustore/sdk/pay/internal/an$b;-><init>(Landroidx/fragment/app/A;Ljava/lang/ref/WeakReference;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 18
    iget-object p1, v1, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    new-instance p1, Lׅ/q60;

    const/4 v0, -0x1

    invoke-direct {p1, v1, v0, v5}, Lׅ/q60;-><init>(Landroidx/fragment/app/A;II)V

    invoke-virtual {v1, p1, v4}, Landroidx/fragment/app/A;->С(Lׅ/p60;Z)V

    :cond_2
    return-void
.end method

.method public final b(Lru/rustore/sdk/pay/model/Url;)V
    .locals 3

    const-string v0, "redirectUrl"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/nk;

    invoke-direct {v0}, Lru/rustore/sdk/pay/internal/nk;-><init>()V

    .line 2
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object p1

    .line 3
    new-instance v1, Lkotlin/Pair;

    const-string v2, "paymentUrl"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 4
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v2, 0x0

    aput-object v1, p1, v2

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 5
    new-instance p1, Lru/rustore/sdk/pay/internal/an$e;

    invoke-direct {p1, p0, v0}, Lru/rustore/sdk/pay/internal/an$e;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/nk;)V

    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final c(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 3

    const-string v0, "purchaseId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Lru/rustore/sdk/pay/internal/wj;

    invoke-direct {v1}, Lru/rustore/sdk/pay/internal/wj;-><init>()V

    .line 2
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 3
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v0, 0x0

    aput-object v2, p1, v0

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 4
    new-instance p1, Lru/rustore/sdk/pay/internal/an$c;

    invoke-direct {p1, p0, v1}, Lru/rustore/sdk/pay/internal/an$c;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/wj;)V

    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final c(Lru/rustore/sdk/pay/model/Url;)V
    .locals 3

    const-string v0, "authUrl"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v1, Lru/rustore/sdk/pay/internal/cu;

    invoke-direct {v1}, Lru/rustore/sdk/pay/internal/cu;-><init>()V

    .line 6
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 7
    new-array p1, p1, [Lkotlin/Pair;

    const/4 v0, 0x0

    aput-object v2, p1, v0

    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 8
    new-instance p1, Lru/rustore/sdk/pay/internal/an$i;

    invoke-direct {p1, p0, v1}, Lru/rustore/sdk/pay/internal/an$i;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/cu;)V

    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final d(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 3

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lru/rustore/sdk/pay/internal/xk;

    .line 7
    .line 8
    invoke-direct {v1}, Lru/rustore/sdk/pay/internal/xk;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lkotlin/Pair;

    .line 12
    .line 13
    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    new-array p1, p1, [Lkotlin/Pair;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    aput-object v2, p1, v0

    .line 21
    .line 22
    invoke-static {p1}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v1, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Lru/rustore/sdk/pay/internal/an$g;

    .line 30
    .line 31
    invoke-direct {p1, p0, v1}, Lru/rustore/sdk/pay/internal/an$g;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/xk;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1, p1}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
