.class public final Lq0/j0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Lo1/B;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 2

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lq0/d0;->a:Lz0/E1;

    .line 6
    .line 7
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    :goto_0
    sget-wide v0, Lq0/d0;->b:J

    .line 23
    .line 24
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    iget p3, p2, Lm1/y0;->a:I

    .line 31
    .line 32
    invoke-static {v0, v1}, LO1/h;->c(J)F

    .line 33
    .line 34
    .line 35
    move-result p4

    .line 36
    invoke-interface {p1, p4}, LO1/c;->x0(F)I

    .line 37
    .line 38
    .line 39
    move-result p4

    .line 40
    invoke-static {p3, p4}, Ljava/lang/Math;->max(II)I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget p3, p2, Lm1/y0;->a:I

    .line 46
    .line 47
    :goto_1
    if-eqz p0, :cond_2

    .line 48
    .line 49
    iget p0, p2, Lm1/y0;->b:I

    .line 50
    .line 51
    invoke-static {v0, v1}, LO1/h;->b(J)F

    .line 52
    .line 53
    .line 54
    move-result p4

    .line 55
    invoke-interface {p1, p4}, LO1/c;->x0(F)I

    .line 56
    .line 57
    .line 58
    move-result p4

    .line 59
    invoke-static {p0, p4}, Ljava/lang/Math;->max(II)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    iget p0, p2, Lm1/y0;->b:I

    .line 65
    .line 66
    :goto_2
    new-instance p4, Lq0/i0;

    .line 67
    .line 68
    invoke-direct {p4, p3, p0, p2}, Lq0/i0;-><init>(IILm1/y0;)V

    .line 69
    .line 70
    .line 71
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 72
    .line 73
    invoke-interface {p1, p3, p0, p2, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method
