.class public final Lru/rustore/sdk/pay/internal/k9;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/ff;

.field public final b:Lru/rustore/sdk/pay/internal/ze;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ff;Lru/rustore/sdk/pay/internal/ze;)V
    .locals 1

    .line 1
    const-string v0, "publicKeyHttpClient"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "publicKeyDtoDeserializer"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/k9;->a:Lru/rustore/sdk/pay/internal/ff;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/k9;->b:Lru/rustore/sdk/pay/internal/ze;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/reactive/single/Single;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/k9;->a:Lru/rustore/sdk/pay/internal/ff;

    .line 2
    .line 3
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ff;->b:Lru/rustore/sdk/pay/internal/bf;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/bf;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v2, Lru/rustore/sdk/pay/internal/sp;

    .line 11
    .line 12
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/sp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lru/rustore/sdk/pay/internal/kp;->a(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lru/rustore/sdk/pay/internal/af;->a:Lru/rustore/sdk/pay/internal/af;

    .line 20
    .line 21
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Lru/rustore/sdk/pay/internal/ef;

    .line 26
    .line 27
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/ef;-><init>(Lru/rustore/sdk/pay/internal/ff;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lru/rustore/sdk/pay/internal/k9$a;

    .line 35
    .line 36
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/k9$a;-><init>(Lru/rustore/sdk/pay/internal/k9;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method
