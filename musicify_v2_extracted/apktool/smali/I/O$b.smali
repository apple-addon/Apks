.class public final LI/O$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI/O;->a(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.animation.core.InfiniteTransition$run$1$1"
    f = "InfiniteTransition.kt"
    l = {
        0xac,
        0xc1
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/C;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lz0/D1<",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic e:LI/O;


# direct methods
.method public constructor <init>(Lz0/t0;LI/O;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Lz0/D1<",
            "Ljava/lang/Long;",
            ">;>;",
            "LI/O;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI/O$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI/O$b;->d:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, LI/O$b;->e:LI/O;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, LI/O$b;

    .line 2
    .line 3
    iget-object v1, p0, LI/O$b;->d:Lz0/t0;

    .line 4
    .line 5
    iget-object p0, p0, LI/O$b;->e:LI/O;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, LI/O$b;-><init>(Lz0/t0;LI/O;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LI/O$b;->c:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LI/O$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI/O$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI/O$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LI/O$b;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LI/O$b;->a:Lkotlin/jvm/internal/C;

    .line 14
    .line 15
    iget-object v4, p0, LI/O$b;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v4, LNj/G;

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    move-object p1, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget-object v1, p0, LI/O$b;->a:Lkotlin/jvm/internal/C;

    .line 33
    .line 34
    iget-object v4, p0, LI/O$b;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v4, LNj/G;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    move-object p1, v4

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, LI/O$b;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, LNj/G;

    .line 49
    .line 50
    new-instance v1, Lkotlin/jvm/internal/C;

    .line 51
    .line 52
    invoke-direct {v1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 53
    .line 54
    .line 55
    const/high16 v4, 0x3f800000    # 1.0f

    .line 56
    .line 57
    iput v4, v1, Lkotlin/jvm/internal/C;->a:F

    .line 58
    .line 59
    :cond_3
    :goto_0
    new-instance v4, LI/P;

    .line 60
    .line 61
    iget-object v5, p0, LI/O$b;->d:Lz0/t0;

    .line 62
    .line 63
    iget-object v6, p0, LI/O$b;->e:LI/O;

    .line 64
    .line 65
    invoke-direct {v4, v5, v6, v1, p1}, LI/P;-><init>(Lz0/t0;LI/O;Lkotlin/jvm/internal/C;LNj/G;)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, LI/O$b;->c:Ljava/lang/Object;

    .line 69
    .line 70
    iput-object v1, p0, LI/O$b;->a:Lkotlin/jvm/internal/C;

    .line 71
    .line 72
    iput v2, p0, LI/O$b;->b:I

    .line 73
    .line 74
    invoke-static {v4, p0}, LI/L;->a(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    if-ne v4, v0, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    iget v4, v1, Lkotlin/jvm/internal/C;->a:F

    .line 82
    .line 83
    const/4 v5, 0x0

    .line 84
    cmpg-float v4, v4, v5

    .line 85
    .line 86
    if-nez v4, :cond_3

    .line 87
    .line 88
    new-instance v4, LI/Q;

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    invoke-direct {v4, p1, v5}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 92
    .line 93
    .line 94
    invoke-static {v4}, LC4/f;->l(Loi/a;)LQj/m0;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    new-instance v5, LI/O$b$a;

    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    invoke-direct {v5, v3, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 102
    .line 103
    .line 104
    iput-object p1, p0, LI/O$b;->c:Ljava/lang/Object;

    .line 105
    .line 106
    iput-object v1, p0, LI/O$b;->a:Lkotlin/jvm/internal/C;

    .line 107
    .line 108
    iput v3, p0, LI/O$b;->b:I

    .line 109
    .line 110
    invoke-static {v4, v5, p0}, Lcom/apple/android/music/library3/Q0;->w(LQj/g;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    if-ne v4, v0, :cond_3

    .line 115
    .line 116
    :goto_2
    return-object v0
.end method
