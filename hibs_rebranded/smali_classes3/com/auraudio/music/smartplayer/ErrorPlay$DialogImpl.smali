.class Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;
.super Landroid/app/Dialog;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DialogImpl"
.end annotation


# instance fields
.field public final Delay_play:I

.field public final Dismiss_Dialog:I

.field private hasJumpToNextSong:Z

.field private is_jump_nextsong:Ljava/lang/Boolean;

.field private isdimiss:Z

.field protected mContext:Landroid/content/Context;

.field public mErrorPlayDialogCallback:Lcom/auraudio/music/smartplayer/ErrorPlay$ErrorPlayDialogCallback;

.field public mToastTv:Landroid/widget/TextView;

.field private mdelayHandler:Landroid/os/Handler;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->is_jump_nextsong:Ljava/lang/Boolean;

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->isdimiss:Z

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->hasJumpToNextSong:Z

    .line 15
    .line 16
    const/4 p1, 0x6

    .line 17
    iput p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->Delay_play:I

    .line 18
    .line 19
    const/4 p1, 0x7

    .line 20
    iput p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->Dismiss_Dialog:I

    .line 21
    .line 22
    new-instance p1, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$1;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mdelayHandler:Landroid/os/Handler;

    .line 28
    .line 29
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->init()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->isdimiss:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->isdimiss:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$402(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->hasJumpToNextSong:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$602(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->is_jump_nextsong:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public init()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/16 v1, 0x50

    .line 10
    .line 11
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$2;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$2;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public showErrorMessage(IZ)V
    .locals 2

    .line 1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->is_jump_nextsong:Ljava/lang/Boolean;

    .line 6
    .line 7
    const/16 p2, 0x120

    .line 8
    .line 9
    if-eq p1, p2, :cond_1

    .line 10
    .line 11
    const/16 p2, 0x121

    .line 12
    .line 13
    if-eq p1, p2, :cond_0

    .line 14
    .line 15
    packed-switch p1, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    packed-switch p1, :pswitch_data_1

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->this_song_unknow_error:I

    .line 30
    .line 31
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 41
    .line 42
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_multi_user_tidal:I

    .line 49
    .line 50
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_0

    .line 58
    .line 59
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 60
    .line 61
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_no_login:I

    .line 68
    .line 69
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_0

    .line 77
    .line 78
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 79
    .line 80
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_relogin_hifi:I

    .line 87
    .line 88
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_0

    .line 96
    .line 97
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 98
    .line 99
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 100
    .line 101
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_not_download_sony:I

    .line 106
    .line 107
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_0

    .line 115
    .line 116
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 117
    .line 118
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 119
    .line 120
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_not_login_tidal:I

    .line 125
    .line 126
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    goto/16 :goto_0

    .line 134
    .line 135
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 136
    .line 137
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 138
    .line 139
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_no_tidal_vip:I

    .line 144
    .line 145
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_0

    .line 153
    .line 154
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 155
    .line 156
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 157
    .line 158
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->error_no_network:I

    .line 163
    .line 164
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_0

    .line 172
    .line 173
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 174
    .line 175
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 176
    .line 177
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_not_login_sony_vip:I

    .line 182
    .line 183
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 193
    .line 194
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 195
    .line 196
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_no_sony_vip:I

    .line 201
    .line 202
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 207
    .line 208
    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :pswitch_9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 212
    .line 213
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 214
    .line 215
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->error_no_onlie_play:I

    .line 220
    .line 221
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_0

    .line 229
    .line 230
    :pswitch_a
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 231
    .line 232
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 233
    .line 234
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_no_pay_song:I

    .line 239
    .line 240
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 245
    .line 246
    .line 247
    goto/16 :goto_0

    .line 248
    .line 249
    :pswitch_b
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 250
    .line 251
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 252
    .line 253
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->error_no_network:I

    .line 258
    .line 259
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p2

    .line 263
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    goto/16 :goto_0

    .line 267
    .line 268
    :pswitch_c
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 269
    .line 270
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 271
    .line 272
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_serverdata_error:I

    .line 277
    .line 278
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 283
    .line 284
    .line 285
    goto/16 :goto_0

    .line 286
    .line 287
    :pswitch_d
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 288
    .line 289
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 290
    .line 291
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 292
    .line 293
    .line 294
    move-result-object p2

    .line 295
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_serverdata_error:I

    .line 296
    .line 297
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p2

    .line 301
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 302
    .line 303
    .line 304
    goto/16 :goto_0

    .line 305
    .line 306
    :pswitch_e
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 307
    .line 308
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 309
    .line 310
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 311
    .line 312
    .line 313
    move-result-object p2

    .line 314
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->this_song_unknow_error:I

    .line 315
    .line 316
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p2

    .line 320
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 321
    .line 322
    .line 323
    goto :goto_0

    .line 324
    :pswitch_f
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 325
    .line 326
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 327
    .line 328
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 329
    .line 330
    .line 331
    move-result-object p2

    .line 332
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->this_song_in_or_output_error:I

    .line 333
    .line 334
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object p2

    .line 338
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 339
    .line 340
    .line 341
    goto :goto_0

    .line 342
    :pswitch_10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 343
    .line 344
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 345
    .line 346
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->this_song_play_error:I

    .line 351
    .line 352
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object p2

    .line 356
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 357
    .line 358
    .line 359
    goto :goto_0

    .line 360
    :pswitch_11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 361
    .line 362
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 363
    .line 364
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 365
    .line 366
    .line 367
    move-result-object p2

    .line 368
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->file_no_exist:I

    .line 369
    .line 370
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object p2

    .line 374
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 375
    .line 376
    .line 377
    goto :goto_0

    .line 378
    :pswitch_12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 379
    .line 380
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 381
    .line 382
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 383
    .line 384
    .line 385
    move-result-object p2

    .line 386
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->this_song_no_support:I

    .line 387
    .line 388
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object p2

    .line 392
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 393
    .line 394
    .line 395
    goto :goto_0

    .line 396
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 397
    .line 398
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 399
    .line 400
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 401
    .line 402
    .line 403
    move-result-object p2

    .line 404
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->meta_failed:I

    .line 405
    .line 406
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object p2

    .line 410
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 411
    .line 412
    .line 413
    goto :goto_0

    .line 414
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 415
    .line 416
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 417
    .line 418
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 419
    .line 420
    .line 421
    move-result-object p2

    .line 422
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->err_can_not_play_tidal:I

    .line 423
    .line 424
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object p2

    .line 428
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 429
    .line 430
    .line 431
    :goto_0
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->isdimiss:Z

    .line 432
    .line 433
    const/4 p2, 0x0

    .line 434
    if-eqz p1, :cond_3

    .line 435
    .line 436
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 437
    .line 438
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 443
    .line 444
    .line 445
    move-result p1

    .line 446
    if-nez p1, :cond_3

    .line 447
    .line 448
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mContext:Landroid/content/Context;

    .line 449
    .line 450
    check-cast p1, Landroid/app/Activity;

    .line 451
    .line 452
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 453
    .line 454
    .line 455
    move-result p1

    .line 456
    if-nez p1, :cond_2

    .line 457
    .line 458
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 459
    .line 460
    .line 461
    goto :goto_1

    .line 462
    :catch_0
    move-exception p1

    .line 463
    goto :goto_2

    .line 464
    :cond_2
    :goto_1
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->isdimiss:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 465
    .line 466
    goto :goto_3

    .line 467
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 468
    .line 469
    .line 470
    :cond_3
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->is_jump_nextsong:Ljava/lang/Boolean;

    .line 471
    .line 472
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 473
    .line 474
    .line 475
    move-result p1

    .line 476
    if-eqz p1, :cond_4

    .line 477
    .line 478
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->hasJumpToNextSong:Z

    .line 479
    .line 480
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mdelayHandler:Landroid/os/Handler;

    .line 481
    .line 482
    const/4 p2, 0x6

    .line 483
    const-wide/16 v0, 0x3e8

    .line 484
    .line 485
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 486
    .line 487
    .line 488
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mdelayHandler:Landroid/os/Handler;

    .line 489
    .line 490
    const/4 p2, 0x7

    .line 491
    const-wide/16 v0, 0x5dc

    .line 492
    .line 493
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 494
    .line 495
    .line 496
    :cond_4
    return-void

    .line 497
    :pswitch_data_0
    .packed-switch 0x100
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch

    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    :pswitch_data_1
    .packed-switch 0x110
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_7
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public showMessage(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->isdimiss:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->isdimiss:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mdelayHandler:Landroid/os/Handler;

    .line 22
    .line 23
    const/4 v0, 0x7

    .line 24
    const-wide/16 v1, 0xbb8

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method
