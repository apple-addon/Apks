.class public final Lo1/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/j;
.implements Lm1/C0;
.implements Lo1/r0;
.implements Lm1/G;
.implements Lw1/s;
.implements Lo1/g;
.implements Lo1/q0$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/E$d;,
        Lo1/E$e;,
        Lo1/E$f;,
        Lo1/E$g;
    }
.end annotation


# static fields
.field public static final u0:Lo1/E$c;

.field public static final v0:Lo1/E$a;

.field public static final w0:Lo1/E$b;

.field public static final x0:Lo1/D;


# instance fields
.field public H:Lo1/E;

.field public L:Landroidx/compose/ui/platform/a;

.field public M:LR1/s;

.field public Q:I

.field public T:Z

.field public U:Z

.field public V:Lw1/q;

.field public W:Z

.field public final X:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/E;",
            ">;"
        }
    .end annotation
.end field

.field public Y:Z

.field public Z:Lm1/a0;

.field public final a:Z

.field public a0:Lo1/x;

.field public b:I

.field public b0:LO1/c;

.field public c:Z

.field public c0:LO1/n;

.field public d:J

.field public d0:Lp1/p1;

.field public e:J

.field public e0:Lz0/G;

.field public f:J

.field public f0:Lo1/E$f;

.field public g:Z

.field public g0:Lo1/E$f;

.field public h:Z

.field public h0:Z

.field public final i0:Lo1/b0;

.field public j:Lo1/E;

.field public final j0:Lo1/J;

.field public k:I

.field public k0:Lm1/P;

.field public final l:Lo1/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo1/a0<",
            "Lo1/E;",
            ">;"
        }
    .end annotation
.end field

.field public l0:Lo1/d0;

.field public m0:Z

.field public n0:LO0/i;

.field public o0:LO0/i;

.field public p0:LR1/b$e;

.field public q0:LR1/b$f;

.field public r0:Z

.field public s0:I

.field public t0:Z

.field public x:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/E;",
            ">;"
        }
    .end annotation
.end field

