.class public final Lcom/apple/android/music/ui/modal/s0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onDismissRequest"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7daf3fba

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    const/4 p3, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p3, 0x2

    .line 22
    :goto_0
    or-int/2addr p3, p4

    .line 23
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr p3, v0

    .line 35
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr p3, v0

    .line 47
    and-int/lit16 v0, p3, 0x93

    .line 48
    .line 49
    const/16 v1, 0x92

    .line 50
    .line 51
    if-ne v0, v1, :cond_4

    .line 52
    .line 53
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 61
    .line 62
    .line 63
    move-object v1, p2

    .line 64
    goto :goto_4

    .line 65
    :cond_4
    :goto_3
    new-instance v3, LS1/H;

    .line 66
    .line 67
    const/4 v0, 0x5

    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-direct {v3, v0, v1, v1}, LS1/H;-><init>(IZZ)V

    .line 70
    .line 71
    .line 72
    new-instance v0, Lcom/apple/android/music/ui/modal/s0$a;

    .line 73
    .line 74
    invoke-direct {v0, p0, p1, p2}, Lcom/apple/android/music/ui/modal/s0$a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 75
    .line 76
    .line 77
    const v1, -0x7052b0c0

    .line 78
    .line 79
    .line 80
    const/4 v2, 0x1

    .line 81
    invoke-static {v1, v2, v0, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    shr-int/lit8 p3, p3, 0x6

    .line 86
    .line 87
    and-int/lit8 p3, p3, 0xe

    .line 88
    .line 89
    or-int/lit16 v6, p3, 0xd80

    .line 90
    .line 91
    const/4 v7, 0x2

    .line 92
    const/4 v2, 0x0

    .line 93
    move-object v1, p2

    .line 94
    invoke-static/range {v1 .. v7}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 95
    .line 96
    .line 97
    :goto_4
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    if-eqz p2, :cond_5

    .line 102
    .line 103
    new-instance p3, Lcom/apple/android/music/ui/modal/q0;

    .line 104
    .line 105
    invoke-direct {p3, p0, p1, v1, p4}, Lcom/apple/android/music/ui/modal/q0;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;I)V

    .line 106
    .line 107
    .line 108
    iput-object p3, p2, Lz0/S0;->d:Loi/p;

    .line 109
    .line 110
    :cond_5
    return-void
.end method
