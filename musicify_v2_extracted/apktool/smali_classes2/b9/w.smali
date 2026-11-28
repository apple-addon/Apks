.class public final Lb9/w;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Loi/l;Loi/a;Lz0/n;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x414f7bff

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p5

    .line 18
    invoke-virtual {p4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    invoke-virtual {p4, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    const/16 v1, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v1, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr v0, v1

    .line 42
    invoke-virtual {p4, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    const/16 v1, 0x800

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v1, 0x400

    .line 52
    .line 53
    :goto_3
    or-int/2addr v0, v1

    .line 54
    and-int/lit16 v0, v0, 0x493

    .line 55
    .line 56
    const/16 v1, 0x492

    .line 57
    .line 58
    if-ne v0, v1, :cond_5

    .line 59
    .line 60
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 68
    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_5
    :goto_4
    new-instance v0, Lb9/w$a;

    .line 72
    .line 73
    invoke-direct {v0, p0, p3, p1, p2}, Lb9/w$a;-><init>(Ljava/lang/String;Loi/a;Ljava/lang/String;Loi/l;)V

    .line 74
    .line 75
    .line 76
    const v1, -0x572ae8ca

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x1

    .line 80
    invoke-static {v1, v2, v0, p4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const/4 v1, 0x0

    .line 85
    const/16 v3, 0x30

    .line 86
    .line 87
    invoke-static {v1, v0, p4, v3, v2}, La9/s;->a(LO0/i;LH0/h;Lz0/n;II)V

    .line 88
    .line 89
    .line 90
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 91
    .line 92
    const v1, 0x7f0700e6

    .line 93
    .line 94
    .line 95
    invoke-static {p4, v1}, LE1/M;->f(Lz0/n;I)F

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0, p4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    :goto_5
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 107
    .line 108
    .line 109
    move-result-object p4

    .line 110
    if-eqz p4, :cond_6

    .line 111
    .line 112
    new-instance v0, Lb9/v;

    .line 113
    .line 114
    move-object v1, p0

    .line 115
    move-object v2, p1

    .line 116
    move-object v3, p2

    .line 117
    move-object v4, p3

    .line 118
    move v5, p5

    .line 119
    invoke-direct/range {v0 .. v5}, Lb9/v;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/l;Loi/a;I)V

    .line 120
    .line 121
    .line 122
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 123
    .line 124
    :cond_6
    return-void
.end method
