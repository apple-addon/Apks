.class public Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field public static final m:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/EditText;

.field public e:Landroid/widget/Button;

.field public f:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public g:Landroid/widget/ImageView;

.field public h:Landroid/widget/CheckBox;

.field public i:Landroid/widget/ImageButton;

.field public j:J

.field public k:Ljava/lang/String;

.field public l:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->m:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->j:J

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->k:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Landroid/os/Handler;

    .line 13
    .line 14
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$d;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->l:Landroid/os/Handler;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->j:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic B3()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->m:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->K3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->e:Landroid/widget/Button;

    .line 12
    .line 13
    new-instance v1, LB4/m0;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LB4/m0;-><init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private initUI()V
    .locals 7

    .line 1
    const v0, 0x7f0a094a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const v1, 0x7f1300ea

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 14
    .line 15
    .line 16
    const v0, 0x7f0a03e9

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/widget/ImageButton;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->i:Landroid/widget/ImageButton;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->i:Landroid/widget/ImageButton;

    .line 32
    .line 33
    const v1, 0x7f1300fa

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->i:Landroid/widget/ImageButton;

    .line 44
    .line 45
    new-instance v1, LB4/l0;

    .line 46
    .line 47
    invoke-direct {v1, p0}, LB4/l0;-><init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    const v0, 0x7f0a0874

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/widget/TextView;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->a:Landroid/widget/TextView;

    .line 63
    .line 64
    const v0, 0x7f0a02c3

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/EditText;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->d:Landroid/widget/EditText;

    .line 74
    .line 75
    const v0, 0x7f0a0137

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Landroid/widget/TextView;

    .line 83
    .line 84
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->b:Landroid/widget/TextView;

    .line 85
    .line 86
    const v0, 0x7f0a0136

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroid/widget/CheckBox;

    .line 94
    .line 95
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->h:Landroid/widget/CheckBox;

    .line 96
    .line 97
    const v0, 0x7f0a0895

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Landroid/widget/ImageView;

    .line 105
    .line 106
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->g:Landroid/widget/ImageView;

    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->g:Landroid/widget/ImageView;

    .line 113
    .line 114
    const/4 v2, 0x0

    .line 115
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 116
    .line 117
    .line 118
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->h:Landroid/widget/CheckBox;

    .line 123
    .line 124
    const v3, 0x7f0804c4

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 128
    .line 129
    .line 130
    const v0, 0x7f0a03f3

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Landroid/widget/TextView;

    .line 138
    .line 139
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 140
    .line 141
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 146
    .line 147
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 148
    .line 149
    .line 150
    const v0, 0x7f0a012a

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, Landroid/widget/Button;

    .line 158
    .line 159
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->e:Landroid/widget/Button;

    .line 160
    .line 161
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->e:Landroid/widget/Button;

    .line 166
    .line 167
    const v2, 0x7f08048b

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 171
    .line 172
    .line 173
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    const-string v1, "email"

    .line 178
    .line 179
    const v2, 0x7f130772

    .line 180
    .line 181
    .line 182
    const-string v3, "mobile"

    .line 183
    .line 184
    const v4, 0x7f13077a

    .line 185
    .line 186
    .line 187
    const-string v5, "  |  "

    .line 188
    .line 189
    if-eqz v0, :cond_1

    .line 190
    .line 191
    const v0, 0x7f1301e0

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 199
    .line 200
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isPhoneAccount()Z

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    if-eqz v6, :cond_0

    .line 205
    .line 206
    new-instance v1, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 222
    .line 223
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    iput-object v3, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->k:Ljava/lang/String;

    .line 235
    .line 236
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->getPhoneCodeTime()J

    .line 241
    .line 242
    .line 243
    move-result-wide v2

    .line 244
    iput-wide v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->j:J

    .line 245
    .line 246
    goto/16 :goto_1

    .line 247
    .line 248
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 264
    .line 265
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->k:Ljava/lang/String;

    .line 277
    .line 278
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getMailCodeTime()J

    .line 283
    .line 284
    .line 285
    move-result-wide v3

    .line 286
    iput-wide v3, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->j:J

    .line 287
    .line 288
    :goto_0
    move-object v1, v2

    .line 289
    goto :goto_1

    .line 290
    :cond_1
    const v0, 0x7f1301df

    .line 291
    .line 292
    .line 293
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 298
    .line 299
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 304
    .line 305
    .line 306
    move-result v6

    .line 307
    if-eqz v6, :cond_2

    .line 308
    .line 309
    new-instance v3, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 325
    .line 326
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->k:Ljava/lang/String;

    .line 338
    .line 339
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getMailCodeTime()J

    .line 344
    .line 345
    .line 346
    move-result-wide v3

    .line 347
    iput-wide v3, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->j:J

    .line 348
    .line 349
    goto :goto_0

    .line 350
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 351
    .line 352
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 353
    .line 354
    .line 355
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 366
    .line 367
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    iput-object v3, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->k:Ljava/lang/String;

    .line 379
    .line 380
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->getPhoneCodeTime()J

    .line 385
    .line 386
    .line 387
    move-result-wide v2

    .line 388
    iput-wide v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->j:J

    .line 389
    .line 390
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->b:Landroid/widget/TextView;

    .line 391
    .line 392
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 393
    .line 394
    .line 395
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->a:Landroid/widget/TextView;

    .line 396
    .line 397
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->K3()V

    .line 401
    .line 402
    .line 403
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->F3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->h:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->G3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->H3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final D3()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/hiby/music/sdk/util/DspUtil;->getAPPLanguage(Landroid/content/Context;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->m:Lorg/apache/log4j/Logger;

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "language "

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final E3()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    return-void
.end method

.method public final synthetic F3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->I3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final G3()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->D3()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const-string v2, ""

    .line 22
    .line 23
    const/4 v3, 0x4

    .line 24
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/user/UserManager;->sendEmailCode(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$c;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final H3()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 18
    .line 19
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v4, 0x4

    .line 24
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->getMobileCode(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/user/Call;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$b;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final I3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->h:Landroid/widget/CheckBox;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const v0, 0x7f1301e4

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->d:Landroid/widget/EditText;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    const v0, 0x7f13078b

    .line 33
    .line 34
    .line 35
    invoke-static {p0, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-static {p0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    const v0, 0x7f130158

    .line 46
    .line 47
    .line 48
    invoke-static {p0, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 57
    .line 58
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->f:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->deleteUser(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$e;

    .line 73
    .line 74
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public J3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->K3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final K3()V
    .locals 8

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->j:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x3e8

    .line 9
    .line 10
    div-long/2addr v0, v2

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->getCodeValidTime()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    int-to-long v4, v4

    .line 20
    cmp-long v6, v0, v4

    .line 21
    .line 22
    if-lez v6, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 25
    .line 26
    const v1, 0x7f1302e3

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 37
    .line 38
    const v2, 0x7f0603d8

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-instance v6, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const v7, 0x7f1305a5

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v7, "("

    .line 67
    .line 68
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    sub-long/2addr v4, v0

    .line 72
    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v0, ")"

    .line 76
    .line 77
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 85
    .line 86
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 94
    .line 95
    const v4, 0x7f0603d7

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1, v4}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->c:Landroid/widget/TextView;

    .line 102
    .line 103
    const/4 v1, 0x0

    .line 104
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->l:Landroid/os/Handler;

    .line 108
    .line 109
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 110
    .line 111
    .line 112
    :goto_0
    return-void
.end method

.method public final synthetic lambda$initUI$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/16 v0, 0x20

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0d0027

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->E3()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->initUI()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->initListener()V

    .line 26
    .line 27
    .line 28
    const p1, 0x7f0a01ec

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/CancelAccountActivity;->l:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
