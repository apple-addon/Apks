.class public final Lru/rustore/sdk/pay/internal/mo;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/ko;

.field public final b:Lru/rustore/sdk/pay/internal/lo;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ko;Lru/rustore/sdk/pay/internal/lo;)V
    .locals 1

    .line 1
    const-string v0, "dataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/mo;->a:Lru/rustore/sdk/pay/internal/ko;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/mo;->b:Lru/rustore/sdk/pay/internal/lo;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/internal/jo;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mo;->a:Lru/rustore/sdk/pay/internal/ko;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ko;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 6
    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lru/rustore/sdk/pay/internal/jp;

    .line 14
    .line 15
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/jp$b;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Lru/rustore/sdk/pay/internal/jp$b;

    .line 20
    .line 21
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jp$b;->d:Ljava/util/Map;

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/jp$a;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/jp$c;

    .line 32
    .line 33
    :goto_0
    if-eqz v1, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    if-nez v0, :cond_3

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    const/4 v2, 0x0

    .line 40
    :goto_1
    if-eqz v2, :cond_4

    .line 41
    .line 42
    invoke-static {}, Lkotlin/collections/MapsKt;->А()Ljava/util/Map;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_2
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/mo;->b:Lru/rustore/sdk/pay/internal/lo;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    const-string v1, "config"

    .line 52
    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lru/rustore/sdk/pay/internal/jo;

    .line 57
    .line 58
    const-string v2, "featureLoyaltyEnabled"

    .line 59
    .line 60
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v0}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/jo;-><init>(Z)V

    .line 71
    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_4
    new-instance v0, Lׅ/zm;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw v0
.end method
