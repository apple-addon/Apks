.class public final Lru/rustore/sdk/pay/internal/np;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/np;->a:Lru/rustore/sdk/pay/internal/kp;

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
    .locals 11

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/np;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 8
    .line 9
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kp;->e:Lru/rustore/sdk/pay/internal/b4;

    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/b4;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lru/rustore/sdk/pay/internal/jp$c;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/np;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 22
    .line 23
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kp;->a:Lru/rustore/sdk/pay/internal/sm;

    .line 24
    .line 25
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/sm;->a:Landroid/content/Context;

    .line 26
    .line 27
    const-string v1, "context"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 33
    .line 34
    new-instance v2, Lru/rustore/sdk/pay/internal/s1;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-direct {v2, v0, v3}, Lru/rustore/sdk/pay/internal/s1;-><init>(Landroid/content/Context;Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/single/Single$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 45
    .line 46
    const/4 v9, 0x4

    .line 47
    const/4 v10, 0x0

    .line 48
    const-wide/16 v5, 0x7530

    .line 49
    .line 50
    const/4 v8, 0x0

    .line 51
    invoke-static/range {v4 .. v10}, Lru/rustore/sdk/reactive/single/SingleTimeoutKt;->timeout$default(Lru/rustore/sdk/reactive/single/Single;JLjava/util/concurrent/TimeUnit;Lru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sget-object v1, Lru/rustore/sdk/pay/internal/t1;->a:Lru/rustore/sdk/pay/internal/t1;

    .line 56
    .line 57
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapErrorKt;->mapError(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Lru/rustore/sdk/pay/internal/rm;

    .line 62
    .line 63
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sm;->b:Lru/rustore/sdk/pay/internal/o1;

    .line 64
    .line 65
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/rm;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 73
    .line 74
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object v0, Lru/rustore/sdk/pay/internal/lp;->a:Lru/rustore/sdk/pay/internal/lp;

    .line 83
    .line 84
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :cond_0
    if-eqz v0, :cond_1

    .line 90
    .line 91
    sget-object p1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 92
    .line 93
    new-instance v1, Lru/rustore/sdk/pay/internal/mp;

    .line 94
    .line 95
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/mp;-><init>(Lru/rustore/sdk/pay/internal/jp$c;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    return-object p1

    .line 103
    :cond_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/np;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 109
    .line 110
    new-instance v1, Lru/rustore/sdk/pay/internal/tp;

    .line 111
    .line 112
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/tp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    new-instance v1, Lru/rustore/sdk/pay/internal/vp;

    .line 120
    .line 121
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/vp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method
