.class public final LM0/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lpi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Ljava/lang/Long;",
        ">;",
        "Lpi/a;"
    }
.end annotation


# static fields
.field public static final e:LM0/l;


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:[J


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LM0/l;

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    const-wide/16 v4, 0x0

    .line 6
    .line 7
    const-wide/16 v6, 0x0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct/range {v0 .. v7}, LM0/l;-><init>([JJJJ)V

    .line 11
    .line 12
    .line 13
    sput-object v0, LM0/l;->e:LM0/l;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>([JJJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LM0/l;->a:J

    .line 5
    .line 6
    iput-wide p4, p0, LM0/l;->b:J

    .line 7
    .line 8
    iput-wide p6, p0, LM0/l;->c:J

    .line 9
    .line 10
    iput-object p1, p0, LM0/l;->d:[J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d(LM0/l;)LM0/l;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, LM0/l;->e:LM0/l;

    .line 6
    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    if-ne v0, v2, :cond_1

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_1
    iget-wide v2, v1, LM0/l;->c:J

    .line 14
    .line 15
    iget-wide v10, v0, LM0/l;->c:J

    .line 16
    .line 17
    cmp-long v2, v2, v10

    .line 18
    .line 19
    iget-object v3, v1, LM0/l;->d:[J

    .line 20
    .line 21
    iget-wide v4, v1, LM0/l;->b:J

    .line 22
    .line 23
    iget-wide v6, v1, LM0/l;->a:J

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    iget-object v2, v0, LM0/l;->d:[J

    .line 28
    .line 29
    if-ne v3, v2, :cond_2

    .line 30
    .line 31
    new-instance v1, LM0/l;

    .line 32
    .line 33
    iget-wide v8, v0, LM0/l;->a:J

    .line 34
    .line 35
    not-long v6, v6

    .line 36
    and-long/2addr v6, v8

    .line 37
    iget-wide v8, v0, LM0/l;->b:J

    .line 38
    .line 39
    not-long v3, v4

    .line 40
    and-long/2addr v8, v3

    .line 41
    move-object v4, v1

    .line 42
    move-object v5, v2

    .line 43
    invoke-direct/range {v4 .. v11}, LM0/l;-><init>([JJJJ)V

    .line 44
    .line 45
    .line 46
    return-object v4

    .line 47
    :cond_2
    if-eqz v3, :cond_3

    .line 48
    .line 49
    array-length v8, v3

    .line 50
    const/4 v9, 0x0

    .line 51
    :goto_0
    if-ge v9, v8, :cond_3

    .line 52
    .line 53
    aget-wide v10, v3, v9

    .line 54
    .line 55
    invoke-virtual {v0, v10, v11}, LM0/l;->e(J)LM0/l;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    add-int/lit8 v9, v9, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    const-wide/16 v8, 0x0

    .line 63
    .line 64
    cmp-long v3, v4, v8

    .line 65
    .line 66
    const-wide/16 v10, 0x1

    .line 67
    .line 68
    const/16 v12, 0x40

    .line 69
    .line 70
    iget-wide v13, v1, LM0/l;->c:J

    .line 71
    .line 72
    if-eqz v3, :cond_5

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    :goto_1
    if-ge v1, v12, :cond_5

    .line 76
    .line 77
    shl-long v15, v10, v1

    .line 78
    .line 79
    and-long/2addr v15, v4

    .line 80
    cmp-long v3, v15, v8

    .line 81
    .line 82
    if-eqz v3, :cond_4

    .line 83
    .line 84
    int-to-long v2, v1

    .line 85
    add-long/2addr v2, v13

    .line 86
    invoke-virtual {v0, v2, v3}, LM0/l;->e(J)LM0/l;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_5
    cmp-long v1, v6, v8

    .line 94
    .line 95
    if-eqz v1, :cond_7

    .line 96
    .line 97
    const/4 v2, 0x0

    .line 98
    :goto_2
    if-ge v2, v12, :cond_7

    .line 99
    .line 100
    shl-long v3, v10, v2

    .line 101
    .line 102
    and-long/2addr v3, v6

    .line 103
    cmp-long v1, v3, v8

    .line 104
    .line 105
    if-eqz v1, :cond_6

    .line 106
    .line 107
    int-to-long v3, v2

    .line 108
    add-long/2addr v3, v13

    .line 109
    int-to-long v8, v12

    .line 110
    add-long/2addr v3, v8

    .line 111
    invoke-virtual {v0, v3, v4}, LM0/l;->e(J)LM0/l;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 116
    .line 117
    const-wide/16 v8, 0x0

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_7
    return-object v0
.end method

.method public final e(J)LM0/l;
    .locals 13

    .line 1
    iget-wide v0, p0, LM0/l;->c:J

    .line 2
    .line 3
    sub-long v0, p1, v0

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    int-to-long v3, v2

    .line 7
    invoke-static {v0, v1, v3, v4}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 8
    .line 9
    .line 10
    move-result v5

    .line 11
    const-wide/16 v6, 0x0

    .line 12
    .line 13
    const-wide/16 v8, 0x1

    .line 14
    .line 15
    const/16 v10, 0x40

    .line 16
    .line 17
    if-ltz v5, :cond_0

    .line 18
    .line 19
    int-to-long v11, v10

    .line 20
    invoke-static {v0, v1, v11, v12}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-gez v5, :cond_0

    .line 25
    .line 26
    long-to-int p1, v0

    .line 27
    shl-long p1, v8, p1

    .line 28
    .line 29
    iget-wide v0, p0, LM0/l;->b:J

    .line 30
    .line 31
    and-long v2, v0, p1

    .line 32
    .line 33
    cmp-long v2, v2, v6

    .line 34
    .line 35
    if-eqz v2, :cond_5

    .line 36
    .line 37
    new-instance v3, LM0/l;

    .line 38
    .line 39
    not-long p1, p1

    .line 40
    and-long v7, v0, p1

    .line 41
    .line 42
    iget-object v4, p0, LM0/l;->d:[J

    .line 43
    .line 44
    iget-wide v5, p0, LM0/l;->a:J

    .line 45
    .line 46
    iget-wide v9, p0, LM0/l;->c:J

    .line 47
    .line 48
    invoke-direct/range {v3 .. v10}, LM0/l;-><init>([JJJJ)V

    .line 49
    .line 50
    .line 51
    return-object v3

    .line 52
    :cond_0
    int-to-long v11, v10

    .line 53
    invoke-static {v0, v1, v11, v12}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-ltz v5, :cond_1

    .line 58
    .line 59
    const/16 v5, 0x80

    .line 60
    .line 61
    int-to-long v11, v5

    .line 62
    invoke-static {v0, v1, v11, v12}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-gez v5, :cond_1

    .line 67
    .line 68
    long-to-int p1, v0

    .line 69
    sub-int/2addr p1, v10

    .line 70
    shl-long p1, v8, p1

    .line 71
    .line 72
    iget-wide v0, p0, LM0/l;->a:J

    .line 73
    .line 74
    and-long v2, v0, p1

    .line 75
    .line 76
    cmp-long v2, v2, v6

    .line 77
    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    new-instance v3, LM0/l;

    .line 81
    .line 82
    not-long p1, p1

    .line 83
    and-long v5, v0, p1

    .line 84
    .line 85
    iget-object v4, p0, LM0/l;->d:[J

    .line 86
    .line 87
    iget-wide v7, p0, LM0/l;->b:J

    .line 88
    .line 89
    iget-wide v9, p0, LM0/l;->c:J

    .line 90
    .line 91
    invoke-direct/range {v3 .. v10}, LM0/l;-><init>([JJJJ)V

    .line 92
    .line 93
    .line 94
    return-object v3

    .line 95
    :cond_1
    invoke-static {v0, v1, v3, v4}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-gez v0, :cond_5

    .line 100
    .line 101
    iget-object v0, p0, LM0/l;->d:[J

    .line 102
    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-static {v0, p1, p2}, LGj/r;->d([JJ)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-ltz p1, :cond_5

    .line 110
    .line 111
    new-instance v3, LM0/l;

    .line 112
    .line 113
    array-length p2, v0

    .line 114
    add-int/lit8 v1, p2, -0x1

    .line 115
    .line 116
    if-nez v1, :cond_2

    .line 117
    .line 118
    const/4 p1, 0x0

    .line 119
    move-object v4, p1

    .line 120
    goto :goto_0

    .line 121
    :cond_2
    new-array v4, v1, [J

    .line 122
    .line 123
    if-lez p1, :cond_3

    .line 124
    .line 125
    invoke-static {v0, v4, v2, v2, p1}, Lla/f0;->j([J[JIII)V

    .line 126
    .line 127
    .line 128
    :cond_3
    if-ge p1, v1, :cond_4

    .line 129
    .line 130
    add-int/lit8 v1, p1, 0x1

    .line 131
    .line 132
    invoke-static {v0, v4, p1, v1, p2}, Lla/f0;->j([J[JIII)V

    .line 133
    .line 134
    .line 135
    :cond_4
    :goto_0
    iget-wide v7, p0, LM0/l;->b:J

    .line 136
    .line 137
    iget-wide v9, p0, LM0/l;->c:J

    .line 138
    .line 139
    iget-wide v5, p0, LM0/l;->a:J

    .line 140
    .line 141
    invoke-direct/range {v3 .. v10}, LM0/l;-><init>([JJJJ)V

    .line 142
    .line 143
    .line 144
    return-object v3

    .line 145
    :cond_5
    return-object p0
.end method

.method public final f(J)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-wide v3, v0, LM0/l;->c:J

    .line 6
    .line 7
    sub-long v3, v1, v3

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    int-to-long v6, v5

    .line 11
    invoke-static {v3, v4, v6, v7}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 12
    .line 13
    .line 14
    move-result v8

    .line 15
    const-wide/16 v11, 0x1

    .line 16
    .line 17
    const/4 v13, 0x1

    .line 18
    const/16 v14, 0x40

    .line 19
    .line 20
    const-wide/16 v15, 0x0

    .line 21
    .line 22
    if-ltz v8, :cond_1

    .line 23
    .line 24
    int-to-long v9, v14

    .line 25
    invoke-static {v3, v4, v9, v10}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 26
    .line 27
    .line 28
    move-result v8

    .line 29
    if-gez v8, :cond_1

    .line 30
    .line 31
    long-to-int v1, v3

    .line 32
    shl-long v1, v11, v1

    .line 33
    .line 34
    iget-wide v3, v0, LM0/l;->b:J

    .line 35
    .line 36
    and-long v0, v1, v3

    .line 37
    .line 38
    cmp-long v0, v0, v15

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    return v13

    .line 43
    :cond_0
    return v5

    .line 44
    :cond_1
    int-to-long v8, v14

    .line 45
    invoke-static {v3, v4, v8, v9}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-ltz v8, :cond_3

    .line 50
    .line 51
    const/16 v8, 0x80

    .line 52
    .line 53
    int-to-long v8, v8

    .line 54
    invoke-static {v3, v4, v8, v9}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-gez v8, :cond_3

    .line 59
    .line 60
    long-to-int v1, v3

    .line 61
    sub-int/2addr v1, v14

    .line 62
    shl-long v1, v11, v1

    .line 63
    .line 64
    iget-wide v3, v0, LM0/l;->a:J

    .line 65
    .line 66
    and-long v0, v1, v3

    .line 67
    .line 68
    cmp-long v0, v0, v15

    .line 69
    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    return v13

    .line 73
    :cond_2
    return v5

    .line 74
    :cond_3
    invoke-static {v3, v4, v6, v7}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-lez v3, :cond_4

    .line 79
    .line 80
    return v5

    .line 81
    :cond_4
    iget-object v0, v0, LM0/l;->d:[J

    .line 82
    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    invoke-static {v0, v1, v2}, LGj/r;->d([JJ)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-ltz v0, :cond_5

    .line 90
    .line 91
    return v13

    .line 92
    :cond_5
    return v5
.end method

.method public final g(LM0/l;)LM0/l;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, LM0/l;->e:LM0/l;

    .line 6
    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    if-ne v0, v2, :cond_1

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_1
    iget-wide v2, v1, LM0/l;->c:J

    .line 14
    .line 15
    iget-wide v10, v0, LM0/l;->c:J

    .line 16
    .line 17
    cmp-long v2, v2, v10

    .line 18
    .line 19
    iget-wide v3, v0, LM0/l;->b:J

    .line 20
    .line 21
    iget-wide v5, v0, LM0/l;->a:J

    .line 22
    .line 23
    iget-object v7, v1, LM0/l;->d:[J

    .line 24
    .line 25
    iget-wide v8, v1, LM0/l;->b:J

    .line 26
    .line 27
    iget-wide v12, v1, LM0/l;->a:J

    .line 28
    .line 29
    move-wide v14, v5

    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    iget-object v5, v0, LM0/l;->d:[J

    .line 33
    .line 34
    move-wide v2, v3

    .line 35
    if-ne v7, v5, :cond_3

    .line 36
    .line 37
    new-instance v4, LM0/l;

    .line 38
    .line 39
    or-long v6, v14, v12

    .line 40
    .line 41
    or-long/2addr v8, v2

    .line 42
    invoke-direct/range {v4 .. v11}, LM0/l;-><init>([JJJJ)V

    .line 43
    .line 44
    .line 45
    return-object v4

    .line 46
    :cond_2
    move-wide v2, v3

    .line 47
    :cond_3
    const-wide/16 v4, 0x1

    .line 48
    .line 49
    const/16 v6, 0x40

    .line 50
    .line 51
    const/4 v10, 0x0

    .line 52
    const-wide/16 v16, 0x0

    .line 53
    .line 54
    iget-object v11, v0, LM0/l;->d:[J

    .line 55
    .line 56
    if-nez v11, :cond_9

    .line 57
    .line 58
    if-eqz v11, :cond_4

    .line 59
    .line 60
    array-length v7, v11

    .line 61
    move v8, v10

    .line 62
    :goto_0
    if-ge v8, v7, :cond_4

    .line 63
    .line 64
    aget-wide v12, v11, v8

    .line 65
    .line 66
    invoke-virtual {v1, v12, v13}, LM0/l;->q(J)LM0/l;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    add-int/lit8 v8, v8, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    cmp-long v7, v2, v16

    .line 74
    .line 75
    iget-wide v8, v0, LM0/l;->c:J

    .line 76
    .line 77
    if-eqz v7, :cond_6

    .line 78
    .line 79
    move v0, v10

    .line 80
    :goto_1
    if-ge v0, v6, :cond_6

    .line 81
    .line 82
    shl-long v11, v4, v0

    .line 83
    .line 84
    and-long/2addr v11, v2

    .line 85
    cmp-long v7, v11, v16

    .line 86
    .line 87
    if-eqz v7, :cond_5

    .line 88
    .line 89
    int-to-long v11, v0

    .line 90
    add-long/2addr v11, v8

    .line 91
    invoke-virtual {v1, v11, v12}, LM0/l;->q(J)LM0/l;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_6
    cmp-long v0, v14, v16

    .line 99
    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    :goto_2
    if-ge v10, v6, :cond_8

    .line 103
    .line 104
    shl-long v2, v4, v10

    .line 105
    .line 106
    and-long/2addr v2, v14

    .line 107
    cmp-long v0, v2, v16

    .line 108
    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    int-to-long v2, v10

    .line 112
    add-long/2addr v2, v8

    .line 113
    int-to-long v11, v6

    .line 114
    add-long/2addr v2, v11

    .line 115
    invoke-virtual {v1, v2, v3}, LM0/l;->q(J)LM0/l;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    move-object v1, v0

    .line 120
    :cond_7
    add-int/lit8 v10, v10, 0x1

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_8
    return-object v1

    .line 124
    :cond_9
    if-eqz v7, :cond_a

    .line 125
    .line 126
    array-length v2, v7

    .line 127
    move v3, v10

    .line 128
    :goto_3
    if-ge v3, v2, :cond_a

    .line 129
    .line 130
    aget-wide v14, v7, v3

    .line 131
    .line 132
    invoke-virtual {v0, v14, v15}, LM0/l;->q(J)LM0/l;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    add-int/lit8 v3, v3, 0x1

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_a
    cmp-long v2, v8, v16

    .line 140
    .line 141
    iget-wide v14, v1, LM0/l;->c:J

    .line 142
    .line 143
    if-eqz v2, :cond_c

    .line 144
    .line 145
    move v1, v10

    .line 146
    :goto_4
    if-ge v1, v6, :cond_c

    .line 147
    .line 148
    shl-long v2, v4, v1

    .line 149
    .line 150
    and-long/2addr v2, v8

    .line 151
    cmp-long v2, v2, v16

    .line 152
    .line 153
    if-eqz v2, :cond_b

    .line 154
    .line 155
    int-to-long v2, v1

    .line 156
    add-long/2addr v2, v14

    .line 157
    invoke-virtual {v0, v2, v3}, LM0/l;->q(J)LM0/l;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    :cond_b
    add-int/lit8 v1, v1, 0x1

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_c
    cmp-long v1, v12, v16

    .line 165
    .line 166
    if-eqz v1, :cond_e

    .line 167
    .line 168
    :goto_5
    if-ge v10, v6, :cond_e

    .line 169
    .line 170
    shl-long v1, v4, v10

    .line 171
    .line 172
    and-long/2addr v1, v12

    .line 173
    cmp-long v1, v1, v16

    .line 174
    .line 175
    if-eqz v1, :cond_d

    .line 176
    .line 177
    int-to-long v1, v10

    .line 178
    add-long/2addr v1, v14

    .line 179
    int-to-long v7, v6

    .line 180
    add-long/2addr v1, v7

    .line 181
    invoke-virtual {v0, v1, v2}, LM0/l;->q(J)LM0/l;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :cond_d
    add-int/lit8 v10, v10, 0x1

    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_e
    return-object v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LM0/l$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LM0/l$a;-><init>(LM0/l;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/q;->l(Loi/p;)LFj/j;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final q(J)LM0/l;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    iget-wide v4, v0, LM0/l;->c:J

    .line 7
    .line 8
    sub-long v6, v1, v4

    .line 9
    .line 10
    const/4 v8, 0x0

    .line 11
    int-to-long v9, v8

    .line 12
    invoke-static {v6, v7, v9, v10}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 13
    .line 14
    .line 15
    move-result v11

    .line 16
    iget-wide v12, v0, LM0/l;->b:J

    .line 17
    .line 18
    const-wide/16 v16, 0x1

    .line 19
    .line 20
    const/16 v14, 0x40

    .line 21
    .line 22
    const-wide/16 v18, 0x0

    .line 23
    .line 24
    if-ltz v11, :cond_0

    .line 25
    .line 26
    move v11, v8

    .line 27
    move-wide/from16 v20, v9

    .line 28
    .line 29
    int-to-long v8, v14

    .line 30
    invoke-static {v6, v7, v8, v9}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    if-gez v8, :cond_1

    .line 35
    .line 36
    long-to-int v1, v6

    .line 37
    shl-long v1, v16, v1

    .line 38
    .line 39
    and-long v3, v12, v1

    .line 40
    .line 41
    cmp-long v3, v3, v18

    .line 42
    .line 43
    if-nez v3, :cond_10

    .line 44
    .line 45
    new-instance v4, LM0/l;

    .line 46
    .line 47
    or-long v8, v12, v1

    .line 48
    .line 49
    iget-object v5, v0, LM0/l;->d:[J

    .line 50
    .line 51
    iget-wide v6, v0, LM0/l;->a:J

    .line 52
    .line 53
    iget-wide v10, v0, LM0/l;->c:J

    .line 54
    .line 55
    invoke-direct/range {v4 .. v11}, LM0/l;-><init>([JJJJ)V

    .line 56
    .line 57
    .line 58
    return-object v4

    .line 59
    :cond_0
    move v11, v8

    .line 60
    move-wide/from16 v20, v9

    .line 61
    .line 62
    :cond_1
    int-to-long v8, v14

    .line 63
    invoke-static {v6, v7, v8, v9}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    move v15, v11

    .line 68
    move-wide/from16 v22, v12

    .line 69
    .line 70
    iget-wide v11, v0, LM0/l;->a:J

    .line 71
    .line 72
    const/16 v13, 0x80

    .line 73
    .line 74
    if-ltz v10, :cond_2

    .line 75
    .line 76
    move v10, v14

    .line 77
    move/from16 v24, v15

    .line 78
    .line 79
    int-to-long v14, v13

    .line 80
    invoke-static {v6, v7, v14, v15}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 81
    .line 82
    .line 83
    move-result v14

    .line 84
    if-gez v14, :cond_3

    .line 85
    .line 86
    long-to-int v1, v6

    .line 87
    sub-int/2addr v1, v10

    .line 88
    shl-long v1, v16, v1

    .line 89
    .line 90
    and-long v3, v11, v1

    .line 91
    .line 92
    cmp-long v3, v3, v18

    .line 93
    .line 94
    if-nez v3, :cond_10

    .line 95
    .line 96
    new-instance v13, LM0/l;

    .line 97
    .line 98
    or-long v15, v11, v1

    .line 99
    .line 100
    iget-object v14, v0, LM0/l;->d:[J

    .line 101
    .line 102
    iget-wide v1, v0, LM0/l;->b:J

    .line 103
    .line 104
    iget-wide v3, v0, LM0/l;->c:J

    .line 105
    .line 106
    move-wide/from16 v17, v1

    .line 107
    .line 108
    move-wide/from16 v19, v3

    .line 109
    .line 110
    invoke-direct/range {v13 .. v20}, LM0/l;-><init>([JJJJ)V

    .line 111
    .line 112
    .line 113
    return-object v13

    .line 114
    :cond_2
    move v10, v14

    .line 115
    move/from16 v24, v15

    .line 116
    .line 117
    :cond_3
    int-to-long v13, v13

    .line 118
    invoke-static {v6, v7, v13, v14}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    iget-object v7, v0, LM0/l;->d:[J

    .line 123
    .line 124
    if-ltz v6, :cond_e

    .line 125
    .line 126
    invoke-virtual/range {p0 .. p2}, LM0/l;->f(J)Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    if-nez v6, :cond_10

    .line 131
    .line 132
    move-wide/from16 v25, v11

    .line 133
    .line 134
    int-to-long v10, v3

    .line 135
    add-long v27, v1, v10

    .line 136
    .line 137
    div-long v27, v27, v8

    .line 138
    .line 139
    move v12, v3

    .line 140
    move-wide/from16 v29, v4

    .line 141
    .line 142
    mul-long v3, v27, v8

    .line 143
    .line 144
    move v5, v12

    .line 145
    move-wide/from16 v27, v13

    .line 146
    .line 147
    move-wide/from16 v12, v20

    .line 148
    .line 149
    invoke-static {v3, v4, v12, v13}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-gez v0, :cond_4

    .line 154
    .line 155
    const-wide v3, 0x7fffffffffffffffL

    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    sub-long v3, v3, v27

    .line 161
    .line 162
    add-long/2addr v3, v10

    .line 163
    :cond_4
    move-wide/from16 v12, v22

    .line 164
    .line 165
    move-wide/from16 v27, v25

    .line 166
    .line 167
    move-wide/from16 v10, v29

    .line 168
    .line 169
    const/4 v14, 0x0

    .line 170
    :goto_0
    invoke-static {v10, v11, v3, v4}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 171
    .line 172
    .line 173
    move-result v15

    .line 174
    if-gez v15, :cond_9

    .line 175
    .line 176
    cmp-long v15, v12, v18

    .line 177
    .line 178
    if-eqz v15, :cond_7

    .line 179
    .line 180
    if-nez v14, :cond_5

    .line 181
    .line 182
    new-instance v14, LM0/k;

    .line 183
    .line 184
    invoke-direct {v14, v7}, LM0/k;-><init>([J)V

    .line 185
    .line 186
    .line 187
    :cond_5
    move/from16 v15, v24

    .line 188
    .line 189
    :goto_1
    const/16 v6, 0x40

    .line 190
    .line 191
    if-ge v15, v6, :cond_7

    .line 192
    .line 193
    shl-long v20, v16, v15

    .line 194
    .line 195
    and-long v20, v12, v20

    .line 196
    .line 197
    cmp-long v20, v20, v18

    .line 198
    .line 199
    if-eqz v20, :cond_6

    .line 200
    .line 201
    move/from16 v20, v5

    .line 202
    .line 203
    int-to-long v5, v15

    .line 204
    add-long/2addr v5, v10

    .line 205
    iget-object v0, v14, LM0/k;->a:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, LF/D;

    .line 208
    .line 209
    invoke-virtual {v0, v5, v6}, LF/D;->a(J)V

    .line 210
    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_6
    move/from16 v20, v5

    .line 214
    .line 215
    :goto_2
    add-int/lit8 v15, v15, 0x1

    .line 216
    .line 217
    move/from16 v5, v20

    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_7
    move/from16 v20, v5

    .line 221
    .line 222
    cmp-long v0, v27, v18

    .line 223
    .line 224
    if-nez v0, :cond_8

    .line 225
    .line 226
    move-wide/from16 v31, v3

    .line 227
    .line 228
    move-wide/from16 v29, v18

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    add-long/2addr v10, v8

    .line 232
    move/from16 v5, v20

    .line 233
    .line 234
    move-wide/from16 v12, v27

    .line 235
    .line 236
    move-wide/from16 v27, v18

    .line 237
    .line 238
    goto :goto_0

    .line 239
    :cond_9
    move/from16 v20, v5

    .line 240
    .line 241
    move-wide/from16 v31, v10

    .line 242
    .line 243
    move-wide/from16 v29, v12

    .line 244
    .line 245
    :goto_3
    new-instance v25, LM0/l;

    .line 246
    .line 247
    if-eqz v14, :cond_d

    .line 248
    .line 249
    iget-object v0, v14, LM0/k;->a:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v0, LF/D;

    .line 252
    .line 253
    iget v3, v0, LF/p;->b:I

    .line 254
    .line 255
    if-nez v3, :cond_a

    .line 256
    .line 257
    const/4 v0, 0x0

    .line 258
    goto :goto_5

    .line 259
    :cond_a
    new-array v4, v3, [J

    .line 260
    .line 261
    iget-object v0, v0, LF/p;->a:[J

    .line 262
    .line 263
    move/from16 v8, v24

    .line 264
    .line 265
    :goto_4
    if-ge v8, v3, :cond_b

    .line 266
    .line 267
    aget-wide v5, v0, v8

    .line 268
    .line 269
    aput-wide v5, v4, v8

    .line 270
    .line 271
    add-int/lit8 v8, v8, 0x1

    .line 272
    .line 273
    goto :goto_4

    .line 274
    :cond_b
    move-object v0, v4

    .line 275
    :goto_5
    if-nez v0, :cond_c

    .line 276
    .line 277
    goto :goto_6

    .line 278
    :cond_c
    move-object/from16 v26, v0

    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_d
    :goto_6
    move-object/from16 v26, v7

    .line 282
    .line 283
    :goto_7
    invoke-direct/range {v25 .. v32}, LM0/l;-><init>([JJJJ)V

    .line 284
    .line 285
    .line 286
    move-object/from16 v0, v25

    .line 287
    .line 288
    invoke-virtual {v0, v1, v2}, LM0/l;->q(J)LM0/l;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    return-object v0

    .line 293
    :cond_e
    move/from16 v20, v3

    .line 294
    .line 295
    if-nez v7, :cond_f

    .line 296
    .line 297
    new-instance v1, LM0/l;

    .line 298
    .line 299
    move-wide/from16 v3, p1

    .line 300
    .line 301
    move/from16 v5, v20

    .line 302
    .line 303
    new-array v2, v5, [J

    .line 304
    .line 305
    aput-wide v3, v2, v24

    .line 306
    .line 307
    iget-wide v3, v0, LM0/l;->a:J

    .line 308
    .line 309
    iget-wide v5, v0, LM0/l;->b:J

    .line 310
    .line 311
    iget-wide v7, v0, LM0/l;->c:J

    .line 312
    .line 313
    invoke-direct/range {v1 .. v8}, LM0/l;-><init>([JJJJ)V

    .line 314
    .line 315
    .line 316
    return-object v1

    .line 317
    :cond_f
    move-wide v3, v1

    .line 318
    move/from16 v5, v20

    .line 319
    .line 320
    invoke-static {v7, v3, v4}, LGj/r;->d([JJ)I

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    if-gez v1, :cond_10

    .line 325
    .line 326
    add-int/2addr v1, v5

    .line 327
    neg-int v1, v1

    .line 328
    array-length v2, v7

    .line 329
    add-int/lit8 v6, v2, 0x1

    .line 330
    .line 331
    new-array v9, v6, [J

    .line 332
    .line 333
    move/from16 v15, v24

    .line 334
    .line 335
    invoke-static {v7, v9, v15, v15, v1}, Lla/f0;->j([J[JIII)V

    .line 336
    .line 337
    .line 338
    add-int/2addr v5, v1

    .line 339
    invoke-static {v7, v9, v5, v1, v2}, Lla/f0;->j([J[JIII)V

    .line 340
    .line 341
    .line 342
    aput-wide v3, v9, v1

    .line 343
    .line 344
    new-instance v8, LM0/l;

    .line 345
    .line 346
    iget-wide v14, v0, LM0/l;->c:J

    .line 347
    .line 348
    iget-wide v10, v0, LM0/l;->a:J

    .line 349
    .line 350
    iget-wide v12, v0, LM0/l;->b:J

    .line 351
    .line 352
    invoke-direct/range {v8 .. v15}, LM0/l;-><init>([JJJJ)V

    .line 353
    .line 354
    .line 355
    return-object v8

    .line 356
    :cond_10
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " ["

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v2, 0xa

    .line 21
    .line 22
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v2, ""

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 65
    .line 66
    .line 67
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    const/4 v4, 0x0

    .line 72
    move v5, v4

    .line 73
    :goto_1
    if-ge v4, v3, :cond_5

    .line 74
    .line 75
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    const/4 v7, 0x1

    .line 80
    add-int/2addr v5, v7

    .line 81
    if-le v5, v7, :cond_1

    .line 82
    .line 83
    const-string v8, ", "

    .line 84
    .line 85
    invoke-virtual {p0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 86
    .line 87
    .line 88
    :cond_1
    if-nez v6, :cond_2

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    instance-of v7, v6, Ljava/lang/CharSequence;

    .line 92
    .line 93
    :goto_2
    if-eqz v7, :cond_3

    .line 94
    .line 95
    check-cast v6, Ljava/lang/CharSequence;

    .line 96
    .line 97
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_3
    instance-of v7, v6, Ljava/lang/Character;

    .line 102
    .line 103
    if-eqz v7, :cond_4

    .line 104
    .line 105
    check-cast v6, Ljava/lang/Character;

    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/lang/Character;->charValue()C

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_4
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 120
    .line 121
    .line 122
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_5
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const/16 p0, 0x5d

    .line 136
    .line 137
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0
.end method
