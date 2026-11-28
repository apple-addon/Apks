.class public final Lk8/n$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk8/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lk8/n$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lk8/n$d;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lk8/n$d;->a:Lk8/n$d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    and-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v0}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 31
    .line 32
    const/high16 v2, 0x3f800000    # 1.0f

    .line 33
    .line 34
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/16 v2, 0x8

    .line 39
    .line 40
    int-to-float v2, v2

    .line 41
    invoke-static {v2}, LS/e;->g(F)LS/e$j;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    .line 46
    .line 47
    const/4 v4, 0x6

    .line 48
    invoke-static {v2, v3, v0, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v0}, Lz0/n;->m()J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    invoke-interface {v0}, Lz0/n;->q()Lz0/J0;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 69
    .line 70
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 74
    .line 75
    invoke-interface {v0}, Lz0/n;->k()Lz0/c;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    if-eqz v6, :cond_3

    .line 80
    .line 81
    invoke-interface {v0}, Lz0/n;->G()V

    .line 82
    .line 83
    .line 84
    invoke-interface {v0}, Lz0/n;->g()Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_2

    .line 89
    .line 90
    invoke-interface {v0, v5}, Lz0/n;->H(Loi/a;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    invoke-interface {v0}, Lz0/n;->r()V

    .line 95
    .line 96
    .line 97
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 98
    .line 99
    invoke-static {v2, v5, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 100
    .line 101
    .line 102
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 103
    .line 104
    invoke-static {v4, v2, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 112
    .line 113
    invoke-static {v0, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 114
    .line 115
    .line 116
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 117
    .line 118
    invoke-static {v0, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 119
    .line 120
    .line 121
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 122
    .line 123
    invoke-static {v1, v2, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 124
    .line 125
    .line 126
    const v1, 0x7f14063a

    .line 127
    .line 128
    .line 129
    invoke-static {v0, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 134
    .line 135
    invoke-interface {v0, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    check-cast v3, Lbc/g;

    .line 140
    .line 141
    iget-object v3, v3, Lbc/g;->j:Lg8/a;

    .line 142
    .line 143
    invoke-virtual {v3, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 144
    .line 145
    .line 146
    move-result-object v20

    .line 147
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 148
    .line 149
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    check-cast v4, Lbc/a;

    .line 154
    .line 155
    iget-wide v4, v4, Lbc/a;->z:J

    .line 156
    .line 157
    const/16 v23, 0x0

    .line 158
    .line 159
    const v24, 0x1fffa

    .line 160
    .line 161
    .line 162
    move-object/from16 v21, v0

    .line 163
    .line 164
    move-object v0, v1

    .line 165
    const/4 v1, 0x0

    .line 166
    move-object v6, v2

    .line 167
    move-object v7, v3

    .line 168
    move-wide v2, v4

    .line 169
    const-wide/16 v4, 0x0

    .line 170
    .line 171
    move-object v8, v6

    .line 172
    const/4 v6, 0x0

    .line 173
    move-object v9, v7

    .line 174
    const/4 v7, 0x0

    .line 175
    move-object v10, v8

    .line 176
    const/4 v8, 0x0

    .line 177
    move-object v12, v9

    .line 178
    move-object v11, v10

    .line 179
    const-wide/16 v9, 0x0

    .line 180
    .line 181
    move-object v13, v11

    .line 182
    const/4 v11, 0x0

    .line 183
    move-object v14, v12

    .line 184
    const/4 v12, 0x0

    .line 185
    move-object v15, v13

    .line 186
    move-object/from16 v16, v14

    .line 187
    .line 188
    const-wide/16 v13, 0x0

    .line 189
    .line 190
    move-object/from16 v17, v15

    .line 191
    .line 192
    const/4 v15, 0x0

    .line 193
    move-object/from16 v18, v16

    .line 194
    .line 195
    const/16 v16, 0x0

    .line 196
    .line 197
    move-object/from16 v19, v17

    .line 198
    .line 199
    const/16 v17, 0x0

    .line 200
    .line 201
    move-object/from16 v22, v18

    .line 202
    .line 203
    const/16 v18, 0x0

    .line 204
    .line 205
    move-object/from16 v25, v19

    .line 206
    .line 207
    const/16 v19, 0x0

    .line 208
    .line 209
    move-object/from16 v26, v22

    .line 210
    .line 211
    const/16 v22, 0x0

    .line 212
    .line 213
    move-object/from16 v27, v25

    .line 214
    .line 215
    move-object/from16 v28, v26

    .line 216
    .line 217
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 218
    .line 219
    .line 220
    move-object/from16 v0, v21

    .line 221
    .line 222
    const v1, 0x7f140639

    .line 223
    .line 224
    .line 225
    invoke-static {v0, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    move-object/from16 v13, v27

    .line 230
    .line 231
    invoke-interface {v0, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    check-cast v2, Lbc/g;

    .line 236
    .line 237
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 238
    .line 239
    invoke-virtual {v2, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 240
    .line 241
    .line 242
    move-result-object v20

    .line 243
    move-object/from16 v14, v28

    .line 244
    .line 245
    invoke-interface {v0, v14}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    check-cast v2, Lbc/a;

    .line 250
    .line 251
    iget-wide v2, v2, Lbc/a;->A:J

    .line 252
    .line 253
    const/16 v23, 0x0

    .line 254
    .line 255
    const v24, 0x1fffa

    .line 256
    .line 257
    .line 258
    move-object/from16 v21, v0

    .line 259
    .line 260
    move-object v0, v1

    .line 261
    const/4 v1, 0x0

    .line 262
    const-wide/16 v4, 0x0

    .line 263
    .line 264
    const/4 v6, 0x0

    .line 265
    const/4 v7, 0x0

    .line 266
    const/4 v8, 0x0

    .line 267
    const-wide/16 v9, 0x0

    .line 268
    .line 269
    const/4 v11, 0x0

    .line 270
    const/4 v12, 0x0

    .line 271
    const-wide/16 v13, 0x0

    .line 272
    .line 273
    const/4 v15, 0x0

    .line 274
    const/16 v16, 0x0

    .line 275
    .line 276
    const/16 v17, 0x0

    .line 277
    .line 278
    const/16 v18, 0x0

    .line 279
    .line 280
    const/16 v19, 0x0

    .line 281
    .line 282
    const/16 v22, 0x0

    .line 283
    .line 284
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 285
    .line 286
    .line 287
    invoke-interface/range {v21 .. v21}, Lz0/n;->u()V

    .line 288
    .line 289
    .line 290
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 291
    .line 292
    return-object v0

    .line 293
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 294
    .line 295
    .line 296
    const/4 v0, 0x0

    .line 297
    throw v0
.end method
