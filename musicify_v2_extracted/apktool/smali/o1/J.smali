.class public final Lo1/J;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lo1/E;

.field public b:Z

.field public c:Z

.field public d:Lo1/E$d;

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:I

.field public i:I

.field public j:Z

.field public k:Z

.field public l:I

.field public m:Z

.field public n:Z

.field public o:I

.field public final p:Lo1/T;

.field public q:Lo1/O;


# direct methods
.method public constructor <init>(Lo1/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/J;->a:Lo1/E;

    .line 5
    .line 6
    sget-object p1, Lo1/E$d;->Idle:Lo1/E$d;

    .line 7
    .line 8
    iput-object p1, p0, Lo1/J;->d:Lo1/E$d;

    .line 9
    .line 10
    new-instance p1, Lo1/T;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Lo1/T;-><init>(Lo1/J;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lo1/J;->p:Lo1/T;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()Lo1/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/b0;->d:Lo1/d0;

    .line 6
    .line 7
    return-object p0
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lo1/J;->a:Lo1/E;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/E;->j0:Lo1/J;

    .line 4
    .line 5
    iget-object v0, v0, Lo1/J;->d:Lo1/E$d;

    .line 6
    .line 7
    sget-object v1, Lo1/E$d;->LayingOut:Lo1/E$d;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    sget-object v1, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 13
    .line 14
    if-ne v0, v1, :cond_2

    .line 15
    .line 16
    :cond_0
    iget-object v1, p0, Lo1/J;->p:Lo1/T;

    .line 17
    .line 18
    iget-boolean v1, v1, Lo1/T;->d0:Z

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, v2}, Lo1/J;->g(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p0, v2}, Lo1/J;->f(Z)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    sget-object v1, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 30
    .line 31
    if-ne v0, v1, :cond_4

    .line 32
    .line 33
    iget-object v0, p0, Lo1/J;->q:Lo1/O;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iget-boolean v0, v0, Lo1/O;->X:Z

    .line 38
    .line 39
    if-ne v0, v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0, v2}, Lo1/J;->i(Z)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    invoke-virtual {p0, v2}, Lo1/J;->h(Z)V

    .line 46
    .line 47
    .line 48
    :cond_4
    return-void
.end method

