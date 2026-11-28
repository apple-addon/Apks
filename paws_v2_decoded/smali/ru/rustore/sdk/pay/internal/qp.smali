.class public final Lru/rustore/sdk/pay/internal/qp;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/kp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qp;->a:Lru/rustore/sdk/pay/internal/kp;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/jp;

    .line 2
    .line 3
    const-string v0, "session"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qp;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qp;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 21
    .line 22
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->g:Lru/rustore/sdk/pay/internal/lf;

    .line 23
    .line 24
    new-instance v1, Lru/rustore/sdk/pay/internal/kf;

    .line 25
    .line 26
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/jp;->a()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/kf;-><init>(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 37
    .line 38
    return-object p1
.end method
