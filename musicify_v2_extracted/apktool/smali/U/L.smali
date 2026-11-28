.class public final LU/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e1;


# static fields
.field public static final x:LL0/u;


# instance fields
.field public final a:LU/a;

.field public b:Z

.field public c:LU/z;

.field public d:Z

.field public final e:LU/F;

.field public final f:Lz0/C0;

.field public final g:LQ/l;

.field public h:F

.field public final i:LO/D;

.field public final j:Z

.field public k:Lo1/E;

.field public final l:LU/K;

.field public final m:LW/c;

.field public final n:LW/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW/A<",
            "LU/A;",
            ">;"
        }
    .end annotation
.end field

.field public final o:LW/k;

.field public final p:LW/f0;

.field public final q:LU/J;

.field public final r:LW/e0;

.field public final s:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final t:Lz0/C0;

.field public final u:Lz0/C0;

.field public final v:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final w:LW/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LNj/z;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LNj/z;-><init>(IB)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LNj/B;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v1, v2}, LNj/B;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1, v0}, LL0/a;->q(Loi/l;Loi/p;)LL0/u;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, LU/L;->x:LL0/u;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, LU/a;

    .line 2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    .line 3
    iput v1, v0, LU/a;->a:I

    .line 4
    iput v1, v0, LU/a;->d:I

    const/4 v1, 0x0

    .line 5
    invoke-direct {p0, v1, v1, v0}, LU/L;-><init>(IILU/a;)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .line 6
    new-instance v0, LU/a;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    .line 8
    iput v1, v0, LU/a;->a:I

    .line 9
    iput v1, v0, LU/a;->d:I

    .line 10
    invoke-direct {p0, p1, p2, v0}, LU/L;-><init>(IILU/a;)V

    return-void
.end method

.method public constructor <init>(IILU/a;)V
    .locals 1

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p3, p0, LU/L;->a:LU/a;

    .line 13
    new-instance p3, LU/F;

    invoke-direct {p3, p1, p2}, LU/F;-><init>(II)V

    iput-object p3, p0, LU/L;->e:LU/F;

    .line 14
    sget-object p2, LU/O;->a:LU/z;

    .line 15
    sget-object p3, Lz0/v0;->a:Lz0/v0;

    .line 16
    new-instance v0, Lz0/C0;

    .line 17
    invoke-direct {v0, p2, p3}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 18
    iput-object v0, p0, LU/L;->f:Lz0/C0;

    .line 19
    new-instance p2, LQ/l;

    invoke-direct {p2}, LQ/l;-><init>()V

    .line 20
    iput-object p2, p0, LU/L;->g:LQ/l;

    .line 21
    new-instance p2, LS/B0;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LS/B0;-><init>(Ljava/lang/Object;I)V

    .line 22
    new-instance p3, LO/D;

    invoke-direct {p3, p2}, LO/D;-><init>(Loi/l;)V

    .line 23
    iput-object p3, p0, LU/L;->i:LO/D;

    const/4 p2, 0x1

    .line 24
    iput-boolean p2, p0, LU/L;->j:Z

    .line 25
    new-instance p2, LU/K;

    invoke-direct {p2, p0}, LU/K;-><init>(LU/L;)V

    iput-object p2, p0, LU/L;->l:LU/K;

    .line 26
    new-instance p2, LW/c;

    invoke-direct {p2}, LW/c;-><init>()V

    iput-object p2, p0, LU/L;->m:LW/c;

    .line 27
    new-instance p2, LW/A;

    invoke-direct {p2}, LW/A;-><init>()V

    iput-object p2, p0, LU/L;->n:LW/A;

    .line 28
    new-instance p2, LW/k;

    invoke-direct {p2}, LW/k;-><init>()V

    iput-object p2, p0, LU/L;->o:LW/k;

    .line 29
    new-instance p2, LW/f0;

    new-instance p3, LU/H;

    invoke-direct {p3, p0, p1}, LU/H;-><init>(LU/L;I)V

    const/4 p1, 0x0

    invoke-direct {p2, p1, p3}, LW/f0;-><init>(LW/G0;Loi/l;)V

    iput-object p2, p0, LU/L;->p:LW/f0;

    .line 30
    new-instance p1, LU/J;

    invoke-direct {p1, p0}, LU/J;-><init>(LU/L;)V

    iput-object p1, p0, LU/L;->q:LU/J;

    .line 31
    new-instance p1, LW/e0;

    invoke-direct {p1}, LW/e0;-><init>()V

    iput-object p1, p0, LU/L;->r:LW/e0;

    .line 32
    invoke-static {}, LW/B0;->a()Lz0/t0;

    move-result-object p1

    iput-object p1, p0, LU/L;->s:Lz0/t0;

    .line 33
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, LU/L;->t:Lz0/C0;

    .line 34
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, LU/L;->u:Lz0/C0;

    .line 35
    invoke-static {}, LW/B0;->a()Lz0/t0;

    move-result-object p1

    iput-object p1, p0, LU/L;->v:Lz0/t0;

    .line 36
    new-instance p1, LW/h0;

    invoke-direct {p1}, LW/h0;-><init>()V

    iput-object p1, p0, LU/L;->w:LW/h0;

    return-void
