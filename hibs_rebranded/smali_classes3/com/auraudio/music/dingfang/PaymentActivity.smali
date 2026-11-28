.class public Lcom/auraudio/music/dingfang/PaymentActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static KEY_CLOSE_ACTIVITY:Ljava/lang/String; = "key_close_activity"

.field public static MODLE_SONG_TYPE:Ljava/lang/String; = "modle_song_type"

.field public static PAYMENT_BILLNO:Ljava/lang/String; = "payment_billNo"

.field public static PAYMENT_ID:Ljava/lang/String; = "payment_id"

.field public static PAYMENT_INDATE:Ljava/lang/String; = "payment_indate"

.field public static PAYMENT_MONEY:Ljava/lang/String; = "payment_money"

.field public static PAYMENT_MONTH:Ljava/lang/String; = "payment_month"

.field public static PAYMENT_SONGCOUNT:Ljava/lang/String; = "payment_songCount"

.field public static PAY_ALBUM:I = 0x2

.field public static PAY_SONG:I = 0x1

.field public static PAY_THEME:I = 0x3

.field public static PLAY_MODE_ALI:Ljava/lang/String; = "ALI"

.field public static PLAY_MODE_WECHAT:Ljava/lang/String; = "WX_NATIVE"

.field public static PRICE:Ljava/lang/String; = "price"

.field public static PRODUCTID:Ljava/lang/String; = "productId"

.field public static SONG_ID:Ljava/lang/String; = "song_id"

.field public static SONG_NAME:Ljava/lang/String; = "song_name"


# instance fields
.field private final HIFI_WID:Ljava/lang/String;

.field private ailpay:Landroid/widget/LinearLayout;

.field private backBtn:Landroid/widget/ImageButton;

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

.field private currentPayMode:I

.field private indate:Ljava/lang/String;

.field private isCreateBill:Z

.field mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

.field private member_activated_line_layout2:Landroid/widget/LinearLayout;

.field private member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

.field private membercenter_buttomplay_bar:Landroid/widget/RelativeLayout;

.field private money:Ljava/lang/String;

.field private month:I

.field private name:Ljava/lang/String;

.field private payment_date:Landroid/widget/TextView;

.field private payment_mode:Landroid/widget/TextView;

.field private payment_modle:I

.field private payment_money:Landroid/widget/TextView;

.field private play_modle:Ljava/lang/String;

.field private price:D

.field private productId:J

.field progBarDialog:LP6/s1;

.field private songCoun:I

.field private song_id:J

.field private song_type:I

.field private title_name:Ljava/lang/String;

.field private wechat:Landroid/widget/LinearLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "a2b3c4d5e6f7g8"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->HIFI_WID:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->month:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->songCoun:I

    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->money:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->indate:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->price:D

    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->title_name:Ljava/lang/String;

    .line 24
    .line 25
    const-string v2, "ALI"

    .line 26
    .line 27
    iput-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->play_modle:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->name:Ljava/lang/String;

    .line 30
    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->isCreateBill:Z

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/PaymentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_modle:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/PaymentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->song_type:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/PaymentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->month:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/PaymentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->songCoun:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/PaymentActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->indate:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/PaymentActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/PaymentActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->play_modle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/dingfang/PaymentActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->isCreateBill:Z

    .line 2
    .line 3
    return p1
.end method

