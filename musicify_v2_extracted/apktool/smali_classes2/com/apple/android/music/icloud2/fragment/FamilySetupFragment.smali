.class public final Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;
.super Lb9/Z;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0008\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;",
        "Lb9/Z;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;",
        "state",
        "",
        "shouldLeave",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic e:I


# instance fields
.field public final d:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lb9/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$e;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$e;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$f;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$f;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$e;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$g;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$g;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$h;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$h;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$i;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$i;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->d:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lb9/Z;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "getViewLifecycleOwner(...)"

    .line 14
    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$d;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$d;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-static {p1, v0, v0, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const v0, -0x535410e8

    .line 6
    .line 7
    .line 8
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->getState()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->getNavigateToFamilyInfo()LQj/x0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    const v4, -0x7ad5aad6

    .line 38
    .line 39
    .line 40
    invoke-interface {v7, v4}, Lz0/n;->P(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 52
    .line 53
    const/4 v14, 0x0

    .line 54
    if-nez v4, :cond_0

    .line 55
    .line 56
    if-ne v5, v13, :cond_1

    .line 57
    .line 58
    :cond_0
    new-instance v5, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$a;

    .line 59
    .line 60
    invoke-direct {v5, v2, v14}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;Lkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v7, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    check-cast v5, Loi/p;

    .line 67
    .line 68
    invoke-interface {v7}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    invoke-static {v3, v5, v7}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    const v4, -0x7ad593ec

    .line 84
    .line 85
    .line 86
    invoke-interface {v7, v4}, Lz0/n;->P(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v7, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    or-int/2addr v4, v5

    .line 98
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-nez v4, :cond_2

    .line 103
    .line 104
    if-ne v5, v13, :cond_3

    .line 105
    .line 106
    :cond_2
    new-instance v5, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$b;

    .line 107
    .line 108
    invoke-direct {v5, v2, v1, v14}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v7, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    check-cast v5, Loi/p;

    .line 115
    .line 116
    invoke-interface {v7}, Lz0/n;->J()V

    .line 117
    .line 118
    .line 119
    invoke-static {v3, v5, v7}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 123
    .line 124
    const/high16 v15, 0x3f800000    # 1.0f

    .line 125
    .line 126
    invoke-static {v1, v15}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    sget-object v4, LO0/c$a;->a:LO0/e;

    .line 131
    .line 132
    const/4 v5, 0x0

    .line 133
    invoke-static {v4, v5}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-interface {v7}, Lz0/n;->m()J

    .line 138
    .line 139
    .line 140
    move-result-wide v8

    .line 141
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    invoke-static {v3, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 154
    .line 155
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 159
    .line 160
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    if-eqz v10, :cond_c

    .line 165
    .line 166
    invoke-interface {v7}, Lz0/n;->G()V

    .line 167
    .line 168
    .line 169
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 170
    .line 171
    .line 172
    move-result v10

    .line 173
    if-eqz v10, :cond_4

    .line 174
    .line 175
    invoke-interface {v7, v9}, Lz0/n;->H(Loi/a;)V

    .line 176
    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_4
    invoke-interface {v7}, Lz0/n;->r()V

    .line 180
    .line 181
    .line 182
    :goto_0
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 183
    .line 184
    invoke-static {v4, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 185
    .line 186
    .line 187
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 188
    .line 189
    invoke-static {v8, v4, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 197
    .line 198
    invoke-static {v7, v6, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 199
    .line 200
    .line 201
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 202
    .line 203
    invoke-static {v7, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 204
    .line 205
    .line 206
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 207
    .line 208
    invoke-static {v3, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 209
    .line 210
    .line 211
    invoke-static {v7}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    invoke-static {v1, v15}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    const/4 v14, 0x0

    .line 220
    const/4 v5, 0x6

    .line 221
    invoke-static {v12, v3, v14, v5}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v12

    .line 225
    invoke-static {v7}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    const/4 v15, 0x1

    .line 230
    invoke-static {v12, v5, v15, v15}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 231
    .line 232
    .line 233
    move-result-object v18

    .line 234
    sget-object v5, LSb/v;->a:LSb/v;

    .line 235
    .line 236
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    const/16 v5, 0x30

    .line 240
    .line 241
    invoke-static {v14, v7, v5, v15}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 242
    .line 243
    .line 244
    move-result-object v12

    .line 245
    const/16 v21, 0x0

    .line 246
    .line 247
    iget v12, v12, LS/T0;->e:F

    .line 248
    .line 249
    const/16 v19, 0x0

    .line 250
    .line 251
    const/16 v20, 0x0

    .line 252
    .line 253
    const/16 v23, 0x7

    .line 254
    .line 255
    move/from16 v22, v12

    .line 256
    .line 257
    invoke-static/range {v18 .. v23}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    sget-object v15, LO0/c$a;->n:LO0/e$a;

    .line 262
    .line 263
    sget-object v14, LS/e;->c:LS/e$l;

    .line 264
    .line 265
    invoke-static {v14, v15, v7, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    invoke-interface {v7}, Lz0/n;->m()J

    .line 270
    .line 271
    .line 272
    move-result-wide v14

    .line 273
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 274
    .line 275
    .line 276
    move-result v14

    .line 277
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 278
    .line 279
    .line 280
    move-result-object v15

    .line 281
    invoke-static {v12, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 282
    .line 283
    .line 284
    move-result-object v12

    .line 285
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 286
    .line 287
    .line 288
    move-result-object v20

    .line 289
    if-eqz v20, :cond_b

    .line 290
    .line 291
    invoke-interface {v7}, Lz0/n;->G()V

    .line 292
    .line 293
    .line 294
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 295
    .line 296
    .line 297
    move-result v20

    .line 298
    if-eqz v20, :cond_5

    .line 299
    .line 300
    invoke-interface {v7, v9}, Lz0/n;->H(Loi/a;)V

    .line 301
    .line 302
    .line 303
    goto :goto_1

    .line 304
    :cond_5
    invoke-interface {v7}, Lz0/n;->r()V

    .line 305
    .line 306
    .line 307
    :goto_1
    invoke-static {v5, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    invoke-static {v15, v4, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 311
    .line 312
    .line 313
    invoke-static {v14, v7, v8, v7, v6}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 314
    .line 315
    .line 316
    invoke-static {v12, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 317
    .line 318
    .line 319
    const/high16 v4, 0x3f800000    # 1.0f

    .line 320
    .line 321
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    const v4, 0x3f8ccccd    # 1.1f

    .line 326
    .line 327
    .line 328
    const/4 v6, 0x0

    .line 329
    invoke-static {v5, v4, v6}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    const v4, 0x7f080493

    .line 334
    .line 335
    .line 336
    const/4 v8, 0x6

    .line 337
    invoke-static {v4, v7, v8}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    sget-object v7, Lm1/k$a;->a:Lm1/k$a$a;

    .line 342
    .line 343
    const/4 v8, 0x0

    .line 344
    const/4 v9, 0x0

    .line 345
    move-object v10, v3

    .line 346
    move-object v3, v4

    .line 347
    const/4 v4, 0x0

    .line 348
    move/from16 v16, v6

    .line 349
    .line 350
    const/4 v6, 0x0

    .line 351
    const/16 v11, 0x61b8

    .line 352
    .line 353
    const/16 v12, 0x68

    .line 354
    .line 355
    move-object v14, v10

    .line 356
    move-object/from16 v10, p1

    .line 357
    .line 358
    invoke-static/range {v3 .. v12}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 359
    .line 360
    .line 361
    move-object v7, v10

    .line 362
    const v3, 0x7f14054f

    .line 363
    .line 364
    .line 365
    invoke-static {v7, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    sget-object v10, LRb/n;->e:Lz0/E1;

    .line 370
    .line 371
    invoke-interface {v7, v10}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v4

    .line 375
    check-cast v4, Lbc/g;

    .line 376
    .line 377
    iget-object v4, v4, Lbc/g;->d:Lg8/a;

    .line 378
    .line 379
    const v11, 0x7f0703c3

    .line 380
    .line 381
    .line 382
    invoke-static {v7, v11}, LE1/M;->f(Lz0/n;I)F

    .line 383
    .line 384
    .line 385
    move-result v6

    .line 386
    const/4 v8, 0x0

    .line 387
    const/4 v9, 0x4

    .line 388
    const/4 v5, 0x0

    .line 389
    invoke-static/range {v3 .. v9}, Lb9/U;->a(Ljava/lang/String;Lg8/a;LO0/i$a;FLz0/n;II)V

    .line 390
    .line 391
    .line 392
    const v3, 0x7f14043d

    .line 393
    .line 394
    .line 395
    invoke-static {v7, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    invoke-interface {v7, v10}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    check-cast v4, Lbc/g;

    .line 404
    .line 405
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 406
    .line 407
    const/4 v8, 0x0

    .line 408
    const/16 v9, 0xc

    .line 409
    .line 410
    const/4 v5, 0x0

    .line 411
    const/4 v6, 0x0

    .line 412
    invoke-static/range {v3 .. v9}, Lb9/U;->a(Ljava/lang/String;Lg8/a;LO0/i$a;FLz0/n;II)V

    .line 413
    .line 414
    .line 415
    const v3, 0x7f140571

    .line 416
    .line 417
    .line 418
    invoke-static {v7, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    invoke-interface {v7, v10}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    check-cast v4, Lbc/g;

    .line 427
    .line 428
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 429
    .line 430
    const/4 v8, 0x0

    .line 431
    const/16 v9, 0xc

    .line 432
    .line 433
    const/4 v5, 0x0

    .line 434
    const/4 v6, 0x0

    .line 435
    invoke-static/range {v3 .. v9}, Lb9/U;->a(Ljava/lang/String;Lg8/a;LO0/i$a;FLz0/n;II)V

    .line 436
    .line 437
    .line 438
    invoke-static {v7, v11}, LE1/M;->f(Lz0/n;I)F

    .line 439
    .line 440
    .line 441
    move-result v3

    .line 442
    invoke-static {v1, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    invoke-static {v3, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 447
    .line 448
    .line 449
    const/high16 v4, 0x3f800000    # 1.0f

    .line 450
    .line 451
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 452
    .line 453
    .line 454
    move-result-object v3

    .line 455
    invoke-static {v7, v11}, LE1/M;->f(Lz0/n;I)F

    .line 456
    .line 457
    .line 458
    move-result v5

    .line 459
    const/4 v6, 0x2

    .line 460
    const/4 v8, 0x0

    .line 461
    invoke-static {v3, v5, v8, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 462
    .line 463
    .line 464
    move-result-object v5

    .line 465
    const v3, 0x7f140399

    .line 466
    .line 467
    .line 468
    invoke-static {v7, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    sget-object v9, LRb/n;->d:Lz0/E1;

    .line 473
    .line 474
    invoke-interface {v7, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v10

    .line 478
    check-cast v10, Lbc/a;

    .line 479
    .line 480
    move-object v12, v5

    .line 481
    iget-wide v4, v10, Lbc/a;->J:J

    .line 482
    .line 483
    invoke-interface {v7, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v10

    .line 487
    check-cast v10, Lbc/a;

    .line 488
    .line 489
    move-object v15, v9

    .line 490
    iget-wide v8, v10, Lbc/a;->K:J

    .line 491
    .line 492
    const v10, -0x57d31768

    .line 493
    .line 494
    .line 495
    invoke-interface {v7, v10}, Lz0/n;->P(I)V

    .line 496
    .line 497
    .line 498
    invoke-interface {v7, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v10

    .line 502
    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    move-result v17

    .line 506
    or-int v10, v10, v17

    .line 507
    .line 508
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v6

    .line 512
    if-nez v10, :cond_6

    .line 513
    .line 514
    if-ne v6, v13, :cond_7

    .line 515
    .line 516
    :cond_6
    new-instance v6, Lb9/Q;

    .line 517
    .line 518
    invoke-direct {v6, v2, v0}, Lb9/Q;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;Lz0/t0;)V

    .line 519
    .line 520
    .line 521
    invoke-interface {v7, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 522
    .line 523
    .line 524
    :cond_7
    check-cast v6, Loi/a;

    .line 525
    .line 526
    invoke-interface {v7}, Lz0/n;->J()V

    .line 527
    .line 528
    .line 529
    move v10, v11

    .line 530
    const/4 v11, 0x0

    .line 531
    move-wide v7, v8

    .line 532
    move-wide/from16 v26, v4

    .line 533
    .line 534
    move v4, v10

    .line 535
    move-wide/from16 v9, v26

    .line 536
    .line 537
    move-object v5, v12

    .line 538
    const/4 v12, 0x0

    .line 539
    move/from16 v20, v4

    .line 540
    .line 541
    move-object v4, v6

    .line 542
    const/4 v6, 0x0

    .line 543
    move-object/from16 v21, v14

    .line 544
    .line 545
    const/high16 v14, 0xc00000

    .line 546
    .line 547
    move-object/from16 v22, v15

    .line 548
    .line 549
    const/16 v15, 0x48

    .line 550
    .line 551
    move-object/from16 v23, v0

    .line 552
    .line 553
    move-object/from16 v16, v13

    .line 554
    .line 555
    move-object/from16 v24, v21

    .line 556
    .line 557
    move-object/from16 v25, v22

    .line 558
    .line 559
    const/high16 v0, 0x3f800000    # 1.0f

    .line 560
    .line 561
    move-object/from16 v13, p1

    .line 562
    .line 563
    invoke-static/range {v3 .. v15}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 564
    .line 565
    .line 566
    move-object v7, v13

    .line 567
    const v3, 0x7f07050d

    .line 568
    .line 569
    .line 570
    invoke-static {v7, v3}, LE1/M;->f(Lz0/n;I)F

    .line 571
    .line 572
    .line 573
    move-result v3

    .line 574
    invoke-static {v1, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 575
    .line 576
    .line 577
    move-result-object v3

    .line 578
    invoke-static {v3, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 579
    .line 580
    .line 581
    invoke-static {v1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    const v4, 0x7f0703c3

    .line 586
    .line 587
    .line 588
    invoke-static {v7, v4}, LE1/M;->f(Lz0/n;I)F

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    const/4 v3, 0x2

    .line 593
    const/4 v8, 0x0

    .line 594
    invoke-static {v0, v1, v8, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 595
    .line 596
    .line 597
    move-result-object v8

    .line 598
    const v0, 0x7f1405ce

    .line 599
    .line 600
    .line 601
    invoke-static {v7, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v9

    .line 605
    move-object/from16 v15, v25

    .line 606
    .line 607
    invoke-interface {v7, v15}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    check-cast v0, Lbc/a;

    .line 612
    .line 613
    iget-wide v10, v0, Lbc/a;->J:J

    .line 614
    .line 615
    const v0, -0x57d2ac98

    .line 616
    .line 617
    .line 618
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 619
    .line 620
    .line 621
    invoke-interface {v7, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 622
    .line 623
    .line 624
    move-result v0

    .line 625
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v1

    .line 629
    if-nez v0, :cond_8

    .line 630
    .line 631
    move-object/from16 v0, v16

    .line 632
    .line 633
    if-ne v1, v0, :cond_9

    .line 634
    .line 635
    :cond_8
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$c;

    .line 636
    .line 637
    const-string v5, "showLearnMore()V"

    .line 638
    .line 639
    const/4 v6, 0x0

    .line 640
    const/4 v1, 0x0

    .line 641
    const-class v3, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 642
    .line 643
    const-string v4, "showLearnMore"

    .line 644
    .line 645
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 646
    .line 647
    .line 648
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 649
    .line 650
    .line 651
    move-object v1, v0

    .line 652
    :cond_9
    check-cast v1, Lvi/g;

    .line 653
    .line 654
    invoke-interface {v7}, Lz0/n;->J()V

    .line 655
    .line 656
    .line 657
    check-cast v1, Loi/a;

    .line 658
    .line 659
    move-object v2, v8

    .line 660
    const/4 v8, 0x0

    .line 661
    move-object v0, v9

    .line 662
    const/4 v9, 0x0

    .line 663
    const/4 v3, 0x0

    .line 664
    const-wide/16 v6, 0x0

    .line 665
    .line 666
    move-wide v4, v10

    .line 667
    const/4 v11, 0x0

    .line 668
    const/16 v12, 0xe8

    .line 669
    .line 670
    move-object/from16 v10, p1

    .line 671
    .line 672
    invoke-static/range {v0 .. v12}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 673
    .line 674
    .line 675
    move-object v7, v10

    .line 676
    invoke-interface {v7}, Lz0/n;->u()V

    .line 677
    .line 678
    .line 679
    const v0, 0x79655067

    .line 680
    .line 681
    .line 682
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 683
    .line 684
    .line 685
    invoke-interface/range {v23 .. v23}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    move-result-object v0

    .line 689
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 690
    .line 691
    iget-boolean v0, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->b:Z

    .line 692
    .line 693
    if-eqz v0, :cond_a

    .line 694
    .line 695
    const/4 v0, 0x0

    .line 696
    const/4 v1, 0x1

    .line 697
    const/4 v6, 0x0

    .line 698
    invoke-static {v0, v7, v6, v1}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 699
    .line 700
    .line 701
    :cond_a
    invoke-interface {v7}, Lz0/n;->J()V

    .line 702
    .line 703
    .line 704
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 705
    .line 706
    move-object/from16 v14, v24

    .line 707
    .line 708
    invoke-virtual {v0, v14}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    sget-object v1, Lb9/F;->a:LH0/h;

    .line 713
    .line 714
    const/16 v2, 0x38

    .line 715
    .line 716
    invoke-static {v0, v1, v7, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 717
    .line 718
    .line 719
    invoke-interface {v7}, Lz0/n;->u()V

    .line 720
    .line 721
    .line 722
    invoke-interface {v7}, Lz0/n;->J()V

    .line 723
    .line 724
    .line 725
    return-void

    .line 726
    :cond_b
    const/4 v0, 0x0

    .line 727
    invoke-static {}, LNj/K;->g()V

    .line 728
    .line 729
    .line 730
    throw v0

    .line 731
    :cond_c
    move-object v0, v14

    .line 732
    invoke-static {}, LNj/K;->g()V

    .line 733
    .line 734
    .line 735
    throw v0
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 7

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->onRequestFailed()V

    .line 11
    .line 12
    .line 13
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/a$b;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/ui/modal/V;

    .line 18
    .line 19
    check-cast p1, Lcom/apple/android/music/common/viewmodel/a$b;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/ui/modal/V$b;

    .line 22
    .line 23
    const v2, 0x7f1407a7

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "getString(...)"

    .line 31
    .line 32
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v3, LSa/o;

    .line 36
    .line 37
    const/4 v4, 0x3

    .line 38
    invoke-direct {v3, p0, v4}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    const/4 v4, 0x2

    .line 42
    invoke-direct {v0, v2, v3, v4}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    iget-object v3, p1, Lcom/apple/android/music/common/viewmodel/a$b;->b:Ljava/lang/String;

    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    iget-object v2, p1, Lcom/apple/android/music/common/viewmodel/a$b;->a:Ljava/lang/String;

    .line 53
    .line 54
    const/16 v6, 0x38

    .line 55
    .line 56
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final v1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 3

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->onRequestFailed()V

    .line 11
    .line 12
    .line 13
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/a$h;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    check-cast p1, Lcom/apple/android/music/common/viewmodel/a$h;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iget-object p1, p1, Lcom/apple/android/music/common/viewmodel/a$h;->a:LY8/a;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, LY8/a;->c()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v1, v0

    .line 30
    :goto_0
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, LY8/a;->b()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_1
    new-instance p1, LBa/k0;

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-direct {p1, v2}, LBa/k0;-><init>(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1, v0, p1}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public final x1()Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->d:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final y1()V
    .locals 11

    .line 1
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LO4/L;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    const v4, 0x7f0a03d1

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x1

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, -0x1

    .line 15
    move v8, v7

    .line 16
    move v9, v7

    .line 17
    move v10, v7

    .line 18
    invoke-direct/range {v1 .. v10}, LO4/L;-><init>(ZZIZZIIII)V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    move-object v3, v1

    .line 24
    const v1, 0x7f0a03cc

    .line 25
    .line 26
    .line 27
    const/16 v5, 0xa

    .line 28
    .line 29
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
