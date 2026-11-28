.class public final synthetic LN/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LN/d;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    and-int/lit8 p3, p0, 0x6

    .line 12
    .line 13
    if-nez p3, :cond_1

    .line 14
    .line 15
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    const/4 p3, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p3, 0x2

    .line 24
    :goto_0
    or-int/2addr p0, p3

    .line 25
    :cond_1
    and-int/lit8 p3, p0, 0x13

    .line 26
    .line 27
    const/16 v0, 0x12

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x1

    .line 31
    if-eq p3, v0, :cond_2

    .line 32
    .line 33
    move p3, v2

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move p3, v1

    .line 36
    :goto_1
    and-int/2addr p0, v2

    .line 37
    invoke-interface {p2, p0, p3}, Lz0/n;->s(IZ)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_3

    .line 42
    .line 43
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    sget p3, LN/h;->l:F

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-static {p0, v0, p3, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const/high16 p3, 0x3f800000    # 1.0f

    .line 53
    .line 54
    invoke-static {p0, p3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    sget p3, LN/h;->k:F

    .line 59
    .line 60
    invoke-static {p0, p3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    iget-wide v2, p1, LN/d;->c:J

    .line 65
    .line 66
    sget-object p1, LV0/a0;->a:LV0/a0$a;

    .line 67
    .line 68
    invoke-static {p0, v2, v3, p1}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {p0, p2, v1}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-interface {p2}, Lz0/n;->I()V

    .line 77
    .line 78
    .line 79
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0
.end method
