.class public Lcom/auris/audioplayer/dialogs/WelcomeActivity;
.super Lcom/auris/audioplayer/BaseDialogActivity;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public f:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public finish()V
    .locals 7

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->finish()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auris/audioplayer/dialogs/WelcomeActivity;->f:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const v0, 0x7f0d015c

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const v3, 0x7f0d02ef

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    move-object v2, p0

    .line 22
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v2, p0

    .line 27
    :goto_0
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 28
    .line 29
    iget v0, v0, Lׅ/qg0;->А:I

    .line 30
    .line 31
    const/16 v1, 0xe5

    .line 32
    .line 33
    if-lt v0, v1, :cond_1

    .line 34
    .line 35
    const-class v0, Lcom/auris/app/base/BaseApplication;

    .line 36
    .line 37
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/auris/app/base/BaseApplication;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    new-instance v0, Landroid/content/Intent;

    .line 47
    .line 48
    const-class v1, Lcom/auris/audioplayer/MainActivity;

    .line 49
    .line 50
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    const-string v1, "WelcomeActivity"

    .line 59
    .line 60
    const-string v3, ""

    .line 61
    .line 62
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const v0, 0x7f0d0233

    .line 15
    .line 16
    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    new-instance p1, Landroid/content/Intent;

    .line 20
    .line 21
    const-class v0, Lcom/auris/audioplayer/dialogs/ChangelogActivity;

    .line 22
    .line 23
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const v0, 0x7f0d0232

    .line 31
    .line 32
    .line 33
    if-ne p1, v0, :cond_2

    .line 34
    .line 35
    :try_start_0
    new-instance p1, Landroid/content/Intent;

    .line 36
    .line 37
    const-class v0, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 38
    .line 39
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    const-string v0, "open"

    .line 43
    .line 44
    const-string v1, "buy"

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catch_0
    const-string p1, "Failed to open auraudio settings"

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Lcom/auris/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const-class v1, Lcom/auris/app/base/BaseApplication;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/auris/app/base/BaseApplication;

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auris/audioplayer/dialogs/WelcomeActivity;->finish()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    const v2, 0x7f0d0238

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Landroid/widget/TextView;

    .line 35
    .line 36
    const v3, 0x7f0d0279

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroid/widget/TextView;

    .line 44
    .line 45
    const v4, 0x7f0d0236

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Landroid/widget/TextView;

    .line 53
    .line 54
    const v5, 0x7f0d01e1

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    const v6, 0x7f0d0233

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    check-cast v7, Lcom/auris/widget/base/FastButton;

    .line 69
    .line 70
    invoke-virtual {v7, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    const/4 v8, 0x0

    .line 74
    invoke-virtual {v7, v8}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    const v9, 0x7f08013c

    .line 78
    .line 79
    .line 80
    invoke-virtual {v7, v9}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 81
    .line 82
    .line 83
    const v7, 0x7f0d0563

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v6, v7}, Lcom/auris/audioplayer/BaseDialogActivity;->x(II)Lcom/auris/widget/base/FastButton;

    .line 87
    .line 88
    .line 89
    const v6, 0x7f0d0234

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    check-cast v7, Lcom/auris/widget/base/FastButton;

    .line 97
    .line 98
    const v9, 0x7f080001

    .line 99
    .line 100
    .line 101
    invoke-virtual {v7, v9}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v7, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    const v7, 0x7f0d0020

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v6, v7}, Lcom/auris/audioplayer/BaseDialogActivity;->x(II)Lcom/auris/widget/base/FastButton;

    .line 111
    .line 112
    .line 113
    const v9, 0x7f0d0232

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v9}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    check-cast v10, Lcom/auris/widget/base/FastButton;

    .line 121
    .line 122
    const/16 v11, 0x8

    .line 123
    .line 124
    invoke-virtual {v10, v11}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    const v12, 0x7f0804f4

    .line 128
    .line 129
    .line 130
    invoke-virtual {v10, v12}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v10, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    .line 135
    .line 136
    const v12, 0x7f0d0562

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v9, v12}, Lcom/auris/audioplayer/BaseDialogActivity;->x(II)Lcom/auris/widget/base/FastButton;

    .line 140
    .line 141
    .line 142
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    check-cast v1, Lcom/auris/app/base/BaseApplication;

    .line 147
    .line 148
    invoke-virtual {v1}, Lcom/auris/app/base/BaseApplication;->p()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    const/4 v9, -0x1

    .line 153
    const/4 v12, 0x1

    .line 154
    if-eq v1, v9, :cond_2

    .line 155
    .line 156
    const/4 v1, 0x1

    .line 157
    goto :goto_0

    .line 158
    :cond_2
    const/4 v1, 0x0

    .line 159
    :goto_0
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    const-string v13, "jp"

    .line 164
    .line 165
    invoke-virtual {v9, v13, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    const-string v13, "true"

    .line 170
    .line 171
    if-nez v9, :cond_3

    .line 172
    .line 173
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    const-string v14, "jps"

    .line 178
    .line 179
    invoke-virtual {v9, v14}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    invoke-virtual {v13, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    if-nez v9, :cond_3

    .line 188
    .line 189
    const/4 v9, 0x0

    .line 190
    goto :goto_1

    .line 191
    :cond_3
    const/4 v9, 0x1

    .line 192
    :goto_1
    sget-object v14, Lׅ/aj0;->H:Lׅ/pg0;

    .line 193
    .line 194
    iget v14, v14, Lׅ/qg0;->А:I

    .line 195
    .line 196
    const/16 v15, 0xe5

    .line 197
    .line 198
    if-lt v14, v15, :cond_4

    .line 199
    .line 200
    const/4 v14, 0x1

    .line 201
    goto :goto_2

    .line 202
    :cond_4
    const/4 v14, 0x0

    .line 203
    :goto_2
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 204
    .line 205
    .line 206
    move-result-object v15

    .line 207
    const-string v11, "closeSettingsOnOK"

    .line 208
    .line 209
    invoke-virtual {v15, v11}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v11

    .line 217
    iput-boolean v11, v0, Lcom/auris/audioplayer/dialogs/WelcomeActivity;->f:Z

    .line 218
    .line 219
    if-eqz v9, :cond_a

    .line 220
    .line 221
    sget-object v1, Lׅ/b40;->u1:Lׅ/qi0;

    .line 222
    .line 223
    invoke-virtual {v1, v12}, Lׅ/ih;->у(Z)V

    .line 224
    .line 225
    .line 226
    sget-object v1, Lׅ/b40;->K:Lׅ/b40;

    .line 227
    .line 228
    invoke-virtual {v1, v8}, Lׅ/y40;->С(Z)V

    .line 229
    .line 230
    .line 231
    const v1, 0x7f08096a

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(I)V

    .line 235
    .line 236
    .line 237
    iget-object v1, v0, Lcom/auris/audioplayer/BaseDialogActivity;->e:Lcom/auris/widget/base/FastLayout;

    .line 238
    .line 239
    if-nez v1, :cond_5

    .line 240
    .line 241
    const v1, 0x7f0d0153

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    check-cast v1, Lcom/auris/widget/base/FastLayout;

    .line 249
    .line 250
    iput-object v1, v0, Lcom/auris/audioplayer/BaseDialogActivity;->e:Lcom/auris/widget/base/FastLayout;

    .line 251
    .line 252
    :cond_5
    if-eqz v1, :cond_9

    .line 253
    .line 254
    invoke-virtual {v1, v6}, Lcom/auris/widget/base/FastLayout;->i1(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v6

    .line 258
    check-cast v6, Lcom/auris/widget/base/FastButton;

    .line 259
    .line 260
    invoke-virtual {v1, v7}, Lcom/auris/widget/base/FastLayout;->i1(I)Landroid/view/View;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    if-eqz v1, :cond_6

    .line 265
    .line 266
    invoke-virtual {v1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 267
    .line 268
    .line 269
    :cond_6
    if-eqz v6, :cond_8

    .line 270
    .line 271
    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    const/16 v1, 0x8

    .line 281
    .line 282
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 283
    .line 284
    .line 285
    sget-object v2, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 286
    .line 287
    iget v2, v2, Lׅ/qg0;->А:I

    .line 288
    .line 289
    if-ne v2, v12, :cond_7

    .line 290
    .line 291
    const v1, 0x7f0802d6

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(I)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    .line 298
    .line 299
    .line 300
    goto :goto_3

    .line 301
    :cond_7
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 302
    .line 303
    .line 304
    :goto_3
    const v1, 0x7f080069

    .line 305
    .line 306
    .line 307
    goto :goto_5

    .line 308
    :cond_8
    new-instance v1, Ljava/lang/AssertionError;

    .line 309
    .line 310
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 311
    .line 312
    .line 313
    throw v1

    .line 314
    :cond_9
    new-instance v1, Ljava/lang/AssertionError;

    .line 315
    .line 316
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 317
    .line 318
    .line 319
    throw v1

    .line 320
    :cond_a
    const v6, 0x7f0809bd

    .line 321
    .line 322
    .line 323
    const v7, 0x7f0809be

    .line 324
    .line 325
    .line 326
    if-eqz v1, :cond_c

    .line 327
    .line 328
    const v1, 0x7f080452

    .line 329
    .line 330
    .line 331
    if-eqz v14, :cond_b

    .line 332
    .line 333
    const/16 v9, 0x8

    .line 334
    .line 335
    invoke-virtual {v4, v9}, Landroid/view/View;->setVisibility(I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2, v9}, Landroid/view/View;->setVisibility(I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(I)V

    .line 348
    .line 349
    .line 350
    const v1, 0x7f080454

    .line 351
    .line 352
    .line 353
    goto :goto_5

    .line 354
    :cond_b
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v10, v8}, Landroid/view/View;->setVisibility(I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(I)V

    .line 365
    .line 366
    .line 367
    :goto_4
    const v1, 0x7f0809be

    .line 368
    .line 369
    .line 370
    goto :goto_5

    .line 371
    :cond_c
    const/16 v9, 0x8

    .line 372
    .line 373
    const v1, 0x7f0809bc

    .line 374
    .line 375
    .line 376
    if-eqz v14, :cond_d

    .line 377
    .line 378
    invoke-virtual {v4, v9}, Landroid/view/View;->setVisibility(I)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(I)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v2, v9}, Landroid/view/View;->setVisibility(I)V

    .line 391
    .line 392
    .line 393
    const v1, 0x7f08023f

    .line 394
    .line 395
    .line 396
    goto :goto_5

    .line 397
    :cond_d
    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setText(I)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(I)V

    .line 401
    .line 402
    .line 403
    goto :goto_4

    .line 404
    :goto_5
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 405
    .line 406
    .line 407
    return-void
.end method
