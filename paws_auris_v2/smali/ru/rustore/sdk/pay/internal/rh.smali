.class public final Lru/rustore/sdk/pay/internal/rh;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gh;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/rd;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;Lru/rustore/sdk/pay/internal/rd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/rh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/rh;->b:Lru/rustore/sdk/pay/internal/rd;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/sa;

    .line 2
    .line 3
    const-string v0, "paymentExtras"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/rh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 11
    .line 12
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 13
    .line 14
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lru/rustore/sdk/pay/internal/tt;

    .line 19
    .line 20
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 21
    .line 22
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 23
    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lru/rustore/sdk/pay/internal/jp;

    .line 31
    .line 32
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/jp$b;

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/rh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 37
    .line 38
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 39
    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 41
    .line 42
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lru/rustore/sdk/pay/internal/tt;

    .line 47
    .line 48
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 49
    .line 50
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 51
    .line 52
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lru/rustore/sdk/pay/internal/jp;

    .line 59
    .line 60
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/jp$c;

    .line 61
    .line 62
    if-eqz v0, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    const/4 v0, 0x0

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 68
    :goto_1
    new-instance v1, Lru/rustore/sdk/pay/internal/gh$a;

    .line 69
    .line 70
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/rh;->b:Lru/rustore/sdk/pay/internal/rd;

    .line 71
    .line 72
    invoke-direct {v1, p1, v2, v0}, Lru/rustore/sdk/pay/internal/gh$a;-><init>(Lru/rustore/sdk/pay/internal/sa;Lru/rustore/sdk/pay/internal/rd;Z)V

    .line 73
    .line 74
    .line 75
    return-object v1
.end method
