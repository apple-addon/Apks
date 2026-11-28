.class public final synthetic Lcom/apple/android/music/utils/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    const-string p0, "$this$layout"

    .line 8
    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p0, "measurable"

    .line 13
    .line 14
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-wide v0, p3, LO1/a;->a:J

    .line 18
    .line 19
    invoke-static {v0, v1}, LO1/a;->h(J)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    iget-wide v0, p3, LO1/a;->a:J

    .line 24
    .line 25
    invoke-static {v0, v1}, LO1/a;->g(J)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    iget-wide v1, p3, LO1/a;->a:J

    .line 36
    .line 37
    const/4 v7, 0x5

    .line 38
    move v6, v4

    .line 39
    invoke-static/range {v1 .. v7}, LO1/a;->a(JIIIII)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iget p2, p0, Lm1/y0;->a:I

    .line 48
    .line 49
    iget p3, p0, Lm1/y0;->b:I

    .line 50
    .line 51
    invoke-static {p2, p3}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    new-instance p3, Lb9/t;

    .line 56
    .line 57
    invoke-direct {p3, p2, p0}, Lb9/t;-><init>(ILm1/y0;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 61
    .line 62
    invoke-interface {p1, p2, p2, p0, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