.end method

.method public static f(LU/L;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, LU/I;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, p1, v1}, LU/I;-><init>(LU/L;ILkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, LK/O0;->Default:LK/O0;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p2}, LU/L;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 17
    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method


# virtual methods
.method public final a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/O0;",
            "Loi/p<",
            "-",
            "LO/O0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, LU/L$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LU/L$b;

    .line 7
    .line 8
    iget v1, v0, LU/L$b;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/L$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/L$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LU/L$b;-><init>(LU/L;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LU/L$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LU/L$b;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p2, v0, LU/L$b;->b:Loi/p;

    .line 52
    .line 53
    iget-object p1, v0, LU/L$b;->a:LK/O0;

    .line 54
    .line 55
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p3, p0, LU/L;->f:Lz0/C0;

    .line 63
    .line 64
    invoke-virtual {p3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    sget-object v2, LU/O;->a:LU/z;

    .line 69
    .line 70
    if-ne p3, v2, :cond_4

    .line 71
    .line 72
    iput-object p1, v0, LU/L$b;->a:LK/O0;

    .line 73
    .line 74
    iput-object p2, v0, LU/L$b;->b:Loi/p;

    .line 75
    .line 76
    iput v4, v0, LU/L$b;->e:I

    .line 77
    .line 78
    iget-object p3, p0, LU/L;->m:LW/c;

    .line 79
    .line 80
    invoke-virtual {p3, v0}, LW/c;->e(Lgi/c;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    if-ne p3, v1, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    :goto_1
    const/4 p3, 0x0

    .line 88
    iput-object p3, v0, LU/L$b;->a:LK/O0;

    .line 89
    .line 90
    iput-object p3, v0, LU/L$b;->b:Loi/p;

    .line 91
    .line 92
    iput v3, v0, LU/L$b;->e:I

    .line 93
    .line 94
    iget-object p0, p0, LU/L;->i:LO/D;

    .line 95
    .line 96
    invoke-virtual {p0, p1, p2, v0}, LO/D;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-ne p0, v1, :cond_5

    .line 101
    .line 102
    :goto_2
    return-object v1

    .line 103
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LU/L;->i:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0}, LO/D;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, LU/L;->u:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget-object p0, p0, LU/L;->t:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final e(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LU/L;->i:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO/D;->e(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final g(LU/z;ZZ)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, LU/z;->k:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    iget-object v4, v0, LU/L;->p:LW/f0;

    .line 12
    .line 13
    iput v3, v4, LW/f0;->f:I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    iget-object v5, v0, LU/L;->w:LW/h0;

    .line 18
    .line 19
    iget-object v6, v0, LU/L;->e:LU/F;

    .line 20
    .line 21
    iget v7, v1, LU/z;->b:I

    .line 22
    .line 23
    iget-object v8, v1, LU/z;->a:LU/A;

    .line 24
    .line 25
    if-nez p2, :cond_4

    .line 26
    .line 27
    iget-boolean v9, v0, LU/L;->b:Z

    .line 28
    .line 29
    if-eqz v9, :cond_4

    .line 30
    .line 31
    iput-object v1, v0, LU/L;->c:LU/z;

    .line 32
    .line 33
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1}, LM0/g;->e()Loi/l;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    move-object v2, v0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object v2, v4

    .line 46
    :goto_0
    invoke-static {v1}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    :try_start_0
    iget-object v0, v5, LW/h0;->b:LI/n;

    .line 51
    .line 52
    iget-object v0, v0, LI/n;->b:Lz0/C0;

    .line 53
    .line 54
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Ljava/lang/Number;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    cmpg-float v0, v0, v3

    .line 65
    .line 66
    if-nez v0, :cond_1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    if-eqz v8, :cond_3

    .line 70
    .line 71
    iget v0, v8, LU/A;->a:I

    .line 72
    .line 73
    iget-object v8, v6, LU/F;->a:Lz0/A0;

    .line 74
    .line 75
    invoke-virtual {v8}, Lz0/q1;->p()I

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-ne v0, v8, :cond_3

    .line 80
    .line 81
    iget-object v0, v6, LU/F;->b:Lz0/A0;

    .line 82
    .line 83
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-ne v7, v0, :cond_3

    .line 88
    .line 89
    iget-object v0, v5, LW/h0;->a:LNj/J0;

    .line 90
    .line 91
    if-eqz v0, :cond_2

    .line 92
    .line 93
    invoke-virtual {v0, v4}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    new-instance v0, LI/n;

    .line 97
    .line 98
    sget-object v6, LI/i1;->a:LI/T0;

    .line 99
    .line 100
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    const/16 v7, 0x3c

    .line 105
    .line 106
    invoke-direct {v0, v6, v3, v4, v7}, LI/n;-><init>(LI/S0;Ljava/lang/Object;LI/s;I)V

    .line 107
    .line 108
    .line 109
    iput-object v0, v5, LW/h0;->b:LI/n;

    .line 110
    .line 111
    :cond_3
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    .line 113
    invoke-static {v1, v9, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    invoke-static {v1, v9, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 119
    .line 120
    .line 121
    throw v0

    .line 122
    :cond_4
    const/4 v9, 0x1

    .line 123
    if-eqz p2, :cond_5

    .line 124
    .line 125
    iput-boolean v9, v0, LU/L;->b:Z

    .line 126
    .line 127
    :cond_5
    if-eqz v8, :cond_6

    .line 128
    .line 129
    iget v11, v8, LU/A;->a:I

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_6
    const/4 v11, 0x0

    .line 133
    :goto_2
    if-nez v11, :cond_8

    .line 134
    .line 135
    if-eqz v7, :cond_7

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_7
    const/4 v11, 0x0

    .line 139
    goto :goto_4

    .line 140
    :cond_8
    :goto_3
    move v11, v9

    .line 141
    :goto_4
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    iget-object v12, v0, LU/L;->u:Lz0/C0;

    .line 146
    .line 147
    invoke-virtual {v12, v11}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-boolean v11, v1, LU/z;->c:Z

    .line 151
    .line 152
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 153
    .line 154
    .line 155
    move-result-object v11

    .line 156
    iget-object v12, v0, LU/L;->t:Lz0/C0;

    .line 157
    .line 158
    invoke-virtual {v12, v11}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    iget v11, v0, LU/L;->h:F

    .line 162
    .line 163
    iget v12, v1, LU/z;->d:F

    .line 164
    .line 165
    sub-float/2addr v11, v12

    .line 166
    iput v11, v0, LU/L;->h:F

    .line 167
    .line 168
    iget-object v11, v0, LU/L;->f:Lz0/C0;

    .line 169
    .line 170
    invoke-virtual {v11, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    const-string v11, "scrollOffset should be non-negative"

    .line 174
    .line 175
    if-eqz p3, :cond_b

    .line 176
    .line 177
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    int-to-float v0, v7

    .line 181
    cmpl-float v0, v0, v3

    .line 182
    .line 183
    if-ltz v0, :cond_9

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_9
    const/4 v9, 0x0

    .line 187
    :goto_5
    if-nez v9, :cond_a

    .line 188
    .line 189
    invoke-static {v11}, LR/d;->c(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    :cond_a
    iget-object v0, v6, LU/F;->b:Lz0/A0;

    .line 193
    .line 194
    invoke-virtual {v0, v7}, Lz0/q1;->f(I)V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_c

    .line 198
    .line 199
    :cond_b
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    check-cast v12, LU/A;

    .line 204
    .line 205
    invoke-static {v2}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    check-cast v2, LU/A;

    .line 210
    .line 211
    const-wide/16 v13, -0x1

    .line 212
    .line 213
    if-eqz v12, :cond_c

    .line 214
    .line 215
    iget v12, v12, LU/A;->a:I

    .line 216
    .line 217
    move-object/from16 v16, v11

    .line 218
    .line 219
    int-to-long v10, v12

    .line 220
    goto :goto_6

    .line 221
    :cond_c
    move-object/from16 v16, v11

    .line 222
    .line 223
    move-wide v10, v13

    .line 224
    :goto_6
    const-string v12, "firstVisibleItem:index"

    .line 225
    .line 226
    invoke-static {v12, v10, v11}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 227
    .line 228
    .line 229
    if-eqz v2, :cond_d

    .line 230
    .line 231
    iget v2, v2, LU/A;->a:I

    .line 232
    .line 233
    int-to-long v13, v2

    .line 234
    :cond_d
    const-string v2, "lastVisibleItem:index"

    .line 235
    .line 236
    invoke-static {v2, v13, v14}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    if-eqz v8, :cond_e

    .line 243
    .line 244
    iget-object v2, v8, LU/A;->k:Ljava/lang/Object;

    .line 245
    .line 246
    goto :goto_7

    .line 247
    :cond_e
    move-object v2, v4

    .line 248
    :goto_7
    iput-object v2, v6, LU/F;->d:Ljava/lang/Object;

    .line 249
    .line 250
    iget-boolean v2, v6, LU/F;->c:Z

    .line 251
    .line 252
    iget v10, v1, LU/z;->n:I

    .line 253
    .line 254
    if-nez v2, :cond_f

    .line 255
    .line 256
    if-lez v10, :cond_13

    .line 257
    .line 258
    :cond_f
    iput-boolean v9, v6, LU/F;->c:Z

    .line 259
    .line 260
    int-to-float v2, v7

    .line 261
    cmpl-float v2, v2, v3

    .line 262
    .line 263
    if-ltz v2, :cond_10

    .line 264
    .line 265
    move v2, v9

    .line 266
    goto :goto_8

    .line 267
    :cond_10
    const/4 v2, 0x0

    .line 268
    :goto_8
    if-nez v2, :cond_11

    .line 269
    .line 270
    invoke-static/range {v16 .. v16}, LR/d;->c(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    :cond_11
    if-eqz v8, :cond_12

    .line 274
    .line 275
    iget v2, v8, LU/A;->a:I

    .line 276
    .line 277
    goto :goto_9

    .line 278
    :cond_12
    const/4 v2, 0x0

    .line 279
    :goto_9
    invoke-virtual {v6, v2, v7}, LU/F;->a(II)V

    .line 280
    .line 281
    .line 282
    :cond_13
    iget-boolean v2, v0, LU/L;->j:Z

    .line 283
    .line 284
    if-eqz v2, :cond_1a

    .line 285
    .line 286
    iget-object v2, v0, LU/L;->a:LU/a;

    .line 287
    .line 288
    iget v6, v2, LU/a;->a:I

    .line 289
    .line 290
    iget-boolean v7, v2, LU/a;->c:Z

    .line 291
    .line 292
    const/4 v8, -0x1

    .line 293
    if-eq v6, v8, :cond_15

    .line 294
    .line 295
    invoke-virtual {v1}, LU/z;->h()Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object v11

    .line 299
    check-cast v11, Ljava/util/Collection;

    .line 300
    .line 301
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 302
    .line 303
    .line 304
    move-result v11

    .line 305
    if-nez v11, :cond_15

    .line 306
    .line 307
    invoke-static {v1, v7}, LU/a;->a(LU/w;Z)I

    .line 308
    .line 309
    .line 310
    move-result v7

    .line 311
    if-eq v6, v7, :cond_15

    .line 312
    .line 313
    iput v8, v2, LU/a;->a:I

    .line 314
    .line 315
    iget-object v6, v2, LU/a;->b:LW/f0$b;

    .line 316
    .line 317
    if-eqz v6, :cond_14

    .line 318
    .line 319
    invoke-interface {v6}, LW/f0$b;->cancel()V

    .line 320
    .line 321
    .line 322
    :cond_14
    iput-object v4, v2, LU/a;->b:LW/f0$b;

    .line 323
    .line 324
    :cond_15
    iget v6, v2, LU/a;->d:I

    .line 325
    .line 326
    if-eq v6, v8, :cond_19

    .line 327
    .line 328
    iget v7, v2, LU/a;->e:F

    .line 329
    .line 330
    cmpg-float v7, v7, v3

    .line 331
    .line 332
    if-nez v7, :cond_16

    .line 333
    .line 334
    goto :goto_b

    .line 335
    :cond_16
    if-eq v6, v10, :cond_19

    .line 336
    .line 337
    invoke-virtual {v1}, LU/z;->h()Ljava/util/List;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    check-cast v6, Ljava/util/Collection;

    .line 342
    .line 343
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 344
    .line 345
    .line 346
    move-result v6

    .line 347
    if-nez v6, :cond_19

    .line 348
    .line 349
    iget v6, v2, LU/a;->e:F

    .line 350
    .line 351
    cmpg-float v3, v6, v3

    .line 352
    .line 353
    if-gez v3, :cond_17

    .line 354
    .line 355
    goto :goto_a

    .line 356
    :cond_17
    const/4 v9, 0x0

    .line 357
    :goto_a
    invoke-static {v1, v9}, LU/a;->a(LU/w;Z)I

    .line 358
    .line 359
    .line 360
    move-result v12

    .line 361
    if-ltz v12, :cond_19

    .line 362
    .line 363
    if-ge v12, v10, :cond_19

    .line 364
    .line 365
    iput v12, v2, LU/a;->a:I

    .line 366
    .line 367
    iget-object v0, v0, LU/L;->q:LU/J;

    .line 368
    .line 369
    iget-object v0, v0, LU/J;->a:LU/L;

    .line 370
    .line 371
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    if-eqz v3, :cond_18

    .line 376
    .line 377
    invoke-virtual {v3}, LM0/g;->e()Loi/l;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    :cond_18
    invoke-static {v3}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    :try_start_1
    iget-object v7, v0, LU/L;->f:Lz0/C0;

    .line 386
    .line 387
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v7

    .line 391
    check-cast v7, LU/z;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 392
    .line 393
    invoke-static {v3, v6, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 394
    .line 395
    .line 396
    iget-wide v13, v7, LU/z;->j:J

    .line 397
    .line 398
    iget-boolean v15, v0, LU/L;->d:Z

    .line 399
    .line 400
    new-instance v3, LK/f1;

    .line 401
    .line 402
    invoke-direct {v3, v12, v7}, LK/f1;-><init>(ILU/z;)V

    .line 403
    .line 404
    .line 405
    iget-object v11, v0, LU/L;->p:LW/f0;

    .line 406
    .line 407
    move-object/from16 v16, v3

    .line 408
    .line 409
    invoke-virtual/range {v11 .. v16}, LW/f0;->a(IJZLoi/l;)LW/f0$b;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    iput-object v0, v2, LU/a;->b:LW/f0$b;

    .line 414
    .line 415
    goto :goto_b

    .line 416
    :catchall_1
    move-exception v0

    .line 417
    invoke-static {v3, v6, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 418
    .line 419
    .line 420
    throw v0

    .line 421
    :cond_19
    :goto_b
    iput v10, v2, LU/a;->d:I

    .line 422
    .line 423
    :cond_1a
    :goto_c
    if-eqz p2, :cond_1b

    .line 424
    .line 425
    iget-object v0, v1, LU/z;->i:LO1/c;

    .line 426
    .line 427
    iget-object v2, v1, LU/z;->h:LNj/G;

    .line 428
    .line 429
    iget v1, v1, LU/z;->f:F

    .line 430
    .line 431
    invoke-virtual {v5, v1, v0, v2}, LW/h0;->a(FLO1/c;LNj/G;)V

    .line 432
    .line 433
    .line 434
    :cond_1b
    return-void
.end method

.method public final h()I
    .locals 0

    .line 1
    iget-object p0, p0, LU/L;->e:LU/F;

    .line 2
    .line 3
    iget-object p0, p0, LU/F;->a:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final i()I
    .locals 0

    .line 1
    iget-object p0, p0, LU/L;->e:LU/F;

    .line 2
    .line 3
    iget-object p0, p0, LU/F;->b:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final j()LU/w;
    .locals 0

    .line 1
    iget-object p0, p0, LU/L;->f:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU/w;

    .line 8
    .line 9
    return-object p0
.end method

.method public final k(II)V
    .locals 4

    .line 1
    iget-object v0, p0, LU/L;->i:LO/D;

    .line 2
    .line 3
    invoke-virtual {v0}, LO/D;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LU/L;->f:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LU/z;

    .line 16
    .line 17
    iget-object v0, v0, LU/z;->h:LNj/G;

    .line 18
    .line 19
    new-instance v1, LU/L$a;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v1, p0, v2}, LU/L$a;-><init>(LU/L;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x3

    .line 26
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, p1, p2, v0}, LU/L;->l(IIZ)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final l(IIZ)V
    .locals 4

    .line 1
    iget-object v0, p0, LU/L;->e:LU/F;

    .line 2
    .line 3
    iget-object v1, v0, LU/F;->a:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    iget-object v1, v0, LU/F;->b:Lz0/A0;

    .line 13
    .line 14
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eq v1, p2, :cond_1

    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, LU/L;->n:LW/A;

    .line 21
    .line 22
    invoke-virtual {v1}, LW/A;->e()V

    .line 23
    .line 24
    .line 25
    iput-object v2, v1, LW/A;->b:LW/N;

    .line 26
    .line 27
    const/4 v3, -0x1

    .line 28
    iput v3, v1, LW/A;->c:I

    .line 29
    .line 30
    :cond_1
    invoke-virtual {v0, p1, p2}, LU/F;->a(II)V

    .line 31
    .line 32
    .line 33
    iput-object v2, v0, LU/F;->d:Ljava/lang/Object;

    .line 34
    .line 35
    if-eqz p3, :cond_3

    .line 36
    .line 37
    iget-object p0, p0, LU/L;->k:Lo1/E;

    .line 38
    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lo1/E;->f()V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void

    .line 45
    :cond_3
    iget-object p0, p0, LU/L;->s:Lz0/t0;

    .line 46
    .line 47
    invoke-static {p0}, LW/B0;->b(Lz0/t0;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
