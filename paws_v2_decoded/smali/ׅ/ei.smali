.class public final synthetic Lׅ/ei;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ei;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/ei;->B:Ljava/lang/Object;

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
    .locals 11

    .line 1
    iget v0, p0, Lׅ/ei;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    iget-object v4, p0, Lׅ/ei;->B:Ljava/lang/Object;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v4, Lׅ/lo1;

    .line 12
    .line 13
    instance-of p1, p2, Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    check-cast p2, Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v4, v3}, Lׅ/yq1;->k(Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p1, v4, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance p2, Lׅ/jq1;

    .line 32
    .line 33
    const/4 v0, 0x2

    .line 34
    invoke-direct {p2, v4, v0}, Lׅ/jq1;-><init>(Lׅ/yq1;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    :goto_0
    return v3

    .line 41
    :pswitch_0
    check-cast v4, Lׅ/ko1;

    .line 42
    .line 43
    instance-of v0, p2, Ljava/lang/Integer;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    check-cast p2, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    :goto_1
    const/4 v1, 0x6

    .line 60
    if-gt v0, v1, :cond_2

    .line 61
    .line 62
    const-string v1, "notify_action"

    .line 63
    .line 64
    invoke-static {v0, v1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-nez v5, :cond_1

    .line 77
    .line 78
    iget-object v5, v4, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 79
    .line 80
    invoke-virtual {v5, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-eqz v1, :cond_1

    .line 85
    .line 86
    instance-of v5, v1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 87
    .line 88
    if-eqz v5, :cond_1

    .line 89
    .line 90
    check-cast v1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->getIntValue()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-ne v5, p2, :cond_1

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 99
    .line 100
    .line 101
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    invoke-virtual {v4, v3}, Lׅ/yq1;->t(Z)V

    .line 105
    .line 106
    .line 107
    return v3

    .line 108
    :pswitch_1
    move-object v6, v4

    .line 109
    check-cast v6, Lׅ/lo1;

    .line 110
    .line 111
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    check-cast p2, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    const-string v0, "rg_type"

    .line 121
    .line 122
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_4

    .line 131
    .line 132
    iget-object v5, v6, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 133
    .line 134
    sget-object p1, Lׅ/p20;->u:Lׅ/pt1;

    .line 135
    .line 136
    iget v9, p1, Lׅ/zf0;->А:I

    .line 137
    .line 138
    const/4 v10, 0x0

    .line 139
    const v7, 0x7f0d00d4

    .line 140
    .line 141
    .line 142
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-eqz p1, :cond_3

    .line 150
    .line 151
    const/4 v2, 0x1

    .line 152
    :cond_3
    invoke-virtual {v6, v2}, Lׅ/lo1;->M(Z)V

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_4
    const-string p2, "rg_source"

    .line 157
    .line 158
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-eqz p2, :cond_5

    .line 167
    .line 168
    iget-object v5, v6, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 169
    .line 170
    sget-object p1, Lׅ/p20;->t:Lׅ/pt1;

    .line 171
    .line 172
    iget p1, p1, Lׅ/zf0;->А:I

    .line 173
    .line 174
    const/4 v10, 0x0

    .line 175
    const v7, 0x7f0d00d4

    .line 176
    .line 177
    .line 178
    move v9, v8

    .line 179
    move v8, p1

    .line 180
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :goto_2
    return v3

    .line 184
    :cond_5
    new-instance p2, Ljava/lang/RuntimeException;

    .line 185
    .line 186
    new-instance v0, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    const-string v1, "bad key="

    .line 189
    .line 190
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p2

    .line 208
    :pswitch_2
    check-cast v4, Lׅ/vr1;

    .line 209
    .line 210
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 211
    .line 212
    const p2, 0x7f0d0034

    .line 213
    .line 214
    .line 215
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    const p2, 0x7f0d0206

    .line 220
    .line 221
    .line 222
    invoke-interface {p1, p2, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    return v3

    .line 226
    :pswitch_3
    check-cast v4, Lׅ/lo1;

    .line 227
    .line 228
    check-cast p2, Ljava/lang/Boolean;

    .line 229
    .line 230
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    iget-object p2, v4, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 235
    .line 236
    const-string v0, "queue_never_clear_on_add"

    .line 237
    .line 238
    invoke-virtual {p2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 239
    .line 240
    .line 241
    move-result-object p2

    .line 242
    if-eqz p2, :cond_6

    .line 243
    .line 244
    xor-int/2addr p1, v3

    .line 245
    invoke-virtual {p2, p1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 246
    .line 247
    .line 248
    :cond_6
    return v3

    .line 249
    :pswitch_4
    check-cast v4, Lׅ/ar1;

    .line 250
    .line 251
    iget-object p1, v4, Lׅ/yq1;->р:Lcom/maxmpz/widget/MsgBus;

    .line 252
    .line 253
    const p2, 0x7f0d0530

    .line 254
    .line 255
    .line 256
    invoke-interface {p1, p2, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    return v3

    .line 260
    :pswitch_5
    check-cast v4, Lׅ/lo1;

    .line 261
    .line 262
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    check-cast p2, Ljava/lang/Boolean;

    .line 266
    .line 267
    invoke-virtual {v4, p2}, Lׅ/lo1;->Q(Ljava/lang/Boolean;)V

    .line 268
    .line 269
    .line 270
    return v3

    .line 271
    :pswitch_6
    check-cast v4, Lׅ/lo1;

    .line 272
    .line 273
    iget-object p1, v4, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 274
    .line 275
    const-string v0, "pause_in_call"

    .line 276
    .line 277
    invoke-virtual {p1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    if-eqz p1, :cond_8

    .line 282
    .line 283
    check-cast p2, Ljava/lang/Boolean;

    .line 284
    .line 285
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 286
    .line 287
    .line 288
    move-result p2

    .line 289
    if-eqz p2, :cond_7

    .line 290
    .line 291
    move-object p2, p1

    .line 292
    check-cast p2, Landroid/preference/TwoStatePreference;

    .line 293
    .line 294
    invoke-virtual {p2, v3}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 298
    .line 299
    .line 300
    goto :goto_3

    .line 301
    :cond_7
    invoke-virtual {p1, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 302
    .line 303
    .line 304
    :cond_8
    :goto_3
    return v3

    .line 305
    :pswitch_7
    check-cast v4, Lׅ/bp1;

    .line 306
    .line 307
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 308
    .line 309
    const v0, 0x7f0d0036

    .line 310
    .line 311
    .line 312
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    check-cast p2, Ljava/lang/Boolean;

    .line 317
    .line 318
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 319
    .line 320
    .line 321
    move-result p2

    .line 322
    const v0, 0x7f0d00fa

    .line 323
    .line 324
    .line 325
    const v2, 0x7f0d0431

    .line 326
    .line 327
    .line 328
    invoke-interface {p1, v0, v2, p2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    return v3

    .line 332
    :pswitch_8
    check-cast v4, Lׅ/ko1;

    .line 333
    .line 334
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 335
    .line 336
    const p2, 0x7f0d015d

    .line 337
    .line 338
    .line 339
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    const p2, 0x7f0d005c

    .line 344
    .line 345
    .line 346
    invoke-interface {p1, p2, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    return v3

    .line 350
    :pswitch_9
    check-cast v4, Lcom/maxmpz/audioplayer/preference/BuiltinSkinsPreferenceCategory;

    .line 351
    .line 352
    sget v0, Lcom/maxmpz/audioplayer/preference/BuiltinSkinsPreferenceCategory;->B:I

    .line 353
    .line 354
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    check-cast p1, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;

    .line 358
    .line 359
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/preference/SkinRadioPreference;->getSkinInfo()Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    if-nez p1, :cond_9

    .line 364
    .line 365
    goto :goto_4

    .line 366
    :cond_9
    check-cast p2, Ljava/lang/Boolean;

    .line 367
    .line 368
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 369
    .line 370
    .line 371
    move-result p2

    .line 372
    if-eqz p2, :cond_a

    .line 373
    .line 374
    iget p2, p1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 375
    .line 376
    invoke-virtual {v4}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 389
    .line 390
    .line 391
    const-string v2, "theme_pak"

    .line 392
    .line 393
    iget-object p1, p1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 394
    .line 395
    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 396
    .line 397
    .line 398
    const-string p1, "theme_id"

    .line 399
    .line 400
    invoke-virtual {v1, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 401
    .line 402
    .line 403
    const/high16 p1, 0x10000

    .line 404
    .line 405
    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 409
    .line 410
    .line 411
    const/high16 p1, 0x10a0000

    .line 412
    .line 413
    const p2, 0x10a0001

    .line 414
    .line 415
    .line 416
    invoke-virtual {v0, p1, p2}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 417
    .line 418
    .line 419
    :cond_a
    const/4 v2, 0x1

    .line 420
    :goto_4
    return v2

    .line 421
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
