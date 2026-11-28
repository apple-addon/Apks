.class public final Lru/rustore/sdk/pay/internal/s7;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/t7;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/t7;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/s7;->a:Lru/rustore/sdk/pay/internal/t7;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/s7;->b:Ljava/lang/String;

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
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/xe;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/s7;->a:Lru/rustore/sdk/pay/internal/t7;

    .line 6
    .line 7
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t7;->a:Lru/rustore/sdk/pay/internal/jf;

    .line 8
    .line 9
    monitor-enter p1

    .line 10
    :try_start_0
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/jf;->a:Lru/rustore/sdk/pay/internal/k9;

    .line 11
    .line 12
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/k9;->a()Lru/rustore/sdk/reactive/single/Single;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lru/rustore/sdk/pay/internal/hf;

    .line 17
    .line 18
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/hf;-><init>(Lru/rustore/sdk/pay/internal/jf;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 22
    .line 23
    .line 24
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    monitor-exit p1

    .line 26
    new-instance p1, Lru/rustore/sdk/pay/internal/q7;

    .line 27
    .line 28
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/s7;->b:Ljava/lang/String;

    .line 29
    .line 30
    invoke-direct {p1, v1}, Lru/rustore/sdk/pay/internal/q7;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, p1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    monitor-exit p1

    .line 40
    throw v0

    .line 41
    :cond_0
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 42
    .line 43
    new-instance v1, Lru/rustore/sdk/pay/internal/r7;

    .line 44
    .line 45
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/r7;-><init>(Lru/rustore/sdk/pay/internal/xe;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method
