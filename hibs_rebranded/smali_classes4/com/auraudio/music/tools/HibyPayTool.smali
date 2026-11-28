.class public Lcom/auraudio/music/tools/HibyPayTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/HibyPayTool$DialogMenuOnClickListener;,
        Lcom/auraudio/music/tools/HibyPayTool$GooglePurchasesUpdatedLisenter;,
        Lcom/auraudio/music/tools/HibyPayTool$GoogleBillingClientStateListener;,
        Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;
    }
.end annotation


# static fields
.field public static final DATE_FORMAT:Ljava/lang/String; = "yyyy-MM-dd HH:mm:ss"

.field public static final HIFI_ALBUM_TYPE:Ljava/lang/String; = "2"

.field public static final HIFI_CHANNEL:Ljava/lang/String; = "HIFI"

.field private static final HIFI_DOWNLOAD_TYPE:Ljava/lang/String; = "5"

.field private static final HIFI_PLAYLIST_TYPE:Ljava/lang/String; = "3"

.field public static final HIFI_TRACK_TYPE:Ljava/lang/String; = "1"

.field private static final HIFI_VIP_TYPE:Ljava/lang/String; = "4"

.field public static final HIFI_WID:Ljava/lang/String; = "a2b3c4d5e6f7g8"

.field public static final MMQ_CHANNEL:Ljava/lang/String; = "HIBY"

.field public static final MODLE_MMQ:I = 0x3

.field public static final MODLE_SONG:I = 0x2

.field public static final MODLE_VIP:I = 0x1

.field public static final PAYMENT_ENDDATE:Ljava/lang/String; = "payment_enddate"

.field public static final PAYMENT_MODLE:Ljava/lang/String; = "payment_mode"

.field public static final PAYMENT_OBJ:Ljava/lang/String; = "payment_obj"

.field public static final SKUID:Ljava/lang/String;

.field public static final SONY_CHANNEL:Ljava/lang/String; = "SONY"

.field private static final SONY_DOWN_ALBUM:Ljava/lang/String; = "2"

.field private static final SONY_DOWN_TRACK:Ljava/lang/String; = "3"

.field private static final SONY_WID:Ljava/lang/String; = "a3b4c5d6e7f8g9"

.field private static final TAG:Ljava/lang/String; = "HibyPayTool"

.field private static final WECHATID:Ljava/lang/String; = "wx6710a239fadd104a"

.field public static final alipay_app:Ljava/lang/String; = "ALI_APP"

.field public static final alipay_qr:Ljava/lang/String; = "ALI_OFFLINE_QRCODE"

.field private static volatile hibyPayTool:Lcom/auraudio/music/tools/HibyPayTool; = null

.field public static final wechat_app:Ljava/lang/String; = "WX_APP"

.field public static final wechat_qr:Ljava/lang/String; = "WX_NATIVE"


# instance fields
.field private api:Lcom/tencent/mm/opensdk/openapi/IWXAPI;

.field commanDialog:LP6/A;

.field private exchangeDialog:Landroid/app/Dialog;

.field loadingDialog:Landroid/app/Dialog;

.field private mBillingClient:Lcom/android/billingclient/api/h;

.field private mBillingClientStateLisnter:Lcom/auraudio/music/tools/HibyPayTool$GoogleBillingClientStateListener;

.field private mCheckCoupons:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private mDialog:Landroid/app/Dialog;

.field private mIsBillingClientReady:Z

.field private final mIsIntenationalProduct:Z

.field private mLisenter:Lcom/auraudio/music/tools/HibyPayTool$GooglePurchasesUpdatedLisenter;

.field private mOutSideLisenter:Lcom/android/billingclient/api/E;

.field private resources_channel:Ljava/lang/String;

