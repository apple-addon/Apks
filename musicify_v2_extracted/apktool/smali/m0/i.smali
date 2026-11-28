.class public final Lm0/i;
.super Lm0/g;
.source "MusicApp"

# interfaces
.implements Lo1/h;


# instance fields
.field public Q:Ll0/m1;

.field public T:Lm0/q;

.field public U:Ll0/l1;

.field public V:Z

.field public final W:Lz0/C0;

.field public final X:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LU0/c;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public final Y:LK/M0;

.field public Z:LNj/J0;


# direct methods
.method public constructor <init>(Ll0/m1;Lm0/q;Ll0/l1;Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct {v0}, Lo1/m;-><init>()V

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p1

    .line 7
    .line 8
    iput-object v1, v0, Lm0/i;->Q:Ll0/m1;

    .line 9
    .line 10
    move-object/from16 v1, p2

    .line 11
    .line 12
    iput-object v1, v0, Lm0/i;->T:Lm0/q;

    .line 13
    .line 14
    move-object/from16 v1, p3

    .line 15
    .line 16
    iput-object v1, v0, Lm0/i;->U:Ll0/l1;

    .line 17
    .line 18
    move/from16 v1, p4

    .line 19
    .line 20
    iput-boolean v1, v0, Lm0/i;->V:Z

    .line 21
    .line 22
    new-instance v1, LO1/l;

    .line 23
    .line 24
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    invoke-direct {v1, v2, v3}, LO1/l;-><init>(J)V

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, v0, Lm0/i;->W:Lz0/C0;

    .line 34
    .line 35
    new-instance v2, LI/c;

    .line 36
    .line 37
    iget-object v3, v0, Lm0/i;->Q:Ll0/m1;

    .line 38
    .line 39
    iget-object v4, v0, Lm0/i;->T:Lm0/q;

    .line 40
    .line 41
    iget-object v5, v0, Lm0/i;->U:Ll0/l1;

    .line 42
    .line 43
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, LO1/l;

    .line 48
    .line 49
    iget-wide v6, v1, LO1/l;->a:J

    .line 50
    .line 51
    invoke-static {v3, v4, v5, v6, v7}, Lm0/f;->a(Ll0/m1;Lm0/q;Ll0/l1;J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    new-instance v1, LU0/c;

    .line 56
    .line 57
    invoke-direct {v1, v3, v4}, LU0/c;-><init>(J)V

    .line 58
    .line 59
    .line 60
    sget-object v3, Lp0/X;->b:LI/T0;

    .line 61
    .line 62
    sget-wide v4, Lp0/X;->c:J

    .line 63
    .line 64
    new-instance v6, LU0/c;

    .line 65
    .line 66
    invoke-direct {v6, v4, v5}, LU0/c;-><init>(J)V

    .line 67
    .line 68
    .line 69
    const/16 v4, 0x8

    .line 70
    .line 71
    invoke-direct {v2, v1, v3, v6, v4}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    iput-object v2, v0, Lm0/i;->X:LI/c;

    .line 75
    .line 76
    new-instance v7, LK/M0;

    .line 77
    .line 78
    new-instance v8, Lbb/a;

    .line 79
    .line 80
    const/4 v1, 0x4

    .line 81
    invoke-direct {v8, v0, v1}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    new-instance v9, LS/Q;

    .line 85
    .line 86
    const/4 v1, 0x5

    .line 87
    invoke-direct {v9, v0, v1}, LS/Q;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    sget-object v1, LK/N0;->a:Lw1/K;

    .line 91
    .line 92
    sget-object v17, LK/e1;->a:LK/e1;

    .line 93
    .line 94
    const/high16 v15, 0x7fc00000    # Float.NaN

    .line 95
    .line 96
    const/16 v16, 0x1

    .line 97
    .line 98
    const/high16 v10, 0x7fc00000    # Float.NaN

    .line 99
    .line 100
    const/4 v11, 0x1

    .line 101
    const-wide v12, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    const/high16 v14, 0x7fc00000    # Float.NaN

    .line 107
    .line 108
    invoke-direct/range {v7 .. v17}, LK/M0;-><init>(Loi/l;Loi/l;FZJFFZLK/c1;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v7}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 112
    .line 113
    .line 114
    iput-object v7, v0, Lm0/i;->Y:LK/M0;

    .line 115
    .line 116
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lm0/i;->Y:LK/M0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK/M0;->I0(Lw1/L;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i(Lo1/H;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lo1/H;->Z1()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lm0/i;->Y:LK/M0;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LK/M0;->i(Lo1/H;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final j2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm0/i;->v2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lm0/i;->Y:LK/M0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK/M0;->m(Lo1/d0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u2(Ll0/m1;Lm0/q;Ll0/l1;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lm0/i;->Q:Ll0/m1;

    .line 2
    .line 3
    iget-object v1, p0, Lm0/i;->T:Lm0/q;

    .line 4
    .line 5
    iget-object v2, p0, Lm0/i;->U:Ll0/l1;

    .line 6
    .line 7
    iget-boolean v3, p0, Lm0/i;->V:Z

    .line 8
    .line 9
    iput-object p1, p0, Lm0/i;->Q:Ll0/m1;

    .line 10
    .line 11
    iput-object p2, p0, Lm0/i;->T:Lm0/q;

    .line 12
    .line 13
    iput-object p3, p0, Lm0/i;->U:Ll0/l1;

    .line 14
    .line 15
    iput-boolean p4, p0, Lm0/i;->V:Z

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    if-eq p4, v3, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-void

    .line 39
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lm0/i;->v2()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final v2()V
    .locals 4

    .line 1
    iget-object v0, p0, Lm0/i;->Z:LNj/J0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Lm0/i;->Z:LNj/J0;

    .line 10
    .line 11
    sget-object v0, LK/N0;->a:Lw1/K;

    .line 12
    .line 13
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Lm0/i$a;

    .line 18
    .line 19
    invoke-direct {v2, p0, v1}, Lm0/i$a;-><init>(Lm0/i;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x3

    .line 23
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lm0/i;->Z:LNj/J0;

    .line 28
    .line 29
    return-void
.end method
