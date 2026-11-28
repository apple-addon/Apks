.class public final Lcom/apple/android/music/ui/modal/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/g1;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LS/A;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v2, p3

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const-string v3, "$this$ModalBottomSheet"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v2, 0x11

    .line 23
    .line 24
    const/16 v2, 0x10

    .line 25
    .line 26
    if-ne v0, v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 41
    .line 42
    const/high16 v3, 0x3f800000    # 1.0f

    .line 43
    .line 44
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 49
    .line 50
    invoke-interface {v1, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Lbc/l;

    .line 55
    .line 56
    iget v5, v5, Lbc/l;->b:F

    .line 57
    .line 58
    const/4 v6, 0x2

    .line 59
    const/4 v7, 0x0

    .line 60
    invoke-static {v4, v5, v7, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-static {v1}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    const/4 v6, 0x1

    .line 69
    invoke-static {v4, v5, v6, v6}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    sget-object v5, LS/e;->c:LS/e$l;

    .line 74
    .line 75
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 76
    .line 77
    const/4 v7, 0x0

    .line 78
    invoke-static {v5, v6, v1, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-interface {v1}, Lz0/n;->m()J

    .line 83
    .line 84
    .line 85
    move-result-wide v6

    .line 86
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-static {v4, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 99
    .line 100
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 104
    .line 105
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    if-eqz v9, :cond_3

    .line 110
    .line 111
    invoke-interface {v1}, Lz0/n;->G()V

    .line 112
    .line 113
    .line 114
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_2

    .line 119
    .line 120
    invoke-interface {v1, v8}, Lz0/n;->H(Loi/a;)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_2
    invoke-interface {v1}, Lz0/n;->r()V

    .line 125
    .line 126
    .line 127
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 128
    .line 129
    invoke-static {v5, v8, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 133
    .line 134
    invoke-static {v7, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 142
    .line 143
    invoke-static {v1, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 144
    .line 145
    .line 146
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 147
    .line 148
    invoke-static {v1, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 149
    .line 150
    .line 151
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 152
    .line 153
    invoke-static {v4, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    int-to-float v2, v2

    .line 157
    sget-object v4, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 158
    .line 159
    invoke-static {v1}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    iget-object v4, v4, LS/w1;->e:LS/b;

    .line 164
    .line 165
    invoke-static {v4, v1}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    invoke-virtual {v4}, LS/m0;->a()F

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    const v5, -0x6e8d7c6c

    .line 174
    .line 175
    .line 176
    invoke-interface {v1, v5}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v1}, Lz0/n;->J()V

    .line 180
    .line 181
    .line 182
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 183
    .line 184
    invoke-interface {v1, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    check-cast v5, Lbc/g;

    .line 189
    .line 190
    iget-object v5, v5, Lbc/g;->l:Lg8/a;

    .line 191
    .line 192
    invoke-virtual {v5, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 193
    .line 194
    .line 195
    move-result-object v21

    .line 196
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 197
    .line 198
    invoke-interface {v1, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    check-cast v5, Lbc/a;

    .line 203
    .line 204
    iget-wide v5, v5, Lbc/a;->z:J

    .line 205
    .line 206
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    add-float v11, v2, v4

    .line 211
    .line 212
    const/4 v8, 0x0

    .line 213
    const/4 v12, 0x7

    .line 214
    const/4 v9, 0x0

    .line 215
    const/4 v10, 0x0

    .line 216
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    const/16 v24, 0x0

    .line 221
    .line 222
    const v25, 0x1fff8

    .line 223
    .line 224
    .line 225
    move-object/from16 v0, p0

    .line 226
    .line 227
    iget-object v0, v0, Lcom/apple/android/music/ui/modal/g1;->a:Ljava/lang/String;

    .line 228
    .line 229
    move-wide v3, v5

    .line 230
    const-wide/16 v5, 0x0

    .line 231
    .line 232
    const/4 v7, 0x0

    .line 233
    const/4 v8, 0x0

    .line 234
    const/4 v9, 0x0

    .line 235
    const-wide/16 v10, 0x0

    .line 236
    .line 237
    const/4 v12, 0x0

    .line 238
    const/4 v13, 0x0

    .line 239
    const-wide/16 v14, 0x0

    .line 240
    .line 241
    const/16 v16, 0x0

    .line 242
    .line 243
    const/16 v17, 0x0

    .line 244
    .line 245
    const/16 v18, 0x0

    .line 246
    .line 247
    const/16 v19, 0x0

    .line 248
    .line 249
    const/16 v20, 0x0

    .line 250
    .line 251
    const/16 v23, 0x0

    .line 252
    .line 253
    move-object/from16 v22, v1

    .line 254
    .line 255
    move-object v1, v0

    .line 256
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 257
    .line 258
    .line 259
    invoke-interface/range {v22 .. v22}, Lz0/n;->u()V

    .line 260
    .line 261
    .line 262
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 263
    .line 264
    return-object v0

    .line 265
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 266
    .line 267
    .line 268
    const/4 v0, 0x0

    .line 269
    throw v0
.end method
