.class public final Ls7/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz1/X;

.field public final synthetic f:Lw0/u5;

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:I

.field public final synthetic j:LV0/v;

.field public final synthetic k:LQ/k;

.field public final synthetic l:LH0/h;

.field public final synthetic x:I

.field public final synthetic y:J


# direct methods
.method public constructor <init>(LO0/i;ZLjava/lang/String;Loi/l;Lz1/X;Lw0/u5;Loi/l;ILV0/v;LQ/k;LH0/h;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/l;->a:LO0/i;

    .line 5
    .line 6
    iput-boolean p2, p0, Ls7/l;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Ls7/l;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Ls7/l;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Ls7/l;->e:Lz1/X;

    .line 13
    .line 14
    iput-object p6, p0, Ls7/l;->f:Lw0/u5;

    .line 15
    .line 16
    iput-object p7, p0, Ls7/l;->g:Loi/l;

    .line 17
    .line 18
    iput p8, p0, Ls7/l;->h:I

    .line 19
    .line 20
    iput-object p9, p0, Ls7/l;->j:LV0/v;

    .line 21
    .line 22
    iput-object p10, p0, Ls7/l;->k:LQ/k;

    .line 23
    .line 24
    iput-object p11, p0, Ls7/l;->l:LH0/h;

    .line 25
    .line 26
    iput p12, p0, Ls7/l;->x:I

    .line 27
    .line 28
    iput-wide p13, p0, Ls7/l;->y:J

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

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
    invoke-interface {v15}, Lz0/n;->j()Z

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
    invoke-interface {v15}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, Lp1/o0;->p:Lz0/E1;

    .line 33
    .line 34
    invoke-interface {v15, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lp1/a1;

    .line 39
    .line 40
    sget v2, Ls7/n;->c:F

    .line 41
    .line 42
    invoke-static {v2}, La0/h;->a(F)La0/g;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iget-object v3, v0, Ls7/l;->a:LO0/i;

    .line 47
    .line 48
    invoke-static {v3, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iget-boolean v3, v0, Ls7/l;->b:Z

    .line 53
    .line 54
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 55
    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    sget-object v3, LS/r0;->Min:LS/r0;

    .line 59
    .line 60
    invoke-static {v4, v3}, LS/q0;->a(LO0/i;LS/r0;)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    :cond_2
    invoke-interface {v2, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const v3, 0x1265d9b7

    .line 69
    .line 70
    .line 71
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 79
    .line 80
    if-ne v3, v4, :cond_3

    .line 81
    .line 82
    new-instance v3, LE8/a;

    .line 83
    .line 84
    iget-object v5, v0, Ls7/l;->j:LV0/v;

    .line 85
    .line 86
    const/4 v6, 0x7

    .line 87
    invoke-direct {v3, v5, v6}, LE8/a;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v15, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    check-cast v3, Loi/l;

    .line 94
    .line 95
    invoke-interface {v15}, Lz0/n;->J()V

    .line 96
    .line 97
    .line 98
    invoke-static {v2, v3}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    new-instance v5, Lb0/T0;

    .line 103
    .line 104
    const/4 v3, 0x7

    .line 105
    const/16 v6, 0x71

    .line 106
    .line 107
    const/4 v7, 0x0

    .line 108
    const/4 v8, 0x1

    .line 109
    invoke-direct {v5, v7, v8, v3, v6}, Lb0/T0;-><init>(IIII)V

    .line 110
    .line 111
    .line 112
    const v3, 0x12661066

    .line 113
    .line 114
    .line 115
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 116
    .line 117
    .line 118
    iget-object v3, v0, Ls7/l;->c:Ljava/lang/String;

    .line 119
    .line 120
    invoke-interface {v15, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    iget-object v7, v0, Ls7/l;->d:Loi/l;

    .line 125
    .line 126
    invoke-interface {v15, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v9

    .line 130
    or-int/2addr v6, v9

    .line 131
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v9

    .line 135
    or-int/2addr v6, v9

    .line 136
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    if-nez v6, :cond_4

    .line 141
    .line 142
    if-ne v9, v4, :cond_5

    .line 143
    .line 144
    :cond_4
    new-instance v9, Ls7/h;

    .line 145
    .line 146
    invoke-direct {v9, v3, v7, v1}, Ls7/h;-><init>(Ljava/lang/String;Loi/l;Lp1/a1;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v15, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_5
    move-object/from16 v17, v9

    .line 153
    .line 154
    check-cast v17, Loi/l;

    .line 155
    .line 156
    invoke-interface {v15}, Lz0/n;->J()V

    .line 157
    .line 158
    .line 159
    new-instance v16, Lb0/S0;

    .line 160
    .line 161
    const/16 v20, 0x0

    .line 162
    .line 163
    const/16 v21, 0x0

    .line 164
    .line 165
    const/16 v18, 0x0

    .line 166
    .line 167
    const/16 v19, 0x0

    .line 168
    .line 169
    const/16 v22, 0x3e

    .line 170
    .line 171
    invoke-direct/range {v16 .. v22}, Lb0/S0;-><init>(Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;I)V

    .line 172
    .line 173
    .line 174
    iget-object v1, v0, Ls7/l;->f:Lw0/u5;

    .line 175
    .line 176
    const/16 v32, 0x0

    .line 177
    .line 178
    const v33, 0xfffffe

    .line 179
    .line 180
    .line 181
    iget-object v3, v0, Ls7/l;->e:Lz1/X;

    .line 182
    .line 183
    iget-wide v6, v1, Lw0/u5;->a:J

    .line 184
    .line 185
    const-wide/16 v20, 0x0

    .line 186
    .line 187
    const/16 v22, 0x0

    .line 188
    .line 189
    const/16 v23, 0x0

    .line 190
    .line 191
    const-wide/16 v24, 0x0

    .line 192
    .line 193
    const/16 v26, 0x0

    .line 194
    .line 195
    const/16 v27, 0x0

    .line 196
    .line 197
    const-wide/16 v28, 0x0

    .line 198
    .line 199
    const/16 v30, 0x0

    .line 200
    .line 201
    const/16 v31, 0x0

    .line 202
    .line 203
    move-object/from16 v17, v3

    .line 204
    .line 205
    move-wide/from16 v18, v6

    .line 206
    .line 207
    invoke-static/range {v17 .. v33}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    new-instance v13, LV0/i0;

    .line 212
    .line 213
    iget-wide v6, v1, Lw0/u5;->i:J

    .line 214
    .line 215
    invoke-direct {v13, v6, v7}, LV0/i0;-><init>(J)V

    .line 216
    .line 217
    .line 218
    new-instance v17, Ls7/k;

    .line 219
    .line 220
    iget-object v3, v0, Ls7/l;->l:LH0/h;

    .line 221
    .line 222
    iget-object v6, v0, Ls7/l;->c:Ljava/lang/String;

    .line 223
    .line 224
    iget-boolean v7, v0, Ls7/l;->b:Z

    .line 225
    .line 226
    iget-object v9, v0, Ls7/l;->k:LQ/k;

    .line 227
    .line 228
    iget v10, v0, Ls7/l;->x:I

    .line 229
    .line 230
    iget-wide v11, v0, Ls7/l;->y:J

    .line 231
    .line 232
    iget-object v14, v0, Ls7/l;->g:Loi/l;

    .line 233
    .line 234
    move-object/from16 v22, v1

    .line 235
    .line 236
    move-object/from16 v21, v3

    .line 237
    .line 238
    move-object/from16 v18, v6

    .line 239
    .line 240
    move/from16 v19, v7

    .line 241
    .line 242
    move-object/from16 v20, v9

    .line 243
    .line 244
    move/from16 v23, v10

    .line 245
    .line 246
    move-wide/from16 v24, v11

    .line 247
    .line 248
    move-object/from16 v26, v14

    .line 249
    .line 250
    invoke-direct/range {v17 .. v26}, Ls7/k;-><init>(Ljava/lang/String;ZLQ/k;LH0/h;Lw0/u5;IJLoi/l;)V

    .line 251
    .line 252
    .line 253
    move-object/from16 v1, v17

    .line 254
    .line 255
    const v3, 0x4c035c03    # 3.4435084E7f

    .line 256
    .line 257
    .line 258
    invoke-static {v3, v8, v1, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 259
    .line 260
    .line 261
    move-result-object v14

    .line 262
    const/high16 v17, 0x30000

    .line 263
    .line 264
    move-object/from16 v1, v18

    .line 265
    .line 266
    const/16 v18, 0x3c18

    .line 267
    .line 268
    const/4 v3, 0x0

    .line 269
    iget v8, v0, Ls7/l;->h:I

    .line 270
    .line 271
    const/4 v9, 0x0

    .line 272
    const/4 v10, 0x0

    .line 273
    const/4 v11, 0x0

    .line 274
    const/4 v12, 0x0

    .line 275
    move-object/from16 v6, v16

    .line 276
    .line 277
    const/16 v16, 0x0

    .line 278
    .line 279
    move-object v0, v1

    .line 280
    move-object/from16 v1, v26

    .line 281
    .line 282
    invoke-static/range {v0 .. v18}, Lb0/J;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;III)V

    .line 283
    .line 284
    .line 285
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 286
    .line 287
    return-object v0
.end method
