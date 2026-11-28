.class public final synthetic LG5/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG5/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG5/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v3, p0, LG5/f;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LG5/f;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, Lla/v0;

    .line 12
    .line 13
    iget-object p0, v3, Lla/v0;->j:Loi/a;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast v3, Lla/d;

    .line 24
    .line 25
    iget-object p0, v3, Lla/d;->l:LO/l;

    .line 26
    .line 27
    invoke-virtual {p0}, LO/l;->invoke()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_1
    check-cast v3, Ll0/t;

    .line 34
    .line 35
    iget-object p0, v3, Ll0/t;->Y:Lp0/p0;

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lp0/p0;->h(Z)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_2
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_3
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 52
    .line 53
    const v0, 0x7f0a007d

    .line 54
    .line 55
    .line 56
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 57
    .line 58
    .line 59
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 60
    .line 61
    invoke-virtual {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_4
    sget p0, Lb9/x;->j:I

    .line 68
    .line 69
    check-cast v3, Lb9/x;

    .line 70
    .line 71
    invoke-virtual {v3}, Lb9/x;->z1()V

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_5
    check-cast v3, LX/U;

    .line 78
    .line 79
    iget-object p0, v3, LX/U;->k:LO/D;

    .line 80
    .line 81
    invoke-virtual {p0}, LO/D;->b()Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-nez p0, :cond_1

    .line 86
    .line 87
    invoke-virtual {v3}, LX/U;->l()I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    goto :goto_0

    .line 92
    :cond_1
    iget-object p0, v3, LX/U;->s:Lz0/A0;

    .line 93
    .line 94
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    const/4 v1, -0x1

    .line 99
    if-eq v0, v1, :cond_2

    .line 100
    .line 101
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    goto :goto_0

    .line 106
    :cond_2
    invoke-virtual {v3}, LX/U;->m()F

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    iget-object v0, v3, LX/U;->q:LO1/c;

    .line 115
    .line 116
    sget v1, LX/X;->a:F

    .line 117
    .line 118
    invoke-interface {v0, v1}, LO1/c;->A1(F)F

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-virtual {v3}, LX/U;->p()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    int-to-float v1, v1

    .line 127
    const/high16 v4, 0x40000000    # 2.0f

    .line 128
    .line 129
    div-float/2addr v1, v4

    .line 130
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-virtual {v3}, LX/U;->p()I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    int-to-float v1, v1

    .line 139
    div-float/2addr v0, v1

    .line 140
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    cmpl-float p0, p0, v0

    .line 145
    .line 146
    if-ltz p0, :cond_4

    .line 147
    .line 148
    iget-object p0, v3, LX/U;->H:Lz0/C0;

    .line 149
    .line 150
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    check-cast p0, Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-eqz p0, :cond_3

    .line 161
    .line 162
    iget p0, v3, LX/U;->e:I

    .line 163
    .line 164
    add-int/2addr p0, v2

    .line 165
    goto :goto_0

    .line 166
    :cond_3
    iget p0, v3, LX/U;->e:I

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_4
    invoke-virtual {v3}, LX/U;->l()I

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    :goto_0
    invoke-virtual {v3, p0}, LX/U;->k(I)I

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    return-object p0

    .line 182
    :pswitch_6
    check-cast v3, LSb/S0;

    .line 183
    .line 184
    invoke-virtual {v3}, LSb/S0;->d()V

    .line 185
    .line 186
    .line 187
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object p0

    .line 190
    :pswitch_7
    check-cast v3, Landroid/app/Application;

    .line 191
    .line 192
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    sget v2, LOa/o;->a:I

    .line 197
    .line 198
    new-instance v2, LOa/h;

    .line 199
    .line 200
    invoke-direct {v2, p0}, LOa/h;-><init>(Landroid/content/Context;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2}, LOa/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-static {p0}, LOa/o;->h(Landroid/content/Context;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    new-instance v4, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    const-string v5, "SELECT * FROM TVRATINGS WHERE countrycode=\'"

    .line 214
    .line 215
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v3, "\'"

    .line 226
    .line 227
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-virtual {v2, v3, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-static {v1}, LOa/o;->c(Landroid/database/Cursor;)LOa/i;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    const/16 v3, 0x384

    .line 243
    .line 244
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    const v4, 0x7f1409ff

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    invoke-virtual {v1, v3, v4}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    const v3, 0x7f140a01

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    invoke-virtual {v1, v0, p0}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 273
    .line 274
    .line 275
    return-object v1

    .line 276
    :pswitch_8
    check-cast v3, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 277
    .line 278
    invoke-static {v3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->b(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)Lkotlin/Unit;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    return-object p0

    .line 283
    :pswitch_9
    check-cast v3, LG5/g;

    .line 284
    .line 285
    iget-object p0, v3, LG5/g;->b:LF5/d;

    .line 286
    .line 287
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    :try_start_0
    invoke-virtual {p0}, LF5/d;->b()Ljava/lang/Class;

    .line 291
    .line 292
    .line 293
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 294
    :catch_0
    if-nez v1, :cond_5

    .line 295
    .line 296
    goto :goto_1

    .line 297
    :cond_5
    invoke-virtual {v3}, LG5/g;->b()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    const-class v3, Landroid/app/Activity;

    .line 302
    .line 303
    filled-new-array {v3, v1}, [Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    const-string v4, "addWindowLayoutInfoListener"

    .line 308
    .line 309
    invoke-virtual {p0, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    const-string v4, "removeWindowLayoutInfoListener"

    .line 314
    .line 315
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    invoke-virtual {p0, v4, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-eqz v1, :cond_6

    .line 335
    .line 336
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 340
    .line 341
    .line 342
    move-result p0

    .line 343
    invoke-static {p0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 344
    .line 345
    .line 346
    move-result p0

    .line 347
    if-eqz p0, :cond_6

    .line 348
    .line 349
    move v0, v2

    .line 350
    :cond_6
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 351
    .line 352
    .line 353
    move-result-object p0

    .line 354
    return-object p0

    .line 355
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
