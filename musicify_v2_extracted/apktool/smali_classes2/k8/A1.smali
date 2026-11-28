.class public final Lk8/A1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lj8/C;Lz0/n;I)V
    .locals 9

    .line 1
    const-string v0, "selectedLocationState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x3dbbef82

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p1, v0

    .line 23
    :goto_0
    or-int/2addr p1, p2

    .line 24
    and-int/lit8 p1, p1, 0x3

    .line 25
    .line 26
    if-ne p1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_1
    const p1, 0x7f140911

    .line 40
    .line 41
    .line 42
    invoke-static {v6, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance p1, Lk8/A1$a;

    .line 47
    .line 48
    invoke-direct {p1, p0}, Lk8/A1$a;-><init>(Lj8/C;)V

    .line 49
    .line 50
    .line 51
    const v0, 0x50d705eb

    .line 52
    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    invoke-static {v0, v2, p1, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    sget-object p1, LRb/n;->f:Lz0/E1;

    .line 60
    .line 61
    invoke-virtual {v6, p1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lbc/f;

    .line 66
    .line 67
    iget-object v5, p1, Lbc/f;->k:La0/g;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    const/4 v3, 0x0

    .line 71
    const/16 v7, 0xc00

    .line 72
    .line 73
    const/4 v8, 0x6

    .line 74
    invoke-static/range {v1 .. v8}, Lk8/y1;->a(Ljava/lang/String;Loi/a;LO0/i;LH0/h;La0/g;Lz0/n;II)V

    .line 75
    .line 76
    .line 77
    :goto_2
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    new-instance v0, LS/O;

    .line 84
    .line 85
    invoke-direct {v0, p0, p2}, LS/O;-><init>(Lj8/C;I)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 89
    .line 90
    :cond_3
    return-void
.end method
