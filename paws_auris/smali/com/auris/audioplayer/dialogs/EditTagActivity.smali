.class public Lcom/auris/audioplayer/dialogs/EditTagActivity;
.super Lcom/auris/audioplayer/dialogs/BaseTagActivity;
.source "_"


# static fields
.field public static final synthetic n:I


# instance fields
.field public l:Landroid/os/ParcelFileDescriptor;

.field public m:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static H(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x200

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    return-object p0
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    const-string v0, "EditTagActivity"

    .line 2
    .line 3
    const-string v1, "can\'t write mPath="

    .line 4
    .line 5
    const-string v2, "not writeable="

    .line 6
    .line 7
    invoke-super {p0, p1}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->onCreate(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_9

    .line 17
    .line 18
    :cond_0
    iget-boolean p1, p0, Lcom/auris/audioplayer/BaseDialogActivity;->d:Z

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x1

    .line 22
    if-nez p1, :cond_9

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    goto/16 :goto_9

    .line 29
    .line 30
    :cond_1
    new-instance v5, Lׅ/sl1;

    .line 31
    .line 32
    invoke-direct {v5}, Lׅ/sl1;-><init>()V

    .line 33
    .line 34
    .line 35
    :try_start_0
    invoke-static {p1}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    const/4 v7, 0x0

    .line 40
    const-string v8, "rw"

    .line 41
    .line 42
    if-nez v6, :cond_7

    .line 43
    .line 44
    :try_start_1
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 v9, 0x17

    .line 47
    .line 48
    if-lt v6, v9, :cond_2

    .line 49
    .line 50
    invoke-static {p1}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto/16 :goto_5

    .line 59
    .line 60
    :cond_2
    invoke-static {p1}, Lcom/auris/audioplayer/jni/NativeUtils;->native_file_writeable(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_3

    .line 65
    .line 66
    :goto_0
    const/4 p1, 0x1

    .line 67
    :goto_1
    const/4 v0, 0x0

    .line 68
    goto :goto_4

    .line 69
    :cond_3
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    new-instance v2, Ljava/io/File;

    .line 77
    .line 78
    invoke-direct {v2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2, v4}, Ljava/io/File;->setWritable(Z)Z

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, Lcom/auris/audioplayer/jni/NativeUtils;->native_file_writeable(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    if-eqz v2, :cond_4

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    :try_start_2
    invoke-virtual {v5, p0, p1}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 92
    .line 93
    .line 94
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    :try_start_3
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v6, v2, v8}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 102
    .line 103
    .line 104
    move-result-object v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 105
    goto :goto_2

    .line 106
    :catchall_1
    move-exception v2

    .line 107
    :try_start_4
    const-string v6, "SAFUtilsContext"

    .line 108
    .line 109
    const-string v8, ""

    .line 110
    .line 111
    invoke-static {v6, v8, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 112
    .line 113
    .line 114
    :cond_5
    :goto_2
    iput-object v7, p0, Lcom/auris/audioplayer/dialogs/EditTagActivity;->l:Landroid/os/ParcelFileDescriptor;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 115
    .line 116
    :try_start_5
    invoke-virtual {v5}, Lׅ/sl1;->close()V

    .line 117
    .line 118
    .line 119
    iget-object v2, p0, Lcom/auris/audioplayer/dialogs/EditTagActivity;->l:Landroid/os/ParcelFileDescriptor;

    .line 120
    .line 121
    if-eqz v2, :cond_6

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_6
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    const v0, 0x7f0d015c

    .line 132
    .line 133
    .line 134
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    new-instance v1, Lׅ/j41;

    .line 139
    .line 140
    invoke-direct {v1, p1, p1}, Lׅ/j41;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const p1, 0x7f0d0042

    .line 144
    .line 145
    .line 146
    invoke-interface {v0, p1, v3, v3, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    const/4 p1, 0x0

    .line 150
    const/4 v0, 0x1

    .line 151
    goto :goto_4

    .line 152
    :catchall_2
    move-exception p1

    .line 153
    invoke-virtual {v5}, Lׅ/sl1;->close()V

    .line 154
    .line 155
    .line 156
    throw p1

    .line 157
    :cond_7
    :goto_3
    invoke-virtual {v5, p0, p1, v8, v7}, Lׅ/sl1;->Р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/EditTagActivity;->l:Landroid/os/ParcelFileDescriptor;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 162
    .line 163
    if-eqz p1, :cond_8

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_8
    const/4 p1, 0x0

    .line 167
    goto :goto_1

    .line 168
    :goto_4
    invoke-virtual {v5}, Lׅ/sl1;->close()V

    .line 169
    .line 170
    .line 171
    if-nez p1, :cond_a

    .line 172
    .line 173
    if-nez v0, :cond_a

    .line 174
    .line 175
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 176
    .line 177
    invoke-direct {p1, p0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 178
    .line 179
    .line 180
    const v1, 0x7f0801ea

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    const v1, 0x7f080212

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance v1, Lׅ/xf;

    .line 195
    .line 196
    invoke-direct {v1, v4, p0}, Lׅ/xf;-><init>(ILjava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    const v2, 0x7f080252

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, v2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 210
    .line 211
    .line 212
    goto :goto_7

    .line 213
    :goto_5
    :try_start_6
    invoke-virtual {v5}, Lׅ/sl1;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 214
    .line 215
    .line 216
    goto :goto_6

    .line 217
    :catchall_3
    move-exception v0

    .line 218
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 219
    .line 220
    .line 221
    :goto_6
    throw p1

    .line 222
    :cond_9
    const/4 v0, 0x0

    .line 223
    :cond_a
    :goto_7
    const p1, 0x7f0801d4

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 227
    .line 228
    .line 229
    const p1, 0x7f0d0234

    .line 230
    .line 231
    .line 232
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    check-cast p1, Lcom/auris/widget/base/FastButton;

    .line 237
    .line 238
    const v1, 0x7f08081d

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1, v1}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 242
    .line 243
    .line 244
    const v1, 0x7f0d0233

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    check-cast v1, Lcom/auris/widget/base/FastButton;

    .line 252
    .line 253
    const v2, 0x7f0800f9

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1, v2}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 257
    .line 258
    .line 259
    new-instance v2, Lׅ/ez;

    .line 260
    .line 261
    invoke-direct {v2, p0, v3}, Lׅ/ez;-><init>(Lcom/auris/audioplayer/dialogs/EditTagActivity;I)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 265
    .line 266
    .line 267
    new-instance p1, Lׅ/ez;

    .line 268
    .line 269
    invoke-direct {p1, p0, v4}, Lׅ/ez;-><init>(Lcom/auris/audioplayer/dialogs/EditTagActivity;I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 273
    .line 274
    .line 275
    const p1, 0x7f0d0254

    .line 276
    .line 277
    .line 278
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    check-cast p1, Lcom/auris/widget/player/GenresPopupListLayout;

    .line 283
    .line 284
    new-instance v1, Lׅ/X;

    .line 285
    .line 286
    const/4 v2, 0x4

    .line 287
    invoke-direct {v1, v2, p0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    iput-object v1, p1, Lcom/auris/widget/player/GenresPopupListLayout;->D0:Lׅ/X;

    .line 291
    .line 292
    new-instance v1, Lׅ/ez;

    .line 293
    .line 294
    const/4 v2, 0x2

    .line 295
    invoke-direct {v1, p0, v2}, Lׅ/ez;-><init>(Lcom/auris/audioplayer/dialogs/EditTagActivity;I)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 299
    .line 300
    .line 301
    const p1, 0x7f0d06d1

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    check-cast p1, Landroid/widget/TextView;

    .line 309
    .line 310
    if-eqz p1, :cond_c

    .line 311
    .line 312
    sget-object v1, Lׅ/b40;->W0:Lׅ/dv1;

    .line 313
    .line 314
    iget-object v5, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 315
    .line 316
    invoke-static {v5}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 317
    .line 318
    .line 319
    move-result v5

    .line 320
    if-eqz v5, :cond_b

    .line 321
    .line 322
    const/16 v1, 0x8

    .line 323
    .line 324
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 325
    .line 326
    .line 327
    goto :goto_8

    .line 328
    :cond_b
    const v5, 0x7f08054e

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 336
    .line 337
    new-array v2, v2, [Ljava/lang/Object;

    .line 338
    .line 339
    aput-object v5, v2, v3

    .line 340
    .line 341
    aput-object v1, v2, v4

    .line 342
    .line 343
    const v1, 0x7f0803b6

    .line 344
    .line 345
    .line 346
    invoke-virtual {p0, v1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 351
    .line 352
    .line 353
    :cond_c
    :goto_8
    if-eqz v0, :cond_d

    .line 354
    .line 355
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 356
    .line 357
    .line 358
    :cond_d
    :goto_9
    return-void
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/EditTagActivity;->l:Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    const-string v1, "EditTagActivity"

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 15
    .line 16
    .line 17
    :cond_0
    :goto_0
    invoke-super {p0}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->onDestroy()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
