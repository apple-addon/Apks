.class public final Lׅ/vz0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Landroid/window/OnBackInvokedCallback;

.field public final B:Lkotlin/collections/ArrayDeque;

.field public X:Z

.field public А:Lׅ/v70;

.field public final В:Ljava/lang/Runnable;

.field public Х:Z

.field public х:Landroid/window/OnBackInvokedDispatcher;


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/vz0;->В:Ljava/lang/Runnable;

    .line 5
    .line 6
    new-instance p1, Lkotlin/collections/ArrayDeque;

    .line 7
    .line 8
    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/vz0;->B:Lkotlin/collections/ArrayDeque;

    .line 12
    .line 13
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v0, 0x21

    .line 16
    .line 17
    if-lt p1, v0, :cond_1

    .line 18
    .line 19
    const/16 v0, 0x22

    .line 20
    .line 21
    if-lt p1, v0, :cond_0

    .line 22
    .line 23
    new-instance p1, Lׅ/nz0;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p1, v0, p0}, Lׅ/nz0;-><init>(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lׅ/nz0;

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-direct {v0, v1, p0}, Lׅ/nz0;-><init>(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lׅ/oz0;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-direct {v1, p0, v2}, Lׅ/oz0;-><init>(Lׅ/vz0;I)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lׅ/oz0;

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    invoke-direct {v2, p0, v3}, Lׅ/oz0;-><init>(Lׅ/vz0;I)V

    .line 45
    .line 46
    .line 47
    sget-object v3, Lׅ/rz0;->В:Lׅ/rz0;

    .line 48
    .line 49
    invoke-virtual {v3, p1, v0, v1, v2}, Lׅ/rz0;->В(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance p1, Lׅ/oz0;

    .line 55
    .line 56
    const/4 v0, 0x2

    .line 57
    invoke-direct {p1, p0, v0}, Lׅ/oz0;-><init>(Lׅ/vz0;I)V

    .line 58
    .line 59
    .line 60
    sget-object v0, Lׅ/pz0;->В:Lׅ/pz0;

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Lׅ/pz0;->В(Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :goto_0
    iput-object p1, p0, Lׅ/vz0;->A:Landroid/window/OnBackInvokedCallback;

    .line 67
    .line 68
    :cond_1
    return-void
.end method


# virtual methods
.method public final B(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/vz0;->х:Landroid/window/OnBackInvokedDispatcher;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/vz0;->A:Landroid/window/OnBackInvokedCallback;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    sget-object v3, Lׅ/pz0;->В:Lׅ/pz0;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-boolean v4, p0, Lׅ/vz0;->Х:Z

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3, v0, v2, v1}, Lׅ/pz0;->B(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lׅ/vz0;->Х:Z

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    if-nez p1, :cond_1

    .line 26
    .line 27
    iget-boolean p1, p0, Lׅ/vz0;->Х:Z

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v3, v0, v1}, Lׅ/pz0;->А(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-boolean v2, p0, Lׅ/vz0;->Х:Z

    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/vz0;->X:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/vz0;->B:Lkotlin/collections/ArrayDeque;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v2}, Ljava/util/AbstractList;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lׅ/v70;

    .line 30
    .line 31
    iget-boolean v3, v3, Lׅ/v70;->В:Z

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    :cond_2
    :goto_0
    iput-boolean v1, p0, Lׅ/vz0;->X:Z

    .line 37
    .line 38
    if-eq v1, v0, :cond_3

    .line 39
    .line 40
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    .line 42
    const/16 v2, 0x21

    .line 43
    .line 44
    if-lt v0, v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lׅ/vz0;->B(Z)V

    .line 47
    .line 48
    .line 49
    :cond_3
    return-void
.end method

.method public final В()V
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/vz0;->А:Lׅ/v70;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/vz0;->B:Lkotlin/collections/ArrayDeque;

    .line 7
    .line 8
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->getSize()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {v0, v2}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    move-object v3, v2

    .line 27
    check-cast v3, Lׅ/v70;

    .line 28
    .line 29
    iget-boolean v3, v3, Lׅ/v70;->В:Z

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object v2, v1

    .line 35
    :goto_0
    move-object v0, v2

    .line 36
    check-cast v0, Lׅ/v70;

    .line 37
    .line 38
    :cond_2
    iput-object v1, p0, Lׅ/vz0;->А:Lׅ/v70;

    .line 39
    .line 40
    if-eqz v0, :cond_11

    .line 41
    .line 42
    iget-object v0, v0, Lׅ/v70;->A:Landroidx/fragment/app/A;

    .line 43
    .line 44
    const/4 v2, 0x3

    .line 45
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    const-string v4, "FragmentManager"

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v5, "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager "

    .line 56
    .line 57
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {v4, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object v3, v0, Landroidx/fragment/app/A;->у:Lׅ/v70;

    .line 71
    .line 72
    iget-object v5, v0, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    .line 73
    .line 74
    const/4 v6, 0x1

    .line 75
    iput-boolean v6, v0, Landroidx/fragment/app/A;->y:Z

    .line 76
    .line 77
    invoke-virtual {v0, v6}, Landroidx/fragment/app/A;->с(Z)Z

    .line 78
    .line 79
    .line 80
    const/4 v7, 0x0

    .line 81
    iput-boolean v7, v0, Landroidx/fragment/app/A;->y:Z

    .line 82
    .line 83
    iget-object v8, v0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 84
    .line 85
    if-eqz v8, :cond_d

    .line 86
    .line 87
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    if-nez v8, :cond_5

    .line 92
    .line 93
    new-instance v8, Ljava/util/LinkedHashSet;

    .line 94
    .line 95
    iget-object v9, v0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 96
    .line 97
    invoke-static {v9}, Landroidx/fragment/app/A;->g(Lׅ/cc;)Ljava/util/HashSet;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    invoke-direct {v8, v9}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    const/4 v10, 0x0

    .line 109
    :cond_4
    if-ge v10, v9, :cond_5

    .line 110
    .line 111
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    add-int/lit8 v10, v10, 0x1

    .line 116
    .line 117
    check-cast v11, Lׅ/z70;

    .line 118
    .line 119
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    :goto_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v13

    .line 127
    if-eqz v13, :cond_4

    .line 128
    .line 129
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v13

    .line 133
    check-cast v13, Landroidx/fragment/app/B;

    .line 134
    .line 135
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_5
    iget-object v5, v0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 140
    .line 141
    iget-object v5, v5, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    const/4 v9, 0x0

    .line 148
    :cond_6
    :goto_2
    if-ge v9, v8, :cond_7

    .line 149
    .line 150
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v10

    .line 154
    add-int/lit8 v9, v9, 0x1

    .line 155
    .line 156
    check-cast v10, Lׅ/l80;

    .line 157
    .line 158
    iget-object v10, v10, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 159
    .line 160
    if-eqz v10, :cond_6

    .line 161
    .line 162
    iput-boolean v7, v10, Landroidx/fragment/app/B;->G0:Z

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_7
    new-instance v5, Ljava/util/ArrayList;

    .line 166
    .line 167
    iget-object v8, v0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 168
    .line 169
    invoke-static {v8}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    invoke-direct {v5, v8}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v5, v7, v6}, Landroidx/fragment/app/A;->Х(Ljava/util/ArrayList;II)Ljava/util/HashSet;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    invoke-virtual {v5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    if-eqz v6, :cond_9

    .line 189
    .line 190
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    check-cast v6, Lׅ/du;

    .line 195
    .line 196
    iget-object v8, v6, Lׅ/du;->А:Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 199
    .line 200
    .line 201
    move-result v9

    .line 202
    if-eqz v9, :cond_8

    .line 203
    .line 204
    const-string v9, "SpecialEffectsController: Completing Back "

    .line 205
    .line 206
    invoke-static {v4, v9}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 207
    .line 208
    .line 209
    :cond_8
    invoke-virtual {v6, v8}, Lׅ/du;->Н(Ljava/util/List;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v6, v8}, Lׅ/du;->А(Ljava/util/List;)V

    .line 213
    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_9
    iget-object v5, v0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 217
    .line 218
    iget-object v5, v5, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 219
    .line 220
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    :cond_a
    :goto_4
    if-ge v7, v6, :cond_b

    .line 225
    .line 226
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    add-int/lit8 v7, v7, 0x1

    .line 231
    .line 232
    check-cast v8, Lׅ/l80;

    .line 233
    .line 234
    iget-object v8, v8, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 235
    .line 236
    if-eqz v8, :cond_a

    .line 237
    .line 238
    iget-object v9, v8, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 239
    .line 240
    if-nez v9, :cond_a

    .line 241
    .line 242
    invoke-virtual {v0, v8}, Landroidx/fragment/app/A;->X(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    invoke-virtual {v8}, Landroidx/fragment/app/х;->К()V

    .line 247
    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_b
    iput-object v1, v0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 251
    .line 252
    invoke-virtual {v0}, Landroidx/fragment/app/A;->T()V

    .line 253
    .line 254
    .line 255
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_c

    .line 260
    .line 261
    const-string v1, "Op is being set to null"

    .line 262
    .line 263
    invoke-static {v4, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 264
    .line 265
    .line 266
    new-instance v1, Ljava/lang/StringBuilder;

    .line 267
    .line 268
    const-string v2, "OnBackPressedCallback enabled="

    .line 269
    .line 270
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    iget-boolean v2, v3, Lׅ/v70;->В:Z

    .line 274
    .line 275
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    const-string v2, " for  FragmentManager "

    .line 279
    .line 280
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 291
    .line 292
    .line 293
    :cond_c
    return-void

    .line 294
    :cond_d
    iget-boolean v1, v3, Lׅ/v70;->В:Z

    .line 295
    .line 296
    if-eqz v1, :cond_f

    .line 297
    .line 298
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-eqz v1, :cond_e

    .line 303
    .line 304
    const-string v1, "Calling popBackStackImmediate via onBackPressed callback"

    .line 305
    .line 306
    invoke-static {v4, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 307
    .line 308
    .line 309
    :cond_e
    invoke-virtual {v0}, Landroidx/fragment/app/A;->v()Z

    .line 310
    .line 311
    .line 312
    return-void

    .line 313
    :cond_f
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-eqz v1, :cond_10

    .line 318
    .line 319
    const-string v1, "Calling onBackPressed via onBackPressed callback"

    .line 320
    .line 321
    invoke-static {v4, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 322
    .line 323
    .line 324
    :cond_10
    iget-object v0, v0, Landroidx/fragment/app/A;->X:Lׅ/vz0;

    .line 325
    .line 326
    invoke-virtual {v0}, Lׅ/vz0;->В()V

    .line 327
    .line 328
    .line 329
    return-void

    .line 330
    :cond_11
    iget-object v0, p0, Lׅ/vz0;->В:Ljava/lang/Runnable;

    .line 331
    .line 332
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 333
    .line 334
    .line 335
    return-void
.end method
