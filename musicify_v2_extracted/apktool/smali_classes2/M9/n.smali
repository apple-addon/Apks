.class public final LM9/n;
.super Landroidx/navigation/fragment/FragmentNavigator;
.source "MusicApp"


# annotations
.annotation runtime LO4/S$b;
    value = "fragment"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM9/n$a;,
        LM9/n$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LM9/n;",
        "Landroidx/navigation/fragment/FragmentNavigator;",
        "a",
        "b",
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


# instance fields
.field public final i:Landroid/content/Context;

.field public final j:Landroidx/fragment/app/G;

.field public final k:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/fragment/app/G;)V
    .locals 1

    .line 1
    const v0, 0x7f0a0834

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, v0}, Landroidx/navigation/fragment/FragmentNavigator;-><init>(Landroid/content/Context;Landroidx/fragment/app/G;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LM9/n;->i:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p2, p0, LM9/n;->j:Landroidx/fragment/app/G;

    .line 10
    .line 11
    iput v0, p0, LM9/n;->k:I

    .line 12
    .line 13
    return-void
.end method

.method public static o(LM9/n;Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Landroidx/navigation/fragment/FragmentNavigator;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lyi/y;

    .line 13
    .line 14
    iget-object v0, v0, Lyi/y;->c:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lyi/y$a;

    .line 21
    .line 22
    invoke-virtual {v0}, Lyi/y$a;->a()Ljava/util/Collection;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/Iterable;

    .line 27
    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/4 v3, 0x1

    .line 42
    const/4 v4, 0x0

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    move-object v5, v2

    .line 50
    check-cast v5, Lyi/p;

    .line 51
    .line 52
    invoke-virtual {v5}, Lyi/p;->r()LEi/b;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-interface {v6}, LEi/a;->O()LEi/X;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    if-eqz v6, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    move v3, v4

    .line 64
    :goto_1
    if-nez v3, :cond_0

    .line 65
    .line 66
    instance-of v3, v5, Lvi/g;

    .line 67
    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    const/4 v2, 0x0

    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    move-object v5, v1

    .line 90
    check-cast v5, Lvi/g;

    .line 91
    .line 92
    invoke-interface {v5}, Lvi/c;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const-string v6, "addPendingOps"

    .line 97
    .line 98
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-eqz v5, :cond_3

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    move-object v1, v2

    .line 106
    :goto_2
    check-cast v1, Lvi/g;

    .line 107
    .line 108
    if-eqz v1, :cond_5

    .line 109
    .line 110
    invoke-static {v1}, Lxi/a;->b(Lvi/c;)V

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_5
    move-object v1, v2

    .line 115
    :goto_3
    if-eqz v1, :cond_6

    .line 116
    .line 117
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    filled-new-array {p0, p1, v0, v2}, [Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-interface {v1, p0}, Lvi/c;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    :cond_6
    if-nez v2, :cond_7

    .line 137
    .line 138
    new-instance p0, Ljava/lang/ReflectiveOperationException;

    .line 139
    .line 140
    invoke-direct {p0}, Ljava/lang/ReflectiveOperationException;-><init>()V

    .line 141
    .line 142
    .line 143
    :cond_7
    return-void
.end method


# virtual methods
.method public final d(Ljava/util/List;LO4/L;LO4/S$a;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LO4/s;",
            ">;",
            "LO4/L;",
            "LO4/S$a;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    instance-of v3, v2, LM9/n$a;

    .line 8
    .line 9
    if-eqz v3, :cond_1e

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, LM9/n$a;

    .line 13
    .line 14
    iget-object v4, v3, LM9/n$a;->a:LM9/n$b;

    .line 15
    .line 16
    sget-object v5, LM9/n$b;->REPLACE:LM9/n$b;

    .line 17
    .line 18
    if-ne v4, v5, :cond_0

    .line 19
    .line 20
    goto/16 :goto_12

    .line 21
    .line 22
    :cond_0
    iget-object v4, v0, LM9/n;->j:Landroidx/fragment/app/G;

    .line 23
    .line 24
    invoke-virtual {v4}, Landroidx/fragment/app/G;->Q()Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    goto/16 :goto_11

    .line 31
    .line 32
    :cond_1
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-eqz v6, :cond_1d

    .line 41
    .line 42
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    check-cast v6, LO4/s;

    .line 47
    .line 48
    invoke-virtual {v0}, LO4/S;->b()LO4/U;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    iget-object v7, v7, LO4/U;->e:LQj/l0;

    .line 53
    .line 54
    iget-object v7, v7, LQj/l0;->a:LQj/j0;

    .line 55
    .line 56
    invoke-interface {v7}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    check-cast v7, Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    const/4 v8, 0x1

    .line 67
    const/4 v10, 0x0

    .line 68
    if-eqz v1, :cond_b

    .line 69
    .line 70
    if-nez v7, :cond_b

    .line 71
    .line 72
    iget-boolean v11, v1, LO4/L;->b:Z

    .line 73
    .line 74
    if-eqz v11, :cond_b

    .line 75
    .line 76
    sget-object v11, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 77
    .line 78
    const-class v12, Landroidx/navigation/fragment/FragmentNavigator;

    .line 79
    .line 80
    invoke-virtual {v11, v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    check-cast v11, Lyi/y;

    .line 85
    .line 86
    iget-object v11, v11, Lyi/y;->c:Ljava/lang/Object;

    .line 87
    .line 88
    invoke-interface {v11}, Lai/k;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    check-cast v11, Lyi/y$a;

    .line 93
    .line 94
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    sget-object v12, Lyi/y$a;->n:[Lvi/l;

    .line 98
    .line 99
    const/16 v13, 0xd

    .line 100
    .line 101
    aget-object v12, v12, v13

    .line 102
    .line 103
    iget-object v11, v11, Lyi/y$a;->l:Lyi/j0$a;

    .line 104
    .line 105
    invoke-virtual {v11}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v11

    .line 109
    const-string v12, "getValue(...)"

    .line 110
    .line 111
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    check-cast v11, Ljava/util/Collection;

    .line 115
    .line 116
    check-cast v11, Ljava/lang/Iterable;

    .line 117
    .line 118
    new-instance v12, Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    :cond_2
    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v13

    .line 131
    if-eqz v13, :cond_4

    .line 132
    .line 133
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    move-object v14, v13

    .line 138
    check-cast v14, Lyi/p;

    .line 139
    .line 140
    invoke-virtual {v14}, Lyi/p;->r()LEi/b;

    .line 141
    .line 142
    .line 143
    move-result-object v15

    .line 144
    invoke-interface {v15}, LEi/a;->O()LEi/X;

    .line 145
    .line 146
    .line 147
    move-result-object v15

    .line 148
    if-eqz v15, :cond_3

    .line 149
    .line 150
    move v15, v8

    .line 151
    goto :goto_2

    .line 152
    :cond_3
    move v15, v10

    .line 153
    :goto_2
    if-nez v15, :cond_2

    .line 154
    .line 155
    instance-of v14, v14, Lvi/n;

    .line 156
    .line 157
    if-eqz v14, :cond_2

    .line 158
    .line 159
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_4
    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    :cond_5
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    .line 169
    .line 170
    move-result v12

    .line 171
    if-eqz v12, :cond_6

    .line 172
    .line 173
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v12

    .line 177
    move-object v13, v12

    .line 178
    check-cast v13, Lvi/n;

    .line 179
    .line 180
    invoke-interface {v13}, Lvi/c;->getName()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    const-string v14, "savedIds"

    .line 185
    .line 186
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v13

    .line 190
    if-eqz v13, :cond_5

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_6
    const/4 v12, 0x0

    .line 194
    :goto_3
    check-cast v12, Lvi/n;

    .line 195
    .line 196
    if-eqz v12, :cond_7

    .line 197
    .line 198
    invoke-static {v12}, Lxi/a;->b(Lvi/c;)V

    .line 199
    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_7
    const/4 v12, 0x0

    .line 203
    :goto_4
    if-eqz v12, :cond_8

    .line 204
    .line 205
    invoke-interface {v12, v0}, Lvi/n;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v11

    .line 209
    goto :goto_5

    .line 210
    :cond_8
    const/4 v11, 0x0

    .line 211
    :goto_5
    invoke-static {v11}, Lkotlin/jvm/internal/J;->g(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    if-eqz v12, :cond_9

    .line 216
    .line 217
    check-cast v11, Ljava/util/Set;

    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_9
    const/4 v11, 0x0

    .line 221
    :goto_6
    if-nez v11, :cond_a

    .line 222
    .line 223
    new-instance v11, Ljava/lang/ReflectiveOperationException;

    .line 224
    .line 225
    invoke-direct {v11}, Ljava/lang/ReflectiveOperationException;-><init>()V

    .line 226
    .line 227
    .line 228
    new-instance v11, Ljava/util/LinkedHashSet;

    .line 229
    .line 230
    invoke-direct {v11}, Ljava/util/LinkedHashSet;-><init>()V

    .line 231
    .line 232
    .line 233
    :cond_a
    iget-object v12, v6, LO4/s;->f:Ljava/lang/String;

    .line 234
    .line 235
    invoke-interface {v11, v12}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v11

    .line 239
    if-eqz v11, :cond_b

    .line 240
    .line 241
    new-instance v7, Landroidx/fragment/app/G$s;

    .line 242
    .line 243
    iget-object v8, v6, LO4/s;->f:Ljava/lang/String;

    .line 244
    .line 245
    invoke-direct {v7, v4, v8}, Landroidx/fragment/app/G$s;-><init>(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v4, v7, v10}, Landroidx/fragment/app/G;->w(Landroidx/fragment/app/G$q;Z)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0}, LO4/S;->b()LO4/U;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    invoke-virtual {v7, v6}, LO4/U;->i(LO4/s;)V

    .line 256
    .line 257
    .line 258
    goto/16 :goto_0

    .line 259
    .line 260
    :cond_b
    iget-object v11, v6, LO4/s;->b:LO4/G;

    .line 261
    .line 262
    const-string v12, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination"

    .line 263
    .line 264
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    check-cast v11, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 268
    .line 269
    iget-object v12, v6, LO4/s;->h:LR4/c;

    .line 270
    .line 271
    invoke-virtual {v12}, LR4/c;->a()Landroid/os/Bundle;

    .line 272
    .line 273
    .line 274
    move-result-object v12

    .line 275
    invoke-virtual {v11}, Landroidx/navigation/fragment/FragmentNavigator$a;->u()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v11

    .line 279
    invoke-virtual {v11, v10}, Ljava/lang/String;->charAt(I)C

    .line 280
    .line 281
    .line 282
    move-result v13

    .line 283
    const/16 v14, 0x2e

    .line 284
    .line 285
    iget-object v15, v0, LM9/n;->i:Landroid/content/Context;

    .line 286
    .line 287
    if-ne v13, v14, :cond_c

    .line 288
    .line 289
    invoke-virtual {v15}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v13

    .line 293
    invoke-static {v13, v11}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v11

    .line 297
    :cond_c
    invoke-virtual {v4}, Landroidx/fragment/app/G;->K()Landroidx/fragment/app/x;

    .line 298
    .line 299
    .line 300
    move-result-object v13

    .line 301
    invoke-virtual {v15}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v13, v11}, Landroidx/fragment/app/x;->a(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 305
    .line 306
    .line 307
    move-result-object v11

    .line 308
    const-string v13, "instantiate(...)"

    .line 309
    .line 310
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v11, v12}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 314
    .line 315
    .line 316
    new-instance v12, Landroidx/fragment/app/a;

    .line 317
    .line 318
    invoke-direct {v12, v4}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 319
    .line 320
    .line 321
    const/4 v13, -0x1

    .line 322
    if-eqz v1, :cond_d

    .line 323
    .line 324
    iget v14, v1, LO4/L;->f:I

    .line 325
    .line 326
    goto :goto_7

    .line 327
    :cond_d
    move v14, v13

    .line 328
    :goto_7
    if-eqz v1, :cond_e

    .line 329
    .line 330
    iget v15, v1, LO4/L;->g:I

    .line 331
    .line 332
    goto :goto_8

    .line 333
    :cond_e
    move v15, v13

    .line 334
    :goto_8
    const/16 p1, 0x0

    .line 335
    .line 336
    if-eqz v1, :cond_f

    .line 337
    .line 338
    iget v9, v1, LO4/L;->h:I

    .line 339
    .line 340
    goto :goto_9

    .line 341
    :cond_f
    move v9, v13

    .line 342
    :goto_9
    if-eqz v1, :cond_10

    .line 343
    .line 344
    iget v10, v1, LO4/L;->i:I

    .line 345
    .line 346
    goto :goto_a

    .line 347
    :cond_10
    move v10, v13

    .line 348
    :goto_a
    if-ne v14, v13, :cond_11

    .line 349
    .line 350
    if-ne v15, v13, :cond_11

    .line 351
    .line 352
    if-ne v9, v13, :cond_11

    .line 353
    .line 354
    if-eq v10, v13, :cond_16

    .line 355
    .line 356
    :cond_11
    if-eq v14, v13, :cond_12

    .line 357
    .line 358
    goto :goto_b

    .line 359
    :cond_12
    const/4 v14, 0x0

    .line 360
    :goto_b
    if-eq v15, v13, :cond_13

    .line 361
    .line 362
    goto :goto_c

    .line 363
    :cond_13
    const/4 v15, 0x0

    .line 364
    :goto_c
    if-eq v9, v13, :cond_14

    .line 365
    .line 366
    goto :goto_d

    .line 367
    :cond_14
    const/4 v9, 0x0

    .line 368
    :goto_d
    if-eq v10, v13, :cond_15

    .line 369
    .line 370
    goto :goto_e

    .line 371
    :cond_15
    const/4 v10, 0x0

    .line 372
    :goto_e
    iput v14, v12, Landroidx/fragment/app/S;->b:I

    .line 373
    .line 374
    iput v15, v12, Landroidx/fragment/app/S;->c:I

    .line 375
    .line 376
    iput v9, v12, Landroidx/fragment/app/S;->d:I

    .line 377
    .line 378
    iput v10, v12, Landroidx/fragment/app/S;->e:I

    .line 379
    .line 380
    :cond_16
    iget-object v9, v6, LO4/s;->f:Ljava/lang/String;

    .line 381
    .line 382
    iget v10, v0, LM9/n;->k:I

    .line 383
    .line 384
    if-eqz v2, :cond_19

    .line 385
    .line 386
    iget-object v13, v3, LM9/n$a;->a:LM9/n$b;

    .line 387
    .line 388
    sget-object v14, LM9/n$b;->REPLACE:LM9/n$b;

    .line 389
    .line 390
    if-ne v13, v14, :cond_17

    .line 391
    .line 392
    goto :goto_f

    .line 393
    :cond_17
    iget-object v13, v4, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 394
    .line 395
    if-eqz v13, :cond_18

    .line 396
    .line 397
    sget-object v14, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 398
    .line 399
    invoke-virtual {v12, v13, v14}, Landroidx/fragment/app/a;->n(Landroidx/fragment/app/o;Landroidx/lifecycle/u$b;)Landroidx/fragment/app/a;

    .line 400
    .line 401
    .line 402
    :cond_18
    invoke-virtual {v12, v10, v11, v9, v8}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 403
    .line 404
    .line 405
    goto :goto_10

    .line 406
    :cond_19
    :goto_f
    invoke-virtual {v12, v10, v11, v9}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    :goto_10
    invoke-virtual {v12, v11}, Landroidx/fragment/app/a;->o(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 410
    .line 411
    .line 412
    iput-boolean v8, v12, Landroidx/fragment/app/S;->p:Z

    .line 413
    .line 414
    if-nez v7, :cond_1b

    .line 415
    .line 416
    invoke-virtual {v0}, LO4/S;->b()LO4/U;

    .line 417
    .line 418
    .line 419
    move-result-object v7

    .line 420
    iget-object v7, v7, LO4/U;->e:LQj/l0;

    .line 421
    .line 422
    iget-object v7, v7, LQj/l0;->a:LQj/j0;

    .line 423
    .line 424
    invoke-interface {v7}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v7

    .line 428
    check-cast v7, Ljava/util/List;

    .line 429
    .line 430
    invoke-static {v7}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v7

    .line 434
    check-cast v7, LO4/s;

    .line 435
    .line 436
    if-eqz v7, :cond_1a

    .line 437
    .line 438
    iget-object v7, v7, LO4/s;->f:Ljava/lang/String;

    .line 439
    .line 440
    invoke-static {v0, v7}, LM9/n;->o(LM9/n;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    :cond_1a
    invoke-static {v0, v9}, LM9/n;->o(LM9/n;Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v12, v9}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    :cond_1b
    instance-of v7, v2, Landroidx/navigation/fragment/FragmentNavigator$b;

    .line 450
    .line 451
    if-nez v7, :cond_1c

    .line 452
    .line 453
    const/4 v7, 0x0

    .line 454
    invoke-virtual {v12, v7}, Landroidx/fragment/app/a;->h(Z)I

    .line 455
    .line 456
    .line 457
    invoke-virtual {v6}, LO4/s;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    invoke-virtual {v0}, LO4/S;->b()LO4/U;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    invoke-virtual {v7, v6}, LO4/U;->i(LO4/s;)V

    .line 465
    .line 466
    .line 467
    goto/16 :goto_0

    .line 468
    .line 469
    :cond_1c
    move-object v0, v2

    .line 470
    check-cast v0, Landroidx/navigation/fragment/FragmentNavigator$b;

    .line 471
    .line 472
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 473
    .line 474
    .line 475
    invoke-static/range {p1 .. p1}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    .line 476
    .line 477
    .line 478
    throw p1

    .line 479
    :cond_1d
    :goto_11
    return-void

    .line 480
    :cond_1e
    :goto_12
    invoke-super/range {p0 .. p3}, Landroidx/navigation/fragment/FragmentNavigator;->d(Ljava/util/List;LO4/L;LO4/S$a;)V

    .line 481
    .line 482
    .line 483
    return-void
.end method
