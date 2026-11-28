.class public final synthetic Lׅ/oq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/pq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/pq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/oq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/oq1;->B:Lׅ/pq1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 11

    .line 1
    iget p1, p0, Lׅ/oq1;->В:I

    .line 2
    .line 3
    const v0, 0x7f080205

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iget-object v2, p0, Lׅ/oq1;->B:Lׅ/pq1;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    packed-switch p1, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance p1, Lׅ/zp1;

    .line 15
    .line 16
    invoke-direct {p1, v3, v2}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v1, p1, v4}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 20
    .line 21
    .line 22
    return v3

    .line 23
    :pswitch_0
    new-instance p1, Lׅ/ma;

    .line 24
    .line 25
    iget-object v0, v2, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 26
    .line 27
    invoke-direct {p1, v0}, Lׅ/ma;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    iget-object v1, p1, Lׅ/ma;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    invoke-direct {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 35
    .line 36
    .line 37
    const v2, 0x7f0802ab

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const v2, 0x7f0802b0

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const v5, 0x7f0802b6

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v5, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v2, "\n\n"

    .line 67
    .line 68
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0, v4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    new-instance v1, Lׅ/ia;

    .line 87
    .line 88
    invoke-direct {v1, p1, v4}, Lׅ/ia;-><init>(Lׅ/ma;I)V

    .line 89
    .line 90
    .line 91
    const v2, 0x7f0808a3

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v1, Lׅ/l;

    .line 99
    .line 100
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setOnActivityResultListener(Lׅ/z91;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    new-instance v1, Lׅ/ja;

    .line 112
    .line 113
    invoke-direct {v1, v4, p1}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    new-instance v1, Lׅ/ia;

    .line 121
    .line 122
    invoke-direct {v1, p1, v3}, Lׅ/ia;-><init>(Lׅ/ma;I)V

    .line 123
    .line 124
    .line 125
    const v2, 0x7f0800f9

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v4, v2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setProgressButton(IILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    iput-object v0, p1, Lׅ/ma;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 137
    .line 138
    return v3

    .line 139
    :pswitch_1
    iget-object p1, v2, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 140
    .line 141
    new-instance v2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 142
    .line 143
    invoke-direct {v2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 144
    .line 145
    .line 146
    const v5, 0x7f080630

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    const v5, 0x7f080721

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v2, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-virtual {v0, v4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    new-instance v1, Lׅ/lo;

    .line 169
    .line 170
    invoke-direct {v1, p1, v4}, Lׅ/lo;-><init>(Landroid/app/Activity;I)V

    .line 171
    .line 172
    .line 173
    const p1, 0x7f080001

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 181
    .line 182
    .line 183
    return v3

    .line 184
    :pswitch_2
    iget-object p1, v2, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 185
    .line 186
    invoke-static {p1}, Lׅ/qq0;->C(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    if-nez v5, :cond_0

    .line 191
    .line 192
    new-instance v2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 193
    .line 194
    invoke-direct {v2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 195
    .line 196
    .line 197
    const v5, 0x7f080468

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v5}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    const v5, 0x7f08040f

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    new-array v6, v3, [Ljava/lang/Object;

    .line 212
    .line 213
    const-string v7, "888+"

    .line 214
    .line 215
    aput-object v7, v6, v4

    .line 216
    .line 217
    const v7, 0x7f0800c9

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, v7, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    const/4 v7, 0x2

    .line 225
    new-array v7, v7, [Ljava/lang/Object;

    .line 226
    .line 227
    aput-object v5, v7, v4

    .line 228
    .line 229
    aput-object v6, v7, v3

    .line 230
    .line 231
    const v4, 0x7f0803b6

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1, v4, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-virtual {v2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {p1, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1, v3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPreferVerticalButtons(Z)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 251
    .line 252
    .line 253
    goto :goto_0

    .line 254
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    const-string v0, "__DataAPI"

    .line 259
    .line 260
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    check-cast p1, Lׅ/fs;

    .line 265
    .line 266
    invoke-virtual {p1}, Lׅ/fs;->В()Lׅ/oc;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    new-instance v1, Lׅ/t8;

    .line 271
    .line 272
    const/16 v4, 0x8

    .line 273
    .line 274
    invoke-direct {v1, v4, v2}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, v1}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 278
    .line 279
    .line 280
    iget-object p1, p1, Lׅ/fs;->А:Lׅ/p20;

    .line 281
    .line 282
    iget-object p1, p1, Lׅ/p20;->В:Lׅ/gd;

    .line 283
    .line 284
    invoke-virtual {v1, p1}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 285
    .line 286
    .line 287
    new-instance v4, Lׅ/em0;

    .line 288
    .line 289
    const-string p1, "eq_presets._data"

    .line 290
    .line 291
    const-string v0, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 292
    .line 293
    const-string v5, "eq_presets.name"

    .line 294
    .line 295
    const-string v6, "parametric"

    .line 296
    .line 297
    filled-new-array {v5, v6, p1, v0}, [Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    iget-object p1, v2, Lׅ/js1;->Р:Lׅ/mg1;

    .line 302
    .line 303
    invoke-virtual {p1}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    invoke-virtual {p1}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    const-string v0, "exportableOnly"

    .line 316
    .line 317
    const-string v2, "1"

    .line 318
    .line 319
    invoke-virtual {p1, v0, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 324
    .line 325
    .line 326
    move-result-object v6

    .line 327
    const/4 v10, -0x1

    .line 328
    const/4 v8, -0x1

    .line 329
    const/4 v7, 0x0

    .line 330
    const/4 v9, 0x0

    .line 331
    invoke-direct/range {v4 .. v10}, Lׅ/em0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 332
    .line 333
    .line 334
    const-string p1, "parametric, eq_presets.name"

    .line 335
    .line 336
    iput-object p1, v4, Lׅ/em0;->у:Ljava/lang/String;

    .line 337
    .line 338
    invoke-virtual {v1, v4}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 339
    .line 340
    .line 341
    :goto_0
    return v3

    .line 342
    :pswitch_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    invoke-static {v2}, Lׅ/yp1;->J(Lׅ/js1;)V

    .line 346
    .line 347
    .line 348
    return v4

    .line 349
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
