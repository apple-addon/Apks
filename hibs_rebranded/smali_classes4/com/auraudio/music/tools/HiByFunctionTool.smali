.class public Lcom/auraudio/music/tools/HiByFunctionTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;
    }
.end annotation


# static fields
.field private static defaultLandScreen:Z

.field private static disableAd:Z

.field private static disableDeviceStorage:Z

.field private static disableGuide:Z

.field private static disableHiByLinkSetting:Z

.field private static disableMobileData:Z

.field private static disableSkin:Z

.field private static disableUser:Z

.field private static disableWifiTransfer:Z

.field private static hasAliyunpan:Z

.field private static hasBaiduYun:Z

.field private static hasChangeMusic:Z

.field private static hasChinaPay:Z

.field private static hasCloud189:Z

.field private static hasDriverMode:Z

.field private static hasEmby:Z

.field private static hasFloatOutput:Z

.field private static hasGooglePay:Z

.field private static hasHiByMediaAction:Z

.field private static hasHiBylinkClient:Z

.field private static hasHiBylinkServer:Z

.field private static hasHiFiMusic:Z

.field private static hasJellyfin:Z

.field private static hasLHDC:Z

.field private static hasLanShow:Z

.field private static hasOneDrive:Z

.field private static hasQobuzMusic:Z

.field private static hasSonyHires:Z

.field private static hasSubsonic:Z

.field private static hasTestingHouseFunction:Z

.field private static hasTidalMusic:Z

.field private static hasUAT:Z

.field private static hasWebDav:Z

.field private static interceptor:Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;

.field private static isAutoUpdate:Z

.field private static isHadSonyMall:Z

.field private static isInternational:Z

.field private static isPlayAllTime:Z

.field private static isSupportAutoRotation:Z

.field private static isSupportVersionChange:Z

.field private static landScreenSwitch:Z

.field private static final logger:Ljava/util/logging/Logger;

.field private static mVersionCode:I

.field private static mVersionName:Ljava/lang/String;

.field private static nativeSupportMmq:Z

.field private static supportUpdate:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/tools/HiByFunctionTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/tools/HiByFunctionTool;->logger:Ljava/util/logging/Logger;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkClient:Z

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkServer:Z

    .line 18
    .line 19
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 20
    .line 21
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 22
    .line 23
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 24
    .line 25
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 26
    .line 27
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTestingHouseFunction:Z

    .line 28
    .line 29
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasLanShow:Z

    .line 30
    .line 31
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasFloatOutput:Z

    .line 32
    .line 33
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableAd:Z

    .line 34
    .line 35
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 36
    .line 37
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 38
    .line 39
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableDeviceStorage:Z

    .line 40
    .line 41
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableGuide:Z

    .line 42
    .line 43
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasLHDC:Z

    .line 44
    .line 45
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasUAT:Z

    .line 46
    .line 47
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableUser:Z

    .line 48
    .line 49
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasBaiduYun:Z

    .line 50
    .line 51
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasOneDrive:Z

    .line 52
    .line 53
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableHiByLinkSetting:Z

    .line 54
    .line 55
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableSkin:Z

    .line 56
    .line 57
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasDriverMode:Z

    .line 58
    .line 59
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableWifiTransfer:Z

    .line 60
    .line 61
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableMobileData:Z

    .line 62
    .line 63
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasWebDav:Z

    .line 64
    .line 65
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSubsonic:Z

    .line 66
    .line 67
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasEmby:Z

    .line 68
    .line 69
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasJellyfin:Z

    .line 70
    .line 71
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasAliyunpan:Z

    .line 72
    .line 73
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasCloud189:Z

    .line 74
    .line 75
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 76
    .line 77
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->landScreenSwitch:Z

    .line 78
    .line 79
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->defaultLandScreen:Z

    .line 80
    .line 81
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 82
    .line 83
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime:Z

    .line 84
    .line 85
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportVersionChange:Z

    .line 86
    .line 87
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiByMediaAction:Z

    .line 88
    .line 89
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->supportUpdate:Z

    .line 90
    .line 91
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->nativeSupportMmq:Z

    .line 92
    .line 93
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoUpdate:Z

    .line 94
    .line 95
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportAutoRotation:Z

    .line 96
    .line 97
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isHadSonyMall:Z

    .line 98
    .line 99
    sput v0, Lcom/auraudio/music/tools/HiByFunctionTool;->mVersionCode:I

    .line 100
    .line 101
    const-string v0, ""

    .line 102
    .line 103
    sput-object v0, Lcom/auraudio/music/tools/HiByFunctionTool;->mVersionName:Ljava/lang/String;

    .line 104
    .line 105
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

