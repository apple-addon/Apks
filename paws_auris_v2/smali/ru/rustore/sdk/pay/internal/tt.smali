.class public final Lru/rustore/sdk/pay/internal/tt;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/internal/nt;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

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
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jp$c;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    return-object v2
.end method
