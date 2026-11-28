.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    check-cast v4, Lz0/n;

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, Lp1/o0;->p:Lz0/E1;

    .line 33
    .line 34
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    move-object v7, v1

    .line 39
    check-cast v7, Lp1/a1;

    .line 40
    .line 41
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 42
    .line 43
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 44
    .line 45
    const/4 v15, 0x0

    .line 46
    invoke-static {v1, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v4}, Lz0/n;->m()J

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-static {v11, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 67
    .line 68
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 72
    .line 73
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    const/4 v12, 0x0

    .line 78
    if-eqz v8, :cond_4

    .line 79
    .line 80
    invoke-interface {v4}, Lz0/n;->G()V

    .line 81
    .line 82
    .line 83
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_2

    .line 88
    .line 89
    invoke-interface {v4, v6}, Lz0/n;->H(Loi/a;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 94
    .line 95
    .line 96
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 97
    .line 98
    invoke-static {v1, v6, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 102
    .line 103
    invoke-static {v3, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 111
    .line 112
    invoke-static {v4, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 113
    .line 114
    .line 115
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 116
    .line 117
    invoke-static {v4, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 118
    .line 119
    .line 120
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 121
    .line 122
    invoke-static {v5, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    sget-object v1, LUa/X;->a:Lz0/T;

    .line 126
    .line 127
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    check-cast v2, LUa/c;

    .line 132
    .line 133
    iget-object v2, v2, LUa/c;->b:Loi/a;

    .line 134
    .line 135
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    check-cast v1, LUa/c;

    .line 140
    .line 141
    iget-object v1, v1, LUa/c;->c:Loi/a;

    .line 142
    .line 143
    const/4 v3, 0x0

    .line 144
    const/4 v5, 0x0

    .line 145
    const/4 v6, 0x4

    .line 146
    move-object/from16 v19, v2

    .line 147
    .line 148
    move-object v2, v1

    .line 149
    move-object/from16 v1, v19

    .line 150
    .line 151
    invoke-static/range {v1 .. v6}, LUa/X;->c(Loi/a;Loi/a;ZLz0/n;II)V

    .line 152
    .line 153
    .line 154
    new-instance v1, Ljava/util/ArrayList;

    .line 155
    .line 156
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 157
    .line 158
    .line 159
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/u0;

    .line 160
    .line 161
    move-object v6, v7

    .line 162
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 163
    .line 164
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->c:Lz0/t0;

    .line 165
    .line 166
    iget-object v9, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->a:Lz0/t0;

    .line 167
    .line 168
    iget-object v10, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->d:Lz0/t0;

    .line 169
    .line 170
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/collection/mediaapi/fragment/u0;-><init>(Lp1/a1;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 171
    .line 172
    .line 173
    move-object v2, v9

    .line 174
    const v3, 0x3b9c732d

    .line 175
    .line 176
    .line 177
    const/4 v6, 0x1

    .line 178
    invoke-static {v3, v6, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    const/high16 v3, 0x3f800000    # 1.0f

    .line 186
    .line 187
    invoke-static {v11, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    sget-wide v8, LV0/y;->h:J

    .line 192
    .line 193
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/w0;

    .line 194
    .line 195
    invoke-direct {v5, v7, v1, v10}, Lcom/apple/android/music/collection/mediaapi/fragment/w0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ljava/util/ArrayList;Lz0/t0;)V

    .line 196
    .line 197
    .line 198
    const v1, -0x33aa8a5

    .line 199
    .line 200
    .line 201
    invoke-static {v1, v6, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/x0;

    .line 206
    .line 207
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;->e:Lz0/t0;

    .line 208
    .line 209
    invoke-direct {v5, v7, v10, v0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/x0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 210
    .line 211
    .line 212
    const v0, 0x58d377e6

    .line 213
    .line 214
    .line 215
    invoke-static {v0, v6, v5, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    const v13, 0x30d80036

    .line 220
    .line 221
    .line 222
    const/16 v14, 0x13c

    .line 223
    .line 224
    move-object v0, v2

    .line 225
    const/4 v2, 0x0

    .line 226
    move-object v5, v0

    .line 227
    move-object v0, v3

    .line 228
    const/4 v3, 0x0

    .line 229
    move-object v7, v12

    .line 230
    move-object v12, v4

    .line 231
    const/4 v4, 0x0

    .line 232
    move-object v10, v5

    .line 233
    const/4 v5, 0x0

    .line 234
    move-object/from16 v16, v10

    .line 235
    .line 236
    const/4 v10, 0x0

    .line 237
    move/from16 v18, v6

    .line 238
    .line 239
    move-object/from16 v17, v7

    .line 240
    .line 241
    move-wide v6, v8

    .line 242
    invoke-static/range {v0 .. v14}, Lw0/P3;->a(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;IJJLS/k1;LH0/h;Lz0/n;II)V

    .line 243
    .line 244
    .line 245
    move-object v4, v12

    .line 246
    const v0, 0x3548fcd4

    .line 247
    .line 248
    .line 249
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    check-cast v0, Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_3

    .line 263
    .line 264
    const/4 v0, 0x1

    .line 265
    const/4 v7, 0x0

    .line 266
    invoke-static {v7, v4, v15, v0}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 267
    .line 268
    .line 269
    :cond_3
    invoke-interface {v4}, Lz0/n;->J()V

    .line 270
    .line 271
    .line 272
    invoke-interface {v4}, Lz0/n;->u()V

    .line 273
    .line 274
    .line 275
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    return-object v0

    .line 278
    :cond_4
    move-object v7, v12

    .line 279
    invoke-static {}, LNj/K;->g()V

    .line 280
    .line 281
    .line 282
    throw v7
.end method
