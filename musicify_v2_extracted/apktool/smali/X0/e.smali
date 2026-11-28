.class public interface abstract LX0/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO1/c;


# direct methods
.method public static synthetic A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V
    .locals 7

    .line 1
    and-int/lit8 v0, p7, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 6
    .line 7
    :cond_0
    move v3, p3

    .line 8
    and-int/lit8 p3, p7, 0x8

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    sget-object p4, LX0/i;->a:LX0/i;

    .line 13
    .line 14
    :cond_1
    move-object v4, p4

    .line 15
    and-int/lit8 p3, p7, 0x10

    .line 16
    .line 17
    if-eqz p3, :cond_2

    .line 18
    .line 19
    const/4 p5, 0x0

    .line 20
    :cond_2
    move-object v5, p5

    .line 21
    and-int/lit8 p3, p7, 0x20

    .line 22
    .line 23
    if-eqz p3, :cond_3

    .line 24
    .line 25
    const/4 p6, 0x3

    .line 26
    :cond_3
    move-object v0, p0

    .line 27
    move-object v1, p1

    .line 28
    move-object v2, p2

    .line 29
    move v6, p6

    .line 30
    invoke-interface/range {v0 .. v6}, LX0/e;->b2(LV0/X;LV0/v;FLX0/f;LV0/z;I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static synthetic J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V
    .locals 10

    .line 1
    and-int/lit8 v0, p10, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/16 p2, 0x0

    .line 6
    .line 7
    :cond_0
    move-wide v2, p2

    .line 8
    and-int/lit8 p2, p10, 0x4

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-interface {p0}, LX0/e;->c()J

    .line 13
    .line 14
    .line 15
    move-result-wide p2

    .line 16
    invoke-static {p2, p3, v2, v3}, LX0/e;->v1(JJ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p2

    .line 20
    move-wide v4, p2

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-wide v4, p4

    .line 23
    :goto_0
    and-int/lit8 p2, p10, 0x8

    .line 24
    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    const/high16 p2, 0x3f800000    # 1.0f

    .line 28
    .line 29
    move v6, p2

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move/from16 v6, p6

    .line 32
    .line 33
    :goto_1
    and-int/lit8 p2, p10, 0x10

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    sget-object p2, LX0/i;->a:LX0/i;

    .line 38
    .line 39
    move-object v7, p2

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    move-object/from16 v7, p7

    .line 42
    .line 43
    :goto_2
    and-int/lit8 p2, p10, 0x20

    .line 44
    .line 45
    if-eqz p2, :cond_4

    .line 46
    .line 47
    const/4 p2, 0x0

    .line 48
    move-object v8, p2

    .line 49
    goto :goto_3

    .line 50
    :cond_4
    move-object/from16 v8, p8

    .line 51
    .line 52
    :goto_3
    and-int/lit8 p2, p10, 0x40

    .line 53
    .line 54
    if-eqz p2, :cond_5

    .line 55
    .line 56
    const/4 p2, 0x3

    .line 57
    move v9, p2

    .line 58
    :goto_4
    move-object v0, p0

    .line 59
    move-object v1, p1

    .line 60
    goto :goto_5

    .line 61
    :cond_5
    move/from16 v9, p9

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :goto_5
    invoke-interface/range {v0 .. v9}, LX0/e;->P0(LV0/v;JJFLX0/f;LV0/z;I)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static synthetic M1(LX0/e;LV0/v;FJLX0/i;II)V
    .locals 7

    .line 1
    and-int/lit8 v0, p7, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LX0/e;->c()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, LU0/f;->c(J)F

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const/high16 v0, 0x40000000    # 2.0f

    .line 14
    .line 15
    div-float/2addr p2, v0

    .line 16
    :cond_0
    move v2, p2

    .line 17
    and-int/lit8 p2, p7, 0x4

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    invoke-interface {p0}, LX0/e;->t()J

    .line 22
    .line 23
    .line 24
    move-result-wide p3

    .line 25
    :cond_1
    move-wide v3, p3

    .line 26
    and-int/lit8 p2, p7, 0x10

    .line 27
    .line 28
    if-eqz p2, :cond_2

    .line 29
    .line 30
    sget-object p5, LX0/i;->a:LX0/i;

    .line 31
    .line 32
    :cond_2
    move-object v5, p5

    .line 33
    and-int/lit8 p2, p7, 0x40

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    const/4 p6, 0x3

    .line 38
    :cond_3
    move-object v0, p0

    .line 39
    move-object v1, p1

    .line 40
    move v6, p6

    .line 41
    invoke-interface/range {v0 .. v6}, LX0/e;->h0(LV0/v;FJLX0/f;I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public static synthetic O1(LX0/e;LV0/v;JJJFLX0/f;LV0/z;II)V
    .locals 15

    .line 1
    move/from16 v0, p12

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    move-wide v5, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide/from16 v5, p2

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x4

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, LX0/e;->c()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-static {v1, v2, v5, v6}, LX0/e;->v1(JJ)J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    move-wide v7, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-wide/from16 v7, p4

    .line 28
    .line 29
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/high16 v1, 0x3f800000    # 1.0f

    .line 34
    .line 35
    move v11, v1

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move/from16 v11, p8

    .line 38
    .line 39
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    sget-object v1, LX0/i;->a:LX0/i;

    .line 44
    .line 45
    move-object v12, v1

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    move-object/from16 v12, p9

    .line 48
    .line 49
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    move-object v13, v1

    .line 55
    goto :goto_4

    .line 56
    :cond_4
    move-object/from16 v13, p10

    .line 57
    .line 58
    :goto_4
    and-int/lit16 v0, v0, 0x80

    .line 59
    .line 60
    if-eqz v0, :cond_5

    .line 61
    .line 62
    const/4 v0, 0x3

    .line 63
    move v14, v0

    .line 64
    :goto_5
    move-object v3, p0

    .line 65
    move-object/from16 v4, p1

    .line 66
    .line 67
    move-wide/from16 v9, p6

    .line 68
    .line 69
    goto :goto_6

    .line 70
    :cond_5
    move/from16 v14, p11

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :goto_6
    invoke-interface/range {v3 .. v14}, LX0/e;->D(LV0/v;JJJFLX0/f;LV0/z;I)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static synthetic T0(LX0/e;JJJFII)V
    .locals 10

    .line 1
    and-int/lit8 v0, p9, 0x10

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    move v9, v0

    .line 7
    :goto_0
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    move-wide v6, p5

    .line 11
    move/from16 v8, p7

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    move/from16 v9, p8

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :goto_1
    invoke-interface/range {v1 .. v9}, LX0/e;->M(JJJFI)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic U0(LX0/e;LV0/O;JFLV0/z;II)V
    .locals 8

    .line 1
    and-int/lit8 v0, p7, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/16 p2, 0x0

    .line 6
    .line 7
    :cond_0
    move-wide v2, p2

    .line 8
    and-int/lit8 p2, p7, 0x4

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    const/high16 p4, 0x3f800000    # 1.0f

    .line 13
    .line 14
    :cond_1
    move v4, p4

    .line 15
    sget-object v5, LX0/i;->a:LX0/i;

    .line 16
    .line 17
    and-int/lit8 p2, p7, 0x10

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    const/4 p5, 0x0

    .line 22
    :cond_2
    move-object v6, p5

    .line 23
    and-int/lit8 p2, p7, 0x20

    .line 24
    .line 25
    if-eqz p2, :cond_3

    .line 26
    .line 27
    const/4 p6, 0x3

    .line 28
    :cond_3
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move v7, p6

    .line 31
    invoke-interface/range {v0 .. v7}, LX0/e;->b0(LV0/O;JFLX0/f;LV0/z;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static b1(LX0/e;LV0/O;JJJJFLX0/f;LV0/z;III)V
    .locals 19

    .line 1
    move/from16 v0, p15

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-wide v6, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide/from16 v6, p2

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move-wide v10, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-wide/from16 v10, p6

    .line 20
    .line 21
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    move-wide/from16 v12, p4

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    move-wide/from16 v12, p8

    .line 29
    .line 30
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    const/high16 v1, 0x3f800000    # 1.0f

    .line 35
    .line 36
    move v14, v1

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    move/from16 v14, p10

    .line 39
    .line 40
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 41
    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    sget-object v1, LX0/i;->a:LX0/i;

    .line 45
    .line 46
    move-object v15, v1

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-object/from16 v15, p11

    .line 49
    .line 50
    :goto_4
    and-int/lit16 v1, v0, 0x100

    .line 51
    .line 52
    if-eqz v1, :cond_5

    .line 53
    .line 54
    const/4 v1, 0x3

    .line 55
    move/from16 v17, v1

    .line 56
    .line 57
    goto :goto_5

    .line 58
    :cond_5
    move/from16 v17, p13

    .line 59
    .line 60
    :goto_5
    and-int/lit16 v0, v0, 0x200

    .line 61
    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    move/from16 v18, v0

    .line 66
    .line 67
    :goto_6
    move-object/from16 v4, p0

    .line 68
    .line 69
    move-object/from16 v5, p1

    .line 70
    .line 71
    move-wide/from16 v8, p4

    .line 72
    .line 73
    move-object/from16 v16, p12

    .line 74
    .line 75
    goto :goto_7

    .line 76
    :cond_6
    move/from16 v18, p14

    .line 77
    .line 78
    goto :goto_6

    .line 79
    :goto_7
    invoke-interface/range {v4 .. v18}, LX0/e;->V1(LV0/O;JJJJFLX0/f;LV0/z;II)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public static synthetic f0(LX0/e;JJJJLX0/f;LV0/B;I)V
    .locals 13

    .line 1
    and-int/lit8 v0, p11, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    move-wide v5, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide/from16 v5, p3

    .line 10
    .line 11
    :goto_0
    and-int/lit8 v0, p11, 0x4

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, LX0/e;->c()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-static {v0, v1, v5, v6}, LX0/e;->v1(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    move-wide v7, v0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-wide/from16 v7, p5

    .line 26
    .line 27
    :goto_1
    and-int/lit8 v0, p11, 0x10

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object v0, LX0/i;->a:LX0/i;

    .line 32
    .line 33
    move-object v11, v0

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move-object/from16 v11, p9

    .line 36
    .line 37
    :goto_2
    and-int/lit8 v0, p11, 0x40

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    move-object v12, v0

    .line 43
    :goto_3
    move-object v2, p0

    .line 44
    move-wide v3, p1

    .line 45
    move-wide/from16 v9, p7

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_3
    move-object/from16 v12, p10

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :goto_4
    invoke-interface/range {v2 .. v12}, LX0/e;->a0(JJJJLX0/f;LV0/z;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public static synthetic g0(LX0/e;LV0/X;JFLX0/f;I)V
    .locals 6

    .line 1
    and-int/lit8 v0, p6, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/high16 p4, 0x3f800000    # 1.0f

    .line 6
    .line 7
    :cond_0
    move v4, p4

    .line 8
    and-int/lit8 p4, p6, 0x8

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    sget-object p5, LX0/i;->a:LX0/i;

    .line 13
    .line 14
    :cond_1
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move-wide v2, p2

    .line 17
    move-object v5, p5

    .line 18
    invoke-interface/range {v0 .. v5}, LX0/e;->R(LV0/X;JFLX0/f;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic k1(LX0/e;JFJLX0/f;LV0/B;II)V
    .locals 9

    .line 1
    and-int/lit8 v0, p9, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LX0/e;->c()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, LU0/f;->c(J)F

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    const/high16 v0, 0x40000000    # 2.0f

    .line 14
    .line 15
    div-float/2addr p3, v0

    .line 16
    :cond_0
    move v3, p3

    .line 17
    and-int/lit8 p3, p9, 0x4

    .line 18
    .line 19
    if-eqz p3, :cond_1

    .line 20
    .line 21
    invoke-interface {p0}, LX0/e;->t()J

    .line 22
    .line 23
    .line 24
    move-result-wide p4

    .line 25
    :cond_1
    move-wide v4, p4

    .line 26
    and-int/lit8 p3, p9, 0x10

    .line 27
    .line 28
    if-eqz p3, :cond_2

    .line 29
    .line 30
    sget-object p3, LX0/i;->a:LX0/i;

    .line 31
    .line 32
    move-object v6, p3

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    move-object v6, p6

    .line 35
    :goto_0
    and-int/lit8 p3, p9, 0x20

    .line 36
    .line 37
    if-eqz p3, :cond_3

    .line 38
    .line 39
    const/4 p3, 0x0

    .line 40
    move-object v7, p3

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    move-object/from16 v7, p7

    .line 43
    .line 44
    :goto_1
    and-int/lit8 p3, p9, 0x40

    .line 45
    .line 46
    if-eqz p3, :cond_4

    .line 47
    .line 48
    const/4 p3, 0x3

    .line 49
    move v8, p3

    .line 50
    :goto_2
    move-object v0, p0

    .line 51
    move-wide v1, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    move/from16 v8, p8

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :goto_3
    invoke-interface/range {v0 .. v8}, LX0/e;->c2(JFJLX0/f;LV0/z;I)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static synthetic t0(LX0/c;LY0/e;Loi/l;)V
    .locals 2

    .line 1
    invoke-interface {p0}, LX0/e;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, LO1/m;->b(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-interface {p0, v0, v1, p1, p2}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic u1(LX0/e;JJJFII)V
    .locals 12

    .line 1
    and-int/lit8 v0, p9, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    move-wide v5, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide v5, p3

    .line 10
    :goto_0
    and-int/lit8 v0, p9, 0x4

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p0}, LX0/e;->c()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1, v5, v6}, LX0/e;->v1(JJ)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    move-wide v7, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move-wide/from16 v7, p5

    .line 25
    .line 26
    :goto_1
    and-int/lit8 v0, p9, 0x8

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    const/high16 v0, 0x3f800000    # 1.0f

    .line 31
    .line 32
    move v9, v0

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move/from16 v9, p7

    .line 35
    .line 36
    :goto_2
    sget-object v10, LX0/i;->a:LX0/i;

    .line 37
    .line 38
    and-int/lit8 v0, p9, 0x40

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    const/4 v0, 0x3

    .line 43
    move v11, v0

    .line 44
    :goto_3
    move-object v2, p0

    .line 45
    move-wide v3, p1

    .line 46
    goto :goto_4

    .line 47
    :cond_3
    move/from16 v11, p8

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :goto_4
    invoke-interface/range {v2 .. v11}, LX0/e;->i0(JJJFLX0/f;I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static v1(JJ)J
    .locals 6

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v1, p0, v0

    .line 4
    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    shr-long v2, p2, v0

    .line 11
    .line 12
    long-to-int v2, v2

    .line 13
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    sub-float/2addr v1, v2

    .line 18
    const-wide v2, 0xffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr p0, v2

    .line 24
    long-to-int p0, p0

    .line 25
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    and-long p1, p2, v2

    .line 30
    .line 31
    long-to-int p1, p1

    .line 32
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    sub-float/2addr p0, p1

    .line 37
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    int-to-long p1, p1

    .line 42
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    int-to-long v4, p0

    .line 47
    shl-long p0, p1, v0

    .line 48
    .line 49
    and-long p2, v4, v2

    .line 50
    .line 51
    or-long/2addr p0, p2

    .line 52
    return-wide p0
.end method

.method public static synthetic w1(LX0/e;JFFZJJFLX0/f;II)V
    .locals 17

    .line 1
    move/from16 v0, p13

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-interface/range {p0 .. p0}, LX0/e;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    move-wide/from16 v9, p6

    .line 12
    .line 13
    invoke-static {v1, v2, v9, v10}, LX0/e;->v1(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    move-wide v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide/from16 v9, p6

    .line 20
    .line 21
    move-wide/from16 v11, p8

    .line 22
    .line 23
    :goto_0
    and-int/lit8 v1, v0, 0x40

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/high16 v1, 0x3f800000    # 1.0f

    .line 28
    .line 29
    move v13, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move/from16 v13, p10

    .line 32
    .line 33
    :goto_1
    and-int/lit16 v1, v0, 0x80

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    sget-object v1, LX0/i;->a:LX0/i;

    .line 38
    .line 39
    move-object v14, v1

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move-object/from16 v14, p11

    .line 42
    .line 43
    :goto_2
    and-int/lit16 v0, v0, 0x200

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    const/4 v0, 0x3

    .line 48
    move/from16 v16, v0

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move/from16 v16, p12

    .line 52
    .line 53
    :goto_3
    const/4 v15, 0x0

    .line 54
    move-object/from16 v3, p0

    .line 55
    .line 56
    move-wide/from16 v4, p1

    .line 57
    .line 58
    move/from16 v6, p3

    .line 59
    .line 60
    move/from16 v7, p4

    .line 61
    .line 62
    move/from16 v8, p5

    .line 63
    .line 64
    invoke-interface/range {v3 .. v16}, LX0/e;->d0(JFFZJJFLX0/f;LV0/z;I)V

    .line 65
    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public abstract D(LV0/v;JJJFLX0/f;LV0/z;I)V
.end method

.method public abstract D0(LV0/v;JJLX0/f;)V
.end method

.method public abstract E0(LV0/j0;JJLX0/f;)V
.end method

.method public abstract E1()LX0/a$b;
.end method

.method public abstract M(JJJFI)V
.end method

.method public abstract P0(LV0/v;JJFLX0/f;LV0/z;I)V
.end method

.method public abstract R(LV0/X;JFLX0/f;)V
.end method

.method public V1(LV0/O;JJJJFLX0/f;LV0/z;II)V
    .locals 16

    .line 1
    const/16 v15, 0x200

    .line 2
    .line 3
    const/4 v14, 0x0

    .line 4
    move-object/from16 v0, p0

    .line 5
    .line 6
    move-object/from16 v1, p1

    .line 7
    .line 8
    move-wide/from16 v2, p2

    .line 9
    .line 10
    move-wide/from16 v4, p4

    .line 11
    .line 12
    move-wide/from16 v6, p6

    .line 13
    .line 14
    move-wide/from16 v8, p8

    .line 15
    .line 16
    move/from16 v10, p10

    .line 17
    .line 18
    move-object/from16 v11, p11

    .line 19
    .line 20
    move-object/from16 v12, p12

    .line 21
    .line 22
    move/from16 v13, p13

    .line 23
    .line 24
    invoke-static/range {v0 .. v15}, LX0/e;->b1(LX0/e;LV0/O;JJJJFLX0/f;LV0/z;III)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public abstract a0(JJJJLX0/f;LV0/z;)V
.end method

.method public abstract b0(LV0/O;JFLX0/f;LV0/z;I)V
.end method

.method public abstract b2(LV0/X;LV0/v;FLX0/f;LV0/z;I)V
.end method

.method public c()J
    .locals 2

    .line 1
    invoke-interface {p0}, LX0/e;->E1()LX0/a$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public abstract c2(JFJLX0/f;LV0/z;I)V
.end method

.method public abstract d0(JFFZJJFLX0/f;LV0/z;I)V
.end method

.method public abstract getLayoutDirection()LO1/n;
.end method

.method public abstract h0(LV0/v;FJLX0/f;I)V
.end method

.method public h1(JLY0/e;Loi/l;)V
    .locals 6

    .line 1
    invoke-interface {p0}, LX0/e;->getLayoutDirection()LO1/n;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    new-instance v5, LX0/e$a;

    .line 6
    .line 7
    invoke-direct {v5, p0, p4}, LX0/e$a;-><init>(LX0/e;Loi/l;)V

    .line 8
    .line 9
    .line 10
    move-object v1, p0

    .line 11
    move-wide v3, p1

    .line 12
    move-object v0, p3

    .line 13
    invoke-virtual/range {v0 .. v5}, LY0/e;->g(LO1/c;LO1/n;JLoi/l;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public abstract i0(JJJFLX0/f;I)V
.end method

.method public abstract j0(LV0/i0;JJFF)V
.end method

.method public t()J
    .locals 2

    .line 1
    invoke-interface {p0}, LX0/e;->E1()LX0/a$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, LJ2/a;->g(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method
