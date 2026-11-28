.class public final Lcom/apple/android/music/ui/modal/L0;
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
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lxh/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/Q<",
            "Lcom/apple/android/music/ui/modal/u0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:J

.field public final synthetic d:LH0/h;

.field public final synthetic e:F

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Lxh/Q;JLH0/h;FLoi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/L0;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/L0;->b:Lxh/Q;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/ui/modal/L0;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/L0;->d:LH0/h;

    .line 11
    .line 12
    iput p6, p0, Lcom/apple/android/music/ui/modal/L0;->e:F

    .line 13
    .line 14
    iput-object p7, p0, Lcom/apple/android/music/ui/modal/L0;->f:Loi/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v2, v2, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 33
    .line 34
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroid/view/View;

    .line 39
    .line 40
    const v3, 0x6139ff57

    .line 41
    .line 42
    .line 43
    invoke-interface {v1, v3}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 55
    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    if-ne v4, v5, :cond_3

    .line 59
    .line 60
    :cond_2
    new-instance v4, LR4/i;

    .line 61
    .line 62
    const/16 v3, 0x9

    .line 63
    .line 64
    invoke-direct {v4, v2, v3}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    check-cast v4, Loi/l;

    .line 71
    .line 72
    invoke-interface {v1}, Lz0/n;->J()V

    .line 73
    .line 74
    .line 75
    invoke-static {v2, v4, v1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 76
    .line 77
    .line 78
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 79
    .line 80
    const/high16 v3, 0x3f800000    # 1.0f

    .line 81
    .line 82
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 87
    .line 88
    const/4 v7, 0x0

    .line 89
    invoke-static {v6, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-interface {v1}, Lz0/n;->m()J

    .line 94
    .line 95
    .line 96
    move-result-wide v8

    .line 97
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-static {v4, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 110
    .line 111
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 115
    .line 116
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 117
    .line 118
    .line 119
    move-result-object v11

    .line 120
    if-eqz v11, :cond_6

    .line 121
    .line 122
    invoke-interface {v1}, Lz0/n;->G()V

    .line 123
    .line 124
    .line 125
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 126
    .line 127
    .line 128
    move-result v11

    .line 129
    if-eqz v11, :cond_4

    .line 130
    .line 131
    invoke-interface {v1, v10}, Lz0/n;->H(Loi/a;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_4
    invoke-interface {v1}, Lz0/n;->r()V

    .line 136
    .line 137
    .line 138
    :goto_1
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 139
    .line 140
    invoke-static {v6, v10, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 144
    .line 145
    invoke-static {v9, v6, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 153
    .line 154
    invoke-static {v1, v6, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 155
    .line 156
    .line 157
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 158
    .line 159
    invoke-static {v1, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 160
    .line 161
    .line 162
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 163
    .line 164
    invoke-static {v4, v6, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v2, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    sget-object v3, Lw0/A;->a:Lw0/A;

    .line 172
    .line 173
    invoke-static {v1}, Lw0/A;->b(Lz0/n;)J

    .line 174
    .line 175
    .line 176
    move-result-wide v3

    .line 177
    sget-object v6, LV0/a0;->a:LV0/a0$a;

    .line 178
    .line 179
    invoke-static {v2, v3, v4, v6}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    const v2, 0x228455a6

    .line 184
    .line 185
    .line 186
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    if-ne v2, v5, :cond_5

    .line 194
    .line 195
    invoke-static {v1}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    :cond_5
    move-object v9, v2

    .line 200
    check-cast v9, LQ/k;

    .line 201
    .line 202
    invoke-interface {v1}, Lz0/n;->J()V

    .line 203
    .line 204
    .line 205
    const/4 v11, 0x0

    .line 206
    const/16 v14, 0x1c

    .line 207
    .line 208
    const/4 v10, 0x0

    .line 209
    const/4 v12, 0x0

    .line 210
    iget-object v13, v0, Lcom/apple/android/music/ui/modal/L0;->a:Loi/a;

    .line 211
    .line 212
    invoke-static/range {v8 .. v14}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-static {v2, v1, v7}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 217
    .line 218
    .line 219
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/L0;->b:Lxh/Q;

    .line 220
    .line 221
    invoke-static {v2, v1}, Lxh/N;->d(Lxh/Q;Lz0/n;)Lxh/P;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    sget-wide v15, LV0/y;->h:J

    .line 226
    .line 227
    new-instance v3, Lcom/apple/android/music/ui/modal/J0;

    .line 228
    .line 229
    iget-object v4, v0, Lcom/apple/android/music/ui/modal/L0;->d:LH0/h;

    .line 230
    .line 231
    iget v5, v0, Lcom/apple/android/music/ui/modal/L0;->e:F

    .line 232
    .line 233
    iget-object v6, v0, Lcom/apple/android/music/ui/modal/L0;->f:Loi/a;

    .line 234
    .line 235
    invoke-direct {v3, v4, v5, v6}, Lcom/apple/android/music/ui/modal/J0;-><init>(LH0/h;FLoi/a;)V

    .line 236
    .line 237
    .line 238
    const v4, -0x33f1f1c0    # -3.723904E7f

    .line 239
    .line 240
    .line 241
    const/4 v5, 0x1

    .line 242
    invoke-static {v4, v5, v3, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    sget-object v11, Lcom/apple/android/music/ui/modal/T;->a:LH0/h;

    .line 247
    .line 248
    sget-object v19, Lcom/apple/android/music/ui/modal/T;->b:LH0/h;

    .line 249
    .line 250
    const v22, 0x30c00

    .line 251
    .line 252
    .line 253
    const/16 v23, 0x5ddc

    .line 254
    .line 255
    move-object v4, v2

    .line 256
    const/4 v2, 0x0

    .line 257
    move-object/from16 v20, v1

    .line 258
    .line 259
    move-object v1, v3

    .line 260
    const/4 v3, 0x0

    .line 261
    move-object v5, v4

    .line 262
    const/4 v4, 0x0

    .line 263
    iget-wide v6, v0, Lcom/apple/android/music/ui/modal/L0;->c:J

    .line 264
    .line 265
    move-object v0, v5

    .line 266
    move-wide v5, v6

    .line 267
    const-wide/16 v7, 0x0

    .line 268
    .line 269
    const/4 v9, 0x0

    .line 270
    const/4 v10, 0x0

    .line 271
    const/4 v12, 0x0

    .line 272
    const/4 v13, 0x0

    .line 273
    const/4 v14, 0x0

    .line 274
    const-wide/16 v17, 0x0

    .line 275
    .line 276
    const v21, 0x30000030

    .line 277
    .line 278
    .line 279
    invoke-static/range {v0 .. v23}, Lxh/N;->a(Lxh/P;LH0/h;LO0/i;FLV0/f0;JJFFLH0/h;ZLH0/h;LH0/h;JJLH0/h;Lz0/n;III)V

    .line 280
    .line 281
    .line 282
    invoke-interface/range {v20 .. v20}, Lz0/n;->u()V

    .line 283
    .line 284
    .line 285
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 286
    .line 287
    return-object v0

    .line 288
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 289
    .line 290
    .line 291
    const/4 v0, 0x0

    .line 292
    throw v0
.end method
