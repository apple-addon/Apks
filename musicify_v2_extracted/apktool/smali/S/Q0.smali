.class public final LS/Q0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;


# instance fields
.field public L:F

.field public M:F

.field public Q:F

.field public T:F

.field public U:Z


# virtual methods
.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 5

    .line 1
    iget v0, p0, LS/Q0;->L:F

    .line 2
    .line 3
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LS/Q0;->Q:F

    .line 8
    .line 9
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v0

    .line 14
    iget v0, p0, LS/Q0;->M:F

    .line 15
    .line 16
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget v2, p0, LS/Q0;->T:F

    .line 21
    .line 22
    invoke-interface {p1, v2}, LO1/c;->x0(F)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/2addr v2, v0

    .line 27
    neg-int v0, v1

    .line 28
    neg-int v3, v2

    .line 29
    invoke-static {v0, v3, p3, p4}, LO1/b;->i(IIJ)J

    .line 30
    .line 31
    .line 32
    move-result-wide v3

    .line 33
    invoke-interface {p2, v3, v4}, Lm1/Z;->z(J)Lm1/y0;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iget v0, p2, Lm1/y0;->a:I

    .line 38
    .line 39
    add-int/2addr v0, v1

    .line 40
    invoke-static {v0, p3, p4}, LO1/b;->g(IJ)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget v1, p2, Lm1/y0;->b:I

    .line 45
    .line 46
    add-int/2addr v1, v2

    .line 47
    invoke-static {v1, p3, p4}, LO1/b;->f(IJ)I

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    new-instance p4, LS/P0;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-direct {p4, p0, v1, p2}, LS/P0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 58
    .line 59
    invoke-interface {p1, v0, p3, p0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method
