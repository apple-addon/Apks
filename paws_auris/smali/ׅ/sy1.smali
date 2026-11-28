.class public final Lׅ/sy1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public H:C

.field public K:Ljava/lang/CharSequence;

.field public O:Z

.field public P:C

.field public X:Z

.field public a:Ljava/lang/CharSequence;

.field public b:Ljava/lang/CharSequence;

.field public c:Ljava/lang/String;

.field public d:Landroid/content/res/ColorStateList;

.field public e:Landroid/graphics/PorterDuff$Mode;

.field public final synthetic f:Lׅ/ty1;

.field public o:I

.field public p:I

.field public x:Z

.field public y:I

.field public А:I

.field public final В:Landroid/view/Menu;

.field public К:Ljava/lang/CharSequence;

.field public Н:I

.field public О:Z

.field public Р:I

.field public С:Ljava/lang/String;

.field public Х:Z

.field public о:Z

.field public р:I

.field public с:Lׅ/ut0;

.field public у:I

.field public х:I


# direct methods
.method public constructor <init>(Lׅ/ty1;Landroid/view/Menu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/sy1;->f:Lׅ/ty1;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lׅ/sy1;->d:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/sy1;->e:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/sy1;->В:Landroid/view/Menu;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lׅ/sy1;->B:I

    .line 15
    .line 16
    iput p1, p0, Lׅ/sy1;->А:I

    .line 17
    .line 18
    iput p1, p0, Lׅ/sy1;->A:I

    .line 19
    .line 20
    iput p1, p0, Lׅ/sy1;->х:I

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lׅ/sy1;->Х:Z

    .line 24
    .line 25
    iput-boolean p1, p0, Lׅ/sy1;->X:Z

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/MenuItem;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/sy1;->f:Lׅ/ty1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ty1;->А:Landroid/content/Context;

    .line 4
    .line 5
    iget-boolean v2, p0, Lׅ/sy1;->О:Z

    .line 6
    .line 7
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-boolean v3, p0, Lׅ/sy1;->O:Z

    .line 12
    .line 13
    invoke-interface {v2, v3}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-boolean v3, p0, Lׅ/sy1;->о:Z

    .line 18
    .line 19
    invoke-interface {v2, v3}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget v3, p0, Lׅ/sy1;->p:I

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    if-lt v3, v5, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v3, 0x0

    .line 32
    :goto_0
    invoke-interface {v2, v3}, Landroid/view/MenuItem;->setCheckable(Z)Landroid/view/MenuItem;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v3, p0, Lׅ/sy1;->K:Ljava/lang/CharSequence;

    .line 37
    .line 38
    invoke-interface {v2, v3}, Landroid/view/MenuItem;->setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget v3, p0, Lׅ/sy1;->Н:I

    .line 43
    .line 44
    invoke-interface {v2, v3}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 45
    .line 46
    .line 47
    iget v2, p0, Lׅ/sy1;->o:I

    .line 48
    .line 49
    if-ltz v2, :cond_1

    .line 50
    .line 51
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object v2, p0, Lׅ/sy1;->c:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    invoke-virtual {v1}, Landroid/content/Context;->isRestricted()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_3

    .line 63
    .line 64
    new-instance v2, Lׅ/ry1;

    .line 65
    .line 66
    iget-object v3, v0, Lׅ/ty1;->A:Ljava/lang/Object;

    .line 67
    .line 68
    if-nez v3, :cond_2

    .line 69
    .line 70
    invoke-static {v1}, Lׅ/ty1;->В(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, v0, Lׅ/ty1;->A:Ljava/lang/Object;

    .line 75
    .line 76
    :cond_2
    iget-object v1, v0, Lׅ/ty1;->A:Ljava/lang/Object;

    .line 77
    .line 78
    iget-object v3, p0, Lׅ/sy1;->c:Ljava/lang/String;

    .line 79
    .line 80
    invoke-direct {v2}, Lׅ/ry1;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object v1, v2, Lׅ/ry1;->B:Ljava/lang/Object;

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :try_start_0
    sget-object v6, Lׅ/ry1;->A:[Ljava/lang/Class;

    .line 90
    .line 91
    invoke-virtual {v1, v3, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    iput-object v6, v2, Lׅ/ry1;->А:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :catch_0
    move-exception p1

    .line 102
    new-instance v0, Landroid/view/InflateException;

    .line 103
    .line 104
    const-string v2, "Couldn\'t resolve menu item onClick handler "

    .line 105
    .line 106
    const-string v4, " in class "

    .line 107
    .line 108
    invoke-static {v2, v3, v4}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-direct {v0, v1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 127
    .line 128
    .line 129
    throw v0

    .line 130
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 131
    .line 132
    const-string v0, "The android:onClick attribute cannot be used within a restricted context"

    .line 133
    .line 134
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p1

    .line 138
    :cond_4
    :goto_1
    iget v1, p0, Lׅ/sy1;->p:I

    .line 139
    .line 140
    const/4 v2, 0x2

    .line 141
    if-lt v1, v2, :cond_7

    .line 142
    .line 143
    instance-of v1, p1, Lׅ/tt0;

    .line 144
    .line 145
    if-eqz v1, :cond_5

    .line 146
    .line 147
    move-object v1, p1

    .line 148
    check-cast v1, Lׅ/tt0;

    .line 149
    .line 150
    iget v2, v1, Lׅ/tt0;->f:I

    .line 151
    .line 152
    and-int/lit8 v2, v2, -0x5

    .line 153
    .line 154
    or-int/lit8 v2, v2, 0x4

    .line 155
    .line 156
    iput v2, v1, Lׅ/tt0;->f:I

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_5
    instance-of v1, p1, Lׅ/xt0;

    .line 160
    .line 161
    if-eqz v1, :cond_7

    .line 162
    .line 163
    move-object v1, p1

    .line 164
    check-cast v1, Lׅ/xt0;

    .line 165
    .line 166
    iget-object v2, v1, Lׅ/xt0;->X:Lׅ/tt0;

    .line 167
    .line 168
    :try_start_1
    iget-object v3, v1, Lׅ/xt0;->x:Ljava/lang/reflect/Method;

    .line 169
    .line 170
    if-nez v3, :cond_6

    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    const-string v6, "setExclusiveCheckable"

    .line 177
    .line 178
    new-array v7, v5, [Ljava/lang/Class;

    .line 179
    .line 180
    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 181
    .line 182
    aput-object v8, v7, v4

    .line 183
    .line 184
    invoke-virtual {v3, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    iput-object v3, v1, Lׅ/xt0;->x:Ljava/lang/reflect/Method;

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :catch_1
    move-exception v1

    .line 192
    goto :goto_3

    .line 193
    :cond_6
    :goto_2
    iget-object v1, v1, Lׅ/xt0;->x:Ljava/lang/reflect/Method;

    .line 194
    .line 195
    new-array v3, v5, [Ljava/lang/Object;

    .line 196
    .line 197
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 198
    .line 199
    aput-object v6, v3, v4

    .line 200
    .line 201
    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 202
    .line 203
    .line 204
    goto :goto_4

    .line 205
    :goto_3
    const-string v2, "MenuItemWrapper"

    .line 206
    .line 207
    const-string v3, "Error while calling setExclusiveCheckable"

    .line 208
    .line 209
    invoke-static {v2, v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 210
    .line 211
    .line 212
    :cond_7
    :goto_4
    iget-object v1, p0, Lׅ/sy1;->С:Ljava/lang/String;

    .line 213
    .line 214
    if-eqz v1, :cond_8

    .line 215
    .line 216
    sget-object v2, Lׅ/ty1;->х:[Ljava/lang/Class;

    .line 217
    .line 218
    iget-object v0, v0, Lׅ/ty1;->В:[Ljava/lang/Object;

    .line 219
    .line 220
    invoke-virtual {p0, v1, v2, v0}, Lׅ/sy1;->В(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Landroid/view/View;

    .line 225
    .line 226
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    .line 227
    .line 228
    .line 229
    const/4 v4, 0x1

    .line 230
    :cond_8
    iget v0, p0, Lׅ/sy1;->C:I

    .line 231
    .line 232
    if-lez v0, :cond_a

    .line 233
    .line 234
    if-nez v4, :cond_9

    .line 235
    .line 236
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(I)Landroid/view/MenuItem;

    .line 237
    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_9
    const-string v0, "SupportMenuInflater"

    .line 241
    .line 242
    const-string v1, "Ignoring attribute \'itemActionViewLayout\'. Action view already specified."

    .line 243
    .line 244
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 245
    .line 246
    .line 247
    :cond_a
    :goto_5
    iget-object v0, p0, Lׅ/sy1;->с:Lׅ/ut0;

    .line 248
    .line 249
    if-eqz v0, :cond_c

    .line 250
    .line 251
    instance-of v1, p1, Lׅ/tt0;

    .line 252
    .line 253
    if-eqz v1, :cond_b

    .line 254
    .line 255
    move-object v1, p1

    .line 256
    check-cast v1, Lׅ/tt0;

    .line 257
    .line 258
    invoke-virtual {v1, v0}, Lׅ/tt0;->х(Lׅ/ut0;)Lׅ/tt0;

    .line 259
    .line 260
    .line 261
    goto :goto_6

    .line 262
    :cond_b
    const-string v0, "MenuItemCompat"

    .line 263
    .line 264
    const-string v1, "setActionProvider: item does not implement SupportMenuItem; ignoring"

    .line 265
    .line 266
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 267
    .line 268
    .line 269
    :cond_c
    :goto_6
    iget-object v0, p0, Lׅ/sy1;->a:Ljava/lang/CharSequence;

    .line 270
    .line 271
    instance-of v1, p1, Lׅ/tt0;

    .line 272
    .line 273
    const/16 v2, 0x1a

    .line 274
    .line 275
    if-eqz v1, :cond_d

    .line 276
    .line 277
    move-object v3, p1

    .line 278
    check-cast v3, Lׅ/tt0;

    .line 279
    .line 280
    invoke-virtual {v3, v0}, Lׅ/tt0;->А(Ljava/lang/CharSequence;)Lׅ/tt0;

    .line 281
    .line 282
    .line 283
    goto :goto_7

    .line 284
    :cond_d
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 285
    .line 286
    if-lt v3, v2, :cond_e

    .line 287
    .line 288
    invoke-static {p1, v0}, Lׅ/hg0;->P(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V

    .line 289
    .line 290
    .line 291
    :cond_e
    :goto_7
    iget-object v0, p0, Lׅ/sy1;->b:Ljava/lang/CharSequence;

    .line 292
    .line 293
    if-eqz v1, :cond_f

    .line 294
    .line 295
    move-object v3, p1

    .line 296
    check-cast v3, Lׅ/tt0;

    .line 297
    .line 298
    invoke-virtual {v3, v0}, Lׅ/tt0;->Х(Ljava/lang/CharSequence;)Lׅ/tt0;

    .line 299
    .line 300
    .line 301
    goto :goto_8

    .line 302
    :cond_f
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 303
    .line 304
    if-lt v3, v2, :cond_10

    .line 305
    .line 306
    invoke-static {p1, v0}, Lׅ/hg0;->С(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V

    .line 307
    .line 308
    .line 309
    :cond_10
    :goto_8
    iget-char v0, p0, Lׅ/sy1;->H:C

    .line 310
    .line 311
    iget v3, p0, Lׅ/sy1;->Р:I

    .line 312
    .line 313
    if-eqz v1, :cond_11

    .line 314
    .line 315
    move-object v4, p1

    .line 316
    check-cast v4, Lׅ/tt0;

    .line 317
    .line 318
    invoke-virtual {v4, v0, v3}, Lׅ/tt0;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    .line 319
    .line 320
    .line 321
    goto :goto_9

    .line 322
    :cond_11
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 323
    .line 324
    if-lt v4, v2, :cond_12

    .line 325
    .line 326
    invoke-static {p1, v0, v3}, Lׅ/hg0;->K(Landroid/view/MenuItem;CI)V

    .line 327
    .line 328
    .line 329
    :cond_12
    :goto_9
    iget-char v0, p0, Lׅ/sy1;->P:C

    .line 330
    .line 331
    iget v3, p0, Lׅ/sy1;->р:I

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    move-object v4, p1

    .line 336
    check-cast v4, Lׅ/tt0;

    .line 337
    .line 338
    invoke-virtual {v4, v0, v3}, Lׅ/tt0;->setNumericShortcut(CI)Landroid/view/MenuItem;

    .line 339
    .line 340
    .line 341
    goto :goto_a

    .line 342
    :cond_13
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 343
    .line 344
    if-lt v4, v2, :cond_14

    .line 345
    .line 346
    invoke-static {p1, v0, v3}, Lׅ/hg0;->O(Landroid/view/MenuItem;CI)V

    .line 347
    .line 348
    .line 349
    :cond_14
    :goto_a
    iget-object v0, p0, Lׅ/sy1;->e:Landroid/graphics/PorterDuff$Mode;

    .line 350
    .line 351
    if-eqz v0, :cond_16

    .line 352
    .line 353
    if-eqz v1, :cond_15

    .line 354
    .line 355
    move-object v3, p1

    .line 356
    check-cast v3, Lׅ/tt0;

    .line 357
    .line 358
    invoke-virtual {v3, v0}, Lׅ/tt0;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    .line 359
    .line 360
    .line 361
    goto :goto_b

    .line 362
    :cond_15
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 363
    .line 364
    if-lt v3, v2, :cond_16

    .line 365
    .line 366
    invoke-static {p1, v0}, Lׅ/hg0;->О(Landroid/view/MenuItem;Landroid/graphics/PorterDuff$Mode;)V

    .line 367
    .line 368
    .line 369
    :cond_16
    :goto_b
    iget-object v0, p0, Lׅ/sy1;->d:Landroid/content/res/ColorStateList;

    .line 370
    .line 371
    if-eqz v0, :cond_18

    .line 372
    .line 373
    if-eqz v1, :cond_17

    .line 374
    .line 375
    check-cast p1, Lׅ/tt0;

    .line 376
    .line 377
    invoke-virtual {p1, v0}, Lׅ/tt0;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    .line 378
    .line 379
    .line 380
    goto :goto_c

    .line 381
    :cond_17
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 382
    .line 383
    if-lt v1, v2, :cond_18

    .line 384
    .line 385
    invoke-static {p1, v0}, Lׅ/hg0;->p(Landroid/view/MenuItem;Landroid/content/res/ColorStateList;)V

    .line 386
    .line 387
    .line 388
    :cond_18
    :goto_c
    return-void
.end method

.method public final В(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/sy1;->f:Lׅ/ty1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ty1;->А:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, v1, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    return-object p1

    .line 27
    :catch_0
    move-exception p2

    .line 28
    new-instance p3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v0, "Cannot instantiate class: "

    .line 31
    .line 32
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string p3, "SupportMenuInflater"

    .line 43
    .line 44
    invoke-static {p3, p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method
