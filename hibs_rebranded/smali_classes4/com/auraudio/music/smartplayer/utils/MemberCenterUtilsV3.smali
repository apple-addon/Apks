.class public Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;
.super Ljava/lang/Object;
.source "SourceFile"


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
    const-class v0, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-wide/16 v0, -0x1

    .line 10
    .line 11
    sput-wide v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->accountNo:J

    .line 12
    .line 13
    const-string v0, "/HiByMusic/Download"

    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->DIRDOWNLOAD_PATH:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "online_deviceKey"

    .line 18
    .line 19
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->ONLINE_DEVICEKEY:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "online_deviceId"

    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->ONLINE_DEVICEID:Ljava/lang/String;

    .line 24
    .line 25
    const-string v0, "online_save_time"

    .line 26
    .line 27
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->ONLINE_SAVE_TIME:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "deviceIdKey_action"

    .line 30
    .line 31
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->DEVICEIDKEY_ACTION:Ljava/lang/String;

    .line 32
    .line 33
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
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->accountNo:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$102(J)J
    .locals 0

    .line 1
    sput-wide p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->accountNo:J

    .line 2
    .line 3
    return-wide p0
.end method

.method public static exchangeDeviceForUser(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    const-string v1, "UTF-8"

    .line 10
    .line 11
    invoke-static {p0, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->auraudioServerUrlV3()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, "/app/hibyvip/exchangeDeviceForUser"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, "?to="

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, "&user="

    .line 58
    .line 59
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p0, "&fromchannel="

    .line 66
    .line 67
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    new-instance p0, LH2/m;

    .line 78
    .line 79
    new-instance v7, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$7;

    .line 80
    .line 81
    invoke-direct {v7, p3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$7;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 82
    .line 83
    .line 84
    new-instance v8, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$8;

    .line 85
    .line 86
    invoke-direct {v8, p3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$8;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 87
    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    const/4 v6, 0x0

    .line 91
    move-object v3, p0

    .line 92
    invoke-direct/range {v3 .. v8}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, p0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public static exchangeUserStage1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    const-string v1, "UTF-8"

    .line 10
    .line 11
    invoke-static {p2, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->auraudioServerUrlV3()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, "/app/hibyvip/exchangeUserForDeviceStage1"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, "?email="

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, "&mac="

    .line 58
    .line 59
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p0, "&pwd="

    .line 66
    .line 67
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p0, "&token="

    .line 74
    .line 75
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p0, "&fromchannel="

    .line 82
    .line 83
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    new-instance p0, LH2/m;

    .line 94
    .line 95
    new-instance v7, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$1;

    .line 96
    .line 97
    invoke-direct {v7, p5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$1;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 98
    .line 99
    .line 100
    new-instance v8, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$2;

    .line 101
    .line 102
    invoke-direct {v8, p5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$2;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 103
    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    const/4 v6, 0x0

    .line 107
    move-object v3, p0

    .line 108
    invoke-direct/range {v3 .. v8}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, p0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public static exchangeUserStage2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    const-string v1, "UTF-8"

    .line 10
    .line 11
    invoke-static {p2, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->auraudioServerUrlV3()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, "/app/hibyvip/exchangeUserForDeviceStage2"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, "?from="

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, "&mac="

    .line 58
    .line 59
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p0, "&to="

    .line 66
    .line 67
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p0, "&token="

    .line 74
    .line 75
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p0, "&fromchannel="

    .line 82
    .line 83
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    new-instance p0, LH2/m;

    .line 94
    .line 95
    new-instance v7, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$3;

    .line 96
    .line 97
    invoke-direct {v7, p5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$3;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 98
    .line 99
    .line 100
    new-instance v8, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$4;

    .line 101
    .line 102
    invoke-direct {v8, p5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$4;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 103
    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    const/4 v6, 0x0

    .line 107
    move-object v3, p0

    .line 108
    invoke-direct/range {v3 .. v8}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, p0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public static exchangeUserStage3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    const-string v1, "UTF-8"

    .line 10
    .line 11
    invoke-static {p2, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->auraudioServerUrlV3()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, "/app/hibyvip/exchangeUserForDeviceStage3"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, "?from="

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, "&mac="

    .line 58
    .line 59
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p0, "&to="

    .line 66
    .line 67
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p0, "&securityCode="

    .line 74
    .line 75
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p0, "&fromchannel="

    .line 82
    .line 83
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    new-instance p0, LH2/m;

    .line 94
    .line 95
    new-instance v7, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$5;

    .line 96
    .line 97
    invoke-direct {v7, p5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$5;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 98
    .line 99
    .line 100
    new-instance v8, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$6;

    .line 101
    .line 102
    invoke-direct {v8, p5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$6;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 103
    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    const/4 v6, 0x0

    .line 107
    move-object v3, p0

    .line 108
    invoke-direct/range {v3 .. v8}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, p0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 112
    .line 113
    .line 114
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
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$9;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$9;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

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

.method public static requestCanBuyMember(ILcom/auraudio/music/online/e;)V
    .locals 5

    .line 1
    sget-wide v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->accountNo:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Lcom/auraudio/music/online/df/DingFangApi;->requestCanBuyMember(JILcom/auraudio/music/online/e;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$10;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3$10;-><init>(ILcom/auraudio/music/online/e;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->getAccountNo(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
