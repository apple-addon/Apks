.class public final synthetic LUb/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:F

.field public final synthetic c:LI/c;

.field public final synthetic d:F

.field public final synthetic e:LV0/i;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:LV0/S;


# direct methods
.method public synthetic constructor <init>(ZFLI/c;FLV0/i;Lz0/t0;LV0/S;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LUb/f;->a:Z

    .line 5
    .line 6
    iput p2, p0, LUb/f;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LUb/f;->c:LI/c;

    .line 9
    .line 10
    iput p4, p0, LUb/f;->d:F

    .line 11
    .line 12
    iput-object p5, p0, LUb/f;->e:LV0/i;

    .line 13
    .line 14
    iput-object p6, p0, LUb/f;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, LUb/f;->g:LV0/S;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v2, v0, LUb/f;->g:LV0/S;

    .line 4
    .line 5
    move-object/from16 v1, p1

    .line 6
    .line 7
    check-cast v1, LX0/c;

    .line 8
    .line 9
    const-string v3, "$this$onDrawWithContent"

    .line 10
    .line 11
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-boolean v3, v0, LUb/f;->a:Z

    .line 15
    .line 16
    if-eqz v3, :cond_3

    .line 17
    .line 18
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, LX0/a$b;->a()LV0/x;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    new-instance v4, LU0/d;

    .line 27
    .line 28
    invoke-interface {v1}, LX0/e;->c()J

    .line 29
    .line 30
    .line 31
    move-result-wide v5

    .line 32
    const/16 v12, 0x20

    .line 33
    .line 34
    shr-long/2addr v5, v12

    .line 35
    long-to-int v5, v5

    .line 36
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    invoke-interface {v1}, LX0/e;->c()J

    .line 41
    .line 42
    .line 43
    move-result-wide v6

    .line 44
    const-wide v13, 0xffffffffL

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    and-long/2addr v6, v13

    .line 50
    long-to-int v6, v6

    .line 51
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    const/4 v15, 0x0

    .line 56
    invoke-direct {v4, v15, v15, v5, v6}, LU0/d;-><init>(FFFF)V

    .line 57
    .line 58
    .line 59
    iget-object v5, v0, LUb/f;->e:LV0/i;

    .line 60
    .line 61
    invoke-interface {v3, v4, v5}, LV0/x;->n(LU0/d;LV0/W;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 65
    .line 66
    .line 67
    invoke-interface {v3}, LV0/x;->g()V

    .line 68
    .line 69
    .line 70
    iget-object v3, v0, LUb/f;->f:Lz0/t0;

    .line 71
    .line 72
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Lz1/Q;

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    if-eqz v3, :cond_0

    .line 80
    .line 81
    iget-object v5, v3, Lz1/Q;->b:Lz1/s;

    .line 82
    .line 83
    iget v5, v5, Lz1/s;->f:I

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    move v5, v4

    .line 87
    :goto_0
    if-ge v4, v5, :cond_4

    .line 88
    .line 89
    if-eqz v3, :cond_1

    .line 90
    .line 91
    iget-object v6, v3, Lz1/Q;->b:Lz1/s;

    .line 92
    .line 93
    invoke-virtual {v6, v4}, Lz1/s;->f(I)F

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    move v6, v15

    .line 99
    :goto_1
    if-eqz v3, :cond_2

    .line 100
    .line 101
    iget-object v7, v3, Lz1/Q;->b:Lz1/s;

    .line 102
    .line 103
    invoke-virtual {v7, v4}, Lz1/s;->b(I)F

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    goto :goto_2

    .line 108
    :cond_2
    move v7, v15

    .line 109
    :goto_2
    sub-float/2addr v7, v6

    .line 110
    iget v8, v0, LUb/f;->b:F

    .line 111
    .line 112
    neg-float v9, v8

    .line 113
    iget-object v10, v0, LUb/f;->c:LI/c;

    .line 114
    .line 115
    invoke-virtual {v10}, LI/c;->d()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    check-cast v10, Ljava/lang/Number;

    .line 120
    .line 121
    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    int-to-float v11, v5

    .line 126
    mul-float/2addr v10, v11

    .line 127
    int-to-float v11, v4

    .line 128
    sub-float/2addr v10, v11

    .line 129
    const/high16 v11, 0x3f800000    # 1.0f

    .line 130
    .line 131
    invoke-static {v10, v15, v11}, Lui/j;->g(FFF)F

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    const/4 v11, 0x2

    .line 136
    int-to-float v11, v11

    .line 137
    mul-float/2addr v11, v8

    .line 138
    iget v8, v0, LUb/f;->d:F

    .line 139
    .line 140
    add-float/2addr v11, v8

    .line 141
    mul-float/2addr v11, v10

    .line 142
    add-float/2addr v9, v15

    .line 143
    add-float/2addr v9, v11

    .line 144
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    iget-object v10, v10, LX0/a$b;->a:LX0/b;

    .line 149
    .line 150
    invoke-virtual {v10, v9, v6}, LX0/b;->a(FF)V

    .line 151
    .line 152
    .line 153
    const v10, 0x3ea8f5c3    # 0.33f

    .line 154
    .line 155
    .line 156
    mul-float/2addr v8, v10

    .line 157
    :try_start_0
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    int-to-long v10, v8

    .line 162
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 163
    .line 164
    .line 165
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 166
    int-to-long v7, v7

    .line 167
    shl-long/2addr v10, v12

    .line 168
    and-long/2addr v7, v13

    .line 169
    or-long/2addr v7, v10

    .line 170
    const/16 v11, 0x3a

    .line 171
    .line 172
    move-object v10, v3

    .line 173
    move/from16 v16, v4

    .line 174
    .line 175
    const-wide/16 v3, 0x0

    .line 176
    .line 177
    move/from16 v17, v6

    .line 178
    .line 179
    move-wide/from16 v21, v7

    .line 180
    .line 181
    move v8, v5

    .line 182
    move-wide/from16 v5, v21

    .line 183
    .line 184
    const/4 v7, 0x0

    .line 185
    move/from16 v18, v8

    .line 186
    .line 187
    const/4 v8, 0x0

    .line 188
    move/from16 v19, v9

    .line 189
    .line 190
    const/4 v9, 0x0

    .line 191
    move-object/from16 v20, v10

    .line 192
    .line 193
    const/16 v10, 0x9

    .line 194
    .line 195
    move/from16 v12, v17

    .line 196
    .line 197
    move/from16 v13, v19

    .line 198
    .line 199
    :try_start_1
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 200
    .line 201
    .line 202
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    iget-object v3, v3, LX0/a$b;->a:LX0/b;

    .line 207
    .line 208
    neg-float v4, v13

    .line 209
    neg-float v5, v12

    .line 210
    invoke-virtual {v3, v4, v5}, LX0/b;->a(FF)V

    .line 211
    .line 212
    .line 213
    add-int/lit8 v4, v16, 0x1

    .line 214
    .line 215
    move/from16 v5, v18

    .line 216
    .line 217
    move-object/from16 v3, v20

    .line 218
    .line 219
    const/16 v12, 0x20

    .line 220
    .line 221
    const-wide v13, 0xffffffffL

    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :catchall_0
    move-exception v0

    .line 229
    goto :goto_3

    .line 230
    :catchall_1
    move-exception v0

    .line 231
    move v12, v6

    .line 232
    move v13, v9

    .line 233
    :goto_3
    invoke-interface {v1}, LX0/e;->E1()LX0/a$b;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    iget-object v1, v1, LX0/a$b;->a:LX0/b;

    .line 238
    .line 239
    neg-float v2, v13

    .line 240
    neg-float v3, v12

    .line 241
    invoke-virtual {v1, v2, v3}, LX0/b;->a(FF)V

    .line 242
    .line 243
    .line 244
    throw v0

    .line 245
    :cond_3
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 246
    .line 247
    .line 248
    :cond_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 249
    .line 250
    return-object v0
.end method
