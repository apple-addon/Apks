.class public final Lru/rustore/sdk/pay/internal/b9;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/kp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kp;)V
    .locals 1

    .line 1
    const-string v0, "sessionManager"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/b9;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/model/Url;
    .locals 5

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/b9;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lru/rustore/sdk/pay/internal/jp;

    .line 12
    .line 13
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/jp$c;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Lru/rustore/sdk/pay/internal/jp$c;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v0, v2

    .line 22
    :goto_0
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/b9;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 23
    .line 24
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/kp;->e:Lru/rustore/sdk/pay/internal/b4;

    .line 25
    .line 26
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/b4;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    .line 28
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/kp;->d:Lru/rustore/sdk/pay/internal/v3;

    .line 32
    .line 33
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/v3;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    .line 35
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 39
    .line 40
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 41
    .line 42
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kp;->g:Lru/rustore/sdk/pay/internal/lf;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    new-instance v3, Lru/rustore/sdk/pay/internal/kf;

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/internal/kf;-><init>(Z)V

    .line 54
    .line 55
    .line 56
    iput-object v3, v1, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jp$c;->f:Lru/rustore/sdk/pay/model/Url;

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_1
    return-object v2
.end method
