.class public final Lru/rustore/sdk/pay/internal/i1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h1;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/n9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/n9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/i1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/i1;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/i1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h1;->b:Lru/rustore/sdk/pay/internal/kp;

    .line 4
    .line 5
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/kp;->e:Lru/rustore/sdk/pay/internal/b4;

    .line 6
    .line 7
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/b4;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/kp;->d:Lru/rustore/sdk/pay/internal/v3;

    .line 14
    .line 15
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v3;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 21
    .line 22
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->g:Lru/rustore/sdk/pay/internal/lf;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance v1, Lru/rustore/sdk/pay/internal/kf;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/kf;-><init>(Z)V

    .line 36
    .line 37
    .line 38
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 39
    .line 40
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/i1;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 41
    .line 42
    return-object v0
.end method
