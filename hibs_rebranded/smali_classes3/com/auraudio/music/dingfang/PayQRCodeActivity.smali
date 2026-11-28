.class public Lcom/auraudio/music/dingfang/PayQRCodeActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field private static final GETPAYRESULT:I = 0x3e9

.field private static final GETPAYSTATUS:I = 0x3ea

.field public static final HIFI_WID:Ljava/lang/String; = "a2b3c4d5e6f7g8"

.field public static final MMQ_WID:Ljava/lang/String; = "a1b2c3d4e5f6g7"

.field private static final NOTIFY_RESULT:I = 0xa

.field public static final PAYMENT_NAME:Ljava/lang/String; = "payment_name"

.field public static final PAYQR_CHANNEL_TYPE:Ljava/lang/String; = "payQR_channel_type"

.field public static final PAYQR_STATUS:Ljava/lang/String; = "payQR_status"

.field private static final QUERY_RESULT:I = 0xf

.field public static final SONY_WID:Ljava/lang/String; = "a3b4c5d6e7f8g9"

.field private static final TAG:Ljava/lang/String; = "PayQRCodeActivity"

.field public static TYPE:Ljava/lang/String; = "type"

.field public static final WID_CODE:Ljava/lang/String; = "wid_code"


# instance fields
.field private billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

.field billNum:Ljava/lang/String;

.field billTitle:Ljava/lang/String;

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field errMsg:Ljava/lang/String;

.field private load_error_layout:Landroid/widget/RelativeLayout;

.field private load_payqr_error:Landroid/widget/ImageView;

.field private loadingDialog:Landroid/app/ProgressDialog;

.field private mHandler:Landroid/os/Handler;

.field private mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field private money:D

.field notify:Ljava/lang/String;

.field private pay_indata_tv:Landroid/widget/TextView;

.field private pay_price_tv:Landroid/widget/TextView;

.field private pay_timedescribe_tv:Landroid/widget/TextView;

.field private payment_modle:I

.field private priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

.field private priceInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/sony/PriceInfo;",
            ">;"
        }
    .end annotation
.end field

.field qrCodeBitMap:Landroid/graphics/Bitmap;

.field qrcodeImg:Landroid/widget/ImageView;

