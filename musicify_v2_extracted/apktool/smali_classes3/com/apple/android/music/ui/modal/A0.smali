.class public final Lcom/apple/android/music/ui/modal/A0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x66528483

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    const/4 p2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p2, 0x2

    .line 22
    :goto_0
    or-int/2addr p2, p3

    .line 23
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    or-int/2addr p2, v0

    .line 35
    and-int/lit8 v0, p2, 0x13

    .line 36
    .line 37
    const/16 v1, 0x12

    .line 38
    .line 39
    if-ne v0, v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 49
    .line 50
    .line 51
    move-object v1, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    :goto_2
    new-instance v3, LS1/H;

    .line 54
    .line 55
    const/4 v0, 0x5

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-direct {v3, v0, v1, v1}, LS1/H;-><init>(IZZ)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Lcom/apple/android/music/ui/modal/A0$a;

    .line 61
    .line 62
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/ui/modal/A0$a;-><init>(Ljava/lang/String;Loi/a;)V

    .line 63
    .line 64
    .line 65
    const v1, -0x13a3ed43

    .line 66
    .line 67
    .line 68
    const/4 v2, 0x1

    .line 69
    invoke-static {v1, v2, v0, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    shr-int/lit8 p2, p2, 0x3

    .line 74
    .line 75
    and-int/lit8 p2, p2, 0xe

    .line 76
    .line 77
    or-int/lit16 v6, p2, 0xd80

    .line 78
    .line 79
    const/4 v7, 0x2

    .line 80
    const/4 v2, 0x0

    .line 81
    move-object v1, p1

    .line 82
    invoke-static/range {v1 .. v7}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 83
    .line 84
    .line 85
    :goto_3
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    new-instance p2, LSb/a2;

    .line 92
    .line 93
    const/4 v0, 0x1

    .line 94
    invoke-direct {p2, p3, v0, p0, v1}, LSb/a2;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    .line 98
    .line 99
    :cond_4
    return-void
.end method
