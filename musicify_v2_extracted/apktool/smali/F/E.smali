.class public final LF/E;
.super LF/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "LF/q<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public f:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LF/q;-><init>()V

    .line 2
    .line 3
    .line 4
    if-ltz p1, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, LF/W;->e(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, LF/E;->e(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const-string p0, "Capacity must be a positive value."

    .line 15
    .line 16
    invoke-static {p0}, LE/a;->l(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method


# virtual methods
.method public final c()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LF/q;->e:I

    .line 3
    .line 4
    iget-object v1, p0, LF/q;->a:[J

    .line 5
    .line 6
    sget-object v2, LF/W;->a:[J

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    const-wide v2, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    invoke-static {v1, v2, v3}, Lla/f0;->x([JJ)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LF/q;->a:[J

    .line 19
    .line 20
    iget v2, p0, LF/q;->d:I

    .line 21
    .line 22
    shr-int/lit8 v3, v2, 0x3

    .line 23
    .line 24
    and-int/lit8 v2, v2, 0x7

    .line 25
    .line 26
    shl-int/lit8 v2, v2, 0x3

    .line 27
    .line 28
    aget-wide v4, v1, v3

    .line 29
    .line 30
    const-wide/16 v6, 0xff

    .line 31
    .line 32
    shl-long/2addr v6, v2

    .line 33
    not-long v8, v6

    .line 34
    and-long/2addr v4, v8

    .line 35
    or-long/2addr v4, v6

    .line 36
    aput-wide v4, v1, v3

    .line 37
    .line 38
    :cond_0
    iget-object v1, p0, LF/q;->c:[Ljava/lang/Object;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    iget v3, p0, LF/q;->d:I

    .line 42
    .line 43
    invoke-static {v1, v2, v0, v3}, Lla/f0;->v([Ljava/lang/Object;LUj/y;II)V

    .line 44
    .line 45
    .line 46
    iget v0, p0, LF/q;->d:I

    .line 47
    .line 48
    invoke-static {v0}, LF/W;->a(I)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget v1, p0, LF/q;->e:I

    .line 53
    .line 54
    sub-int/2addr v0, v1

    .line 55
    iput v0, p0, LF/E;->f:I

    .line 56
    .line 57
    return-void
.end method

.method public final d(I)I
    .locals 9

    .line 1
    iget v0, p0, LF/q;->d:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, LF/q;->a:[J

    .line 6
    .line 7
    shr-int/lit8 v3, p1, 0x3

    .line 8
    .line 9
    and-int/lit8 v4, p1, 0x7

    .line 10
    .line 11
    shl-int/lit8 v4, v4, 0x3

    .line 12
    .line 13
    aget-wide v5, v2, v3

    .line 14
    .line 15
    ushr-long/2addr v5, v4

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    aget-wide v2, v2, v3

    .line 19
    .line 20
    rsub-int/lit8 v7, v4, 0x40

    .line 21
    .line 22
    shl-long/2addr v2, v7

    .line 23
    int-to-long v7, v4

    .line 24
    neg-long v7, v7

    .line 25
    const/16 v4, 0x3f

    .line 26
    .line 27
    shr-long/2addr v7, v4

    .line 28
    and-long/2addr v2, v7

    .line 29
    or-long/2addr v2, v5

    .line 30
    not-long v4, v2

    .line 31
    const/4 v6, 0x7

    .line 32
    shl-long/2addr v4, v6

    .line 33
    and-long/2addr v2, v4

    .line 34
    const-wide v4, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v2, v4

    .line 40
    const-wide/16 v4, 0x0

    .line 41
    .line 42
    cmp-long v4, v2, v4

    .line 43
    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    shr-int/lit8 p0, p0, 0x3

    .line 51
    .line 52
    add-int/2addr p1, p0

    .line 53
    and-int p0, p1, v0

    .line 54
    .line 55
    return p0

    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x8

    .line 57
    .line 58
    add-int/2addr p1, v1

    .line 59
    and-int/2addr p1, v0

    .line 60
    goto :goto_0
.end method

.method public final e(I)V
    .locals 9

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, LF/W;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x7

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput p1, p0, LF/q;->d:I

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    sget-object v0, LF/W;->a:[J

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    add-int/lit8 v0, p1, 0xf

    .line 22
    .line 23
    and-int/lit8 v0, v0, -0x8

    .line 24
    .line 25
    shr-int/lit8 v0, v0, 0x3

    .line 26
    .line 27
    new-array v0, v0, [J

    .line 28
    .line 29
    const-wide v1, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1, v2}, Lla/f0;->x([JJ)V

    .line 35
    .line 36
    .line 37
    :goto_1
    iput-object v0, p0, LF/q;->a:[J

    .line 38
    .line 39
    shr-int/lit8 v1, p1, 0x3

    .line 40
    .line 41
    and-int/lit8 v2, p1, 0x7

    .line 42
    .line 43
    shl-int/lit8 v2, v2, 0x3

    .line 44
    .line 45
    aget-wide v3, v0, v1

    .line 46
    .line 47
    const-wide/16 v5, 0xff

    .line 48
    .line 49
    shl-long/2addr v5, v2

    .line 50
    not-long v7, v5

    .line 51
    and-long v2, v3, v7

    .line 52
    .line 53
    or-long/2addr v2, v5

    .line 54
    aput-wide v2, v0, v1

    .line 55
    .line 56
    iget v0, p0, LF/q;->d:I

    .line 57
    .line 58
    invoke-static {v0}, LF/W;->a(I)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iget v1, p0, LF/q;->e:I

    .line 63
    .line 64
    sub-int/2addr v0, v1

    .line 65
    iput v0, p0, LF/E;->f:I

    .line 66
    .line 67
    new-array v0, p1, [J

    .line 68
    .line 69
    iput-object v0, p0, LF/q;->b:[J

    .line 70
    .line 71
    new-array p1, p1, [Ljava/lang/Object;

    .line 72
    .line 73
    iput-object p1, p0, LF/q;->c:[Ljava/lang/Object;

    .line 74
    .line 75
    return-void
.end method

.method public final f(J)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TV;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->hashCode(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x3361d2af    # -8.293031E7f

    .line 6
    .line 7
    .line 8
    mul-int/2addr v0, v1

    .line 9
    shl-int/lit8 v1, v0, 0x10

    .line 10
    .line 11
    xor-int/2addr v0, v1

    .line 12
    and-int/lit8 v1, v0, 0x7f

    .line 13
    .line 14
    iget v2, p0, LF/q;->d:I

    .line 15
    .line 16
    ushr-int/lit8 v0, v0, 0x7

    .line 17
    .line 18
    and-int/2addr v0, v2

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    iget-object v4, p0, LF/q;->a:[J

    .line 21
    .line 22
    shr-int/lit8 v5, v0, 0x3

    .line 23
    .line 24
    and-int/lit8 v6, v0, 0x7

    .line 25
    .line 26
    shl-int/lit8 v6, v6, 0x3

    .line 27
    .line 28
    aget-wide v7, v4, v5

    .line 29
    .line 30
    ushr-long/2addr v7, v6

    .line 31
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    aget-wide v4, v4, v5

    .line 34
    .line 35
    rsub-int/lit8 v9, v6, 0x40

    .line 36
    .line 37
    shl-long/2addr v4, v9

    .line 38
    int-to-long v9, v6

    .line 39
    neg-long v9, v9

    .line 40
    const/16 v6, 0x3f

    .line 41
    .line 42
    shr-long/2addr v9, v6

    .line 43
    and-long/2addr v4, v9

    .line 44
    or-long/2addr v4, v7

    .line 45
    int-to-long v6, v1

    .line 46
    const-wide v8, 0x101010101010101L

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    mul-long/2addr v6, v8

    .line 52
    xor-long/2addr v6, v4

    .line 53
    sub-long v8, v6, v8

    .line 54
    .line 55
    not-long v6, v6

    .line 56
    and-long/2addr v6, v8

    .line 57
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    and-long/2addr v6, v8

    .line 63
    :goto_1
    const-wide/16 v10, 0x0

    .line 64
    .line 65
    cmp-long v12, v6, v10

    .line 66
    .line 67
    if-eqz v12, :cond_1

    .line 68
    .line 69
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    shr-int/lit8 v10, v10, 0x3

    .line 74
    .line 75
    add-int/2addr v10, v0

    .line 76
    and-int/2addr v10, v2

    .line 77
    iget-object v11, p0, LF/q;->b:[J

    .line 78
    .line 79
    aget-wide v11, v11, v10

    .line 80
    .line 81
    cmp-long v11, v11, p1

    .line 82
    .line 83
    if-nez v11, :cond_0

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_0
    const-wide/16 v10, 0x1

    .line 87
    .line 88
    sub-long v10, v6, v10

    .line 89
    .line 90
    and-long/2addr v6, v10

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    not-long v6, v4

    .line 93
    const/4 v12, 0x6

    .line 94
    shl-long/2addr v6, v12

    .line 95
    and-long/2addr v4, v6

    .line 96
    and-long/2addr v4, v8

    .line 97
    cmp-long v4, v4, v10

    .line 98
    .line 99
    if-eqz v4, :cond_3

    .line 100
    .line 101
    const/4 v10, -0x1

    .line 102
    :goto_2
    const/4 p1, 0x0

    .line 103
    if-ltz v10, :cond_2

    .line 104
    .line 105
    iget p2, p0, LF/q;->e:I

    .line 106
    .line 107
    add-int/lit8 p2, p2, -0x1

    .line 108
    .line 109
    iput p2, p0, LF/q;->e:I

    .line 110
    .line 111
    iget-object p2, p0, LF/q;->a:[J

    .line 112
    .line 113
    iget v0, p0, LF/q;->d:I

    .line 114
    .line 115
    shr-int/lit8 v1, v10, 0x3

    .line 116
    .line 117
    and-int/lit8 v2, v10, 0x7

    .line 118
    .line 119
    shl-int/lit8 v2, v2, 0x3

    .line 120
    .line 121
    aget-wide v3, p2, v1

    .line 122
    .line 123
    const-wide/16 v5, 0xff

    .line 124
    .line 125
    shl-long/2addr v5, v2

    .line 126
    not-long v5, v5

    .line 127
    and-long/2addr v3, v5

    .line 128
    const-wide/16 v5, 0xfe

    .line 129
    .line 130
    shl-long/2addr v5, v2

    .line 131
    or-long v2, v3, v5

    .line 132
    .line 133
    aput-wide v2, p2, v1

    .line 134
    .line 135
    add-int/lit8 v1, v10, -0x7

    .line 136
    .line 137
    and-int/2addr v1, v0

    .line 138
    and-int/lit8 v0, v0, 0x7

    .line 139
    .line 140
    add-int/2addr v1, v0

    .line 141
    shr-int/lit8 v0, v1, 0x3

    .line 142
    .line 143
    aput-wide v2, p2, v0

    .line 144
    .line 145
    iget-object p0, p0, LF/q;->c:[Ljava/lang/Object;

    .line 146
    .line 147
    aget-object p2, p0, v10

    .line 148
    .line 149
    aput-object p1, p0, v10

    .line 150
    .line 151
    return-object p2

    .line 152
    :cond_2
    return-object p1

    .line 153
    :cond_3
    add-int/lit8 v3, v3, 0x8

    .line 154
    .line 155
    add-int/2addr v0, v3

    .line 156
    and-int/2addr v0, v2

    .line 157
    goto/16 :goto_0
.end method

.method public final g(JLjava/lang/Object;)V
    .locals 38
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, -0x3361d2af    # -8.293031E7f

    .line 8
    .line 9
    .line 10
    mul-int/2addr v1, v2

    .line 11
    shl-int/lit8 v3, v1, 0x10

    .line 12
    .line 13
    xor-int/2addr v1, v3

    .line 14
    ushr-int/lit8 v3, v1, 0x7

    .line 15
    .line 16
    and-int/lit8 v1, v1, 0x7f

    .line 17
    .line 18
    iget v4, v0, LF/q;->d:I

    .line 19
    .line 20
    and-int v5, v3, v4

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    :goto_0
    iget-object v8, v0, LF/q;->a:[J

    .line 24
    .line 25
    shr-int/lit8 v9, v5, 0x3

    .line 26
    .line 27
    and-int/lit8 v10, v5, 0x7

    .line 28
    .line 29
    shl-int/lit8 v10, v10, 0x3

    .line 30
    .line 31
    aget-wide v11, v8, v9

    .line 32
    .line 33
    ushr-long/2addr v11, v10

    .line 34
    const/4 v13, 0x1

    .line 35
    add-int/2addr v9, v13

    .line 36
    aget-wide v8, v8, v9

    .line 37
    .line 38
    rsub-int/lit8 v14, v10, 0x40

    .line 39
    .line 40
    shl-long/2addr v8, v14

    .line 41
    int-to-long v14, v10

    .line 42
    neg-long v14, v14

    .line 43
    const/16 v10, 0x3f

    .line 44
    .line 45
    shr-long/2addr v14, v10

    .line 46
    and-long/2addr v8, v14

    .line 47
    or-long/2addr v8, v11

    .line 48
    int-to-long v10, v1

    .line 49
    const-wide v14, 0x101010101010101L

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    mul-long v16, v10, v14

    .line 55
    .line 56
    move/from16 v18, v7

    .line 57
    .line 58
    const/4 v12, 0x0

    .line 59
    xor-long v6, v8, v16

    .line 60
    .line 61
    sub-long v14, v6, v14

    .line 62
    .line 63
    not-long v6, v6

    .line 64
    and-long/2addr v6, v14

    .line 65
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    and-long/2addr v6, v14

    .line 71
    :goto_1
    const-wide/16 v16, 0x0

    .line 72
    .line 73
    cmp-long v19, v6, v16

    .line 74
    .line 75
    if-eqz v19, :cond_1

    .line 76
    .line 77
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 78
    .line 79
    .line 80
    move-result v16

    .line 81
    shr-int/lit8 v16, v16, 0x3

    .line 82
    .line 83
    add-int v16, v5, v16

    .line 84
    .line 85
    and-int v16, v16, v4

    .line 86
    .line 87
    move/from16 v19, v2

    .line 88
    .line 89
    iget-object v2, v0, LF/q;->b:[J

    .line 90
    .line 91
    aget-wide v20, v2, v16

    .line 92
    .line 93
    cmp-long v2, v20, p1

    .line 94
    .line 95
    if-nez v2, :cond_0

    .line 96
    .line 97
    goto/16 :goto_e

    .line 98
    .line 99
    :cond_0
    const-wide/16 v16, 0x1

    .line 100
    .line 101
    sub-long v16, v6, v16

    .line 102
    .line 103
    and-long v6, v6, v16

    .line 104
    .line 105
    move/from16 v2, v19

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    move/from16 v19, v2

    .line 109
    .line 110
    not-long v6, v8

    .line 111
    const/4 v2, 0x6

    .line 112
    shl-long/2addr v6, v2

    .line 113
    and-long/2addr v6, v8

    .line 114
    and-long/2addr v6, v14

    .line 115
    cmp-long v2, v6, v16

    .line 116
    .line 117
    const/16 v6, 0x8

    .line 118
    .line 119
    if-eqz v2, :cond_f

    .line 120
    .line 121
    invoke-virtual {v0, v3}, LF/E;->d(I)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    iget v2, v0, LF/E;->f:I

    .line 126
    .line 127
    const-wide/16 v20, 0xff

    .line 128
    .line 129
    if-nez v2, :cond_2

    .line 130
    .line 131
    iget-object v2, v0, LF/q;->a:[J

    .line 132
    .line 133
    shr-int/lit8 v5, v1, 0x3

    .line 134
    .line 135
    aget-wide v22, v2, v5

    .line 136
    .line 137
    and-int/lit8 v2, v1, 0x7

    .line 138
    .line 139
    shl-int/lit8 v2, v2, 0x3

    .line 140
    .line 141
    shr-long v22, v22, v2

    .line 142
    .line 143
    and-long v22, v22, v20

    .line 144
    .line 145
    const-wide/16 v24, 0xfe

    .line 146
    .line 147
    cmp-long v2, v22, v24

    .line 148
    .line 149
    if-nez v2, :cond_3

    .line 150
    .line 151
    :cond_2
    move-wide/from16 v30, v10

    .line 152
    .line 153
    move/from16 v23, v12

    .line 154
    .line 155
    move/from16 v18, v13

    .line 156
    .line 157
    const-wide/16 v26, 0x80

    .line 158
    .line 159
    const/16 v28, 0x7

    .line 160
    .line 161
    goto/16 :goto_c

    .line 162
    .line 163
    :cond_3
    iget v1, v0, LF/q;->d:I

    .line 164
    .line 165
    if-le v1, v6, :cond_b

    .line 166
    .line 167
    iget v2, v0, LF/q;->e:I

    .line 168
    .line 169
    const/4 v9, 0x7

    .line 170
    int-to-long v4, v2

    .line 171
    const-wide/16 v22, 0x20

    .line 172
    .line 173
    mul-long v4, v4, v22

    .line 174
    .line 175
    int-to-long v1, v1

    .line 176
    const-wide/16 v22, 0x19

    .line 177
    .line 178
    mul-long v1, v1, v22

    .line 179
    .line 180
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-gtz v1, :cond_a

    .line 185
    .line 186
    iget-object v1, v0, LF/q;->a:[J

    .line 187
    .line 188
    iget v2, v0, LF/q;->d:I

    .line 189
    .line 190
    iget-object v4, v0, LF/q;->b:[J

    .line 191
    .line 192
    iget-object v5, v0, LF/q;->c:[Ljava/lang/Object;

    .line 193
    .line 194
    add-int/lit8 v18, v2, 0x7

    .line 195
    .line 196
    move/from16 v22, v6

    .line 197
    .line 198
    shr-int/lit8 v6, v18, 0x3

    .line 199
    .line 200
    move v7, v12

    .line 201
    const-wide/16 v26, 0x80

    .line 202
    .line 203
    :goto_2
    if-ge v7, v6, :cond_4

    .line 204
    .line 205
    aget-wide v28, v1, v7

    .line 206
    .line 207
    move v8, v9

    .line 208
    move-wide/from16 v30, v10

    .line 209
    .line 210
    and-long v9, v28, v14

    .line 211
    .line 212
    move/from16 v23, v12

    .line 213
    .line 214
    move v11, v13

    .line 215
    not-long v12, v9

    .line 216
    ushr-long/2addr v9, v8

    .line 217
    add-long/2addr v12, v9

    .line 218
    const-wide v9, -0x101010101010102L

    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    and-long/2addr v9, v12

    .line 224
    aput-wide v9, v1, v7

    .line 225
    .line 226
    add-int/lit8 v7, v7, 0x1

    .line 227
    .line 228
    move v9, v8

    .line 229
    move v13, v11

    .line 230
    move/from16 v12, v23

    .line 231
    .line 232
    move-wide/from16 v10, v30

    .line 233
    .line 234
    goto :goto_2

    .line 235
    :cond_4
    move v8, v9

    .line 236
    move-wide/from16 v30, v10

    .line 237
    .line 238
    move/from16 v23, v12

    .line 239
    .line 240
    move v11, v13

    .line 241
    invoke-static {v1}, Lbi/n;->U([J)I

    .line 242
    .line 243
    .line 244
    move-result v6

    .line 245
    add-int/lit8 v7, v6, -0x1

    .line 246
    .line 247
    aget-wide v9, v1, v7

    .line 248
    .line 249
    const-wide v12, 0xffffffffffffffL

    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    and-long/2addr v9, v12

    .line 255
    const-wide/high16 v14, -0x100000000000000L

    .line 256
    .line 257
    or-long/2addr v9, v14

    .line 258
    aput-wide v9, v1, v7

    .line 259
    .line 260
    aget-wide v9, v1, v23

    .line 261
    .line 262
    aput-wide v9, v1, v6

    .line 263
    .line 264
    move/from16 v6, v23

    .line 265
    .line 266
    :goto_3
    if-eq v6, v2, :cond_9

    .line 267
    .line 268
    shr-int/lit8 v7, v6, 0x3

    .line 269
    .line 270
    aget-wide v9, v1, v7

    .line 271
    .line 272
    and-int/lit8 v14, v6, 0x7

    .line 273
    .line 274
    shl-int/lit8 v14, v14, 0x3

    .line 275
    .line 276
    shr-long/2addr v9, v14

    .line 277
    and-long v9, v9, v20

    .line 278
    .line 279
    cmp-long v15, v9, v26

    .line 280
    .line 281
    if-nez v15, :cond_5

    .line 282
    .line 283
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 284
    .line 285
    goto :goto_3

    .line 286
    :cond_5
    cmp-long v9, v9, v24

    .line 287
    .line 288
    if-eqz v9, :cond_6

    .line 289
    .line 290
    goto :goto_4

    .line 291
    :cond_6
    aget-wide v9, v4, v6

    .line 292
    .line 293
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 294
    .line 295
    .line 296
    move-result v9

    .line 297
    mul-int v9, v9, v19

    .line 298
    .line 299
    shl-int/lit8 v10, v9, 0x10

    .line 300
    .line 301
    xor-int/2addr v9, v10

    .line 302
    ushr-int/lit8 v10, v9, 0x7

    .line 303
    .line 304
    invoke-virtual {v0, v10}, LF/E;->d(I)I

    .line 305
    .line 306
    .line 307
    move-result v15

    .line 308
    and-int/2addr v10, v2

    .line 309
    sub-int v18, v15, v10

    .line 310
    .line 311
    and-int v18, v18, v2

    .line 312
    .line 313
    move/from16 v28, v8

    .line 314
    .line 315
    div-int/lit8 v8, v18, 0x8

    .line 316
    .line 317
    sub-int v10, v6, v10

    .line 318
    .line 319
    and-int/2addr v10, v2

    .line 320
    div-int/lit8 v10, v10, 0x8

    .line 321
    .line 322
    const-wide/high16 v32, -0x8000000000000000L

    .line 323
    .line 324
    if-ne v8, v10, :cond_7

    .line 325
    .line 326
    and-int/lit8 v8, v9, 0x7f

    .line 327
    .line 328
    int-to-long v8, v8

    .line 329
    aget-wide v34, v1, v7

    .line 330
    .line 331
    move v10, v11

    .line 332
    move-wide/from16 v36, v12

    .line 333
    .line 334
    shl-long v11, v20, v14

    .line 335
    .line 336
    not-long v11, v11

    .line 337
    and-long v11, v34, v11

    .line 338
    .line 339
    shl-long/2addr v8, v14

    .line 340
    or-long/2addr v8, v11

    .line 341
    aput-wide v8, v1, v7

    .line 342
    .line 343
    array-length v7, v1

    .line 344
    sub-int/2addr v7, v10

    .line 345
    aget-wide v8, v1, v23

    .line 346
    .line 347
    and-long v8, v8, v36

    .line 348
    .line 349
    or-long v8, v8, v32

    .line 350
    .line 351
    aput-wide v8, v1, v7

    .line 352
    .line 353
    add-int/lit8 v6, v6, 0x1

    .line 354
    .line 355
    move v11, v10

    .line 356
    move/from16 v8, v28

    .line 357
    .line 358
    :goto_5
    move-wide/from16 v12, v36

    .line 359
    .line 360
    goto :goto_3

    .line 361
    :cond_7
    move v10, v11

    .line 362
    move-wide/from16 v36, v12

    .line 363
    .line 364
    shr-int/lit8 v8, v15, 0x3

    .line 365
    .line 366
    aget-wide v11, v1, v8

    .line 367
    .line 368
    and-int/lit8 v13, v15, 0x7

    .line 369
    .line 370
    shl-int/lit8 v13, v13, 0x3

    .line 371
    .line 372
    shr-long v34, v11, v13

    .line 373
    .line 374
    and-long v34, v34, v20

    .line 375
    .line 376
    cmp-long v18, v34, v26

    .line 377
    .line 378
    if-nez v18, :cond_8

    .line 379
    .line 380
    and-int/lit8 v9, v9, 0x7f

    .line 381
    .line 382
    move/from16 v18, v10

    .line 383
    .line 384
    move-wide/from16 v34, v11

    .line 385
    .line 386
    int-to-long v10, v9

    .line 387
    move-object v12, v4

    .line 388
    move-object/from16 v29, v5

    .line 389
    .line 390
    shl-long v4, v20, v13

    .line 391
    .line 392
    not-long v4, v4

    .line 393
    and-long v4, v34, v4

    .line 394
    .line 395
    shl-long v9, v10, v13

    .line 396
    .line 397
    or-long/2addr v4, v9

    .line 398
    aput-wide v4, v1, v8

    .line 399
    .line 400
    aget-wide v4, v1, v7

    .line 401
    .line 402
    shl-long v8, v20, v14

    .line 403
    .line 404
    not-long v8, v8

    .line 405
    and-long/2addr v4, v8

    .line 406
    shl-long v8, v26, v14

    .line 407
    .line 408
    or-long/2addr v4, v8

    .line 409
    aput-wide v4, v1, v7

    .line 410
    .line 411
    aget-wide v4, v12, v6

    .line 412
    .line 413
    aput-wide v4, v12, v15

    .line 414
    .line 415
    aput-wide v16, v12, v6

    .line 416
    .line 417
    aget-object v4, v29, v6

    .line 418
    .line 419
    aput-object v4, v29, v15

    .line 420
    .line 421
    const/4 v4, 0x0

    .line 422
    aput-object v4, v29, v6

    .line 423
    .line 424
    goto :goto_6

    .line 425
    :cond_8
    move-object/from16 v29, v5

    .line 426
    .line 427
    move/from16 v18, v10

    .line 428
    .line 429
    move-wide/from16 v34, v11

    .line 430
    .line 431
    move-object v12, v4

    .line 432
    and-int/lit8 v4, v9, 0x7f

    .line 433
    .line 434
    int-to-long v4, v4

    .line 435
    shl-long v9, v20, v13

    .line 436
    .line 437
    not-long v9, v9

    .line 438
    and-long v9, v34, v9

    .line 439
    .line 440
    shl-long/2addr v4, v13

    .line 441
    or-long/2addr v4, v9

    .line 442
    aput-wide v4, v1, v8

    .line 443
    .line 444
    aget-wide v4, v12, v15

    .line 445
    .line 446
    aget-wide v7, v12, v6

    .line 447
    .line 448
    aput-wide v7, v12, v15

    .line 449
    .line 450
    aput-wide v4, v12, v6

    .line 451
    .line 452
    aget-object v4, v29, v15

    .line 453
    .line 454
    aget-object v5, v29, v6

    .line 455
    .line 456
    aput-object v5, v29, v15

    .line 457
    .line 458
    aput-object v4, v29, v6

    .line 459
    .line 460
    add-int/lit8 v6, v6, -0x1

    .line 461
    .line 462
    :goto_6
    array-length v4, v1

    .line 463
    add-int/lit8 v4, v4, -0x1

    .line 464
    .line 465
    aget-wide v7, v1, v23

    .line 466
    .line 467
    and-long v7, v7, v36

    .line 468
    .line 469
    or-long v7, v7, v32

    .line 470
    .line 471
    aput-wide v7, v1, v4

    .line 472
    .line 473
    add-int/lit8 v6, v6, 0x1

    .line 474
    .line 475
    move-object v4, v12

    .line 476
    move/from16 v11, v18

    .line 477
    .line 478
    move/from16 v8, v28

    .line 479
    .line 480
    move-object/from16 v5, v29

    .line 481
    .line 482
    goto :goto_5

    .line 483
    :cond_9
    move/from16 v28, v8

    .line 484
    .line 485
    move/from16 v18, v11

    .line 486
    .line 487
    iget v1, v0, LF/q;->d:I

    .line 488
    .line 489
    invoke-static {v1}, LF/W;->a(I)I

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    iget v2, v0, LF/q;->e:I

    .line 494
    .line 495
    sub-int/2addr v1, v2

    .line 496
    iput v1, v0, LF/E;->f:I

    .line 497
    .line 498
    goto/16 :goto_b

    .line 499
    .line 500
    :cond_a
    move/from16 v28, v9

    .line 501
    .line 502
    :goto_7
    move-wide/from16 v30, v10

    .line 503
    .line 504
    move/from16 v23, v12

    .line 505
    .line 506
    move/from16 v18, v13

    .line 507
    .line 508
    const-wide/16 v26, 0x80

    .line 509
    .line 510
    goto :goto_8

    .line 511
    :cond_b
    const/16 v28, 0x7

    .line 512
    .line 513
    goto :goto_7

    .line 514
    :goto_8
    iget v1, v0, LF/q;->d:I

    .line 515
    .line 516
    invoke-static {v1}, LF/W;->c(I)I

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    iget-object v2, v0, LF/q;->a:[J

    .line 521
    .line 522
    iget-object v4, v0, LF/q;->b:[J

    .line 523
    .line 524
    iget-object v5, v0, LF/q;->c:[Ljava/lang/Object;

    .line 525
    .line 526
    iget v6, v0, LF/q;->d:I

    .line 527
    .line 528
    invoke-virtual {v0, v1}, LF/E;->e(I)V

    .line 529
    .line 530
    .line 531
    iget-object v1, v0, LF/q;->a:[J

    .line 532
    .line 533
    iget-object v7, v0, LF/q;->b:[J

    .line 534
    .line 535
    iget-object v8, v0, LF/q;->c:[Ljava/lang/Object;

    .line 536
    .line 537
    iget v9, v0, LF/q;->d:I

    .line 538
    .line 539
    move/from16 v10, v23

    .line 540
    .line 541
    :goto_9
    if-ge v10, v6, :cond_d

    .line 542
    .line 543
    shr-int/lit8 v11, v10, 0x3

    .line 544
    .line 545
    aget-wide v11, v2, v11

    .line 546
    .line 547
    and-int/lit8 v13, v10, 0x7

    .line 548
    .line 549
    shl-int/lit8 v13, v13, 0x3

    .line 550
    .line 551
    shr-long/2addr v11, v13

    .line 552
    and-long v11, v11, v20

    .line 553
    .line 554
    cmp-long v11, v11, v26

    .line 555
    .line 556
    if-gez v11, :cond_c

    .line 557
    .line 558
    aget-wide v11, v4, v10

    .line 559
    .line 560
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 561
    .line 562
    .line 563
    move-result v13

    .line 564
    mul-int v13, v13, v19

    .line 565
    .line 566
    shl-int/lit8 v14, v13, 0x10

    .line 567
    .line 568
    xor-int/2addr v13, v14

    .line 569
    ushr-int/lit8 v14, v13, 0x7

    .line 570
    .line 571
    invoke-virtual {v0, v14}, LF/E;->d(I)I

    .line 572
    .line 573
    .line 574
    move-result v14

    .line 575
    and-int/lit8 v13, v13, 0x7f

    .line 576
    .line 577
    move-object/from16 v16, v1

    .line 578
    .line 579
    move-object v15, v2

    .line 580
    int-to-long v1, v13

    .line 581
    shr-int/lit8 v13, v14, 0x3

    .line 582
    .line 583
    and-int/lit8 v17, v14, 0x7

    .line 584
    .line 585
    shl-int/lit8 v17, v17, 0x3

    .line 586
    .line 587
    aget-wide v24, v16, v13

    .line 588
    .line 589
    move-wide/from16 v32, v1

    .line 590
    .line 591
    shl-long v1, v20, v17

    .line 592
    .line 593
    not-long v1, v1

    .line 594
    and-long v1, v24, v1

    .line 595
    .line 596
    shl-long v24, v32, v17

    .line 597
    .line 598
    or-long v1, v1, v24

    .line 599
    .line 600
    aput-wide v1, v16, v13

    .line 601
    .line 602
    add-int/lit8 v13, v14, -0x7

    .line 603
    .line 604
    and-int/2addr v13, v9

    .line 605
    and-int/lit8 v17, v9, 0x7

    .line 606
    .line 607
    add-int v13, v13, v17

    .line 608
    .line 609
    shr-int/lit8 v13, v13, 0x3

    .line 610
    .line 611
    aput-wide v1, v16, v13

    .line 612
    .line 613
    aput-wide v11, v7, v14

    .line 614
    .line 615
    aget-object v1, v5, v10

    .line 616
    .line 617
    aput-object v1, v8, v14

    .line 618
    .line 619
    goto :goto_a

    .line 620
    :cond_c
    move-object/from16 v16, v1

    .line 621
    .line 622
    move-object v15, v2

    .line 623
    :goto_a
    add-int/lit8 v10, v10, 0x1

    .line 624
    .line 625
    move-object v2, v15

    .line 626
    move-object/from16 v1, v16

    .line 627
    .line 628
    goto :goto_9

    .line 629
    :cond_d
    :goto_b
    invoke-virtual {v0, v3}, LF/E;->d(I)I

    .line 630
    .line 631
    .line 632
    move-result v1

    .line 633
    :goto_c
    move/from16 v16, v1

    .line 634
    .line 635
    iget v1, v0, LF/q;->e:I

    .line 636
    .line 637
    add-int/lit8 v1, v1, 0x1

    .line 638
    .line 639
    iput v1, v0, LF/q;->e:I

    .line 640
    .line 641
    iget v1, v0, LF/E;->f:I

    .line 642
    .line 643
    iget-object v2, v0, LF/q;->a:[J

    .line 644
    .line 645
    shr-int/lit8 v3, v16, 0x3

    .line 646
    .line 647
    aget-wide v4, v2, v3

    .line 648
    .line 649
    and-int/lit8 v6, v16, 0x7

    .line 650
    .line 651
    shl-int/lit8 v6, v6, 0x3

    .line 652
    .line 653
    shr-long v7, v4, v6

    .line 654
    .line 655
    and-long v7, v7, v20

    .line 656
    .line 657
    cmp-long v7, v7, v26

    .line 658
    .line 659
    if-nez v7, :cond_e

    .line 660
    .line 661
    goto :goto_d

    .line 662
    :cond_e
    move/from16 v18, v23

    .line 663
    .line 664
    :goto_d
    sub-int v1, v1, v18

    .line 665
    .line 666
    iput v1, v0, LF/E;->f:I

    .line 667
    .line 668
    iget v1, v0, LF/q;->d:I

    .line 669
    .line 670
    shl-long v7, v20, v6

    .line 671
    .line 672
    not-long v7, v7

    .line 673
    and-long/2addr v4, v7

    .line 674
    shl-long v6, v30, v6

    .line 675
    .line 676
    or-long/2addr v4, v6

    .line 677
    aput-wide v4, v2, v3

    .line 678
    .line 679
    add-int/lit8 v3, v16, -0x7

    .line 680
    .line 681
    and-int/2addr v3, v1

    .line 682
    and-int/lit8 v1, v1, 0x7

    .line 683
    .line 684
    add-int/2addr v3, v1

    .line 685
    shr-int/lit8 v1, v3, 0x3

    .line 686
    .line 687
    aput-wide v4, v2, v1

    .line 688
    .line 689
    :goto_e
    iget-object v1, v0, LF/q;->b:[J

    .line 690
    .line 691
    aput-wide p1, v1, v16

    .line 692
    .line 693
    iget-object v0, v0, LF/q;->c:[Ljava/lang/Object;

    .line 694
    .line 695
    aput-object p3, v0, v16

    .line 696
    .line 697
    return-void

    .line 698
    :cond_f
    move/from16 v22, v6

    .line 699
    .line 700
    move/from16 v23, v12

    .line 701
    .line 702
    add-int/lit8 v7, v18, 0x8

    .line 703
    .line 704
    add-int/2addr v5, v7

    .line 705
    and-int/2addr v5, v4

    .line 706
    move/from16 v2, v19

    .line 707
    .line 708
    goto/16 :goto_0
.end method
