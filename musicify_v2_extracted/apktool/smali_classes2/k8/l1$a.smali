.class public final Lk8/l1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/l1;->a(Loi/a;Lz0/n;I)V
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


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lk8/l1$a;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p1, p0, Lk8/l1$a;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    check-cast v10, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v10}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v10}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v14, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v13, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/16 v2, 0x8

    .line 41
    .line 42
    int-to-float v2, v2

    .line 43
    invoke-static {v2}, LS/e;->g(F)LS/e$j;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    .line 48
    .line 49
    const/4 v4, 0x6

    .line 50
    invoke-static {v2, v3, v10, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v10}, Lz0/n;->m()J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-interface {v10}, Lz0/n;->q()Lz0/J0;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v1, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 71
    .line 72
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 76
    .line 77
    invoke-interface {v10}, Lz0/n;->k()Lz0/c;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    if-eqz v6, :cond_5

    .line 82
    .line 83
    invoke-interface {v10}, Lz0/n;->G()V

    .line 84
    .line 85
    .line 86
    invoke-interface {v10}, Lz0/n;->g()Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_2

    .line 91
    .line 92
    invoke-interface {v10, v5}, Lz0/n;->H(Loi/a;)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    invoke-interface {v10}, Lz0/n;->r()V

    .line 97
    .line 98
    .line 99
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 100
    .line 101
    invoke-static {v2, v5, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 102
    .line 103
    .line 104
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 105
    .line 106
    invoke-static {v4, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 114
    .line 115
    invoke-static {v10, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 116
    .line 117
    .line 118
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 119
    .line 120
    invoke-static {v10, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 121
    .line 122
    .line 123
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 124
    .line 125
    invoke-static {v1, v2, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    const v1, 0x2bbf56c8

    .line 129
    .line 130
    .line 131
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 132
    .line 133
    .line 134
    iget-object v1, v0, Lk8/l1$a;->a:Landroid/content/Context;

    .line 135
    .line 136
    invoke-interface {v10, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    iget-object v15, v0, Lk8/l1$a;->b:Loi/a;

    .line 141
    .line 142
    invoke-interface {v10, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    or-int/2addr v0, v2

    .line 147
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-nez v0, :cond_3

    .line 152
    .line 153
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 154
    .line 155
    if-ne v2, v0, :cond_4

    .line 156
    .line 157
    :cond_3
    new-instance v2, LSa/b0;

    .line 158
    .line 159
    const/4 v0, 0x1

    .line 160
    invoke-direct {v2, v1, v0, v15}, LSa/b0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v10, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_4
    move-object v0, v2

    .line 167
    check-cast v0, Loi/a;

    .line 168
    .line 169
    invoke-interface {v10}, Lz0/n;->J()V

    .line 170
    .line 171
    .line 172
    invoke-static {v13, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    sget-object v2, Lw0/C;->a:LS/T0;

    .line 177
    .line 178
    sget-object v2, Lw0/q0;->a:Lz0/E1;

    .line 179
    .line 180
    invoke-interface {v10, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    check-cast v3, Lw0/o0;

    .line 185
    .line 186
    invoke-static {v3}, Lw0/C;->c(Lw0/o0;)Lw0/B;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 191
    .line 192
    invoke-interface {v10, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    check-cast v5, Lbc/a;

    .line 197
    .line 198
    iget-wide v5, v5, Lbc/a;->J:J

    .line 199
    .line 200
    const-wide/16 v7, 0x0

    .line 201
    .line 202
    const/16 v9, 0xe

    .line 203
    .line 204
    invoke-static/range {v4 .. v9}, Lw0/B;->b(Lw0/B;JJI)Lw0/B;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    sget-object v9, Lk8/n;->b:LH0/h;

    .line 209
    .line 210
    const v11, 0x30000030

    .line 211
    .line 212
    .line 213
    const/16 v12, 0x1ec

    .line 214
    .line 215
    move-object v5, v2

    .line 216
    const/4 v2, 0x0

    .line 217
    move-object v6, v3

    .line 218
    const/4 v3, 0x0

    .line 219
    move-object v7, v5

    .line 220
    const/4 v5, 0x0

    .line 221
    move-object v8, v6

    .line 222
    const/4 v6, 0x0

    .line 223
    move-object/from16 v16, v7

    .line 224
    .line 225
    const/4 v7, 0x0

    .line 226
    move-object/from16 v17, v8

    .line 227
    .line 228
    const/4 v8, 0x0

    .line 229
    move-object/from16 v18, v16

    .line 230
    .line 231
    move-object/from16 v19, v17

    .line 232
    .line 233
    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 234
    .line 235
    .line 236
    invoke-static {v13, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    move-object/from16 v5, v18

    .line 241
    .line 242
    invoke-interface {v10, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    check-cast v0, Lw0/o0;

    .line 247
    .line 248
    invoke-static {v0}, Lw0/C;->c(Lw0/o0;)Lw0/B;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    move-object/from16 v6, v19

    .line 253
    .line 254
    invoke-interface {v10, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    check-cast v0, Lbc/a;

    .line 259
    .line 260
    iget-wide v3, v0, Lbc/a;->y:J

    .line 261
    .line 262
    invoke-interface {v10, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    check-cast v0, Lbc/a;

    .line 267
    .line 268
    iget-wide v5, v0, Lbc/a;->z:J

    .line 269
    .line 270
    const/16 v7, 0xc

    .line 271
    .line 272
    invoke-static/range {v2 .. v7}, Lw0/B;->b(Lw0/B;JJI)Lw0/B;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    sget-object v9, Lk8/n;->c:LH0/h;

    .line 277
    .line 278
    const v11, 0x30000030

    .line 279
    .line 280
    .line 281
    const/16 v12, 0x1ec

    .line 282
    .line 283
    const/4 v2, 0x0

    .line 284
    const/4 v3, 0x0

    .line 285
    const/4 v5, 0x0

    .line 286
    const/4 v6, 0x0

    .line 287
    const/4 v7, 0x0

    .line 288
    const/4 v8, 0x0

    .line 289
    move-object v0, v15

    .line 290
    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v10}, Lz0/n;->u()V

    .line 294
    .line 295
    .line 296
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 297
    .line 298
    return-object v0

    .line 299
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 300
    .line 301
    .line 302
    const/4 v0, 0x0

    .line 303
    throw v0
.end method
