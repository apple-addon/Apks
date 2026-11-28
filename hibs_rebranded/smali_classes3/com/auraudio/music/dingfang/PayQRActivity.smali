.class public Lcom/auraudio/music/dingfang/PayQRActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;
    }
.end annotation


# static fields
.field private static final ERR_CODE:I = 0x63

.field private static final GETPAYRESULT:I = 0x3e9

.field private static final GETPAYSTATUS:I = 0x3ea

.field private static final NOTIFY_RESULT:I = 0xa

.field public static final PAYQR_CHANNEL:Ljava/lang/String; = "payQR_channel"

.field public static final PAYQR_STATUS:Ljava/lang/String; = "payQR_status"

.field private static final REQ_QRCODE_CODE:I = 0x1

.field private static final TAG:Ljava/lang/String; = "PayQRActivity"

.field public static TYPE:Ljava/lang/String; = "type"

.field public static isrequst:Z = true


# instance fields
.field billNum:Ljava/lang/String;

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private currentTime:J

.field errMsg:Ljava/lang/String;

.field private indate:Ljava/lang/String;

.field private lastTime:J

.field private load_error_layout:Landroid/widget/RelativeLayout;

.field private load_payqr_error:Landroid/widget/ImageView;

.field private loadingDialog:Landroid/app/ProgressDialog;

.field private mHandler:Landroid/os/Handler;

.field private money:D

.field private month:I

.field notify:Ljava/lang/String;

.field private pay_indata_tv:Landroid/widget/TextView;

.field private pay_price_tv:Landroid/widget/TextView;

.field private pay_timedescribe_tv:Landroid/widget/TextView;

.field private payment_modle:I

.field qrCodeBitMap:Landroid/graphics/Bitmap;

.field private songCount:I

.field private song_name:Ljava/lang/String;

.field private song_type:I

.field private startTime:J

.field private thread:Ljava/lang/Thread;

.field private webView:Landroid/webkit/WebView;