.method private initPaymentInfo()V
    .locals 11

    .line 1
    const v0, 0x7f0a066d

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_mode:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a066a

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_date:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a066e

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_money:Landroid/widget/TextView;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "payment_mode"

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    iput v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_modle:I

    .line 46
    .line 47
    const/4 v3, 0x3

    .line 48
    const v4, 0x7f0a094a

    .line 49
    .line 50
    .line 51
    const/4 v5, 0x2

    .line 52
    const/4 v6, 0x0

    .line 53
    if-ne v2, v1, :cond_0

    .line 54
    .line 55
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Landroid/widget/TextView;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const v7, 0x7f1304e1

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->member_activated_line_layout2:Landroid/widget/LinearLayout;

    .line 76
    .line 77
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 81
    .line 82
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 86
    .line 87
    const v4, 0x7f1304d7

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v1, v2, v4}, Lcom/auraudio/music/dingfang/MembePrivilege;->setExplain(ILjava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 98
    .line 99
    const v4, 0x7f1304d8

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v1, v5, v4}, Lcom/auraudio/music/dingfang/MembePrivilege;->setExplain(ILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 110
    .line 111
    invoke-virtual {v1, v3}, Lcom/auraudio/music/dingfang/MembePrivilege;->hintExplain(I)V

    .line 112
    .line 113
    .line 114
    const-string v1, "payment_obj"

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Ljava/lang/String;

    .line 121
    .line 122
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 123
    .line 124
    invoke-direct {v3, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :catch_0
    move-exception v1

    .line 129
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    const/4 v3, 0x0

    .line 133
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 134
    .line 135
    invoke-direct {v1, v3}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;-><init>(Lorg/json/JSONObject;)V

    .line 136
    .line 137
    .line 138
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 139
    .line 140
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getMoney()D

    .line 141
    .line 142
    .line 143
    move-result-wide v3

    .line 144
    iput-wide v3, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->price:D

    .line 145
    .line 146
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 147
    .line 148
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->title_name:Ljava/lang/String;

    .line 153
    .line 154
    goto/16 :goto_1

    .line 155
    .line 156
    :cond_0
    if-ne v5, v1, :cond_3

    .line 157
    .line 158
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    check-cast v1, Landroid/widget/TextView;

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    const v7, 0x7f1304e0

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 176
    .line 177
    .line 178
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 179
    .line 180
    const/16 v4, 0x8

    .line 181
    .line 182
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 183
    .line 184
    .line 185
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->member_activated_line_layout2:Landroid/widget/LinearLayout;

    .line 186
    .line 187
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 188
    .line 189
    .line 190
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_NAME:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->name:Ljava/lang/String;

    .line 197
    .line 198
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_ID:Ljava/lang/String;

    .line 199
    .line 200
    const-wide/16 v7, 0x0

    .line 201
    .line 202
    invoke-virtual {v0, v1, v7, v8}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 203
    .line 204
    .line 205
    move-result-wide v9

    .line 206
    iput-wide v9, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->song_id:J

    .line 207
    .line 208
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PRICE:Ljava/lang/String;

    .line 209
    .line 210
    const-wide/16 v9, 0x0

    .line 211
    .line 212
    invoke-virtual {v0, v1, v9, v10}, Landroid/content/Intent;->getDoubleExtra(Ljava/lang/String;D)D

    .line 213
    .line 214
    .line 215
    move-result-wide v9

    .line 216
    iput-wide v9, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->price:D

    .line 217
    .line 218
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->MODLE_SONG_TYPE:Ljava/lang/String;

    .line 219
    .line 220
    sget v9, Lcom/auraudio/music/dingfang/PaymentActivity;->PAY_SONG:I

    .line 221
    .line 222
    invoke-virtual {v0, v1, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    iput v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->song_type:I

    .line 227
    .line 228
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PRODUCTID:Ljava/lang/String;

    .line 229
    .line 230
    invoke-virtual {v0, v1, v7, v8}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 231
    .line 232
    .line 233
    move-result-wide v7

    .line 234
    iput-wide v7, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->productId:J

    .line 235
    .line 236
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 237
    .line 238
    new-instance v7, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 241
    .line 242
    .line 243
    const-string v8, "productId : "

    .line 244
    .line 245
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    iget-wide v8, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->productId:J

    .line 249
    .line 250
    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v7

    .line 257
    invoke-virtual {v1, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_date:Landroid/widget/TextView;

    .line 261
    .line 262
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 263
    .line 264
    .line 265
    iget v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->song_type:I

    .line 266
    .line 267
    const-string v4, ":"

    .line 268
    .line 269
    if-ne v1, v2, :cond_1

    .line 270
    .line 271
    new-instance v1, Ljava/lang/StringBuilder;

    .line 272
    .line 273
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 274
    .line 275
    .line 276
    const v3, 0x7f130628

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    iget-object v3, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->name:Ljava/lang/String;

    .line 290
    .line 291
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->title_name:Ljava/lang/String;

    .line 299
    .line 300
    goto :goto_1

    .line 301
    :cond_1
    if-ne v1, v5, :cond_2

    .line 302
    .line 303
    new-instance v1, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 306
    .line 307
    .line 308
    const v3, 0x7f130065

    .line 309
    .line 310
    .line 311
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    iget-object v3, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->name:Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->title_name:Ljava/lang/String;

    .line 331
    .line 332
    goto :goto_1

    .line 333
    :cond_2
    if-ne v1, v3, :cond_3

    .line 334
    .line 335
    new-instance v1, Ljava/lang/StringBuilder;

    .line 336
    .line 337
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 338
    .line 339
    .line 340
    const v3, 0x7f1304d6

    .line 341
    .line 342
    .line 343
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    iget-object v3, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->name:Ljava/lang/String;

    .line 354
    .line 355
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->title_name:Ljava/lang/String;

    .line 363
    .line 364
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_mode:Landroid/widget/TextView;

    .line 365
    .line 366
    iget-object v3, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->title_name:Ljava/lang/String;

    .line 367
    .line 368
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 369
    .line 370
    .line 371
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_money:Landroid/widget/TextView;

    .line 372
    .line 373
    new-instance v3, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    const v5, 0x7f1304de

    .line 383
    .line 384
    .line 385
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v4

    .line 389
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    iget-wide v4, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->price:D

    .line 393
    .line 394
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 402
    .line 403
    .line 404
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 405
    .line 406
    if-eqz v1, :cond_6

    .line 407
    .line 408
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getList()Ljava/util/List;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 417
    .line 418
    .line 419
    move-result v3

    .line 420
    if-eqz v3, :cond_6

    .line 421
    .line 422
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    check-cast v3, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;

    .line 427
    .line 428
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;->getType()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v4

    .line 432
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 433
    .line 434
    .line 435
    move-result v5

    .line 436
    if-nez v5, :cond_4

    .line 437
    .line 438
    const-string v5, "1"

    .line 439
    .line 440
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    const/4 v7, -0x1

    .line 445
    if-eqz v5, :cond_5

    .line 446
    .line 447
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;->getNumber()I

    .line 448
    .line 449
    .line 450
    move-result v3

    .line 451
    if-eq v3, v7, :cond_4

    .line 452
    .line 453
    iget v4, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->month:I

    .line 454
    .line 455
    add-int/2addr v4, v3

    .line 456
    iput v4, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->month:I

    .line 457
    .line 458
    goto :goto_2

    .line 459
    :cond_5
    const-string v5, "2"

    .line 460
    .line 461
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_4

    .line 466
    .line 467
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;->getNumber()I

    .line 468
    .line 469
    .line 470
    move-result v3

    .line 471
    if-eq v3, v7, :cond_4

    .line 472
    .line 473
    iget v4, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->songCoun:I

    .line 474
    .line 475
    add-int/2addr v4, v3

    .line 476
    iput v4, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->songCoun:I

    .line 477
    .line 478
    goto :goto_2

    .line 479
    :cond_6
    const-string v1, "payment_enddate"

    .line 480
    .line 481
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    if-nez v1, :cond_7

    .line 490
    .line 491
    invoke-virtual {p0, v0}, Lcom/auraudio/music/dingfang/PaymentActivity;->getTime(Ljava/lang/String;)J

    .line 492
    .line 493
    .line 494
    move-result-wide v0

    .line 495
    iget v3, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->month:I

    .line 496
    .line 497
    invoke-virtual {p0, v0, v1, v3, v6}, Lcom/auraudio/music/dingfang/PaymentActivity;->getIndate(JIZ)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->indate:Ljava/lang/String;

    .line 502
    .line 503
    goto :goto_3

    .line 504
    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 505
    .line 506
    .line 507
    move-result-wide v0

    .line 508
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 509
    .line 510
    new-instance v4, Ljava/lang/StringBuilder;

    .line 511
    .line 512
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 513
    .line 514
    .line 515
    const-string v5, "currentTimeMillis : "

    .line 516
    .line 517
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v4

    .line 527
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    iget v3, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->month:I

    .line 531
    .line 532
    invoke-virtual {p0, v0, v1, v3, v6}, Lcom/auraudio/music/dingfang/PaymentActivity;->getIndate(JIZ)Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->indate:Ljava/lang/String;

    .line 537
    .line 538
    :goto_3
    iget v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->month:I

    .line 539
    .line 540
    if-eqz v0, :cond_8

    .line 541
    .line 542
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    new-array v1, v2, [Ljava/lang/Object;

    .line 547
    .line 548
    aput-object v0, v1, v6

    .line 549
    .line 550
    const v0, 0x7f130581

    .line 551
    .line 552
    .line 553
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    goto :goto_4

    .line 558
    :cond_8
    const-string v0, ""

    .line 559
    .line 560
    :goto_4
    iget v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->songCoun:I

    .line 561
    .line 562
    if-eqz v1, :cond_9

    .line 563
    .line 564
    new-instance v1, Ljava/lang/StringBuilder;

    .line 565
    .line 566
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 567
    .line 568
    .line 569
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    const-string v0, ","

    .line 573
    .line 574
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    iget v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->songCoun:I

    .line 578
    .line 579
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    new-array v2, v2, [Ljava/lang/Object;

    .line 584
    .line 585
    aput-object v0, v2, v6

    .line 586
    .line 587
    const v0, 0x7f130582

    .line 588
    .line 589
    .line 590
    invoke-virtual {p0, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 595
    .line 596
    .line 597
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    :cond_9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 602
    .line 603
    .line 604
    move-result v1

    .line 605
    if-nez v1, :cond_a

    .line 606
    .line 607
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_date:Landroid/widget/TextView;

    .line 608
    .line 609
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 610
    .line 611
    .line 612
    :cond_a
    return-void
.end method

.method private registerBroadcast()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/PaymentActivity$3;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/PaymentActivity$3;-><init>(Lcom/auraudio/music/dingfang/PaymentActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 11
    .line 12
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->KEY_CLOSE_ACTIVITY:Ljava/lang/String;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private unregisterBroadcast()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public getIndate(JIZ)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    cmp-long v2, p1, v0

    .line 6
    .line 7
    if-gez v2, :cond_0

    .line 8
    .line 9
    move-wide p1, v0

    .line 10
    :cond_0
    new-instance v0, Landroid/text/format/Time;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/text/format/Time;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Landroid/text/format/Time;->set(J)V

    .line 16
    .line 17
    .line 18
    iget p1, v0, Landroid/text/format/Time;->month:I

    .line 19
    .line 20
    add-int/lit8 p1, p1, 0x1

    .line 21
    .line 22
    add-int/2addr p1, p3

    .line 23
    const/16 p2, 0xc

    .line 24
    .line 25
    if-le p1, p2, :cond_1

    .line 26
    .line 27
    div-int/lit8 p2, p1, 0xc

    .line 28
    .line 29
    rem-int/lit8 p1, p1, 0xc

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p2, 0x0

    .line 33
    :goto_0
    const-string p3, "-"

    .line 34
    .line 35
    if-eqz p4, :cond_2

    .line 36
    .line 37
    new-instance p4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget v1, v0, Landroid/text/format/Time;->year:I

    .line 43
    .line 44
    add-int/2addr v1, p2

    .line 45
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget p1, v0, Landroid/text/format/Time;->monthDay:I

    .line 58
    .line 59
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p1, " "

    .line 63
    .line 64
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget p1, v0, Landroid/text/format/Time;->hour:I

    .line 68
    .line 69
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p1, ":"

    .line 73
    .line 74
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    iget p2, v0, Landroid/text/format/Time;->minute:I

    .line 78
    .line 79
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget p1, v0, Landroid/text/format/Time;->second:I

    .line 86
    .line 87
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    new-instance p4, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    iget v1, v0, Landroid/text/format/Time;->year:I

    .line 101
    .line 102
    add-int/2addr v1, p2

    .line 103
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget p1, v0, Landroid/text/format/Time;->monthDay:I

    .line 116
    .line 117
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    :goto_1
    return-object p1
.end method

.method public getTime(Ljava/lang/String;)J
    .locals 4

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy-MM-dd"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance v1, Ljava/sql/Timestamp;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    invoke-direct {v1, v2, v3}, Ljava/sql/Timestamp;-><init>(J)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/sql/Timestamp;->getTime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    const-wide/16 v0, 0x0

    .line 31
    .line 32
    :goto_0
    return-wide v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    new-instance v0, LP6/s1;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->progBarDialog:LP6/s1;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const v0, 0x7f0a007c

    .line 19
    .line 20
    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const v0, 0x7f0a0a0e

    .line 24
    .line 25
    .line 26
    if-eq p1, v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object p1, Lcom/auraudio/music/dingfang/PaymentActivity;->PLAY_MODE_WECHAT:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->play_modle:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object p1, Lcom/auraudio/music/dingfang/PaymentActivity;->PLAY_MODE_ALI:Ljava/lang/String;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->play_modle:Ljava/lang/String;

    .line 37
    .line 38
    :goto_0
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->isCreateBill:Z

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->isCreateBill:Z

    .line 45
    .line 46
    new-instance v0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;

    .line 47
    .line 48
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/ApIConfig;->getChannel()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->setFromchannel(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const-string v1, "null"

    .line 74
    .line 75
    :goto_1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->setUser_id(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->setUser_name(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->payment_modle:I

    .line 82
    .line 83
    if-ne p1, v1, :cond_5

    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 86
    .line 87
    if-nez p1, :cond_4

    .line 88
    .line 89
    return-void

    .line 90
    :cond_4
    new-instance v10, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getMoney()D

    .line 99
    .line 100
    .line 101
    move-result-wide v3

    .line 102
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getWid()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getExplains()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getType()I

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    const/4 v5, 0x1

    .line 127
    move-object v1, v10

    .line 128
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;-><init>(Ljava/lang/String;DILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v10}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->addCommodity(Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_5
    const/4 p1, 0x2

    .line 136
    if-ne p1, v1, :cond_6

    .line 137
    .line 138
    new-instance p1, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;

    .line 139
    .line 140
    new-instance v1, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->song_id:J

    .line 146
    .line 147
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string v2, ";"

    .line 151
    .line 152
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->productId:J

    .line 156
    .line 157
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    iget-wide v4, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->price:D

    .line 165
    .line 166
    iget-object v8, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->name:Ljava/lang/String;

    .line 167
    .line 168
    const/4 v9, 0x0

    .line 169
    iget v10, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->song_type:I

    .line 170
    .line 171
    const/4 v6, 0x1

    .line 172
    const-string v7, "a2b3c4d5e6f7g8"

    .line 173
    .line 174
    move-object v2, p1

    .line 175
    invoke-direct/range {v2 .. v10}, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;-><init>(Ljava/lang/String;DILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->addCommodity(Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;)V

    .line 179
    .line 180
    .line 181
    :cond_6
    :goto_2
    new-instance p1, Lcom/auraudio/music/dingfang/PaymentActivity$2;

    .line 182
    .line 183
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/dingfang/PaymentActivity$2;-><init>(Lcom/auraudio/music/dingfang/PaymentActivity;Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->createPurchaseOrder(Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 187
    .line 188
    .line 189
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
        .locals 0
        # PAY-PROTECT-NEUTRALIZED: payment/redemption screen immediately closes
        invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V
        invoke-virtual {p0}, Landroid/app/Activity;->finish()V
        return-void
    
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PaymentActivity;->unregisterBroadcast()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/PaymentActivity;->isCreateBill:Z

    .line 6
    .line 7
    return-void
.end method
