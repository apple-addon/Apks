.class public abstract Lcom/auris/audioplayer/common/BaseMainActivity;
.super Lcom/auris/audioplayer/common/BaseActivity;
.source "_"


# instance fields
.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/common/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B(Lׅ/y02;Landroid/content/res/Resources$Theme;)V
    .locals 1

    .line 1
    check-cast p1, Lׅ/wv1;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/auris/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/wv1;->A:Landroid/content/res/Resources$Theme;

    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p2}, Lcom/auris/widget/app/BasePowerWidgetActivity;->А(Landroid/content/res/Resources$Theme;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public abstract initialScanIfNeeded(Lcom/auris/app/base/BaseApplication;)V
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/common/BaseActivity;->setAsLastStartedNonTempActivity()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/audioplayer/common/BaseActivity;->setOrientationFromPrefs()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auris/widget/app/BasePowerWidgetActivity;->x:Lׅ/y02;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auris/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 12
    .line 13
    check-cast v0, Lׅ/wv1;

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 16
    .line 17
    if-ne v1, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p0, v0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->setTheme(I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-super {p0, p1}, Lcom/auris/audioplayer/common/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {p1, v1}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    new-instance v1, Lׅ/mc;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-direct {v1, v2}, Lׅ/mc;-><init>(I)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Lׅ/mc;

    .line 46
    .line 47
    const/4 v3, 0x3

    .line 48
    invoke-direct {v2, v3}, Lׅ/mc;-><init>(I)V

    .line 49
    .line 50
    .line 51
    new-instance v3, Lׅ/mc;

    .line 52
    .line 53
    const/4 v4, 0x2

    .line 54
    invoke-direct {v3, v4}, Lׅ/mc;-><init>(I)V

    .line 55
    .line 56
    .line 57
    new-instance v4, Lׅ/mc;

    .line 58
    .line 59
    const/4 v5, 0x2

    .line 60
    invoke-direct {v4, v5}, Lׅ/mc;-><init>(I)V

    .line 61
    .line 62
    .line 63
    new-instance v5, Lׅ/mc;

    .line 64
    .line 65
    const/4 v6, 0x2

    .line 66
    invoke-direct {v5, v6}, Lׅ/mc;-><init>(I)V

    .line 67
    .line 68
    .line 69
    new-instance v6, Lׅ/mc;

    .line 70
    .line 71
    const/4 v7, 0x4

    .line 72
    invoke-direct {v6, v7}, Lׅ/mc;-><init>(I)V

    .line 73
    .line 74
    .line 75
    new-instance v7, Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v8, Lׅ/mc;

    .line 81
    .line 82
    const/4 v9, 0x3

    .line 83
    invoke-direct {v8, v9}, Lׅ/mc;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    new-instance v10, Lׅ/tg0;

    .line 94
    .line 95
    const/4 v11, 0x0

    .line 96
    invoke-direct {v10, v9, v11}, Lׅ/tg0;-><init>(Ljava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v6, v10}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    new-instance v10, Lׅ/tg0;

    .line 111
    .line 112
    const/4 v11, 0x2

    .line 113
    invoke-direct {v10, v9, v11}, Lׅ/tg0;-><init>(Ljava/lang/String;I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v5, v10}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    const-string v10, "RestLibrary"

    .line 125
    .line 126
    invoke-virtual {v9, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    check-cast v9, Lׅ/mg1;

    .line 131
    .line 132
    if-eqz v9, :cond_5

    .line 133
    .line 134
    iget-object v9, v9, Lׅ/mg1;->В:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    new-instance v10, Lׅ/tg0;

    .line 140
    .line 141
    const/4 v11, 0x1

    .line 142
    invoke-direct {v10, v9, v11}, Lׅ/tg0;-><init>(Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v2, v10}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    new-instance v9, Lׅ/mc;

    .line 150
    .line 151
    const/4 v10, 0x0

    .line 152
    invoke-direct {v9, v10}, Lׅ/mc;-><init>(I)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v3, v9}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    new-instance v9, Lׅ/mc;

    .line 160
    .line 161
    invoke-direct {v9, v10}, Lׅ/mc;-><init>(I)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v1, v9}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    new-instance v9, Lׅ/mc;

    .line 169
    .line 170
    const/4 v10, 0x1

    .line 171
    invoke-direct {v9, v10}, Lׅ/mc;-><init>(I)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v2, v9}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    new-instance v9, Lׅ/mc;

    .line 179
    .line 180
    const/4 v10, 0x0

    .line 181
    invoke-direct {v9, v10}, Lׅ/mc;-><init>(I)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v4, v9}, Lׅ/f81;->В(Lׅ/f81;)Lׅ/e81;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    new-instance v9, Lׅ/ug0;

    .line 189
    .line 190
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 191
    .line 192
    .line 193
    const/4 v10, -0x1

    .line 194
    iput v10, v9, Lׅ/ug0;->В:I

    .line 195
    .line 196
    iput-object v1, v9, Lׅ/ug0;->B:Lׅ/f81;

    .line 197
    .line 198
    iput-object v2, v9, Lׅ/ug0;->А:Lׅ/f81;

    .line 199
    .line 200
    iput-object v3, v9, Lׅ/ug0;->A:Lׅ/f81;

    .line 201
    .line 202
    iput-object v4, v9, Lׅ/ug0;->х:Lׅ/f81;

    .line 203
    .line 204
    iput-object v5, v9, Lׅ/ug0;->Х:Lׅ/f81;

    .line 205
    .line 206
    iput-object v6, v9, Lׅ/ug0;->X:Lׅ/f81;

    .line 207
    .line 208
    iput-object v7, v9, Lׅ/ug0;->x:Ljava/util/HashMap;

    .line 209
    .line 210
    const/4 v1, 0x1

    .line 211
    iput-boolean v1, v9, Lׅ/ug0;->y:Z

    .line 212
    .line 213
    iput-object v8, v9, Lׅ/ug0;->у:Lׅ/mc;

    .line 214
    .line 215
    iput-boolean v1, v9, Lׅ/ug0;->К:Z

    .line 216
    .line 217
    iput-boolean v1, v9, Lׅ/ug0;->K:Z

    .line 218
    .line 219
    invoke-virtual {v9, p1}, Lׅ/ug0;->В(Landroid/content/Intent;)Landroid/content/Intent;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {p1, v0}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    const/high16 v2, 0x10000000

    .line 231
    .line 232
    and-int/2addr v2, v0

    .line 233
    if-eqz v2, :cond_2

    .line 234
    .line 235
    const/high16 v2, 0x24000000

    .line 236
    .line 237
    and-int v3, v0, v2

    .line 238
    .line 239
    if-nez v3, :cond_2

    .line 240
    .line 241
    const-string v3, "android.intent.action.MAIN"

    .line 242
    .line 243
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    if-nez v3, :cond_2

    .line 252
    .line 253
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 257
    .line 258
    .line 259
    and-int/lit8 v0, v0, 0x3

    .line 260
    .line 261
    if-eqz v0, :cond_1

    .line 262
    .line 263
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 264
    .line 265
    .line 266
    :cond_1
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 267
    .line 268
    .line 269
    goto :goto_1

    .line 270
    :catchall_0
    move-exception p1

    .line 271
    const-string v0, "BaseActivity"

    .line 272
    .line 273
    const-string v2, ""

    .line 274
    .line 275
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 276
    .line 277
    .line 278
    :goto_1
    iput-boolean v1, p0, Lcom/auris/audioplayer/common/BaseMainActivity;->d:Z

    .line 279
    .line 280
    return-void

    .line 281
    :cond_2
    invoke-static {p0}, Lׅ/cm2;->p(Landroid/app/Activity;)Z

    .line 282
    .line 283
    .line 284
    move-result p1

    .line 285
    if-eqz p1, :cond_3

    .line 286
    .line 287
    iput-boolean v1, p0, Lcom/auris/audioplayer/common/BaseMainActivity;->d:Z

    .line 288
    .line 289
    return-void

    .line 290
    :cond_3
    const-class p1, Lcom/auris/app/base/BaseApplication;

    .line 291
    .line 292
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    check-cast p1, Lcom/auris/app/base/BaseApplication;

    .line 297
    .line 298
    if-nez p1, :cond_4

    .line 299
    .line 300
    new-instance v0, Ljava/lang/StringBuilder;

    .line 301
    .line 302
    const-string v2, "IGNORE wrong app="

    .line 303
    .line 304
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    const-string v0, "BaseMainActivity"

    .line 315
    .line 316
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 320
    .line 321
    .line 322
    iput-boolean v1, p0, Lcom/auris/audioplayer/common/BaseMainActivity;->d:Z

    .line 323
    .line 324
    return-void

    .line 325
    :cond_4
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/common/BaseMainActivity;->initialScanIfNeeded(Lcom/auris/app/base/BaseApplication;)V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :cond_5
    new-instance p1, Ljava/lang/AssertionError;

    .line 330
    .line 331
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 332
    .line 333
    .line 334
    throw p1
.end method
