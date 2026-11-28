.class public final Lׅ/gq;
.super Lׅ/sq;
.source "_"


# virtual methods
.method public final H(Landroid/content/res/Resources;D)Ljava/lang/String;
    .locals 3

    .line 1
    const-wide v0, 0x406f400000000000L    # 250.0

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const-string p1, "%.0f"

    .line 7
    .line 8
    cmpg-double v2, p2, v0

    .line 9
    .line 10
    if-gez v2, :cond_0

    .line 11
    .line 12
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-static {p2, p1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    const-wide v0, 0x408f400000000000L    # 1000.0

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    cmpg-double v2, p2, v0

    .line 27
    .line 28
    if-gez v2, :cond_1

    .line 29
    .line 30
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p2, p1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_1
    const-wide v0, 0x40bf400000000000L    # 8000.0

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    const/high16 p1, 0x447a0000    # 1000.0f

    .line 45
    .line 46
    cmpg-double v2, p2, v0

    .line 47
    .line 48
    if-gez v2, :cond_2

    .line 49
    .line 50
    float-to-double v0, p1

    .line 51
    div-double/2addr p2, v0

    .line 52
    const-string p1, "%.2fK"

    .line 53
    .line 54
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-static {p2, p1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :cond_2
    float-to-double v0, p1

    .line 64
    div-double/2addr p2, v0

    .line 65
    const-string p1, "%.1fK"

    .line 66
    .line 67
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-static {p2, p1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method public final x(D)D
    .locals 15

    .line 1
    const-wide/high16 v0, 0x4069000000000000L    # 200.0

    .line 2
    .line 3
    cmpg-double v2, p1, v0

    .line 4
    .line 5
    if-gez v2, :cond_0

    .line 6
    .line 7
    const-wide/high16 v5, 0x4034000000000000L    # 20.0

    .line 8
    .line 9
    const-wide v7, 0x4068e00000000000L    # 199.0

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    move-wide/from16 v3, p1

    .line 15
    .line 16
    invoke-static/range {v3 .. v8}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 17
    .line 18
    .line 19
    move-result-wide v9

    .line 20
    const-wide/16 v11, 0x0

    .line 21
    .line 22
    const-wide/high16 v13, 0x3fd0000000000000L    # 0.25

    .line 23
    .line 24
    invoke-static/range {v9 .. v14}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    return-wide v0

    .line 29
    :cond_0
    const-wide v0, 0x408f400000000000L    # 1000.0

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    cmpg-double v2, p1, v0

    .line 35
    .line 36
    if-gez v2, :cond_1

    .line 37
    .line 38
    const-wide/high16 v4, 0x4069000000000000L    # 200.0

    .line 39
    .line 40
    const-wide v6, 0x408f100000000000L    # 994.0

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    move-wide/from16 v2, p1

    .line 46
    .line 47
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 48
    .line 49
    .line 50
    move-result-wide v8

    .line 51
    const-wide/high16 v10, 0x3fd0000000000000L    # 0.25

    .line 52
    .line 53
    const-wide/high16 v12, 0x3fe0000000000000L    # 0.5

    .line 54
    .line 55
    invoke-static/range {v8 .. v13}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    return-wide v0

    .line 60
    :cond_1
    const-wide v0, 0x40bf400000000000L    # 8000.0

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    cmpg-double v2, p1, v0

    .line 66
    .line 67
    if-gez v2, :cond_2

    .line 68
    .line 69
    const-wide v4, 0x408f400000000000L    # 1000.0

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    const-wide v6, 0x40bf0e0000000000L    # 7950.0

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    move-wide/from16 v2, p1

    .line 80
    .line 81
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 82
    .line 83
    .line 84
    move-result-wide v8

    .line 85
    const-wide/high16 v10, 0x3fe0000000000000L    # 0.5

    .line 86
    .line 87
    const-wide/high16 v12, 0x3fe8000000000000L    # 0.75

    .line 88
    .line 89
    invoke-static/range {v8 .. v13}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    return-wide v0

    .line 94
    :cond_2
    const-wide v4, 0x40bf400000000000L    # 8000.0

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    const-wide v6, 0x40d7700000000000L    # 24000.0

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    move-wide/from16 v2, p1

    .line 105
    .line 106
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 107
    .line 108
    .line 109
    move-result-wide v8

    .line 110
    const-wide/high16 v10, 0x3fe8000000000000L    # 0.75

    .line 111
    .line 112
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 113
    .line 114
    invoke-static/range {v8 .. v13}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 115
    .line 116
    .line 117
    move-result-wide v0

    .line 118
    return-wide v0
.end method

.method public final Р(DZ)D
    .locals 15

    .line 1
    const-wide/high16 v0, 0x3fd0000000000000L    # 0.25

    .line 2
    .line 3
    cmpg-double v2, p1, v0

    .line 4
    .line 5
    if-gez v2, :cond_0

    .line 6
    .line 7
    div-double v3, p1, v0

    .line 8
    .line 9
    const-wide/high16 v5, 0x4034000000000000L    # 20.0

    .line 10
    .line 11
    const-wide v7, 0x4068e00000000000L    # 199.0

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    invoke-static/range {v3 .. v8}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    return-wide v0

    .line 21
    :cond_0
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 22
    .line 23
    cmpg-double v2, p1, v0

    .line 24
    .line 25
    if-gez v2, :cond_2

    .line 26
    .line 27
    const-wide/high16 v5, 0x3fd0000000000000L    # 0.25

    .line 28
    .line 29
    const-wide/high16 v7, 0x3fe0000000000000L    # 0.5

    .line 30
    .line 31
    move-wide/from16 v3, p1

    .line 32
    .line 33
    invoke-static/range {v3 .. v8}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 34
    .line 35
    .line 36
    move-result-wide v9

    .line 37
    const-wide/high16 v11, 0x4069000000000000L    # 200.0

    .line 38
    .line 39
    const-wide v13, 0x408f100000000000L    # 994.0

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    invoke-static/range {v9 .. v14}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    if-eqz p3, :cond_1

    .line 49
    .line 50
    const-wide/high16 v2, 0x4014000000000000L    # 5.0

    .line 51
    .line 52
    div-double/2addr v0, v2

    .line 53
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    long-to-double v0, v0

    .line 58
    mul-double v0, v0, v2

    .line 59
    .line 60
    :cond_1
    return-wide v0

    .line 61
    :cond_2
    const-wide/high16 v0, 0x3fe8000000000000L    # 0.75

    .line 62
    .line 63
    cmpg-double v2, p1, v0

    .line 64
    .line 65
    if-gez v2, :cond_4

    .line 66
    .line 67
    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    .line 68
    .line 69
    const-wide/high16 v6, 0x3fe8000000000000L    # 0.75

    .line 70
    .line 71
    move-wide/from16 v2, p1

    .line 72
    .line 73
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 74
    .line 75
    .line 76
    move-result-wide v8

    .line 77
    const-wide v10, 0x408f400000000000L    # 1000.0

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    const-wide v12, 0x40bf0e0000000000L    # 7950.0

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    invoke-static/range {v8 .. v13}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    if-eqz p3, :cond_3

    .line 92
    .line 93
    const-wide/high16 v2, 0x4049000000000000L    # 50.0

    .line 94
    .line 95
    div-double/2addr v0, v2

    .line 96
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 97
    .line 98
    .line 99
    move-result-wide v0

    .line 100
    long-to-double v0, v0

    .line 101
    mul-double v0, v0, v2

    .line 102
    .line 103
    :cond_3
    return-wide v0

    .line 104
    :cond_4
    const-wide/high16 v4, 0x3fe8000000000000L    # 0.75

    .line 105
    .line 106
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 107
    .line 108
    move-wide/from16 v2, p1

    .line 109
    .line 110
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->K(DDD)D

    .line 111
    .line 112
    .line 113
    move-result-wide v8

    .line 114
    const-wide v10, 0x40bf400000000000L    # 8000.0

    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    const-wide v12, 0x40d7700000000000L    # 24000.0

    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    invoke-static/range {v8 .. v13}, Lcom/maxmpz/utils/Utils;->P(DDD)D

    .line 125
    .line 126
    .line 127
    move-result-wide v0

    .line 128
    if-eqz p3, :cond_5

    .line 129
    .line 130
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 131
    .line 132
    div-double/2addr v0, v2

    .line 133
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 134
    .line 135
    .line 136
    move-result-wide v0

    .line 137
    long-to-double v0, v0

    .line 138
    mul-double v0, v0, v2

    .line 139
    .line 140
    :cond_5
    return-wide v0
.end method