.method public final c(J)V
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lo1/E$d;->LookaheadMeasuring:Lo1/E$d;

    .line 6
    .line 7
    iget-object v1, p0, Lo1/O;->f:Lo1/J;

    .line 8
    .line 9
    iput-object v0, v1, Lo1/J;->d:Lo1/E$d;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, v1, Lo1/J;->e:Z

    .line 13
    .line 14
    iput-wide p1, p0, Lo1/O;->b0:J

    .line 15
    .line 16
    iget-object p1, v1, Lo1/J;->a:Lo1/E;

    .line 17
    .line 18
    invoke-static {p1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p2}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iget-object v0, p2, Lo1/A0;->b:Lo1/x0;

    .line 27
    .line 28
    iget-object p2, p2, Lo1/A0;->a:LM0/t;

    .line 29
    .line 30
    iget-object p0, p0, Lo1/O;->c0:Lo1/O$e;

    .line 31
    .line 32
    invoke-virtual {p2, p1, v0, p0}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    iput-boolean p0, v1, Lo1/J;->f:Z

    .line 37
    .line 38
    iput-boolean p0, v1, Lo1/J;->g:Z

    .line 39
    .line 40
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iget-object p2, v1, Lo1/J;->p:Lo1/T;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    iput-boolean p0, p2, Lo1/T;->Y:Z

    .line 49
    .line 50
    iput-boolean p0, p2, Lo1/T;->Z:Z

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iput-boolean p0, p2, Lo1/T;->X:Z

    .line 54
    .line 55
    :goto_0
    sget-object p0, Lo1/E$d;->Idle:Lo1/E$d;

    .line 56
    .line 57
    iput-object p0, v1, Lo1/J;->d:Lo1/E$d;

    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method public final d(I)V
    .locals 3

    .line 1
    iget v0, p0, Lo1/J;->l:I

    .line 2
    .line 3
    iput p1, p0, Lo1/J;->l:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    move v1, v2

    .line 15
    :cond_1
    if-eq v0, v1, :cond_4

    .line 16
    .line 17
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 18
    .line 19
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    :goto_1
    if-eqz p0, :cond_4

    .line 30
    .line 31
    if-nez p1, :cond_3

    .line 32
    .line 33
    iget p1, p0, Lo1/J;->l:I

    .line 34
    .line 35
    add-int/lit8 p1, p1, -0x1

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lo1/J;->d(I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    iget p1, p0, Lo1/J;->l:I

    .line 42
    .line 43
    add-int/2addr p1, v2

    .line 44
    invoke-virtual {p0, p1}, Lo1/J;->d(I)V

    .line 45
    .line 46
    .line 47
    :cond_4
    return-void
.end method

.method public final e(I)V
    .locals 3

    .line 1
    iget v0, p0, Lo1/J;->o:I

    .line 2
    .line 3
    iput p1, p0, Lo1/J;->o:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    move v1, v2

    .line 15
    :cond_1
    if-eq v0, v1, :cond_4

    .line 16
    .line 17
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 18
    .line 19
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    :goto_1
    if-eqz p0, :cond_4

    .line 30
    .line 31
    if-nez p1, :cond_3

    .line 32
    .line 33
    iget p1, p0, Lo1/J;->o:I

    .line 34
    .line 35
    add-int/lit8 p1, p1, -0x1

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lo1/J;->e(I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    iget p1, p0, Lo1/J;->o:I

    .line 42
    .line 43
    add-int/2addr p1, v2

    .line 44
    invoke-virtual {p0, p1}, Lo1/J;->e(I)V

    .line 45
    .line 46
    .line 47
    :cond_4
    return-void
.end method

.method public final f(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo1/J;->k:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput-boolean p1, p0, Lo1/J;->k:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lo1/J;->j:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget p1, p0, Lo1/J;->l:I

    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lo1/J;->d(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    iget-boolean p1, p0, Lo1/J;->j:Z

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    iget p1, p0, Lo1/J;->l:I

    .line 28
    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lo1/J;->d(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final g(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo1/J;->j:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput-boolean p1, p0, Lo1/J;->j:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lo1/J;->k:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget p1, p0, Lo1/J;->l:I

    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lo1/J;->d(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    iget-boolean p1, p0, Lo1/J;->k:Z

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    iget p1, p0, Lo1/J;->l:I

    .line 28
    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lo1/J;->d(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final h(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo1/J;->n:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput-boolean p1, p0, Lo1/J;->n:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lo1/J;->m:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget p1, p0, Lo1/J;->o:I

    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lo1/J;->e(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    iget-boolean p1, p0, Lo1/J;->m:Z

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    iget p1, p0, Lo1/J;->o:I

    .line 28
    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lo1/J;->e(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final i(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo1/J;->m:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput-boolean p1, p0, Lo1/J;->m:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lo1/J;->n:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget p1, p0, Lo1/J;->o:I

    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lo1/J;->e(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    iget-boolean p1, p0, Lo1/J;->n:Z

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    iget p1, p0, Lo1/J;->o:I

    .line 28
    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lo1/J;->e(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final j()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo1/J;->p:Lo1/T;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/T;->U:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    const/4 v3, 0x0

    .line 7
    iget-object v4, p0, Lo1/J;->a:Lo1/E;

    .line 8
    .line 9
    iget-object v5, v0, Lo1/T;->f:Lo1/J;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v5}, Lo1/J;->a()Lo1/d0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lo1/d0;->d()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-boolean v1, v0, Lo1/T;->T:Z

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iput-boolean v3, v0, Lo1/T;->T:Z

    .line 30
    .line 31
    invoke-virtual {v5}, Lo1/J;->a()Lo1/d0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lo1/d0;->d()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, v0, Lo1/T;->U:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {v4}, Lo1/E;->H()Lo1/E;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-static {v0, v3, v2}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 51
    .line 52
    if-eqz p0, :cond_6

    .line 53
    .line 54
    iget-object v0, p0, Lo1/O;->a0:Ljava/lang/Object;

    .line 55
    .line 56
    iget-object v1, p0, Lo1/O;->f:Lo1/J;

    .line 57
    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lo1/d0;->l1()Lo1/N;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 72
    .line 73
    invoke-virtual {v0}, Lo1/d0;->d()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    iget-boolean v0, p0, Lo1/O;->Z:Z

    .line 81
    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    iput-boolean v3, p0, Lo1/O;->Z:Z

    .line 86
    .line 87
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Lo1/d0;->l1()Lo1/N;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 99
    .line 100
    invoke-virtual {v0}, Lo1/d0;->d()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iput-object v0, p0, Lo1/O;->a0:Ljava/lang/Object;

    .line 105
    .line 106
    invoke-static {v4}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    if-eqz p0, :cond_5

    .line 111
    .line 112
    invoke-virtual {v4}, Lo1/E;->H()Lo1/E;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    if-eqz p0, :cond_6

    .line 117
    .line 118
    invoke-static {p0, v3, v2}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_5
    invoke-virtual {v4}, Lo1/E;->H()Lo1/E;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-eqz p0, :cond_6

    .line 127
    .line 128
    invoke-static {p0, v3, v2}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 129
    .line 130
    .line 131
    :cond_6
    :goto_1
    return-void
.end method
