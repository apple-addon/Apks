.class public final Lru/rustore/sdk/pay/UserInteractor;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/pay/internal/st;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/st;)V
    .locals 1

    .line 1
    const-string v0, "controller"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/UserInteractor;->В:Lru/rustore/sdk/pay/internal/st;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getUserAuthorizationStatus()Lru/rustore/sdk/core/tasks/Task;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/UserInteractor;->В:Lru/rustore/sdk/pay/internal/st;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/st;->a:Lru/rustore/sdk/pay/internal/rt;

    .line 4
    .line 5
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v2, Lru/rustore/sdk/pay/internal/sp;

    .line 11
    .line 12
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/sp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lru/rustore/sdk/pay/internal/kp;->a(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lru/rustore/sdk/pay/internal/pt;

    .line 20
    .line 21
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rt;->b:Lru/rustore/sdk/pay/internal/ot;

    .line 22
    .line 23
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/pt;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Lru/rustore/sdk/pay/internal/qt;->a:Lru/rustore/sdk/pay/internal/qt;

    .line 31
    .line 32
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
