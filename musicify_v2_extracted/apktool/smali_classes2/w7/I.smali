.class public final Lw7/I;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:J

.field public static final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    sget-wide v0, LV0/y;->e:J

    .line 4
    .line 5
    sput-wide v0, Lw7/I;->a:J

    .line 6
    .line 7
    sget-wide v0, Lbc/h;->i:J

    .line 8
    .line 9
    sput-wide v0, Lw7/I;->b:J

    .line 10
    .line 11
    return-void
.end method

.method public static final a(Loi/a;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onClick"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x5fda5787

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    and-int/lit8 v1, p1, 0x3

    .line 25
    .line 26
    if-ne v1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    move-object v2, p0

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    :goto_1
    sget-object v1, Lw7/b;->a:LH0/h;

    .line 41
    .line 42
    shl-int/lit8 p1, p1, 0x3

    .line 43
    .line 44
    and-int/lit8 p1, p1, 0x70

    .line 45
    .line 46
    or-int/lit8 v7, p1, 0x6

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    const-wide/16 v4, 0x0

    .line 50
    .line 51
    const/16 v8, 0xc

    .line 52
    .line 53
    move-object v2, p0

    .line 54
    invoke-static/range {v1 .. v8}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 55
    .line 56
    .line 57
    :goto_2
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    new-instance p1, Lw7/G;

    .line 64
    .line 65
    invoke-direct {p1, p2, v2}, Lw7/G;-><init>(ILoi/a;)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public static final b(Loi/a;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onClick"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x3bcea66b

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    and-int/lit8 v1, p1, 0x3

    .line 25
    .line 26
    if-ne v1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    move-object v2, p0

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    :goto_1
    sget-object v1, Lw7/b;->b:LH0/h;

    .line 41
    .line 42
    shl-int/lit8 p1, p1, 0x3

    .line 43
    .line 44
    and-int/lit8 p1, p1, 0x70

    .line 45
    .line 46
    or-int/lit8 v7, p1, 0x6

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    const-wide/16 v4, 0x0

    .line 50
    .line 51
    const/16 v8, 0xc

    .line 52
    .line 53
    move-object v2, p0

    .line 54
    invoke-static/range {v1 .. v8}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 55
    .line 56
    .line 57
    :goto_2
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    new-instance p1, LO/W0;

    .line 64
    .line 65
    const/4 v0, 0x2

    .line 66
    invoke-direct {p1, v2, p2, v0}, LO/W0;-><init>(Lai/f;II)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 70
    .line 71
    :cond_3
    return-void
.end method

.method public static final c(ZLoi/a;Lz0/n;I)V
    .locals 9

    .line 1
    const-string v0, "onClick"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x52bd1ac7

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    const/4 p2, 0x0

    .line 14
    invoke-virtual {v6, p2}, Lz0/q;->c(Z)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    const/4 p2, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p2, 0x2

    .line 23
    :goto_0
    or-int/2addr p2, p3

    .line 24
    invoke-virtual {v6, p0}, Lz0/q;->c(Z)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/16 v0, 0x20

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 v0, 0x10

    .line 34
    .line 35
    :goto_1
    or-int/2addr p2, v0

    .line 36
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    const/16 v0, 0x100

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v0, 0x80

    .line 46
    .line 47
    :goto_2
    or-int/2addr p2, v0

    .line 48
    and-int/lit16 v0, p2, 0x93

    .line 49
    .line 50
    const/16 v1, 0x92

    .line 51
    .line 52
    if-ne v0, v1, :cond_5

    .line 53
    .line 54
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 62
    .line 63
    .line 64
    :cond_4
    move v3, p0

    .line 65
    move-object v2, p1

    .line 66
    goto :goto_4

    .line 67
    :cond_5
    :goto_3
    if-eqz p0, :cond_4

    .line 68
    .line 69
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 70
    .line 71
    invoke-virtual {v6, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lbc/a;

    .line 76
    .line 77
    iget-wide v4, v0, Lbc/a;->l:J

    .line 78
    .line 79
    new-instance v0, Lw7/H;

    .line 80
    .line 81
    invoke-direct {v0, p0}, Lw7/H;-><init>(Z)V

    .line 82
    .line 83
    .line 84
    const v1, -0x4b5a742c

    .line 85
    .line 86
    .line 87
    const/4 v2, 0x1

    .line 88
    invoke-static {v1, v2, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    shr-int/lit8 v0, p2, 0x3

    .line 93
    .line 94
    and-int/lit8 v0, v0, 0x70

    .line 95
    .line 96
    or-int/lit8 v0, v0, 0x6

    .line 97
    .line 98
    shl-int/lit8 p2, p2, 0x3

    .line 99
    .line 100
    and-int/lit16 p2, p2, 0x380

    .line 101
    .line 102
    or-int v7, v0, p2

    .line 103
    .line 104
    const/4 v8, 0x0

    .line 105
    move v3, p0

    .line 106
    move-object v2, p1

    .line 107
    invoke-static/range {v1 .. v8}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 108
    .line 109
    .line 110
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-eqz p0, :cond_6

    .line 115
    .line 116
    new-instance p1, Lw7/E;

    .line 117
    .line 118
    invoke-direct {p1, v3, v2, p3}, Lw7/E;-><init>(ZLoi/a;I)V

    .line 119
    .line 120
    .line 121
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 122
    .line 123
    :cond_6
    return-void
.end method

.method public static final d(ZLoi/a;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "redo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x4d990a16

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->c(Z)Z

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
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/16 v1, 0x20

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    move v0, v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 v0, 0x10

    .line 34
    .line 35
    :goto_1
    or-int/2addr p2, v0

    .line 36
    and-int/lit8 v0, p2, 0x13

    .line 37
    .line 38
    const/16 v2, 0x12

    .line 39
    .line 40
    if-ne v0, v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 50
    .line 51
    .line 52
    move v3, p0

    .line 53
    goto :goto_4

    .line 54
    :cond_3
    :goto_2
    new-instance v0, Lw7/I$a;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lw7/I$a;-><init>(Z)V

    .line 57
    .line 58
    .line 59
    const v2, -0x34a96e40

    .line 60
    .line 61
    .line 62
    const/4 v3, 0x1

    .line 63
    invoke-static {v2, v3, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v2, -0x779a93ee

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 71
    .line 72
    .line 73
    and-int/lit8 v2, p2, 0x70

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    if-ne v2, v1, :cond_4

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    move v3, v4

    .line 80
    :goto_3
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-nez v3, :cond_5

    .line 85
    .line 86
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 87
    .line 88
    if-ne v1, v2, :cond_6

    .line 89
    .line 90
    :cond_5
    new-instance v1, LF7/o;

    .line 91
    .line 92
    const/4 v2, 0x7

    .line 93
    invoke-direct {v1, p1, v2}, LF7/o;-><init>(Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_6
    move-object v2, v1

    .line 100
    check-cast v2, Loi/a;

    .line 101
    .line 102
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 103
    .line 104
    .line 105
    shl-int/lit8 p2, p2, 0x6

    .line 106
    .line 107
    and-int/lit16 p2, p2, 0x380

    .line 108
    .line 109
    or-int/lit8 v7, p2, 0x6

    .line 110
    .line 111
    const/16 v8, 0x8

    .line 112
    .line 113
    const-wide/16 v4, 0x0

    .line 114
    .line 115
    move v3, p0

    .line 116
    move-object v1, v0

    .line 117
    invoke-static/range {v1 .. v8}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 118
    .line 119
    .line 120
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_7

    .line 125
    .line 126
    new-instance p2, Lb0/o0;

    .line 127
    .line 128
    invoke-direct {p2, v3, p1, p3}, Lb0/o0;-><init>(ZLoi/a;I)V

    .line 129
    .line 130
    .line 131
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 132
    .line 133
    :cond_7
    return-void
.end method

.method public static final e(ZLoi/a;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "undo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x3f354f3c

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->c(Z)Z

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
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/16 v1, 0x20

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    move v0, v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 v0, 0x10

    .line 34
    .line 35
    :goto_1
    or-int/2addr p2, v0

    .line 36
    and-int/lit8 v0, p2, 0x13

    .line 37
    .line 38
    const/16 v2, 0x12

    .line 39
    .line 40
    if-ne v0, v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 50
    .line 51
    .line 52
    move v3, p0

    .line 53
    goto :goto_4

    .line 54
    :cond_3
    :goto_2
    new-instance v0, Lw7/I$b;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lw7/I$b;-><init>(Z)V

    .line 57
    .line 58
    .line 59
    const v2, -0x2645b366

    .line 60
    .line 61
    .line 62
    const/4 v3, 0x1

    .line 63
    invoke-static {v2, v3, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v2, -0x247ba908

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 71
    .line 72
    .line 73
    and-int/lit8 v2, p2, 0x70

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    if-ne v2, v1, :cond_4

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    move v3, v4

    .line 80
    :goto_3
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-nez v3, :cond_5

    .line 85
    .line 86
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 87
    .line 88
    if-ne v1, v2, :cond_6

    .line 89
    .line 90
    :cond_5
    new-instance v1, LO4/z;

    .line 91
    .line 92
    const/16 v2, 0x8

    .line 93
    .line 94
    invoke-direct {v1, p1, v2}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    move-object v2, v1

    .line 101
    check-cast v2, Loi/a;

    .line 102
    .line 103
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 104
    .line 105
    .line 106
    shl-int/lit8 p2, p2, 0x6

    .line 107
    .line 108
    and-int/lit16 p2, p2, 0x380

    .line 109
    .line 110
    or-int/lit8 v7, p2, 0x6

    .line 111
    .line 112
    const/16 v8, 0x8

    .line 113
    .line 114
    const-wide/16 v4, 0x0

    .line 115
    .line 116
    move v3, p0

    .line 117
    move-object v1, v0

    .line 118
    invoke-static/range {v1 .. v8}, LSb/i;->a(LH0/h;Loi/a;ZJLz0/n;II)V

    .line 119
    .line 120
    .line 121
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    if-eqz p0, :cond_7

    .line 126
    .line 127
    new-instance p2, Lw7/F;

    .line 128
    .line 129
    invoke-direct {p2, v3, p1, p3}, Lw7/F;-><init>(ZLoi/a;I)V

    .line 130
    .line 131
    .line 132
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 133
    .line 134
    :cond_7
    return-void
.end method
