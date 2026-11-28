.class public Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementAsyncInterface;,
        Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;,
        Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;,
        Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$SaveBitmap;,
        Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$DownlodaListener;,
        Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$ErrListener;
    }
.end annotation


# static fields
.field private static final ADVERTISEMENT_ID:Ljava/lang/String; = "advertisement_id"

.field private static final AD_INFO:Ljava/lang/String; = "ad_info"

.field private static final BEHAND_SHOW_NAME:Ljava/lang/String; = "behand_show_adv_picture_name"

.field private static final DEBUG:Z = true

.field private static final DISPLAY_16_9:F = 1.7777778f

.field private static final DISPLAY_5_3:F = 1.6666666f

.field private static final END_TIME:Ljava/lang/String; = "end_time"

.field public static final JUMP_LINK:Ljava/lang/String; = "jump_link"

.field private static final PICTURE_ID:Ljava/lang/String; = "picture_id"

.field private static final START_TIME:Ljava/lang/String; = "start_time"

.field private static final WIDE_SHOW_NAME:Ljava/lang/String; = "wide_show_adv_picture_name"

.field private static ad_info:Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody; = null

.field private static advertisementPath:Ljava/lang/String; = null

.field private static isCommitData:Z = false

.field private static mCurrentPictureName:Ljava/lang/String;

.field private static mCurrentWidePictureName:Ljava/lang/String;

.field private static mGson:Lcom/google/gson/Gson;

.field private static mRAAI:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementAsyncInterface;

.field private static mRAI:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

.field private static screenHeigh:I

.field private static screenWidth:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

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

