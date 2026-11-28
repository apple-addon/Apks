.class public final LQj/p$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQj/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LPj/l<",
        "+",
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2"
    f = "Delay.kt"
    l = {
        0xec
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/F;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LQj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/h<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQj/h;Lkotlin/coroutines/Continuation;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    iput-object p3, p0, LQj/p$b;->d:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p1, p0, LQj/p$b;->e:LQj/h;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LQj/p$b;

    .line 2
    .line 3
    iget-object v1, p0, LQj/p$b;->d:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iget-object p0, p0, LQj/p$b;->e:LQj/h;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2, v1}, LQj/p$b;-><init>(LQj/h;Lkotlin/coroutines/Continuation;Lkotlin/jvm/internal/F;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LQj/p$b;->c:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LPj/l;

    .line 2
    .line 3
    iget-object p1, p1, LPj/l;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, LPj/l;

    .line 8
    .line 9
    invoke-direct {v0, p1}, LPj/l;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0, p2}, LQj/p$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, LQj/p$b;

    .line 17
    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LQj/p$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LQj/p$b;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LQj/p$b;->a:Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LQj/p$b;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LPj/l;

    .line 30
    .line 31
    iget-object p1, p1, LPj/l;->a:Ljava/lang/Object;

    .line 32
    .line 33
    instance-of v1, p1, LPj/l$b;

    .line 34
    .line 35
    iget-object v3, p0, LQj/p$b;->d:Lkotlin/jvm/internal/F;

    .line 36
    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    iput-object p1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 40
    .line 41
    :cond_2
    if-eqz v1, :cond_7

    .line 42
    .line 43
    invoke-static {p1}, LPj/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_6

    .line 48
    .line 49
    iget-object v1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 50
    .line 51
    if-eqz v1, :cond_5

    .line 52
    .line 53
    sget-object v4, LRj/u;->a:LUj/y;

    .line 54
    .line 55
    if-ne v1, v4, :cond_3

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    :cond_3
    iput-object p1, p0, LQj/p$b;->c:Ljava/lang/Object;

    .line 59
    .line 60
    iput-object v3, p0, LQj/p$b;->a:Lkotlin/jvm/internal/F;

    .line 61
    .line 62
    iput v2, p0, LQj/p$b;->b:I

    .line 63
    .line 64
    iget-object p1, p0, LQj/p$b;->e:LQj/h;

    .line 65
    .line 66
    invoke-interface {p1, v1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-ne p0, v0, :cond_4

    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_4
    move-object p0, v3

    .line 74
    :goto_0
    move-object v3, p0

    .line 75
    :cond_5
    sget-object p0, LRj/u;->c:LUj/y;

    .line 76
    .line 77
    iput-object p0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_6
    throw v1

    .line 81
    :cond_7
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