.method private static getPhoneBrand()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const-string v0, "unknown"

    .line 17
    .line 18
    return-object v0
.end method

.method private static hasMagicWindow(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const-string v0, "ro.config.hw_fold_disp"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getProperties(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    xor-int/2addr v0, v1

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-static {p0}, Lcom/auraudio/music/tools/HiByFunctionTool;->isPad(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :cond_1
    :goto_0
    return v1
.end method

.method public static init(Landroid/content/Context;ILjava/lang/String;)V
    .locals 3

    .line 1
    sput p1, Lcom/auraudio/music/tools/HiByFunctionTool;->mVersionCode:I

    .line 2
    .line 3
    sput-object p2, Lcom/auraudio/music/tools/HiByFunctionTool;->mVersionName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 p2, 0x0

    .line 10
    const/4 v0, 0x1

    .line 11
    if-eqz p1, :cond_3

    .line 12
    .line 13
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasLHDC:Z

    .line 14
    .line 15
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasUAT:Z

    .line 16
    .line 17
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasLanShow:Z

    .line 18
    .line 19
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkClient:Z

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 28
    .line 29
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 30
    .line 31
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 32
    .line 33
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 34
    .line 35
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadSonyHiresContent(Landroid/content/Context;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 43
    .line 44
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadDingFangContent(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 49
    .line 50
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 51
    .line 52
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasBaiduYun:Z

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    sget-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 57
    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/4 p1, 0x0

    .line 63
    :goto_0
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 64
    .line 65
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoUpdate:Z

    .line 66
    .line 67
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHarmonyOs()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_2

    .line 72
    .line 73
    invoke-static {p0}, Lcom/auraudio/music/tools/HiByFunctionTool;->hasMagicWindow(Landroid/content/Context;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_2

    .line 78
    .line 79
    const/4 p1, 0x1

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    const/4 p1, 0x0

    .line 82
    :goto_2
    xor-int/lit8 v1, p1, 0x1

    .line 83
    .line 84
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->landScreenSwitch:Z

    .line 85
    .line 86
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTvOrCarDevice(Landroid/content/Context;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    sput-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->defaultLandScreen:Z

    .line 91
    .line 92
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime:Z

    .line 93
    .line 94
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportAutoRotation:Z

    .line 95
    .line 96
    goto/16 :goto_e

    .line 97
    .line 98
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    const/16 v1, 0x1f

    .line 103
    .line 104
    if-eqz p1, :cond_d

    .line 105
    .line 106
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkClient:Z

    .line 107
    .line 108
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasFloatOutput:Z

    .line 109
    .line 110
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasBaiduYun:Z

    .line 111
    .line 112
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiByMediaAction:Z

    .line 113
    .line 114
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoUpdate:Z

    .line 115
    .line 116
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportVersionChange:Z

    .line 117
    .line 118
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 119
    .line 120
    const-string v2, "M300"

    .line 121
    .line 122
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    xor-int/2addr p1, v0

    .line 127
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->nativeSupportMmq:Z

    .line 128
    .line 129
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 130
    .line 131
    if-ge p1, v1, :cond_7

    .line 132
    .line 133
    invoke-static {p0}, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoVersion(Landroid/content/Context;)Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-eqz p1, :cond_4

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsIntProduct()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_5

    .line 145
    .line 146
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 147
    .line 148
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 149
    .line 150
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 151
    .line 152
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 153
    .line 154
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_5
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadSonyHiresContent(Landroid/content/Context;)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 162
    .line 163
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadDingFangContent(Landroid/content/Context;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 168
    .line 169
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 170
    .line 171
    sget-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 172
    .line 173
    if-eqz v1, :cond_6

    .line 174
    .line 175
    if-eqz p1, :cond_6

    .line 176
    .line 177
    const/4 p1, 0x1

    .line 178
    goto :goto_3

    .line 179
    :cond_6
    const/4 p1, 0x0

    .line 180
    :goto_3
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_7
    :goto_4
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isChina()Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_9

    .line 188
    .line 189
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadSonyHiresContent(Landroid/content/Context;)Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 194
    .line 195
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadDingFangContent(Landroid/content/Context;)Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 200
    .line 201
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 202
    .line 203
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 204
    .line 205
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 206
    .line 207
    sget-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 208
    .line 209
    if-eqz v1, :cond_8

    .line 210
    .line 211
    if-eqz p1, :cond_8

    .line 212
    .line 213
    const/4 p1, 0x1

    .line 214
    goto :goto_5

    .line 215
    :cond_8
    const/4 p1, 0x0

    .line 216
    :goto_5
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_9
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 220
    .line 221
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 222
    .line 223
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 224
    .line 225
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 226
    .line 227
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 228
    .line 229
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 230
    .line 231
    :goto_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkDeviceIsModelR8()Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-nez p1, :cond_c

    .line 236
    .line 237
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkDeviceIsModelM500()Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    if-eqz p1, :cond_b

    .line 242
    .line 243
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupport4G()Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-nez p1, :cond_a

    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_a
    const/4 p1, 0x0

    .line 251
    goto :goto_8

    .line 252
    :cond_b
    :goto_7
    const/4 p1, 0x1

    .line 253
    :goto_8
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->disableMobileData:Z

    .line 254
    .line 255
    :cond_c
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportAutoRotation:Z

    .line 256
    .line 257
    goto/16 :goto_e

    .line 258
    .line 259
    :cond_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    if-eqz p1, :cond_f

    .line 264
    .line 265
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableAd:Z

    .line 266
    .line 267
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableDeviceStorage:Z

    .line 268
    .line 269
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->supportUpdate:Z

    .line 270
    .line 271
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkServer:Z

    .line 272
    .line 273
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 274
    .line 275
    .line 276
    move-result p1

    .line 277
    if-eqz p1, :cond_e

    .line 278
    .line 279
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 280
    .line 281
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 282
    .line 283
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 284
    .line 285
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 286
    .line 287
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 288
    .line 289
    goto :goto_9

    .line 290
    :cond_e
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 291
    .line 292
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 293
    .line 294
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 295
    .line 296
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 297
    .line 298
    :goto_9
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->landScreenSwitch:Z

    .line 299
    .line 300
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->defaultLandScreen:Z

    .line 301
    .line 302
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime:Z

    .line 303
    .line 304
    goto/16 :goto_e

    .line 305
    .line 306
    :cond_f
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 307
    .line 308
    .line 309
    move-result p1

    .line 310
    if-eqz p1, :cond_12

    .line 311
    .line 312
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableWifiTransfer:Z

    .line 313
    .line 314
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableAd:Z

    .line 315
    .line 316
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->disableDeviceStorage:Z

    .line 317
    .line 318
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->supportUpdate:Z

    .line 319
    .line 320
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkServer:Z

    .line 321
    .line 322
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 323
    .line 324
    .line 325
    move-result p1

    .line 326
    if-eqz p1, :cond_10

    .line 327
    .line 328
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 329
    .line 330
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 331
    .line 332
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 333
    .line 334
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 335
    .line 336
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 337
    .line 338
    goto :goto_b

    .line 339
    :cond_10
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 340
    .line 341
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadDingFangContent(Landroid/content/Context;)Z

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 346
    .line 347
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 348
    .line 349
    sget-boolean v1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 350
    .line 351
    if-eqz v1, :cond_11

    .line 352
    .line 353
    if-eqz p1, :cond_11

    .line 354
    .line 355
    const/4 p1, 0x1

    .line 356
    goto :goto_a

    .line 357
    :cond_11
    const/4 p1, 0x0

    .line 358
    :goto_a
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 359
    .line 360
    :goto_b
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->landScreenSwitch:Z

    .line 361
    .line 362
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->defaultLandScreen:Z

    .line 363
    .line 364
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime:Z

    .line 365
    .line 366
    goto :goto_e

    .line 367
    :cond_12
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsTvProduct(Landroid/content/Context;)Z

    .line 368
    .line 369
    .line 370
    move-result p1

    .line 371
    if-eqz p1, :cond_14

    .line 372
    .line 373
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 374
    .line 375
    .line 376
    move-result p1

    .line 377
    if-eqz p1, :cond_13

    .line 378
    .line 379
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 380
    .line 381
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 382
    .line 383
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 384
    .line 385
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 386
    .line 387
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 388
    .line 389
    goto :goto_c

    .line 390
    :cond_13
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 391
    .line 392
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadDingFangContent(Landroid/content/Context;)Z

    .line 393
    .line 394
    .line 395
    move-result p1

    .line 396
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 397
    .line 398
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 399
    .line 400
    :goto_c
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime:Z

    .line 401
    .line 402
    goto :goto_e

    .line 403
    :cond_14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 404
    .line 405
    .line 406
    move-result p1

    .line 407
    if-nez p1, :cond_16

    .line 408
    .line 409
    invoke-static {p0}, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoVersion(Landroid/content/Context;)Z

    .line 410
    .line 411
    .line 412
    move-result p1

    .line 413
    if-eqz p1, :cond_15

    .line 414
    .line 415
    goto :goto_d

    .line 416
    :cond_15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProHomeApp()Z

    .line 417
    .line 418
    .line 419
    move-result p1

    .line 420
    if-eqz p1, :cond_18

    .line 421
    .line 422
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->supportUpdate:Z

    .line 423
    .line 424
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->nativeSupportMmq:Z

    .line 425
    .line 426
    goto :goto_e

    .line 427
    :cond_16
    :goto_d
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiByMediaAction:Z

    .line 428
    .line 429
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableGuide:Z

    .line 430
    .line 431
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableWifiTransfer:Z

    .line 432
    .line 433
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasOneDrive:Z

    .line 434
    .line 435
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableUser:Z

    .line 436
    .line 437
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 438
    .line 439
    .line 440
    move-result p1

    .line 441
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->disableSkin:Z

    .line 442
    .line 443
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableMobileData:Z

    .line 444
    .line 445
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasFloatOutput:Z

    .line 446
    .line 447
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoUpdate:Z

    .line 448
    .line 449
    sput-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->nativeSupportMmq:Z

    .line 450
    .line 451
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 452
    .line 453
    if-lt p1, v1, :cond_17

    .line 454
    .line 455
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isChina()Z

    .line 456
    .line 457
    .line 458
    move-result p1

    .line 459
    xor-int/2addr p1, v0

    .line 460
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 461
    .line 462
    goto :goto_e

    .line 463
    :cond_17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsIntProduct()Z

    .line 464
    .line 465
    .line 466
    move-result p1

    .line 467
    sput-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 468
    .line 469
    :cond_18
    :goto_e
    sget-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->landScreenSwitch:Z

    .line 470
    .line 471
    if-nez p1, :cond_19

    .line 472
    .line 473
    sget-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->hasFloatOutput:Z

    .line 474
    .line 475
    if-nez p1, :cond_19

    .line 476
    .line 477
    sget-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->disableAd:Z

    .line 478
    .line 479
    if-nez p1, :cond_19

    .line 480
    .line 481
    sget-boolean p1, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime:Z

    .line 482
    .line 483
    if-eqz p1, :cond_1a

    .line 484
    .line 485
    :cond_19
    const/4 p2, 0x1

    .line 486
    :cond_1a
    sput-boolean p2, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTestingHouseFunction:Z

    .line 487
    .line 488
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/DebugConfig;->setDebugMode(Landroid/content/Context;)V

    .line 489
    .line 490
    .line 491
    return-void
.end method

.method public static isAutoUpdate()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoUpdate:Z

    .line 2
    .line 3
    return v0
.end method

.method private static isAutoVersion(Landroid/content/Context;)Z
    .locals 3

    .line 1
    const-string v0, "ro.vendor.bilingual"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/Util;->getSystemProperties(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v1, "update_market"

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {p0, v1, v2}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq p0, v1, :cond_0

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const-string p0, "true"

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 v2, 0x1

    .line 32
    :cond_1
    return v2
.end method

.method private static isChina()Z
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "CN"

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public static isDefaultLandScreen()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->defaultLandScreen:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableAd()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableAd:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableDeviceStorage()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableDeviceStorage:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableGuide()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableGuide:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableHiByLinkSetting()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableHiByLinkSetting:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableMobileData()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableMobileData:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableSkin()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableSkin:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableUser()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableUser:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDisableWifiTransfer()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->disableWifiTransfer:Z

    .line 2
    .line 3
    return v0
.end method

.method private static isHadSensors(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const-string v0, "sensor"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/hardware/SensorManager;

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    invoke-virtual {p0, v0}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/hardware/Sensor;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/hardware/Sensor;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "Orientation"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_1
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method private static isHarmonyOs()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "com.huawei.system.BuildEx"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "getOsBrand"

    .line 9
    .line 10
    new-array v3, v0, [Ljava/lang/Class;

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    new-array v3, v0, [Ljava/lang/Object;

    .line 17
    .line 18
    invoke-virtual {v2, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "Harmony"

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    :catchall_0
    return v0
.end method

.method public static isHasAliyunpan()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasAliyunpan:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasBaiduYun()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasBaiduYun:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasChangeMusic()Z
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChangeMusic:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/music/tools/HiByFunctionTool;->interceptor:Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;->allowHasChangeMusic()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :cond_0
    return v0
.end method

.method public static isHasChinaPay()Z
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasChinaPay:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/music/tools/HiByFunctionTool;->interceptor:Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;->allowChinaPay()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :cond_0
    return v0
.end method

.method public static isHasCloud189()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasCloud189:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasDriverMode()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasDriverMode:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasEmby()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasEmby:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasFloatOutput()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasFloatOutput:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasGooglePay()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasGooglePay:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasHiByMediaAction()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiByMediaAction:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasHiBylinkClient()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkClient:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasHiBylinkServer()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiBylinkServer:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasHiFiMusic()Z
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasHiFiMusic:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/music/tools/HiByFunctionTool;->interceptor:Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;->allowHifiMusic()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :cond_0
    return v0
.end method

.method public static isHasJellyfin()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasJellyfin:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasLHDC()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasLHDC:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasLanShow()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasLanShow:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasOneDrive()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasOneDrive:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasOnline()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasTidalMusic()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasQobuzMusic()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 29
    :goto_1
    return v0
.end method

.method public static isHasQobuzMusic()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasQobuzMusic:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasSonyHires()Z
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSonyHires:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/music/tools/HiByFunctionTool;->interceptor:Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;->allowSonyHiRes()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :cond_0
    return v0
.end method

.method public static isHasSubsonic()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasSubsonic:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasTestingHouseFunction()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTestingHouseFunction:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasTidalMusic()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasTidalMusic:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasUAT()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasUAT:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHasWebDav()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->hasWebDav:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isHuaWei()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->getPhoneBrand()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HUAWEI"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    const-string v1, "OCE"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    const-string v1, "huawei"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    const-string v1, "honor"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 41
    :goto_1
    return v0
.end method

.method public static isInternational()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isIsHadSonyMall()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isHadSonyMall:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isIsSupportAutoRotation()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportAutoRotation:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isLandScreenSwitch()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->landScreenSwitch:Z

    .line 2
    .line 3
    return v0
.end method

.method private static isPad(Landroid/content/Context;)Z
    .locals 7

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {p0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Landroid/util/DisplayMetrics;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 19
    .line 20
    .line 21
    iget p0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 22
    .line 23
    int-to-float p0, p0

    .line 24
    iget v1, v0, Landroid/util/DisplayMetrics;->xdpi:F

    .line 25
    .line 26
    div-float/2addr p0, v1

    .line 27
    float-to-double v1, p0

    .line 28
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 29
    .line 30
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    iget p0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 35
    .line 36
    int-to-float p0, p0

    .line 37
    iget v0, v0, Landroid/util/DisplayMetrics;->ydpi:F

    .line 38
    .line 39
    div-float/2addr p0, v0

    .line 40
    float-to-double v5, p0

    .line 41
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    add-double/2addr v1, v3

    .line 46
    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    const-wide/high16 v2, 0x4020000000000000L    # 8.0

    .line 51
    .line 52
    cmpl-double p0, v0, v2

    .line 53
    .line 54
    if-ltz p0, :cond_0

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    return p0

    .line 58
    :cond_0
    const/4 p0, 0x0

    .line 59
    return p0
.end method

.method public static isPlayAllTime()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isSupportMmq()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->nativeSupportMmq:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isSupportUpdate()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->supportUpdate:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isSupportVersionChange()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportVersionChange:Z

    .line 2
    .line 3
    return v0
.end method

.method public static setInterceptor(Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/tools/HiByFunctionTool;->interceptor:Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;

    .line 2
    .line 3
    return-void
.end method

.method public static versionCode()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v1, Lcom/auraudio/music/tools/HiByFunctionTool;->mVersionCode:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public static versionName()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/HiByFunctionTool;->mVersionName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
