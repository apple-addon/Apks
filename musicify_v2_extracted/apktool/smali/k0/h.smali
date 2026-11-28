.class public final Lk0/h;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ln0/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln0/e<",
            "Ln0/d;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lz0/C0;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    new-instance p1, Ln0/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p1, v0}, Ln0/e;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lk0/h;->a:Ln0/e;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lk0/h;->b:Lz0/C0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    iget-object v0, p0, Lk0/h;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, LM0/g;->e()Loi/l;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v3, v2

    .line 16
    :goto_0
    invoke-static {v1}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    :try_start_0
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Ln0/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    invoke-static {v1, v4, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 27
    .line 28
    .line 29
    if-eqz v5, :cond_2

    .line 30
    .line 31
    iget-object p0, p0, Lk0/h;->a:Ln0/e;

    .line 32
    .line 33
    iget-object v1, p0, Ln0/e;->c:LM0/q;

    .line 34
    .line 35
    invoke-virtual {v1}, LM0/q;->clear()V

    .line 36
    .line 37
    .line 38
    :goto_1
    iget-object v3, p0, Ln0/e;->b:LM0/q;

    .line 39
    .line 40
    invoke-virtual {v3}, LM0/q;->size()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-virtual {v1}, LM0/q;->size()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    add-int/2addr v6, v4

    .line 49
    iget v4, p0, Ln0/e;->a:I

    .line 50
    .line 51
    add-int/lit8 v4, v4, -0x1

    .line 52
    .line 53
    if-le v6, v4, :cond_1

    .line 54
    .line 55
    invoke-static {v3}, Lbi/s;->L(Ljava/util/List;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-virtual {v3, v5}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-virtual {v0, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    invoke-static {v1, v4, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 68
    .line 69
    .line 70
    throw p0
.end method

.method public final b(Ln0/d;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lk0/h;->b:Lz0/C0;

    .line 6
    .line 7
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {v3}, LM0/g;->e()Loi/l;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v5, v4

    .line 20
    :goto_0
    invoke-static {v3}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    :try_start_0
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    check-cast v7, Ln0/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    invoke-static {v3, v6, v5}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 31
    .line 32
    .line 33
    if-nez v7, :cond_1

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-boolean v3, v7, Ln0/d;->g:Z

    .line 40
    .line 41
    if-eqz v3, :cond_a

    .line 42
    .line 43
    iget-boolean v3, v1, Ln0/d;->g:Z

    .line 44
    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :cond_2
    iget-wide v5, v1, Ln0/d;->f:J

    .line 50
    .line 51
    iget-wide v8, v7, Ln0/d;->f:J

    .line 52
    .line 53
    cmp-long v3, v5, v8

    .line 54
    .line 55
    if-ltz v3, :cond_a

    .line 56
    .line 57
    sub-long/2addr v5, v8

    .line 58
    const/16 v3, 0x1388

    .line 59
    .line 60
    int-to-long v8, v3

    .line 61
    cmp-long v3, v5, v8

    .line 62
    .line 63
    if-ltz v3, :cond_3

    .line 64
    .line 65
    goto/16 :goto_2

    .line 66
    .line 67
    :cond_3
    iget-object v3, v7, Ln0/d;->c:Ljava/lang/String;

    .line 68
    .line 69
    const-string v5, "\n"

    .line 70
    .line 71
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-nez v6, :cond_a

    .line 76
    .line 77
    const-string v6, "\r\n"

    .line 78
    .line 79
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    if-eqz v8, :cond_4

    .line 84
    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :cond_4
    iget-object v8, v1, Ln0/d;->c:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-nez v5, :cond_a

    .line 94
    .line 95
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-eqz v5, :cond_5

    .line 100
    .line 101
    goto/16 :goto_2

    .line 102
    .line 103
    :cond_5
    iget-object v5, v1, Ln0/d;->h:Ln0/b;

    .line 104
    .line 105
    iget-object v6, v7, Ln0/d;->h:Ln0/b;

    .line 106
    .line 107
    if-eq v6, v5, :cond_6

    .line 108
    .line 109
    goto/16 :goto_2

    .line 110
    .line 111
    :cond_6
    sget-object v5, Ln0/b;->Insert:Ln0/b;

    .line 112
    .line 113
    iget v9, v7, Ln0/d;->a:I

    .line 114
    .line 115
    iget v10, v1, Ln0/d;->a:I

    .line 116
    .line 117
    if-ne v6, v5, :cond_7

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    add-int/2addr v5, v9

    .line 124
    if-ne v5, v10, :cond_7

    .line 125
    .line 126
    new-instance v11, Ln0/d;

    .line 127
    .line 128
    invoke-static {v3, v8}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v14

    .line 132
    iget-wide v3, v1, Ln0/d;->e:J

    .line 133
    .line 134
    const/16 v22, 0x40

    .line 135
    .line 136
    iget v12, v7, Ln0/d;->a:I

    .line 137
    .line 138
    const-string v13, ""

    .line 139
    .line 140
    iget-wide v5, v7, Ln0/d;->d:J

    .line 141
    .line 142
    iget-wide v7, v7, Ln0/d;->f:J

    .line 143
    .line 144
    const/16 v21, 0x0

    .line 145
    .line 146
    move-wide/from16 v17, v3

    .line 147
    .line 148
    move-wide v15, v5

    .line 149
    move-wide/from16 v19, v7

    .line 150
    .line 151
    invoke-direct/range {v11 .. v22}, Ln0/d;-><init>(ILjava/lang/String;Ljava/lang/String;JJJZI)V

    .line 152
    .line 153
    .line 154
    :goto_1
    move-object v4, v11

    .line 155
    goto :goto_2

    .line 156
    :cond_7
    sget-object v3, Ln0/b;->Delete:Ln0/b;

    .line 157
    .line 158
    if-ne v6, v3, :cond_a

    .line 159
    .line 160
    invoke-virtual {v7}, Ln0/d;->a()Ln0/a;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {v1}, Ln0/d;->a()Ln0/a;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    if-ne v3, v5, :cond_a

    .line 169
    .line 170
    invoke-virtual {v7}, Ln0/d;->a()Ln0/a;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    sget-object v5, Ln0/a;->Start:Ln0/a;

    .line 175
    .line 176
    if-eq v3, v5, :cond_8

    .line 177
    .line 178
    invoke-virtual {v7}, Ln0/d;->a()Ln0/a;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    sget-object v5, Ln0/a;->End:Ln0/a;

    .line 183
    .line 184
    if-ne v3, v5, :cond_a

    .line 185
    .line 186
    :cond_8
    iget-object v3, v1, Ln0/d;->b:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    add-int/2addr v5, v10

    .line 193
    iget-object v6, v7, Ln0/d;->b:Ljava/lang/String;

    .line 194
    .line 195
    if-ne v9, v5, :cond_9

    .line 196
    .line 197
    new-instance v11, Ln0/d;

    .line 198
    .line 199
    invoke-static {v3, v6}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    iget-wide v3, v1, Ln0/d;->e:J

    .line 204
    .line 205
    const/16 v22, 0x40

    .line 206
    .line 207
    iget v12, v1, Ln0/d;->a:I

    .line 208
    .line 209
    const-string v14, ""

    .line 210
    .line 211
    iget-wide v5, v7, Ln0/d;->d:J

    .line 212
    .line 213
    iget-wide v7, v7, Ln0/d;->f:J

    .line 214
    .line 215
    const/16 v21, 0x0

    .line 216
    .line 217
    move-wide/from16 v17, v3

    .line 218
    .line 219
    move-wide v15, v5

    .line 220
    move-wide/from16 v19, v7

    .line 221
    .line 222
    invoke-direct/range {v11 .. v22}, Ln0/d;-><init>(ILjava/lang/String;Ljava/lang/String;JJJZI)V

    .line 223
    .line 224
    .line 225
    goto :goto_1

    .line 226
    :cond_9
    iget v13, v7, Ln0/d;->a:I

    .line 227
    .line 228
    if-ne v13, v10, :cond_a

    .line 229
    .line 230
    new-instance v12, Ln0/d;

    .line 231
    .line 232
    invoke-static {v6, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v14

    .line 236
    iget-wide v3, v1, Ln0/d;->e:J

    .line 237
    .line 238
    const/16 v23, 0x40

    .line 239
    .line 240
    const-string v15, ""

    .line 241
    .line 242
    iget-wide v5, v7, Ln0/d;->d:J

    .line 243
    .line 244
    iget-wide v7, v7, Ln0/d;->f:J

    .line 245
    .line 246
    const/16 v22, 0x0

    .line 247
    .line 248
    move-wide/from16 v18, v3

    .line 249
    .line 250
    move-wide/from16 v16, v5

    .line 251
    .line 252
    move-wide/from16 v20, v7

    .line 253
    .line 254
    invoke-direct/range {v12 .. v23}, Ln0/d;-><init>(ILjava/lang/String;Ljava/lang/String;JJJZI)V

    .line 255
    .line 256
    .line 257
    move-object v4, v12

    .line 258
    :cond_a
    :goto_2
    if-eqz v4, :cond_b

    .line 259
    .line 260
    invoke-virtual {v2, v4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :cond_b
    invoke-virtual {v0}, Lk0/h;->a()V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :catchall_0
    move-exception v0

    .line 272
    invoke-static {v3, v6, v5}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 273
    .line 274
    .line 275
    throw v0
.end method