.field public y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo1/E$c;

    .line 2
    .line 3
    const-string v1, "Undefined intrinsics block and it is required"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lo1/E$e;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lo1/E;->u0:Lo1/E$c;

    .line 9
    .line 10
    sget-object v0, Lo1/E$a;->a:Lo1/E$a;

    .line 11
    .line 12
    sput-object v0, Lo1/E;->v0:Lo1/E$a;

    .line 13
    .line 14
    new-instance v0, Lo1/E$b;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lo1/E;->w0:Lo1/E$b;

    .line 20
    .line 21
    new-instance v0, Lo1/D;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lo1/E;->x0:Lo1/D;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x3

    .line 1
    invoke-direct {p0, v0}, Lo1/E;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    const/4 v0, 0x1

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    move p1, v0

    .line 2
    :goto_0
    sget-object v1, Lw1/v;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result v0

    .line 3
    invoke-direct {p0, p1, v0}, Lo1/E;-><init>(ZI)V

    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 4

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-boolean p1, p0, Lo1/E;->a:Z

    .line 6
    iput p2, p0, Lo1/E;->b:I

    const-wide p1, 0x7fffffff7fffffffL

    .line 7
    iput-wide p1, p0, Lo1/E;->d:J

    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Lo1/E;->e:J

    .line 9
    iput-wide p1, p0, Lo1/E;->f:J

    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lo1/E;->g:Z

    .line 11
    new-instance p2, Lo1/a0;

    .line 12
    new-instance v0, LB0/c;

    const/16 v1, 0x10

    new-array v2, v1, [Lo1/E;

    const/4 v3, 0x0

    invoke-direct {v0, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 13
    new-instance v2, Lo1/E$h;

    invoke-direct {v2, p0}, Lo1/E$h;-><init>(Lo1/E;)V

    invoke-direct {p2, v0, v2}, Lo1/a0;-><init>(LB0/c;Lo1/E$h;)V

    iput-object p2, p0, Lo1/E;->l:Lo1/a0;

    .line 14
    new-instance p2, LB0/c;

    new-array v0, v1, [Lo1/E;

    invoke-direct {p2, v3, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 15
    iput-object p2, p0, Lo1/E;->X:LB0/c;

    .line 16
    iput-boolean p1, p0, Lo1/E;->Y:Z

    .line 17
    sget-object p2, Lo1/E;->u0:Lo1/E$c;

    iput-object p2, p0, Lo1/E;->Z:Lm1/a0;

    .line 18
    sget-object p2, Lo1/I;->a:LO1/d;

    .line 19
    iput-object p2, p0, Lo1/E;->b0:LO1/c;

    .line 20
    sget-object p2, LO1/n;->Ltr:LO1/n;

    iput-object p2, p0, Lo1/E;->c0:LO1/n;

    .line 21
    sget-object p2, Lo1/E;->w0:Lo1/E$b;

    iput-object p2, p0, Lo1/E;->d0:Lp1/p1;

    .line 22
    sget-object p2, Lz0/G;->S:Lz0/G$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    sget-object p2, Lz0/G$a;->b:LH0/l;

    .line 24
    iput-object p2, p0, Lo1/E;->e0:Lz0/G;

    .line 25
    sget-object p2, Lo1/E$f;->NotUsed:Lo1/E$f;

    iput-object p2, p0, Lo1/E;->f0:Lo1/E$f;

    .line 26
    iput-object p2, p0, Lo1/E;->g0:Lo1/E$f;

    .line 27
    new-instance p2, Lo1/b0;

    invoke-direct {p2, p0}, Lo1/b0;-><init>(Lo1/E;)V

    iput-object p2, p0, Lo1/E;->i0:Lo1/b0;

    .line 28
    new-instance p2, Lo1/J;

    invoke-direct {p2, p0}, Lo1/J;-><init>(Lo1/E;)V

    iput-object p2, p0, Lo1/E;->j0:Lo1/J;

    .line 29
    iput-boolean p1, p0, Lo1/E;->m0:Z

    .line 30
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    iput-object p1, p0, Lo1/E;->n0:LO0/i;

    return-void
.end method

.method public static Z(Lo1/E;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/J;->p:Lo1/T;

    .line 4
    .line 5
    iget-boolean v1, v0, Lo1/T;->k:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-wide v0, v0, Lm1/y0;->d:J

    .line 10
    .line 11
    new-instance v2, LO1/a;

    .line 12
    .line 13
    invoke-direct {v2, v0, v1}, LO1/a;-><init>(J)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0, v2}, Lo1/E;->Y(LO1/a;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public static e0(Lo1/E;ZI)V
    .locals 4

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move p1, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move v0, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move v0, v1

    .line 15
    :goto_0
    and-int/lit8 p2, p2, 0x4

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    move v1, v2

    .line 20
    :cond_2
    iget-object p2, p0, Lo1/E;->j:Lo1/E;

    .line 21
    .line 22
    if-eqz p2, :cond_3

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_3
    const-string p2, "Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope"

    .line 26
    .line 27
    invoke-static {p2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :goto_1
    iget-object p2, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 31
    .line 32
    if-nez p2, :cond_4

    .line 33
    .line 34
    goto :goto_4

    .line 35
    :cond_4
    iget-boolean v3, p0, Lo1/E;->T:Z

    .line 36
    .line 37
    if-nez v3, :cond_b

    .line 38
    .line 39
    iget-boolean v3, p0, Lo1/E;->a:Z

    .line 40
    .line 41
    if-nez v3, :cond_b

    .line 42
    .line 43
    invoke-virtual {p2, p0, v2, p1, v0}, Landroidx/compose/ui/platform/a;->D(Lo1/E;ZZZ)V

    .line 44
    .line 45
    .line 46
    if-eqz v1, :cond_b

    .line 47
    .line 48
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 49
    .line 50
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 51
    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 56
    .line 57
    iget-object p2, p0, Lo1/J;->a:Lo1/E;

    .line 58
    .line 59
    invoke-virtual {p2}, Lo1/E;->H()Lo1/E;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 64
    .line 65
    iget-object p0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 66
    .line 67
    if-eqz p2, :cond_b

    .line 68
    .line 69
    sget-object v0, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 70
    .line 71
    if-eq p0, v0, :cond_b

    .line 72
    .line 73
    :goto_2
    iget-object v0, p2, Lo1/E;->f0:Lo1/E$f;

    .line 74
    .line 75
    if-ne v0, p0, :cond_6

    .line 76
    .line 77
    invoke-virtual {p2}, Lo1/E;->H()Lo1/E;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-nez v0, :cond_5

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_5
    move-object p2, v0

    .line 85
    goto :goto_2

    .line 86
    :cond_6
    :goto_3
    sget-object v0, Lo1/O$b;->b:[I

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    aget p0, v0, p0

    .line 93
    .line 94
    if-eq p0, v2, :cond_9

    .line 95
    .line 96
    const/4 v0, 0x2

    .line 97
    if-ne p0, v0, :cond_8

    .line 98
    .line 99
    iget-object p0, p2, Lo1/E;->j:Lo1/E;

    .line 100
    .line 101
    if-eqz p0, :cond_7

    .line 102
    .line 103
    invoke-virtual {p2, p1}, Lo1/E;->d0(Z)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_7
    invoke-virtual {p2, p1}, Lo1/E;->f0(Z)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 112
    .line 113
    const-string p1, "Intrinsics isn\'t used by the parent"

    .line 114
    .line 115
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p0

    .line 119
    :cond_9
    iget-object p0, p2, Lo1/E;->j:Lo1/E;

    .line 120
    .line 121
    const/4 v0, 0x6

    .line 122
    if-eqz p0, :cond_a

    .line 123
    .line 124
    invoke-static {p2, p1, v0}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_a
    invoke-static {p2, p1, v0}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 129
    .line 130
    .line 131
    :cond_b
    :goto_4
    return-void
.end method

.method public static g0(Lo1/E;ZI)V
    .locals 4

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move p1, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move v0, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move v0, v1

    .line 15
    :goto_0
    and-int/lit8 p2, p2, 0x4

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    move p2, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move p2, v1

    .line 22
    :goto_1
    iget-boolean v3, p0, Lo1/E;->T:Z

    .line 23
    .line 24
    if-nez v3, :cond_8

    .line 25
    .line 26
    iget-boolean v3, p0, Lo1/E;->a:Z

    .line 27
    .line 28
    if-nez v3, :cond_8

    .line 29
    .line 30
    iget-object v3, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 31
    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    goto :goto_4

    .line 35
    :cond_3
    invoke-virtual {v3, p0, v1, p1, v0}, Landroidx/compose/ui/platform/a;->D(Lo1/E;ZZZ)V

    .line 36
    .line 37
    .line 38
    if-eqz p2, :cond_8

    .line 39
    .line 40
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 41
    .line 42
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 43
    .line 44
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 45
    .line 46
    iget-object p2, p0, Lo1/J;->a:Lo1/E;

    .line 47
    .line 48
    invoke-virtual {p2}, Lo1/E;->H()Lo1/E;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 53
    .line 54
    iget-object p0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 55
    .line 56
    if-eqz p2, :cond_8

    .line 57
    .line 58
    sget-object v0, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 59
    .line 60
    if-eq p0, v0, :cond_8

    .line 61
    .line 62
    :goto_2
    iget-object v0, p2, Lo1/E;->f0:Lo1/E$f;

    .line 63
    .line 64
    if-ne v0, p0, :cond_5

    .line 65
    .line 66
    invoke-virtual {p2}, Lo1/E;->H()Lo1/E;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-nez v0, :cond_4

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    move-object p2, v0

    .line 74
    goto :goto_2

    .line 75
    :cond_5
    :goto_3
    sget-object v0, Lo1/T$a;->b:[I

    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    aget p0, v0, p0

    .line 82
    .line 83
    if-eq p0, v2, :cond_7

    .line 84
    .line 85
    const/4 v0, 0x2

    .line 86
    if-ne p0, v0, :cond_6

    .line 87
    .line 88
    invoke-virtual {p2, p1}, Lo1/E;->f0(Z)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 93
    .line 94
    const-string p1, "Intrinsics isn\'t used by the parent"

    .line 95
    .line 96
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p0

    .line 100
    :cond_7
    const/4 p0, 0x6

    .line 101
    invoke-static {p2, p1, p0}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 102
    .line 103
    .line 104
    :cond_8
    :goto_4
    return-void
.end method

.method public static h0(Lo1/E;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/J;->d:Lo1/E$d;

    .line 4
    .line 5
    sget-object v1, Lo1/E$g;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    iget-object v2, p0, Lo1/E;->j0:Lo1/J;

    .line 15
    .line 16
    if-ne v0, v1, :cond_4

    .line 17
    .line 18
    iget-boolean v0, v2, Lo1/J;->e:Z

    .line 19
    .line 20
    const/4 v3, 0x6

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-static {p0, v1, v3}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-boolean v0, v2, Lo1/J;->f:Z

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v1}, Lo1/E;->d0(Z)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0}, Lo1/E;->D()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-static {p0, v1, v3}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    invoke-virtual {p0}, Lo1/E;->C()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Lo1/E;->f0(Z)V

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void

    .line 54
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    new-instance v0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v1, "Unexpected state "

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, v2, Lo1/J;->d:Lo1/E$d;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p0
.end method

.method private final t(Lo1/E;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Cannot insert "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, " because it already has a parent or an owner. This tree: "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p0, v1}, Lo1/E;->q(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p0, " Other tree: "

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-object p0, p1, Lo1/E;->H:Lo1/E;

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lo1/E;->q(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method


# virtual methods
.method public final A()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/E;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LB0/c;->n()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final B()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lo1/E;->l:Lo1/a0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/a0;->a:LB0/c;

    .line 4
    .line 5
    invoke-virtual {p0}, LB0/c;->n()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final C()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 4
    .line 5
    iget-boolean p0, p0, Lo1/T;->Y:Z

    .line 6
    .line 7
    return p0
.end method

.method public final D()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 4
    .line 5
    iget-boolean p0, p0, Lo1/T;->X:Z

    .line 6
    .line 7
    return p0
.end method

.method public final E()Lo1/E$f;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/T;->x:Lo1/E$f;

    .line 6
    .line 7
    return-object p0
.end method

.method public final F()Lo1/E$f;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lo1/O;->k:Lo1/E$f;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    sget-object p0, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 14
    .line 15
    return-object p0
.end method

.method public final G()Lo1/x;
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/E;->a0:Lo1/x;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lo1/x;

    .line 6
    .line 7
    iget-object v1, p0, Lo1/E;->Z:Lm1/a0;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Lo1/x;-><init>(Lo1/E;Lm1/a0;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lo1/E;->a0:Lo1/x;

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final H()Lo1/E;
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/E;->H:Lo1/E;

    .line 2
    .line 3
    :goto_0
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lo1/E;->a:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lo1/E;->H:Lo1/E;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-object p0
.end method

.method public final I()I
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 4
    .line 5
    iget p0, p0, Lo1/T;->j:I

    .line 6
    .line 7
    return p0
.end method

.method public final J()LB0/c;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LB0/c<",
            "Lo1/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lo1/E;->Y:Z

    .line 2
    .line 3
    iget-object v1, p0, Lo1/E;->X:LB0/c;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, LB0/c;->o()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v2, v1, LB0/c;->c:I

    .line 15
    .line 16
    invoke-virtual {v1, v2, v0}, LB0/c;->f(ILB0/c;)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lo1/E;->x0:Lo1/D;

    .line 20
    .line 21
    iget-object v2, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 22
    .line 23
    iget v3, v1, LB0/c;->c:I

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-static {v2, v0, v4, v3}, Lla/f0;->I([Ljava/lang/Object;Ljava/util/Comparator;II)V

    .line 27
    .line 28
    .line 29
    iput-boolean v4, p0, Lo1/E;->Y:Z

    .line 30
    .line 31
    :cond_0
    return-object v1
.end method

.method public final K()LB0/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LB0/c<",
            "Lo1/E;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lo1/E;->o0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lo1/E;->k:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lo1/E;->l:Lo1/a0;

    .line 9
    .line 10
    iget-object p0, p0, Lo1/a0;->a:LB0/c;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    iget-object p0, p0, Lo1/E;->x:LB0/c;

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public final L(JLo1/u;IZ)V
    .locals 9

    .line 1
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/b0;->d:Lo1/d0;

    .line 4
    .line 5
    sget-object v1, Lo1/d0;->s0:Lo1/d0$d;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lo1/d0;->j1(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v4

    .line 11
    iget-object v2, p0, Lo1/b0;->d:Lo1/d0;

    .line 12
    .line 13
    sget-object v3, Lo1/d0;->x0:Lo1/d0$a;

    .line 14
    .line 15
    move-object v6, p3

    .line 16
    move v7, p4

    .line 17
    move v8, p5

    .line 18
    invoke-virtual/range {v2 .. v8}, Lo1/d0;->x1(Lo1/d0$e;JLo1/u;IZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final M(ILo1/E;)V
    .locals 2

    .line 1
    iget-object v0, p2, Lo1/E;->H:Lo1/E;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p2, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-direct {p0, p2}, Lo1/E;->t(Lo1/E;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    iput-object p0, p2, Lo1/E;->H:Lo1/E;

    .line 18
    .line 19
    iget-object v0, p0, Lo1/E;->l:Lo1/a0;

    .line 20
    .line 21
    iget-object v1, v0, Lo1/a0;->a:LB0/c;

    .line 22
    .line 23
    invoke-virtual {v1, p1, p2}, LB0/c;->d(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, v0, Lo1/a0;->b:Lo1/E$h;

    .line 27
    .line 28
    invoke-virtual {p1}, Lo1/E$h;->invoke()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lo1/E;->X()V

    .line 32
    .line 33
    .line 34
    iget-boolean p1, p2, Lo1/E;->a:Z

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget p1, p0, Lo1/E;->k:I

    .line 39
    .line 40
    add-int/lit8 p1, p1, 0x1

    .line 41
    .line 42
    iput p1, p0, Lo1/E;->k:I

    .line 43
    .line 44
    :cond_2
    invoke-virtual {p0}, Lo1/E;->R()V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 48
    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    invoke-virtual {p2, p1}, Lo1/E;->n(Landroidx/compose/ui/platform/a;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget-object p1, p2, Lo1/E;->j0:Lo1/J;

    .line 55
    .line 56
    iget p1, p1, Lo1/J;->l:I

    .line 57
    .line 58
    if-lez p1, :cond_4

    .line 59
    .line 60
    iget-object p1, p0, Lo1/E;->j0:Lo1/J;

    .line 61
    .line 62
    iget v0, p1, Lo1/J;->l:I

    .line 63
    .line 64
    add-int/lit8 v0, v0, 0x1

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Lo1/J;->d(I)V

    .line 67
    .line 68
    .line 69
    :cond_4
    iget p1, p2, Lo1/E;->s0:I

    .line 70
    .line 71
    if-lez p1, :cond_5

    .line 72
    .line 73
    iget p1, p0, Lo1/E;->s0:I

    .line 74
    .line 75
    add-int/lit8 p1, p1, 0x1

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Lo1/E;->l0(I)V

    .line 78
    .line 79
    .line 80
    :cond_5
    return-void
.end method

.method public final N()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lo1/E;->m0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 6
    .line 7
    iget-object v1, v0, Lo1/b0;->c:Lo1/v;

    .line 8
    .line 9
    iget-object v0, v0, Lo1/b0;->d:Lo1/d0;

    .line 10
    .line 11
    iget-object v0, v0, Lo1/d0;->V:Lo1/d0;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput-object v2, p0, Lo1/E;->l0:Lo1/d0;

    .line 15
    .line 16
    :goto_0
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_3

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v3, v1, Lo1/d0;->q0:Lo1/p0;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move-object v3, v2

    .line 28
    :goto_1
    if-eqz v3, :cond_1

    .line 29
    .line 30
    iput-object v1, p0, Lo1/E;->l0:Lo1/d0;

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iget-object v1, v1, Lo1/d0;->V:Lo1/d0;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move-object v1, v2

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    :goto_2
    iget-object v0, p0, Lo1/E;->l0:Lo1/d0;

    .line 41
    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    iget-object v1, v0, Lo1/d0;->q0:Lo1/p0;

    .line 45
    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_4
    const-string p0, "layer was not set"

    .line 50
    .line 51
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    throw p0

    .line 56
    :cond_5
    :goto_3
    if-eqz v0, :cond_6

    .line 57
    .line 58
    invoke-virtual {v0}, Lo1/d0;->C1()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_6
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_7

    .line 67
    .line 68
    invoke-virtual {p0}, Lo1/E;->N()V

    .line 69
    .line 70
    .line 71
    :cond_7
    return-void
.end method

.method public final O()V
    .locals 3

    .line 1
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/b0;->d:Lo1/d0;

    .line 4
    .line 5
    iget-object v1, p0, Lo1/b0;->c:Lo1/v;

    .line 6
    .line 7
    :goto_0
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    .line 10
    .line 11
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lo1/C;

    .line 15
    .line 16
    iget-object v2, v0, Lo1/d0;->q0:Lo1/p0;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v2}, Lo1/p0;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, v0, Lo1/d0;->U:Lo1/d0;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 27
    .line 28
    iget-object p0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 29
    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    invoke-interface {p0}, Lo1/p0;->invalidate()V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public final P()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lo1/E;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    iget-object v0, p0, Lo1/E;->j:Lo1/E;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x7

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-static {p0, v1, v2}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_2
    invoke-static {p0, v1, v2}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final Q()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lo1/E;->W:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 7
    .line 8
    iget-object v0, v0, Lo1/b0;->b:Lo1/b0$b;

    .line 9
    .line 10
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object v0, p0, Lo1/E;->o0:LO0/i;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    :goto_0
    iput-boolean v1, p0, Lo1/E;->U:Z

    .line 21
    .line 22
    return-void

    .line 23
    :cond_2
    iget-object v0, p0, Lo1/E;->V:Lw1/q;

    .line 24
    .line 25
    iput-boolean v1, p0, Lo1/E;->W:Z

    .line 26
    .line 27
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 28
    .line 29
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v2, Lw1/q;

    .line 33
    .line 34
    invoke-direct {v2}, Lw1/q;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v2, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-static {p0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v2}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Lo1/F;

    .line 48
    .line 49
    invoke-direct {v3, p0, v1}, Lo1/F;-><init>(Lo1/E;Lkotlin/jvm/internal/F;)V

    .line 50
    .line 51
    .line 52
    iget-object v4, v2, Lo1/A0;->d:Lo1/z0;

    .line 53
    .line 54
    iget-object v2, v2, Lo1/A0;->a:LM0/t;

    .line 55
    .line 56
    invoke-virtual {v2, p0, v4, v3}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    iput-boolean v2, p0, Lo1/E;->W:Z

    .line 61
    .line 62
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v1, Lw1/q;

    .line 65
    .line 66
    iput-object v1, p0, Lo1/E;->V:Lw1/q;

    .line 67
    .line 68
    iput-boolean v2, p0, Lo1/E;->U:Z

    .line 69
    .line 70
    invoke-static {p0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-interface {v1}, Lo1/q0;->getSemanticsOwner()Lw1/B;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget-object v3, v3, Lw1/B;->d:LF/H;

    .line 79
    .line 80
    iget-object v4, v3, LF/P;->a:[Ljava/lang/Object;

    .line 81
    .line 82
    iget v3, v3, LF/P;->b:I

    .line 83
    .line 84
    :goto_1
    if-ge v2, v3, :cond_3

    .line 85
    .line 86
    aget-object v5, v4, v2

    .line 87
    .line 88
    check-cast v5, Lw1/t;

    .line 89
    .line 90
    invoke-interface {v5, p0, v0}, Lw1/t;->b(Lo1/E;Lw1/q;)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    check-cast v1, Landroidx/compose/ui/platform/a;

    .line 97
    .line 98
    invoke-virtual {v1}, Landroidx/compose/ui/platform/a;->F()V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final R()V
    .locals 1

    .line 1
    iget v0, p0, Lo1/E;->k:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lo1/E;->y:Z

    .line 7
    .line 8
    :cond_0
    iget-boolean v0, p0, Lo1/E;->a:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lo1/E;->H:Lo1/E;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lo1/E;->R()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final S()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lo1/O;->T:Lo1/O$a;

    .line 8
    .line 9
    sget-object v0, Lo1/O$a;->IsNotPlaced:Lo1/O$a;

    .line 10
    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public final T()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 2
    .line 3
    sget-object v1, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lo1/E;->p()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 11
    .line 12
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    const/4 v1, 0x0

    .line 19
    :try_start_0
    iput-boolean v0, p0, Lo1/O;->g:Z

    .line 20
    .line 21
    iget-boolean v2, p0, Lo1/O;->x:Z

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    const-string v2, "replace() called on item that was not placed"

    .line 26
    .line 27
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_0
    iput-boolean v1, p0, Lo1/O;->e0:Z

    .line 34
    .line 35
    iget-object v2, p0, Lo1/O;->T:Lo1/O$a;

    .line 36
    .line 37
    sget-object v3, Lo1/O$a;->IsNotPlaced:Lo1/O$a;

    .line 38
    .line 39
    if-eq v2, v3, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v0, v1

    .line 43
    :goto_1
    iget-wide v2, p0, Lo1/O;->L:J

    .line 44
    .line 45
    iget-object v4, p0, Lo1/O;->M:Loi/l;

    .line 46
    .line 47
    iget-object v5, p0, Lo1/O;->Q:LY0/e;

    .line 48
    .line 49
    invoke-virtual {p0, v2, v3, v5, v4}, Lo1/O;->w0(JLY0/e;Loi/l;)V

    .line 50
    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    iget-boolean v0, p0, Lo1/O;->e0:Z

    .line 55
    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 59
    .line 60
    iget-object v0, v0, Lo1/J;->a:Lo1/E;

    .line 61
    .line 62
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lo1/E;->d0(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    :cond_3
    iput-boolean v1, p0, Lo1/O;->g:Z

    .line 72
    .line 73
    return-void

    .line 74
    :goto_2
    iput-boolean v1, p0, Lo1/O;->g:Z

    .line 75
    .line 76
    throw v0
.end method

.method public final U(III)V
    .locals 5

    .line 1
    if-ne p1, p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    if-ge v0, p3, :cond_3

    .line 6
    .line 7
    if-le p1, p2, :cond_1

    .line 8
    .line 9
    add-int v1, p1, v0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_1
    move v1, p1

    .line 13
    :goto_1
    if-le p1, p2, :cond_2

    .line 14
    .line 15
    add-int v2, p2, v0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_2
    add-int v2, p2, p3

    .line 19
    .line 20
    add-int/lit8 v2, v2, -0x2

    .line 21
    .line 22
    :goto_2
    iget-object v3, p0, Lo1/E;->l:Lo1/a0;

    .line 23
    .line 24
    iget-object v4, v3, Lo1/a0;->a:LB0/c;

    .line 25
    .line 26
    invoke-virtual {v4, v1}, LB0/c;->t(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v4, v3, Lo1/a0;->b:Lo1/E$h;

    .line 31
    .line 32
    invoke-virtual {v4}, Lo1/E$h;->invoke()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    check-cast v1, Lo1/E;

    .line 36
    .line 37
    iget-object v3, v3, Lo1/a0;->a:LB0/c;

    .line 38
    .line 39
    invoke-virtual {v3, v2, v1}, LB0/c;->d(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4}, Lo1/E$h;->invoke()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    invoke-virtual {p0}, Lo1/E;->X()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lo1/E;->R()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final V(Lo1/E;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget v0, v0, Lo1/J;->l:I

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 8
    .line 9
    iget v1, v0, Lo1/J;->l:I

    .line 10
    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lo1/J;->d(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lo1/E;->r()V

    .line 21
    .line 22
    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    iput-object v0, p1, Lo1/E;->H:Lo1/E;

    .line 25
    .line 26
    iget v1, p1, Lo1/E;->s0:I

    .line 27
    .line 28
    if-lez v1, :cond_2

    .line 29
    .line 30
    iget v1, p0, Lo1/E;->s0:I

    .line 31
    .line 32
    add-int/lit8 v1, v1, -0x1

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lo1/E;->l0(I)V

    .line 35
    .line 36
    .line 37
    :cond_2
    iget-object v1, p1, Lo1/E;->i0:Lo1/b0;

    .line 38
    .line 39
    iget-object v1, v1, Lo1/b0;->d:Lo1/d0;

    .line 40
    .line 41
    iput-object v0, v1, Lo1/d0;->V:Lo1/d0;

    .line 42
    .line 43
    iget-boolean v1, p1, Lo1/E;->a:Z

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget v1, p0, Lo1/E;->k:I

    .line 48
    .line 49
    add-int/lit8 v1, v1, -0x1

    .line 50
    .line 51
    iput v1, p0, Lo1/E;->k:I

    .line 52
    .line 53
    iget-object p1, p1, Lo1/E;->l:Lo1/a0;

    .line 54
    .line 55
    iget-object p1, p1, Lo1/a0;->a:LB0/c;

    .line 56
    .line 57
    iget-object v1, p1, LB0/c;->a:[Ljava/lang/Object;

    .line 58
    .line 59
    iget p1, p1, LB0/c;->c:I

    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    :goto_0
    if-ge v2, p1, :cond_3

    .line 63
    .line 64
    aget-object v3, v1, v2

    .line 65
    .line 66
    check-cast v3, Lo1/E;

    .line 67
    .line 68
    iget-object v3, v3, Lo1/E;->i0:Lo1/b0;

    .line 69
    .line 70
    iget-object v3, v3, Lo1/b0;->d:Lo1/d0;

    .line 71
    .line 72
    iput-object v0, v3, Lo1/d0;->V:Lo1/d0;

    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    invoke-virtual {p0}, Lo1/E;->R()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lo1/E;->X()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final W()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/E;->g:Z

    .line 3
    .line 4
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lo1/q0;->getRectManager()Lx1/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Lx1/d;->d(Lo1/E;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final X()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo1/E;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lo1/E;->X()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lo1/E;->Y:Z

    .line 17
    .line 18
    return-void
.end method

.method public final Y(LO1/a;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 4
    .line 5
    sget-object v1, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lo1/E;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 13
    .line 14
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 15
    .line 16
    iget-wide v0, p1, LO1/a;->a:J

    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Lo1/T;->B0(J)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final Z0()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/E;->M:LR1/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LR1/b;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lo1/E;->k0:Lm1/P;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lm1/P;->a()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 16
    .line 17
    iget-object v0, p0, Lo1/b0;->d:Lo1/d0;

    .line 18
    .line 19
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 20
    .line 21
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 22
    .line 23
    :goto_0
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Lo1/d0;->K1()V

    .line 32
    .line 33
    .line 34
    iget-object v0, v0, Lo1/d0;->U:Lo1/d0;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    return-void
.end method

.method public final a0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lo1/E;->l:Lo1/a0;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/a0;->a:LB0/c;

    .line 4
    .line 5
    iget v1, v1, LB0/c;->c:I

    .line 6
    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    :goto_0
    const/4 v2, -0x1

    .line 10
    iget-object v3, v0, Lo1/a0;->a:LB0/c;

    .line 11
    .line 12
    if-ge v2, v1, :cond_0

    .line 13
    .line 14
    iget-object v2, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 15
    .line 16
    aget-object v2, v2, v1

    .line 17
    .line 18
    check-cast v2, Lo1/E;

    .line 19
    .line 20
    invoke-virtual {p0, v2}, Lo1/E;->V(Lo1/E;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, -0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v3}, LB0/c;->o()V

    .line 27
    .line 28
    .line 29
    iget-object p0, v0, Lo1/a0;->b:Lo1/E$h;

    .line 30
    .line 31
    invoke-virtual {p0}, Lo1/E$h;->invoke()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final b0(II)V
    .locals 2

    .line 1
    if-ltz p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "count ("

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, ") must be greater than 0"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    add-int/2addr p2, p1

    .line 27
    add-int/lit8 p2, p2, -0x1

    .line 28
    .line 29
    if-gt p1, p2, :cond_1

    .line 30
    .line 31
    :goto_1
    iget-object v0, p0, Lo1/E;->l:Lo1/a0;

    .line 32
    .line 33
    iget-object v1, v0, Lo1/a0;->a:LB0/c;

    .line 34
    .line 35
    iget-object v1, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 36
    .line 37
    aget-object v1, v1, p2

    .line 38
    .line 39
    check-cast v1, Lo1/E;

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lo1/E;->V(Lo1/E;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, Lo1/a0;->a:LB0/c;

    .line 45
    .line 46
    invoke-virtual {v1, p2}, LB0/c;->t(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v0, v0, Lo1/a0;->b:Lo1/E$h;

    .line 51
    .line 52
    invoke-virtual {v0}, Lo1/E$h;->invoke()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    check-cast v1, Lo1/E;

    .line 56
    .line 57
    if-eq p2, p1, :cond_1

    .line 58
    .line 59
    add-int/lit8 p2, p2, -0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    return-void
.end method

.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, Lo1/E;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final c0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 2
    .line 3
    sget-object v1, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lo1/E;->p()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 11
    .line 12
    iget-object v1, p0, Lo1/J;->p:Lo1/T;

    .line 13
    .line 14
    iget-object p0, v1, Lo1/T;->f:Lo1/J;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    const/4 v7, 0x0

    .line 18
    :try_start_0
    iput-boolean v0, v1, Lo1/T;->g:Z

    .line 19
    .line 20
    iget-boolean v0, v1, Lo1/T;->l:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    const-string v0, "replace called on unplaced item"

    .line 25
    .line 26
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    iget-boolean v0, v1, Lo1/T;->V:Z

    .line 33
    .line 34
    iget-wide v2, v1, Lo1/T;->H:J

    .line 35
    .line 36
    iget v4, v1, Lo1/T;->Q:F

    .line 37
    .line 38
    iget-object v5, v1, Lo1/T;->L:Loi/l;

    .line 39
    .line 40
    iget-object v6, v1, Lo1/T;->M:LY0/e;

    .line 41
    .line 42
    invoke-virtual/range {v1 .. v6}, Lo1/T;->w0(JFLoi/l;LY0/e;)V

    .line 43
    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-boolean v0, v1, Lo1/T;->i0:Z

    .line 48
    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lo1/J;->a:Lo1/E;

    .line 52
    .line 53
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    invoke-virtual {v0, v7}, Lo1/E;->f0(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    :cond_2
    iput-boolean v7, v1, Lo1/T;->g:Z

    .line 63
    .line 64
    return-void

    .line 65
    :goto_1
    :try_start_1
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Lo1/E;->j0(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    :catchall_1
    move-exception v0

    .line 73
    move-object p0, v0

    .line 74
    iput-boolean v7, v1, Lo1/T;->g:Z

    .line 75
    .line 76
    throw p0
.end method

.method public final d(Lm1/a0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/E;->Z:Lm1/a0;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, Lo1/E;->Z:Lm1/a0;

    .line 10
    .line 11
    iget-object v0, p0, Lo1/E;->a0:Lo1/x;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lo1/x;->b:Lz0/C0;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final d0(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo1/E;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, p0, v1, p1}, Landroidx/compose/ui/platform/a;->E(Lo1/E;ZZ)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, Lo1/E;->M:LR1/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LR1/b;->e()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lo1/E;->k0:Lm1/P;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lm1/P;->j(Z)V

    .line 14
    .line 15
    .line 16
    :cond_1
    iput-boolean v1, p0, Lo1/E;->t0:Z

    .line 17
    .line 18
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 19
    .line 20
    iget-object v1, v0, Lo1/b0;->e:Lo1/I0;

    .line 21
    .line 22
    :goto_0
    if-eqz v1, :cond_3

    .line 23
    .line 24
    iget-boolean v2, v1, LO0/i$c;->H:Z

    .line 25
    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, LO0/i$c;->m2()V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 35
    .line 36
    move-object v1, v0

    .line 37
    :goto_1
    if-eqz v1, :cond_5

    .line 38
    .line 39
    iget-boolean v2, v1, LO0/i$c;->H:Z

    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    invoke-virtual {v1}, LO0/i$c;->o2()V

    .line 44
    .line 45
    .line 46
    :cond_4
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_5
    :goto_2
    if-eqz v0, :cond_7

    .line 50
    .line 51
    iget-boolean v1, v0, LO0/i$c;->H:Z

    .line 52
    .line 53
    if-eqz v1, :cond_6

    .line 54
    .line 55
    invoke-virtual {v0}, LO0/i$c;->i2()V

    .line 56
    .line 57
    .line 58
    :cond_6
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_7
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    const/4 v1, 0x0

    .line 66
    if-eqz v0, :cond_8

    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    iput-object v0, p0, Lo1/E;->V:Lw1/q;

    .line 70
    .line 71
    iput-boolean v1, p0, Lo1/E;->U:Z

    .line 72
    .line 73
    :cond_8
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 74
    .line 75
    if-eqz v0, :cond_9

    .line 76
    .line 77
    iget-object v0, v0, Landroidx/compose/ui/platform/a;->q0:LP0/b;

    .line 78
    .line 79
    if-eqz v0, :cond_9

    .line 80
    .line 81
    iget v2, p0, Lo1/E;->b:I

    .line 82
    .line 83
    iget-object v3, v0, LP0/b;->h:LF/C;

    .line 84
    .line 85
    invoke-virtual {v3, v2}, LF/C;->e(I)Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_9

    .line 90
    .line 91
    iget p0, p0, Lo1/E;->b:I

    .line 92
    .line 93
    iget-object v2, v0, LP0/b;->a:LP0/q;

    .line 94
    .line 95
    iget-object v0, v0, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 96
    .line 97
    invoke-virtual {v2, v0, p0, v1}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 98
    .line 99
    .line 100
    :cond_9
    return-void
.end method

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, Lo1/E;->j:Lo1/E;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x5

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, v1, v2}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p0, v1, v2}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 12
    .line 13
    .line 14
    :goto_0
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 15
    .line 16
    iget-object v0, v0, Lo1/J;->p:Lo1/T;

    .line 17
    .line 18
    iget-boolean v1, v0, Lo1/T;->k:Z

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-wide v0, v0, Lm1/y0;->d:J

    .line 23
    .line 24
    new-instance v2, LO1/a;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, LO1/a;-><init>(J)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_1
    if-eqz v2, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iget-wide v1, v2, LO1/a;->a:J

    .line 38
    .line 39
    invoke-virtual {v0, p0, v1, v2}, Landroidx/compose/ui/platform/a;->y(Lo1/E;J)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    iget-object p0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 44
    .line 45
    if-eqz p0, :cond_3

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/a;->x(Z)V

    .line 49
    .line 50
    .line 51
    :cond_3
    return-void
.end method

.method public final f0(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo1/E;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p0, v1, p1}, Landroidx/compose/ui/platform/a;->E(Lo1/E;ZZ)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final g()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "onReuse is only expected on attached node"

    .line 8
    .line 9
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lo1/E;->M:LR1/s;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, LR1/b;->g()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lo1/E;->k0:Lm1/P;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lm1/P;->j(Z)V

    .line 25
    .line 26
    .line 27
    :cond_2
    iput-boolean v1, p0, Lo1/E;->W:Z

    .line 28
    .line 29
    iget-boolean v0, p0, Lo1/E;->t0:Z

    .line 30
    .line 31
    iget-object v2, p0, Lo1/E;->i0:Lo1/b0;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    iput-boolean v1, p0, Lo1/E;->t0:Z

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_3
    iget-object v0, v2, Lo1/b0;->e:Lo1/I0;

    .line 39
    .line 40
    :goto_0
    if-eqz v0, :cond_5

    .line 41
    .line 42
    iget-boolean v3, v0, LO0/i$c;->H:Z

    .line 43
    .line 44
    if-eqz v3, :cond_4

    .line 45
    .line 46
    invoke-virtual {v0}, LO0/i$c;->m2()V

    .line 47
    .line 48
    .line 49
    :cond_4
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_5
    iget-object v0, v2, Lo1/b0;->e:Lo1/I0;

    .line 53
    .line 54
    move-object v3, v0

    .line 55
    :goto_1
    if-eqz v3, :cond_7

    .line 56
    .line 57
    iget-boolean v4, v3, LO0/i$c;->H:Z

    .line 58
    .line 59
    if-eqz v4, :cond_6

    .line 60
    .line 61
    invoke-virtual {v3}, LO0/i$c;->o2()V

    .line 62
    .line 63
    .line 64
    :cond_6
    iget-object v3, v3, LO0/i$c;->e:LO0/i$c;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_7
    :goto_2
    if-eqz v0, :cond_9

    .line 68
    .line 69
    iget-boolean v3, v0, LO0/i$c;->H:Z

    .line 70
    .line 71
    if-eqz v3, :cond_8

    .line 72
    .line 73
    invoke-virtual {v0}, LO0/i$c;->i2()V

    .line 74
    .line 75
    .line 76
    :cond_8
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_9
    :goto_3
    iget v0, p0, Lo1/E;->b:I

    .line 80
    .line 81
    iget-object v3, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 82
    .line 83
    if-eqz v3, :cond_a

    .line 84
    .line 85
    invoke-interface {v3}, Lo1/q0;->getRectManager()Lx1/d;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    if-eqz v3, :cond_a

    .line 90
    .line 91
    invoke-virtual {v3, p0}, Lx1/d;->g(Lo1/E;)V

    .line 92
    .line 93
    .line 94
    :cond_a
    sget-object v3, Lw1/v;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 95
    .line 96
    const/4 v4, 0x1

    .line 97
    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    iput v3, p0, Lo1/E;->b:I

    .line 102
    .line 103
    iget-object v3, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 104
    .line 105
    if-eqz v3, :cond_b

    .line 106
    .line 107
    invoke-virtual {v3}, Landroidx/compose/ui/platform/a;->getLayoutNodes()LF/B;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-virtual {v5, v0}, LF/B;->g(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v3}, Landroidx/compose/ui/platform/a;->getLayoutNodes()LF/B;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    iget v5, p0, Lo1/E;->b:I

    .line 119
    .line 120
    invoke-virtual {v3, v5, p0}, LF/B;->i(ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_b
    iget-object v3, v2, Lo1/b0;->f:LO0/i$c;

    .line 124
    .line 125
    :goto_4
    if-eqz v3, :cond_c

    .line 126
    .line 127
    invoke-virtual {v3}, LO0/i$c;->h2()V

    .line 128
    .line 129
    .line 130
    iget-object v3, v3, LO0/i$c;->f:LO0/i$c;

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_c
    invoke-virtual {v2}, Lo1/b0;->e()V

    .line 134
    .line 135
    .line 136
    const/16 v3, 0x8

    .line 137
    .line 138
    invoke-virtual {v2, v3}, Lo1/b0;->d(I)Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-eqz v2, :cond_d

    .line 143
    .line 144
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 145
    .line 146
    .line 147
    :cond_d
    invoke-static {p0}, Lo1/E;->h0(Lo1/E;)V

    .line 148
    .line 149
    .line 150
    iget-object v2, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 151
    .line 152
    if-eqz v2, :cond_f

    .line 153
    .line 154
    iget-object v2, v2, Landroidx/compose/ui/platform/a;->q0:LP0/b;

    .line 155
    .line 156
    if-eqz v2, :cond_f

    .line 157
    .line 158
    iget-object v3, v2, LP0/b;->h:LF/C;

    .line 159
    .line 160
    invoke-virtual {v3, v0}, LF/C;->e(I)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    iget-object v6, v2, LP0/b;->a:LP0/q;

    .line 165
    .line 166
    iget-object v2, v2, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 167
    .line 168
    if-eqz v5, :cond_e

    .line 169
    .line 170
    invoke-virtual {v6, v2, v0, v1}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 171
    .line 172
    .line 173
    :cond_e
    invoke-virtual {p0}, Lo1/E;->u()Lw1/q;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    if-eqz v0, :cond_f

    .line 178
    .line 179
    sget-object v1, Lw1/D;->q:Lw1/K;

    .line 180
    .line 181
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 182
    .line 183
    invoke-virtual {v0, v1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-ne v0, v4, :cond_f

    .line 188
    .line 189
    iget v0, p0, Lo1/E;->b:I

    .line 190
    .line 191
    invoke-virtual {v3, v0}, LF/C;->b(I)Z

    .line 192
    .line 193
    .line 194
    iget v0, p0, Lo1/E;->b:I

    .line 195
    .line 196
    invoke-virtual {v6, v2, v0, v4}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 197
    .line 198
    .line 199
    :cond_f
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 200
    .line 201
    if-eqz v0, :cond_10

    .line 202
    .line 203
    invoke-interface {v0}, Lo1/q0;->getRectManager()Lx1/d;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    if-eqz v0, :cond_10

    .line 208
    .line 209
    invoke-virtual {v0, p0, v4}, Lx1/d;->e(Lo1/E;Z)V

    .line 210
    .line 211
    .line 212
    :cond_10
    return-void
.end method

.method public final h()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 4
    .line 5
    iget-boolean p0, p0, Lo1/T;->V:Z

    .line 6
    .line 7
    return p0
.end method

.method public final i()V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 3
    .line 4
    iget-object v1, p0, Lo1/b0;->c:Lo1/v;

    .line 5
    .line 6
    const/high16 v2, 0x400000

    .line 7
    .line 8
    invoke-static {v2}, Lo1/h0;->g(I)Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    iget-object v4, v1, Lo1/v;->z0:Lo1/I0;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v4, v1, Lo1/v;->z0:Lo1/I0;

    .line 18
    .line 19
    iget-object v4, v4, LO0/i$c;->e:LO0/i$c;

    .line 20
    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    goto/16 :goto_6

    .line 24
    .line 25
    :cond_1
    :goto_0
    sget-object v5, Lo1/d0;->s0:Lo1/d0$d;

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :goto_1
    if-eqz v1, :cond_a

    .line 32
    .line 33
    iget v3, v1, LO0/i$c;->d:I

    .line 34
    .line 35
    and-int/2addr v3, v2

    .line 36
    if-eqz v3, :cond_a

    .line 37
    .line 38
    iget v3, v1, LO0/i$c;->c:I

    .line 39
    .line 40
    and-int/2addr v3, v2

    .line 41
    if-eqz v3, :cond_9

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    move-object v5, v1

    .line 45
    move-object v6, v3

    .line 46
    :goto_2
    if-eqz v5, :cond_9

    .line 47
    .line 48
    instance-of v7, v5, Lo1/A;

    .line 49
    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    check-cast v5, Lo1/A;

    .line 53
    .line 54
    iget-object v7, p0, Lo1/b0;->c:Lo1/v;

    .line 55
    .line 56
    invoke-interface {v5, v7}, Lo1/A;->j(Lm1/A;)V

    .line 57
    .line 58
    .line 59
    goto :goto_5

    .line 60
    :cond_2
    iget v7, v5, LO0/i$c;->c:I

    .line 61
    .line 62
    and-int/2addr v7, v2

    .line 63
    if-eqz v7, :cond_8

    .line 64
    .line 65
    instance-of v7, v5, Lo1/m;

    .line 66
    .line 67
    if-eqz v7, :cond_8

    .line 68
    .line 69
    move-object v7, v5

    .line 70
    check-cast v7, Lo1/m;

    .line 71
    .line 72
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    move v9, v8

    .line 76
    :goto_3
    if-eqz v7, :cond_7

    .line 77
    .line 78
    iget v10, v7, LO0/i$c;->c:I

    .line 79
    .line 80
    and-int/2addr v10, v2

    .line 81
    if-eqz v10, :cond_6

    .line 82
    .line 83
    add-int/2addr v9, v0

    .line 84
    if-ne v9, v0, :cond_3

    .line 85
    .line 86
    move-object v5, v7

    .line 87
    goto :goto_4

    .line 88
    :cond_3
    if-nez v6, :cond_4

    .line 89
    .line 90
    new-instance v6, LB0/c;

    .line 91
    .line 92
    const/16 v10, 0x10

    .line 93
    .line 94
    new-array v10, v10, [LO0/i$c;

    .line 95
    .line 96
    invoke-direct {v6, v8, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    if-eqz v5, :cond_5

    .line 100
    .line 101
    invoke-virtual {v6, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move-object v5, v3

    .line 105
    :cond_5
    invoke-virtual {v6, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    :goto_4
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_7
    if-ne v9, v0, :cond_8

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_8
    :goto_5
    invoke-static {v6}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    goto :goto_2

    .line 119
    :cond_9
    if-eq v1, v4, :cond_a

    .line 120
    .line 121
    iget-object v1, v1, LO0/i$c;->f:LO0/i$c;

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_a
    :goto_6
    return-void
.end method

.method public final i0()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LB0/c;->c:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, p0, :cond_1

    .line 11
    .line 12
    aget-object v2, v0, v1

    .line 13
    .line 14
    check-cast v2, Lo1/E;

    .line 15
    .line 16
    iget-object v3, v2, Lo1/E;->g0:Lo1/E$f;

    .line 17
    .line 18
    iput-object v3, v2, Lo1/E;->f0:Lo1/E$f;

    .line 19
    .line 20
    sget-object v4, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 21
    .line 22
    if-eq v3, v4, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Lo1/E;->i0()V

    .line 25
    .line 26
    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public final j(LO0/i;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo1/E;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lo1/E;->n0:LO0/i;

    .line 6
    .line 7
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v0, "Modifiers are not supported on virtual LayoutNodes"

    .line 13
    .line 14
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    iget-boolean v0, p0, Lo1/E;->t0:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    const-string v0, "modifier is updated when deactivated"

    .line 22
    .line 23
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_4

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lo1/E;->m(LO0/i;)V

    .line 33
    .line 34
    .line 35
    iget-boolean p1, p0, Lo1/E;->U:Z

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 40
    .line 41
    .line 42
    :cond_3
    return-void

    .line 43
    :cond_4
    iput-object p1, p0, Lo1/E;->o0:LO0/i;

    .line 44
    .line 45
    return-void
.end method

.method public final j0(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/E;->e0:Lz0/G;

    .line 2
    .line 3
    sget-object v1, LN0/j;->a:Lz0/E1;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lz0/G;->a(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LN0/f;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0, p0, p1}, LN0/f;->e(Ljava/lang/Object;Ljava/lang/Throwable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    throw p1
.end method

.method public final k()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lo1/E;->t0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final k0(LO1/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/E;->b0:LO1/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, Lo1/E;->b0:LO1/c;

    .line 10
    .line 11
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lo1/E;->N()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lo1/E;->O()V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 27
    .line 28
    iget-object p0, p0, Lo1/b0;->f:LO0/i$c;

    .line 29
    .line 30
    :goto_0
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-interface {p0}, Lo1/j;->p()V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
.end method

.method public final l(Lz0/G;)V
    .locals 8

    .line 1
    iput-object p1, p0, Lo1/E;->e0:Lz0/G;

    .line 2
    .line 3
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lz0/G;->a(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LO1/c;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lo1/E;->k0(LO1/c;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lp1/o0;->n:Lz0/E1;

    .line 15
    .line 16
    invoke-interface {p1, v0}, Lz0/G;->a(Lz0/C;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LO1/n;

    .line 21
    .line 22
    iget-object v1, p0, Lo1/E;->c0:LO1/n;

    .line 23
    .line 24
    if-eq v1, v0, :cond_1

    .line 25
    .line 26
    iput-object v0, p0, Lo1/E;->c0:LO1/n;

    .line 27
    .line 28
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lo1/E;->N()V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-virtual {p0}, Lo1/E;->O()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 44
    .line 45
    iget-object v0, v0, Lo1/b0;->f:LO0/i$c;

    .line 46
    .line 47
    :goto_0
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-interface {v0}, Lo1/j;->Z()V

    .line 50
    .line 51
    .line 52
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object v0, Lp1/o0;->s:Lz0/E1;

    .line 56
    .line 57
    invoke-interface {p1, v0}, Lz0/G;->a(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lp1/p1;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lo1/E;->n0(Lp1/p1;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 67
    .line 68
    iget-object p0, p0, Lo1/b0;->f:LO0/i$c;

    .line 69
    .line 70
    iget p1, p0, LO0/i$c;->d:I

    .line 71
    .line 72
    const v0, 0x8000

    .line 73
    .line 74
    .line 75
    and-int/2addr p1, v0

    .line 76
    if-eqz p1, :cond_b

    .line 77
    .line 78
    :goto_1
    if-eqz p0, :cond_b

    .line 79
    .line 80
    iget p1, p0, LO0/i$c;->c:I

    .line 81
    .line 82
    and-int/2addr p1, v0

    .line 83
    if-eqz p1, :cond_a

    .line 84
    .line 85
    const/4 p1, 0x0

    .line 86
    move-object v1, p0

    .line 87
    move-object v2, p1

    .line 88
    :goto_2
    if-eqz v1, :cond_a

    .line 89
    .line 90
    instance-of v3, v1, Lo1/h;

    .line 91
    .line 92
    const/4 v4, 0x1

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    check-cast v1, Lo1/h;

    .line 96
    .line 97
    invoke-interface {v1}, Lo1/j;->g()LO0/i$c;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iget-boolean v3, v1, LO0/i$c;->H:Z

    .line 102
    .line 103
    if-eqz v3, :cond_2

    .line 104
    .line 105
    invoke-static {v1}, Lo1/h0;->c(LO0/i$c;)V

    .line 106
    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_2
    iput-boolean v4, v1, LO0/i$c;->k:Z

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_3
    iget v3, v1, LO0/i$c;->c:I

    .line 113
    .line 114
    and-int/2addr v3, v0

    .line 115
    if-eqz v3, :cond_9

    .line 116
    .line 117
    instance-of v3, v1, Lo1/m;

    .line 118
    .line 119
    if-eqz v3, :cond_9

    .line 120
    .line 121
    move-object v3, v1

    .line 122
    check-cast v3, Lo1/m;

    .line 123
    .line 124
    iget-object v3, v3, Lo1/m;->M:LO0/i$c;

    .line 125
    .line 126
    const/4 v5, 0x0

    .line 127
    move v6, v5

    .line 128
    :goto_3
    if-eqz v3, :cond_8

    .line 129
    .line 130
    iget v7, v3, LO0/i$c;->c:I

    .line 131
    .line 132
    and-int/2addr v7, v0

    .line 133
    if-eqz v7, :cond_7

    .line 134
    .line 135
    add-int/lit8 v6, v6, 0x1

    .line 136
    .line 137
    if-ne v6, v4, :cond_4

    .line 138
    .line 139
    move-object v1, v3

    .line 140
    goto :goto_4

    .line 141
    :cond_4
    if-nez v2, :cond_5

    .line 142
    .line 143
    new-instance v2, LB0/c;

    .line 144
    .line 145
    const/16 v7, 0x10

    .line 146
    .line 147
    new-array v7, v7, [LO0/i$c;

    .line 148
    .line 149
    invoke-direct {v2, v5, v7}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_5
    if-eqz v1, :cond_6

    .line 153
    .line 154
    invoke-virtual {v2, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    move-object v1, p1

    .line 158
    :cond_6
    invoke-virtual {v2, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_7
    :goto_4
    iget-object v3, v3, LO0/i$c;->f:LO0/i$c;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_8
    if-ne v6, v4, :cond_9

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_9
    :goto_5
    invoke-static {v2}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    goto :goto_2

    .line 172
    :cond_a
    iget p1, p0, LO0/i$c;->d:I

    .line 173
    .line 174
    and-int/2addr p1, v0

    .line 175
    if-eqz p1, :cond_b

    .line 176
    .line 177
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_b
    return-void
.end method

.method public final l0(I)V
    .locals 2

    .line 1
    iget v0, p0, Lo1/E;->s0:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_2

    .line 4
    .line 5
    if-lez p1, :cond_0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget v1, v0, Lo1/E;->s0:I

    .line 16
    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lo1/E;->l0(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    if-nez p1, :cond_1

    .line 23
    .line 24
    iget v0, p0, Lo1/E;->s0:I

    .line 25
    .line 26
    if-lez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget v1, v0, Lo1/E;->s0:I

    .line 35
    .line 36
    add-int/lit8 v1, v1, -0x1

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lo1/E;->l0(I)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iput p1, p0, Lo1/E;->s0:I

    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final m(LO0/i;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lo1/E;->i0:Lo1/b0;

    .line 6
    .line 7
    const/16 v7, 0x10

    .line 8
    .line 9
    invoke-virtual {v2, v7}, Lo1/b0;->d(I)Z

    .line 10
    .line 11
    .line 12
    move-result v8

    .line 13
    const/16 v9, 0x400

    .line 14
    .line 15
    invoke-virtual {v2, v9}, Lo1/b0;->d(I)Z

    .line 16
    .line 17
    .line 18
    move-result v10

    .line 19
    iput-object v1, v0, Lo1/E;->n0:LO0/i;

    .line 20
    .line 21
    iget-object v3, v2, Lo1/b0;->f:LO0/i$c;

    .line 22
    .line 23
    iget-object v11, v2, Lo1/b0;->b:Lo1/b0$b;

    .line 24
    .line 25
    if-eq v3, v11, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string v3, "padChain called on already padded chain"

    .line 29
    .line 30
    invoke-static {v3}, Ll1/a;->b(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v2, Lo1/b0;->f:LO0/i$c;

    .line 34
    .line 35
    iput-object v11, v3, LO0/i$c;->e:LO0/i$c;

    .line 36
    .line 37
    iput-object v3, v11, LO0/i$c;->f:LO0/i$c;

    .line 38
    .line 39
    iget-object v3, v2, Lo1/b0;->g:LB0/c;

    .line 40
    .line 41
    const/4 v12, 0x0

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    iget v4, v3, LB0/c;->c:I

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v4, v12

    .line 48
    :goto_1
    iget-object v5, v2, Lo1/b0;->h:LB0/c;

    .line 49
    .line 50
    if-nez v5, :cond_2

    .line 51
    .line 52
    new-instance v5, LB0/c;

    .line 53
    .line 54
    new-array v6, v7, [LO0/i$b;

    .line 55
    .line 56
    invoke-direct {v5, v12, v6}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object v6, v2, Lo1/b0;->i:LB0/c;

    .line 60
    .line 61
    invoke-virtual {v6, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    :goto_2
    iget v14, v6, LB0/c;->c:I

    .line 66
    .line 67
    if-eqz v14, :cond_6

    .line 68
    .line 69
    add-int/lit8 v14, v14, -0x1

    .line 70
    .line 71
    invoke-virtual {v6, v14}, LB0/c;->t(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v14

    .line 75
    check-cast v14, LO0/i;

    .line 76
    .line 77
    instance-of v15, v14, LO0/f;

    .line 78
    .line 79
    if-eqz v15, :cond_3

    .line 80
    .line 81
    check-cast v14, LO0/f;

    .line 82
    .line 83
    iget-object v15, v14, LO0/f;->b:LO0/i;

    .line 84
    .line 85
    invoke-virtual {v6, v15}, LB0/c;->e(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iget-object v14, v14, LO0/f;->a:LO0/i;

    .line 89
    .line 90
    invoke-virtual {v6, v14}, LB0/c;->e(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    instance-of v15, v14, LO0/i$b;

    .line 95
    .line 96
    if-eqz v15, :cond_4

    .line 97
    .line 98
    invoke-virtual {v5, v14}, LB0/c;->e(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    if-nez v1, :cond_5

    .line 103
    .line 104
    new-instance v1, Lo1/c0;

    .line 105
    .line 106
    invoke-direct {v1, v5}, Lo1/c0;-><init>(LB0/c;)V

    .line 107
    .line 108
    .line 109
    :cond_5
    move-object v15, v1

    .line 110
    invoke-interface {v14, v1}, LO0/i;->l(Loi/l;)Z

    .line 111
    .line 112
    .line 113
    move-object v1, v15

    .line 114
    goto :goto_2

    .line 115
    :cond_6
    iget v1, v5, LB0/c;->c:I

    .line 116
    .line 117
    const/4 v15, 0x1

    .line 118
    iget-object v6, v2, Lo1/b0;->e:Lo1/I0;

    .line 119
    .line 120
    const-string v16, "expected prior modifier list to be non-empty"

    .line 121
    .line 122
    const/16 p1, 0x2

    .line 123
    .line 124
    iget-object v14, v2, Lo1/b0;->a:Lo1/E;

    .line 125
    .line 126
    if-ne v1, v4, :cond_11

    .line 127
    .line 128
    iget-object v1, v11, LO0/i$c;->f:LO0/i$c;

    .line 129
    .line 130
    move-object/from16 v17, v2

    .line 131
    .line 132
    move v2, v12

    .line 133
    :goto_3
    if-eqz v1, :cond_c

    .line 134
    .line 135
    if-ge v2, v4, :cond_c

    .line 136
    .line 137
    if-eqz v3, :cond_b

    .line 138
    .line 139
    iget-object v9, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 140
    .line 141
    aget-object v9, v9, v2

    .line 142
    .line 143
    check-cast v9, LO0/i$b;

    .line 144
    .line 145
    iget-object v13, v5, LB0/c;->a:[Ljava/lang/Object;

    .line 146
    .line 147
    aget-object v13, v13, v2

    .line 148
    .line 149
    check-cast v13, LO0/i$b;

    .line 150
    .line 151
    invoke-static {v9, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v18

    .line 155
    if-eqz v18, :cond_7

    .line 156
    .line 157
    move/from16 v7, p1

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_7
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    move-result-object v12

    .line 164
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    if-ne v12, v7, :cond_8

    .line 169
    .line 170
    move v7, v15

    .line 171
    goto :goto_4

    .line 172
    :cond_8
    const/4 v7, 0x0

    .line 173
    :goto_4
    if-eqz v7, :cond_a

    .line 174
    .line 175
    if-eq v7, v15, :cond_9

    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_9
    invoke-static {v9, v13, v1}, Lo1/b0;->h(LO0/i$b;LO0/i$b;LO0/i$c;)V

    .line 179
    .line 180
    .line 181
    :goto_5
    iget-object v1, v1, LO0/i$c;->f:LO0/i$c;

    .line 182
    .line 183
    add-int/lit8 v2, v2, 0x1

    .line 184
    .line 185
    const/16 v7, 0x10

    .line 186
    .line 187
    const/16 v9, 0x400

    .line 188
    .line 189
    const/4 v12, 0x0

    .line 190
    goto :goto_3

    .line 191
    :cond_a
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 192
    .line 193
    goto :goto_6

    .line 194
    :cond_b
    invoke-static/range {v16 .. v16}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    throw v0

    .line 199
    :cond_c
    :goto_6
    if-ge v2, v4, :cond_10

    .line 200
    .line 201
    if-eqz v3, :cond_f

    .line 202
    .line 203
    if-eqz v1, :cond_e

    .line 204
    .line 205
    iget-object v4, v14, Lo1/E;->o0:LO0/i;

    .line 206
    .line 207
    if-eqz v4, :cond_d

    .line 208
    .line 209
    move v4, v15

    .line 210
    goto :goto_7

    .line 211
    :cond_d
    const/4 v4, 0x0

    .line 212
    :goto_7
    xor-int/2addr v4, v15

    .line 213
    move-object v7, v6

    .line 214
    move v6, v4

    .line 215
    move-object v4, v5

    .line 216
    move-object v5, v1

    .line 217
    move-object/from16 v1, v17

    .line 218
    .line 219
    invoke-virtual/range {v1 .. v6}, Lo1/b0;->f(ILB0/c;LB0/c;LO0/i$c;Z)V

    .line 220
    .line 221
    .line 222
    :goto_8
    move-object v5, v11

    .line 223
    const/4 v9, 0x0

    .line 224
    goto/16 :goto_10

    .line 225
    .line 226
    :cond_e
    const-string v0, "structuralUpdate requires a non-null tail"

    .line 227
    .line 228
    invoke-static {v0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    throw v0

    .line 233
    :cond_f
    invoke-static/range {v16 .. v16}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    throw v0

    .line 238
    :cond_10
    move-object v7, v6

    .line 239
    move-object/from16 v2, v17

    .line 240
    .line 241
    goto :goto_d

    .line 242
    :cond_11
    move-object v7, v6

    .line 243
    iget-object v6, v14, Lo1/E;->o0:LO0/i;

    .line 244
    .line 245
    if-eqz v6, :cond_14

    .line 246
    .line 247
    if-nez v4, :cond_14

    .line 248
    .line 249
    move-object v4, v11

    .line 250
    const/4 v1, 0x0

    .line 251
    :goto_9
    iget v6, v5, LB0/c;->c:I

    .line 252
    .line 253
    if-ge v1, v6, :cond_12

    .line 254
    .line 255
    iget-object v6, v5, LB0/c;->a:[Ljava/lang/Object;

    .line 256
    .line 257
    aget-object v6, v6, v1

    .line 258
    .line 259
    check-cast v6, LO0/i$b;

    .line 260
    .line 261
    invoke-static {v6, v4}, Lo1/b0;->b(LO0/i$b;LO0/i$c;)LO0/i$c;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    add-int/lit8 v1, v1, 0x1

    .line 266
    .line 267
    goto :goto_9

    .line 268
    :cond_12
    iget-object v1, v7, LO0/i$c;->e:LO0/i$c;

    .line 269
    .line 270
    const/4 v4, 0x0

    .line 271
    :goto_a
    if-eqz v1, :cond_13

    .line 272
    .line 273
    if-eq v1, v11, :cond_13

    .line 274
    .line 275
    iget v6, v1, LO0/i$c;->c:I

    .line 276
    .line 277
    or-int/2addr v4, v6

    .line 278
    iput v4, v1, LO0/i$c;->d:I

    .line 279
    .line 280
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 281
    .line 282
    goto :goto_a

    .line 283
    :cond_13
    move-object v1, v2

    .line 284
    move-object v4, v5

    .line 285
    goto :goto_8

    .line 286
    :cond_14
    if-nez v1, :cond_18

    .line 287
    .line 288
    if-eqz v3, :cond_17

    .line 289
    .line 290
    iget-object v1, v11, LO0/i$c;->f:LO0/i$c;

    .line 291
    .line 292
    const/4 v4, 0x0

    .line 293
    :goto_b
    if-eqz v1, :cond_15

    .line 294
    .line 295
    iget v6, v3, LB0/c;->c:I

    .line 296
    .line 297
    if-ge v4, v6, :cond_15

    .line 298
    .line 299
    invoke-static {v1}, Lo1/b0;->c(LO0/i$c;)LO0/i$c;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    iget-object v1, v1, LO0/i$c;->f:LO0/i$c;

    .line 304
    .line 305
    add-int/lit8 v4, v4, 0x1

    .line 306
    .line 307
    goto :goto_b

    .line 308
    :cond_15
    invoke-virtual {v14}, Lo1/E;->H()Lo1/E;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    if-eqz v1, :cond_16

    .line 313
    .line 314
    iget-object v1, v1, Lo1/E;->i0:Lo1/b0;

    .line 315
    .line 316
    iget-object v1, v1, Lo1/b0;->c:Lo1/v;

    .line 317
    .line 318
    goto :goto_c

    .line 319
    :cond_16
    const/4 v1, 0x0

    .line 320
    :goto_c
    iget-object v4, v2, Lo1/b0;->c:Lo1/v;

    .line 321
    .line 322
    iput-object v1, v4, Lo1/d0;->V:Lo1/d0;

    .line 323
    .line 324
    iput-object v4, v2, Lo1/b0;->d:Lo1/d0;

    .line 325
    .line 326
    :goto_d
    move-object v1, v2

    .line 327
    move-object v4, v5

    .line 328
    move-object v5, v11

    .line 329
    const/4 v9, 0x0

    .line 330
    const/4 v15, 0x0

    .line 331
    goto :goto_10

    .line 332
    :cond_17
    invoke-static/range {v16 .. v16}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    throw v0

    .line 337
    :cond_18
    if-nez v3, :cond_19

    .line 338
    .line 339
    new-instance v3, LB0/c;

    .line 340
    .line 341
    const/16 v1, 0x10

    .line 342
    .line 343
    new-array v4, v1, [LO0/i$b;

    .line 344
    .line 345
    const/4 v9, 0x0

    .line 346
    invoke-direct {v3, v9, v4}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    goto :goto_e

    .line 350
    :cond_19
    const/4 v9, 0x0

    .line 351
    :goto_e
    if-eqz v6, :cond_1a

    .line 352
    .line 353
    move v1, v15

    .line 354
    goto :goto_f

    .line 355
    :cond_1a
    move v1, v9

    .line 356
    :goto_f
    xor-int/lit8 v6, v1, 0x1

    .line 357
    .line 358
    move-object v1, v2

    .line 359
    const/4 v2, 0x0

    .line 360
    move-object v4, v5

    .line 361
    move-object v5, v11

    .line 362
    invoke-virtual/range {v1 .. v6}, Lo1/b0;->f(ILB0/c;LB0/c;LO0/i$c;Z)V

    .line 363
    .line 364
    .line 365
    :goto_10
    iput-object v4, v1, Lo1/b0;->g:LB0/c;

    .line 366
    .line 367
    if-eqz v3, :cond_1b

    .line 368
    .line 369
    invoke-virtual {v3}, LB0/c;->o()V

    .line 370
    .line 371
    .line 372
    goto :goto_11

    .line 373
    :cond_1b
    const/4 v3, 0x0

    .line 374
    :goto_11
    iput-object v3, v1, Lo1/b0;->h:LB0/c;

    .line 375
    .line 376
    iget-object v6, v5, LO0/i$c;->f:LO0/i$c;

    .line 377
    .line 378
    if-nez v6, :cond_1c

    .line 379
    .line 380
    move-object v6, v7

    .line 381
    :cond_1c
    const/4 v2, 0x0

    .line 382
    iput-object v2, v6, LO0/i$c;->e:LO0/i$c;

    .line 383
    .line 384
    iput-object v2, v5, LO0/i$c;->f:LO0/i$c;

    .line 385
    .line 386
    const/4 v3, -0x1

    .line 387
    iput v3, v5, LO0/i$c;->d:I

    .line 388
    .line 389
    iput-object v2, v5, LO0/i$c;->h:Lo1/d0;

    .line 390
    .line 391
    if-eq v6, v5, :cond_1d

    .line 392
    .line 393
    goto :goto_12

    .line 394
    :cond_1d
    const-string v2, "trimChain did not update the head"

    .line 395
    .line 396
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    :goto_12
    iput-object v6, v1, Lo1/b0;->f:LO0/i$c;

    .line 400
    .line 401
    if-eqz v15, :cond_1e

    .line 402
    .line 403
    invoke-virtual {v1}, Lo1/b0;->g()V

    .line 404
    .line 405
    .line 406
    :cond_1e
    const/16 v2, 0x10

    .line 407
    .line 408
    invoke-virtual {v1, v2}, Lo1/b0;->d(I)Z

    .line 409
    .line 410
    .line 411
    move-result v2

    .line 412
    const/16 v3, 0x400

    .line 413
    .line 414
    invoke-virtual {v1, v3}, Lo1/b0;->d(I)Z

    .line 415
    .line 416
    .line 417
    move-result v3

    .line 418
    iget-object v4, v0, Lo1/E;->j0:Lo1/J;

    .line 419
    .line 420
    invoke-virtual {v4}, Lo1/J;->j()V

    .line 421
    .line 422
    .line 423
    iget-object v4, v0, Lo1/E;->j:Lo1/E;

    .line 424
    .line 425
    if-nez v4, :cond_1f

    .line 426
    .line 427
    const/16 v4, 0x200

    .line 428
    .line 429
    invoke-virtual {v1, v4}, Lo1/b0;->d(I)Z

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    if-eqz v1, :cond_1f

    .line 434
    .line 435
    invoke-virtual {v0, v0}, Lo1/E;->m0(Lo1/E;)V

    .line 436
    .line 437
    .line 438
    :cond_1f
    if-ne v8, v2, :cond_20

    .line 439
    .line 440
    if-eq v10, v3, :cond_22

    .line 441
    .line 442
    :cond_20
    invoke-static {v0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    invoke-interface {v1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 447
    .line 448
    .line 449
    move-result-object v1

    .line 450
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v0}, Lo1/E;->b()Z

    .line 454
    .line 455
    .line 456
    move-result v4

    .line 457
    if-eqz v4, :cond_22

    .line 458
    .line 459
    iget v0, v0, Lo1/E;->b:I

    .line 460
    .line 461
    const v4, 0x1ffffff

    .line 462
    .line 463
    .line 464
    and-int/2addr v0, v4

    .line 465
    iget-object v1, v1, Lx1/d;->a:Lx1/a;

    .line 466
    .line 467
    iget-object v5, v1, Lx1/a;->a:[J

    .line 468
    .line 469
    iget v1, v1, Lx1/a;->c:I

    .line 470
    .line 471
    move v12, v9

    .line 472
    :goto_13
    array-length v6, v5

    .line 473
    add-int/lit8 v6, v6, -0x2

    .line 474
    .line 475
    if-ge v12, v6, :cond_22

    .line 476
    .line 477
    if-ge v12, v1, :cond_22

    .line 478
    .line 479
    add-int/lit8 v6, v12, 0x2

    .line 480
    .line 481
    aget-wide v7, v5, v6

    .line 482
    .line 483
    long-to-int v9, v7

    .line 484
    and-int/2addr v9, v4

    .line 485
    if-ne v9, v0, :cond_21

    .line 486
    .line 487
    const-wide v0, -0x6000000000000001L

    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    and-long/2addr v0, v7

    .line 493
    int-to-long v3, v3

    .line 494
    const-wide/high16 v7, 0x2000000000000000L

    .line 495
    .line 496
    mul-long/2addr v3, v7

    .line 497
    or-long/2addr v0, v3

    .line 498
    int-to-long v2, v2

    .line 499
    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    .line 500
    .line 501
    mul-long/2addr v2, v7

    .line 502
    or-long/2addr v0, v2

    .line 503
    aput-wide v0, v5, v6

    .line 504
    .line 505
    return-void

    .line 506
    :cond_21
    add-int/lit8 v12, v12, 0x3

    .line 507
    .line 508
    goto :goto_13

    .line 509
    :cond_22
    return-void
.end method

.method public final m0(Lo1/E;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/E;->j:Lo1/E;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    iput-object p1, p0, Lo1/E;->j:Lo1/E;

    .line 10
    .line 11
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, v0, Lo1/J;->q:Lo1/O;

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    new-instance p1, Lo1/O;

    .line 20
    .line 21
    invoke-direct {p1, v0}, Lo1/O;-><init>(Lo1/J;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, v0, Lo1/J;->q:Lo1/O;

    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lo1/E;->i0:Lo1/b0;

    .line 27
    .line 28
    iget-object v0, p1, Lo1/b0;->d:Lo1/d0;

    .line 29
    .line 30
    iget-object p1, p1, Lo1/b0;->c:Lo1/v;

    .line 31
    .line 32
    iget-object p1, p1, Lo1/d0;->U:Lo1/d0;

    .line 33
    .line 34
    :goto_0
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lo1/d0;->g1()V

    .line 43
    .line 44
    .line 45
    iget-object v0, v0, Lo1/d0;->U:Lo1/d0;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 p1, 0x0

    .line 49
    iput-object p1, v0, Lo1/J;->q:Lo1/O;

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    iput-boolean p1, v0, Lo1/J;->f:Z

    .line 53
    .line 54
    iput-boolean p1, v0, Lo1/J;->e:Z

    .line 55
    .line 56
    :cond_2
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public final n(Landroidx/compose/ui/platform/a;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v3, "Cannot attach "

    .line 15
    .line 16
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v3, " as it already is attached.  Tree: "

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lo1/E;->q(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lo1/E;->H:Lo1/E;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    iget-object v0, v0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 47
    .line 48
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v4, "Attaching to a different owner("

    .line 58
    .line 59
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v4, ") than the parent\'s owner("

    .line 66
    .line 67
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    if-eqz v4, :cond_3

    .line 75
    .line 76
    iget-object v4, v4, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move-object v4, v3

    .line 80
    :goto_1
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v4, "). This tree: "

    .line 84
    .line 85
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v1}, Lo1/E;->q(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v4, " Parent tree: "

    .line 96
    .line 97
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget-object v4, p0, Lo1/E;->H:Lo1/E;

    .line 101
    .line 102
    if-eqz v4, :cond_4

    .line 103
    .line 104
    invoke-virtual {v4, v1}, Lo1/E;->q(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    goto :goto_2

    .line 109
    :cond_4
    move-object v4, v3

    .line 110
    :goto_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    :cond_5
    :goto_3
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object v4, p0, Lo1/E;->j0:Lo1/J;

    .line 125
    .line 126
    if-nez v0, :cond_6

    .line 127
    .line 128
    iget-object v5, v4, Lo1/J;->p:Lo1/T;

    .line 129
    .line 130
    iput-boolean v2, v5, Lo1/T;->V:Z

    .line 131
    .line 132
    invoke-interface {p1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v5, p0, v1}, Lx1/d;->e(Lo1/E;Z)V

    .line 137
    .line 138
    .line 139
    iget-object v5, v4, Lo1/J;->q:Lo1/O;

    .line 140
    .line 141
    if-eqz v5, :cond_6

    .line 142
    .line 143
    sget-object v6, Lo1/O$a;->IsPlacedInLookahead:Lo1/O$a;

    .line 144
    .line 145
    iput-object v6, v5, Lo1/O;->T:Lo1/O$a;

    .line 146
    .line 147
    :cond_6
    iget-object v5, p0, Lo1/E;->i0:Lo1/b0;

    .line 148
    .line 149
    iget-object v6, v5, Lo1/b0;->d:Lo1/d0;

    .line 150
    .line 151
    if-eqz v0, :cond_7

    .line 152
    .line 153
    iget-object v7, v0, Lo1/E;->i0:Lo1/b0;

    .line 154
    .line 155
    iget-object v7, v7, Lo1/b0;->c:Lo1/v;

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_7
    move-object v7, v3

    .line 159
    :goto_4
    iput-object v7, v6, Lo1/d0;->V:Lo1/d0;

    .line 160
    .line 161
    iput-object p1, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 162
    .line 163
    if-eqz v0, :cond_8

    .line 164
    .line 165
    iget v6, v0, Lo1/E;->Q:I

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_8
    const/4 v6, -0x1

    .line 169
    :goto_5
    add-int/2addr v6, v2

    .line 170
    iput v6, p0, Lo1/E;->Q:I

    .line 171
    .line 172
    iget-object v6, p0, Lo1/E;->o0:LO0/i;

    .line 173
    .line 174
    if-eqz v6, :cond_9

    .line 175
    .line 176
    invoke-virtual {p0, v6}, Lo1/E;->m(LO0/i;)V

    .line 177
    .line 178
    .line 179
    :cond_9
    iput-object v3, p0, Lo1/E;->o0:LO0/i;

    .line 180
    .line 181
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getLayoutNodes()LF/B;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    iget v6, p0, Lo1/E;->b:I

    .line 186
    .line 187
    invoke-virtual {v3, v6, p0}, LF/B;->i(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    iget-object v3, p0, Lo1/E;->H:Lo1/E;

    .line 191
    .line 192
    if-eqz v3, :cond_a

    .line 193
    .line 194
    iget-object v3, v3, Lo1/E;->j:Lo1/E;

    .line 195
    .line 196
    if-nez v3, :cond_b

    .line 197
    .line 198
    :cond_a
    iget-object v3, p0, Lo1/E;->j:Lo1/E;

    .line 199
    .line 200
    :cond_b
    invoke-virtual {p0, v3}, Lo1/E;->m0(Lo1/E;)V

    .line 201
    .line 202
    .line 203
    iget-object v3, p0, Lo1/E;->j:Lo1/E;

    .line 204
    .line 205
    if-nez v3, :cond_c

    .line 206
    .line 207
    const/16 v3, 0x200

    .line 208
    .line 209
    invoke-virtual {v5, v3}, Lo1/b0;->d(I)Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_c

    .line 214
    .line 215
    invoke-virtual {p0, p0}, Lo1/E;->m0(Lo1/E;)V

    .line 216
    .line 217
    .line 218
    :cond_c
    iget-boolean v3, p0, Lo1/E;->t0:Z

    .line 219
    .line 220
    if-nez v3, :cond_d

    .line 221
    .line 222
    iget-object v3, v5, Lo1/b0;->f:LO0/i$c;

    .line 223
    .line 224
    :goto_6
    if-eqz v3, :cond_d

    .line 225
    .line 226
    invoke-virtual {v3}, LO0/i$c;->h2()V

    .line 227
    .line 228
    .line 229
    iget-object v3, v3, LO0/i$c;->f:LO0/i$c;

    .line 230
    .line 231
    goto :goto_6

    .line 232
    :cond_d
    iget-object v3, p0, Lo1/E;->l:Lo1/a0;

    .line 233
    .line 234
    iget-object v3, v3, Lo1/a0;->a:LB0/c;

    .line 235
    .line 236
    iget-object v6, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 237
    .line 238
    iget v3, v3, LB0/c;->c:I

    .line 239
    .line 240
    :goto_7
    if-ge v1, v3, :cond_e

    .line 241
    .line 242
    aget-object v7, v6, v1

    .line 243
    .line 244
    check-cast v7, Lo1/E;

    .line 245
    .line 246
    invoke-virtual {v7, p1}, Lo1/E;->n(Landroidx/compose/ui/platform/a;)V

    .line 247
    .line 248
    .line 249
    add-int/lit8 v1, v1, 0x1

    .line 250
    .line 251
    goto :goto_7

    .line 252
    :cond_e
    iget-boolean v1, p0, Lo1/E;->t0:Z

    .line 253
    .line 254
    if-nez v1, :cond_f

    .line 255
    .line 256
    invoke-virtual {v5}, Lo1/b0;->e()V

    .line 257
    .line 258
    .line 259
    :cond_f
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 260
    .line 261
    .line 262
    if-eqz v0, :cond_10

    .line 263
    .line 264
    invoke-virtual {v0}, Lo1/E;->P()V

    .line 265
    .line 266
    .line 267
    :cond_10
    iget-object v0, p0, Lo1/E;->p0:LR1/b$e;

    .line 268
    .line 269
    if-eqz v0, :cond_11

    .line 270
    .line 271
    invoke-virtual {v0, p1}, LR1/b$e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    :cond_11
    invoke-virtual {v4}, Lo1/J;->j()V

    .line 275
    .line 276
    .line 277
    iget-boolean v0, p0, Lo1/E;->t0:Z

    .line 278
    .line 279
    if-nez v0, :cond_12

    .line 280
    .line 281
    const/16 v0, 0x8

    .line 282
    .line 283
    invoke-virtual {v5, v0}, Lo1/b0;->d(I)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_12

    .line 288
    .line 289
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 290
    .line 291
    .line 292
    :cond_12
    iget-object p1, p1, Landroidx/compose/ui/platform/a;->q0:LP0/b;

    .line 293
    .line 294
    if-eqz p1, :cond_13

    .line 295
    .line 296
    invoke-virtual {p0}, Lo1/E;->u()Lw1/q;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    if-eqz v0, :cond_13

    .line 301
    .line 302
    sget-object v1, Lw1/D;->q:Lw1/K;

    .line 303
    .line 304
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 305
    .line 306
    invoke-virtual {v0, v1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    if-ne v0, v2, :cond_13

    .line 311
    .line 312
    iget-object v0, p1, LP0/b;->h:LF/C;

    .line 313
    .line 314
    iget v1, p0, Lo1/E;->b:I

    .line 315
    .line 316
    invoke-virtual {v0, v1}, LF/C;->b(I)Z

    .line 317
    .line 318
    .line 319
    iget p0, p0, Lo1/E;->b:I

    .line 320
    .line 321
    iget-object v0, p1, LP0/b;->a:LP0/q;

    .line 322
    .line 323
    iget-object p1, p1, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 324
    .line 325
    invoke-virtual {v0, p1, p0, v2}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 326
    .line 327
    .line 328
    :cond_13
    return-void
.end method

.method public final n0(Lp1/p1;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lo1/E;->d0:Lp1/p1;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_8

    .line 8
    .line 9
    iput-object p1, p0, Lo1/E;->d0:Lp1/p1;

    .line 10
    .line 11
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 12
    .line 13
    iget-object p0, p0, Lo1/b0;->f:LO0/i$c;

    .line 14
    .line 15
    iget p1, p0, LO0/i$c;->d:I

    .line 16
    .line 17
    const/16 v0, 0x10

    .line 18
    .line 19
    and-int/2addr p1, v0

    .line 20
    if-eqz p1, :cond_8

    .line 21
    .line 22
    :goto_0
    if-eqz p0, :cond_8

    .line 23
    .line 24
    iget p1, p0, LO0/i$c;->c:I

    .line 25
    .line 26
    and-int/2addr p1, v0

    .line 27
    if-eqz p1, :cond_7

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    move-object v1, p0

    .line 31
    move-object v2, p1

    .line 32
    :goto_1
    if-eqz v1, :cond_7

    .line 33
    .line 34
    instance-of v3, v1, Lo1/D0;

    .line 35
    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    check-cast v1, Lo1/D0;

    .line 39
    .line 40
    invoke-interface {v1}, Lo1/D0;->W1()V

    .line 41
    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_0
    iget v3, v1, LO0/i$c;->c:I

    .line 45
    .line 46
    and-int/2addr v3, v0

    .line 47
    if-eqz v3, :cond_6

    .line 48
    .line 49
    instance-of v3, v1, Lo1/m;

    .line 50
    .line 51
    if-eqz v3, :cond_6

    .line 52
    .line 53
    move-object v3, v1

    .line 54
    check-cast v3, Lo1/m;

    .line 55
    .line 56
    iget-object v3, v3, Lo1/m;->M:LO0/i$c;

    .line 57
    .line 58
    const/4 v4, 0x0

    .line 59
    move v5, v4

    .line 60
    :goto_2
    const/4 v6, 0x1

    .line 61
    if-eqz v3, :cond_5

    .line 62
    .line 63
    iget v7, v3, LO0/i$c;->c:I

    .line 64
    .line 65
    and-int/2addr v7, v0

    .line 66
    if-eqz v7, :cond_4

    .line 67
    .line 68
    add-int/lit8 v5, v5, 0x1

    .line 69
    .line 70
    if-ne v5, v6, :cond_1

    .line 71
    .line 72
    move-object v1, v3

    .line 73
    goto :goto_3

    .line 74
    :cond_1
    if-nez v2, :cond_2

    .line 75
    .line 76
    new-instance v2, LB0/c;

    .line 77
    .line 78
    new-array v6, v0, [LO0/i$c;

    .line 79
    .line 80
    invoke-direct {v2, v4, v6}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    if-eqz v1, :cond_3

    .line 84
    .line 85
    invoke-virtual {v2, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v1, p1

    .line 89
    :cond_3
    invoke-virtual {v2, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    :goto_3
    iget-object v3, v3, LO0/i$c;->f:LO0/i$c;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_5
    if-ne v5, v6, :cond_6

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_6
    :goto_4
    invoke-static {v2}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    goto :goto_1

    .line 103
    :cond_7
    iget p1, p0, LO0/i$c;->d:I

    .line 104
    .line 105
    and-int/2addr p1, v0

    .line 106
    if-eqz p1, :cond_8

    .line 107
    .line 108
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_8
    return-void
.end method

.method public final o()V
    .locals 5

    .line 1
    iget-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 2
    .line 3
    iput-object v0, p0, Lo1/E;->g0:Lo1/E$f;

    .line 4
    .line 5
    sget-object v0, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 6
    .line 7
    iput-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 8
    .line 9
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    iget p0, p0, LB0/c;->c:I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    if-ge v1, p0, :cond_1

    .line 19
    .line 20
    aget-object v2, v0, v1

    .line 21
    .line 22
    check-cast v2, Lo1/E;

    .line 23
    .line 24
    iget-object v3, v2, Lo1/E;->f0:Lo1/E$f;

    .line 25
    .line 26
    sget-object v4, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 27
    .line 28
    if-eq v3, v4, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2}, Lo1/E;->o()V

    .line 31
    .line 32
    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public final o0()V
    .locals 6

    .line 1
    iget v0, p0, Lo1/E;->k:I

    .line 2
    .line 3
    if-lez v0, :cond_3

    .line 4
    .line 5
    iget-boolean v0, p0, Lo1/E;->y:Z

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lo1/E;->y:Z

    .line 11
    .line 12
    iget-object v1, p0, Lo1/E;->x:LB0/c;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    new-instance v1, LB0/c;

    .line 17
    .line 18
    const/16 v2, 0x10

    .line 19
    .line 20
    new-array v2, v2, [Lo1/E;

    .line 21
    .line 22
    invoke-direct {v1, v0, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lo1/E;->x:LB0/c;

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v1}, LB0/c;->o()V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lo1/E;->l:Lo1/a0;

    .line 31
    .line 32
    iget-object v2, v2, Lo1/a0;->a:LB0/c;

    .line 33
    .line 34
    iget-object v3, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 35
    .line 36
    iget v2, v2, LB0/c;->c:I

    .line 37
    .line 38
    :goto_0
    if-ge v0, v2, :cond_2

    .line 39
    .line 40
    aget-object v4, v3, v0

    .line 41
    .line 42
    check-cast v4, Lo1/E;

    .line 43
    .line 44
    iget-boolean v5, v4, Lo1/E;->a:Z

    .line 45
    .line 46
    if-eqz v5, :cond_1

    .line 47
    .line 48
    invoke-virtual {v4}, Lo1/E;->K()LB0/c;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    iget v5, v1, LB0/c;->c:I

    .line 53
    .line 54
    invoke-virtual {v1, v5, v4}, LB0/c;->f(ILB0/c;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-virtual {v1, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 65
    .line 66
    iget-object v0, p0, Lo1/J;->p:Lo1/T;

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    iput-boolean v1, v0, Lo1/T;->c0:Z

    .line 70
    .line 71
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 72
    .line 73
    if-eqz p0, :cond_3

    .line 74
    .line 75
    iput-boolean v1, p0, Lo1/O;->W:Z

    .line 76
    .line 77
    :cond_3
    return-void
.end method

.method public final p()V
    .locals 5

    .line 1
    iget-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 2
    .line 3
    iput-object v0, p0, Lo1/E;->g0:Lo1/E$f;

    .line 4
    .line 5
    sget-object v0, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 6
    .line 7
    iput-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 8
    .line 9
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    iget p0, p0, LB0/c;->c:I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    if-ge v1, p0, :cond_1

    .line 19
    .line 20
    aget-object v2, v0, v1

    .line 21
    .line 22
    check-cast v2, Lo1/E;

    .line 23
    .line 24
    iget-object v3, v2, Lo1/E;->f0:Lo1/E$f;

    .line 25
    .line 26
    sget-object v4, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 27
    .line 28
    if-ne v3, v4, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2}, Lo1/E;->p()V

    .line 31
    .line 32
    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public final q(I)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    if-ge v2, p1, :cond_0

    .line 9
    .line 10
    const-string v3, "  "

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string v2, "|-"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lo1/E;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iget-object v2, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 40
    .line 41
    iget p0, p0, LB0/c;->c:I

    .line 42
    .line 43
    move v3, v1

    .line 44
    :goto_1
    if-ge v3, p0, :cond_1

    .line 45
    .line 46
    aget-object v4, v2, v3

    .line 47
    .line 48
    check-cast v4, Lo1/E;

    .line 49
    .line 50
    add-int/lit8 v5, p1, 0x1

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Lo1/E;->q(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-nez p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    add-int/lit8 p1, p1, -0x1

    .line 73
    .line 74
    invoke-virtual {p0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    const-string p1, "substring(...)"

    .line 79
    .line 80
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    return-object p0
.end method

.method public final r()V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v1, "Cannot detach node that is already detached!  Tree: "

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v3}, Lo1/E;->q(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Ll1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 33
    .line 34
    .line 35
    new-instance p0, Lai/h;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    iget-object v5, p0, Lo1/E;->j0:Lo1/J;

    .line 46
    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    invoke-virtual {v4}, Lo1/E;->N()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4}, Lo1/E;->P()V

    .line 53
    .line 54
    .line 55
    iget-object v4, v5, Lo1/J;->p:Lo1/T;

    .line 56
    .line 57
    sget-object v6, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 58
    .line 59
    iput-object v6, v4, Lo1/T;->x:Lo1/E$f;

    .line 60
    .line 61
    iget-object v4, v5, Lo1/J;->q:Lo1/O;

    .line 62
    .line 63
    if-eqz v4, :cond_2

    .line 64
    .line 65
    iput-object v6, v4, Lo1/O;->k:Lo1/E$f;

    .line 66
    .line 67
    :cond_2
    iget-object v4, v5, Lo1/J;->p:Lo1/T;

    .line 68
    .line 69
    iget-object v4, v4, Lo1/T;->a0:Lo1/G;

    .line 70
    .line 71
    iput-boolean v0, v4, Lo1/a;->b:Z

    .line 72
    .line 73
    iput-boolean v3, v4, Lo1/a;->c:Z

    .line 74
    .line 75
    iput-boolean v3, v4, Lo1/a;->e:Z

    .line 76
    .line 77
    iput-boolean v3, v4, Lo1/a;->d:Z

    .line 78
    .line 79
    iput-boolean v3, v4, Lo1/a;->f:Z

    .line 80
    .line 81
    iput-boolean v3, v4, Lo1/a;->g:Z

    .line 82
    .line 83
    iput-object v2, v4, Lo1/a;->h:Lo1/b;

    .line 84
    .line 85
    iget-object v4, v5, Lo1/J;->q:Lo1/O;

    .line 86
    .line 87
    if-eqz v4, :cond_3

    .line 88
    .line 89
    iget-object v4, v4, Lo1/O;->U:Lo1/K;

    .line 90
    .line 91
    if-eqz v4, :cond_3

    .line 92
    .line 93
    iput-boolean v0, v4, Lo1/a;->b:Z

    .line 94
    .line 95
    iput-boolean v3, v4, Lo1/a;->c:Z

    .line 96
    .line 97
    iput-boolean v3, v4, Lo1/a;->e:Z

    .line 98
    .line 99
    iput-boolean v3, v4, Lo1/a;->d:Z

    .line 100
    .line 101
    iput-boolean v3, v4, Lo1/a;->f:Z

    .line 102
    .line 103
    iput-boolean v3, v4, Lo1/a;->g:Z

    .line 104
    .line 105
    iput-object v2, v4, Lo1/a;->h:Lo1/b;

    .line 106
    .line 107
    :cond_3
    iget-object v4, p0, Lo1/E;->i0:Lo1/b0;

    .line 108
    .line 109
    iget-object v6, v4, Lo1/b0;->d:Lo1/d0;

    .line 110
    .line 111
    iget-object v7, v4, Lo1/b0;->c:Lo1/v;

    .line 112
    .line 113
    iget-object v7, v7, Lo1/d0;->U:Lo1/d0;

    .line 114
    .line 115
    :goto_0
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    if-nez v8, :cond_5

    .line 120
    .line 121
    if-eqz v6, :cond_5

    .line 122
    .line 123
    invoke-virtual {v6}, Lo1/d0;->W1()V

    .line 124
    .line 125
    .line 126
    iget-object v8, v6, Lo1/d0;->M:Lo1/E;

    .line 127
    .line 128
    invoke-virtual {v8}, Lo1/E;->h()Z

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    if-eqz v8, :cond_4

    .line 133
    .line 134
    invoke-virtual {v6}, Lo1/d0;->N1()V

    .line 135
    .line 136
    .line 137
    :cond_4
    iget-object v6, v6, Lo1/d0;->U:Lo1/d0;

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_5
    iget-object v6, p0, Lo1/E;->q0:LR1/b$f;

    .line 141
    .line 142
    if-eqz v6, :cond_6

    .line 143
    .line 144
    invoke-virtual {v6, v1}, LR1/b$f;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    :cond_6
    iget-object v6, v4, Lo1/b0;->e:Lo1/I0;

    .line 148
    .line 149
    move-object v7, v6

    .line 150
    :goto_1
    if-eqz v7, :cond_8

    .line 151
    .line 152
    iget-boolean v8, v7, LO0/i$c;->H:Z

    .line 153
    .line 154
    if-eqz v8, :cond_7

    .line 155
    .line 156
    invoke-virtual {v7}, LO0/i$c;->o2()V

    .line 157
    .line 158
    .line 159
    :cond_7
    iget-object v7, v7, LO0/i$c;->e:LO0/i$c;

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_8
    iput-boolean v0, p0, Lo1/E;->T:Z

    .line 163
    .line 164
    iget-object v7, p0, Lo1/E;->l:Lo1/a0;

    .line 165
    .line 166
    iget-object v7, v7, Lo1/a0;->a:LB0/c;

    .line 167
    .line 168
    iget-object v8, v7, LB0/c;->a:[Ljava/lang/Object;

    .line 169
    .line 170
    iget v7, v7, LB0/c;->c:I

    .line 171
    .line 172
    move v9, v3

    .line 173
    :goto_2
    if-ge v9, v7, :cond_9

    .line 174
    .line 175
    aget-object v10, v8, v9

    .line 176
    .line 177
    check-cast v10, Lo1/E;

    .line 178
    .line 179
    invoke-virtual {v10}, Lo1/E;->r()V

    .line 180
    .line 181
    .line 182
    add-int/2addr v9, v0

    .line 183
    goto :goto_2

    .line 184
    :cond_9
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    iput-boolean v3, p0, Lo1/E;->T:Z

    .line 187
    .line 188
    :goto_3
    if-eqz v6, :cond_b

    .line 189
    .line 190
    iget-boolean v7, v6, LO0/i$c;->H:Z

    .line 191
    .line 192
    if-eqz v7, :cond_a

    .line 193
    .line 194
    invoke-virtual {v6}, LO0/i$c;->i2()V

    .line 195
    .line 196
    .line 197
    :cond_a
    iget-object v6, v6, LO0/i$c;->e:LO0/i$c;

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_b
    invoke-virtual {v1}, Landroidx/compose/ui/platform/a;->getLayoutNodes()LF/B;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    iget v7, p0, Lo1/E;->b:I

    .line 205
    .line 206
    invoke-virtual {v6, v7}, LF/B;->g(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    iget-object v6, v1, Landroidx/compose/ui/platform/a;->y0:Lo1/S;

    .line 210
    .line 211
    iget-object v7, v6, Lo1/S;->b:Lo1/o;

    .line 212
    .line 213
    iget-object v8, v7, Lo1/o;->a:Lsa/d;

    .line 214
    .line 215
    invoke-virtual {v8, p0}, Lsa/d;->c(Lo1/E;)Z

    .line 216
    .line 217
    .line 218
    iget-object v8, v7, Lo1/o;->b:Lsa/d;

    .line 219
    .line 220
    invoke-virtual {v8, p0}, Lsa/d;->c(Lo1/E;)Z

    .line 221
    .line 222
    .line 223
    iget-object v7, v7, Lo1/o;->c:Lsa/d;

    .line 224
    .line 225
    invoke-virtual {v7, p0}, Lsa/d;->c(Lo1/E;)Z

    .line 226
    .line 227
    .line 228
    iget-object v6, v6, Lo1/S;->e:LV/P;

    .line 229
    .line 230
    iget-object v6, v6, LV/P;->a:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v6, LB0/c;

    .line 233
    .line 234
    invoke-virtual {v6, p0}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    iput-boolean v0, v1, Landroidx/compose/ui/platform/a;->r0:Z

    .line 238
    .line 239
    iget-object v6, v1, Landroidx/compose/ui/platform/a;->q0:LP0/b;

    .line 240
    .line 241
    if-eqz v6, :cond_c

    .line 242
    .line 243
    iget v7, p0, Lo1/E;->b:I

    .line 244
    .line 245
    iget-object v8, v6, LP0/b;->h:LF/C;

    .line 246
    .line 247
    invoke-virtual {v8, v7}, LF/C;->e(I)Z

    .line 248
    .line 249
    .line 250
    move-result v7

    .line 251
    if-eqz v7, :cond_c

    .line 252
    .line 253
    iget v7, p0, Lo1/E;->b:I

    .line 254
    .line 255
    iget-object v8, v6, LP0/b;->a:LP0/q;

    .line 256
    .line 257
    iget-object v6, v6, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 258
    .line 259
    invoke-virtual {v8, v6, v7, v3}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 260
    .line 261
    .line 262
    :cond_c
    invoke-interface {v1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    invoke-virtual {v6, p0}, Lx1/d;->g(Lo1/E;)V

    .line 267
    .line 268
    .line 269
    iput-object v2, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 270
    .line 271
    invoke-virtual {p0, v2}, Lo1/E;->m0(Lo1/E;)V

    .line 272
    .line 273
    .line 274
    iput v3, p0, Lo1/E;->Q:I

    .line 275
    .line 276
    iget-object v6, v5, Lo1/J;->p:Lo1/T;

    .line 277
    .line 278
    const v7, 0x7fffffff

    .line 279
    .line 280
    .line 281
    iput v7, v6, Lo1/T;->j:I

    .line 282
    .line 283
    iput v7, v6, Lo1/T;->h:I

    .line 284
    .line 285
    iput-boolean v3, v6, Lo1/T;->V:Z

    .line 286
    .line 287
    iget-object v5, v5, Lo1/J;->q:Lo1/O;

    .line 288
    .line 289
    if-eqz v5, :cond_d

    .line 290
    .line 291
    iput v7, v5, Lo1/O;->j:I

    .line 292
    .line 293
    iput v7, v5, Lo1/O;->h:I

    .line 294
    .line 295
    sget-object v6, Lo1/O$a;->IsNotPlaced:Lo1/O$a;

    .line 296
    .line 297
    iput-object v6, v5, Lo1/O;->T:Lo1/O$a;

    .line 298
    .line 299
    :cond_d
    const/16 v5, 0x8

    .line 300
    .line 301
    invoke-virtual {v4, v5}, Lo1/b0;->d(I)Z

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    if-eqz v4, :cond_f

    .line 306
    .line 307
    iget-object v4, p0, Lo1/E;->V:Lw1/q;

    .line 308
    .line 309
    iput-object v2, p0, Lo1/E;->V:Lw1/q;

    .line 310
    .line 311
    iput-boolean v3, p0, Lo1/E;->U:Z

    .line 312
    .line 313
    invoke-interface {v1}, Lo1/q0;->getSemanticsOwner()Lw1/B;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    iget-object v2, v2, Lw1/B;->d:LF/H;

    .line 318
    .line 319
    iget-object v5, v2, LF/P;->a:[Ljava/lang/Object;

    .line 320
    .line 321
    iget v2, v2, LF/P;->b:I

    .line 322
    .line 323
    :goto_4
    if-ge v3, v2, :cond_e

    .line 324
    .line 325
    aget-object v6, v5, v3

    .line 326
    .line 327
    check-cast v6, Lw1/t;

    .line 328
    .line 329
    invoke-interface {v6, p0, v4}, Lw1/t;->b(Lo1/E;Lw1/q;)V

    .line 330
    .line 331
    .line 332
    add-int/2addr v3, v0

    .line 333
    goto :goto_4

    .line 334
    :cond_e
    invoke-virtual {v1}, Landroidx/compose/ui/platform/a;->F()V

    .line 335
    .line 336
    .line 337
    :cond_f
    return-void
.end method

.method public final s(LV0/x;LY0/e;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/b0;->d:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lo1/d0;->Y0(LV0/x;LY0/e;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    invoke-virtual {p0, p1}, Lo1/E;->j0(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    throw p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ls7/x;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " children: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lo1/E;->A()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LB0/c$a;

    .line 23
    .line 24
    iget-object v1, v1, LB0/c$a;->a:LB0/c;

    .line 25
    .line 26
    iget v1, v1, LB0/c;->c:I

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, " measurePolicy: "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lo1/E;->Z:Lm1/a0;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, " deactivated: "

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-boolean p0, p0, Lo1/E;->t0:Z

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public final u()Lw1/q;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lo1/E;->t0:Z

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 12
    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lo1/b0;->d(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p0, p0, Lo1/E;->V:Lw1/q;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public final v()Lo1/E;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final w()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lw1/s;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lo1/E;->A()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final x()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/b0;->d:Lo1/d0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/d0;->D1()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final y()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lm1/Z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 4
    .line 5
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 9
    .line 10
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 11
    .line 12
    invoke-virtual {v1}, Lo1/E;->A()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    iget-boolean v1, p0, Lo1/O;->W:Z

    .line 16
    .line 17
    iget-object v2, p0, Lo1/O;->V:LB0/c;

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2}, LB0/c;->n()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    iget-object v0, v0, Lo1/J;->a:Lo1/E;

    .line 27
    .line 28
    invoke-virtual {v0}, Lo1/E;->K()LB0/c;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v3, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 33
    .line 34
    iget v1, v1, LB0/c;->c:I

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    move v5, v4

    .line 38
    :goto_0
    if-ge v5, v1, :cond_2

    .line 39
    .line 40
    aget-object v6, v3, v5

    .line 41
    .line 42
    check-cast v6, Lo1/E;

    .line 43
    .line 44
    iget v7, v2, LB0/c;->c:I

    .line 45
    .line 46
    if-gt v7, v5, :cond_1

    .line 47
    .line 48
    iget-object v6, v6, Lo1/E;->j0:Lo1/J;

    .line 49
    .line 50
    iget-object v6, v6, Lo1/J;->q:Lo1/O;

    .line 51
    .line 52
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iget-object v6, v6, Lo1/E;->j0:Lo1/J;

    .line 60
    .line 61
    iget-object v6, v6, Lo1/J;->q:Lo1/O;

    .line 62
    .line 63
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v7, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 67
    .line 68
    aget-object v8, v7, v5

    .line 69
    .line 70
    aput-object v6, v7, v5

    .line 71
    .line 72
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-virtual {v0}, Lo1/E;->A()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, LB0/c$a;

    .line 80
    .line 81
    iget-object v0, v0, LB0/c$a;->a:LB0/c;

    .line 82
    .line 83
    iget v0, v0, LB0/c;->c:I

    .line 84
    .line 85
    iget v1, v2, LB0/c;->c:I

    .line 86
    .line 87
    invoke-virtual {v2, v0, v1}, LB0/c;->u(II)V

    .line 88
    .line 89
    .line 90
    iput-boolean v4, p0, Lo1/O;->W:Z

    .line 91
    .line 92
    invoke-virtual {v2}, LB0/c;->n()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public final z()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lm1/Z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/T;->c0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
