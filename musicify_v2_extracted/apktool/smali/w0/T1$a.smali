.class public final Lw0/T1$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/T1;->v2()V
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
    c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1"
    f = "TextField.kt"
    l = {
        0x63f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lw0/T1;


# direct methods
.method public constructor <init>(Lw0/T1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/T1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw0/T1$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw0/T1$a;->b:Lw0/T1;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lw0/T1$a;

    .line 2
    .line 3
    iget-object p0, p0, Lw0/T1$a;->b:Lw0/T1;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lw0/T1$a;-><init>(Lw0/T1;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lw0/T1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lw0/T1$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lw0/T1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw0/T1$a;->a:I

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
    iget-object p1, p0, Lw0/T1$a;->b:Lw0/T1;

    .line 26
    .line 27
    iget-object v3, p1, Lw0/T1;->a0:LI/c;

    .line 28
    .line 29
    if-eqz v3, :cond_5

    .line 30
    .line 31
    iget-object v1, p1, Lw0/T1;->Z:Lw0/u5;

    .line 32
    .line 33
    if-nez v1, :cond_2

    .line 34
    .line 35
    sget-object v1, Lw0/B5;->a:Lw0/B5;

    .line 36
    .line 37
    sget-object v1, Lw0/q0;->a:Lz0/E1;

    .line 38
    .line 39
    invoke-static {p1, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lw0/o0;

    .line 44
    .line 45
    sget-object v4, Lp0/B0;->a:Lz0/T;

    .line 46
    .line 47
    invoke-static {p1, v4}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Lp0/A0;

    .line 52
    .line 53
    invoke-static {v1, v4}, Lw0/B5;->f(Lw0/o0;Lp0/A0;)Lw0/u5;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :cond_2
    iget-boolean v4, p1, Lw0/T1;->Q:Z

    .line 58
    .line 59
    iget-boolean v5, p1, Lw0/T1;->T:Z

    .line 60
    .line 61
    iget-boolean v6, p1, Lw0/T1;->X:Z

    .line 62
    .line 63
    invoke-virtual {v1, v4, v5, v6}, Lw0/u5;->c(ZZZ)J

    .line 64
    .line 65
    .line 66
    move-result-wide v4

    .line 67
    move-wide v5, v4

    .line 68
    new-instance v4, LV0/y;

    .line 69
    .line 70
    invoke-direct {v4, v5, v6}, LV0/y;-><init>(J)V

    .line 71
    .line 72
    .line 73
    iget-boolean v1, p1, Lw0/T1;->Q:Z

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    sget-object v1, Lw0/Z1;->a:Lz0/E1;

    .line 78
    .line 79
    invoke-static {p1, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Lw0/T2;

    .line 84
    .line 85
    sget-object v1, Ly0/A;->FastEffects:Ly0/A;

    .line 86
    .line 87
    invoke-static {p1, v1}, Lw0/U2;->a(Lw0/T2;Ly0/A;)LI/E;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :goto_0
    move-object v5, p1

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    invoke-static {}, LI/m;->d()LI/j0;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    goto :goto_0

    .line 98
    :goto_1
    iput v2, p0, Lw0/T1$a;->a:I

    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    const/16 v8, 0xc

    .line 102
    .line 103
    move-object v7, p0

    .line 104
    invoke-static/range {v3 .. v8}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v0, :cond_4

    .line 109
    .line 110
    return-object v0

    .line 111
    :cond_4
    :goto_2
    check-cast p1, LI/j;

    .line 112
    .line 113
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0
.end method
