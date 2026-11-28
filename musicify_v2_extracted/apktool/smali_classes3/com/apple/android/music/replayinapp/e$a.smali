.class public final Lcom/apple/android/music/replayinapp/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/e;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/e$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
    check-cast v0, LS/b1;

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    check-cast v6, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v1, p3

    .line 10
    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const-string v2, "$this$Button"

    .line 18
    .line 19
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v1, 0x11

    .line 23
    .line 24
    const/16 v1, 0x10

    .line 25
    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v6}, Lz0/n;->j()Z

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
    invoke-interface {v6}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_6

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    .line 41
    .line 42
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    sget-object v2, LS/e;->a:LS/e$k;

    .line 45
    .line 46
    const/16 v3, 0x30

    .line 47
    .line 48
    invoke-static {v2, v0, v6, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {v6}, Lz0/n;->m()J

    .line 53
    .line 54
    .line 55
    move-result-wide v2

    .line 56
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 74
    .line 75
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    const/4 v7, 0x0

    .line 80
    if-eqz v5, :cond_8

    .line 81
    .line 82
    invoke-interface {v6}, Lz0/n;->G()V

    .line 83
    .line 84
    .line 85
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_2

    .line 90
    .line 91
    invoke-interface {v6, v4}, Lz0/n;->H(Loi/a;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 96
    .line 97
    .line 98
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 99
    .line 100
    invoke-static {v0, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 104
    .line 105
    invoke-static {v3, v0, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 113
    .line 114
    invoke-static {v6, v0, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 115
    .line 116
    .line 117
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 118
    .line 119
    invoke-static {v6, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 120
    .line 121
    .line 122
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 123
    .line 124
    invoke-static {v1, v0, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    move-object/from16 v0, p0

    .line 128
    .line 129
    iget-object v0, v0, Lcom/apple/android/music/replayinapp/e$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-eqz v1, :cond_3

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    goto :goto_2

    .line 142
    :cond_3
    move-object v1, v7

    .line 143
    :goto_2
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    if-eqz v2, :cond_4

    .line 148
    .line 149
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPeriod()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    goto :goto_3

    .line 154
    :cond_4
    move-object v2, v7

    .line 155
    :goto_3
    const-string v3, "all-time"

    .line 156
    .line 157
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_6

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    :cond_5
    :goto_4
    move-object v1, v7

    .line 168
    goto :goto_5

    .line 169
    :cond_6
    if-eqz v1, :cond_5

    .line 170
    .line 171
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->p(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    goto :goto_4

    .line 180
    :goto_5
    const v0, -0x530503bd

    .line 181
    .line 182
    .line 183
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 184
    .line 185
    .line 186
    if-eqz v1, :cond_7

    .line 187
    .line 188
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 189
    .line 190
    invoke-interface {v6, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Lbc/g;

    .line 195
    .line 196
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 197
    .line 198
    invoke-virtual {v0, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 199
    .line 200
    .line 201
    move-result-object v21

    .line 202
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 203
    .line 204
    invoke-interface {v6, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Lbc/a;

    .line 209
    .line 210
    iget-wide v3, v0, Lbc/a;->z:J

    .line 211
    .line 212
    const/16 v24, 0x0

    .line 213
    .line 214
    const v25, 0x1fffa

    .line 215
    .line 216
    .line 217
    const/4 v2, 0x0

    .line 218
    move-object/from16 v22, v6

    .line 219
    .line 220
    const-wide/16 v5, 0x0

    .line 221
    .line 222
    const/4 v7, 0x0

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v9, 0x0

    .line 225
    const-wide/16 v10, 0x0

    .line 226
    .line 227
    const/4 v12, 0x0

    .line 228
    const/4 v13, 0x0

    .line 229
    const-wide/16 v14, 0x0

    .line 230
    .line 231
    const/16 v16, 0x0

    .line 232
    .line 233
    const/16 v17, 0x0

    .line 234
    .line 235
    const/16 v18, 0x0

    .line 236
    .line 237
    const/16 v19, 0x0

    .line 238
    .line 239
    const/16 v20, 0x0

    .line 240
    .line 241
    const/16 v23, 0x0

    .line 242
    .line 243
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 244
    .line 245
    .line 246
    move-object/from16 v6, v22

    .line 247
    .line 248
    :cond_7
    invoke-interface {v6}, Lz0/n;->J()V

    .line 249
    .line 250
    .line 251
    const v0, 0x7f0804ca

    .line 252
    .line 253
    .line 254
    const/16 v1, 0x36

    .line 255
    .line 256
    invoke-static {v0, v6, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 261
    .line 262
    invoke-interface {v6, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    check-cast v0, Lbc/a;

    .line 267
    .line 268
    iget-wide v4, v0, Lbc/a;->z:J

    .line 269
    .line 270
    const/16 v7, 0x30

    .line 271
    .line 272
    const/4 v8, 0x4

    .line 273
    const/4 v2, 0x0

    .line 274
    const/4 v3, 0x0

    .line 275
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 276
    .line 277
    .line 278
    move-object/from16 v22, v6

    .line 279
    .line 280
    invoke-interface/range {v22 .. v22}, Lz0/n;->u()V

    .line 281
    .line 282
    .line 283
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 284
    .line 285
    return-object v0

    .line 286
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 287
    .line 288
    .line 289
    throw v7
.end method
