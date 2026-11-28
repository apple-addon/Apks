.class public final Lk8/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Loi/l<",
            "-",
            "Lj8/A;",
            "Lkotlin/Unit;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "selectedOptions"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onSelect"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x69db0bde

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int/2addr v0, p4

    .line 28
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/16 v1, 0x100

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v1, 0x80

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v1

    .line 40
    and-int/lit16 v0, v0, 0x93

    .line 41
    .line 42
    const/16 v1, 0x92

    .line 43
    .line 44
    if-ne v0, v1, :cond_3

    .line 45
    .line 46
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    :goto_2
    sget-object v0, LRb/n;->i:Lz0/E1;

    .line 58
    .line 59
    invoke-virtual {p3, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, LN8/q;

    .line 64
    .line 65
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 66
    .line 67
    const-string v2, "concert_hub_genre_bottom_sheet_body"

    .line 68
    .line 69
    invoke-static {v1, v2, p3}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    new-instance v2, Lk8/D0$a;

    .line 74
    .line 75
    invoke-direct {v2, v0, p0, p1, p2}, Lk8/D0$a;-><init>(LN8/q;Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 76
    .line 77
    .line 78
    const v0, -0x7d582e88

    .line 79
    .line 80
    .line 81
    const/4 v3, 0x1

    .line 82
    invoke-static {v0, v3, v2, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const/16 v2, 0x30

    .line 87
    .line 88
    invoke-static {v1, v0, p3, v2}, Lk8/x0;->a(LO0/i;LH0/h;Lz0/n;I)V

    .line 89
    .line 90
    .line 91
    :goto_3
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    if-eqz p3, :cond_4

    .line 96
    .line 97
    new-instance v0, Lk8/B0;

    .line 98
    .line 99
    invoke-direct {v0, p0, p1, p2, p4}, Lk8/B0;-><init>(Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 100
    .line 101
    .line 102
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 103
    .line 104
    :cond_4
    return-void
.end method