.field private toastMsg:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getMmqFlag()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ".inapp.purchase"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/auraudio/music/tools/HibyPayTool;->SKUID:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->resources_channel:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mIsBillingClientReady:Z

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsHuaweiApp()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    const-string v1, "wx6710a239fadd104a"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/tencent/mm/opensdk/openapi/WXAPIFactory;->createWXAPI(Landroid/content/Context;Ljava/lang/String;)Lcom/tencent/mm/opensdk/openapi/IWXAPI;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->api:Lcom/tencent/mm/opensdk/openapi/IWXAPI;

    .line 38
    .line 39
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput-boolean v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mIsIntenationalProduct:Z

    .line 44
    .line 45
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/HibyPayTool;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool;->lambda$showExchangeDialog$4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/HibyPayTool;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HibyPayTool;->resources_channel:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HibyPayTool;->payFromAlipay(Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/tools/HibyPayTool;Ljava/lang/String;Lcom/android/billingclient/api/B;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HibyPayTool;->querySku(Ljava/lang/String;Lcom/android/billingclient/api/B;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/tools/HibyPayTool;)Lcom/android/billingclient/api/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mBillingClient:Lcom/android/billingclient/api/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1402(Lcom/auraudio/music/tools/HibyPayTool;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/HibyPayTool;->mIsBillingClientReady:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/tools/HibyPayTool;)Lcom/android/billingclient/api/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mOutSideLisenter:Lcom/android/billingclient/api/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HibyPayTool;->payFromWechat(Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/online/sony/BillInfoV3;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/HibyPayTool;->payFromQrCode(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/online/sony/BillInfoV3;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/HibyPayTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HibyPayTool;->dismissLoadDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/tools/HibyPayTool;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HibyPayTool;->showSuccessDialog(Landroid/app/Activity;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/util/List;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/HibyPayTool;->showChangePayDialog(Landroid/app/Activity;Ljava/util/List;Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool;->showExchangeDialog(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/tools/HibyPayTool;)Landroid/app/Dialog;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HibyPayTool;->exchangeDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/tools/HibyPayTool;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool;->lambda$showChangePayDialog$1(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/tools/HibyPayTool;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool;->lambda$showInternationalChangePayDialog$2(Landroid/content/DialogInterface;)V

    return-void
.end method

.method private checkServicesConnect()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private clear()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private connectService()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static synthetic d(Landroid/view/View;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool;->lambda$showChangePayDialog$0(Landroid/view/View;Landroid/content/DialogInterface;)V

    return-void
.end method

.method private dismissLoadDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->loadingDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->loadingDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->loadingDialog:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/tools/HibyPayTool;Landroid/widget/EditText;Landroid/app/Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/HibyPayTool;->lambda$showExchangeDialog$3(Landroid/widget/EditText;Landroid/app/Activity;Landroid/view/View;)V

    return-void
.end method

.method private exchangeMqa(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/HibyPayTool;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/HibyPayTool;->hibyPayTool:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/HibyPayTool;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/HibyPayTool;->hibyPayTool:Lcom/auraudio/music/tools/HibyPayTool;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/HibyPayTool;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/HibyPayTool;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/HibyPayTool;->hibyPayTool:Lcom/auraudio/music/tools/HibyPayTool;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/tools/HibyPayTool;->hibyPayTool:Lcom/auraudio/music/tools/HibyPayTool;

    .line 27
    .line 28
    return-object v0
.end method

.method public static isAliPayInstalled(Landroid/content/Context;)Z
    .locals 3

    .line 1
    const-string v0, "alipays://platformapi/startApp"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroid/content/Intent;

    .line 8
    .line 9
    const-string v2, "android.intent.action.VIEW"

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v1, p0}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    :goto_0
    return p0
.end method

.method public static isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    const/4 p0, 0x0

    .line 25
    :goto_0
    if-eqz p0, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    :cond_1
    :goto_1
    return v1
.end method

.method public static isWeChatAppInstalled(Landroid/content/Context;)Z
    .locals 1

    .line 1
    const-string v0, "wx6710a239fadd104a"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/tencent/mm/opensdk/openapi/WXAPIFactory;->createWXAPI(Landroid/content/Context;Ljava/lang/String;)Lcom/tencent/mm/opensdk/openapi/IWXAPI;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/tencent/mm/opensdk/openapi/IWXAPI;->isWXAppInstalled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const-string v0, "com.tencent.mm"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/HibyPayTool;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method private static synthetic lambda$showChangePayDialog$0(Landroid/view/View;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    const p1, 0x7f0a0981

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const p1, 0x8008

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private synthetic lambda$showChangePayDialog$1(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HibyPayTool;->dismissPayDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$showExchangeDialog$3(Landroid/widget/EditText;Landroid/app/Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/tools/HibyPayTool;->exchangeMqa(Landroid/app/Activity;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$showExchangeDialog$4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool;->exchangeDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$showInternationalChangePayDialog$2(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HibyPayTool;->dismissPayDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private payFromAlipay(Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private payFromQrCode(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/online/sony/BillInfoV3;Ljava/util/List;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private payFromWechat(Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private querySku(Ljava/lang/String;Lcom/android/billingclient/api/B;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private requestExchangeBill(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private requestFreeBill(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private showChangePayDialog(Landroid/app/Activity;Ljava/util/List;Ljava/lang/String;Z)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private showExchangeDialog(Landroid/app/Activity;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private showSuccessDialog(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private showloaddingDialog(Landroid/content/Context;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method


# virtual methods
.method public acknowledgePurchase(Lcom/android/billingclient/api/Purchase;Lcom/android/billingclient/api/c;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public consumeAsync(Lcom/android/billingclient/api/Purchase;Lcom/android/billingclient/api/q;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public dismissPayDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mDialog:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method

.method public getResources_channel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->resources_channel:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSonyDownloadCoupon()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool;->mCheckCoupons:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    :goto_0
    return-object v0
.end method

.method public initGooglePay(Landroid/app/Activity;)Lcom/auraudio/music/tools/HibyPayTool;
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: never connect to Play Billing
    return-object p0
.end method

.method public isFeatureSupported(Ljava/lang/String;)Z
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public launchBillingFlow(Lcom/android/billingclient/api/A;Landroid/app/Activity;)Lcom/android/billingclient/api/o;
    .locals 2
    # PAY-PROTECT-NEUTRALIZED: return explicit billing failure
    new-instance v0, Lcom/android/billingclient/api/o;
    invoke-direct {v0}, Lcom/android/billingclient/api/o;-><init>()V
    const/4 v1, 0x2
    iput v1, v0, Lcom/android/billingclient/api/o;->a:I
    return-object v0
.end method

.method public payAndAddBill(Landroid/app/Activity;Ljava/util/List;I)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public queryPurchaseHistoryAsync(Ljava/lang/String;Lcom/android/billingclient/api/D;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public querySkuDetailsAsync(Ljava/lang/String;Lcom/android/billingclient/api/B;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestHiFiDownloadPay(Landroid/app/Activity;Lcom/auraudio/music/online/df/DownloadSet;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestHiFiMusicPay(Landroid/app/Activity;Lcom/auraudio/music/online/sony/PriceInfo;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestHiFiMusicVipPay(Landroid/app/Activity;Lcom/auraudio/music/online/df/MonthlySet;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestMmqPay(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestSonyHiresDownMallAlbumExchange(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestSonyHiresDownMallAlbumPay(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestSonyHiresDownMallTrackListPay(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public requestSonyHiresPay(Landroid/app/Activity;Lcom/auraudio/music/online/sony/SonyVipInfo;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public setResultLisenter(Lcom/android/billingclient/api/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool;->mOutSideLisenter:Lcom/android/billingclient/api/E;

    .line 2
    .line 3
    return-void
.end method

.method public setSonyDownloadCoupon(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool;->mCheckCoupons:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public showInternationalChangePayDialog(Landroid/app/Activity;ZLandroid/view/View$OnClickListener;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method
