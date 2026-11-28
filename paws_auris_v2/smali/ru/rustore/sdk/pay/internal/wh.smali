.class public final Lru/rustore/sdk/pay/internal/wh;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gh;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wh;->a:Lru/rustore/sdk/pay/internal/gh;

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
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "error"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 11
    .line 12
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lru/rustore/sdk/pay/internal/fh;

    .line 15
    .line 16
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$a;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/gh;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/fh$b;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/fh$d;

    .line 33
    .line 34
    :goto_0
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/gh;->a(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_1
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p1
.end method
