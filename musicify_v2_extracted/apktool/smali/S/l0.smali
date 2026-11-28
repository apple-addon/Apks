.class public LS/l0;
.super LS/h0;
.source "MusicApp"

# interfaces
.implements Lo1/B;


# instance fields
.field public Q:LS/t1;


# direct methods
.method public constructor <init>(LS/t1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/h0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/l0;->Q:LS/t1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 6

    .line 1
    iget-object v0, p0, LS/h0;->M:LS/t1;

    .line 2
    .line 3
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, p1, v1}, LS/t1;->c(LO1/c;LO1/n;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, LS/h0;->L:LS/t1;

    .line 12
    .line 13
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v1, p1, v2}, LS/t1;->c(LO1/c;LO1/n;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    sub-int/2addr v0, v1

    .line 22
    iget-object v1, p0, LS/h0;->M:LS/t1;

    .line 23
    .line 24
    invoke-interface {v1, p1}, LS/t1;->d(LO1/c;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v2, p0, LS/h0;->L:LS/t1;

    .line 29
    .line 30
    invoke-interface {v2, p1}, LS/t1;->d(LO1/c;)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sub-int/2addr v1, v2

    .line 35
    iget-object v2, p0, LS/h0;->M:LS/t1;

    .line 36
    .line 37
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-interface {v2, p1, v3}, LS/t1;->b(LO1/c;LO1/n;)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    iget-object v3, p0, LS/h0;->L:LS/t1;

    .line 46
    .line 47
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v3, p1, v4}, LS/t1;->b(LO1/c;LO1/n;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    sub-int/2addr v2, v3

    .line 56
    iget-object v3, p0, LS/h0;->M:LS/t1;

    .line 57
    .line 58
    invoke-interface {v3, p1}, LS/t1;->a(LO1/c;)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    iget-object p0, p0, LS/h0;->L:LS/t1;

    .line 63
    .line 64
    invoke-interface {p0, p1}, LS/t1;->a(LO1/c;)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    sub-int/2addr v3, p0

    .line 69
    add-int/2addr v2, v0

    .line 70
    add-int/2addr v3, v1

    .line 71
    neg-int p0, v2

    .line 72
    neg-int v4, v3

    .line 73
    invoke-static {p0, v4, p3, p4}, LO1/b;->i(IIJ)J

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    invoke-interface {p2, v4, v5}, Lm1/Z;->z(J)Lm1/y0;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    iget p2, p0, Lm1/y0;->a:I

    .line 82
    .line 83
    add-int/2addr p2, v2

    .line 84
    invoke-static {p2, p3, p4}, LO1/b;->g(IJ)I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    iget v2, p0, Lm1/y0;->b:I

    .line 89
    .line 90
    add-int/2addr v2, v3

    .line 91
    invoke-static {v2, p3, p4}, LO1/b;->f(IJ)I

    .line 92
    .line 93
    .line 94
    move-result p3

    .line 95
    new-instance p4, LS/k0;

    .line 96
    .line 97
    invoke-direct {p4, v0, v1, p0}, LS/k0;-><init>(IILm1/y0;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 101
    .line 102
    invoke-interface {p1, p2, p3, p0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0
.end method

.method public final r2(LS/t1;)LS/t1;
    .locals 1

    .line 1
    iget-object p0, p0, LS/l0;->Q:LS/t1;

    .line 2
    .line 3
    new-instance v0, LS/k1;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, LS/k1;-><init>(LS/t1;LS/t1;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final s2()V
    .locals 0

    .line 1
    invoke-super {p0}, LS/h0;->s2()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
