.class public final Lsc/j;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO0/i$a;Lz0/n;I)V
    .locals 9

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x60b389df

    .line 7
    .line 8
    .line 9
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    if-eqz p4, :cond_0

    .line 18
    .line 19
    const/4 p4, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p4, 0x2

    .line 22
    :goto_0
    or-int/2addr p4, p5

    .line 23
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/16 v0, 0x20

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/16 v0, 0x10

    .line 33
    .line 34
    :goto_1
    or-int/2addr p4, v0

    .line 35
    invoke-virtual {v6, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    const/16 v0, 0x100

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/16 v0, 0x80

    .line 45
    .line 46
    :goto_2
    or-int/2addr p4, v0

    .line 47
    or-int/lit16 p4, p4, 0xc00

    .line 48
    .line 49
    and-int/lit16 p4, p4, 0x493

    .line 50
    .line 51
    const/16 v0, 0x492

    .line 52
    .line 53
    if-ne p4, v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 56
    .line 57
    .line 58
    move-result p4

    .line 59
    if-nez p4, :cond_3

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 63
    .line 64
    .line 65
    :goto_3
    move-object v4, p3

    .line 66
    goto :goto_5

    .line 67
    :cond_4
    :goto_4
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    sget-object p4, Lsc/A;->a:Lz0/T;

    .line 70
    .line 71
    invoke-virtual {v6, p4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p4

    .line 75
    check-cast p4, Lsc/q;

    .line 76
    .line 77
    new-instance v0, Lsc/i;

    .line 78
    .line 79
    invoke-direct {v0, p2, p4, p0, p1}, Lsc/i;-><init>(Ljava/lang/String;Lsc/q;Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const p4, 0x496ea8bf

    .line 83
    .line 84
    .line 85
    const/4 v1, 0x1

    .line 86
    invoke-static {p4, v1, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    const/4 v3, 0x0

    .line 91
    const/4 v4, 0x0

    .line 92
    const/4 v1, 0x0

    .line 93
    const/4 v2, 0x0

    .line 94
    const v7, 0x30186

    .line 95
    .line 96
    .line 97
    const/16 v8, 0x1a

    .line 98
    .line 99
    invoke-static/range {v1 .. v8}, Lsc/y;->b(Ljava/lang/String;ZZLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :goto_5
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 104
    .line 105
    .line 106
    move-result-object p3

    .line 107
    if-eqz p3, :cond_5

    .line 108
    .line 109
    new-instance v0, Lsc/h;

    .line 110
    .line 111
    move-object v1, p0

    .line 112
    move-object v2, p1

    .line 113
    move-object v3, p2

    .line 114
    move v5, p5

    .line 115
    invoke-direct/range {v0 .. v5}, Lsc/h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO0/i$a;I)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 119
    .line 120
    :cond_5
    return-void
.end method
