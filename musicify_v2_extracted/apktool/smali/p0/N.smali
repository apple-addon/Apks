.class public final Lp0/N;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lp0/o;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1"
    f = "SelectionGestures.kt"
    l = {
        0xc3
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:J

.field public final synthetic d:Lkotlin/jvm/internal/E;


# direct methods
.method public constructor <init>(JLkotlin/jvm/internal/E;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/internal/E;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lp0/N;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lp0/N;->c:J

    .line 2
    .line 3
    iput-object p3, p0, Lp0/N;->d:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p4}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lp0/N;

    .line 2
    .line 3
    iget-wide v1, p0, Lp0/N;->c:J

    .line 4
    .line 5
    iget-object p0, p0, Lp0/N;->d:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p0, p2}, Lp0/N;-><init>(JLkotlin/jvm/internal/E;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lp0/N;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp0/N;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp0/N;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp0/N;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lp0/N;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lp0/N;->d:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lp0/N;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Li1/c;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lp0/N;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, Li1/c;

    .line 34
    .line 35
    new-instance v1, Ll0/W0;

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    invoke-direct {v1, v2, v4}, Ll0/W0;-><init>(Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lp0/N;->b:Ljava/lang/Object;

    .line 42
    .line 43
    iput v3, p0, Lp0/N;->a:I

    .line 44
    .line 45
    iget-wide v3, p0, Lp0/N;->c:J

    .line 46
    .line 47
    invoke-static {p1, v3, v4, v1, p0}, LO/S;->d(Li1/c;JLl0/W0;Lgi/a;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-ne p0, v0, :cond_2

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_2
    move-object v5, p1

    .line 55
    move-object p1, p0

    .line 56
    move-object p0, v5

    .line 57
    :goto_0
    check-cast p1, Li1/x;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    iget-wide v0, v2, Lkotlin/jvm/internal/E;->a:J

    .line 62
    .line 63
    const-wide v2, 0x7fffffff7fffffffL

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    and-long/2addr v0, v2

    .line 69
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    cmp-long p1, v0, v2

    .line 75
    .line 76
    if-eqz p1, :cond_3

    .line 77
    .line 78
    sget-object p0, Lp0/o;->Drag:Lp0/o;

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_3
    invoke-interface {p0}, Li1/c;->R0()Li1/o;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    iget-object p0, p0, Li1/o;->a:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Li1/x;

    .line 92
    .line 93
    invoke-static {p0}, LOc/c;->g(Li1/x;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_4

    .line 98
    .line 99
    invoke-virtual {p0}, Li1/x;->a()V

    .line 100
    .line 101
    .line 102
    sget-object p0, Lp0/o;->Up:Lp0/o;

    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_4
    sget-object p0, Lp0/o;->Cancel:Lp0/o;

    .line 106
    .line 107
    return-object p0
.end method
