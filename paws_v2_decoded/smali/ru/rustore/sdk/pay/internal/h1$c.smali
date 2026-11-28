.class public final Lru/rustore/sdk/pay/internal/h1$c;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/h1;->a(Lru/rustore/sdk/pay/internal/ym;)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/h1$c;->a:Lru/rustore/sdk/pay/internal/h1;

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
    .locals 3

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/n9;

    .line 2
    .line 3
    const-string v0, "result"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v0, p1, Lru/rustore/sdk/pay/internal/n9;->b:I

    .line 9
    .line 10
    const/16 v1, 0x190

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 15
    .line 16
    new-instance v1, Lru/rustore/sdk/pay/internal/l1;

    .line 17
    .line 18
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/h1$c;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 19
    .line 20
    invoke-direct {v1, v2, p1}, Lru/rustore/sdk/pay/internal/l1;-><init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/n9;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/h1$c;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 29
    .line 30
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h1;->f:Lru/rustore/sdk/pay/internal/lq;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 36
    .line 37
    new-instance v2, Lru/rustore/sdk/pay/internal/iq;

    .line 38
    .line 39
    invoke-direct {v2, v0, p1}, Lru/rustore/sdk/pay/internal/iq;-><init>(Lru/rustore/sdk/pay/internal/lq;Lru/rustore/sdk/pay/internal/n9;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lru/rustore/sdk/pay/internal/jq;

    .line 47
    .line 48
    invoke-direct {v2, v0, p1}, Lru/rustore/sdk/pay/internal/jq;-><init>(Lru/rustore/sdk/pay/internal/lq;Lru/rustore/sdk/pay/internal/n9;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 56
    .line 57
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method