.field type:Ljava/lang/String;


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
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRCodeActivity$1;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity$1;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHandler:Landroid/os/Handler;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->getbillsSattus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->money:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Lcom/auraudio/music/online/sony/PriceInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method private static bitMatrix2Bitmap(Lcom/google/zxing/common/BitMatrix;)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/common/BitMatrix;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v6

    .line 5
    invoke-virtual {p0}, Lcom/google/zxing/common/BitMatrix;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v7

    .line 9
    mul-int v0, v6, v7

    .line 10
    .line 11
    new-array v1, v0, [I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v6, :cond_2

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_1
    if-ge v3, v7, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, v2, v3}, Lcom/google/zxing/common/BitMatrix;->get(II)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    const/high16 v4, -0x1000000

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_0
    const/4 v4, -0x1

    .line 30
    :goto_2
    mul-int v5, v3, v6

    .line 31
    .line 32
    add-int/2addr v5, v2

    .line 33
    aput v4, v1, v5

    .line 34
    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object p0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 42
    .line 43
    invoke-static {v6, v7, p0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const/4 v4, 0x0

    .line 48
    const/4 v5, 0x0

    .line 49
    const/4 v2, 0x0

    .line 50
    move-object v0, p0

    .line 51
    move v3, v6

    .line 52
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 53
    .line 54
    .line 55
    return-object p0
.end method

.method private getbillsSattus()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/BillInfoV3;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRCodeActivity$6;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity$6;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->getbillStatus(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private initView()V
    .locals 3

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
    const v1, 0x7f0a03e9

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/ImageButton;

    .line 18
    .line 19
    new-instance v2, Lcom/auraudio/music/dingfang/PayQRCodeActivity$2;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity$2;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 25
    .line 26
    .line 27
    const v1, 0x7f0a06c6

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroid/widget/ImageView;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->qrcodeImg:Landroid/widget/ImageView;

    .line 37
    .line 38
    const v1, 0x7f0a04fb

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 46
    .line 47
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->load_error_layout:Landroid/widget/RelativeLayout;

    .line 48
    .line 49
    const v1, 0x7f0a04fc

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Landroid/widget/ImageView;

    .line 57
    .line 58
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->load_payqr_error:Landroid/widget/ImageView;

    .line 59
    .line 60
    new-instance v2, Lcom/auraudio/music/dingfang/PayQRCodeActivity$3;

    .line 61
    .line 62
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity$3;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->qrcodeImg:Landroid/widget/ImageView;

    .line 69
    .line 70
    new-instance v2, Lcom/auraudio/music/dingfang/PayQRCodeActivity$4;

    .line 71
    .line 72
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity$4;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    const v1, 0x7f0a0668

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Landroid/widget/TextView;

    .line 86
    .line 87
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 88
    .line 89
    const v1, 0x7f0a065f

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    check-cast v1, Landroid/widget/TextView;

    .line 97
    .line 98
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 99
    .line 100
    const v1, 0x7f0a0667

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Landroid/widget/TextView;

    .line 108
    .line 109
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_price_tv:Landroid/widget/TextView;

    .line 110
    .line 111
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    sget-object v2, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->TYPE:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-string v2, "ALI_OFFLINE_QRCODE"

    .line 122
    .line 123
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_0

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    const v2, 0x7f130064

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_0
    const-string v2, "WX_NATIVE"

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_1

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    const v2, 0x7f1307b0

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    :cond_1
    :goto_0
    return-void
.end method

.method private updateCode(Ljava/lang/String;)V
    .locals 6

    .line 1
    new-instance v5, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/google/zxing/EncodeHintType;->CHARACTER_SET:Lcom/google/zxing/EncodeHintType;

    .line 7
    .line 8
    const-string v1, "utf-8"

    .line 9
    .line 10
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/google/zxing/EncodeHintType;->ERROR_CORRECTION:Lcom/google/zxing/EncodeHintType;

    .line 14
    .line 15
    sget-object v1, Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;->M:Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;

    .line 16
    .line 17
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/google/zxing/EncodeHintType;->MARGIN:Lcom/google/zxing/EncodeHintType;

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    :try_start_0
    new-instance v0, Lcom/google/zxing/MultiFormatWriter;

    .line 31
    .line 32
    invoke-direct {v0}, Lcom/google/zxing/MultiFormatWriter;-><init>()V

    .line 33
    .line 34
    .line 35
    sget-object v2, Lcom/google/zxing/BarcodeFormat;->QR_CODE:Lcom/google/zxing/BarcodeFormat;

    .line 36
    .line 37
    const/16 v3, 0x12c

    .line 38
    .line 39
    const/16 v4, 0x12c

    .line 40
    .line 41
    move-object v1, p1

    .line 42
    invoke-virtual/range {v0 .. v5}, Lcom/google/zxing/MultiFormatWriter;->encode(Ljava/lang/String;Lcom/google/zxing/BarcodeFormat;IILjava/util/Map;)Lcom/google/zxing/common/BitMatrix;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->bitMatrix2Bitmap(Lcom/google/zxing/common/BitMatrix;)Landroid/graphics/Bitmap;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->qrCodeBitMap:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->qrcodeImg:Landroid/widget/ImageView;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Lcom/google/zxing/WriterException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catch_0
    move-exception p1

    .line 59
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method private updateQrCode()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/BillInfoV3;->getBillNo()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billNum:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfos:Ljava/util/List;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/auraudio/music/online/sony/PriceInfo;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getWid()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-string v3, "a3b4c5d6e7f8g9"

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    const-string v3, "1"

    .line 51
    .line 52
    const-string v4, "3"

    .line 53
    .line 54
    const-string v5, "2"

    .line 55
    .line 56
    const-string v6, " : "

    .line 57
    .line 58
    const v7, 0x7f13003e

    .line 59
    .line 60
    .line 61
    const v8, 0x7f0a0660

    .line 62
    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_1

    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 79
    .line 80
    new-instance v3, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v4, "\u7d22\u5c3c\u7cbe\u9009\uff1a\u4e13\u8f91\u300a"

    .line 86
    .line 87
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 91
    .line 92
    invoke-virtual {v4}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v4, "\u300b"

    .line 100
    .line 101
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Landroid/widget/TextView;

    .line 116
    .line 117
    new-instance v3, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 137
    .line 138
    .line 139
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 140
    .line 141
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    const-string v0, "\u8d2d\u4e70\u4e13\u8f91"

    .line 145
    .line 146
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 151
    .line 152
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    const-string v4, "\u7d22\u5c3c\u7cbe\u9009\uff1a"

    .line 161
    .line 162
    if-eqz v2, :cond_2

    .line 163
    .line 164
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 165
    .line 166
    new-instance v3, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfos:Ljava/util/List;

    .line 175
    .line 176
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v4, "\u9996\u5355\u66f2"

    .line 184
    .line 185
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    check-cast v2, Landroid/widget/TextView;

    .line 200
    .line 201
    new-instance v3, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 224
    .line 225
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 226
    .line 227
    .line 228
    const-string v0, "\u8d2d\u4e70\u5355\u66f2"

    .line 229
    .line 230
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 231
    .line 232
    goto/16 :goto_0

    .line 233
    .line 234
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 235
    .line 236
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-eqz v2, :cond_a

    .line 245
    .line 246
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 247
    .line 248
    new-instance v3, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 257
    .line 258
    invoke-virtual {v4}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    check-cast v2, Landroid/widget/TextView;

    .line 277
    .line 278
    new-instance v3, Ljava/lang/StringBuilder;

    .line 279
    .line 280
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 298
    .line 299
    .line 300
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 301
    .line 302
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 303
    .line 304
    .line 305
    const-string v0, "Sony\u7cbe\u9009\u4f1a\u5458"

    .line 306
    .line 307
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 308
    .line 309
    goto/16 :goto_0

    .line 310
    .line 311
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 312
    .line 313
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getWid()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    const-string v9, "a1b2c3d4e5f6g7"

    .line 318
    .line 319
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    if-eqz v2, :cond_4

    .line 324
    .line 325
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 326
    .line 327
    iget-object v3, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 328
    .line 329
    invoke-virtual {v3}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    check-cast v2, Landroid/widget/TextView;

    .line 341
    .line 342
    new-instance v3, Ljava/lang/StringBuilder;

    .line 343
    .line 344
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 362
    .line 363
    .line 364
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 365
    .line 366
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 367
    .line 368
    .line 369
    const-string v0, "MQA\u4f1a\u5458\u670d\u52a1"

    .line 370
    .line 371
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 372
    .line 373
    goto/16 :goto_0

    .line 374
    .line 375
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 376
    .line 377
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getWid()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    const-string v9, "a2b3c4d5e6f7g8"

    .line 382
    .line 383
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v2

    .line 387
    if-eqz v2, :cond_9

    .line 388
    .line 389
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 390
    .line 391
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    const-string v9, "4"

    .line 396
    .line 397
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    const-string v9, "HiFi\u97f3\u4e50\uff1a"

    .line 402
    .line 403
    if-eqz v2, :cond_5

    .line 404
    .line 405
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 406
    .line 407
    new-instance v3, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 416
    .line 417
    invoke-virtual {v4}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    check-cast v2, Landroid/widget/TextView;

    .line 436
    .line 437
    new-instance v3, Ljava/lang/StringBuilder;

    .line 438
    .line 439
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 440
    .line 441
    .line 442
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 457
    .line 458
    .line 459
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 460
    .line 461
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 462
    .line 463
    .line 464
    const-string v0, "HiFi\u97f3\u4e50\u4f1a\u5458"

    .line 465
    .line 466
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 467
    .line 468
    goto/16 :goto_0

    .line 469
    .line 470
    :cond_5
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 471
    .line 472
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    if-eqz v2, :cond_6

    .line 481
    .line 482
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 483
    .line 484
    new-instance v3, Ljava/lang/StringBuilder;

    .line 485
    .line 486
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 493
    .line 494
    invoke-virtual {v4}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v3

    .line 505
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    check-cast v2, Landroid/widget/TextView;

    .line 513
    .line 514
    new-instance v3, Ljava/lang/StringBuilder;

    .line 515
    .line 516
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 517
    .line 518
    .line 519
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v4

    .line 523
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v3

    .line 533
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 534
    .line 535
    .line 536
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 537
    .line 538
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 539
    .line 540
    .line 541
    const-string v0, "HiFi\u97f3\u4e50\u6b4c\u66f2"

    .line 542
    .line 543
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 544
    .line 545
    goto/16 :goto_0

    .line 546
    .line 547
    :cond_6
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 548
    .line 549
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v2

    .line 553
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    move-result v2

    .line 557
    if-eqz v2, :cond_7

    .line 558
    .line 559
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 560
    .line 561
    new-instance v3, Ljava/lang/StringBuilder;

    .line 562
    .line 563
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 567
    .line 568
    .line 569
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 570
    .line 571
    invoke-virtual {v4}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v3

    .line 582
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    check-cast v2, Landroid/widget/TextView;

    .line 590
    .line 591
    new-instance v3, Ljava/lang/StringBuilder;

    .line 592
    .line 593
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 594
    .line 595
    .line 596
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v4

    .line 600
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 601
    .line 602
    .line 603
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v3

    .line 610
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 611
    .line 612
    .line 613
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 614
    .line 615
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 616
    .line 617
    .line 618
    const-string v0, "HiFi\u97f3\u4e50\u4e13\u8f91"

    .line 619
    .line 620
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 621
    .line 622
    goto/16 :goto_0

    .line 623
    .line 624
    :cond_7
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 625
    .line 626
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v2

    .line 630
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 631
    .line 632
    .line 633
    move-result v2

    .line 634
    if-eqz v2, :cond_8

    .line 635
    .line 636
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 637
    .line 638
    new-instance v3, Ljava/lang/StringBuilder;

    .line 639
    .line 640
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 647
    .line 648
    invoke-virtual {v4}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v4

    .line 652
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 653
    .line 654
    .line 655
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v3

    .line 659
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 663
    .line 664
    .line 665
    move-result-object v2

    .line 666
    check-cast v2, Landroid/widget/TextView;

    .line 667
    .line 668
    new-instance v3, Ljava/lang/StringBuilder;

    .line 669
    .line 670
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 671
    .line 672
    .line 673
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v4

    .line 677
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 681
    .line 682
    .line 683
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 688
    .line 689
    .line 690
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 691
    .line 692
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 693
    .line 694
    .line 695
    const-string v0, "HiFi\u97f3\u4e50\u6b4c\u5355"

    .line 696
    .line 697
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 698
    .line 699
    goto :goto_0

    .line 700
    :cond_8
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 701
    .line 702
    invoke-virtual {v2}, Lcom/auraudio/music/online/sony/PriceInfo;->getType()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v2

    .line 706
    const-string v3, "5"

    .line 707
    .line 708
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 709
    .line 710
    .line 711
    move-result v2

    .line 712
    if-eqz v2, :cond_a

    .line 713
    .line 714
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 715
    .line 716
    new-instance v3, Ljava/lang/StringBuilder;

    .line 717
    .line 718
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 719
    .line 720
    .line 721
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 722
    .line 723
    .line 724
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfo:Lcom/auraudio/music/online/sony/PriceInfo;

    .line 725
    .line 726
    invoke-virtual {v4}, Lcom/auraudio/music/online/sony/PriceInfo;->getName()Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v4

    .line 730
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 731
    .line 732
    .line 733
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 741
    .line 742
    .line 743
    move-result-object v2

    .line 744
    check-cast v2, Landroid/widget/TextView;

    .line 745
    .line 746
    new-instance v3, Ljava/lang/StringBuilder;

    .line 747
    .line 748
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 749
    .line 750
    .line 751
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v4

    .line 755
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 756
    .line 757
    .line 758
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 759
    .line 760
    .line 761
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 762
    .line 763
    .line 764
    move-result-object v3

    .line 765
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 766
    .line 767
    .line 768
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_indata_tv:Landroid/widget/TextView;

    .line 769
    .line 770
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 771
    .line 772
    .line 773
    const-string v0, "HiFi\u97f3\u4e50\u4e0b\u8f7d\u589e\u91cf\u5305"

    .line 774
    .line 775
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 776
    .line 777
    goto :goto_0

    .line 778
    :cond_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 779
    .line 780
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 781
    .line 782
    .line 783
    const-string v2, "\u5b89\u5353"

    .line 784
    .line 785
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 786
    .line 787
    .line 788
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->type:Ljava/lang/String;

    .line 789
    .line 790
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 791
    .line 792
    .line 793
    const-string v2, "\u4e8c\u7ef4\u7801\u6d4b\u8bd5"

    .line 794
    .line 795
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 796
    .line 797
    .line 798
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v0

    .line 802
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billTitle:Ljava/lang/String;

    .line 803
    .line 804
    :cond_a
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 805
    .line 806
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/BillInfoV3;->getRealPay()Ljava/lang/String;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 811
    .line 812
    .line 813
    move-result-wide v2

    .line 814
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->money:D

    .line 815
    .line 816
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->pay_price_tv:Landroid/widget/TextView;

    .line 817
    .line 818
    new-instance v2, Ljava/lang/StringBuilder;

    .line 819
    .line 820
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 821
    .line 822
    .line 823
    const-string v3, ""

    .line 824
    .line 825
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 826
    .line 827
    .line 828
    iget-wide v3, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->money:D

    .line 829
    .line 830
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 831
    .line 832
    .line 833
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v2

    .line 837
    const/4 v3, 0x1

    .line 838
    new-array v3, v3, [Ljava/lang/Object;

    .line 839
    .line 840
    aput-object v2, v3, v1

    .line 841
    .line 842
    const v1, 0x7f1304d0

    .line 843
    .line 844
    .line 845
    invoke-virtual {p0, v1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v1

    .line 849
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 850
    .line 851
    .line 852
    return-void
.end method


# virtual methods
.method public initQueryButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/BillInfoV3;->getBillNo()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->getPayResult(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 13
    .line 14
    .line 15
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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHandler:Landroid/os/Handler;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHandler:Landroid/os/Handler;

    .line 18
    .line 19
    const/16 v1, 0x3ea

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHandler:Landroid/os/Handler;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->mHandler:Landroid/os/Handler;

    .line 31
    .line 32
    :cond_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/dingfang/bills/BillInfoEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/bills/BillInfoEvent;->getBillInfoV3()Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/bills/BillInfoEvent;->getPriceInfos()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->priceInfos:Ljava/util/List;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->updateQrCode()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/bills/BillInfoEvent;->getBillInfoV3()Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/BillInfoV3;->getQrCode()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->updateCode(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->initQueryButton()V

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
