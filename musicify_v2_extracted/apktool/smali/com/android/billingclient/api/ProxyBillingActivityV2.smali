.class public Lcom/android/billingclient/api/ProxyBillingActivityV2;
.super Le/i;
.source "MusicApp"


# annotations
.annotation build Lcom/google/android/apps/common/proguard/UsedByReflection;
    value = "PlatformActivityProxy"
.end annotation


# instance fields
.field public W:Lh/g;

.field public X:Lh/g;

.field public Y:Lh/g;

.field public Z:Lh/g;

.field public a0:Lh/g;

.field public b0:Lh/g;

.field public c0:Landroid/os/ResultReceiver;

.field public d0:Landroid/os/ResultReceiver;

.field public e0:Landroid/os/ResultReceiver;

.field public f0:Landroid/os/ResultReceiver;

.field public g0:Landroid/os/ResultReceiver;

.field public h0:Landroid/os/ResultReceiver;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Le/i;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final M()Lk2/d$a;
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x24

    .line 4
    .line 5
    const/16 v2, 0x21

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/16 v4, 0x22

    .line 9
    .line 10
    if-lt v0, v1, :cond_2

    .line 11
    .line 12
    new-instance v1, Lk2/d$a;

    .line 13
    .line 14
    invoke-static {}, Landroid/app/ActivityOptions;->makeBasic()Landroid/app/ActivityOptions;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    invoke-direct {v1, v5}, Lk2/d$a;-><init>(Landroid/app/ActivityOptions;)V

    .line 19
    .line 20
    .line 21
    if-lt v0, v4, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    invoke-static {v5, v0}, Lk2/b;->b(Landroid/app/ActivityOptions;I)V

    .line 25
    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_0
    if-lt v0, v2, :cond_1

    .line 29
    .line 30
    invoke-static {v5, v3}, Lk2/c;->a(Landroid/app/ActivityOptions;Z)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-object v1

    .line 34
    :cond_2
    if-lt v0, v4, :cond_5

    .line 35
    .line 36
    new-instance v1, Lk2/d$a;

    .line 37
    .line 38
    invoke-static {}, Landroid/app/ActivityOptions;->makeBasic()Landroid/app/ActivityOptions;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-direct {v1, v5}, Lk2/d$a;-><init>(Landroid/app/ActivityOptions;)V

    .line 43
    .line 44
    .line 45
    if-lt v0, v4, :cond_3

    .line 46
    .line 47
    invoke-static {v5, v3}, Lk2/b;->b(Landroid/app/ActivityOptions;I)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_3
    if-lt v0, v2, :cond_4

    .line 52
    .line 53
    invoke-static {v5, v3}, Lk2/c;->a(Landroid/app/ActivityOptions;Z)V

    .line 54
    .line 55
    .line 56
    :cond_4
    return-object v1

    .line 57
    :cond_5
    const/4 v0, 0x0

    .line 58
    return-object v0
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 11

    .line 1
    invoke-super {p0, p1}, Le/i;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Li/g;

    .line 5
    .line 6
    invoke-direct {v0}, Li/a;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, LK2/K;

    .line 10
    .line 11
    invoke-direct {v1, p0}, LK2/K;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Le/i;->L(Li/a;Lh/b;)Lh/c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lh/g;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->W:Lh/g;

    .line 21
    .line 22
    new-instance v0, Li/g;

    .line 23
    .line 24
    invoke-direct {v0}, Li/a;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v1, LM0/k;

    .line 28
    .line 29
    invoke-direct {v1, p0}, LM0/k;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, v1}, Le/i;->L(Li/a;Lh/b;)Lh/c;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lh/g;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->X:Lh/g;

    .line 39
    .line 40
    new-instance v0, Li/g;

    .line 41
    .line 42
    invoke-direct {v0}, Li/a;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v1, LO6/a;

    .line 46
    .line 47
    invoke-direct {v1, p0}, LO6/a;-><init>(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0, v1}, Le/i;->L(Li/a;Lh/b;)Lh/c;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lh/g;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->Y:Lh/g;

    .line 57
    .line 58
    new-instance v0, Li/g;

    .line 59
    .line 60
    invoke-direct {v0}, Li/a;-><init>()V

    .line 61
    .line 62
    .line 63
    new-instance v1, LE5/b;

    .line 64
    .line 65
    invoke-direct {v1, p0}, LE5/b;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0, v1}, Le/i;->L(Li/a;Lh/b;)Lh/c;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lh/g;

    .line 73
    .line 74
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->Z:Lh/g;

    .line 75
    .line 76
    new-instance v0, Li/g;

    .line 77
    .line 78
    invoke-direct {v0}, Li/a;-><init>()V

    .line 79
    .line 80
    .line 81
    new-instance v1, LDf/d;

    .line 82
    .line 83
    invoke-direct {v1, p0}, LDf/d;-><init>(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0, v1}, Le/i;->L(Li/a;Lh/b;)Lh/c;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Lh/g;

    .line 91
    .line 92
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->a0:Lh/g;

    .line 93
    .line 94
    new-instance v0, Li/g;

    .line 95
    .line 96
    invoke-direct {v0}, Li/a;-><init>()V

    .line 97
    .line 98
    .line 99
    new-instance v1, LE6/a;

    .line 100
    .line 101
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object p0, v1, LE6/a;->a:Ljava/lang/Object;

    .line 105
    .line 106
    invoke-virtual {p0, v0, v1}, Le/i;->L(Li/a;Lh/b;)Lh/c;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lh/g;

    .line 111
    .line 112
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->b0:Lh/g;

    .line 113
    .line 114
    const-string v0, "subscription_management_action_result_receiver"

    .line 115
    .line 116
    const-string v1, "billing_program_information_dialog_result_receiver"

    .line 117
    .line 118
    const-string v2, "launch_external_link_result_receiver"

    .line 119
    .line 120
    const-string v3, "external_offer_flow_result_receiver"

    .line 121
    .line 122
    const-string v4, "external_payment_dialog_result_receiver"

    .line 123
    .line 124
    const-string v5, "alternative_billing_only_dialog_result_receiver"

    .line 125
    .line 126
    if-nez p1, :cond_5

    .line 127
    .line 128
    const-string p1, "ProxyBillingActivityV2"

    .line 129
    .line 130
    const-string v6, "Launching Play Store billing dialog"

    .line 131
    .line 132
    invoke-static {p1, v6}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    const-string v6, "ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT"

    .line 140
    .line 141
    invoke-virtual {p1, v6}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    const-string v7, "pendingIntent.intentSender"

    .line 146
    .line 147
    const-string v8, "pendingIntent"

    .line 148
    .line 149
    const/4 v9, 0x0

    .line 150
    const/4 v10, 0x0

    .line 151
    if-eqz p1, :cond_0

    .line 152
    .line 153
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1, v6}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Landroid/app/PendingIntent;

    .line 162
    .line 163
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v0, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Landroid/os/ResultReceiver;

    .line 172
    .line 173
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->c0:Landroid/os/ResultReceiver;

    .line 174
    .line 175
    iget-object p0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->W:Lh/g;

    .line 176
    .line 177
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    new-instance v0, Lh/j;

    .line 188
    .line 189
    invoke-direct {v0, p1, v9, v10, v10}, Lh/j;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 190
    .line 191
    .line 192
    invoke-static {}, Lcom/android/billingclient/api/ProxyBillingActivityV2;->M()Lk2/d$a;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p0, v0, p1}, Lh/g;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    const-string v5, "external_payment_dialog_pending_intent"

    .line 205
    .line 206
    invoke-virtual {p1, v5}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    if-eqz p1, :cond_1

    .line 211
    .line 212
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-virtual {p1, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Landroid/app/PendingIntent;

    .line 221
    .line 222
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v0, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    check-cast v0, Landroid/os/ResultReceiver;

    .line 231
    .line 232
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->d0:Landroid/os/ResultReceiver;

    .line 233
    .line 234
    iget-object p0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->X:Lh/g;

    .line 235
    .line 236
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    new-instance v0, Lh/j;

    .line 247
    .line 248
    invoke-direct {v0, p1, v9, v10, v10}, Lh/j;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 249
    .line 250
    .line 251
    invoke-static {}, Lcom/android/billingclient/api/ProxyBillingActivityV2;->M()Lk2/d$a;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    invoke-virtual {p0, v0, p1}, Lh/g;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    const-string v4, "external_offer_flow_pending_intent"

    .line 264
    .line 265
    invoke-virtual {p1, v4}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    if-eqz p1, :cond_2

    .line 270
    .line 271
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p1, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    check-cast p1, Landroid/app/PendingIntent;

    .line 280
    .line 281
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    check-cast v0, Landroid/os/ResultReceiver;

    .line 290
    .line 291
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->e0:Landroid/os/ResultReceiver;

    .line 292
    .line 293
    iget-object p0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->Y:Lh/g;

    .line 294
    .line 295
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    new-instance v0, Lh/j;

    .line 306
    .line 307
    invoke-direct {v0, p1, v9, v10, v10}, Lh/j;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 308
    .line 309
    .line 310
    invoke-static {}, Lcom/android/billingclient/api/ProxyBillingActivityV2;->M()Lk2/d$a;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    invoke-virtual {p0, v0, p1}, Lh/g;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 315
    .line 316
    .line 317
    return-void

    .line 318
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    const-string v3, "launch_external_link_flow_pending_intent"

    .line 323
    .line 324
    invoke-virtual {p1, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-eqz p1, :cond_3

    .line 329
    .line 330
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    invoke-virtual {p1, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    check-cast p1, Landroid/app/PendingIntent;

    .line 339
    .line 340
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    check-cast v0, Landroid/os/ResultReceiver;

    .line 349
    .line 350
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->f0:Landroid/os/ResultReceiver;

    .line 351
    .line 352
    iget-object p0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->Z:Lh/g;

    .line 353
    .line 354
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    new-instance v0, Lh/j;

    .line 365
    .line 366
    invoke-direct {v0, p1, v9, v10, v10}, Lh/j;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 367
    .line 368
    .line 369
    invoke-static {}, Lcom/android/billingclient/api/ProxyBillingActivityV2;->M()Lk2/d$a;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    invoke-virtual {p0, v0, p1}, Lh/g;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 374
    .line 375
    .line 376
    return-void

    .line 377
    :cond_3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    const-string v2, "billing_program_information_dialog_pending_intent"

    .line 382
    .line 383
    invoke-virtual {p1, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 384
    .line 385
    .line 386
    move-result p1

    .line 387
    if-eqz p1, :cond_4

    .line 388
    .line 389
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 390
    .line 391
    .line 392
    move-result-object p1

    .line 393
    invoke-virtual {p1, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    check-cast p1, Landroid/app/PendingIntent;

    .line 398
    .line 399
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    check-cast v0, Landroid/os/ResultReceiver;

    .line 408
    .line 409
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->g0:Landroid/os/ResultReceiver;

    .line 410
    .line 411
    iget-object p0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->a0:Lh/g;

    .line 412
    .line 413
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 417
    .line 418
    .line 419
    move-result-object p1

    .line 420
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    new-instance v0, Lh/j;

    .line 424
    .line 425
    invoke-direct {v0, p1, v9, v10, v10}, Lh/j;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 426
    .line 427
    .line 428
    invoke-static {}, Lcom/android/billingclient/api/ProxyBillingActivityV2;->M()Lk2/d$a;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    invoke-virtual {p0, v0, p1}, Lh/g;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 433
    .line 434
    .line 435
    return-void

    .line 436
    :cond_4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    const-string v1, "SUBSCRIPTION_MANAGEMENT_INTENT"

    .line 441
    .line 442
    invoke-virtual {p1, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 443
    .line 444
    .line 445
    move-result p1

    .line 446
    if-eqz p1, :cond_b

    .line 447
    .line 448
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 449
    .line 450
    .line 451
    move-result-object p1

    .line 452
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 453
    .line 454
    .line 455
    move-result-object p1

    .line 456
    check-cast p1, Landroid/app/PendingIntent;

    .line 457
    .line 458
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    invoke-virtual {v1, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    check-cast v0, Landroid/os/ResultReceiver;

    .line 467
    .line 468
    iput-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->h0:Landroid/os/ResultReceiver;

    .line 469
    .line 470
    iget-object p0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->b0:Lh/g;

    .line 471
    .line 472
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    .line 476
    .line 477
    .line 478
    move-result-object p1

    .line 479
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    new-instance v0, Lh/j;

    .line 483
    .line 484
    invoke-direct {v0, p1, v9, v10, v10}, Lh/j;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 485
    .line 486
    .line 487
    invoke-static {}, Lcom/android/billingclient/api/ProxyBillingActivityV2;->M()Lk2/d$a;

    .line 488
    .line 489
    .line 490
    move-result-object p1

    .line 491
    invoke-virtual {p0, v0, p1}, Lh/g;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 492
    .line 493
    .line 494
    return-void

    .line 495
    :cond_5
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 496
    .line 497
    .line 498
    move-result v6

    .line 499
    if-eqz v6, :cond_6

    .line 500
    .line 501
    invoke-virtual {p1, v5}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    check-cast v5, Landroid/os/ResultReceiver;

    .line 506
    .line 507
    iput-object v5, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->c0:Landroid/os/ResultReceiver;

    .line 508
    .line 509
    :cond_6
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 510
    .line 511
    .line 512
    move-result v5

    .line 513
    if-eqz v5, :cond_7

    .line 514
    .line 515
    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    check-cast v4, Landroid/os/ResultReceiver;

    .line 520
    .line 521
    iput-object v4, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->d0:Landroid/os/ResultReceiver;

    .line 522
    .line 523
    :cond_7
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 524
    .line 525
    .line 526
    move-result v4

    .line 527
    if-eqz v4, :cond_8

    .line 528
    .line 529
    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 530
    .line 531
    .line 532
    move-result-object v3

    .line 533
    check-cast v3, Landroid/os/ResultReceiver;

    .line 534
    .line 535
    iput-object v3, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->e0:Landroid/os/ResultReceiver;

    .line 536
    .line 537
    :cond_8
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 538
    .line 539
    .line 540
    move-result v3

    .line 541
    if-eqz v3, :cond_9

    .line 542
    .line 543
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 544
    .line 545
    .line 546
    move-result-object v2

    .line 547
    check-cast v2, Landroid/os/ResultReceiver;

    .line 548
    .line 549
    iput-object v2, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->f0:Landroid/os/ResultReceiver;

    .line 550
    .line 551
    :cond_9
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 552
    .line 553
    .line 554
    move-result v2

    .line 555
    if-eqz v2, :cond_a

    .line 556
    .line 557
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 558
    .line 559
    .line 560
    move-result-object v1

    .line 561
    check-cast v1, Landroid/os/ResultReceiver;

    .line 562
    .line 563
    iput-object v1, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->g0:Landroid/os/ResultReceiver;

    .line 564
    .line 565
    :cond_a
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 566
    .line 567
    .line 568
    move-result v1

    .line 569
    if-eqz v1, :cond_b

    .line 570
    .line 571
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    check-cast p1, Landroid/os/ResultReceiver;

    .line 576
    .line 577
    iput-object p1, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->h0:Landroid/os/ResultReceiver;

    .line 578
    .line 579
    :cond_b
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Le/i;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->c0:Landroid/os/ResultReceiver;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v1, "alternative_billing_only_dialog_result_receiver"

    .line 9
    .line 10
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->d0:Landroid/os/ResultReceiver;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const-string v1, "external_payment_dialog_result_receiver"

    .line 18
    .line 19
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->e0:Landroid/os/ResultReceiver;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    const-string v1, "external_offer_flow_result_receiver"

    .line 27
    .line 28
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->f0:Landroid/os/ResultReceiver;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    const-string v1, "launch_external_link_result_receiver"

    .line 36
    .line 37
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 38
    .line 39
    .line 40
    :cond_3
    iget-object v0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->g0:Landroid/os/ResultReceiver;

    .line 41
    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    const-string v1, "billing_program_information_dialog_result_receiver"

    .line 45
    .line 46
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 47
    .line 48
    .line 49
    :cond_4
    iget-object p0, p0, Lcom/android/billingclient/api/ProxyBillingActivityV2;->h0:Landroid/os/ResultReceiver;

    .line 50
    .line 51
    if-eqz p0, :cond_5

    .line 52
    .line 53
    const-string v0, "subscription_management_action_result_receiver"

    .line 54
    .line 55
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    return-void
.end method
