.class public final Lru/rustore/sdk/pay/internal/k1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h1;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/n9;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/h1;

.field public final synthetic d:Lru/rustore/sdk/pay/internal/ym;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/n9;Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/k1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/k1;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/k1;->c:Lru/rustore/sdk/pay/internal/h1;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/k1;->d:Lru/rustore/sdk/pay/internal/ym;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/jp;

    .line 2
    .line 3
    const-string v0, "session"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/jp$c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object p1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 13
    .line 14
    new-instance v0, Lru/rustore/sdk/pay/internal/i1;

    .line 15
    .line 16
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/k1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 17
    .line 18
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/k1;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/internal/i1;-><init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/n9;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/jp$b;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/jp$a;

    .line 35
    .line 36
    :goto_0
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/k1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 39
    .line 40
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/h1;->b:Lru/rustore/sdk/pay/internal/kp;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    new-instance v0, Lru/rustore/sdk/pay/internal/wp;

    .line 46
    .line 47
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/wp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lru/rustore/sdk/pay/internal/kp;->a(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v0, Lru/rustore/sdk/pay/internal/j1;

    .line 55
    .line 56
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/k1;->c:Lru/rustore/sdk/pay/internal/h1;

    .line 57
    .line 58
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/k1;->d:Lru/rustore/sdk/pay/internal/ym;

    .line 59
    .line 60
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/internal/j1;-><init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :cond_2
    new-instance p1, Lׅ/zm;

    .line 69
    .line 70
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 71
    .line 72
    .line 73
    throw p1
.end method
