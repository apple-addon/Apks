.class public final LV0/L;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static a:LV0/c0;


# direct methods
.method public static final a(LO0/i;Loi/l;)LO0/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;)",
            "LO0/i;"
        }
    .end annotation

    .line 1
    new-instance v0, LV0/s;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LV0/s;-><init>(Loi/l;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static b(LO0/i;FFFFLV0/f0;I)LO0/i;
    .locals 19

    .line 1
    move/from16 v0, p6

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move v4, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v4, p1

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x2

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move v5, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move/from16 v5, p2

    .line 20
    .line 21
    :goto_1
    and-int/lit8 v1, v0, 0x4

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    move v6, v2

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    move/from16 v6, p3

    .line 28
    .line 29
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    move v7, v1

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    move/from16 v7, p4

    .line 37
    .line 38
    :goto_3
    sget-wide v9, LV0/l0;->b:J

    .line 39
    .line 40
    and-int/lit16 v0, v0, 0x800

    .line 41
    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    sget-object v0, LV0/a0;->a:LV0/a0$a;

    .line 45
    .line 46
    move-object v11, v0

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-object/from16 v11, p5

    .line 49
    .line 50
    :goto_4
    sget-wide v13, LV0/N;->a:J

    .line 51
    .line 52
    new-instance v3, LV0/K;

    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v12, 0x0

    .line 56
    const/16 v17, 0x0

    .line 57
    .line 58
    const/16 v18, 0x3

    .line 59
    .line 60
    move-wide v15, v13

    .line 61
    invoke-direct/range {v3 .. v18}, LV0/K;-><init>(FFFFFJLV0/f0;ZJJII)V

    .line 62
    .line 63
    .line 64
    move-object/from16 v0, p0

    .line 65
    .line 66
    invoke-interface {v0, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    return-object v0
.end method

.method public static c(LO0/i;FFFFLV0/f0;ZI)LO0/i;
    .locals 19

    .line 1
    move/from16 v0, p7

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move v4, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v4, p1

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x2

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move v5, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move/from16 v5, p2

    .line 20
    .line 21
    :goto_1
    and-int/lit8 v1, v0, 0x4

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    move v6, v2

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    move/from16 v6, p3

    .line 28
    .line 29
    :goto_2
    and-int/lit16 v1, v0, 0x100

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    move v8, v1

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    move/from16 v8, p4

    .line 37
    .line 38
    :goto_3
    sget-wide v9, LV0/l0;->b:J

    .line 39
    .line 40
    and-int/lit16 v1, v0, 0x800

    .line 41
    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    sget-object v1, LV0/a0;->a:LV0/a0$a;

    .line 45
    .line 46
    move-object v11, v1

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-object/from16 v11, p5

    .line 49
    .line 50
    :goto_4
    and-int/lit16 v1, v0, 0x1000

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    if-eqz v1, :cond_5

    .line 54
    .line 55
    move v12, v2

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move/from16 v12, p6

    .line 58
    .line 59
    :goto_5
    sget-wide v13, LV0/N;->a:J

    .line 60
    .line 61
    const/high16 v1, 0x10000

    .line 62
    .line 63
    and-int/2addr v1, v0

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    :goto_6
    move/from16 v17, v2

    .line 67
    .line 68
    goto :goto_7

    .line 69
    :cond_6
    const/4 v2, 0x1

    .line 70
    goto :goto_6

    .line 71
    :goto_7
    const/high16 v1, 0x20000

    .line 72
    .line 73
    and-int/2addr v0, v1

    .line 74
    if-eqz v0, :cond_7

    .line 75
    .line 76
    const/4 v0, 0x3

    .line 77
    :goto_8
    move/from16 v18, v0

    .line 78
    .line 79
    goto :goto_9

    .line 80
    :cond_7
    const/16 v0, 0x8

    .line 81
    .line 82
    goto :goto_8

    .line 83
    :goto_9
    new-instance v3, LV0/K;

    .line 84
    .line 85
    const/4 v7, 0x0

    .line 86
    move-wide v15, v13

    .line 87
    invoke-direct/range {v3 .. v18}, LV0/K;-><init>(FFFFFJLV0/f0;ZJJII)V

    .line 88
    .line 89
    .line 90
    move-object/from16 v0, p0

    .line 91
    .line 92
    invoke-interface {v0, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0
.end method
