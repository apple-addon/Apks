.class public final LSb/P2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;Lz0/n;I)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/e1;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "sharePlatforms"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x5a44ea4e

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v10

    .line 13
    invoke-virtual {v10, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    invoke-virtual {v10}, Lz0/q;->j()Z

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
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_1
    sget p1, LSb/Q2;->a:F

    .line 40
    .line 41
    new-instance v3, LS/T0;

    .line 42
    .line 43
    invoke-direct {v3, p1, p1, p1, p1}, LS/T0;-><init>(FFFF)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, LS/e;->g(F)LS/e$j;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const p1, 0x770d6be7

    .line 51
    .line 52
    .line 53
    invoke-virtual {v10, p1}, Lz0/q;->P(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v10, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 67
    .line 68
    if-ne v0, p1, :cond_4

    .line 69
    .line 70
    :cond_3
    new-instance v0, LSb/N2;

    .line 71
    .line 72
    const/4 p1, 0x0

    .line 73
    invoke-direct {v0, p0, p1}, LSb/N2;-><init>(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_4
    move-object v9, v0

    .line 80
    check-cast v9, Loi/l;

    .line 81
    .line 82
    const/4 p1, 0x0

    .line 83
    invoke-virtual {v10, p1}, Lz0/q;->Y(Z)V

    .line 84
    .line 85
    .line 86
    const/4 v7, 0x0

    .line 87
    const/4 v8, 0x0

    .line 88
    const/4 v1, 0x0

    .line 89
    const/4 v2, 0x0

    .line 90
    const/4 v5, 0x0

    .line 91
    const/4 v6, 0x0

    .line 92
    const/16 v11, 0x6180

    .line 93
    .line 94
    const/16 v12, 0x1eb

    .line 95
    .line 96
    invoke-static/range {v1 .. v12}, LU/c;->b(LO0/i$a;LU/L;LS/T0;LS/e$e;LO0/e$b;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 97
    .line 98
    .line 99
    :goto_2
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    new-instance v0, LSb/O2;

    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    invoke-direct {v0, p2, v1, p0}, LSb/O2;-><init>(IILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 112
    .line 113
    :cond_5
    return-void
.end method
