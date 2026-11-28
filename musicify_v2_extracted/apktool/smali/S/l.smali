.class public final LS/l;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "LO0/c;",
            "Lm1/a0;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "LO0/c;",
            "Lm1/a0;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LS/o;

.field public static final d:LS/l$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, LS/l;->c(Z)LF/K;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sput-object v0, LS/l;->a:LF/K;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, LS/l;->c(Z)LF/K;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sput-object v1, LS/l;->b:LF/K;

    .line 14
    .line 15
    new-instance v1, LS/o;

    .line 16
    .line 17
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 18
    .line 19
    invoke-direct {v1, v2, v0}, LS/o;-><init>(LO0/c;Z)V

    .line 20
    .line 21
    .line 22
    sput-object v1, LS/l;->c:LS/o;

    .line 23
    .line 24
    sget-object v0, LS/l$a;->a:LS/l$a;

    .line 25
    .line 26
    sput-object v0, LS/l;->d:LS/l$a;

    .line 27
    .line 28
    return-void
.end method

.method public static final a(LO0/i;Lz0/n;I)V
    .locals 6

    .line 1
    const v0, -0xc96ce69

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x6

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    or-int/2addr v0, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p2

    .line 25
    :goto_1
    and-int/lit8 v2, v0, 0x3

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    if-eq v2, v1, :cond_2

    .line 29
    .line 30
    move v1, v3

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    const/4 v1, 0x0

    .line 33
    :goto_2
    and-int/2addr v0, v3

    .line 34
    invoke-virtual {p1, v0, v1}, Lz0/q;->s(IZ)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    iget-wide v0, p1, Lz0/q;->T:J

    .line 41
    .line 42
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-static {p0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1}, Lz0/q;->T()Lz0/J0;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 60
    .line 61
    invoke-virtual {p1}, Lz0/q;->G()V

    .line 62
    .line 63
    .line 64
    iget-boolean v5, p1, Lz0/q;->S:Z

    .line 65
    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    invoke-virtual {p1, v4}, Lz0/q;->H(Loi/a;)V

    .line 69
    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    invoke-virtual {p1}, Lz0/q;->r()V

    .line 73
    .line 74
    .line 75
    :goto_3
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 76
    .line 77
    sget-object v5, LS/l;->d:LS/l$a;

    .line 78
    .line 79
    invoke-static {v5, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 80
    .line 81
    .line 82
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 83
    .line 84
    invoke-static {v2, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 88
    .line 89
    invoke-static {p1, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 90
    .line 91
    .line 92
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 93
    .line 94
    invoke-static {v1, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 102
    .line 103
    invoke-static {p1, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v3}, Lz0/q;->Y(Z)V

    .line 107
    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_4
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 111
    .line 112
    .line 113
    :goto_4
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-eqz p1, :cond_5

    .line 118
    .line 119
    new-instance v0, LS/j;

    .line 120
    .line 121
    invoke-direct {v0, p0, p2}, LS/j;-><init>(LO0/i;I)V

    .line 122
    .line 123
    .line 124
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 125
    .line 126
    :cond_5
    return-void
.end method

.method public static final b(Lm1/y0$a;Lm1/y0;Lm1/Z;LO1/n;IILO0/c;)V
    .locals 7

    .line 1
    invoke-interface {p2}, Lm1/u;->d()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    instance-of v0, p2, LS/i;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p2, LS/i;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p2, 0x0

    .line 13
    :goto_0
    if-eqz p2, :cond_2

    .line 14
    .line 15
    iget-object p2, p2, LS/i;->L:LO0/e;

    .line 16
    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move-object v0, p2

    .line 21
    goto :goto_2

    .line 22
    :cond_2
    :goto_1
    move-object v0, p6

    .line 23
    :goto_2
    iget p2, p1, Lm1/y0;->a:I

    .line 24
    .line 25
    iget p6, p1, Lm1/y0;->b:I

    .line 26
    .line 27
    int-to-long v1, p2

    .line 28
    const/16 p2, 0x20

    .line 29
    .line 30
    shl-long/2addr v1, p2

    .line 31
    int-to-long v3, p6

    .line 32
    const-wide v5, 0xffffffffL

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v3, v5

    .line 38
    or-long/2addr v1, v3

    .line 39
    int-to-long v3, p4

    .line 40
    shl-long/2addr v3, p2

    .line 41
    int-to-long p4, p5

    .line 42
    and-long/2addr p4, v5

    .line 43
    or-long/2addr v3, p4

    .line 44
    move-object v5, p3

    .line 45
    invoke-interface/range {v0 .. v5}, LO0/c;->a(JJLO1/n;)J

    .line 46
    .line 47
    .line 48
    move-result-wide p2

    .line 49
    invoke-static {p0, p1, p2, p3}, Lm1/y0$a;->j(Lm1/y0$a;Lm1/y0;J)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public static final c(Z)LF/K;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LF/K<",
            "LO0/c;",
            "Lm1/a0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LF/K;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, LF/K;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 9
    .line 10
    new-instance v2, LS/o;

    .line 11
    .line 12
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object v1, LO0/c$a;->b:LO0/e;

    .line 19
    .line 20
    new-instance v2, LS/o;

    .line 21
    .line 22
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object v1, LO0/c$a;->c:LO0/e;

    .line 29
    .line 30
    new-instance v2, LS/o;

    .line 31
    .line 32
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object v1, LO0/c$a;->d:LO0/e;

    .line 39
    .line 40
    new-instance v2, LS/o;

    .line 41
    .line 42
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 49
    .line 50
    new-instance v2, LS/o;

    .line 51
    .line 52
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object v1, LO0/c$a;->f:LO0/e;

    .line 59
    .line 60
    new-instance v2, LS/o;

    .line 61
    .line 62
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object v1, LO0/c$a;->g:LO0/e;

    .line 69
    .line 70
    new-instance v2, LS/o;

    .line 71
    .line 72
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    sget-object v1, LO0/c$a;->h:LO0/e;

    .line 79
    .line 80
    new-instance v2, LS/o;

    .line 81
    .line 82
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    sget-object v1, LO0/c$a;->i:LO0/e;

    .line 89
    .line 90
    new-instance v2, LS/o;

    .line 91
    .line 92
    invoke-direct {v2, v1, p0}, LS/o;-><init>(LO0/c;Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    return-object v0
.end method

.method public static final d(LO0/c;Z)Lm1/a0;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object v0, LS/l;->a:LF/K;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, LS/l;->b:LF/K;

    .line 7
    .line 8
    :goto_0
    invoke-virtual {v0, p0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lm1/a0;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, LS/o;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, LS/o;-><init>(LO0/c;Z)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-object v0
.end method
