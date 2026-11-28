.class public final Lo1/S;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/S$a;,
        Lo1/S$b;
    }
.end annotation


# instance fields
.field public final a:Lo1/E;

.field public final b:Lo1/o;

.field public c:Z

.field public d:Z

.field public final e:LV/P;

.field public final f:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/q0$a;",
            ">;"
        }
    .end annotation
.end field

.field public final g:J

.field public final h:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/S$a;",
            ">;"
        }
    .end annotation
.end field

.field public i:LO1/a;


# direct methods
.method public constructor <init>(Lo1/E;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/S;->a:Lo1/E;

    .line 5
    .line 6
    new-instance p1, Lo1/o;

    .line 7
    .line 8
    invoke-direct {p1}, Lo1/o;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lo1/S;->b:Lo1/o;

    .line 12
    .line 13
    new-instance p1, LV/P;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v0, LB0/c;

    .line 19
    .line 20
    const/16 v1, 0x10

    .line 21
    .line 22
    new-array v1, v1, [Lo1/E;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v0, v2, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p1, LV/P;->a:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object p1, p0, Lo1/S;->e:LV/P;

    .line 31
    .line 32
    new-instance p1, LB0/c;

    .line 33
    .line 34
    const/16 v0, 0x10

    .line 35
    .line 36
    new-array v1, v0, [Lo1/q0$a;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-direct {p1, v2, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lo1/S;->f:LB0/c;

    .line 43
    .line 44
    const-wide/16 v3, 0x1

    .line 45
    .line 46
    iput-wide v3, p0, Lo1/S;->g:J

    .line 47
    .line 48
    new-instance p1, LB0/c;

    .line 49
    .line 50
    new-array v0, v0, [Lo1/S$a;

    .line 51
    .line 52
    invoke-direct {p1, v2, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lo1/S;->h:LB0/c;

    .line 56
    .line 57
    return-void
.end method

.method public static b(Lo1/E;LO1/a;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lo1/E;->j:Lo1/E;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v2, p0, Lo1/E;->j0:Lo1/J;

    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, v2, Lo1/J;->q:Lo1/O;

    .line 14
    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-wide v2, p1, LO1/a;->a:J

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3}, Lo1/O;->A0(J)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move p1, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object p1, v2, Lo1/J;->q:Lo1/O;

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    iget-object v2, p1, Lo1/O;->H:LO1/a;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    const/4 v2, 0x0

    .line 35
    :goto_0
    if-eqz v2, :cond_1

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-wide v2, v2, LO1/a;->a:J

    .line 43
    .line 44
    invoke-virtual {p1, v2, v3}, Lo1/O;->A0(J)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    :goto_1
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz p1, :cond_6

    .line 53
    .line 54
    if-eqz v0, :cond_6

    .line 55
    .line 56
    iget-object v2, v0, Lo1/E;->j:Lo1/E;

    .line 57
    .line 58
    const/4 v3, 0x3

    .line 59
    if-nez v2, :cond_4

    .line 60
    .line 61
    invoke-static {v0, v1, v3}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 62
    .line 63
    .line 64
    return p1

    .line 65
    :cond_4
    invoke-virtual {p0}, Lo1/E;->F()Lo1/E$f;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    sget-object v4, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 70
    .line 71
    if-ne v2, v4, :cond_5

    .line 72
    .line 73
    invoke-static {v0, v1, v3}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 74
    .line 75
    .line 76
    return p1

    .line 77
    :cond_5
    invoke-virtual {p0}, Lo1/E;->F()Lo1/E$f;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    sget-object v2, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 82
    .line 83
    if-ne p0, v2, :cond_6

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Lo1/E;->d0(Z)V

    .line 86
    .line 87
    .line 88
    :cond_6
    return p1
.end method

.method public static c(Lo1/E;LO1/a;)Z
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo1/E;->Y(LO1/a;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p0}, Lo1/E;->Z(Lo1/E;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    :goto_0
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Lo1/E;->E()Lo1/E$f;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v2, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    invoke-static {v0, v3, p0}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 31
    .line 32
    .line 33
    return p1

    .line 34
    :cond_1
    invoke-virtual {p0}, Lo1/E;->E()Lo1/E$f;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    sget-object v1, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 39
    .line 40
    if-ne p0, v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0, v3}, Lo1/E;->f0(Z)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return p1
.end method

.method public static h(Lo1/E;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-boolean v0, v0, Lo1/J;->e:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lo1/E;->F()Lo1/E$f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 17
    .line 18
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Lo1/O;->U:Lo1/K;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lo1/a;->f()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-ne p0, v2, :cond_1

    .line 31
    .line 32
    :cond_0
    return v2

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public static i(Lo1/E;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo1/E;->D()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lo1/E;->E()Lo1/E$f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 12
    .line 13
    if-ne v0, v1, :cond_2

    .line 14
    .line 15
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 16
    .line 17
    iget-object v0, v0, Lo1/J;->p:Lo1/T;

    .line 18
    .line 19
    iget-object v0, v0, Lo1/T;->a0:Lo1/G;

    .line 20
    .line 21
    invoke-virtual {v0}, Lo1/a;->f()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, v0, Lo1/E;->j0:Lo1/J;

    .line 34
    .line 35
    iget-object v0, v0, Lo1/J;->d:Lo1/E$d;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v0, 0x0

    .line 39
    :goto_0
    sget-object v1, Lo1/E$d;->Measuring:Lo1/E$d;

    .line 40
    .line 41
    if-ne v0, v1, :cond_4

    .line 42
    .line 43
    :cond_2
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-nez p0, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-virtual {p0}, Lo1/E;->h()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    return p0

    .line 58
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 59
    return p0
.end method


# virtual methods
.method public final a(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lo1/S;->e:LV/P;

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lo1/S;->a:Lo1/E;

    .line 10
    .line 11
    iget p1, p0, Lo1/E;->s0:I

    .line 12
    .line 13
    if-lez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, v1, LV/P;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, LB0/c;

    .line 18
    .line 19
    invoke-virtual {p1}, LB0/c;->o()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-boolean v0, p0, Lo1/E;->r0:Z

    .line 26
    .line 27
    :cond_0
    iget-object p0, v1, LV/P;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, LB0/c;

    .line 30
    .line 31
    iget p1, p0, LB0/c;->c:I

    .line 32
    .line 33
    if-eqz p1, :cond_6

    .line 34
    .line 35
    sget-object v2, Lo1/n0;->a:Lo1/n0;

    .line 36
    .line 37
    iget-object v3, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-static {v3, v2, v4, p1}, Lla/f0;->I([Ljava/lang/Object;Ljava/util/Comparator;II)V

    .line 41
    .line 42
    .line 43
    iget p1, p0, LB0/c;->c:I

    .line 44
    .line 45
    iget-object v2, v1, LV/P;->b:Ljava/io/Serializable;

    .line 46
    .line 47
    check-cast v2, [Lo1/E;

    .line 48
    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    array-length v3, v2

    .line 52
    if-ge v3, p1, :cond_2

    .line 53
    .line 54
    :cond_1
    const/16 v2, 0x10

    .line 55
    .line 56
    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    new-array v2, v2, [Lo1/E;

    .line 61
    .line 62
    :cond_2
    const/4 v3, 0x0

    .line 63
    iput-object v3, v1, LV/P;->b:Ljava/io/Serializable;

    .line 64
    .line 65
    :goto_0
    if-ge v4, p1, :cond_3

    .line 66
    .line 67
    iget-object v5, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 68
    .line 69
    aget-object v5, v5, v4

    .line 70
    .line 71
    aput-object v5, v2, v4

    .line 72
    .line 73
    add-int/lit8 v4, v4, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    invoke-virtual {p0}, LB0/c;->o()V

    .line 77
    .line 78
    .line 79
    sub-int/2addr p1, v0

    .line 80
    :goto_1
    const/4 p0, -0x1

    .line 81
    if-ge p0, p1, :cond_5

    .line 82
    .line 83
    aget-object p0, v2, p1

    .line 84
    .line 85
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iget-boolean v0, p0, Lo1/E;->r0:Z

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-static {p0}, LV/P;->a(Lo1/E;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    aput-object v3, v2, p1

    .line 96
    .line 97
    add-int/lit8 p1, p1, -0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    iput-object v2, v1, LV/P;->b:Ljava/io/Serializable;

    .line 101
    .line 102
    :cond_6
    return-void
.end method

.method public final d()V
    .locals 7

    .line 1
    iget-object p0, p0, Lo1/S;->h:LB0/c;

    .line 2
    .line 3
    iget v0, p0, LB0/c;->c:I

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_2

    .line 11
    .line 12
    aget-object v3, v1, v2

    .line 13
    .line 14
    check-cast v3, Lo1/S$a;

    .line 15
    .line 16
    iget-object v4, v3, Lo1/S$a;->a:Lo1/E;

    .line 17
    .line 18
    invoke-virtual {v4}, Lo1/E;->b()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    iget-boolean v4, v3, Lo1/S$a;->b:Z

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    iget-boolean v6, v3, Lo1/S$a;->c:Z

    .line 28
    .line 29
    iget-object v3, v3, Lo1/S$a;->a:Lo1/E;

    .line 30
    .line 31
    if-nez v4, :cond_0

    .line 32
    .line 33
    invoke-static {v3, v6, v5}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    invoke-static {v3, v6, v5}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-virtual {p0}, LB0/c;->o()V

    .line 44
    .line 45
    .line 46
    :cond_3
    return-void
.end method

.method public final e(Lo1/E;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lo1/E;->K()LB0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, LB0/c;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    iget p1, p1, LB0/c;->c:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, p1, :cond_2

    .line 11
    .line 12
    aget-object v2, v0, v1

    .line 13
    .line 14
    check-cast v2, Lo1/E;

    .line 15
    .line 16
    invoke-virtual {v2}, Lo1/E;->S()Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    iget-boolean v3, v2, Lo1/E;->t0:Z

    .line 29
    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    iget-object v3, p0, Lo1/S;->b:Lo1/o;

    .line 33
    .line 34
    invoke-virtual {v3, v2}, Lo1/o;->b(Lo1/E;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    invoke-virtual {v2}, Lo1/E;->T()V

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-virtual {p0, v2}, Lo1/S;->e(Lo1/E;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return-void
.end method

.method public final f(Lo1/E;Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo1/S;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "forceMeasureTheSubtree should be executed during the measureAndLayout pass"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lo1/E;->j0:Lo1/J;

    .line 13
    .line 14
    iget-boolean v0, v0, Lo1/J;->e:Z

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {p1}, Lo1/E;->D()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    :goto_0
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const-string v0, "node not yet measured"

    .line 24
    .line 25
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    invoke-virtual {p0, p1, p2}, Lo1/S;->g(Lo1/E;Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final g(Lo1/E;Z)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lo1/E;->K()LB0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    iget v0, v0, LB0/c;->c:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    if-ge v3, v0, :cond_8

    .line 12
    .line 13
    aget-object v4, v1, v3

    .line 14
    .line 15
    check-cast v4, Lo1/E;

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v4}, Lo1/E;->E()Lo1/E$f;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    sget-object v7, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 25
    .line 26
    if-eq v6, v7, :cond_1

    .line 27
    .line 28
    iget-object v6, v4, Lo1/E;->j0:Lo1/J;

    .line 29
    .line 30
    iget-object v6, v6, Lo1/J;->p:Lo1/T;

    .line 31
    .line 32
    iget-object v6, v6, Lo1/T;->a0:Lo1/G;

    .line 33
    .line 34
    invoke-virtual {v6}, Lo1/a;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-eqz v6, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    if-eqz p2, :cond_7

    .line 42
    .line 43
    invoke-virtual {v4}, Lo1/E;->F()Lo1/E$f;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    sget-object v7, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 48
    .line 49
    if-eq v6, v7, :cond_1

    .line 50
    .line 51
    iget-object v6, v4, Lo1/E;->j0:Lo1/J;

    .line 52
    .line 53
    iget-object v6, v6, Lo1/J;->q:Lo1/O;

    .line 54
    .line 55
    if-eqz v6, :cond_7

    .line 56
    .line 57
    iget-object v6, v6, Lo1/O;->U:Lo1/K;

    .line 58
    .line 59
    if-eqz v6, :cond_7

    .line 60
    .line 61
    invoke-virtual {v6}, Lo1/a;->f()Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-ne v6, v5, :cond_7

    .line 66
    .line 67
    :cond_1
    :goto_1
    invoke-static {v4}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    iget-object v7, v4, Lo1/E;->j0:Lo1/J;

    .line 72
    .line 73
    if-eqz v6, :cond_3

    .line 74
    .line 75
    if-nez p2, :cond_3

    .line 76
    .line 77
    iget-boolean v6, v7, Lo1/J;->e:Z

    .line 78
    .line 79
    if-eqz v6, :cond_2

    .line 80
    .line 81
    iget-object v6, p0, Lo1/S;->b:Lo1/o;

    .line 82
    .line 83
    invoke-virtual {v6, v4}, Lo1/o;->b(Lo1/E;)Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_2

    .line 88
    .line 89
    invoke-virtual {p0, v4, v5, v2}, Lo1/S;->m(Lo1/E;ZZ)Z

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_2
    invoke-virtual {p0, v4, v5}, Lo1/S;->f(Lo1/E;Z)V

    .line 94
    .line 95
    .line 96
    :cond_3
    :goto_2
    if-eqz p2, :cond_4

    .line 97
    .line 98
    iget-boolean v5, v7, Lo1/J;->e:Z

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    invoke-virtual {v4}, Lo1/E;->D()Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    :goto_3
    if-eqz v5, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0, v4, p2, v2}, Lo1/S;->m(Lo1/E;ZZ)Z

    .line 108
    .line 109
    .line 110
    :cond_5
    if-eqz p2, :cond_6

    .line 111
    .line 112
    iget-boolean v5, v7, Lo1/J;->e:Z

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_6
    invoke-virtual {v4}, Lo1/E;->D()Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    :goto_4
    if-nez v5, :cond_7

    .line 120
    .line 121
    invoke-virtual {p0, v4, p2}, Lo1/S;->g(Lo1/E;Z)V

    .line 122
    .line 123
    .line 124
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_8
    if-eqz p2, :cond_9

    .line 128
    .line 129
    iget-object v0, p1, Lo1/E;->j0:Lo1/J;

    .line 130
    .line 131
    iget-boolean v0, v0, Lo1/J;->e:Z

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_9
    invoke-virtual {p1}, Lo1/E;->D()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    :goto_5
    if-eqz v0, :cond_a

    .line 139
    .line 140
    invoke-virtual {p0, p1, p2, v2}, Lo1/S;->m(Lo1/E;ZZ)Z

    .line 141
    .line 142
    .line 143
    :cond_a
    return-void
.end method

.method public final j(Loi/a;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo1/S;->b:Lo1/o;

    .line 2
    .line 3
    iget-object v1, p0, Lo1/S;->a:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {v1}, Lo1/E;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    const-string v2, "performMeasureAndLayout called with unattached root"

    .line 12
    .line 13
    invoke-static {v2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v1}, Lo1/E;->h()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    const-string v2, "performMeasureAndLayout called with unplaced root"

    .line 23
    .line 24
    invoke-static {v2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-boolean v2, p0, Lo1/S;->c:Z

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    const-string v2, "performMeasureAndLayout called during measure layout"

    .line 32
    .line 33
    invoke-static {v2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object v2, p0, Lo1/S;->i:LO1/a;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    if-eqz v2, :cond_d

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    iput-boolean v2, p0, Lo1/S;->c:Z

    .line 43
    .line 44
    iput-boolean v2, p0, Lo1/S;->d:Z

    .line 45
    .line 46
    :try_start_0
    invoke-virtual {v0}, Lo1/o;->c()Z

    .line 47
    .line 48
    .line 49
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    iget-object v5, v0, Lo1/o;->a:Lsa/d;

    .line 51
    .line 52
    if-eqz v4, :cond_b

    .line 53
    .line 54
    move v4, v3

    .line 55
    :cond_3
    :goto_0
    iget-object v6, v0, Lo1/o;->c:Lsa/d;

    .line 56
    .line 57
    iget-object v7, v0, Lo1/o;->b:Lsa/d;

    .line 58
    .line 59
    :try_start_1
    iget-object v8, v5, Lsa/d;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v8, Lo1/H0;

    .line 62
    .line 63
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-nez v8, :cond_5

    .line 68
    .line 69
    iget-object v6, v5, Lsa/d;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v6, Lo1/H0;

    .line 72
    .line 73
    invoke-virtual {v6}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, Lo1/E;

    .line 78
    .line 79
    invoke-virtual {v5, v6}, Lsa/d;->c(Lo1/E;)Z

    .line 80
    .line 81
    .line 82
    iget-object v7, v6, Lo1/E;->j:Lo1/E;

    .line 83
    .line 84
    if-eqz v7, :cond_4

    .line 85
    .line 86
    move v7, v2

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    move v7, v3

    .line 89
    :goto_1
    move v8, v3

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    iget-object v8, v7, Lsa/d;->b:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v8, Lo1/H0;

    .line 94
    .line 95
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-nez v8, :cond_7

    .line 100
    .line 101
    iget-object v6, v7, Lsa/d;->b:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v6, Lo1/H0;

    .line 104
    .line 105
    invoke-virtual {v6}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    check-cast v6, Lo1/E;

    .line 110
    .line 111
    invoke-virtual {v7, v6}, Lsa/d;->c(Lo1/E;)Z

    .line 112
    .line 113
    .line 114
    iget-object v7, v6, Lo1/E;->j:Lo1/E;

    .line 115
    .line 116
    if-eqz v7, :cond_6

    .line 117
    .line 118
    move v7, v2

    .line 119
    goto :goto_2

    .line 120
    :cond_6
    move v7, v3

    .line 121
    :goto_2
    move v8, v2

    .line 122
    goto :goto_3

    .line 123
    :cond_7
    iget-object v7, v6, Lsa/d;->b:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v7, Lo1/H0;

    .line 126
    .line 127
    invoke-virtual {v7}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-nez v7, :cond_a

    .line 132
    .line 133
    iget-object v7, v6, Lsa/d;->b:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v7, Lo1/H0;

    .line 136
    .line 137
    invoke-virtual {v7}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    check-cast v7, Lo1/E;

    .line 142
    .line 143
    invoke-virtual {v6, v7}, Lsa/d;->c(Lo1/E;)Z

    .line 144
    .line 145
    .line 146
    move v8, v2

    .line 147
    move-object v6, v7

    .line 148
    move v7, v3

    .line 149
    :goto_3
    invoke-virtual {p0, v6, v7, v8}, Lo1/S;->m(Lo1/E;ZZ)Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-nez v8, :cond_9

    .line 154
    .line 155
    iget-object v8, v6, Lo1/E;->j0:Lo1/J;

    .line 156
    .line 157
    iget-boolean v8, v8, Lo1/J;->f:Z

    .line 158
    .line 159
    if-eqz v8, :cond_8

    .line 160
    .line 161
    sget-object v8, Lo1/y;->LookaheadPlacement:Lo1/y;

    .line 162
    .line 163
    invoke-virtual {v0, v6, v8}, Lo1/o;->a(Lo1/E;Lo1/y;)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :catchall_0
    move-exception p1

    .line 168
    goto :goto_6

    .line 169
    :cond_8
    :goto_4
    invoke-virtual {v6}, Lo1/E;->C()Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-eqz v8, :cond_9

    .line 174
    .line 175
    sget-object v8, Lo1/y;->Placement:Lo1/y;

    .line 176
    .line 177
    invoke-virtual {v0, v6, v8}, Lo1/o;->a(Lo1/E;Lo1/y;)V

    .line 178
    .line 179
    .line 180
    :cond_9
    if-ne v6, v1, :cond_3

    .line 181
    .line 182
    if-eqz v7, :cond_3

    .line 183
    .line 184
    move v4, v2

    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :cond_a
    if-eqz p1, :cond_c

    .line 188
    .line 189
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 190
    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_b
    move v4, v3

    .line 194
    :cond_c
    :goto_5
    iput-boolean v3, p0, Lo1/S;->c:Z

    .line 195
    .line 196
    iput-boolean v3, p0, Lo1/S;->d:Z

    .line 197
    .line 198
    goto :goto_7

    .line 199
    :goto_6
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 200
    :catchall_1
    move-exception p1

    .line 201
    iput-boolean v3, p0, Lo1/S;->c:Z

    .line 202
    .line 203
    iput-boolean v3, p0, Lo1/S;->d:Z

    .line 204
    .line 205
    throw p1

    .line 206
    :cond_d
    move v4, v3

    .line 207
    :goto_7
    iget-object p0, p0, Lo1/S;->f:LB0/c;

    .line 208
    .line 209
    iget-object p1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 210
    .line 211
    iget v0, p0, LB0/c;->c:I

    .line 212
    .line 213
    :goto_8
    if-ge v3, v0, :cond_e

    .line 214
    .line 215
    aget-object v1, p1, v3

    .line 216
    .line 217
    check-cast v1, Lo1/q0$a;

    .line 218
    .line 219
    invoke-interface {v1}, Lo1/q0$a;->i()V

    .line 220
    .line 221
    .line 222
    add-int/lit8 v3, v3, 0x1

    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_e
    invoke-virtual {p0}, LB0/c;->o()V

    .line 226
    .line 227
    .line 228
    return v4
.end method

.method public final k(Lo1/E;J)V
    .locals 4

    .line 1
    iget-boolean v0, p1, Lo1/E;->t0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lo1/S;->a:Lo1/E;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    const-string v1, "measureAndLayout called on root"

    .line 15
    .line 16
    invoke-static {v1}, Ll1/a;->a(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {v0}, Lo1/E;->b()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    const-string v1, "performMeasureAndLayout called with unattached root"

    .line 26
    .line 27
    invoke-static {v1}, Ll1/a;->a(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    invoke-virtual {v0}, Lo1/E;->h()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    const-string v0, "performMeasureAndLayout called with unplaced root"

    .line 37
    .line 38
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    iget-boolean v0, p0, Lo1/S;->c:Z

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    const-string v0, "performMeasureAndLayout called during measure layout"

    .line 46
    .line 47
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_4
    iget-object v0, p0, Lo1/S;->i:LO1/a;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    if-eqz v0, :cond_8

    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    iput-boolean v0, p0, Lo1/S;->c:Z

    .line 57
    .line 58
    iput-boolean v1, p0, Lo1/S;->d:Z

    .line 59
    .line 60
    :try_start_0
    iget-object v2, p0, Lo1/S;->b:Lo1/o;

    .line 61
    .line 62
    iget-object v3, v2, Lo1/o;->a:Lsa/d;

    .line 63
    .line 64
    invoke-virtual {v3, p1}, Lsa/d;->c(Lo1/E;)Z

    .line 65
    .line 66
    .line 67
    iget-object v3, v2, Lo1/o;->b:Lsa/d;

    .line 68
    .line 69
    invoke-virtual {v3, p1}, Lsa/d;->c(Lo1/E;)Z

    .line 70
    .line 71
    .line 72
    iget-object v2, v2, Lo1/o;->c:Lsa/d;

    .line 73
    .line 74
    invoke-virtual {v2, p1}, Lsa/d;->c(Lo1/E;)Z

    .line 75
    .line 76
    .line 77
    new-instance v2, LO1/a;

    .line 78
    .line 79
    invoke-direct {v2, p2, p3}, LO1/a;-><init>(J)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1, v2}, Lo1/S;->b(Lo1/E;LO1/a;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-nez v2, :cond_5

    .line 87
    .line 88
    iget-object v2, p1, Lo1/E;->j0:Lo1/J;

    .line 89
    .line 90
    iget-boolean v2, v2, Lo1/J;->f:Z

    .line 91
    .line 92
    if-eqz v2, :cond_6

    .line 93
    .line 94
    :cond_5
    invoke-virtual {p1}, Lo1/E;->S()Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_6

    .line 105
    .line 106
    invoke-virtual {p1}, Lo1/E;->T()V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :catchall_0
    move-exception p1

    .line 111
    goto :goto_1

    .line 112
    :cond_6
    :goto_0
    invoke-virtual {p0, p1}, Lo1/S;->e(Lo1/E;)V

    .line 113
    .line 114
    .line 115
    new-instance v2, LO1/a;

    .line 116
    .line 117
    invoke-direct {v2, p2, p3}, LO1/a;-><init>(J)V

    .line 118
    .line 119
    .line 120
    invoke-static {p1, v2}, Lo1/S;->c(Lo1/E;LO1/a;)Z

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1}, Lo1/E;->C()Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-eqz p2, :cond_7

    .line 128
    .line 129
    invoke-virtual {p1}, Lo1/E;->h()Z

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    if-eqz p2, :cond_7

    .line 134
    .line 135
    invoke-virtual {p1}, Lo1/E;->c0()V

    .line 136
    .line 137
    .line 138
    iget-object p2, p0, Lo1/S;->e:LV/P;

    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    iget p3, p1, Lo1/E;->s0:I

    .line 144
    .line 145
    if-lez p3, :cond_7

    .line 146
    .line 147
    iget-object p2, p2, LV/P;->a:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast p2, LB0/c;

    .line 150
    .line 151
    invoke-virtual {p2, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    iput-boolean v0, p1, Lo1/E;->r0:Z

    .line 155
    .line 156
    :cond_7
    invoke-virtual {p0}, Lo1/S;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    iput-boolean v1, p0, Lo1/S;->c:Z

    .line 160
    .line 161
    iput-boolean v1, p0, Lo1/S;->d:Z

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 165
    :catchall_1
    move-exception p1

    .line 166
    iput-boolean v1, p0, Lo1/S;->c:Z

    .line 167
    .line 168
    iput-boolean v1, p0, Lo1/S;->d:Z

    .line 169
    .line 170
    throw p1

    .line 171
    :cond_8
    :goto_2
    iget-object p0, p0, Lo1/S;->f:LB0/c;

    .line 172
    .line 173
    iget-object p1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 174
    .line 175
    iget p2, p0, LB0/c;->c:I

    .line 176
    .line 177
    :goto_3
    if-ge v1, p2, :cond_9

    .line 178
    .line 179
    aget-object p3, p1, v1

    .line 180
    .line 181
    check-cast p3, Lo1/q0$a;

    .line 182
    .line 183
    invoke-interface {p3}, Lo1/q0$a;->i()V

    .line 184
    .line 185
    .line 186
    add-int/lit8 v1, v1, 0x1

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_9
    invoke-virtual {p0}, LB0/c;->o()V

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public final l()V
    .locals 5

    .line 1
    iget-object v0, p0, Lo1/S;->b:Lo1/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo1/o;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_5

    .line 8
    .line 9
    iget-object v1, p0, Lo1/S;->a:Lo1/E;

    .line 10
    .line 11
    invoke-virtual {v1}, Lo1/E;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    const-string v2, "performMeasureAndLayout called with unattached root"

    .line 18
    .line 19
    invoke-static {v2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {v1}, Lo1/E;->h()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    const-string v2, "performMeasureAndLayout called with unplaced root"

    .line 29
    .line 30
    invoke-static {v2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-boolean v2, p0, Lo1/S;->c:Z

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    const-string v2, "performMeasureAndLayout called during measure layout"

    .line 38
    .line 39
    invoke-static {v2}, Ll1/a;->a(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v2, p0, Lo1/S;->i:LO1/a;

    .line 43
    .line 44
    if-eqz v2, :cond_5

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    iput-boolean v2, p0, Lo1/S;->c:Z

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    iput-boolean v3, p0, Lo1/S;->d:Z

    .line 51
    .line 52
    :try_start_0
    iget-object v4, v0, Lo1/o;->c:Lsa/d;

    .line 53
    .line 54
    iget-object v4, v4, Lsa/d;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v4, Lo1/H0;

    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-nez v4, :cond_4

    .line 63
    .line 64
    iget-object v0, v0, Lo1/o;->a:Lsa/d;

    .line 65
    .line 66
    iget-object v0, v0, Lsa/d;->b:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lo1/H0;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_4

    .line 75
    .line 76
    iget-object v0, v1, Lo1/E;->j:Lo1/E;

    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0, v1, v2}, Lo1/S;->o(Lo1/E;Z)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    invoke-virtual {p0, v1}, Lo1/S;->n(Lo1/E;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    :goto_0
    invoke-virtual {p0, v1, v3}, Lo1/S;->o(Lo1/E;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    iput-boolean v3, p0, Lo1/S;->c:Z

    .line 93
    .line 94
    iput-boolean v3, p0, Lo1/S;->d:Z

    .line 95
    .line 96
    return-void

    .line 97
    :goto_1
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 98
    :catchall_1
    move-exception v0

    .line 99
    iput-boolean v3, p0, Lo1/S;->c:Z

    .line 100
    .line 101
    iput-boolean v3, p0, Lo1/S;->d:Z

    .line 102
    .line 103
    throw v0

    .line 104
    :cond_5
    return-void
.end method

.method public final m(Lo1/E;ZZ)Z
    .locals 5

    .line 1
    iget-boolean v0, p1, Lo1/E;->t0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, Lo1/E;->h()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x1

    .line 12
    iget-object v3, p1, Lo1/E;->j0:Lo1/J;

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    iget-object v0, v3, Lo1/J;->p:Lo1/T;

    .line 17
    .line 18
    iget-boolean v0, v0, Lo1/T;->W:Z

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    invoke-static {p1}, Lo1/S;->i(Lo1/E;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, Lo1/E;->S()Ljava/lang/Boolean;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    invoke-static {p1}, Lo1/S;->h(Lo1/E;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    iget-object v0, v3, Lo1/J;->p:Lo1/T;

    .line 47
    .line 48
    iget-object v0, v0, Lo1/T;->a0:Lo1/G;

    .line 49
    .line 50
    invoke-virtual {v0}, Lo1/a;->f()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    iget-object v0, v3, Lo1/J;->q:Lo1/O;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    iget-object v0, v0, Lo1/O;->U:Lo1/K;

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-virtual {v0}, Lo1/a;->f()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-ne v0, v2, :cond_1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    :goto_0
    return v1

    .line 72
    :cond_2
    :goto_1
    iget-object v0, p0, Lo1/S;->a:Lo1/E;

    .line 73
    .line 74
    if-ne p1, v0, :cond_3

    .line 75
    .line 76
    iget-object v4, p0, Lo1/S;->i:LO1/a;

    .line 77
    .line 78
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    const/4 v4, 0x0

    .line 83
    :goto_2
    if-eqz p2, :cond_6

    .line 84
    .line 85
    iget-boolean p2, v3, Lo1/J;->e:Z

    .line 86
    .line 87
    if-eqz p2, :cond_4

    .line 88
    .line 89
    invoke-static {p1, v4}, Lo1/S;->b(Lo1/E;LO1/a;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    :cond_4
    if-eqz p3, :cond_e

    .line 94
    .line 95
    if-nez v1, :cond_5

    .line 96
    .line 97
    iget-boolean p2, v3, Lo1/J;->f:Z

    .line 98
    .line 99
    if-eqz p2, :cond_e

    .line 100
    .line 101
    :cond_5
    invoke-virtual {p1}, Lo1/E;->S()Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-eqz p2, :cond_e

    .line 112
    .line 113
    invoke-virtual {p1}, Lo1/E;->T()V

    .line 114
    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_6
    invoke-virtual {p1}, Lo1/E;->D()Z

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-eqz p2, :cond_7

    .line 122
    .line 123
    invoke-static {p1, v4}, Lo1/S;->c(Lo1/E;LO1/a;)Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    goto :goto_3

    .line 128
    :cond_7
    move p2, v1

    .line 129
    :goto_3
    if-eqz p3, :cond_d

    .line 130
    .line 131
    invoke-virtual {p1}, Lo1/E;->C()Z

    .line 132
    .line 133
    .line 134
    move-result p3

    .line 135
    if-eqz p3, :cond_d

    .line 136
    .line 137
    if-eq p1, v0, :cond_8

    .line 138
    .line 139
    invoke-virtual {p1}, Lo1/E;->H()Lo1/E;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    if-eqz p3, :cond_d

    .line 144
    .line 145
    invoke-virtual {p3}, Lo1/E;->h()Z

    .line 146
    .line 147
    .line 148
    move-result p3

    .line 149
    if-ne p3, v2, :cond_d

    .line 150
    .line 151
    iget-object p3, v3, Lo1/J;->p:Lo1/T;

    .line 152
    .line 153
    iget-boolean p3, p3, Lo1/T;->W:Z

    .line 154
    .line 155
    if-eqz p3, :cond_d

    .line 156
    .line 157
    :cond_8
    if-ne p1, v0, :cond_c

    .line 158
    .line 159
    iget-object p3, p1, Lo1/E;->f0:Lo1/E$f;

    .line 160
    .line 161
    sget-object v0, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 162
    .line 163
    if-ne p3, v0, :cond_9

    .line 164
    .line 165
    invoke-virtual {p1}, Lo1/E;->p()V

    .line 166
    .line 167
    .line 168
    :cond_9
    invoke-virtual {p1}, Lo1/E;->H()Lo1/E;

    .line 169
    .line 170
    .line 171
    move-result-object p3

    .line 172
    if-eqz p3, :cond_a

    .line 173
    .line 174
    iget-object p3, p3, Lo1/E;->i0:Lo1/b0;

    .line 175
    .line 176
    iget-object p3, p3, Lo1/b0;->c:Lo1/v;

    .line 177
    .line 178
    if-eqz p3, :cond_a

    .line 179
    .line 180
    iget-object p3, p3, Lo1/L;->x:Lm1/X;

    .line 181
    .line 182
    if-nez p3, :cond_b

    .line 183
    .line 184
    :cond_a
    invoke-static {p1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    invoke-interface {p3}, Lo1/q0;->getPlacementScope()Lm1/y0$a;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    :cond_b
    iget-object v0, v3, Lo1/J;->p:Lo1/T;

    .line 193
    .line 194
    invoke-static {p3, v0, v1, v1}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 195
    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_c
    invoke-virtual {p1}, Lo1/E;->c0()V

    .line 199
    .line 200
    .line 201
    :goto_4
    iget-object p3, p0, Lo1/S;->e:LV/P;

    .line 202
    .line 203
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    iget v0, p1, Lo1/E;->s0:I

    .line 207
    .line 208
    if-lez v0, :cond_d

    .line 209
    .line 210
    iget-object p3, p3, LV/P;->a:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast p3, LB0/c;

    .line 213
    .line 214
    invoke-virtual {p3, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    iput-boolean v2, p1, Lo1/E;->r0:Z

    .line 218
    .line 219
    :cond_d
    move v1, p2

    .line 220
    :cond_e
    :goto_5
    invoke-virtual {p0}, Lo1/S;->d()V

    .line 221
    .line 222
    .line 223
    return v1
.end method

.method public final n(Lo1/E;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lo1/E;->K()LB0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, LB0/c;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    iget p1, p1, LB0/c;->c:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, p1, :cond_3

    .line 11
    .line 12
    aget-object v2, v0, v1

    .line 13
    .line 14
    check-cast v2, Lo1/E;

    .line 15
    .line 16
    invoke-virtual {v2}, Lo1/E;->E()Lo1/E$f;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    sget-object v4, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 21
    .line 22
    if-eq v3, v4, :cond_0

    .line 23
    .line 24
    iget-object v3, v2, Lo1/E;->j0:Lo1/J;

    .line 25
    .line 26
    iget-object v3, v3, Lo1/J;->p:Lo1/T;

    .line 27
    .line 28
    iget-object v3, v3, Lo1/T;->a0:Lo1/G;

    .line 29
    .line 30
    invoke-virtual {v3}, Lo1/a;->f()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    :cond_0
    invoke-static {v2}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    invoke-virtual {p0, v2, v3}, Lo1/S;->o(Lo1/E;Z)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {p0, v2}, Lo1/S;->n(Lo1/E;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    return-void
.end method

.method public final o(Lo1/E;Z)V
    .locals 1

    .line 1
    iget-boolean v0, p1, Lo1/E;->t0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lo1/S;->a:Lo1/E;

    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    iget-object p0, p0, Lo1/S;->i:LO1/a;

    .line 11
    .line 12
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p0, 0x0

    .line 17
    :goto_0
    if-eqz p2, :cond_2

    .line 18
    .line 19
    invoke-static {p1, p0}, Lo1/S;->b(Lo1/E;LO1/a;)Z

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_2
    invoke-static {p1, p0}, Lo1/S;->c(Lo1/E;LO1/a;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final p(Lo1/E;Z)Z
    .locals 4

    .line 1
    iget-object v0, p1, Lo1/E;->j0:Lo1/J;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/J;->d:Lo1/E$d;

    .line 4
    .line 5
    sget-object v1, Lo1/S$b;->a:[I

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
    const/4 v2, 0x0

    .line 15
    if-eq v0, v1, :cond_6

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v0, v3, :cond_6

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v0, v3, :cond_5

    .line 22
    .line 23
    const/4 v3, 0x4

    .line 24
    if-eq v0, v3, :cond_5

    .line 25
    .line 26
    const/4 v3, 0x5

    .line 27
    if-ne v0, v3, :cond_4

    .line 28
    .line 29
    invoke-virtual {p1}, Lo1/E;->D()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    if-nez p2, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    iget-object p2, p1, Lo1/E;->j0:Lo1/J;

    .line 39
    .line 40
    iget-object p2, p2, Lo1/J;->p:Lo1/T;

    .line 41
    .line 42
    iput-boolean v1, p2, Lo1/T;->X:Z

    .line 43
    .line 44
    iget-boolean p2, p1, Lo1/E;->t0:Z

    .line 45
    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {p1}, Lo1/E;->h()Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-nez p2, :cond_2

    .line 54
    .line 55
    invoke-static {p1}, Lo1/S;->i(Lo1/E;)Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-eqz p2, :cond_6

    .line 60
    .line 61
    :cond_2
    invoke-virtual {p1}, Lo1/E;->H()Lo1/E;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-eqz p2, :cond_3

    .line 66
    .line 67
    invoke-virtual {p2}, Lo1/E;->D()Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-ne p2, v1, :cond_3

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p2, p0, Lo1/S;->b:Lo1/o;

    .line 75
    .line 76
    sget-object v0, Lo1/y;->Measurement:Lo1/y;

    .line 77
    .line 78
    invoke-virtual {p2, p1, v0}, Lo1/o;->a(Lo1/E;Lo1/y;)V

    .line 79
    .line 80
    .line 81
    :goto_0
    iget-boolean p0, p0, Lo1/S;->d:Z

    .line 82
    .line 83
    if-nez p0, :cond_6

    .line 84
    .line 85
    return v1

    .line 86
    :cond_4
    new-instance p0, Lai/n;

    .line 87
    .line 88
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 89
    .line 90
    .line 91
    throw p0

    .line 92
    :cond_5
    new-instance v0, Lo1/S$a;

    .line 93
    .line 94
    invoke-direct {v0, p1, v2, p2}, Lo1/S$a;-><init>(Lo1/E;ZZ)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lo1/S;->h:LB0/c;

    .line 98
    .line 99
    invoke-virtual {p0, v0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_6
    :goto_1
    return v2
.end method

.method public final q(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/S;->i:LO1/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-wide v0, v0, LO1/a;->a:J

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p2}, LO1/a;->b(JJ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    if-nez v0, :cond_4

    .line 14
    .line 15
    iget-boolean v0, p0, Lo1/S;->c:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const-string v0, "updateRootConstraints called while measuring"

    .line 20
    .line 21
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    new-instance v0, LO1/a;

    .line 25
    .line 26
    invoke-direct {v0, p1, p2}, LO1/a;-><init>(J)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lo1/S;->i:LO1/a;

    .line 30
    .line 31
    iget-object p1, p0, Lo1/S;->a:Lo1/E;

    .line 32
    .line 33
    iget-object p2, p1, Lo1/E;->j:Lo1/E;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    iget-object v1, p1, Lo1/E;->j0:Lo1/J;

    .line 37
    .line 38
    if-eqz p2, :cond_2

    .line 39
    .line 40
    iput-boolean v0, v1, Lo1/J;->e:Z

    .line 41
    .line 42
    :cond_2
    iget-object v1, v1, Lo1/J;->p:Lo1/T;

    .line 43
    .line 44
    iput-boolean v0, v1, Lo1/T;->X:Z

    .line 45
    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    sget-object p2, Lo1/y;->LookaheadMeasurement:Lo1/y;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    sget-object p2, Lo1/y;->Measurement:Lo1/y;

    .line 52
    .line 53
    :goto_1
    iget-object p0, p0, Lo1/S;->b:Lo1/o;

    .line 54
    .line 55
    invoke-virtual {p0, p1, p2}, Lo1/o;->a(Lo1/E;Lo1/y;)V

    .line 56
    .line 57
    .line 58
    :cond_4
    return-void
.end method
