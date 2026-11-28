.class public final Lcom/maxmpz/widget/app/B;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/l81;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lׅ/xf0;

.field public final B:Landroid/app/Activity;

.field public final X:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/xf0;

    .line 5
    .line 6
    invoke-direct {v0}, Lׅ/xf0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/widget/app/B;->A:Lׅ/xf0;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/maxmpz/widget/app/B;->B:Landroid/app/Activity;

    .line 12
    .line 13
    const v0, 0x7f0d015b

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    const p1, 0x7f0d0189

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/B;->A:Lׅ/xf0;

    .line 5
    .line 6
    if-ne p2, p1, :cond_4

    .line 7
    .line 8
    iget-object p1, p0, Lcom/maxmpz/widget/app/B;->B:Landroid/app/Activity;

    .line 9
    .line 10
    if-ne p5, p1, :cond_3

    .line 11
    .line 12
    iget-object p1, p0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/xf0;->х()Lׅ/wf0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :goto_0
    invoke-virtual {p1}, Lׅ/wf0;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Lׅ/wf0;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    iget-object p3, p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 36
    .line 37
    if-eqz p3, :cond_0

    .line 38
    .line 39
    iget-object p3, p3, Lcom/maxmpz/widget/app/PseudoAlertDialog;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 40
    .line 41
    iget v5, p3, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    iget-object v1, p0, Lcom/maxmpz/widget/app/B;->X:Lcom/maxmpz/widget/MsgBus;

    .line 45
    .line 46
    const v3, 0x7f0d0180

    .line 47
    .line 48
    .line 49
    const/4 v4, 0x3

    .line 50
    move-object v2, p0

    .line 51
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    move-object v2, p0

    .line 56
    :goto_1
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/app/B;->В(Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move-object v2, p0

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move-object v2, p0

    .line 63
    invoke-virtual {v0}, Lׅ/xf0;->clear()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    move-object v2, p0

    .line 68
    goto/16 :goto_4

    .line 69
    .line 70
    :cond_4
    move-object v2, p0

    .line 71
    const p1, 0x7f0d0181

    .line 72
    .line 73
    .line 74
    if-ne p2, p1, :cond_12

    .line 75
    .line 76
    invoke-virtual {v0, p4}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 81
    .line 82
    if-nez p1, :cond_5

    .line 83
    .line 84
    goto/16 :goto_4

    .line 85
    .line 86
    :cond_5
    const/4 p2, -0x5

    .line 87
    if-eq p3, p2, :cond_11

    .line 88
    .line 89
    const/4 p2, -0x4

    .line 90
    if-eq p3, p2, :cond_10

    .line 91
    .line 92
    const/4 p2, -0x3

    .line 93
    if-eq p3, p2, :cond_f

    .line 94
    .line 95
    const/4 p2, -0x2

    .line 96
    if-eq p3, p2, :cond_e

    .line 97
    .line 98
    const/4 p2, -0x1

    .line 99
    if-eq p3, p2, :cond_d

    .line 100
    .line 101
    const/4 p2, 0x1

    .line 102
    if-eq p3, p2, :cond_b

    .line 103
    .line 104
    const/4 p4, 0x2

    .line 105
    if-eq p3, p4, :cond_c

    .line 106
    .line 107
    const/4 p4, 0x4

    .line 108
    if-eq p3, p4, :cond_9

    .line 109
    .line 110
    const/16 p4, 0x9

    .line 111
    .line 112
    if-eq p3, p4, :cond_7

    .line 113
    .line 114
    const/16 p2, 0xb

    .line 115
    .line 116
    if-eq p3, p2, :cond_6

    .line 117
    .line 118
    packed-switch p3, :pswitch_data_0

    .line 119
    .line 120
    .line 121
    goto/16 :goto_4

    .line 122
    .line 123
    :pswitch_0
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->P:Landroid/content/DialogInterface$OnShowListener;

    .line 124
    .line 125
    if-eqz p2, :cond_12

    .line 126
    .line 127
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 128
    .line 129
    invoke-interface {p2, p1}, Landroid/content/DialogInterface$OnShowListener;->onShow(Landroid/content/DialogInterface;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :pswitch_1
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->К:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 134
    .line 135
    instance-of p3, p2, Lׅ/l10;

    .line 136
    .line 137
    if-eqz p3, :cond_12

    .line 138
    .line 139
    instance-of p3, p5, Ljava/lang/Boolean;

    .line 140
    .line 141
    if-eqz p3, :cond_12

    .line 142
    .line 143
    check-cast p2, Lׅ/l10;

    .line 144
    .line 145
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 146
    .line 147
    check-cast p5, Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 150
    .line 151
    .line 152
    move-result p3

    .line 153
    iget p4, p2, Lׅ/l10;->В:I

    .line 154
    .line 155
    const-string p5, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 156
    .line 157
    packed-switch p4, :pswitch_data_1

    .line 158
    .line 159
    .line 160
    iget-object p2, p2, Lׅ/l10;->А:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast p2, Lׅ/s;

    .line 163
    .line 164
    invoke-virtual {p2, p3}, Lׅ/s;->n(Z)V

    .line 165
    .line 166
    .line 167
    invoke-static {p1, p5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setPositiveButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :pswitch_2
    iget-object p4, p2, Lׅ/l10;->B:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast p4, Lׅ/m10;

    .line 177
    .line 178
    iget-object p4, p4, Lׅ/m10;->y:Lׅ/s;

    .line 179
    .line 180
    invoke-virtual {p4, p3}, Lׅ/s;->n(Z)V

    .line 181
    .line 182
    .line 183
    invoke-static {p1, p5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setPositiveButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 187
    .line 188
    .line 189
    invoke-virtual {p2}, Lׅ/l10;->В()V

    .line 190
    .line 191
    .line 192
    :goto_2
    return-void

    .line 193
    :pswitch_3
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Н:Lׅ/r81;

    .line 194
    .line 195
    if-eqz p1, :cond_12

    .line 196
    .line 197
    instance-of p2, p5, Lׅ/k81;

    .line 198
    .line 199
    if-eqz p2, :cond_12

    .line 200
    .line 201
    check-cast p5, Lׅ/k81;

    .line 202
    .line 203
    iget-object p2, p5, Lׅ/k81;->В:[I

    .line 204
    .line 205
    invoke-interface {p1, p2}, Lׅ/r81;->A([I)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_6
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->K:Lׅ/s81;

    .line 210
    .line 211
    if-eqz p1, :cond_12

    .line 212
    .line 213
    instance-of p2, p5, Lcom/maxmpz/widget/app/ActivityResult;

    .line 214
    .line 215
    if-eqz p2, :cond_12

    .line 216
    .line 217
    check-cast p5, Lcom/maxmpz/widget/app/ActivityResult;

    .line 218
    .line 219
    iget p2, p5, Lcom/maxmpz/widget/app/ActivityResult;->request:I

    .line 220
    .line 221
    iget p3, p5, Lcom/maxmpz/widget/app/ActivityResult;->result:I

    .line 222
    .line 223
    iget-object p4, p5, Lcom/maxmpz/widget/app/ActivityResult;->data:Landroid/content/Intent;

    .line 224
    .line 225
    invoke-interface {p1, p2, p3, p4}, Lׅ/s81;->А(IILandroid/content/Intent;)V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_7
    iget-object p3, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->X:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 230
    .line 231
    if-eqz p3, :cond_12

    .line 232
    .line 233
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 234
    .line 235
    sget-object p4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 236
    .line 237
    const/4 v0, 0x0

    .line 238
    if-ne p5, p4, :cond_8

    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_8
    const/4 p2, 0x0

    .line 242
    :goto_3
    invoke-interface {p3, p1, v0, p2}, Landroid/content/DialogInterface$OnMultiChoiceClickListener;->onClick(Landroid/content/DialogInterface;IZ)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_9
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->у:Landroid/content/DialogInterface$OnClickListener;

    .line 247
    .line 248
    if-eqz p2, :cond_a

    .line 249
    .line 250
    instance-of p3, p5, Lׅ/o81;

    .line 251
    .line 252
    if-eqz p3, :cond_12

    .line 253
    .line 254
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 255
    .line 256
    check-cast p5, Lׅ/o81;

    .line 257
    .line 258
    iget p3, p5, Lׅ/o81;->В:I

    .line 259
    .line 260
    invoke-interface {p2, p1, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :cond_a
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->К:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 265
    .line 266
    if-eqz p2, :cond_12

    .line 267
    .line 268
    instance-of p3, p5, Lׅ/o81;

    .line 269
    .line 270
    if-eqz p3, :cond_12

    .line 271
    .line 272
    check-cast p5, Lׅ/o81;

    .line 273
    .line 274
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 275
    .line 276
    iget p3, p5, Lׅ/o81;->В:I

    .line 277
    .line 278
    iget-boolean p4, p5, Lׅ/o81;->B:Z

    .line 279
    .line 280
    invoke-interface {p2, p1, p3, p4}, Landroid/content/DialogInterface$OnMultiChoiceClickListener;->onClick(Landroid/content/DialogInterface;IZ)V

    .line 281
    .line 282
    .line 283
    return-void

    .line 284
    :cond_b
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->x:Landroid/content/DialogInterface$OnCancelListener;

    .line 285
    .line 286
    if-eqz p2, :cond_c

    .line 287
    .line 288
    iget-object p3, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 289
    .line 290
    invoke-interface {p2, p3}, Landroid/content/DialogInterface$OnCancelListener;->onCancel(Landroid/content/DialogInterface;)V

    .line 291
    .line 292
    .line 293
    :cond_c
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/B;->В(Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :cond_d
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->A:Landroid/content/DialogInterface$OnClickListener;

    .line 298
    .line 299
    if-eqz p2, :cond_12

    .line 300
    .line 301
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 302
    .line 303
    invoke-interface {p2, p1, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :cond_e
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->х:Landroid/content/DialogInterface$OnClickListener;

    .line 308
    .line 309
    if-eqz p2, :cond_12

    .line 310
    .line 311
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 312
    .line 313
    invoke-interface {p2, p1, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 314
    .line 315
    .line 316
    return-void

    .line 317
    :cond_f
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Х:Landroid/content/DialogInterface$OnClickListener;

    .line 318
    .line 319
    if-eqz p2, :cond_12

    .line 320
    .line 321
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 322
    .line 323
    invoke-interface {p2, p1, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 324
    .line 325
    .line 326
    return-void

    .line 327
    :cond_10
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->H:Landroid/content/DialogInterface$OnClickListener;

    .line 328
    .line 329
    if-eqz p2, :cond_12

    .line 330
    .line 331
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 332
    .line 333
    invoke-interface {p2, p1, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :cond_11
    iget-object p2, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->Р:Landroid/content/DialogInterface$OnClickListener;

    .line 338
    .line 339
    if-eqz p2, :cond_12

    .line 340
    .line 341
    iget-object p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 342
    .line 343
    invoke-interface {p2, p1, p3}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 344
    .line 345
    .line 346
    :cond_12
    :goto_4
    return-void

    .line 347
    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_3
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_2
    .end packed-switch
.end method

.method public final В(Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->y:Landroid/content/DialogInterface$OnDismissListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->А:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/maxmpz/widget/app/B;->A:Lׅ/xf0;

    .line 14
    .line 15
    iget v1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lׅ/xf0;->remove(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->x:Lׅ/xf0;

    .line 21
    .line 22
    iget v1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lׅ/xf0;->remove(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;->y:Lׅ/xf0;

    .line 28
    .line 29
    iget p1, p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->mSerial:I

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lׅ/xf0;->remove(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/maxmpz/widget/app/B;->B:Landroid/app/Activity;

    .line 35
    .line 36
    check-cast p1, Lׅ/m81;

    .line 37
    .line 38
    invoke-interface {p1}, Lׅ/m81;->getActivityHelper()Lׅ/l2;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lׅ/l2;->А()V

    .line 43
    .line 44
    .line 45
    return-void
.end method
