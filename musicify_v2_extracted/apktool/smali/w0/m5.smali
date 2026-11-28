.class public final Lw0/m5;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcb/F;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lcb/F;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lw0/m5;->a:Lz0/T;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "LV0/f0;",
            "JJFF",
            "LK/M;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    and-int/lit8 p11, p12, 0x1

    .line 2
    .line 3
    if-eqz p11, :cond_0

    .line 4
    .line 5
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p11, p12, 0x2

    .line 8
    .line 9
    if-eqz p11, :cond_1

    .line 10
    .line 11
    sget-object p1, LV0/a0;->a:LV0/a0$a;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p11, p12, 0x4

    .line 14
    .line 15
    if-eqz p11, :cond_2

    .line 16
    .line 17
    sget-object p2, Lw0/q0;->a:Lz0/E1;

    .line 18
    .line 19
    invoke-interface {p10, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lw0/o0;

    .line 24
    .line 25
    iget-wide p2, p2, Lw0/o0;->p:J

    .line 26
    .line 27
    :cond_2
    and-int/lit8 p11, p12, 0x8

    .line 28
    .line 29
    if-eqz p11, :cond_3

    .line 30
    .line 31
    invoke-static {p2, p3, p10}, Lw0/q0;->b(JLz0/n;)J

    .line 32
    .line 33
    .line 34
    move-result-wide p4

    .line 35
    :cond_3
    and-int/lit8 p11, p12, 0x10

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    if-eqz p11, :cond_4

    .line 39
    .line 40
    int-to-float p6, v0

    .line 41
    :cond_4
    and-int/lit8 p11, p12, 0x20

    .line 42
    .line 43
    if-eqz p11, :cond_5

    .line 44
    .line 45
    int-to-float p7, v0

    .line 46
    :cond_5
    and-int/lit8 p11, p12, 0x40

    .line 47
    .line 48
    if-eqz p11, :cond_6

    .line 49
    .line 50
    const/4 p8, 0x0

    .line 51
    :cond_6
    sget-object p11, Lw0/m5;->a:Lz0/T;

    .line 52
    .line 53
    invoke-interface {p10, p11}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p12

    .line 57
    check-cast p12, LO1/f;

    .line 58
    .line 59
    iget p12, p12, LO1/f;->a:F

    .line 60
    .line 61
    add-float/2addr p6, p12

    .line 62
    sget-object p12, Lw0/w0;->a:Lz0/T;

    .line 63
    .line 64
    new-instance v0, LV0/y;

    .line 65
    .line 66
    invoke-direct {v0, p4, p5}, LV0/y;-><init>(J)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p12, v0}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 70
    .line 71
    .line 72
    move-result-object p4

    .line 73
    new-instance p5, LO1/f;

    .line 74
    .line 75
    invoke-direct {p5, p6}, LO1/f;-><init>(F)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p11, p5}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 79
    .line 80
    .line 81
    move-result-object p5

    .line 82
    filled-new-array {p4, p5}, [Lz0/P0;

    .line 83
    .line 84
    .line 85
    move-result-object p11

    .line 86
    move-wide p4, p2

    .line 87
    move-object p3, p1

    .line 88
    new-instance p1, Lw0/m5$a;

    .line 89
    .line 90
    move-object p2, p8

    .line 91
    move p8, p7

    .line 92
    move-object p7, p2

    .line 93
    move-object p2, p0

    .line 94
    invoke-direct/range {p1 .. p9}, Lw0/m5$a;-><init>(LO0/i;LV0/f0;JFLK/M;FLoi/p;)V

    .line 95
    .line 96
    .line 97
    const p0, 0x1923bae6

    .line 98
    .line 99
    .line 100
    const/4 p2, 0x1

    .line 101
    invoke-static {p0, p2, p1, p10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    const/16 p1, 0x38

    .line 106
    .line 107
    invoke-static {p11, p0, p10, p1}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public static final b(ZLoi/a;LO0/i;ZLV0/f0;JFLK/M;LQ/k;LH0/h;Lz0/n;II)V
    .locals 15

    .line 1
    move-object/from16 v0, p11

    .line 2
    .line 3
    move/from16 v1, p13

    .line 4
    .line 5
    move-wide/from16 v4, p5

    .line 6
    .line 7
    invoke-static {v4, v5, v0}, Lw0/q0;->b(JLz0/n;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    const/4 v6, 0x0

    .line 12
    int-to-float v7, v6

    .line 13
    and-int/lit16 v8, v1, 0x100

    .line 14
    .line 15
    if-eqz v8, :cond_0

    .line 16
    .line 17
    int-to-float v6, v6

    .line 18
    move v12, v6

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move/from16 v12, p7

    .line 21
    .line 22
    :goto_0
    and-int/lit16 v1, v1, 0x400

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object/from16 v1, p9

    .line 29
    .line 30
    :goto_1
    if-nez v1, :cond_3

    .line 31
    .line 32
    const v1, 0x5b159de8

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 43
    .line 44
    if-ne v1, v6, :cond_2

    .line 45
    .line 46
    invoke-static {v0}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    check-cast v1, LQ/k;

    .line 51
    .line 52
    :goto_2
    invoke-interface {v0}, Lz0/n;->J()V

    .line 53
    .line 54
    .line 55
    move-object v9, v1

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    const v6, -0xd93f531

    .line 58
    .line 59
    .line 60
    invoke-interface {v0, v6}, Lz0/n;->P(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :goto_3
    sget-object v1, Lw0/m5;->a:Lz0/T;

    .line 65
    .line 66
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    check-cast v6, LO1/f;

    .line 71
    .line 72
    iget v6, v6, LO1/f;->a:F

    .line 73
    .line 74
    add-float/2addr v6, v7

    .line 75
    sget-object v7, Lw0/w0;->a:Lz0/T;

    .line 76
    .line 77
    new-instance v8, LV0/y;

    .line 78
    .line 79
    invoke-direct {v8, v2, v3}, LV0/y;-><init>(J)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v7, v8}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    new-instance v3, LO1/f;

    .line 87
    .line 88
    invoke-direct {v3, v6}, LO1/f;-><init>(F)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    filled-new-array {v2, v1}, [Lz0/P0;

    .line 96
    .line 97
    .line 98
    move-result-object v14

    .line 99
    new-instance v1, Lw0/o5;

    .line 100
    .line 101
    move v8, p0

    .line 102
    move-object/from16 v11, p1

    .line 103
    .line 104
    move-object/from16 v2, p2

    .line 105
    .line 106
    move/from16 v10, p3

    .line 107
    .line 108
    move-object/from16 v3, p4

    .line 109
    .line 110
    move-object/from16 v7, p8

    .line 111
    .line 112
    move-object/from16 v13, p10

    .line 113
    .line 114
    invoke-direct/range {v1 .. v13}, Lw0/o5;-><init>(LO0/i;LV0/f0;JFLK/M;ZLQ/k;ZLoi/a;FLH0/h;)V

    .line 115
    .line 116
    .line 117
    const p0, 0x59ed78f3

    .line 118
    .line 119
    .line 120
    const/4 v2, 0x1

    .line 121
    invoke-static {p0, v2, v1, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    const/16 v1, 0x38

    .line 126
    .line 127
    invoke-static {v14, p0, v0, v1}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public static final c(Loi/a;LO0/i;ZLV0/f0;JJFLK/M;LQ/k;LH0/h;Lz0/n;II)V
    .locals 15

    .line 1
    move-object/from16 v0, p12

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-float v2, v1

    .line 5
    move/from16 v3, p14

    .line 6
    .line 7
    and-int/lit16 v3, v3, 0x80

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    int-to-float v1, v1

    .line 12
    move v13, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move/from16 v13, p8

    .line 15
    .line 16
    :goto_0
    if-nez p10, :cond_2

    .line 17
    .line 18
    const v1, -0x6563c494

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 29
    .line 30
    if-ne v1, v3, :cond_1

    .line 31
    .line 32
    invoke-static {v0}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    :cond_1
    check-cast v1, LQ/k;

    .line 37
    .line 38
    invoke-interface {v0}, Lz0/n;->J()V

    .line 39
    .line 40
    .line 41
    move-object v10, v1

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const v1, 0x7899accb

    .line 44
    .line 45
    .line 46
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Lz0/n;->J()V

    .line 50
    .line 51
    .line 52
    move-object/from16 v10, p10

    .line 53
    .line 54
    :goto_1
    sget-object v1, Lw0/m5;->a:Lz0/T;

    .line 55
    .line 56
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, LO1/f;

    .line 61
    .line 62
    iget v3, v3, LO1/f;->a:F

    .line 63
    .line 64
    add-float v8, v3, v2

    .line 65
    .line 66
    sget-object v2, Lw0/w0;->a:Lz0/T;

    .line 67
    .line 68
    new-instance v3, LV0/y;

    .line 69
    .line 70
    move-wide/from16 v4, p6

    .line 71
    .line 72
    invoke-direct {v3, v4, v5}, LV0/y;-><init>(J)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    new-instance v3, LO1/f;

    .line 80
    .line 81
    invoke-direct {v3, v8}, LO1/f;-><init>(F)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    filled-new-array {v2, v1}, [Lz0/P0;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v3, Lw0/n5;

    .line 93
    .line 94
    move-object v12, p0

    .line 95
    move-object/from16 v4, p1

    .line 96
    .line 97
    move/from16 v11, p2

    .line 98
    .line 99
    move-object/from16 v5, p3

    .line 100
    .line 101
    move-wide/from16 v6, p4

    .line 102
    .line 103
    move-object/from16 v9, p9

    .line 104
    .line 105
    move-object/from16 v14, p11

    .line 106
    .line 107
    invoke-direct/range {v3 .. v14}, Lw0/n5;-><init>(LO0/i;LV0/f0;JFLK/M;LQ/k;ZLoi/a;FLH0/h;)V

    .line 108
    .line 109
    .line 110
    const p0, 0x329de4cf

    .line 111
    .line 112
    .line 113
    const/4 v2, 0x1

    .line 114
    invoke-static {p0, v2, v3, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    const/16 v2, 0x38

    .line 119
    .line 120
    invoke-static {v1, p0, v0, v2}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public static final d(LO0/i;LV0/f0;JLK/M;F)LO0/i;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p5, v0

    .line 3
    .line 4
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 5
    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const v7, 0x1e7df

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    move-object v6, p1

    .line 15
    move v5, p5

    .line 16
    invoke-static/range {v1 .. v7}, LV0/L;->b(LO0/i;FFFFLV0/f0;I)LO0/i;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v6, p1

    .line 22
    move-object p1, v1

    .line 23
    :goto_0
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p4, :cond_1

    .line 28
    .line 29
    iget-object p1, p4, LK/M;->b:LV0/i0;

    .line 30
    .line 31
    new-instance v1, LK/L;

    .line 32
    .line 33
    iget p4, p4, LK/M;->a:F

    .line 34
    .line 35
    invoke-direct {v1, p4, p1, v6}, LK/L;-><init>(FLV0/i0;LV0/f0;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-interface {p0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0, p2, p3, v6}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public static final e(JFLz0/n;)J
    .locals 3

    .line 1
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p3, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lw0/o0;

    .line 8
    .line 9
    sget-object v1, Lw0/q0;->b:Lz0/E1;

    .line 10
    .line 11
    invoke-interface {p3, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    check-cast p3, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    iget-wide v1, v0, Lw0/o0;->p:J

    .line 22
    .line 23
    invoke-static {p0, p1, v1, v2}, LV0/y;->c(JJ)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    if-eqz p3, :cond_1

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    int-to-float p0, p0

    .line 33
    invoke-static {p2, p0}, LO1/f;->e(FF)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    iget-wide v1, v0, Lw0/o0;->p:J

    .line 38
    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    return-wide v1

    .line 42
    :cond_0
    const/4 p0, 0x1

    .line 43
    int-to-float p0, p0

    .line 44
    add-float/2addr p2, p0

    .line 45
    float-to-double p0, p2

    .line 46
    invoke-static {p0, p1}, Ljava/lang/Math;->log(D)D

    .line 47
    .line 48
    .line 49
    move-result-wide p0

    .line 50
    double-to-float p0, p0

    .line 51
    const/high16 p1, 0x40900000    # 4.5f

    .line 52
    .line 53
    mul-float/2addr p0, p1

    .line 54
    const/high16 p1, 0x40000000    # 2.0f

    .line 55
    .line 56
    add-float/2addr p0, p1

    .line 57
    const/high16 p1, 0x42c80000    # 100.0f

    .line 58
    .line 59
    div-float/2addr p0, p1

    .line 60
    iget-wide p1, v0, Lw0/o0;->t:J

    .line 61
    .line 62
    invoke-static {p1, p2, p0}, LV0/y;->b(JF)J

    .line 63
    .line 64
    .line 65
    move-result-wide p0

    .line 66
    invoke-static {p0, p1, v1, v2}, LF3/m;->A(JJ)J

    .line 67
    .line 68
    .line 69
    move-result-wide p0

    .line 70
    :cond_1
    return-wide p0
.end method
