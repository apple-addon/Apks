.class public final synthetic Lׅ/vs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/xs1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/xs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/vs1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/vs1;->B:Lׅ/xs1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, Lׅ/vs1;->В:I

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    packed-switch v3, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    iget-object v3, v0, Lׅ/vs1;->B:Lׅ/xs1;

    .line 16
    .line 17
    iget-object v7, v3, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 18
    .line 19
    check-cast v2, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_3

    .line 26
    .line 27
    invoke-static {v7}, Lׅ/wp0;->В(Landroid/content/Context;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const v8, 0x7f0801da

    .line 32
    .line 33
    .line 34
    const-string v9, "\n\n"

    .line 35
    .line 36
    const v10, 0x7f080545

    .line 37
    .line 38
    .line 39
    const v11, 0x7f0800f9

    .line 40
    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-static {v7}, Lׅ/wp0;->B(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_0

    .line 49
    .line 50
    iget-object v2, v3, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 51
    .line 52
    new-instance v4, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 53
    .line 54
    invoke-direct {v4, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v10}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    const v7, 0x7f080056

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    const v10, 0x7f08044c

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    new-instance v10, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v4, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v2, v11, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    new-instance v4, Lׅ/ts1;

    .line 102
    .line 103
    invoke-direct {v4, v3, v6}, Lׅ/ts1;-><init>(Lׅ/xs1;I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v8, v4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    new-instance v5, Lׅ/xf;

    .line 111
    .line 112
    const/16 v7, 0xc

    .line 113
    .line 114
    invoke-direct {v5, v7, v1}, Lׅ/xf;-><init>(ILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v4, v11, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->create()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 125
    .line 126
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-object v2, v3, Lׅ/xs1;->m:Ljava/lang/ref/WeakReference;

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/auris/widget/app/PseudoAlertDialog;->show()V

    .line 132
    .line 133
    .line 134
    goto/16 :goto_0

    .line 135
    .line 136
    :cond_0
    invoke-virtual {v3}, Lׅ/xs1;->G()V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_1
    const-string v2, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 141
    .line 142
    filled-new-array {v2}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 147
    .line 148
    const/16 v13, 0x17

    .line 149
    .line 150
    if-lt v12, v13, :cond_2

    .line 151
    .line 152
    invoke-virtual {v3, v2}, Lׅ/js1;->X([Ljava/lang/String;)Z

    .line 153
    .line 154
    .line 155
    move-result v12

    .line 156
    if-nez v12, :cond_2

    .line 157
    .line 158
    new-instance v12, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 159
    .line 160
    invoke-direct {v12, v7}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v12, v10}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    new-instance v12, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 170
    .line 171
    .line 172
    const v13, 0x7f080546

    .line 173
    .line 174
    .line 175
    invoke-virtual {v7, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v13

    .line 179
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const v9, 0x7f0806c2

    .line 186
    .line 187
    .line 188
    invoke-virtual {v7, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-virtual {v10, v7}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    invoke-virtual {v7, v4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    new-instance v7, Lׅ/a30;

    .line 208
    .line 209
    const/4 v9, 0x5

    .line 210
    invoke-direct {v7, v3, v9, v1}, Lׅ/a30;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v4, v7}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setOnActivityRequestPermissionResultListener(Lׅ/y91;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    new-instance v7, Lׅ/bf0;

    .line 218
    .line 219
    const/4 v9, 0x3

    .line 220
    invoke-direct {v7, v3, v2, v1, v9}, Lׅ/bf0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4, v8, v7}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v1, v11, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->create()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 236
    .line 237
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    iput-object v2, v3, Lׅ/xs1;->m:Ljava/lang/ref/WeakReference;

    .line 241
    .line 242
    invoke-virtual {v1}, Lcom/auris/widget/app/PseudoAlertDialog;->show()V

    .line 243
    .line 244
    .line 245
    goto :goto_0

    .line 246
    :cond_2
    invoke-virtual {v3, v6}, Lׅ/js1;->h(Z)V

    .line 247
    .line 248
    .line 249
    goto :goto_0

    .line 250
    :cond_3
    invoke-virtual {v3, v6}, Lׅ/js1;->h(Z)V

    .line 251
    .line 252
    .line 253
    :goto_0
    return v6

    .line 254
    :pswitch_0
    iget-object v1, v0, Lׅ/vs1;->B:Lׅ/xs1;

    .line 255
    .line 256
    iget-object v7, v1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 257
    .line 258
    sget-boolean v1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 259
    .line 260
    const/4 v9, 0x0

    .line 261
    const-string v8, "pref scan_min_track_duration"

    .line 262
    .line 263
    const/4 v10, 0x0

    .line 264
    const/4 v11, 0x0

    .line 265
    const/4 v12, 0x0

    .line 266
    const/4 v13, 0x0

    .line 267
    const/4 v14, 0x0

    .line 268
    const/4 v15, 0x0

    .line 269
    const/16 v16, 0x0

    .line 270
    .line 271
    invoke-static/range {v7 .. v16}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 272
    .line 273
    .line 274
    return v6

    .line 275
    :pswitch_1
    iget-object v1, v0, Lׅ/vs1;->B:Lׅ/xs1;

    .line 276
    .line 277
    iget-object v3, v1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 278
    .line 279
    const v7, 0x7f080675

    .line 280
    .line 281
    .line 282
    invoke-virtual {v3, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v18

    .line 286
    new-instance v7, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 289
    .line 290
    .line 291
    const v8, 0x7f08054b

    .line 292
    .line 293
    .line 294
    invoke-virtual {v3, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    const-string v8, "<br><br>"

    .line 302
    .line 303
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    const v9, 0x7f08076b

    .line 307
    .line 308
    .line 309
    invoke-virtual {v3, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    const v8, 0x7f08076a

    .line 320
    .line 321
    .line 322
    invoke-virtual {v3, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v8

    .line 326
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    const/16 v8, 0x3f

    .line 334
    .line 335
    invoke-static {v3, v7, v8, v5, v5}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 336
    .line 337
    .line 338
    move-result-object v19

    .line 339
    const v5, 0x7f080825

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v20

    .line 346
    const v5, 0x7f080001

    .line 347
    .line 348
    .line 349
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v21

    .line 353
    new-instance v3, Lׅ/us1;

    .line 354
    .line 355
    invoke-direct {v3, v1, v4, v2}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    move-object/from16 v17, v1

    .line 359
    .line 360
    move-object/from16 v22, v3

    .line 361
    .line 362
    invoke-virtual/range {v17 .. v22}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 363
    .line 364
    .line 365
    return v6

    .line 366
    nop

    .line 367
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
