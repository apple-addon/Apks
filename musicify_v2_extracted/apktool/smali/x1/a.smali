.class public final Lx1/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:[J

.field public b:[J

.field public c:I


# direct methods
.method public static synthetic b(Lx1/a;IIIIIIZZZI)V
    .locals 12

    .line 1
    and-int/lit8 v0, p10, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    move v7, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move/from16 v7, p6

    .line 9
    .line 10
    :goto_0
    const/4 v11, -0x1

    .line 11
    move-object v1, p0

    .line 12
    move v2, p1

    .line 13
    move v3, p2

    .line 14
    move v4, p3

    .line 15
    move/from16 v5, p4

    .line 16
    .line 17
    move/from16 v6, p5

    .line 18
    .line 19
    move/from16 v8, p7

    .line 20
    .line 21
    move/from16 v9, p8

    .line 22
    .line 23
    move/from16 v10, p9

    .line 24
    .line 25
    invoke-virtual/range {v1 .. v11}, Lx1/a;->a(IIIIIIZZZI)V

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a(IIIIIIZZZI)V
    .locals 9

    .line 1
    iget-object v0, p0, Lx1/a;->a:[J

    .line 2
    .line 3
    iget v1, p0, Lx1/a;->c:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x3

    .line 6
    .line 7
    iput v2, p0, Lx1/a;->c:I

    .line 8
    .line 9
    array-length v3, v0

    .line 10
    if-gt v3, v2, :cond_0

    .line 11
    .line 12
    mul-int/lit8 v3, v3, 0x2

    .line 13
    .line 14
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v3, "copyOf(...)"

    .line 23
    .line 24
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lx1/a;->a:[J

    .line 28
    .line 29
    iget-object v0, p0, Lx1/a;->b:[J

    .line 30
    .line 31
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lx1/a;->b:[J

    .line 39
    .line 40
    :cond_0
    iget-object p0, p0, Lx1/a;->a:[J

    .line 41
    .line 42
    int-to-long v2, p2

    .line 43
    const/16 p2, 0x20

    .line 44
    .line 45
    shl-long/2addr v2, p2

    .line 46
    int-to-long v4, p3

    .line 47
    const-wide v6, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    and-long/2addr v4, v6

    .line 53
    or-long/2addr v2, v4

    .line 54
    aput-wide v2, p0, v1

    .line 55
    .line 56
    add-int/lit8 p3, v1, 0x1

    .line 57
    .line 58
    int-to-long v2, p4

    .line 59
    shl-long/2addr v2, p2

    .line 60
    int-to-long v4, p5

    .line 61
    and-long/2addr v4, v6

    .line 62
    or-long/2addr v2, v4

    .line 63
    aput-wide v2, p0, p3

    .line 64
    .line 65
    add-int/lit8 p2, v1, 0x2

    .line 66
    .line 67
    move/from16 p3, p9

    .line 68
    .line 69
    int-to-long v2, p3

    .line 70
    const/16 p3, 0x3f

    .line 71
    .line 72
    shl-long/2addr v2, p3

    .line 73
    move/from16 p3, p8

    .line 74
    .line 75
    int-to-long v4, p3

    .line 76
    const/16 p3, 0x3e

    .line 77
    .line 78
    shl-long/2addr v4, p3

    .line 79
    or-long/2addr v2, v4

    .line 80
    move/from16 p3, p7

    .line 81
    .line 82
    int-to-long v4, p3

    .line 83
    const/16 p3, 0x3d

    .line 84
    .line 85
    shl-long/2addr v4, p3

    .line 86
    or-long/2addr v2, v4

    .line 87
    const/4 p3, 0x1

    .line 88
    int-to-long v4, p3

    .line 89
    const/16 p3, 0x3c

    .line 90
    .line 91
    shl-long/2addr v4, p3

    .line 92
    or-long/2addr v2, v4

    .line 93
    const/4 p3, 0x0

    .line 94
    const/16 v0, 0x3ff

    .line 95
    .line 96
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    .line 97
    .line 98
    .line 99
    move-result p3

    .line 100
    int-to-long v4, p3

    .line 101
    const/16 p3, 0x32

    .line 102
    .line 103
    shl-long/2addr v4, p3

    .line 104
    or-long/2addr v2, v4

    .line 105
    const v4, 0x1ffffff

    .line 106
    .line 107
    .line 108
    and-int v5, p6, v4

    .line 109
    .line 110
    int-to-long v6, v5

    .line 111
    const/16 v8, 0x19

    .line 112
    .line 113
    shl-long/2addr v6, v8

    .line 114
    or-long/2addr v2, v6

    .line 115
    and-int/2addr p1, v4

    .line 116
    int-to-long v6, p1

    .line 117
    or-long/2addr v2, v6

    .line 118
    aput-wide v2, p0, p2

    .line 119
    .line 120
    if-gez p6, :cond_1

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_1
    const/4 p1, -0x1

    .line 124
    move/from16 p2, p10

    .line 125
    .line 126
    if-eq p2, p1, :cond_2

    .line 127
    .line 128
    move p1, p2

    .line 129
    goto :goto_0

    .line 130
    :cond_2
    add-int/lit8 p1, v1, -0x3

    .line 131
    .line 132
    :goto_0
    if-ltz p1, :cond_4

    .line 133
    .line 134
    add-int/lit8 p2, p1, 0x2

    .line 135
    .line 136
    aget-wide v2, p0, p2

    .line 137
    .line 138
    long-to-int v6, v2

    .line 139
    and-int/2addr v6, v4

    .line 140
    if-ne v6, v5, :cond_3

    .line 141
    .line 142
    sub-int/2addr v1, p1

    .line 143
    div-int/lit8 v1, v1, 0x3

    .line 144
    .line 145
    sget-wide v4, Lx1/b;->a:J

    .line 146
    .line 147
    and-long/2addr v2, v4

    .line 148
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    int-to-long v0, p1

    .line 153
    shl-long/2addr v0, p3

    .line 154
    or-long/2addr v0, v2

    .line 155
    aput-wide v0, p0, p2

    .line 156
    .line 157
    return-void

    .line 158
    :cond_3
    add-int/lit8 p1, p1, -0x3

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_4
    :goto_1
    return-void
.end method

.method public final c(IZ)V
    .locals 8

    .line 1
    const v0, 0x1ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Lx1/a;->a:[J

    .line 6
    .line 7
    iget p0, p0, Lx1/a;->c:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    array-length v3, v1

    .line 11
    add-int/lit8 v3, v3, -0x2

    .line 12
    .line 13
    if-ge v2, v3, :cond_1

    .line 14
    .line 15
    if-ge v2, p0, :cond_1

    .line 16
    .line 17
    add-int/lit8 v3, v2, 0x2

    .line 18
    .line 19
    aget-wide v4, v1, v3

    .line 20
    .line 21
    long-to-int v6, v4

    .line 22
    and-int/2addr v6, v0

    .line 23
    if-ne v6, p1, :cond_0

    .line 24
    .line 25
    const-wide p0, 0x6fffffffffffffffL    # 3.1050361846014175E231

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long/2addr p0, v4

    .line 31
    int-to-long v4, p2

    .line 32
    const-wide/high16 v6, 0x1000000000000000L

    .line 33
    .line 34
    mul-long/2addr v6, v4

    .line 35
    or-long/2addr p0, v6

    .line 36
    const-wide/high16 v6, -0x8000000000000000L

    .line 37
    .line 38
    mul-long/2addr v4, v6

    .line 39
    or-long/2addr p0, v4

    .line 40
    aput-wide p0, v1, v3

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    add-int/lit8 v2, v2, 0x3

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method public final d(IIJ)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lx1/a;->a:[J

    .line 4
    .line 5
    iget-object v2, v0, Lx1/a;->b:[J

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    aput-wide p3, v2, v3

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    :cond_0
    if-lez v3, :cond_4

    .line 12
    .line 13
    add-int/lit8 v3, v3, -0x1

    .line 14
    .line 15
    aget-wide v4, v2, v3

    .line 16
    .line 17
    long-to-int v6, v4

    .line 18
    const v7, 0x1ffffff

    .line 19
    .line 20
    .line 21
    and-int/2addr v6, v7

    .line 22
    const/16 v8, 0x19

    .line 23
    .line 24
    shr-long v9, v4, v8

    .line 25
    .line 26
    long-to-int v9, v9

    .line 27
    and-int/2addr v9, v7

    .line 28
    const/16 v10, 0x32

    .line 29
    .line 30
    shr-long/2addr v4, v10

    .line 31
    long-to-int v4, v4

    .line 32
    const/16 v5, 0x3ff

    .line 33
    .line 34
    and-int/2addr v4, v5

    .line 35
    if-ne v4, v5, :cond_1

    .line 36
    .line 37
    iget v4, v0, Lx1/a;->c:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    mul-int/lit8 v4, v4, 0x3

    .line 41
    .line 42
    add-int/2addr v4, v9

    .line 43
    :goto_0
    if-ltz v9, :cond_4

    .line 44
    .line 45
    :goto_1
    array-length v11, v1

    .line 46
    add-int/lit8 v11, v11, -0x2

    .line 47
    .line 48
    if-ge v9, v11, :cond_0

    .line 49
    .line 50
    if-ge v9, v4, :cond_0

    .line 51
    .line 52
    add-int/lit8 v11, v9, 0x2

    .line 53
    .line 54
    aget-wide v12, v1, v11

    .line 55
    .line 56
    shr-long v14, v12, v8

    .line 57
    .line 58
    long-to-int v14, v14

    .line 59
    and-int/2addr v14, v7

    .line 60
    if-ne v14, v6, :cond_2

    .line 61
    .line 62
    aget-wide v14, v1, v9

    .line 63
    .line 64
    add-int/lit8 v16, v9, 0x1

    .line 65
    .line 66
    move/from16 p3, v7

    .line 67
    .line 68
    move/from16 p4, v8

    .line 69
    .line 70
    aget-wide v7, v1, v16

    .line 71
    .line 72
    const/16 v17, 0x20

    .line 73
    .line 74
    move/from16 v18, v10

    .line 75
    .line 76
    move/from16 v19, v11

    .line 77
    .line 78
    shr-long v10, v14, v17

    .line 79
    .line 80
    long-to-int v10, v10

    .line 81
    add-int v10, v10, p1

    .line 82
    .line 83
    long-to-int v11, v14

    .line 84
    add-int v11, v11, p2

    .line 85
    .line 86
    int-to-long v14, v10

    .line 87
    shl-long v14, v14, v17

    .line 88
    .line 89
    int-to-long v10, v11

    .line 90
    const-wide v20, 0xffffffffL

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    and-long v10, v10, v20

    .line 96
    .line 97
    or-long/2addr v10, v14

    .line 98
    aput-wide v10, v1, v9

    .line 99
    .line 100
    shr-long v10, v7, v17

    .line 101
    .line 102
    long-to-int v10, v10

    .line 103
    add-int v10, v10, p1

    .line 104
    .line 105
    long-to-int v7, v7

    .line 106
    add-int v7, v7, p2

    .line 107
    .line 108
    int-to-long v10, v10

    .line 109
    shl-long v10, v10, v17

    .line 110
    .line 111
    int-to-long v7, v7

    .line 112
    and-long v7, v7, v20

    .line 113
    .line 114
    or-long/2addr v7, v10

    .line 115
    aput-wide v7, v1, v16

    .line 116
    .line 117
    const/16 v7, 0x3f

    .line 118
    .line 119
    shr-long v7, v12, v7

    .line 120
    .line 121
    const-wide/16 v10, 0x1

    .line 122
    .line 123
    and-long/2addr v7, v10

    .line 124
    const/16 v10, 0x3c

    .line 125
    .line 126
    shl-long/2addr v7, v10

    .line 127
    or-long/2addr v7, v12

    .line 128
    aput-wide v7, v1, v19

    .line 129
    .line 130
    shr-long v7, v12, v18

    .line 131
    .line 132
    long-to-int v7, v7

    .line 133
    and-int/2addr v7, v5

    .line 134
    if-lez v7, :cond_3

    .line 135
    .line 136
    add-int/lit8 v7, v3, 0x1

    .line 137
    .line 138
    add-int/lit8 v8, v9, 0x3

    .line 139
    .line 140
    sget-wide v10, Lx1/b;->b:J

    .line 141
    .line 142
    and-long/2addr v10, v12

    .line 143
    and-int v8, v8, p3

    .line 144
    .line 145
    int-to-long v12, v8

    .line 146
    shl-long v12, v12, p4

    .line 147
    .line 148
    or-long/2addr v10, v12

    .line 149
    aput-wide v10, v2, v3

    .line 150
    .line 151
    move v3, v7

    .line 152
    goto :goto_2

    .line 153
    :cond_2
    move/from16 p3, v7

    .line 154
    .line 155
    move/from16 p4, v8

    .line 156
    .line 157
    move/from16 v18, v10

    .line 158
    .line 159
    :cond_3
    :goto_2
    add-int/lit8 v9, v9, 0x3

    .line 160
    .line 161
    move/from16 v7, p3

    .line 162
    .line 163
    move/from16 v8, p4

    .line 164
    .line 165
    move/from16 v10, v18

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_4
    return-void
.end method

.method public final e(ILoi/r;)V
    .locals 6

    .line 1
    const v0, 0x1ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Lx1/a;->a:[J

    .line 6
    .line 7
    iget p0, p0, Lx1/a;->c:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    array-length v3, v1

    .line 11
    add-int/lit8 v3, v3, -0x2

    .line 12
    .line 13
    if-ge v2, v3, :cond_1

    .line 14
    .line 15
    if-ge v2, p0, :cond_1

    .line 16
    .line 17
    add-int/lit8 v3, v2, 0x2

    .line 18
    .line 19
    aget-wide v3, v1, v3

    .line 20
    .line 21
    long-to-int v3, v3

    .line 22
    and-int/2addr v3, v0

    .line 23
    if-ne v3, p1, :cond_0

    .line 24
    .line 25
    aget-wide p0, v1, v2

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    aget-wide v0, v1, v2

    .line 30
    .line 31
    const/16 v2, 0x20

    .line 32
    .line 33
    shr-long v3, p0, v2

    .line 34
    .line 35
    long-to-int v3, v3

    .line 36
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    long-to-int p0, p0

    .line 41
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    shr-long v4, v0, v2

    .line 46
    .line 47
    long-to-int p1, v4

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    long-to-int v0, v0

    .line 53
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-interface {p2, v3, p0, p1, v0}, Loi/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    add-int/lit8 v2, v2, 0x3

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    return-void
.end method
