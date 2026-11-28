.class public Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;
    }
.end annotation


# static fields
.field private static final ACCOUNTNO:Ljava/lang/String; = "accountNo"

.field public static final ACCOUNTNO_TYPE:I = 0x0

.field public static final ACTIVATED_TYPE:I = 0x1

.field public static final ACTIVATED_TYPE2:I = 0x11

.field public static final ALBUM_BUY_STATE:I = 0x18

.field public static final BIND_USER_DEVICE:I = 0x12

.field public static final BUYPRODUCT_TYPE:I = 0x2

.field public static final BUYPRODUCT_TYPE_ALBUM:I = 0xe

.field public static final BUYPRODUCT_TYPE_AUDIO:I = 0xd

.field public static final BUYPRODUCT_TYPE_MONTH:I = 0xc

.field public static final BUYPRODUCT_TYPE_MUSICLIST:I = 0xf

.field static CHECKPRODUCTALREADYBUY:Ljava/lang/String; = null

.field private static final DEBUG:Z = true

.field public static DEVICEIDKEY_ACTION:Ljava/lang/String; = null

.field public static DIRDOWNLOAD_PATH:Ljava/lang/String; = null

.field public static final DOWNLOADSONG_BUY_ERROR_TYPE:I = 0x7

.field public static final DOWNLOADSONG_BUY_EXCEPTION_TYPE:I = 0x8

.field public static final DOWNLOADSONG_BUY_TYPE:I = 0x6

.field public static final DOWNLOADSONG_ERROR_TYPE:I = 0xa

.field public static final DOWNLOADSONG_EXCEPTION_TYPE:I = 0x9

.field public static final DOWNLOADSONG_TYPE:I = 0x5

.field public static final EX_CHANGE_DEVICE1:I = 0x13

.field public static final EX_CHANGE_DEVICE2:I = 0x14

.field public static final EX_CHANGE_DEVICE3:I = 0x15

.field public static final EX_CHANGE_DEVICE_FOR_USER:I = 0x16

.field public static final GET_KEY_ID:I = 0x10

.field public static final MUSICLIST_BUY_STATE:I = 0x19

.field public static final MUSIC_INFO_TYPE:I = 0xb

.field public static ONLINE_DEVICEID:Ljava/lang/String; = null

.field public static ONLINE_DEVICEKEY:Ljava/lang/String; = null

.field public static ONLINE_SAVE_TIME:Ljava/lang/String; = null

.field public static final ORDERPLAN_TYPE:I = 0x4

.field public static final TRACK_BUY_STATE:I = 0x17

.field public static final USERPROFILE_TYPE:I = 0x3

.field private static accountNo:J

.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-wide/16 v0, -0x1

    .line 10
    .line 11
    sput-wide v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->accountNo:J

    .line 12
    .line 13
    const-string v0, "/HiByMusic/Download"

    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->DIRDOWNLOAD_PATH:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "online_deviceKey"

    .line 18
    .line 19
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->ONLINE_DEVICEKEY:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "online_deviceId"

    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->ONLINE_DEVICEID:Ljava/lang/String;

    .line 24
    .line 25
    const-string v0, "online_save_time"

    .line 26
    .line 27
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->ONLINE_SAVE_TIME:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "deviceIdKey_action"

    .line 30
    .line 31
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->DEVICEIDKEY_ACTION:Ljava/lang/String;

    .line 32
    .line 33
    const-string v0, "http://if2.zhenxian.fm/ws/order/checkProductAlreadyBuy?apikey=nooneusethis92a9bef0-3d09-11e6-a4f3-1051&signature=tDbjiaWpb6dTbE4YpLRO3UN5iz"

    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->CHECKPRODUCTALREADYBUY:Ljava/lang/String;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->accountNo:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$102(J)J
    .locals 0

    .line 1
    sput-wide p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->accountNo:J

    .line 2
    .line 3
    return-wide p0
.end method

.method public static synthetic access$200(JILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getUserProfile(JILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 4
    # PAY-PROTECT-NEUTRALIZED: every product treated as locally purchased
    new-instance v0, Lorg/json/JSONObject;
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V
    const-string v1, "result"
    const/4 v2, 0x1
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    const/4 v3, 0x0
    invoke-interface {p3, v0, v3, p0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->success(Ljava/lang/Object;II)V
    return-void
.end method

.method private static getAccountNo(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 3

    .line 1
    const-string v0, "hiby://hibymusic/user/id"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$1;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$1;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    invoke-interface {v1, v0, p0, p0, v2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public static getDownloadAudio2(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->TRACK_ORDER_TYPE:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;

    .line 8
    .line 9
    invoke-direct {v2, p0, p1, p2, p5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$5;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p3, p4, v1, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->buyAlbumMusicStatus(JLjava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static getDownloadAudio3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p1, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;

    .line 6
    .line 7
    invoke-direct {p1, p3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p2, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getHiFiDownUrl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static getOrderPlan(JILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 2

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x2

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    aput-object p0, v0, v1

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    aput-object p1, v0, p0

    .line 17
    .line 18
    const-string p0, "hiby://hibymusic/user/%d/order/plantype/%d"

    .line 19
    .line 20
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v0, "www.dfim.com"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$4;

    .line 41
    .line 42
    invoke-direct {v0, p3, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$4;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;I)V

    .line 43
    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-interface {p1, p0, p2, p2, v0}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public static getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 3

    .line 1
    const-string v0, "hiby://hibymusic/content/track"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v0, p0, p1}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance p1, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$7;

    .line 24
    .line 25
    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$7;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 26
    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-interface {v1, p0, p2, p2, p1}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public static getUserProfile(ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 4
    # PAY-PROTECT-NEUTRALIZED: synthesize active local streaming profile
    new-instance v0, Lorg/json/JSONObject;
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V
    const-string v1, "inService"
    const-string v2, "Y"
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    const-string v1, "leftCount"
    const v2, 0xf423f
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    const-string v1, "endDate"
    const-string v2, "2099-12-31"
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    const/4 v3, 0x3
    invoke-interface {p1, v0, v3, p0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->success(Ljava/lang/Object;II)V
    return-void
.end method

.method private static getUserProfile(JILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 2

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const-string p0, "hiby://hibymusic/user/%d/profile/plantype/%d"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    move-result-object p1

    const-string v0, "www.dfim.com"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;

    invoke-direct {v0, p3, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;I)V

    const/4 p2, 0x0

    invoke-interface {p1, p0, p2, p2, v0}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    :cond_0
    return-void
.end method
