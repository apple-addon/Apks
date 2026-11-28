.class public final Lhk/O;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/q<",
        "Lai/b<",
        "Lkotlin/Unit;",
        "Lgk/l;",
        ">;",
        "Lkotlin/Unit;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lgk/l;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1"
    f = "JsonTreeReader.kt"
    l = {
        0x73
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Lai/b;

.field public final synthetic c:Lhk/Q;


# direct methods
.method public constructor <init>(Lhk/Q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lhk/Q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lhk/O;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lhk/O;->c:Lhk/Q;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lai/b;

    .line 2
    .line 3
    check-cast p2, Lkotlin/Unit;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance p2, Lhk/O;

    .line 8
    .line 9
    iget-object p0, p0, Lhk/O;->c:Lhk/Q;

    .line 10
    .line 11
    invoke-direct {p2, p0, p3}, Lhk/O;-><init>(Lhk/Q;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p2, Lhk/O;->b:Lai/b;

    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    invoke-virtual {p2, p0}, Lhk/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lhk/O;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lhk/O;->b:Lai/b;

    .line 26
    .line 27
    iget-object v1, p0, Lhk/O;->c:Lhk/Q;

    .line 28
    .line 29
    iget-object v3, v1, Lhk/Q;->a:Lhk/a;

    .line 30
    .line 31
    invoke-virtual {v3}, Lhk/a;->w()B

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-ne v4, v2, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lhk/Q;->d(Z)Lgk/B;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_2
    const/4 v5, 0x0

    .line 43
    if-nez v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {v1, v5}, Lhk/Q;->d(Z)Lgk/B;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_3
    const/4 v6, 0x6

    .line 51
    if-ne v4, v6, :cond_5

    .line 52
    .line 53
    iput v2, p0, Lhk/O;->a:I

    .line 54
    .line 55
    invoke-static {v1, p1, p0}, Lhk/Q;->a(Lhk/Q;Lai/b;Lgi/a;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v0, :cond_4

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_4
    :goto_0
    check-cast p1, Lgk/l;

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_5
    const/16 p0, 0x8

    .line 66
    .line 67
    if-ne v4, p0, :cond_6

    .line 68
    .line 69
    invoke-virtual {v1}, Lhk/Q;->c()Lgk/d;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_6
    const-string p0, "Can\'t begin reading element, unexpected token"

    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    invoke-static {v3, p0, v5, p1, v6}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method
