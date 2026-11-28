.class public final Lru/rustore/sdk/pay/internal/wp;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/kp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wp;->a:Lru/rustore/sdk/pay/internal/kp;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wp;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 2
    .line 3
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/kp;->b:Lru/rustore/sdk/pay/internal/xm;

    .line 4
    .line 5
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/xm;->b:Lru/rustore/sdk/user/profile/UserProfileProvider;

    .line 6
    .line 7
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/xm;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v2, v1}, Lru/rustore/sdk/user/profile/UserProfileProvider;->getUserProfile(Ljava/lang/String;)Lru/rustore/sdk/reactive/single/Single;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lru/rustore/sdk/pay/internal/vm;->a:Lru/rustore/sdk/pay/internal/vm;

    .line 18
    .line 19
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lru/rustore/sdk/pay/internal/wm;->a:Lru/rustore/sdk/pay/internal/wm;

    .line 24
    .line 25
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lru/rustore/sdk/pay/internal/pp;

    .line 30
    .line 31
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/pp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v2, Lru/rustore/sdk/pay/internal/qp;

    .line 39
    .line 40
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/qp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
