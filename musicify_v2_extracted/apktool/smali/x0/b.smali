.class public final synthetic Lx0/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lm1/d0;

    .line 2
    .line 3
    check-cast p2, Lm1/Z;

    .line 4
    .line 5
    check-cast p3, LO1/a;

    .line 6
    .line 7
    sget p0, Lx0/e;->b:F

    .line 8
    .line 9
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    iget-wide v0, p3, LO1/a;->a:J

    .line 14
    .line 15
    mul-int/lit8 p3, p0, 0x2

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v2, p3, v0, v1}, LO1/b;->i(IIJ)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iget v0, p2, Lm1/y0;->b:I

    .line 27
    .line 28
    sub-int/2addr v0, p3

    .line 29
    iget p3, p2, Lm1/y0;->a:I

    .line 30
    .line 31
    new-instance v1, Lx0/c;

    .line 32
    .line 33
    invoke-direct {v1, p0, p2}, Lx0/c;-><init>(ILm1/y0;)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 37
    .line 38
    invoke-interface {p1, p3, v0, p0, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method
