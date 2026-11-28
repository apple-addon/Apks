.class public final Lt4/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/F;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:J

.field public final b:[Lt4/g$b;

.field public final c:I


# direct methods
.method public constructor <init>(J[Lt4/g$b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lt4/g$a;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lt4/g$a;->b:[Lt4/g$b;

    .line 7
    .line 8
    iput p4, p0, Lt4/g$a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getDurationUs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lt4/g$a;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getSeekPoints(J)LZ3/F$a;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-object v3, v0, Lt4/g$a;->b:[Lt4/g$b;

    .line 6
    .line 7
    array-length v4, v3

    .line 8
    sget-object v5, LZ3/G;->c:LZ3/G;

    .line 9
    .line 10
    if-nez v4, :cond_0

    .line 11
    .line 12
    new-instance v0, LZ3/F$a;

    .line 13
    .line 14
    invoke-direct {v0, v5, v5}, LZ3/F$a;-><init>(LZ3/G;LZ3/G;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    const/4 v4, -0x1

    .line 19
    iget v0, v0, Lt4/g$a;->c:I

    .line 20
    .line 21
    const-wide/16 v8, -0x1

    .line 22
    .line 23
    if-eq v0, v4, :cond_5

    .line 24
    .line 25
    aget-object v10, v3, v0

    .line 26
    .line 27
    iget-object v10, v10, Lt4/g$b;->b:Lt4/o;

    .line 28
    .line 29
    invoke-virtual {v10, v1, v2}, Lt4/o;->a(J)I

    .line 30
    .line 31
    .line 32
    move-result v11

    .line 33
    if-ne v11, v4, :cond_1

    .line 34
    .line 35
    invoke-virtual {v10, v1, v2}, Lt4/o;->b(J)I

    .line 36
    .line 37
    .line 38
    move-result v11

    .line 39
    :cond_1
    if-ne v11, v4, :cond_2

    .line 40
    .line 41
    new-instance v0, LZ3/F$a;

    .line 42
    .line 43
    invoke-direct {v0, v5, v5}, LZ3/F$a;-><init>(LZ3/G;LZ3/G;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_2
    iget-object v5, v10, Lt4/o;->f:[J

    .line 48
    .line 49
    aget-wide v12, v5, v11

    .line 50
    .line 51
    iget-object v14, v10, Lt4/o;->c:[J

    .line 52
    .line 53
    aget-wide v15, v14, v11

    .line 54
    .line 55
    cmp-long v17, v12, v1

    .line 56
    .line 57
    if-gez v17, :cond_3

    .line 58
    .line 59
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    iget v6, v10, Lt4/o;->b:I

    .line 65
    .line 66
    add-int/lit8 v6, v6, -0x1

    .line 67
    .line 68
    if-ge v11, v6, :cond_4

    .line 69
    .line 70
    invoke-virtual {v10, v1, v2}, Lt4/o;->b(J)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eq v1, v4, :cond_4

    .line 75
    .line 76
    if-eq v1, v11, :cond_4

    .line 77
    .line 78
    aget-wide v5, v5, v1

    .line 79
    .line 80
    aget-wide v8, v14, v1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    :cond_4
    move-wide/from16 v5, v17

    .line 89
    .line 90
    :goto_0
    move-wide v1, v12

    .line 91
    goto :goto_1

    .line 92
    :cond_5
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    const-wide v15, 0x7fffffffffffffffL

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    move-wide/from16 v5, v17

    .line 103
    .line 104
    :goto_1
    const/4 v7, 0x0

    .line 105
    move-wide v10, v15

    .line 106
    :goto_2
    array-length v12, v3

    .line 107
    if-ge v7, v12, :cond_c

    .line 108
    .line 109
    if-eq v7, v0, :cond_b

    .line 110
    .line 111
    aget-object v12, v3, v7

    .line 112
    .line 113
    iget-object v12, v12, Lt4/g$b;->b:Lt4/o;

    .line 114
    .line 115
    invoke-virtual {v12, v1, v2}, Lt4/o;->a(J)I

    .line 116
    .line 117
    .line 118
    move-result v13

    .line 119
    if-ne v13, v4, :cond_6

    .line 120
    .line 121
    invoke-virtual {v12, v1, v2}, Lt4/o;->b(J)I

    .line 122
    .line 123
    .line 124
    move-result v13

    .line 125
    :cond_6
    iget-object v14, v12, Lt4/o;->c:[J

    .line 126
    .line 127
    if-ne v13, v4, :cond_7

    .line 128
    .line 129
    move-wide/from16 p0, v5

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_7
    move-wide/from16 p0, v5

    .line 133
    .line 134
    aget-wide v4, v14, v13

    .line 135
    .line 136
    invoke-static {v4, v5, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 137
    .line 138
    .line 139
    move-result-wide v10

    .line 140
    :goto_3
    cmp-long v4, p0, v17

    .line 141
    .line 142
    if-eqz v4, :cond_a

    .line 143
    .line 144
    move-wide/from16 v5, p0

    .line 145
    .line 146
    invoke-virtual {v12, v5, v6}, Lt4/o;->a(J)I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    const/4 v15, -0x1

    .line 151
    if-ne v4, v15, :cond_8

    .line 152
    .line 153
    invoke-virtual {v12, v5, v6}, Lt4/o;->b(J)I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    :cond_8
    if-ne v4, v15, :cond_9

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_9
    aget-wide v12, v14, v4

    .line 161
    .line 162
    invoke-static {v12, v13, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 163
    .line 164
    .line 165
    move-result-wide v8

    .line 166
    goto :goto_4

    .line 167
    :cond_a
    const/4 v15, -0x1

    .line 168
    move-wide/from16 v5, p0

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_b
    move v15, v4

    .line 172
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 173
    .line 174
    move v4, v15

    .line 175
    goto :goto_2

    .line 176
    :cond_c
    new-instance v0, LZ3/G;

    .line 177
    .line 178
    invoke-direct {v0, v1, v2, v10, v11}, LZ3/G;-><init>(JJ)V

    .line 179
    .line 180
    .line 181
    cmp-long v1, v5, v17

    .line 182
    .line 183
    if-nez v1, :cond_d

    .line 184
    .line 185
    new-instance v1, LZ3/F$a;

    .line 186
    .line 187
    invoke-direct {v1, v0, v0}, LZ3/F$a;-><init>(LZ3/G;LZ3/G;)V

    .line 188
    .line 189
    .line 190
    return-object v1

    .line 191
    :cond_d
    new-instance v1, LZ3/G;

    .line 192
    .line 193
    invoke-direct {v1, v5, v6, v8, v9}, LZ3/G;-><init>(JJ)V

    .line 194
    .line 195
    .line 196
    new-instance v2, LZ3/F$a;

    .line 197
    .line 198
    invoke-direct {v2, v0, v1}, LZ3/F$a;-><init>(LZ3/G;LZ3/G;)V

    .line 199
    .line 200
    .line 201
    return-object v2
.end method

.method public final isSeekable()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
