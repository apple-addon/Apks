.class public final Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;
.super Lb9/d0;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;",
        "Lb9/d0;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;",
        "state",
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
.field public static final synthetic g:I


# instance fields
.field public final e:Landroidx/lifecycle/d0;

.field public final f:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lb9/d0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$g;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$g;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$h;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$h;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$g;)V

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
    const-class v2, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$i;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$i;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$j;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$j;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$k;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$k;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->f:Lz0/C0;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance v0, LJ4/Y;

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    invoke-direct {v0, p0, v1}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    const-string p0, "requestkey_verifyCVV"

    .line 24
    .line 25
    invoke-virtual {p1, p0, p2, v0}, Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    const v0, 0x70c41504

    .line 6
    .line 7
    .line 8
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->getState()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v0, 0x65c60b52

    .line 24
    .line 25
    .line 26
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 34
    .line 35
    if-ne v0, v6, :cond_0

    .line 36
    .line 37
    new-instance v0, LT0/A;

    .line 38
    .line 39
    invoke-direct {v0}, LT0/A;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {v9, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    move-object v3, v0

    .line 46
    check-cast v3, LT0/A;

    .line 47
    .line 48
    invoke-interface {v9}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lp1/o0;->p:Lz0/E1;

    .line 52
    .line 53
    invoke-interface {v9, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    move-object v4, v0

    .line 58
    check-cast v4, Lp1/a1;

    .line 59
    .line 60
    new-instance v0, Li/e;

    .line 61
    .line 62
    invoke-direct {v0}, Li/a;-><init>()V

    .line 63
    .line 64
    .line 65
    const v5, 0x65c62950

    .line 66
    .line 67
    .line 68
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v9, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    if-nez v5, :cond_1

    .line 80
    .line 81
    if-ne v7, v6, :cond_2

    .line 82
    .line 83
    :cond_1
    new-instance v7, LK/P;

    .line 84
    .line 85
    const/4 v5, 0x2

    .line 86
    invoke-direct {v7, v1, v5}, LK/P;-><init>(Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v9, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    check-cast v7, Loi/l;

    .line 93
    .line 94
    invoke-interface {v9}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    invoke-static {v0, v7, v9}, LW/K;->g(Li/e;Loi/l;Lz0/n;)Lf/j;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    const v7, 0x65c63700

    .line 104
    .line 105
    .line 106
    invoke-interface {v9, v7}, Lz0/n;->P(I)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v9, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    or-int/2addr v7, v8

    .line 118
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    const/4 v12, 0x0

    .line 123
    if-nez v7, :cond_3

    .line 124
    .line 125
    if-ne v8, v6, :cond_4

    .line 126
    .line 127
    :cond_3
    new-instance v8, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;

    .line 128
    .line 129
    invoke-direct {v8, v1, v0, v12}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lf/j;Lkotlin/coroutines/Continuation;)V

    .line 130
    .line 131
    .line 132
    invoke-interface {v9, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_4
    check-cast v8, Loi/p;

    .line 136
    .line 137
    invoke-interface {v9}, Lz0/n;->J()V

    .line 138
    .line 139
    .line 140
    invoke-static {v5, v8, v9}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 148
    .line 149
    iget-boolean v0, v0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 150
    .line 151
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    const v0, 0x65c6ed71

    .line 156
    .line 157
    .line 158
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v9, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    invoke-interface {v9, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    or-int/2addr v0, v5

    .line 170
    invoke-interface {v9, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    or-int/2addr v0, v5

    .line 175
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    if-nez v0, :cond_6

    .line 180
    .line 181
    if-ne v5, v6, :cond_5

    .line 182
    .line 183
    goto :goto_0

    .line 184
    :cond_5
    move-object v8, v2

    .line 185
    move-object v10, v3

    .line 186
    goto :goto_1

    .line 187
    :cond_6
    :goto_0
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;

    .line 188
    .line 189
    const/4 v5, 0x0

    .line 190
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lz0/t0;LT0/A;Lp1/a1;Lkotlin/coroutines/Continuation;)V

    .line 191
    .line 192
    .line 193
    move-object v8, v2

    .line 194
    move-object v10, v3

    .line 195
    invoke-interface {v9, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    move-object v5, v0

    .line 199
    :goto_1
    check-cast v5, Loi/p;

    .line 200
    .line 201
    invoke-interface {v9}, Lz0/n;->J()V

    .line 202
    .line 203
    .line 204
    invoke-static {v7, v5, v9}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    check-cast v0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 212
    .line 213
    const v2, 0x65c75ac7

    .line 214
    .line 215
    .line 216
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 217
    .line 218
    .line 219
    invoke-interface {v9, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    if-nez v0, :cond_8

    .line 228
    .line 229
    if-ne v2, v6, :cond_7

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_7
    move-object v14, v1

    .line 233
    goto :goto_3

    .line 234
    :cond_8
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    move-object v11, v0

    .line 243
    check-cast v11, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 244
    .line 245
    new-instance v13, Lb9/a;

    .line 246
    .line 247
    const/4 v0, 0x0

    .line 248
    invoke-direct {v13, v1, v0}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 249
    .line 250
    .line 251
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$e;

    .line 252
    .line 253
    const-string v5, "onCreateChildAccountClicked()V"

    .line 254
    .line 255
    const/4 v6, 0x0

    .line 256
    const/4 v1, 0x0

    .line 257
    const-class v3, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 258
    .line 259
    const-string v4, "onCreateChildAccountClicked"

    .line 260
    .line 261
    move-object/from16 v2, p0

    .line 262
    .line 263
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 264
    .line 265
    .line 266
    move-object v14, v2

    .line 267
    invoke-virtual {v7, v11, v13, v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->getPreferenceItems(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;Loi/l;Loi/a;)Ljava/util/List;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-interface {v9, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :goto_3
    move-object v0, v2

    .line 275
    check-cast v0, Ljava/util/List;

    .line 276
    .line 277
    invoke-interface {v9}, Lz0/n;->J()V

    .line 278
    .line 279
    .line 280
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 281
    .line 282
    const/high16 v2, 0x3f800000    # 1.0f

    .line 283
    .line 284
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 289
    .line 290
    const/4 v13, 0x0

    .line 291
    invoke-static {v2, v13}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-interface {v9}, Lz0/n;->m()J

    .line 296
    .line 297
    .line 298
    move-result-wide v3

    .line 299
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 312
    .line 313
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 314
    .line 315
    .line 316
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 317
    .line 318
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    if-eqz v6, :cond_c

    .line 323
    .line 324
    invoke-interface {v9}, Lz0/n;->G()V

    .line 325
    .line 326
    .line 327
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 328
    .line 329
    .line 330
    move-result v6

    .line 331
    if-eqz v6, :cond_9

    .line 332
    .line 333
    invoke-interface {v9, v5}, Lz0/n;->H(Loi/a;)V

    .line 334
    .line 335
    .line 336
    goto :goto_4

    .line 337
    :cond_9
    invoke-interface {v9}, Lz0/n;->r()V

    .line 338
    .line 339
    .line 340
    :goto_4
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 341
    .line 342
    invoke-static {v2, v5, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 343
    .line 344
    .line 345
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 346
    .line 347
    invoke-static {v4, v2, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 355
    .line 356
    invoke-static {v9, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 357
    .line 358
    .line 359
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 360
    .line 361
    invoke-static {v9, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 362
    .line 363
    .line 364
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 365
    .line 366
    invoke-static {v1, v2, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v14}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->getSettingsManager()Lja/E0;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    const v2, 0x7f140178

    .line 378
    .line 379
    .line 380
    invoke-static {v9, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;

    .line 385
    .line 386
    invoke-direct {v2, v10, v14, v8}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$c;-><init>(LT0/A;Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lz0/t0;)V

    .line 387
    .line 388
    .line 389
    const v3, 0x4a0491e3    # 2172024.8f

    .line 390
    .line 391
    .line 392
    const/4 v15, 0x1

    .line 393
    invoke-static {v3, v15, v2, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 394
    .line 395
    .line 396
    move-result-object v7

    .line 397
    const v2, 0x47d72724

    .line 398
    .line 399
    .line 400
    invoke-interface {v9, v2}, Lz0/n;->P(I)V

    .line 401
    .line 402
    .line 403
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    check-cast v2, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 408
    .line 409
    iget-object v3, v2, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 410
    .line 411
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 412
    .line 413
    .line 414
    move-result v3

    .line 415
    if-lez v3, :cond_a

    .line 416
    .line 417
    iget-boolean v3, v2, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->d:Z

    .line 418
    .line 419
    if-nez v3, :cond_a

    .line 420
    .line 421
    iget-object v2, v2, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->b:Ljava/util/List;

    .line 422
    .line 423
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 424
    .line 425
    .line 426
    move-result v2

    .line 427
    if-eqz v2, :cond_a

    .line 428
    .line 429
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$d;

    .line 430
    .line 431
    invoke-direct {v2, v8}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$d;-><init>(Lz0/t0;)V

    .line 432
    .line 433
    .line 434
    const v3, -0x48253d39

    .line 435
    .line 436
    .line 437
    invoke-static {v3, v15, v2, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    move-object v8, v2

    .line 442
    goto :goto_5

    .line 443
    :cond_a
    move-object v8, v12

    .line 444
    :goto_5
    invoke-interface {v9}, Lz0/n;->J()V

    .line 445
    .line 446
    .line 447
    const/4 v5, 0x0

    .line 448
    const/4 v6, 0x0

    .line 449
    const/4 v2, 0x0

    .line 450
    const/4 v3, 0x0

    .line 451
    const/high16 v10, 0xc00000

    .line 452
    .line 453
    const/16 v11, 0x6c

    .line 454
    .line 455
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 456
    .line 457
    .line 458
    const v0, 0x47d7579b

    .line 459
    .line 460
    .line 461
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 462
    .line 463
    .line 464
    iget-object v0, v14, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->f:Lz0/C0;

    .line 465
    .line 466
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    check-cast v0, Ljava/lang/Boolean;

    .line 471
    .line 472
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-eqz v0, :cond_b

    .line 477
    .line 478
    invoke-static {v12, v9, v13, v15}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 479
    .line 480
    .line 481
    :cond_b
    invoke-interface {v9}, Lz0/n;->J()V

    .line 482
    .line 483
    .line 484
    invoke-interface {v9}, Lz0/n;->u()V

    .line 485
    .line 486
    .line 487
    invoke-interface {v9}, Lz0/n;->J()V

    .line 488
    .line 489
    .line 490
    return-void

    .line 491
    :cond_c
    invoke-static {}, LNj/K;->g()V

    .line 492
    .line 493
    .line 494
    throw v12
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 2

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->f:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final v1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->f:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final y1(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->f:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "getViewLifecycleOwner(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$f;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x3

    .line 41
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final z1()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/utils/G;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method