# direct methods
.method static constructor <clinit>()V
    .locals 0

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
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->lastTime:J

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->currentTime:J

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->startTime:J

    .line 11
    .line 12
    new-instance v0, Landroid/os/Handler;

    .line 13
    .line 14
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRActivity$1;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRActivity$1;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->mHandler:Landroid/os/Handler;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/PayQRActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRActivity;->getbillsSattus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/PayQRActivity;)D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->money:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/app/ProgressDialog;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->loadingDialog:Landroid/app/ProgressDialog;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/webkit/WebView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->load_error_layout:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/PayQRActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_type:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/PayQRActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->payment_modle:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/PayQRActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->month:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/PayQRActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->indate:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/PayQRActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method private getbillsSattus()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_ID:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRActivity$5;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRActivity$5;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->getbillStatus(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private initBottom()V
    .locals 2

    .line 1
    const v0, 0x7f0a054e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/widget/m;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private initView()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const v2, 0x7f0a094a

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Landroid/widget/TextView;

    .line 11
    .line 12
    const v3, 0x7f0a03e9

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroid/widget/ImageButton;

    .line 20
    .line 21
    new-instance v4, Lcom/auraudio/music/dingfang/PayQRActivity$2;

    .line 22
    .line 23
    invoke-direct {v4, p0}, Lcom/auraudio/music/dingfang/PayQRActivity$2;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    const v3, 0x7f0a0a09

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Landroid/webkit/WebView;

    .line 37
    .line 38
    iput-object v3, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 39
    .line 40
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRActivity;->initWebview()V

    .line 41
    .line 42
    .line 43
    const v3, 0x7f0a04fb

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 51
    .line 52
    iput-object v3, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->load_error_layout:Landroid/widget/RelativeLayout;

    .line 53
    .line 54
    const v3, 0x7f0a04fc

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Landroid/widget/ImageView;

    .line 62
    .line 63
    iput-object v3, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->load_payqr_error:Landroid/widget/ImageView;

    .line 64
    .line 65
    new-instance v4, Lcom/auraudio/music/dingfang/PayQRActivity$3;

    .line 66
    .line 67
    invoke-direct {v4, p0}, Lcom/auraudio/music/dingfang/PayQRActivity$3;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    const v3, 0x7f0a0668

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    check-cast v3, Landroid/widget/TextView;

    .line 81
    .line 82
    iput-object v3, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 83
    .line 84
    const v3, 0x7f0a065f

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Landroid/widget/TextView;

    .line 92
    .line 93
    iput-object v3, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 94
    .line 95
    const v3, 0x7f0a0667

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    check-cast v3, Landroid/widget/TextView;

    .line 103
    .line 104
    iput-object v3, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_price_tv:Landroid/widget/TextView;

    .line 105
    .line 106
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    sget-object v4, Lcom/auraudio/music/dingfang/PayQRActivity;->TYPE:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    sget-object v5, Lcom/auraudio/music/dingfang/PaymentActivity;->PLAY_MODE_ALI:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_0

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    const v5, 0x7f130063

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_0
    sget-object v5, Lcom/auraudio/music/dingfang/PaymentActivity;->PLAY_MODE_WECHAT:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-eqz v4, :cond_1

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    const v5, 0x7f1307ad

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    :cond_1
    :goto_0
    const-string v2, "payment_mode"

    .line 162
    .line 163
    invoke-virtual {v3, v2, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    iput v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->payment_modle:I

    .line 168
    .line 169
    const-string v4, ""

    .line 170
    .line 171
    if-ne v2, v1, :cond_3

    .line 172
    .line 173
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONTH:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v3, v2, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    iput v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->month:I

    .line 180
    .line 181
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_SONGCOUNT:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v3, v2, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    iput v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->songCount:I

    .line 188
    .line 189
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 190
    .line 191
    new-instance v5, Ljava/lang/StringBuilder;

    .line 192
    .line 193
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 194
    .line 195
    .line 196
    iget v6, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->month:I

    .line 197
    .line 198
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    new-array v7, v1, [Ljava/lang/Object;

    .line 203
    .line 204
    aput-object v6, v7, v0

    .line 205
    .line 206
    const v6, 0x7f1304dd

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v6, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    iget v6, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->songCount:I

    .line 217
    .line 218
    if-nez v6, :cond_2

    .line 219
    .line 220
    move-object v6, v4

    .line 221
    goto :goto_1

    .line 222
    :cond_2
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    new-array v7, v1, [Ljava/lang/Object;

    .line 227
    .line 228
    aput-object v6, v7, v0

    .line 229
    .line 230
    const v6, 0x7f130582

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0, v6, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v6

    .line 237
    :goto_1
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 245
    .line 246
    .line 247
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_INDATE:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v3, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    iput-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->indate:Ljava/lang/String;

    .line 254
    .line 255
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 256
    .line 257
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    goto/16 :goto_4

    .line 261
    .line 262
    :cond_3
    const/4 v5, 0x3

    .line 263
    if-ne v2, v5, :cond_4

    .line 264
    .line 265
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 266
    .line 267
    const v5, 0x7f1303e6

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(I)V

    .line 271
    .line 272
    .line 273
    const v2, 0x7f0a0660

    .line 274
    .line 275
    .line 276
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    check-cast v2, Landroid/widget/TextView;

    .line 281
    .line 282
    new-instance v5, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 285
    .line 286
    .line 287
    const v6, 0x7f13003e

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    const-string v6, " : "

    .line 298
    .line 299
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 307
    .line 308
    .line 309
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 310
    .line 311
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_4

    .line 327
    .line 328
    :cond_4
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->MODLE_SONG_TYPE:Ljava/lang/String;

    .line 329
    .line 330
    sget v6, Lcom/auraudio/music/dingfang/PaymentActivity;->PAY_SONG:I

    .line 331
    .line 332
    invoke-virtual {v3, v2, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    iput v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_type:I

    .line 337
    .line 338
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_NAME:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v3, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    iput-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_name:Ljava/lang/String;

    .line 345
    .line 346
    iget v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_type:I

    .line 347
    .line 348
    const-string v6, ":"

    .line 349
    .line 350
    if-ne v2, v1, :cond_5

    .line 351
    .line 352
    new-instance v2, Ljava/lang/StringBuilder;

    .line 353
    .line 354
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 355
    .line 356
    .line 357
    const v5, 0x7f130628

    .line 358
    .line 359
    .line 360
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v5

    .line 364
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_name:Ljava/lang/String;

    .line 371
    .line 372
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    goto :goto_2

    .line 380
    :cond_5
    const/4 v7, 0x2

    .line 381
    if-ne v2, v7, :cond_6

    .line 382
    .line 383
    new-instance v2, Ljava/lang/StringBuilder;

    .line 384
    .line 385
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 386
    .line 387
    .line 388
    const v5, 0x7f130065

    .line 389
    .line 390
    .line 391
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_name:Ljava/lang/String;

    .line 402
    .line 403
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    goto :goto_2

    .line 411
    :cond_6
    if-ne v2, v5, :cond_7

    .line 412
    .line 413
    new-instance v2, Ljava/lang/StringBuilder;

    .line 414
    .line 415
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 416
    .line 417
    .line 418
    const v5, 0x7f1304d6

    .line 419
    .line 420
    .line 421
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->song_name:Ljava/lang/String;

    .line 432
    .line 433
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    goto :goto_2

    .line 441
    :cond_7
    const/4 v2, 0x0

    .line 442
    :goto_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    const/16 v6, 0x8

    .line 447
    .line 448
    if-nez v5, :cond_8

    .line 449
    .line 450
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 451
    .line 452
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 453
    .line 454
    .line 455
    goto :goto_3

    .line 456
    :cond_8
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 457
    .line 458
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 459
    .line 460
    .line 461
    :goto_3
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 462
    .line 463
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 464
    .line 465
    .line 466
    :goto_4
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONEY:Ljava/lang/String;

    .line 467
    .line 468
    const-wide/16 v5, 0x0

    .line 469
    .line 470
    invoke-virtual {v3, v2, v5, v6}, Landroid/content/Intent;->getDoubleExtra(Ljava/lang/String;D)D

    .line 471
    .line 472
    .line 473
    move-result-wide v2

    .line 474
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->money:D

    .line 475
    .line 476
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->pay_price_tv:Landroid/widget/TextView;

    .line 477
    .line 478
    new-instance v3, Ljava/lang/StringBuilder;

    .line 479
    .line 480
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    iget-wide v4, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->money:D

    .line 487
    .line 488
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    new-array v1, v1, [Ljava/lang/Object;

    .line 496
    .line 497
    aput-object v3, v1, v0

    .line 498
    .line 499
    const v0, 0x7f1304d0

    .line 500
    .line 501
    .line 502
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 507
    .line 508
    .line 509
    return-void
.end method

.method private initWebview()V
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetJavaScriptEnabled"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/app/ProgressDialog;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->loadingDialog:Landroid/app/ProgressDialog;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v2, 0x7f130795

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->loadingDialog:Landroid/app/ProgressDialog;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setIndeterminate(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->loadingDialog:Landroid/app/ProgressDialog;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_ID:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_BILLNO:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONEY:Ljava/lang/String;

    .line 50
    .line 51
    const-wide/16 v6, 0x0

    .line 52
    .line 53
    invoke-virtual {v0, v2, v6, v7}, Landroid/content/Intent;->getDoubleExtra(Ljava/lang/String;D)D

    .line 54
    .line 55
    .line 56
    move-result-wide v8

    .line 57
    sget-object v2, Lcom/auraudio/music/dingfang/PayQRActivity;->TYPE:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-nez v3, :cond_2

    .line 78
    .line 79
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_0

    .line 84
    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :cond_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-nez v3, :cond_1

    .line 92
    .line 93
    const-string v3, "ALI"

    .line 94
    .line 95
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_1

    .line 100
    .line 101
    const-string v0, "ALI_OFFLINE_QRCODE"

    .line 102
    .line 103
    :goto_0
    move-object v7, v0

    .line 104
    goto :goto_1

    .line 105
    :cond_1
    const-string v0, "WX_NATIVE"

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :goto_1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/commodity/PayInfo;

    .line 109
    .line 110
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    move-object v3, v0

    .line 115
    invoke-direct/range {v3 .. v9}, Lcom/auraudio/music/smartplayer/online/commodity/PayInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V

    .line 116
    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->getPayQRCodeUri(Lcom/auraudio/music/smartplayer/online/commodity/PayInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 124
    .line 125
    new-instance v3, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v4, "payQRCodeUri : "

    .line 131
    .line 132
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 146
    .line 147
    new-instance v3, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;

    .line 148
    .line 149
    invoke-direct {v3, p0}, Lcom/auraudio/music/dingfang/PayQRActivity$OAuthWebViewClient;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2, v3}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 156
    .line 157
    new-instance v3, Landroid/webkit/WebChromeClient;

    .line 158
    .line 159
    invoke-direct {v3}, Landroid/webkit/WebChromeClient;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2, v3}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 163
    .line 164
    .line 165
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 166
    .line 167
    invoke-virtual {v2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v2, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 172
    .line 173
    .line 174
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 175
    .line 176
    invoke-virtual {v2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    const/4 v3, 0x0

    .line 181
    invoke-virtual {v2, v3}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 182
    .line 183
    .line 184
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 185
    .line 186
    invoke-virtual {v2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v2, v1}, Landroid/webkit/WebSettings;->setSupportZoom(Z)V

    .line 191
    .line 192
    .line 193
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 194
    .line 195
    invoke-virtual {v2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v2, v1}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    .line 200
    .line 201
    .line 202
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 203
    .line 204
    invoke-virtual {v1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v1, v3}, Landroid/webkit/WebSettings;->setSavePassword(Z)V

    .line 209
    .line 210
    .line 211
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 212
    .line 213
    invoke-virtual {v1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v1, v3}, Landroid/webkit/WebSettings;->setUseWideViewPort(Z)V

    .line 218
    .line 219
    .line 220
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 221
    .line 222
    const/16 v2, 0xc8

    .line 223
    .line 224
    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->setInitialScale(I)V

    .line 225
    .line 226
    .line 227
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 228
    .line 229
    invoke-virtual {v1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    sget-object v2, Landroid/webkit/WebSettings$LayoutAlgorithm;->SINGLE_COLUMN:Landroid/webkit/WebSettings$LayoutAlgorithm;

    .line 234
    .line 235
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setLayoutAlgorithm(Landroid/webkit/WebSettings$LayoutAlgorithm;)V

    .line 236
    .line 237
    .line 238
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->loadingDialog:Landroid/app/ProgressDialog;

    .line 239
    .line 240
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 241
    .line 242
    .line 243
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 244
    .line 245
    invoke-virtual {v1, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->webView:Landroid/webkit/WebView;

    .line 249
    .line 250
    const v1, 0x7f13012a

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    :cond_2
    :goto_2
    return-void
.end method


# virtual methods
.method public BillUtils()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyyMMddHHmmssSSS"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/util/Date;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public initQueryButton()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_BILLNO:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRActivity$4;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRActivity$4;-><init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->getPayResult(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->mHandler:Landroid/os/Handler;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const/16 v1, 0x3e9

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->mHandler:Landroid/os/Handler;

    .line 18
    .line 19
    const/16 v1, 0x3ea

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRActivity;->mHandler:Landroid/os/Handler;

    .line 26
    .line 27
    :cond_1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
