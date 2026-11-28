.class public abstract Lcom/maxmpz/audioplayer/common/BaseMainActivity;
.super Lcom/maxmpz/audioplayer/common/BaseActivity;
.source "_"


# instance fields
.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B(Lׅ/v02;Landroid/content/res/Resources$Theme;)V
    .locals 4

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lׅ/sv1;

    .line 3
    .line 4
    iget-object v1, v0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 5
    .line 6
    iput-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/sv1;->A:Landroid/content/res/Resources$Theme;

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 11
    .line 12
    .line 13
    move-object v0, p0

    .line 14
    check-cast v0, Lcom/maxmpz/audioplayer/MainActivity;

    .line 15
    .line 16
    instance-of v1, p1, Lׅ/sv1;

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    check-cast p1, Lׅ/sv1;

    .line 21
    .line 22
    iget-object v1, p1, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    iget-boolean v2, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget v2, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 31
    .line 32
    sget v3, Lׅ/d91;->ActivityTheme_White:I

    .line 33
    .line 34
    if-eq v2, v3, :cond_0

    .line 35
    .line 36
    sget v3, Lׅ/d91;->ActivityTheme_Black:I

    .line 37
    .line 38
    if-ne v2, v3, :cond_2

    .line 39
    .line 40
    :cond_0
    sget-object v2, Lׅ/zu1;->B:Lׅ/zu1;

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Lׅ/zu1;->x(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Lׅ/c20;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "blended"

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-virtual {v1, v2, v3}, Lׅ/l20;->getBoolean(Ljava/lang/String;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/MainActivity;->isBlendedPortraitWindow()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iget-object v1, p1, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 60
    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-virtual {p2}, Landroid/content/res/Resources$Theme;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {p1, v2, v1, v0}, Lׅ/sv1;->K(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Z)Landroid/content/res/Resources$Theme;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p2, p1}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->А(Landroid/content/res/Resources$Theme;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public abstract initialScanIfNeeded(Lcom/maxmpz/app/base/BaseApplication;)V
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 12

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    sget-boolean v0, Lׅ/p31;->Х:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-boolean v0, Lׅ/p31;->X:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, v2}, Landroid/view/Window;->setDecorFitsSystemWindows(Z)V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setAsLastStartedNonTempActivity()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setOrientationFromPrefs()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->x:Lׅ/v02;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 34
    .line 35
    check-cast v0, Lׅ/sv1;

    .line 36
    .line 37
    iget-object v0, v0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 38
    .line 39
    if-ne v1, v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->setTheme(I)V

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-virtual {p1, v1}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    new-instance v1, Lׅ/lc;

    .line 61
    .line 62
    const/4 v2, 0x2

    .line 63
    invoke-direct {v1, v2}, Lׅ/lc;-><init>(I)V

    .line 64
    .line 65
    .line 66
    new-instance v2, Lׅ/lc;

    .line 67
    .line 68
    const/4 v3, 0x3

    .line 69
    invoke-direct {v2, v3}, Lׅ/lc;-><init>(I)V

    .line 70
    .line 71
    .line 72
    new-instance v3, Lׅ/lc;

    .line 73
    .line 74
    const/4 v4, 0x2

    .line 75
    invoke-direct {v3, v4}, Lׅ/lc;-><init>(I)V

    .line 76
    .line 77
    .line 78
    new-instance v4, Lׅ/lc;

    .line 79
    .line 80
    const/4 v5, 0x2

    .line 81
    invoke-direct {v4, v5}, Lׅ/lc;-><init>(I)V

    .line 82
    .line 83
    .line 84
    new-instance v5, Lׅ/lc;

    .line 85
    .line 86
    const/4 v6, 0x2

    .line 87
    invoke-direct {v5, v6}, Lׅ/lc;-><init>(I)V

    .line 88
    .line 89
    .line 90
    new-instance v6, Lׅ/lc;

    .line 91
    .line 92
    const/4 v7, 0x4

    .line 93
    invoke-direct {v6, v7}, Lׅ/lc;-><init>(I)V

    .line 94
    .line 95
    .line 96
    new-instance v7, Ljava/util/HashMap;

    .line 97
    .line 98
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 99
    .line 100
    .line 101
    new-instance v8, Lׅ/lc;

    .line 102
    .line 103
    const/4 v9, 0x3

    .line 104
    invoke-direct {v8, v9}, Lׅ/lc;-><init>(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    new-instance v10, Lׅ/cg0;

    .line 115
    .line 116
    const/4 v11, 0x0

    .line 117
    invoke-direct {v10, v9, v11}, Lׅ/cg0;-><init>(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v6, v10}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    new-instance v10, Lׅ/cg0;

    .line 132
    .line 133
    const/4 v11, 0x2

    .line 134
    invoke-direct {v10, v9, v11}, Lׅ/cg0;-><init>(Ljava/lang/String;I)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v5, v10}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    const-string v10, "RestLibrary"

    .line 146
    .line 147
    invoke-virtual {v9, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    check-cast v9, Lׅ/bf1;

    .line 152
    .line 153
    if-eqz v9, :cond_7

    .line 154
    .line 155
    iget-object v9, v9, Lׅ/bf1;->B:Ljava/lang/String;

    .line 156
    .line 157
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    new-instance v10, Lׅ/cg0;

    .line 161
    .line 162
    const/4 v11, 0x1

    .line 163
    invoke-direct {v10, v9, v11}, Lׅ/cg0;-><init>(Ljava/lang/String;I)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v2, v10}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    new-instance v9, Lׅ/lc;

    .line 171
    .line 172
    const/4 v10, 0x0

    .line 173
    invoke-direct {v9, v10}, Lׅ/lc;-><init>(I)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v3, v9}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    new-instance v9, Lׅ/lc;

    .line 181
    .line 182
    invoke-direct {v9, v10}, Lׅ/lc;-><init>(I)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v1, v9}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    new-instance v9, Lׅ/lc;

    .line 190
    .line 191
    const/4 v10, 0x1

    .line 192
    invoke-direct {v9, v10}, Lׅ/lc;-><init>(I)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v2, v9}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    new-instance v9, Lׅ/lc;

    .line 200
    .line 201
    const/4 v10, 0x0

    .line 202
    invoke-direct {v9, v10}, Lׅ/lc;-><init>(I)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v4, v9}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    new-instance v9, Lׅ/dg0;

    .line 210
    .line 211
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 212
    .line 213
    .line 214
    const/4 v10, -0x1

    .line 215
    iput v10, v9, Lׅ/dg0;->В:I

    .line 216
    .line 217
    iput-object v1, v9, Lׅ/dg0;->B:Lׅ/a71;

    .line 218
    .line 219
    iput-object v2, v9, Lׅ/dg0;->А:Lׅ/a71;

    .line 220
    .line 221
    iput-object v3, v9, Lׅ/dg0;->A:Lׅ/a71;

    .line 222
    .line 223
    iput-object v4, v9, Lׅ/dg0;->х:Lׅ/a71;

    .line 224
    .line 225
    iput-object v5, v9, Lׅ/dg0;->Х:Lׅ/a71;

    .line 226
    .line 227
    iput-object v6, v9, Lׅ/dg0;->X:Lׅ/a71;

    .line 228
    .line 229
    iput-object v7, v9, Lׅ/dg0;->x:Ljava/util/HashMap;

    .line 230
    .line 231
    const/4 v1, 0x1

    .line 232
    iput-boolean v1, v9, Lׅ/dg0;->y:Z

    .line 233
    .line 234
    iput-object v8, v9, Lׅ/dg0;->у:Lׅ/lc;

    .line 235
    .line 236
    iput-boolean v1, v9, Lׅ/dg0;->К:Z

    .line 237
    .line 238
    iput-boolean v1, v9, Lׅ/dg0;->K:Z

    .line 239
    .line 240
    invoke-virtual {v9, p1}, Lׅ/dg0;->В(Landroid/content/Intent;)Landroid/content/Intent;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    invoke-virtual {p1, v0}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    const/high16 v2, 0x10000000

    .line 252
    .line 253
    and-int/2addr v2, v0

    .line 254
    if-eqz v2, :cond_4

    .line 255
    .line 256
    const/high16 v2, 0x24000000

    .line 257
    .line 258
    and-int v3, v0, v2

    .line 259
    .line 260
    if-nez v3, :cond_4

    .line 261
    .line 262
    const-string v3, "android.intent.action.MAIN"

    .line 263
    .line 264
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    if-nez v3, :cond_4

    .line 273
    .line 274
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 278
    .line 279
    .line 280
    and-int/lit8 v0, v0, 0x3

    .line 281
    .line 282
    if-eqz v0, :cond_3

    .line 283
    .line 284
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 285
    .line 286
    .line 287
    :cond_3
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 288
    .line 289
    .line 290
    goto :goto_1

    .line 291
    :catchall_0
    move-exception p1

    .line 292
    const-string v0, "BaseActivity"

    .line 293
    .line 294
    const-string v2, ""

    .line 295
    .line 296
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 297
    .line 298
    .line 299
    :goto_1
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseMainActivity;->d:Z

    .line 300
    .line 301
    return-void

    .line 302
    :cond_4
    invoke-static {p0}, Lׅ/s21;->Н(Landroid/app/Activity;)Z

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    if-eqz p1, :cond_5

    .line 307
    .line 308
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseMainActivity;->d:Z

    .line 309
    .line 310
    return-void

    .line 311
    :cond_5
    const-class p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 312
    .line 313
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 318
    .line 319
    if-nez p1, :cond_6

    .line 320
    .line 321
    new-instance v0, Ljava/lang/StringBuilder;

    .line 322
    .line 323
    const-string v2, "IGNORE wrong app="

    .line 324
    .line 325
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    const-string v0, "BaseMainActivity"

    .line 336
    .line 337
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 338
    .line 339
    .line 340
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 341
    .line 342
    .line 343
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/common/BaseMainActivity;->d:Z

    .line 344
    .line 345
    return-void

    .line 346
    :cond_6
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseMainActivity;->initialScanIfNeeded(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 347
    .line 348
    .line 349
    return-void

    .line 350
    :cond_7
    new-instance p1, Ljava/lang/AssertionError;

    .line 351
    .line 352
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 353
    .line 354
    .line 355
    throw p1
.end method
