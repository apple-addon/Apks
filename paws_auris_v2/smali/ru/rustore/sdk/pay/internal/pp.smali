.class public final Lru/rustore/sdk/pay/internal/pp;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/pp;->a:Lru/rustore/sdk/pay/internal/kp;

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
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/pp;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kp;->a:Lru/rustore/sdk/pay/internal/sm;

    .line 12
    .line 13
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/sm;->a:Landroid/content/Context;

    .line 14
    .line 15
    const-string v1, "context"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 21
    .line 22
    new-instance v2, Lru/rustore/sdk/pay/internal/s1;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-direct {v2, v0, v3}, Lru/rustore/sdk/pay/internal/s1;-><init>(Landroid/content/Context;Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/single/Single$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 33
    .line 34
    const/4 v9, 0x4

    .line 35
    const/4 v10, 0x0

    .line 36
    const-wide/16 v5, 0x7530

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    invoke-static/range {v4 .. v10}, Lru/rustore/sdk/reactive/single/SingleTimeoutKt;->timeout$default(Lru/rustore/sdk/reactive/single/Single;JLjava/util/concurrent/TimeUnit;Lru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lru/rustore/sdk/pay/internal/t1;->a:Lru/rustore/sdk/pay/internal/t1;

    .line 44
    .line 45
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapErrorKt;->mapError(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Lru/rustore/sdk/pay/internal/rm;

    .line 50
    .line 51
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sm;->b:Lru/rustore/sdk/pay/internal/o1;

    .line 52
    .line 53
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/rm;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 61
    .line 62
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/pp;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 72
    .line 73
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kp;->f:Lru/rustore/sdk/pay/internal/g0;

    .line 74
    .line 75
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/g0;->c:Lru/rustore/sdk/pay/internal/u8;

    .line 76
    .line 77
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u8;->a:Landroid/content/SharedPreferences;

    .line 78
    .line 79
    const-string v1, "localUserId"

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 87
    .line 88
    new-instance v2, Lru/rustore/sdk/pay/internal/c0;

    .line 89
    .line 90
    invoke-direct {v2, v0, p1}, Lru/rustore/sdk/pay/internal/c0;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/internal/g0;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    new-instance v1, Lru/rustore/sdk/pay/internal/d0;

    .line 98
    .line 99
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/d0;-><init>(Lru/rustore/sdk/pay/internal/g0;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    new-instance v1, Lru/rustore/sdk/pay/internal/e0;

    .line 107
    .line 108
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/e0;-><init>(Lru/rustore/sdk/pay/internal/g0;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    sget-object v0, Lru/rustore/sdk/pay/internal/f0;->a:Lru/rustore/sdk/pay/internal/f0;

    .line 116
    .line 117
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    sget-object v0, Lru/rustore/sdk/pay/internal/xp;->a:Lru/rustore/sdk/pay/internal/xp;

    .line 122
    .line 123
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    return-object p1
.end method
