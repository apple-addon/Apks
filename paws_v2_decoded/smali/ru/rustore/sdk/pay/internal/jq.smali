.class public final Lru/rustore/sdk/pay/internal/jq;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/lq;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/n9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/lq;Lru/rustore/sdk/pay/internal/n9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jq;->a:Lru/rustore/sdk/pay/internal/lq;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/jq;->b:Lru/rustore/sdk/pay/internal/n9;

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
    .locals 8

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/hq;

    .line 2
    .line 3
    const-string v0, "signature"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jq;->a:Lru/rustore/sdk/pay/internal/lq;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/jq;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 11
    .line 12
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/lq;->a:Lru/rustore/sdk/pay/internal/fq;

    .line 13
    .line 14
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/hq;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/hq;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const-string v5, "keyId"

    .line 22
    .line 23
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v5, "responseData"

    .line 27
    .line 28
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/fq;->a:Lru/rustore/sdk/pay/internal/t7;

    .line 32
    .line 33
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-nez v6, :cond_0

    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    monitor-enter v5

    .line 43
    :try_start_0
    sget-object v6, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 44
    .line 45
    new-instance v7, Lru/rustore/sdk/pay/internal/p7;

    .line 46
    .line 47
    invoke-direct {v7, v5, v3}, Lru/rustore/sdk/pay/internal/p7;-><init>(Lru/rustore/sdk/pay/internal/t7;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, v7}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    new-instance v7, Lru/rustore/sdk/pay/internal/s7;

    .line 55
    .line 56
    invoke-direct {v7, v5, v3}, Lru/rustore/sdk/pay/internal/s7;-><init>(Lru/rustore/sdk/pay/internal/t7;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v6, v7}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 60
    .line 61
    .line 62
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    monitor-exit v5

    .line 64
    new-instance v5, Lru/rustore/sdk/pay/internal/dq;

    .line 65
    .line 66
    invoke-direct {v5, v2, v4}, Lru/rustore/sdk/pay/internal/dq;-><init>(Lru/rustore/sdk/pay/internal/fq;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v3, v5}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    new-instance v3, Lru/rustore/sdk/pay/internal/kq;

    .line 74
    .line 75
    invoke-direct {v3, p1, v1, v0}, Lru/rustore/sdk/pay/internal/kq;-><init>(Lru/rustore/sdk/pay/internal/hq;Lru/rustore/sdk/pay/internal/n9;Lru/rustore/sdk/pay/internal/lq;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    return-object p1

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    monitor-exit v5

    .line 85
    throw p1

    .line 86
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 87
    .line 88
    const-string v0, "Check failed."

    .line 89
    .line 90
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method
