.class public final LSb/N1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(FLH0/h;Lz0/n;I)V
    .locals 4

    .line 1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    const v1, 0x42c2bf0f

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    and-int/lit8 v1, p3, 0x6

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p2, p0}, Lz0/q;->d(F)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x2

    .line 23
    :goto_0
    or-int/2addr v1, p3

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, p3

    .line 26
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 27
    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x20

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x10

    .line 40
    .line 41
    :goto_2
    or-int/2addr v1, v0

    .line 42
    :cond_3
    and-int/lit16 v0, p3, 0x180

    .line 43
    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    const/16 v0, 0x100

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_4
    const/16 v0, 0x80

    .line 56
    .line 57
    :goto_3
    or-int/2addr v1, v0

    .line 58
    :cond_5
    and-int/lit16 v0, v1, 0x93

    .line 59
    .line 60
    const/16 v1, 0x92

    .line 61
    .line 62
    if-ne v0, v1, :cond_7

    .line 63
    .line 64
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_6

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_6
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 72
    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_7
    :goto_4
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 76
    .line 77
    invoke-virtual {p2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, LO1/c;

    .line 82
    .line 83
    invoke-interface {v1}, LO1/c;->getDensity()F

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    new-instance v2, LO1/d;

    .line 88
    .line 89
    const/high16 v3, 0x3f800000    # 1.0f

    .line 90
    .line 91
    invoke-direct {v2, v1, v3}, LO1/d;-><init>(FF)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v1, LSb/L1;

    .line 99
    .line 100
    invoke-direct {v1, p0, p1}, LSb/L1;-><init>(FLH0/h;)V

    .line 101
    .line 102
    .line 103
    const v2, 0x5dfaa3cf

    .line 104
    .line 105
    .line 106
    const/4 v3, 0x1

    .line 107
    invoke-static {v2, v3, v1, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const/16 v2, 0x38

    .line 112
    .line 113
    invoke-static {v0, v1, p2, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 114
    .line 115
    .line 116
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    if-eqz p2, :cond_8

    .line 121
    .line 122
    new-instance v0, LSb/I1;

    .line 123
    .line 124
    invoke-direct {v0, p0, p1, p3}, LSb/I1;-><init>(FLH0/h;I)V

    .line 125
    .line 126
    .line 127
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 128
    .line 129
    :cond_8
    return-void
.end method

.method public static final b(Ljava/lang/String;FLO0/i$a;Lz0/n;I)V
    .locals 4

    .line 1
    const-string v0, "initials"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x64019310

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    and-int/lit8 v0, p4, 0x6

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x2

    .line 26
    :goto_0
    or-int/2addr v0, p4

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v0, p4

    .line 29
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 30
    .line 31
    if-nez v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p3, p1}, Lz0/q;->d(F)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    const/16 v1, 0x20

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/16 v1, 0x10

    .line 43
    .line 44
    :goto_2
    or-int/2addr v0, v1

    .line 45
    :cond_3
    or-int/lit16 v0, v0, 0x180

    .line 46
    .line 47
    and-int/lit16 v1, v0, 0x93

    .line 48
    .line 49
    const/16 v2, 0x92

    .line 50
    .line 51
    if-ne v1, v2, :cond_5

    .line 52
    .line 53
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_4

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 61
    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_5
    :goto_3
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 65
    .line 66
    new-instance v1, LSb/M1;

    .line 67
    .line 68
    invoke-direct {v1, p0}, LSb/M1;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const v2, -0x1ea0c6f1

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x1

    .line 75
    invoke-static {v2, v3, v1, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    shr-int/lit8 v0, v0, 0x3

    .line 80
    .line 81
    and-int/lit8 v2, v0, 0xe

    .line 82
    .line 83
    or-int/lit16 v2, v2, 0x180

    .line 84
    .line 85
    and-int/lit8 v0, v0, 0x70

    .line 86
    .line 87
    or-int/2addr v0, v2

    .line 88
    invoke-static {p1, v1, p3, v0}, LSb/N1;->a(FLH0/h;Lz0/n;I)V

    .line 89
    .line 90
    .line 91
    :goto_4
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    if-eqz p3, :cond_6

    .line 96
    .line 97
    new-instance v0, LSb/H1;

    .line 98
    .line 99
    invoke-direct {v0, p0, p1, p2, p4}, LSb/H1;-><init>(Ljava/lang/String;FLO0/i$a;I)V

    .line 100
    .line 101
    .line 102
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 103
    .line 104
    :cond_6
    return-void
.end method