.method public static synthetic access$100()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1000(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->saveAd_Info(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$102(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->setoldadInfo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic access$1200(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementAsyncInterface;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mRAAI:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementAsyncInterface;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$202(Z)Z
    .locals 0

    .line 1
    sput-boolean p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isCommitData:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mRAI:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$400()Lcom/google/gson/Gson;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mGson:Lcom/google/gson/Gson;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$500()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentPictureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$502(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentPictureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getCurrentPictureName(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$700()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentWidePictureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$702(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentWidePictureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isThePictureNameExistInLocal(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;)Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->ad_info:Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 2
    .line 3
    return-object p0
.end method

.method private static adaptiveDisplay(IIF)Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x3fe38e39

    .line 2
    .line 3
    .line 4
    sub-float v0, p2, v0

    .line 5
    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x3fd55555

    .line 11
    .line 12
    .line 13
    sub-float/2addr p2, v1

    .line 14
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    cmpl-float p2, v0, p2

    .line 19
    .line 20
    if-lez p2, :cond_1

    .line 21
    .line 22
    div-int/lit8 p0, p0, 0x3

    .line 23
    .line 24
    div-int/lit8 p1, p1, 0x5

    .line 25
    .line 26
    if-le p0, p1, :cond_0

    .line 27
    .line 28
    mul-int/lit8 p1, p0, 0x3

    .line 29
    .line 30
    mul-int/lit8 p0, p0, 0x5

    .line 31
    .line 32
    invoke-static {p1, p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getDisplayNumber(II)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_0
    mul-int/lit8 p0, p1, 0x3

    .line 38
    .line 39
    mul-int/lit8 p1, p1, 0x5

    .line 40
    .line 41
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getDisplayNumber(II)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_1
    div-int/lit8 p0, p0, 0x9

    .line 47
    .line 48
    div-int/lit8 p1, p1, 0x10

    .line 49
    .line 50
    if-le p0, p1, :cond_2

    .line 51
    .line 52
    mul-int/lit8 p1, p0, 0x9

    .line 53
    .line 54
    mul-int/lit8 p0, p0, 0x10

    .line 55
    .line 56
    invoke-static {p1, p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getDisplayNumber(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_2
    mul-int/lit8 p0, p1, 0x9

    .line 62
    .line 63
    mul-int/lit8 p1, p1, 0x10

    .line 64
    .line 65
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getDisplayNumber(II)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method private static checkIsLanShow(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/content/res/Configuration;->orientation:I

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    return p0
.end method

.method public static enterAdvertisement(Landroid/content/Context;J)V
    .locals 8

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isCommitData:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenWidth:I

    .line 15
    .line 16
    sget v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenHeigh:I

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getDisplayNumber(II)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getAdvId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->getInstance()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const-string v5, "0"

    .line 39
    .line 40
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->setUploadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->uploadAdvShowMessage()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method private static getAdvId()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, ""

    .line 10
    .line 11
    const-string v3, "advertisement_id"

    .line 12
    .line 13
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method private static getBaseUrl()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->getAdvertisementUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static getCurrentPictureName(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    if-lez v1, :cond_0

    .line 11
    .line 12
    array-length p0, v0

    .line 13
    add-int/lit8 p0, p0, -0x1

    .line 14
    .line 15
    aget-object p0, v0, p0

    .line 16
    .line 17
    :cond_0
    return-object p0
.end method

.method private static getDisplayNumber(II)Ljava/lang/String;
    .locals 11

    .line 1
    int-to-float v0, p1

    .line 2
    int-to-float v1, p0

    .line 3
    div-float/2addr v0, v1

    .line 4
    const v1, 0x3fe38e39

    .line 5
    .line 6
    .line 7
    cmpl-float v1, v0, v1

    .line 8
    .line 9
    if-nez v1, :cond_7

    .line 10
    .line 11
    const-string p0, "854*480"

    .line 12
    .line 13
    const-string v0, "return 854*480"

    .line 14
    .line 15
    const/16 v1, 0x356

    .line 16
    .line 17
    if-eq p1, v1, :cond_6

    .line 18
    .line 19
    const-string v2, "960*540"

    .line 20
    .line 21
    const-string v3, "return 960*540"

    .line 22
    .line 23
    const/16 v4, 0x3c0

    .line 24
    .line 25
    if-eq p1, v4, :cond_5

    .line 26
    .line 27
    const-string v5, "1280*720"

    .line 28
    .line 29
    const-string v6, "return 1280*720"

    .line 30
    .line 31
    const/16 v7, 0x500

    .line 32
    .line 33
    if-eq p1, v7, :cond_4

    .line 34
    .line 35
    const/16 v8, 0x780

    .line 36
    .line 37
    const-string v9, "1920*1080"

    .line 38
    .line 39
    const-string v10, "return 1920*1080"

    .line 40
    .line 41
    if-eq p1, v8, :cond_3

    .line 42
    .line 43
    if-ge p1, v1, :cond_0

    .line 44
    .line 45
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_0
    if-ge p1, v4, :cond_1

    .line 52
    .line 53
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 54
    .line 55
    invoke-virtual {p0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-object v2

    .line 59
    :cond_1
    if-ge p1, v7, :cond_2

    .line 60
    .line 61
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 62
    .line 63
    invoke-virtual {p0, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object v5

    .line 67
    :cond_2
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 68
    .line 69
    invoke-virtual {p0, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object v9

    .line 73
    :cond_3
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 74
    .line 75
    invoke-virtual {p0, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object v9

    .line 79
    :cond_4
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 80
    .line 81
    invoke-virtual {p0, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-object v5

    .line 85
    :cond_5
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 86
    .line 87
    invoke-virtual {p0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-object v2

    .line 91
    :cond_6
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-object p0

    .line 97
    :cond_7
    const v1, 0x3fd55555

    .line 98
    .line 99
    .line 100
    cmpl-float v1, v0, v1

    .line 101
    .line 102
    if-nez v1, :cond_11

    .line 103
    .line 104
    const-string p0, "480*320"

    .line 105
    .line 106
    const-string v0, "return 480*320"

    .line 107
    .line 108
    const/16 v1, 0x212

    .line 109
    .line 110
    if-eq p1, v1, :cond_10

    .line 111
    .line 112
    const-string v2, "return 800*480"

    .line 113
    .line 114
    const/16 v3, 0x320

    .line 115
    .line 116
    if-eq p1, v3, :cond_f

    .line 117
    .line 118
    const/16 v4, 0x4b0

    .line 119
    .line 120
    const-string v5, "1184*720"

    .line 121
    .line 122
    const-string v6, "return 1184*720"

    .line 123
    .line 124
    if-eq p1, v4, :cond_e

    .line 125
    .line 126
    const/16 v7, 0x532

    .line 127
    .line 128
    if-eq p1, v7, :cond_d

    .line 129
    .line 130
    const/16 v8, 0x708

    .line 131
    .line 132
    const-string v9, "1776*1080"

    .line 133
    .line 134
    const-string v10, "return 1776*1080"

    .line 135
    .line 136
    if-eq p1, v8, :cond_c

    .line 137
    .line 138
    if-ge p1, v1, :cond_8

    .line 139
    .line 140
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    return-object p0

    .line 146
    :cond_8
    if-ge p1, v3, :cond_9

    .line 147
    .line 148
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 149
    .line 150
    invoke-virtual {p0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string p0, "800*480"

    .line 154
    .line 155
    return-object p0

    .line 156
    :cond_9
    if-ge p1, v4, :cond_a

    .line 157
    .line 158
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 159
    .line 160
    invoke-virtual {p0, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    return-object v5

    .line 164
    :cond_a
    if-ge p1, v7, :cond_b

    .line 165
    .line 166
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 167
    .line 168
    invoke-virtual {p0, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    return-object v5

    .line 172
    :cond_b
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 173
    .line 174
    invoke-virtual {p0, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    return-object v9

    .line 178
    :cond_c
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 179
    .line 180
    invoke-virtual {p0, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    return-object v9

    .line 184
    :cond_d
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 185
    .line 186
    const-string p1, "return 1280*800"

    .line 187
    .line 188
    invoke-virtual {p0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    const-string p0, "1280*800"

    .line 192
    .line 193
    return-object p0

    .line 194
    :cond_e
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 195
    .line 196
    invoke-virtual {p0, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    return-object v5

    .line 200
    :cond_f
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 201
    .line 202
    invoke-virtual {p0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    const-string p0, "800*480"

    .line 206
    .line 207
    return-object p0

    .line 208
    :cond_10
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 209
    .line 210
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    return-object p0

    .line 214
    :cond_11
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->adaptiveDisplay(IIF)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    return-object p0
.end method

.method public static getFile(Landroid/content/Context;)Ljava/io/File;
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "/adv_picture"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->checkIsLanShow(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "wide_adv"

    .line 47
    .line 48
    const-string v2, "wide_show_adv_picture_name"

    .line 49
    .line 50
    invoke-virtual {p0, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    sput-object p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentPictureName:Ljava/lang/String;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "adv"

    .line 66
    .line 67
    const-string v2, "behand_show_adv_picture_name"

    .line 68
    .line 69
    invoke-virtual {p0, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sput-object p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentPictureName:Ljava/lang/String;

    .line 74
    .line 75
    :goto_0
    sget-object p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentPictureName:Ljava/lang/String;

    .line 76
    .line 77
    const/4 v0, 0x0

    .line 78
    const/4 v1, 0x0

    .line 79
    if-nez p0, :cond_2

    .line 80
    .line 81
    sput-boolean v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isCommitData:Z

    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_2
    new-instance p0, Ljava/io/File;

    .line 85
    .line 86
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 87
    .line 88
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentPictureName:Ljava/lang/String;

    .line 89
    .line 90
    invoke-direct {p0, v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    sput-boolean v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isCommitData:Z

    .line 101
    .line 102
    return-object p0

    .line 103
    :cond_3
    sput-boolean v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isCommitData:Z

    .line 104
    .line 105
    return-object v0
.end method

.method public static getMacAddress(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getPictureId()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, ""

    .line 10
    .line 11
    const-string v3, "picture_id"

    .line 12
    .line 13
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static getRequestQueue()LG2/n;
    .locals 1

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
    return-object v0
.end method

.method private static getWH(Landroid/app/Activity;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/util/DisplayMetrics;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, v0}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 15
    .line 16
    .line 17
    iget p0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 18
    .line 19
    sput p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenWidth:I

    .line 20
    .line 21
    iget p0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 22
    .line 23
    sput p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenHeigh:I

    .line 24
    .line 25
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "getWH screenWidth : "

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    sget v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenWidth:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v1, "getWH screenHeigh : "

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    sget v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenHeigh:I

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public static interruptAdvertisement(Landroid/content/Context;J)V
    .locals 8

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isCommitData:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenWidth:I

    .line 15
    .line 16
    sget v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenHeigh:I

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getDisplayNumber(II)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getAdvId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->getInstance()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const-string v5, "0"

    .line 39
    .line 40
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->setUploadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->uploadAdvShowMessage()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method private static isThePictureNameExistInLocal(Ljava/lang/String;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "/adv_picture"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 35
    .line 36
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 37
    .line 38
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->advertisementPath:Ljava/lang/String;

    .line 39
    .line 40
    invoke-direct {v0, v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    return p0
.end method

.method private static saveAd_Info(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getEndTime()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->stringToLong(Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getStartTime()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->stringToLong(Ljava/lang/String;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    sub-long/2addr v1, v3

    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "start_time"

    .line 35
    .line 36
    invoke-virtual {v0, v4, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string v3, "advertisement_id"

    .line 56
    .line 57
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getImageList()Ljava/util/ArrayList;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getId()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const-string v3, "picture_id"

    .line 88
    .line 89
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getEndTime()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->stringToLong(Ljava/lang/String;)J

    .line 105
    .line 106
    .line 107
    move-result-wide v1

    .line 108
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    const-string v4, "end_time"

    .line 113
    .line 114
    invoke-virtual {v0, v4, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 115
    .line 116
    .line 117
    new-instance v0, Ljava/lang/Thread;

    .line 118
    .line 119
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;

    .line 120
    .line 121
    invoke-direct {v1, p1, p0, p2, p3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;-><init>(Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public static saveBitmapFile(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$SaveBitmap;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$SaveBitmap;-><init>(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static setoldadInfo()Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "ad_info"

    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    const-string v4, ""

    .line 13
    .line 14
    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mGson:Lcom/google/gson/Gson;

    .line 25
    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    new-instance v2, Lcom/google/gson/Gson;

    .line 29
    .line 30
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 31
    .line 32
    .line 33
    sput-object v2, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mGson:Lcom/google/gson/Gson;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v1

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mGson:Lcom/google/gson/Gson;

    .line 39
    .line 40
    const-class v3, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 41
    .line 42
    invoke-virtual {v2, v1, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 47
    .line 48
    sput-object v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->ad_info:Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getImageList()Ljava/util/ArrayList;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getUrl()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getCurrentPictureName(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    sput-object v1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mCurrentPictureName:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->isThePictureNameExistInLocal(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    :cond_1
    return v0

    .line 79
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    return v0
.end method

.method private static stringToLong(Ljava/lang/String;)J
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method


# virtual methods
.method public getAdvertisementInfo(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getWH(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/gson/Gson;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mGson:Lcom/google/gson/Gson;

    .line 10
    .line 11
    sput-object p2, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mRAI:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getPictureId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget p2, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenWidth:I

    .line 30
    .line 31
    sget v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->screenHeigh:I

    .line 32
    .line 33
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getDisplayNumber(II)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 38
    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "resolution   :   "

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance v6, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;

    .line 60
    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-direct {v6, p1, p2}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->getInstance()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->setDownloadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;)Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->getAdvertisementMessage()V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public removeRequsetAdvertisementInterface()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->mRAI:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 3
    .line 4
    return-void
.end method
