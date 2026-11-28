.class public final synthetic Lׅ/jr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/lr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lr1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/jr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/jr1;->B:Lׅ/lr1;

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
    .locals 22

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
    iget v3, v0, Lׅ/jr1;->В:I

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    packed-switch v3, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v3, v0, Lׅ/jr1;->B:Lׅ/lr1;

    .line 15
    .line 16
    iget-object v6, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 17
    .line 18
    check-cast v2, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    invoke-static {v6}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const v7, 0x7f080246

    .line 31
    .line 32
    .line 33
    const-string v8, "\n\n"

    .line 34
    .line 35
    const v9, 0x7f0805d0

    .line 36
    .line 37
    .line 38
    const v10, 0x7f080169

    .line 39
    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    invoke-static {v6}, Lׅ/ip0;->B(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_0

    .line 48
    .line 49
    iget-object v2, v3, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 50
    .line 51
    new-instance v6, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 52
    .line 53
    invoke-direct {v6, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, v9}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    const v9, 0x7f080057

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    const v11, 0x7f0804d6

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    new-instance v11, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v6, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v2, v10, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    new-instance v4, Lׅ/ir1;

    .line 101
    .line 102
    invoke-direct {v4, v3, v5}, Lׅ/ir1;-><init>(Lׅ/lr1;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v7, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    new-instance v6, Lׅ/yf;

    .line 110
    .line 111
    const/16 v7, 0xd

    .line 112
    .line 113
    invoke-direct {v6, v7, v1}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v4, v10, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 124
    .line 125
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iput-object v2, v3, Lׅ/lr1;->q:Ljava/lang/ref/WeakReference;

    .line 129
    .line 130
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 131
    .line 132
    .line 133
    goto/16 :goto_0

    .line 134
    .line 135
    :cond_0
    invoke-virtual {v3}, Lׅ/lr1;->L()V

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_1
    const-string v2, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 140
    .line 141
    filled-new-array {v2}, [Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 146
    .line 147
    const/16 v12, 0x17

    .line 148
    .line 149
    if-lt v11, v12, :cond_2

    .line 150
    .line 151
    invoke-virtual {v3, v2}, Lׅ/yq1;->X([Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v11

    .line 155
    if-nez v11, :cond_2

    .line 156
    .line 157
    new-instance v11, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 158
    .line 159
    invoke-direct {v11, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v11, v9}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    new-instance v11, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    const v12, 0x7f0805d1

    .line 172
    .line 173
    .line 174
    invoke-virtual {v6, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const v8, 0x7f080754

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    invoke-virtual {v9, v6}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    const/4 v8, 0x0

    .line 203
    invoke-virtual {v6, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    new-instance v8, Lׅ/o10;

    .line 208
    .line 209
    const/4 v9, 0x5

    .line 210
    invoke-direct {v8, v3, v9, v1}, Lׅ/o10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v6, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnActivityRequestPermissionResultListener(Lׅ/r81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    new-instance v8, Lׅ/me0;

    .line 218
    .line 219
    const/4 v9, 0x3

    .line 220
    invoke-direct {v8, v3, v2, v1, v9}, Lׅ/me0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v6, v7, v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v1, v10, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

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
    iput-object v2, v3, Lׅ/lr1;->q:Ljava/lang/ref/WeakReference;

    .line 241
    .line 242
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 243
    .line 244
    .line 245
    goto :goto_0

    .line 246
    :cond_2
    invoke-virtual {v3, v5}, Lׅ/yq1;->k(Z)V

    .line 247
    .line 248
    .line 249
    goto :goto_0

    .line 250
    :cond_3
    invoke-virtual {v3, v5}, Lׅ/yq1;->k(Z)V

    .line 251
    .line 252
    .line 253
    :goto_0
    return v5

    .line 254
    :pswitch_0
    iget-object v1, v0, Lׅ/jr1;->B:Lׅ/lr1;

    .line 255
    .line 256
    iget-object v6, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 257
    .line 258
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 259
    .line 260
    const/4 v8, 0x0

    .line 261
    const-string v7, "pref scan_min_track_duration"

    .line 262
    .line 263
    const/4 v9, 0x0

    .line 264
    const/4 v10, 0x0

    .line 265
    const/4 v11, 0x0

    .line 266
    const/4 v12, 0x0

    .line 267
    const/4 v13, 0x0

    .line 268
    const/4 v14, 0x0

    .line 269
    const/4 v15, 0x0

    .line 270
    invoke-static/range {v6 .. v15}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 271
    .line 272
    .line 273
    return v5

    .line 274
    :pswitch_1
    iget-object v1, v0, Lׅ/jr1;->B:Lׅ/lr1;

    .line 275
    .line 276
    iget-object v3, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 277
    .line 278
    const v6, 0x7f08070a

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v17

    .line 285
    new-instance v6, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 288
    .line 289
    .line 290
    const v7, 0x7f0805d6

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    const-string v7, "<br><br>"

    .line 301
    .line 302
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    const v8, 0x7f080800

    .line 306
    .line 307
    .line 308
    invoke-virtual {v3, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v8

    .line 312
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    const v7, 0x7f0807ff

    .line 319
    .line 320
    .line 321
    invoke-virtual {v3, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v6

    .line 332
    const/16 v7, 0x3f

    .line 333
    .line 334
    invoke-static {v3, v6, v7, v4, v4}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 335
    .line 336
    .line 337
    move-result-object v18

    .line 338
    const v4, 0x7f0808c4

    .line 339
    .line 340
    .line 341
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v19

    .line 345
    const v4, 0x7f080001

    .line 346
    .line 347
    .line 348
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v20

    .line 352
    new-instance v3, Lׅ/tq1;

    .line 353
    .line 354
    const/4 v4, 0x4

    .line 355
    invoke-direct {v3, v1, v4, v2}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    move-object/from16 v16, v1

    .line 359
    .line 360
    move-object/from16 v21, v3

    .line 361
    .line 362
    invoke-virtual/range {v16 .. v21}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 363
    .line 364
    .line 365
    return v5

    .line 366
    nop

    .line 367
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
