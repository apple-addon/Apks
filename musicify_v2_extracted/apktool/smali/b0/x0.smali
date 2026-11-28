.class public final Lb0/x0;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1"
    f = "CoreTextField.kt"
    l = {
        0x15e
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LY/a;

.field public final synthetic c:LE1/L;

.field public final synthetic d:Lb0/U0;

.field public final synthetic e:Lb0/O1;

.field public final synthetic f:LE1/B;


# direct methods
.method public constructor <init>(LY/a;LE1/L;Lb0/U0;Lb0/O1;LE1/B;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY/a;",
            "LE1/L;",
            "Lb0/U0;",
            "Lb0/O1;",
            "LE1/B;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lb0/x0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb0/x0;->b:LY/a;

    .line 2
    .line 3
    iput-object p2, p0, Lb0/x0;->c:LE1/L;

    .line 4
    .line 5
    iput-object p3, p0, Lb0/x0;->d:Lb0/U0;

    .line 6
    .line 7
    iput-object p4, p0, Lb0/x0;->e:Lb0/O1;

    .line 8
    .line 9
    iput-object p5, p0, Lb0/x0;->f:LE1/B;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lb0/x0;

    .line 2
    .line 3
    iget-object v4, p0, Lb0/x0;->e:Lb0/O1;

    .line 4
    .line 5
    iget-object v5, p0, Lb0/x0;->f:LE1/B;

    .line 6
    .line 7
    iget-object v1, p0, Lb0/x0;->b:LY/a;

    .line 8
    .line 9
    iget-object v2, p0, Lb0/x0;->c:LE1/L;

    .line 10
    .line 11
    iget-object v3, p0, Lb0/x0;->d:Lb0/U0;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lb0/x0;-><init>(LY/a;LE1/L;Lb0/U0;Lb0/O1;LE1/B;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lb0/x0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lb0/x0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lb0/x0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lb0/x0;->a:I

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
    goto :goto_2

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
    iget-object p1, p0, Lb0/x0;->d:Lb0/U0;

    .line 26
    .line 27
    iget-object p1, p1, Lb0/U0;->a:Lb0/k1;

    .line 28
    .line 29
    iget-object v1, p0, Lb0/x0;->e:Lb0/O1;

    .line 30
    .line 31
    iget-object v1, v1, Lb0/O1;->a:Lz1/Q;

    .line 32
    .line 33
    iput v2, p0, Lb0/x0;->a:I

    .line 34
    .line 35
    iget-object v3, p0, Lb0/x0;->c:LE1/L;

    .line 36
    .line 37
    iget-wide v3, v3, LE1/L;->b:J

    .line 38
    .line 39
    invoke-static {v3, v4}, Lz1/W;->f(J)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    iget-object v4, p0, Lb0/x0;->f:LE1/B;

    .line 44
    .line 45
    invoke-interface {v4, v3}, LE1/B;->b(I)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iget-object v4, v1, Lz1/Q;->a:Lz1/P;

    .line 50
    .line 51
    iget-object v4, v4, Lz1/P;->a:Lz1/c;

    .line 52
    .line 53
    iget-object v4, v4, Lz1/c;->b:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-ge v3, v4, :cond_2

    .line 60
    .line 61
    invoke-virtual {v1, v3}, Lz1/Q;->b(I)LU0/d;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    if-eqz v3, :cond_3

    .line 67
    .line 68
    sub-int/2addr v3, v2

    .line 69
    invoke-virtual {v1, v3}, Lz1/Q;->b(I)LU0/d;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object v1, p1, Lb0/k1;->g:LO1/c;

    .line 75
    .line 76
    iget-object v2, p1, Lb0/k1;->h:LD1/f$a;

    .line 77
    .line 78
    iget-object p1, p1, Lb0/k1;->b:Lz1/X;

    .line 79
    .line 80
    invoke-static {p1, v1, v2}, Lb0/u1;->b(Lz1/X;LO1/c;LD1/f$a;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    new-instance p1, LU0/d;

    .line 85
    .line 86
    const-wide v3, 0xffffffffL

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    and-long/2addr v1, v3

    .line 92
    long-to-int v1, v1

    .line 93
    int-to-float v1, v1

    .line 94
    const/4 v2, 0x0

    .line 95
    const/high16 v3, 0x3f800000    # 1.0f

    .line 96
    .line 97
    invoke-direct {p1, v2, v2, v3, v1}, LU0/d;-><init>(FFFF)V

    .line 98
    .line 99
    .line 100
    :goto_0
    iget-object v1, p0, Lb0/x0;->b:LY/a;

    .line 101
    .line 102
    invoke-interface {v1, p1, p0}, LY/a;->a(LU0/d;Lgi/c;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-ne p0, v0, :cond_4

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    :goto_1
    if-ne p0, v0, :cond_5

    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0
.end method
