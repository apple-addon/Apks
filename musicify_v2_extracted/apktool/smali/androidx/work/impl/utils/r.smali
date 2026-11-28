.class public final Landroidx/work/impl/utils/r;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Void;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2"
    f = "WorkForeground.kt"
    l = {
        0x2a,
        0x32
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroidx/work/c;

.field public final synthetic c:LU5/z;

.field public final synthetic d:Landroidx/work/impl/utils/u;

.field public final synthetic e:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroidx/work/c;LU5/z;Landroidx/work/impl/utils/u;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/work/impl/utils/r;->b:Landroidx/work/c;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/work/impl/utils/r;->c:LU5/z;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/work/impl/utils/r;->d:Landroidx/work/impl/utils/u;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/work/impl/utils/r;->e:Landroid/content/Context;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Landroidx/work/impl/utils/r;

    .line 2
    .line 3
    iget-object v3, p0, Landroidx/work/impl/utils/r;->d:Landroidx/work/impl/utils/u;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/work/impl/utils/r;->b:Landroidx/work/c;

    .line 6
    .line 7
    iget-object v2, p0, Landroidx/work/impl/utils/r;->c:LU5/z;

    .line 8
    .line 9
    iget-object v4, p0, Landroidx/work/impl/utils/r;->e:Landroid/content/Context;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/work/impl/utils/r;-><init>(Landroidx/work/c;LU5/z;Landroidx/work/impl/utils/u;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/utils/r;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/work/impl/utils/r;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/work/impl/utils/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/work/impl/utils/r;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/work/impl/utils/r;->b:Landroidx/work/c;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/work/c;->getForegroundInfoAsync()LZf/q;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v1, "getForegroundInfoAsync(...)"

    .line 39
    .line 40
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iput v4, p0, Landroidx/work/impl/utils/r;->a:I

    .line 44
    .line 45
    invoke-static {p1, v2, p0}, LN5/p0;->a(LZf/q;Landroidx/work/c;Lgi/i;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    check-cast p1, LM5/k;

    .line 53
    .line 54
    iget-object v1, p0, Landroidx/work/impl/utils/r;->c:LU5/z;

    .line 55
    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    sget v1, Landroidx/work/impl/utils/s;->a:I

    .line 59
    .line 60
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2}, Landroidx/work/c;->getId()Ljava/util/UUID;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, Landroidx/work/impl/utils/r;->d:Landroidx/work/impl/utils/u;

    .line 72
    .line 73
    iget-object v4, p0, Landroidx/work/impl/utils/r;->e:Landroid/content/Context;

    .line 74
    .line 75
    invoke-virtual {v2, v4, v1, p1}, Landroidx/work/impl/utils/u;->a(Landroid/content/Context;Ljava/util/UUID;LM5/k;)LT1/c$d;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iput v3, p0, Landroidx/work/impl/utils/r;->a:I

    .line 80
    .line 81
    invoke-static {p1, p0}, Lk8/V;->b(LZf/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-ne p0, v0, :cond_4

    .line 86
    .line 87
    :goto_1
    return-object v0

    .line 88
    :cond_4
    return-object p0

    .line 89
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string p1, "Worker was marked important ("

    .line 92
    .line 93
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, v1, LU5/z;->c:Ljava/lang/String;

    .line 97
    .line 98
    const-string v0, ") but did not provide ForegroundInfo"

    .line 99
    .line 100
    invoke-static {p0, p1, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p1
.end method
