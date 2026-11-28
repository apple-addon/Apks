.class public LK3/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final j:I = 0x0

.field public static final k:I = 0x1

.field public static final l:I = 0x2

.field public static final m:I = 0x3

.field public static final n:I = 0x4

.field public static final o:I = 0x5

.field public static final p:I = 0x6

.field public static final q:I = 0x7

.field public static final r:I = 0x8

.field public static final s:[Ljava/lang/String;


# instance fields
.field public final a:LG3/c;

.field public final b:Z

.field public final c:Z

.field public final d:[LO3/m;

.field public e:I

.field public f:Z

.field public g:[LJ3/v;

.field public h:[LJ3/v;

.field public i:[LJ3/v;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-string v6, "delegate"

    .line 2
    .line 3
    const-string v7, "property-based"

    .line 4
    .line 5
    const-string v0, "default"

    .line 6
    .line 7
    const-string v1, "from-String"

    .line 8
    .line 9
    const-string v2, "from-int"

    .line 10
    .line 11
    const-string v3, "from-long"

    .line 12
    .line 13
    const-string v4, "from-double"

    .line 14
    .line 15
    const-string v5, "from-boolean"

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LK3/e;->s:[Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LG3/c;LI3/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/c;",
            "LI3/i<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x9

    .line 5
    .line 6
    new-array v0, v0, [LO3/m;

    .line 7
    .line 8
    iput-object v0, p0, LK3/e;->d:[LO3/m;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, LK3/e;->e:I

    .line 12
    .line 13
    iput-boolean v0, p0, LK3/e;->f:Z

    .line 14
    .line 15
    iput-object p1, p0, LK3/e;->a:LG3/c;

    .line 16
    .line 17
    invoke-virtual {p2}, LI3/i;->b()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput-boolean p1, p0, LK3/e;->b:Z

    .line 22
    .line 23
    sget-object p1, LG3/q;->p:LG3/q;

    .line 24
    .line 25
    invoke-virtual {p2, p1}, LI3/i;->T(LG3/q;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput-boolean p1, p0, LK3/e;->c:Z

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a(LG3/g;LO3/m;[LJ3/v;)LG3/j;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LK3/e;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_3

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    if-eqz p3, :cond_2

    .line 10
    .line 11
    array-length v1, p3

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_2

    .line 14
    .line 15
    aget-object v3, p3, v2

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    move v0, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    :goto_1
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p2, v0}, LO3/m;->E(I)LG3/j;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p3}, LI3/i;->l()LG3/b;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    invoke-virtual {p2, v0}, LO3/m;->B(I)LO3/l;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {v2, p2}, LG3/b;->s(LO3/a;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1, p2, v0}, LG3/g;->I(LO3/a;Ljava/lang/Object;)LG3/k;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v1, p1}, LG3/j;->j0(Ljava/lang/Object;)LG3/j;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    invoke-virtual {v2, p3, p2, v1}, LG3/b;->L0(LI3/i;LO3/a;LG3/j;)LG3/j;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    :cond_4
    :goto_2
    return-object v1

    .line 62
    :cond_5
    :goto_3
    const/4 p1, 0x0

    .line 63
    return-object p1
.end method

.method public final b(LO3/h;)LO3/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LO3/h;",
            ">(TT;)TT;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-boolean v0, p0, LK3/e;->b:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LO3/a;->c()Ljava/lang/reflect/AnnotatedElement;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/reflect/Member;

    .line 12
    .line 13
    iget-boolean v1, p0, LK3/e;->c:Z

    .line 14
    .line 15
    invoke-static {v0, v1}, La4/h;->g(Ljava/lang/reflect/Member;Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object p1
.end method

.method public c(LO3/m;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, LO3/h;->o()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, La4/h;->V(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v0, "valueOf"

    .line 12
    .line 13
    invoke-virtual {p1}, LO3/a;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    :goto_0
    return p1
.end method

.method public d(LO3/m;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public e(LO3/m;Z[LJ3/v;I)V
    .locals 0

    .line 1
    invoke-virtual {p1, p4}, LO3/m;->E(I)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p4}, LG3/j;->o()Z

    .line 6
    .line 7
    .line 8
    move-result p4

    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    const/16 p4, 0x8

    .line 12
    .line 13
    invoke-virtual {p0, p1, p4, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iput-object p3, p0, LK3/e;->h:[LJ3/v;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p4, 0x6

    .line 23
    invoke-virtual {p0, p1, p4, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iput-object p3, p0, LK3/e;->g:[LJ3/v;

    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public f(LO3/m;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public g(LO3/m;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public h(LO3/m;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public i(LO3/m;Z[LJ3/v;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x7

    .line 4
    invoke-virtual {p0, p1, v2, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_3

    .line 9
    .line 10
    array-length p1, p3

    .line 11
    if-le p1, v1, :cond_2

    .line 12
    .line 13
    new-instance p1, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    array-length p2, p3

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, p2, :cond_2

    .line 21
    .line 22
    aget-object v3, p3, v2

    .line 23
    .line 24
    invoke-virtual {v3}, LJ3/v;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    aget-object v4, p3, v2

    .line 35
    .line 36
    invoke-virtual {v4}, LJ3/v;->w()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {p1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/lang/Integer;

    .line 52
    .line 53
    if-nez v4, :cond_1

    .line 54
    .line 55
    :goto_1
    add-int/2addr v2, v1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iget-object p3, p0, LK3/e;->a:LG3/c;

    .line 64
    .line 65
    invoke-virtual {p3}, LG3/c;->x()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-static {p3}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    const/4 v2, 0x4

    .line 74
    new-array v2, v2, [Ljava/lang/Object;

    .line 75
    .line 76
    aput-object v3, v2, v0

    .line 77
    .line 78
    aput-object v4, v2, v1

    .line 79
    .line 80
    const/4 v0, 0x2

    .line 81
    aput-object p2, v2, v0

    .line 82
    .line 83
    const/4 p2, 0x3

    .line 84
    aput-object p3, v2, p2

    .line 85
    .line 86
    const-string p2, "Duplicate creator property \"%s\" (index %s vs %d) for type %s "

    .line 87
    .line 88
    invoke-static {p2, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1

    .line 96
    :cond_2
    iput-object p3, p0, LK3/e;->i:[LJ3/v;

    .line 97
    .line 98
    :cond_3
    return-void
.end method

.method public j(LO3/m;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LK3/e;->p(LO3/m;IZ)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public k(LG3/g;)LJ3/y;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LK3/e;->d:[LO3/m;

    .line 6
    .line 7
    const/4 v2, 0x6

    .line 8
    aget-object v1, v1, v2

    .line 9
    .line 10
    iget-object v3, p0, LK3/e;->g:[LJ3/v;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v3}, LK3/e;->a(LG3/g;LO3/m;[LJ3/v;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object v7

    .line 16
    iget-object v1, p0, LK3/e;->d:[LO3/m;

    .line 17
    .line 18
    const/16 v3, 0x8

    .line 19
    .line 20
    aget-object v1, v1, v3

    .line 21
    .line 22
    iget-object v4, p0, LK3/e;->h:[LJ3/v;

    .line 23
    .line 24
    invoke-virtual {p0, p1, v1, v4}, LK3/e;->a(LG3/g;LO3/m;[LJ3/v;)LG3/j;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v1, p0, LK3/e;->a:LG3/c;

    .line 29
    .line 30
    invoke-virtual {v1}, LG3/c;->E()LG3/j;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v11, LL3/F;

    .line 35
    .line 36
    invoke-direct {v11, v0, v1}, LL3/F;-><init>(LG3/f;LG3/j;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LK3/e;->d:[LO3/m;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    aget-object v5, v0, v1

    .line 43
    .line 44
    aget-object v6, v0, v2

    .line 45
    .line 46
    iget-object v8, p0, LK3/e;->g:[LJ3/v;

    .line 47
    .line 48
    const/4 v1, 0x7

    .line 49
    aget-object v9, v0, v1

    .line 50
    .line 51
    iget-object v10, p0, LK3/e;->i:[LJ3/v;

    .line 52
    .line 53
    move-object v4, v11

    .line 54
    invoke-virtual/range {v4 .. v10}, LL3/F;->M(LO3/m;LO3/m;LG3/j;[LJ3/v;LO3/m;[LJ3/v;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LK3/e;->d:[LO3/m;

    .line 58
    .line 59
    aget-object v0, v0, v3

    .line 60
    .line 61
    iget-object v1, p0, LK3/e;->h:[LJ3/v;

    .line 62
    .line 63
    invoke-virtual {v11, v0, p1, v1}, LL3/F;->G(LO3/m;LG3/j;[LJ3/v;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LK3/e;->d:[LO3/m;

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    aget-object p1, p1, v0

    .line 70
    .line 71
    invoke-virtual {v11, p1}, LL3/F;->N(LO3/m;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, LK3/e;->d:[LO3/m;

    .line 75
    .line 76
    const/4 v0, 0x2

    .line 77
    aget-object p1, p1, v0

    .line 78
    .line 79
    invoke-virtual {v11, p1}, LL3/F;->K(LO3/m;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, LK3/e;->d:[LO3/m;

    .line 83
    .line 84
    const/4 v0, 0x3

    .line 85
    aget-object p1, p1, v0

    .line 86
    .line 87
    invoke-virtual {v11, p1}, LL3/F;->L(LO3/m;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, LK3/e;->d:[LO3/m;

    .line 91
    .line 92
    const/4 v0, 0x4

    .line 93
    aget-object p1, p1, v0

    .line 94
    .line 95
    invoke-virtual {v11, p1}, LL3/F;->I(LO3/m;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, LK3/e;->d:[LO3/m;

    .line 99
    .line 100
    const/4 v0, 0x5

    .line 101
    aget-object p1, p1, v0

    .line 102
    .line 103
    invoke-virtual {v11, p1}, LL3/F;->H(LO3/m;)V

    .line 104
    .line 105
    .line 106
    return-object v11
.end method

.method public l()Z
    .locals 2

    .line 1
    iget-object v0, p0, LK3/e;->d:[LO3/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    :cond_0
    return v1
.end method

.method public m()Z
    .locals 2

    .line 1
    iget-object v0, p0, LK3/e;->d:[LO3/m;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public n()Z
    .locals 2

    .line 1
    iget-object v0, p0, LK3/e;->d:[LO3/m;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public o(LO3/m;)V
    .locals 2

    .line 1
    iget-object v0, p0, LK3/e;->d:[LO3/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK3/e;->b(LO3/h;)LO3/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LO3/m;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p1, v0, v1

    .line 11
    .line 12
    return-void
.end method

.method public p(LO3/m;IZ)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    shl-int v1, v0, p2

    .line 3
    .line 4
    iput-boolean v0, p0, LK3/e;->f:Z

    .line 5
    .line 6
    iget-object v2, p0, LK3/e;->d:[LO3/m;

    .line 7
    .line 8
    aget-object v2, v2, p2

    .line 9
    .line 10
    if-eqz v2, :cond_6

    .line 11
    .line 12
    iget v3, p0, LK3/e;->e:I

    .line 13
    .line 14
    and-int/2addr v3, v1

    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    return v4

    .line 21
    :cond_0
    xor-int/lit8 v3, p3, 0x1

    .line 22
    .line 23
    if-eqz v3, :cond_6

    .line 24
    .line 25
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    if-ne v3, v5, :cond_6

    .line 34
    .line 35
    invoke-virtual {v2, v4}, LO3/m;->F(I)Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {p1, v4}, LO3/m;->F(I)Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    if-ne v3, v5, :cond_5

    .line 44
    .line 45
    invoke-virtual {p0, p1}, LK3/e;->c(LO3/m;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    return v4

    .line 52
    :cond_2
    invoke-virtual {p0, v2}, LK3/e;->c(LO3/m;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    const/4 v3, 0x4

    .line 62
    new-array v3, v3, [Ljava/lang/Object;

    .line 63
    .line 64
    sget-object v5, LK3/e;->s:[Ljava/lang/String;

    .line 65
    .line 66
    aget-object p2, v5, p2

    .line 67
    .line 68
    aput-object p2, v3, v4

    .line 69
    .line 70
    if-eqz p3, :cond_4

    .line 71
    .line 72
    const-string p2, "explicitly marked"

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    const-string p2, "implicitly discovered"

    .line 76
    .line 77
    :goto_0
    aput-object p2, v3, v0

    .line 78
    .line 79
    const/4 p2, 0x2

    .line 80
    aput-object v2, v3, p2

    .line 81
    .line 82
    const/4 p2, 0x3

    .line 83
    aput-object p1, v3, p2

    .line 84
    .line 85
    const-string p1, "Conflicting %s creators: already had %s creator %s, encountered another: %s"

    .line 86
    .line 87
    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v1

    .line 95
    :cond_5
    invoke-virtual {v5, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_6

    .line 100
    .line 101
    return v4

    .line 102
    :cond_6
    :goto_1
    if-eqz p3, :cond_7

    .line 103
    .line 104
    iget p3, p0, LK3/e;->e:I

    .line 105
    .line 106
    or-int/2addr p3, v1

    .line 107
    iput p3, p0, LK3/e;->e:I

    .line 108
    .line 109
    :cond_7
    iget-object p3, p0, LK3/e;->d:[LO3/m;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, LK3/e;->b(LO3/h;)LO3/h;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, LO3/m;

    .line 116
    .line 117
    aput-object p1, p3, p2

    .line 118
    .line 119
    return v0
.end method
