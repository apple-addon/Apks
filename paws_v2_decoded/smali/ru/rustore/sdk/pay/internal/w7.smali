.class public final Lru/rustore/sdk/pay/internal/w7;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/on;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/on;)V
    .locals 1

    .line 1
    const-string v0, "repository"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/w7;->a:Lru/rustore/sdk/pay/internal/on;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/internal/nn;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/w7;->a:Lru/rustore/sdk/pay/internal/on;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/pay/internal/nn;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/on;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 6
    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 8
    .line 9
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lru/rustore/sdk/pay/internal/jp;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/jp;->c()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/nn;-><init>(Z)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method
