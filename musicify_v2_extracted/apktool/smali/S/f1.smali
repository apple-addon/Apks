.class public final LS/f1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LS/I;

.field public static final b:LS/I;

.field public static final c:LS/I;

.field public static final d:LS/G1;

.field public static final e:LS/G1;

.field public static final f:LS/G1;

.field public static final g:LS/G1;

.field public static final h:LS/G1;

.field public static final i:LS/G1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LS/I;

    .line 2
    .line 3
    sget-object v1, LS/G;->Horizontal:LS/G;

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LS/I;-><init>(LS/G;F)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LS/f1;->a:LS/I;

    .line 11
    .line 12
    new-instance v0, LS/I;

    .line 13
    .line 14
    sget-object v3, LS/G;->Vertical:LS/G;

    .line 15
    .line 16
    invoke-direct {v0, v3, v2}, LS/I;-><init>(LS/G;F)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LS/f1;->b:LS/I;

    .line 20
    .line 21
    new-instance v0, LS/I;

    .line 22
    .line 23
    sget-object v4, LS/G;->Both:LS/G;

    .line 24
    .line 25
    invoke-direct {v0, v4, v2}, LS/I;-><init>(LS/G;F)V

    .line 26
    .line 27
    .line 28
    sput-object v0, LS/f1;->c:LS/I;

    .line 29
    .line 30
    sget-object v0, LO0/c$a;->n:LO0/e$a;

    .line 31
    .line 32
    new-instance v2, LS/G1;

    .line 33
    .line 34
    new-instance v5, LBa/b0;

    .line 35
    .line 36
    invoke-direct {v5, v0}, LBa/b0;-><init>(LO0/c$b;)V

    .line 37
    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    invoke-direct {v2, v1, v6, v5, v0}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    sput-object v2, LS/f1;->d:LS/G1;

    .line 44
    .line 45
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 46
    .line 47
    new-instance v2, LS/G1;

    .line 48
    .line 49
    new-instance v5, LBa/b0;

    .line 50
    .line 51
    invoke-direct {v5, v0}, LBa/b0;-><init>(LO0/c$b;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v2, v1, v6, v5, v0}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sput-object v2, LS/f1;->e:LS/G1;

    .line 58
    .line 59
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    .line 60
    .line 61
    new-instance v1, LS/G1;

    .line 62
    .line 63
    new-instance v2, LS/E1;

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-direct {v2, v0, v5}, LS/E1;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    invoke-direct {v1, v3, v6, v2, v0}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sput-object v1, LS/f1;->f:LS/G1;

    .line 73
    .line 74
    sget-object v0, LO0/c$a;->j:LO0/e$b;

    .line 75
    .line 76
    new-instance v1, LS/G1;

    .line 77
    .line 78
    new-instance v2, LS/E1;

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    invoke-direct {v2, v0, v5}, LS/E1;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v1, v3, v6, v2, v0}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    sput-object v1, LS/f1;->g:LS/G1;

    .line 88
    .line 89
    sget-object v0, LO0/c$a;->e:LO0/e;

    .line 90
    .line 91
    new-instance v1, LS/G1;

    .line 92
    .line 93
    new-instance v2, LS/F1;

    .line 94
    .line 95
    invoke-direct {v2, v0}, LS/F1;-><init>(LO0/c;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {v1, v4, v6, v2, v0}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    sput-object v1, LS/f1;->h:LS/G1;

    .line 102
    .line 103
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 104
    .line 105
    new-instance v1, LS/G1;

    .line 106
    .line 107
    new-instance v2, LS/F1;

    .line 108
    .line 109
    invoke-direct {v2, v0}, LS/F1;-><init>(LO0/c;)V

    .line 110
    .line 111
    .line 112
    invoke-direct {v1, v4, v6, v2, v0}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    sput-object v1, LS/f1;->i:LS/G1;

    .line 116
    .line 117
    return-void
.end method

.method public static final a(LO0/i;FF)LO0/i;
    .locals 1

    .line 1
    new-instance v0, LS/n1;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LS/n1;-><init>(FF)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic b(LO0/i;FFI)LO0/i;
    .locals 2

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move p1, v1

    .line 8
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    move p2, v1

    .line 13
    :cond_1
    invoke-static {p0, p1, p2}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final c(LO0/i;F)LO0/i;
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpg-float v0, p1, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LS/f1;->b:LS/I;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LS/I;

    .line 11
    .line 12
    sget-object v1, LS/G;->Vertical:LS/G;

    .line 13
    .line 14
    invoke-direct {v0, v1, p1}, LS/I;-><init>(LS/G;F)V

    .line 15
    .line 16
    .line 17
    move-object p1, v0

    .line 18
    :goto_0
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final d(LO0/i;F)LO0/i;
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpg-float v0, p1, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LS/f1;->c:LS/I;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LS/I;

    .line 11
    .line 12
    sget-object v1, LS/G;->Both:LS/G;

    .line 13
    .line 14
    invoke-direct {v0, v1, p1}, LS/I;-><init>(LS/G;F)V

    .line 15
    .line 16
    .line 17
    move-object p1, v0

    .line 18
    :goto_0
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final e(LO0/i;F)LO0/i;
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpg-float v0, p1, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LS/f1;->a:LS/I;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LS/I;

    .line 11
    .line 12
    sget-object v1, LS/G;->Horizontal:LS/G;

    .line 13
    .line 14
    invoke-direct {v0, v1, p1}, LS/I;-><init>(LS/G;F)V

    .line 15
    .line 16
    .line 17
    move-object p1, v0

    .line 18
    :goto_0
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final f(LO0/i;F)LO0/i;
    .locals 8

    .line 1
    new-instance v0, LS/e1;

    .line 2
    .line 3
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v7, 0x5

    .line 9
    move v4, p1

    .line 10
    move v2, p1

    .line 11
    invoke-direct/range {v0 .. v7}, LS/e1;-><init>(FFFFZLp1/G0$a;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final g(LO0/i;FF)LO0/i;
    .locals 8

    .line 1
    new-instance v0, LS/e1;

    .line 2
    .line 3
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v7, 0x5

    .line 9
    move v2, p1

    .line 10
    move v4, p2

    .line 11
    invoke-direct/range {v0 .. v7}, LS/e1;-><init>(FFFFZLp1/G0$a;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static synthetic h(LO0/i;FFI)LO0/i;
    .locals 2

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move p1, v1

    .line 8
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    move p2, v1

    .line 13
    :cond_1
    invoke-static {p0, p1, p2}, LS/f1;->g(LO0/i;FF)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final i(LO0/i;F)LO0/i;
    .locals 8

    .line 1
    new-instance v0, LS/e1;

    .line 2
    .line 3
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v7, 0x5

    .line 9
    move v4, p1

    .line 10
    move v2, p1

    .line 11
    invoke-direct/range {v0 .. v7}, LS/e1;-><init>(FFFFZLp1/G0$a;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static j()LO0/i;
    .locals 8

    .line 1
    sget v2, Lk8/z1;->e:F

    .line 2
    .line 3
    new-instance v0, LS/e1;

    .line 4
    .line 5
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v7, 0x5

    .line 9
    const/4 v3, 0x0

    .line 10
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct/range {v0 .. v7}, LS/e1;-><init>(FFFFZLp1/G0$a;I)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final k(LO0/i;F)LO0/i;
    .locals 7

    .line 1
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 2
    .line 3
    new-instance v0, LS/e1;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    move v2, p1

    .line 7
    move v3, p1

    .line 8
    move v4, p1

    .line 9
    move v1, p1

    .line 10
    invoke-direct/range {v0 .. v6}, LS/e1;-><init>(FFFFZLp1/G0$a;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final l(LO0/i;FF)LO0/i;
    .locals 7

    .line 1
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 2
    .line 3
    new-instance v0, LS/e1;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    move v3, p1

    .line 7
    move v4, p2

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    invoke-direct/range {v0 .. v6}, LS/e1;-><init>(FFFFZLp1/G0$a;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static m(LO0/i;FFFFI)LO0/i;
    .locals 9

    .line 1
    and-int/lit8 v0, p5, 0x2

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v4, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v4, p2

    .line 10
    :goto_0
    and-int/lit8 p2, p5, 0x4

    .line 11
    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    move v5, v1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v5, p3

    .line 17
    :goto_1
    and-int/lit8 p2, p5, 0x8

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    move v6, v1

    .line 22
    goto :goto_2

    .line 23
    :cond_2
    move v6, p4

    .line 24
    :goto_2
    new-instance v2, LS/e1;

    .line 25
    .line 26
    sget-object v8, Lp1/G0;->a:Lp1/G0$a;

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    move v3, p1

    .line 30
    invoke-direct/range {v2 .. v8}, LS/e1;-><init>(FFFFZLp1/G0$a;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static final n(LO0/i;F)LO0/i;
    .locals 7

    .line 1
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 2
    .line 3
    new-instance v0, LS/e1;

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    move v2, p1

    .line 7
    move v3, p1

    .line 8
    move v4, p1

    .line 9
    move v1, p1

    .line 10
    invoke-direct/range {v0 .. v6}, LS/e1;-><init>(FFFFZLp1/G0$a;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final o(JLO0/i;)LO0/i;
    .locals 1

    .line 1
    invoke-static {p0, p1}, LO1/h;->c(J)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, LO1/h;->b(J)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p2, v0, p0}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final p(LO0/i;FF)LO0/i;
    .locals 7

    .line 1
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 2
    .line 3
    new-instance v0, LS/e1;

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    move v3, p1

    .line 7
    move v4, p2

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    invoke-direct/range {v0 .. v6}, LS/e1;-><init>(FFFFZLp1/G0$a;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final q(LO0/i;FFFF)LO0/i;
    .locals 7

    .line 1
    new-instance v0, LS/e1;

    .line 2
    .line 3
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move v3, p3

    .line 9
    move v4, p4

    .line 10
    invoke-direct/range {v0 .. v6}, LS/e1;-><init>(FFFFZLp1/G0$a;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic r(LO0/i;FFFI)LO0/i;
    .locals 2

    .line 1
    and-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move p2, v1

    .line 8
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move p3, v1

    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3, v1}, LS/f1;->q(LO0/i;FFFF)LO0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final s(LO0/i;F)LO0/i;
    .locals 8

    .line 1
    new-instance v0, LS/e1;

    .line 2
    .line 3
    sget-object v6, Lp1/G0;->a:Lp1/G0$a;

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/16 v7, 0xa

    .line 9
    .line 10
    move v3, p1

    .line 11
    move v1, p1

    .line 12
    invoke-direct/range {v0 .. v7}, LS/e1;-><init>(FFFFZLp1/G0$a;I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static t(LO0/i;FFI)LO0/i;
    .locals 10

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v3, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v3, p1

    .line 10
    :goto_0
    and-int/lit8 p1, p3, 0x2

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    move v5, v1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v5, p2

    .line 17
    :goto_1
    new-instance v2, LS/e1;

    .line 18
    .line 19
    sget-object v8, Lp1/G0;->a:Lp1/G0$a;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const/16 v9, 0xa

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x1

    .line 26
    invoke-direct/range {v2 .. v9}, LS/e1;-><init>(FFFFZLp1/G0$a;I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static final u(LO0/i;LO0/c$c;Z)LO0/i;
    .locals 4

    .line 1
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    sget-object p1, LS/f1;->f:LS/G1;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, LO0/c$a;->j:LO0/e$b;

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    if-nez p2, :cond_1

    .line 23
    .line 24
    sget-object p1, LS/f1;->g:LS/G1;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance v0, LS/G1;

    .line 28
    .line 29
    sget-object v1, LS/G;->Vertical:LS/G;

    .line 30
    .line 31
    new-instance v2, LS/E1;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-direct {v2, p1, v3}, LS/E1;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v0, v1, p2, v2, p1}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    move-object p1, v0

    .line 41
    :goto_0
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method public static synthetic v(LO0/i;LO0/e$b;I)LO0/i;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, LO0/c$a;->k:LO0/e$b;

    .line 6
    .line 7
    :cond_0
    const/4 p2, 0x0

    .line 8
    invoke-static {p0, p1, p2}, LS/f1;->u(LO0/i;LO0/c$c;Z)LO0/i;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static w(LO0/i;LO0/e;I)LO0/i;
    .locals 3

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object p1, v1

    .line 8
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 p2, 0x1

    .line 15
    :goto_0
    invoke-virtual {p1, v1}, LO0/e;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    if-nez p2, :cond_2

    .line 22
    .line 23
    sget-object p1, LS/f1;->h:LS/G1;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LO0/e;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    if-nez p2, :cond_3

    .line 35
    .line 36
    sget-object p1, LS/f1;->i:LS/G1;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    new-instance v0, LS/G1;

    .line 40
    .line 41
    sget-object v1, LS/G;->Both:LS/G;

    .line 42
    .line 43
    new-instance v2, LS/F1;

    .line 44
    .line 45
    invoke-direct {v2, p1}, LS/F1;-><init>(LO0/c;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v0, v1, p2, v2, p1}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object p1, v0

    .line 52
    :goto_1
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static x(LO0/i;I)LO0/i;
    .locals 4

    .line 1
    sget-object p1, LO0/c$a;->n:LO0/e$a;

    .line 2
    .line 3
    invoke-virtual {p1, p1}, LO0/e$a;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, LS/f1;->d:LS/G1;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, LO0/e$a;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p1, LS/f1;->e:LS/G1;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v0, LS/G1;

    .line 24
    .line 25
    sget-object v1, LS/G;->Horizontal:LS/G;

    .line 26
    .line 27
    new-instance v2, LBa/b0;

    .line 28
    .line 29
    invoke-direct {v2, p1}, LBa/b0;-><init>(LO0/c$b;)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {v0, v1, v3, v2, p1}, LS/G1;-><init>(LS/G;ZLoi/p;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    move-object p1, v0

    .line 37
    :goto_0
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method
