.class public abstract LM5/E$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM5/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "LM5/E$a<",
        "TB;*>;W:",
        "LM5/E;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:Ljava/util/UUID;

.field public b:LU5/z;

.field public final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 38
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "workerClass"

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v3, "randomUUID(...)"

    .line 18
    .line 19
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, LM5/E$a;->a:Ljava/util/UUID;

    .line 23
    .line 24
    new-instance v4, LU5/z;

    .line 25
    .line 26
    iget-object v1, v0, LM5/E$a;->a:Ljava/util/UUID;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    const-string v1, "toString(...)"

    .line 33
    .line 34
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    const/16 v34, 0x0

    .line 42
    .line 43
    const v37, 0x1fffffa

    .line 44
    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    const/4 v10, 0x0

    .line 50
    const-wide/16 v11, 0x0

    .line 51
    .line 52
    const-wide/16 v13, 0x0

    .line 53
    .line 54
    const-wide/16 v15, 0x0

    .line 55
    .line 56
    const/16 v17, 0x0

    .line 57
    .line 58
    const/16 v18, 0x0

    .line 59
    .line 60
    const/16 v19, 0x0

    .line 61
    .line 62
    const-wide/16 v20, 0x0

    .line 63
    .line 64
    const-wide/16 v22, 0x0

    .line 65
    .line 66
    const-wide/16 v24, 0x0

    .line 67
    .line 68
    const-wide/16 v26, 0x0

    .line 69
    .line 70
    const/16 v28, 0x0

    .line 71
    .line 72
    const/16 v29, 0x0

    .line 73
    .line 74
    const/16 v30, 0x0

    .line 75
    .line 76
    const-wide/16 v31, 0x0

    .line 77
    .line 78
    const/16 v33, 0x0

    .line 79
    .line 80
    const/16 v35, 0x0

    .line 81
    .line 82
    const/16 v36, 0x0

    .line 83
    .line 84
    invoke-direct/range {v4 .. v37}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IJIILjava/lang/String;Ljava/lang/Boolean;I)V

    .line 85
    .line 86
    .line 87
    iput-object v4, v0, LM5/E$a;->b:LU5/z;

    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    filled-new-array {v1}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {v1}, Lbi/L;->t([Ljava/lang/Object;)Ljava/util/Set;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iput-object v1, v0, LM5/E$a;->c:Ljava/util/Set;

    .line 102
    .line 103
    return-void
.end method


# virtual methods
.method public final a()LM5/E;
    .locals 41
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TW;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, LM5/E$a;->b()LM5/E;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v0, LM5/E$a;->b:LU5/z;

    .line 8
    .line 9
    iget-object v2, v2, LU5/z;->j:LM5/e;

    .line 10
    .line 11
    invoke-virtual {v2}, LM5/e;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    iget-boolean v3, v2, LM5/e;->e:Z

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    iget-boolean v3, v2, LM5/e;->c:Z

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    iget-boolean v2, v2, LM5/e;->d:Z

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v2, v5

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    move v2, v4

    .line 35
    :goto_1
    iget-object v3, v0, LM5/E$a;->b:LU5/z;

    .line 36
    .line 37
    iget-boolean v6, v3, LU5/z;->q:Z

    .line 38
    .line 39
    if-eqz v6, :cond_4

    .line 40
    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    iget-wide v6, v3, LU5/z;->g:J

    .line 44
    .line 45
    const-wide/16 v8, 0x0

    .line 46
    .line 47
    cmp-long v2, v6, v8

    .line 48
    .line 49
    if-gtz v2, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 53
    .line 54
    const-string v1, "Expedited jobs cannot be delayed"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    const-string v1, "Expedited jobs only support network and storage constraints"

    .line 63
    .line 64
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :cond_4
    :goto_2
    iget-object v2, v3, LU5/z;->x:Ljava/lang/String;

    .line 69
    .line 70
    const/16 v6, 0x7f

    .line 71
    .line 72
    if-nez v2, :cond_7

    .line 73
    .line 74
    iget-object v2, v3, LU5/z;->c:Ljava/lang/String;

    .line 75
    .line 76
    const-string v7, "."

    .line 77
    .line 78
    filled-new-array {v7}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    const/4 v8, 0x6

    .line 83
    invoke-static {v2, v7, v8}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-ne v7, v4, :cond_5

    .line 92
    .line 93
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Ljava/lang/String;

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    invoke-static {v2}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Ljava/lang/String;

    .line 105
    .line 106
    :goto_3
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-gt v4, v6, :cond_6

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    invoke-static {v6, v2}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    :goto_4
    iput-object v2, v3, LU5/z;->x:Ljava/lang/String;

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_7
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-le v3, v6, :cond_8

    .line 125
    .line 126
    iget-object v3, v0, LM5/E$a;->b:LU5/z;

    .line 127
    .line 128
    invoke-static {v6, v2}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iput-object v2, v3, LU5/z;->x:Ljava/lang/String;

    .line 133
    .line 134
    :cond_8
    :goto_5
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    const-string v3, "randomUUID(...)"

    .line 139
    .line 140
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iput-object v2, v0, LM5/E$a;->a:Ljava/util/UUID;

    .line 144
    .line 145
    new-instance v4, LU5/z;

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    const-string v2, "toString(...)"

    .line 152
    .line 153
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget-object v2, v0, LM5/E$a;->b:LU5/z;

    .line 157
    .line 158
    const-string v3, "other"

    .line 159
    .line 160
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iget-object v6, v2, LU5/z;->b:LM5/C$b;

    .line 164
    .line 165
    new-instance v9, Landroidx/work/b;

    .line 166
    .line 167
    iget-object v3, v2, LU5/z;->e:Landroidx/work/b;

    .line 168
    .line 169
    invoke-direct {v9, v3}, Landroidx/work/b;-><init>(Landroidx/work/b;)V

    .line 170
    .line 171
    .line 172
    new-instance v10, Landroidx/work/b;

    .line 173
    .line 174
    iget-object v3, v2, LU5/z;->f:Landroidx/work/b;

    .line 175
    .line 176
    invoke-direct {v10, v3}, Landroidx/work/b;-><init>(Landroidx/work/b;)V

    .line 177
    .line 178
    .line 179
    iget-wide v11, v2, LU5/z;->g:J

    .line 180
    .line 181
    iget-wide v13, v2, LU5/z;->h:J

    .line 182
    .line 183
    iget-wide v7, v2, LU5/z;->i:J

    .line 184
    .line 185
    new-instance v3, LM5/e;

    .line 186
    .line 187
    iget-object v15, v2, LU5/z;->j:LM5/e;

    .line 188
    .line 189
    invoke-direct {v3, v15}, LM5/e;-><init>(LM5/e;)V

    .line 190
    .line 191
    .line 192
    move-object/from16 v17, v3

    .line 193
    .line 194
    move-object v15, v4

    .line 195
    iget-wide v3, v2, LU5/z;->n:J

    .line 196
    .line 197
    move-object/from16 v38, v1

    .line 198
    .line 199
    iget-boolean v1, v2, LU5/z;->q:Z

    .line 200
    .line 201
    move-wide/from16 v22, v3

    .line 202
    .line 203
    iget-wide v3, v2, LU5/z;->u:J

    .line 204
    .line 205
    move/from16 v28, v1

    .line 206
    .line 207
    iget v1, v2, LU5/z;->v:I

    .line 208
    .line 209
    move/from16 v33, v1

    .line 210
    .line 211
    iget-object v1, v2, LU5/z;->x:Ljava/lang/String;

    .line 212
    .line 213
    move-object/from16 v35, v1

    .line 214
    .line 215
    iget-object v1, v2, LU5/z;->y:Ljava/lang/Boolean;

    .line 216
    .line 217
    move-wide/from16 v31, v3

    .line 218
    .line 219
    move-object v4, v15

    .line 220
    move-wide v15, v7

    .line 221
    iget-object v7, v2, LU5/z;->c:Ljava/lang/String;

    .line 222
    .line 223
    iget-object v8, v2, LU5/z;->d:Ljava/lang/String;

    .line 224
    .line 225
    iget v3, v2, LU5/z;->k:I

    .line 226
    .line 227
    move-object/from16 v36, v1

    .line 228
    .line 229
    iget-object v1, v2, LU5/z;->l:LM5/a;

    .line 230
    .line 231
    move/from16 v19, v3

    .line 232
    .line 233
    move-object/from16 v18, v4

    .line 234
    .line 235
    iget-wide v3, v2, LU5/z;->m:J

    .line 236
    .line 237
    move-wide/from16 v20, v3

    .line 238
    .line 239
    iget-wide v3, v2, LU5/z;->o:J

    .line 240
    .line 241
    move-wide/from16 v24, v3

    .line 242
    .line 243
    iget-wide v3, v2, LU5/z;->p:J

    .line 244
    .line 245
    move-object/from16 v26, v1

    .line 246
    .line 247
    iget-object v1, v2, LU5/z;->r:LM5/A;

    .line 248
    .line 249
    move-object/from16 v29, v1

    .line 250
    .line 251
    iget v1, v2, LU5/z;->s:I

    .line 252
    .line 253
    iget v2, v2, LU5/z;->w:I

    .line 254
    .line 255
    const/high16 v37, 0x80000

    .line 256
    .line 257
    move-wide/from16 v39, v3

    .line 258
    .line 259
    move-object/from16 v4, v18

    .line 260
    .line 261
    move/from16 v18, v19

    .line 262
    .line 263
    move-object/from16 v19, v26

    .line 264
    .line 265
    move-wide/from16 v26, v39

    .line 266
    .line 267
    move/from16 v30, v1

    .line 268
    .line 269
    move/from16 v34, v2

    .line 270
    .line 271
    invoke-direct/range {v4 .. v37}, LU5/z;-><init>(Ljava/lang/String;LM5/C$b;Ljava/lang/String;Ljava/lang/String;Landroidx/work/b;Landroidx/work/b;JJJLM5/e;ILM5/a;JJJJZLM5/A;IJIILjava/lang/String;Ljava/lang/Boolean;I)V

    .line 272
    .line 273
    .line 274
    iput-object v4, v0, LM5/E$a;->b:LU5/z;

    .line 275
    .line 276
    return-object v38
.end method

.method public abstract b()LM5/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TW;"
        }
    .end annotation
.end method

.method public abstract c()LM5/E$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public final d(JLjava/util/concurrent/TimeUnit;)LM5/E$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TB;"
        }
    .end annotation

    .line 1
    const-string v0, "timeUnit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM5/E$a;->b:LU5/z;

    .line 7
    .line 8
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide p1

    .line 12
    iput-wide p1, v0, LU5/z;->g:J

    .line 13
    .line 14
    const-wide p1, 0x7fffffffffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    sub-long/2addr p1, v0

    .line 24
    iget-object p3, p0, LM5/E$a;->b:LU5/z;

    .line 25
    .line 26
    iget-wide v0, p3, LU5/z;->g:J

    .line 27
    .line 28
    cmp-long p1, p1, v0

    .line 29
    .line 30
    if-lez p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, LM5/E$a;->c()LM5/E$a;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string p1, "The given initial delay is too large and will cause an overflow!"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method
