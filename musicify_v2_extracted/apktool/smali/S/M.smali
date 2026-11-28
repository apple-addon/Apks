.class public final LS/M;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS/M$a;,
        LS/M$b;
    }
.end annotation


# instance fields
.field public final a:LS/W;

.field public final b:J

.field public final c:I

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>(LS/W;JIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/M;->a:LS/W;

    .line 5
    .line 6
    iput-wide p2, p0, LS/M;->b:J

    .line 7
    .line 8
    iput p4, p0, LS/M;->c:I

    .line 9
    .line 10
    iput p5, p0, LS/M;->d:I

    .line 11
    .line 12
    iput p6, p0, LS/M;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(LS/M$b;ZIIII)LS/M$a;
    .locals 4

    .line 1
    iget-boolean p1, p1, LS/M$b;->b:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_4

    .line 7
    :cond_0
    iget-object p0, p0, LS/M;->a:LS/W;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object p1, LS/W$a;->a:[I

    .line 13
    .line 14
    iget-object v1, p0, LS/W;->a:LS/T$a;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    aget p1, p1, v1

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    if-eq p1, v1, :cond_5

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    if-eq p1, v2, :cond_5

    .line 27
    .line 28
    const/4 v2, 0x3

    .line 29
    if-eq p1, v2, :cond_2

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    if-ne p1, v2, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance p0, Lai/n;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_2
    :goto_0
    if-eqz p2, :cond_3

    .line 42
    .line 43
    iget-object p1, p0, LS/W;->b:Lm1/Z;

    .line 44
    .line 45
    iget-object p2, p0, LS/W;->f:LF/h;

    .line 46
    .line 47
    iget-object p0, p0, LS/W;->c:Lm1/y0;

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/4 p1, -0x1

    .line 51
    if-lt p3, p1, :cond_4

    .line 52
    .line 53
    if-ltz p4, :cond_4

    .line 54
    .line 55
    iget-object p1, p0, LS/W;->d:Lm1/Z;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    move-object p1, v0

    .line 59
    :goto_1
    iget-object p2, p0, LS/W;->g:LF/h;

    .line 60
    .line 61
    iget-object p0, p0, LS/W;->e:Lm1/y0;

    .line 62
    .line 63
    :goto_2
    if-nez p1, :cond_6

    .line 64
    .line 65
    :cond_5
    move-object p4, v0

    .line 66
    goto :goto_3

    .line 67
    :cond_6
    new-instance p4, LS/M$a;

    .line 68
    .line 69
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-wide v2, p2, LF/h;->a:J

    .line 73
    .line 74
    invoke-direct {p4, p1, p0, v2, v3}, LS/M$a;-><init>(Lm1/Z;Lm1/y0;J)V

    .line 75
    .line 76
    .line 77
    :goto_3
    if-nez p4, :cond_7

    .line 78
    .line 79
    :goto_4
    return-object v0

    .line 80
    :cond_7
    if-ltz p3, :cond_8

    .line 81
    .line 82
    if-eqz p6, :cond_9

    .line 83
    .line 84
    const/16 p0, 0x20

    .line 85
    .line 86
    iget-wide p1, p4, LS/M$a;->c:J

    .line 87
    .line 88
    shr-long p0, p1, p0

    .line 89
    .line 90
    long-to-int p0, p0

    .line 91
    sub-int/2addr p5, p0

    .line 92
    if-ltz p5, :cond_8

    .line 93
    .line 94
    const p0, 0x7fffffff

    .line 95
    .line 96
    .line 97
    if-ge p6, p0, :cond_8

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/4 v1, 0x0

    .line 101
    :cond_9
    :goto_5
    iput-boolean v1, p4, LS/M$a;->d:Z

    .line 102
    .line 103
    return-object p4
.end method

.method public final b(ZIJLF/h;IIIZZ)LS/M$b;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    move/from16 v3, p6

    .line 8
    .line 9
    move/from16 v4, p8

    .line 10
    .line 11
    add-int v7, p7, v4

    .line 12
    .line 13
    const/4 v11, 0x1

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    new-instance v0, LS/M$b;

    .line 17
    .line 18
    invoke-direct {v0, v11, v11}, LS/M$b;-><init>(ZZ)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    iget-object v5, v0, LS/M;->a:LS/W;

    .line 23
    .line 24
    iget-object v6, v5, LS/W;->a:LS/T$a;

    .line 25
    .line 26
    sget-object v8, LS/T$a;->Visible:LS/T$a;

    .line 27
    .line 28
    const-wide v9, 0xffffffffL

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    iget-wide v12, v2, LF/h;->a:J

    .line 34
    .line 35
    if-ne v6, v8, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget v2, v0, LS/M;->c:I

    .line 39
    .line 40
    if-lt v3, v2, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    and-long v14, p3, v9

    .line 44
    .line 45
    long-to-int v2, v14

    .line 46
    and-long v14, v12, v9

    .line 47
    .line 48
    long-to-int v6, v14

    .line 49
    sub-int/2addr v2, v6

    .line 50
    if-gez v2, :cond_3

    .line 51
    .line 52
    :goto_0
    new-instance v0, LS/M$b;

    .line 53
    .line 54
    invoke-direct {v0, v11, v11}, LS/M$b;-><init>(ZZ)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_3
    :goto_1
    iget v2, v0, LS/M;->d:I

    .line 59
    .line 60
    iget v6, v0, LS/M;->e:I

    .line 61
    .line 62
    iget-wide v14, v0, LS/M;->b:J

    .line 63
    .line 64
    const v8, 0x7fffffff

    .line 65
    .line 66
    .line 67
    const/16 v16, 0x20

    .line 68
    .line 69
    if-nez v1, :cond_5

    .line 70
    .line 71
    move-wide/from16 v17, v9

    .line 72
    .line 73
    :cond_4
    move v8, v3

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    if-lt v1, v8, :cond_6

    .line 76
    .line 77
    move-wide/from16 v17, v9

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_6
    move-wide/from16 v17, v9

    .line 81
    .line 82
    shr-long v9, p3, v16

    .line 83
    .line 84
    long-to-int v9, v9

    .line 85
    move v10, v9

    .line 86
    shr-long v8, v12, v16

    .line 87
    .line 88
    long-to-int v8, v8

    .line 89
    sub-int v9, v10, v8

    .line 90
    .line 91
    if-gez v9, :cond_4

    .line 92
    .line 93
    :goto_2
    if-eqz p9, :cond_7

    .line 94
    .line 95
    new-instance v0, LS/M$b;

    .line 96
    .line 97
    invoke-direct {v0, v11, v11}, LS/M$b;-><init>(ZZ)V

    .line 98
    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_7
    invoke-static {v14, v15}, LO1/a;->h(J)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    and-long v8, p3, v17

    .line 106
    .line 107
    long-to-int v5, v8

    .line 108
    sub-int/2addr v5, v6

    .line 109
    sub-int/2addr v5, v4

    .line 110
    invoke-static {v1, v5}, LF/h;->a(II)J

    .line 111
    .line 112
    .line 113
    move-result-wide v4

    .line 114
    shr-long v8, v12, v16

    .line 115
    .line 116
    long-to-int v1, v8

    .line 117
    sub-int/2addr v1, v2

    .line 118
    and-long v8, v12, v17

    .line 119
    .line 120
    long-to-int v2, v8

    .line 121
    invoke-static {v1, v2}, LF/h;->a(II)J

    .line 122
    .line 123
    .line 124
    move-result-wide v1

    .line 125
    move v8, v3

    .line 126
    move-wide v3, v4

    .line 127
    new-instance v5, LF/h;

    .line 128
    .line 129
    invoke-direct {v5, v1, v2}, LF/h;-><init>(J)V

    .line 130
    .line 131
    .line 132
    add-int/lit8 v6, v8, 0x1

    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    const/4 v8, 0x0

    .line 136
    const/4 v9, 0x1

    .line 137
    const/4 v10, 0x0

    .line 138
    move/from16 v1, p1

    .line 139
    .line 140
    invoke-virtual/range {v0 .. v10}, LS/M;->b(ZIJLF/h;IIIZZ)LS/M$b;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    new-instance v1, LS/M$b;

    .line 145
    .line 146
    iget-boolean v0, v0, LS/M$b;->b:Z

    .line 147
    .line 148
    invoke-direct {v1, v11, v0}, LS/M$b;-><init>(ZZ)V

    .line 149
    .line 150
    .line 151
    return-object v1

    .line 152
    :goto_3
    and-long v9, v12, v17

    .line 153
    .line 154
    long-to-int v0, v9

    .line 155
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    add-int v7, v3, p7

    .line 160
    .line 161
    if-eqz p10, :cond_8

    .line 162
    .line 163
    const/4 v3, 0x0

    .line 164
    :goto_4
    move-object v5, v3

    .line 165
    goto :goto_5

    .line 166
    :cond_8
    move/from16 v3, p1

    .line 167
    .line 168
    invoke-virtual {v5, v8, v7, v3}, LS/W;->a(IIZ)LF/h;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    goto :goto_4

    .line 173
    :goto_5
    if-eqz v5, :cond_b

    .line 174
    .line 175
    add-int/2addr v1, v11

    .line 176
    const v3, 0x7fffffff

    .line 177
    .line 178
    .line 179
    if-lt v1, v3, :cond_9

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_9
    shr-long v9, p3, v16

    .line 183
    .line 184
    long-to-int v1, v9

    .line 185
    shr-long v9, v12, v16

    .line 186
    .line 187
    long-to-int v3, v9

    .line 188
    sub-int/2addr v1, v3

    .line 189
    sub-int/2addr v1, v2

    .line 190
    iget-wide v2, v5, LF/h;->a:J

    .line 191
    .line 192
    shr-long v2, v2, v16

    .line 193
    .line 194
    long-to-int v2, v2

    .line 195
    sub-int/2addr v1, v2

    .line 196
    if-gez v1, :cond_b

    .line 197
    .line 198
    :goto_6
    if-eqz p10, :cond_a

    .line 199
    .line 200
    new-instance v0, LS/M$b;

    .line 201
    .line 202
    invoke-direct {v0, v11, v11}, LS/M$b;-><init>(ZZ)V

    .line 203
    .line 204
    .line 205
    return-object v0

    .line 206
    :cond_a
    invoke-static {v14, v15}, LO1/a;->h(J)I

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    and-long v2, p3, v17

    .line 211
    .line 212
    long-to-int v2, v2

    .line 213
    sub-int/2addr v2, v6

    .line 214
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    sub-int/2addr v2, v0

    .line 219
    invoke-static {v1, v2}, LF/h;->a(II)J

    .line 220
    .line 221
    .line 222
    move-result-wide v3

    .line 223
    add-int/lit8 v6, v8, 0x1

    .line 224
    .line 225
    const/4 v2, 0x0

    .line 226
    const/4 v8, 0x0

    .line 227
    const/4 v1, 0x0

    .line 228
    const/4 v9, 0x1

    .line 229
    const/4 v10, 0x1

    .line 230
    move-object/from16 v0, p0

    .line 231
    .line 232
    invoke-virtual/range {v0 .. v10}, LS/M;->b(ZIJLF/h;IIIZZ)LS/M$b;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    new-instance v1, LS/M$b;

    .line 237
    .line 238
    iget-boolean v0, v0, LS/M$b;->b:Z

    .line 239
    .line 240
    invoke-direct {v1, v0, v0}, LS/M$b;-><init>(ZZ)V

    .line 241
    .line 242
    .line 243
    return-object v1

    .line 244
    :cond_b
    new-instance v0, LS/M$b;

    .line 245
    .line 246
    const/4 v1, 0x0

    .line 247
    invoke-direct {v0, v1, v1}, LS/M$b;-><init>(ZZ)V

    .line 248
    .line 249
    .line 250
    return-object v0
.end method
