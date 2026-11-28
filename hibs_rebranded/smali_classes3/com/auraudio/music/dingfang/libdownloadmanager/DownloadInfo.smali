.class public Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$Reader;
    }
.end annotation


# static fields
.field public static final EXTRA_IS_WIFI_REQUIRED:Ljava/lang/String; = "isWifiRequired"

.field public static final NETWORK_CANNOT_USE_ROAMING:I = 0x5

.field public static final NETWORK_NO_CONNECTION:I = 0x2

.field public static final NETWORK_OK:I = 0x1

.field public static final NETWORK_RECOMMENDED_UNUSABLE_DUE_TO_SIZE:I = 0x4

.field public static final NETWORK_TYPE_DISALLOWED_BY_REQUESTOR:I = 0x6

.field public static final NETWORK_UNUSABLE_DUE_TO_SIZE:I = 0x3


# instance fields
.field public mAllowRoaming:Z

.field public mAllowedNetworkTypes:I

.field public mBypassRecommendedSizeLimit:I

.field public mClass:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field public mControl:I

.field public mCookies:Ljava/lang/String;

.field public mCurrentBytes:J

.field public mDeleted:Z

.field public mDescription:Ljava/lang/String;

.field public mDestination:I

.field public mETag:Ljava/lang/String;

.field public mExtras:Ljava/lang/String;

.field public mFileName:Ljava/lang/String;

.field public mFuzz:I

.field public volatile mHasActiveThread:Z

.field public mHint:Ljava/lang/String;

.field public mId:J

.field public mIsPublicApi:Z

.field public mLastMod:J

.field public mMimeType:Ljava/lang/String;

.field public mNoIntegrity:Z

.field public mNumFailed:I

.field public mPackage:Ljava/lang/String;

.field public mReferer:Ljava/lang/String;

.field private mRequestHeaders:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public mRetryAfter:I

.field public mStatus:I

.field private mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

.field public mTitle:Ljava/lang/String;

.field public mTotalBytes:J

.field public mUri:Ljava/lang/String;

.field public mUserAgent:Ljava/lang/String;

.field public mVisibility:I


# direct methods
.method private constructor <init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mRequestHeaders:Ljava/util/List;

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mContext:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 6
    sget-object p1, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;->sRandom:Ljava/util/Random;

    const/16 p2, 0x3e9

    invoke-virtual {p1, p2}, Ljava/util/Random;->nextInt(I)I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mFuzz:I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;-><init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;)V

    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mRequestHeaders:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkIsNetworkTypeAllowed(I)I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mIsPublicApi:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->translateNetworkTypeToApiFlag(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mAllowedNetworkTypes:I

    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x6

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->checkSizeAllowedForNetwork(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method private checkSizeAllowedForNetwork(I)I
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    const/4 v4, 0x1

    .line 6
    cmp-long v5, v0, v2

    .line 7
    .line 8
    if-gtz v5, :cond_0

    .line 9
    .line 10
    return v4

    .line 11
    :cond_0
    if-ne p1, v4, :cond_1

    .line 12
    .line 13
    return v4

    .line 14
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 15
    .line 16
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->getMaxBytesOverMobile()Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    cmp-long p1, v0, v2

    .line 29
    .line 30
    if-lez p1, :cond_2

    .line 31
    .line 32
    const/4 p1, 0x3

    .line 33
    return p1

    .line 34
    :cond_2
    iget p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mBypassRecommendedSizeLimit:I

    .line 35
    .line 36
    if-nez p1, :cond_3

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 39
    .line 40
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->getRecommendedMaxBytesOverMobile()Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    cmp-long p1, v0, v2

    .line 53
    .line 54
    if-lez p1, :cond_3

    .line 55
    .line 56
    const/4 p1, 0x4

    .line 57
    return p1

    .line 58
    :cond_3
    return v4
.end method

.method private isReadyToStart(J)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHasActiveThread:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mControl:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v0, v2, :cond_1

    .line 11
    .line 12
    return v1

    .line 13
    :cond_1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 14
    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    const/16 v3, 0xbe

    .line 18
    .line 19
    if-eq v0, v3, :cond_4

    .line 20
    .line 21
    const/16 v3, 0xc0

    .line 22
    .line 23
    if-eq v0, v3, :cond_4

    .line 24
    .line 25
    packed-switch v0, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :pswitch_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->checkCanUseNetwork()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-ne p1, v2, :cond_2

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    :cond_2
    return v1

    .line 37
    :pswitch_1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->restartTime(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v3

    .line 41
    cmp-long v0, v3, p1

    .line 42
    .line 43
    if-gtz v0, :cond_3

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    :cond_3
    return v1

    .line 47
    :cond_4
    return v2

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0xc2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private isRoamingAllowed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mIsPublicApi:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mAllowRoaming:Z

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    return v0
.end method

.method private translateNetworkTypeToApiFlag(I)I
    .locals 1

    const/4 v0, 0x1

    if-eqz p1, :cond_1

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 p1, 0x2

    return p1

    :cond_1
    return v0
.end method


# virtual methods
.method public checkCanUseNetwork()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->getActiveNetworkType()Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->isRoamingAllowed()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->isNetworkRoaming()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    return v0

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->checkIsNetworkTypeAllowed(I)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    return v0
.end method

.method public getAllDownloadsUri()Landroid/net/Uri;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->ALL_DOWNLOADS_CONTENT_URI:Landroid/net/Uri;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getHeaders()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mRequestHeaders:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getLogMessageForNetworkError(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p1, v0, :cond_4

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p1, v0, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x6

    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    const-string p1, "unknown error with network connectivity"

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    const-string p1, "download was requested to not use the current network type"

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_1
    const-string p1, "download cannot use the current network connection because it is roaming"

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_2
    const-string p1, "download size exceeds recommended limit for mobile network"

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_3
    const-string p1, "download size exceeds limit for mobile network"

    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_4
    const-string p1, "no network connection available"

    .line 32
    .line 33
    return-object p1
.end method

.method public getMyDownloadsUri()Landroid/net/Uri;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->CONTENT_URI:Landroid/net/Uri;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public hasCompletionNotification()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->isStatusCompleted(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mVisibility:I

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne v0, v2, :cond_1

    .line 15
    .line 16
    return v2

    .line 17
    :cond_1
    return v1
.end method

.method public logVerboseInfo()V
    .locals 7

    .line 1
    const-string v0, "Service adding new entry"

    .line 2
    .line 3
    const-string v1, "DownloadManager"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "ID      : "

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, "URI     : "

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUri:Ljava/lang/String;

    .line 41
    .line 42
    const-string v3, "no"

    .line 43
    .line 44
    const-string v4, "yes"

    .line 45
    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    move-object v2, v4

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move-object v2, v3

    .line 51
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v2, "NO_INTEG: "

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-boolean v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNoIntegrity:Z

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v0, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v2, "HINT    : "

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHint:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    new-instance v0, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    const-string v2, "FILENAME: "

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mFileName:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v2, "MIMETYPE: "

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mMimeType:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    new-instance v0, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    .line 153
    .line 154
    const-string v2, "DESTINAT: "

    .line 155
    .line 156
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDestination:I

    .line 160
    .line 161
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    new-instance v0, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    const-string v2, "VISIBILI: "

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mVisibility:I

    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    new-instance v0, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    const-string v2, "CONTROL : "

    .line 199
    .line 200
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mControl:I

    .line 204
    .line 205
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    new-instance v0, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    const-string v2, "STATUS  : "

    .line 221
    .line 222
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 226
    .line 227
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    new-instance v0, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 240
    .line 241
    .line 242
    const-string v2, "FAILED_C: "

    .line 243
    .line 244
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNumFailed:I

    .line 248
    .line 249
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    new-instance v0, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 262
    .line 263
    .line 264
    const-string v2, "RETRY_AF: "

    .line 265
    .line 266
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    iget v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mRetryAfter:I

    .line 270
    .line 271
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    new-instance v0, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    const-string v2, "LAST_MOD: "

    .line 287
    .line 288
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    iget-wide v5, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mLastMod:J

    .line 292
    .line 293
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    new-instance v0, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 306
    .line 307
    .line 308
    const-string v2, "PACKAGE : "

    .line 309
    .line 310
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mPackage:Ljava/lang/String;

    .line 314
    .line 315
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    new-instance v0, Ljava/lang/StringBuilder;

    .line 326
    .line 327
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 328
    .line 329
    .line 330
    const-string v2, "CLASS   : "

    .line 331
    .line 332
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mClass:Ljava/lang/String;

    .line 336
    .line 337
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    new-instance v0, Ljava/lang/StringBuilder;

    .line 348
    .line 349
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 350
    .line 351
    .line 352
    const-string v2, "COOKIES : "

    .line 353
    .line 354
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mCookies:Ljava/lang/String;

    .line 358
    .line 359
    if-eqz v2, :cond_1

    .line 360
    .line 361
    move-object v2, v4

    .line 362
    goto :goto_1

    .line 363
    :cond_1
    move-object v2, v3

    .line 364
    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    new-instance v0, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 377
    .line 378
    .line 379
    const-string v2, "AGENT   : "

    .line 380
    .line 381
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mUserAgent:Ljava/lang/String;

    .line 385
    .line 386
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    new-instance v0, Ljava/lang/StringBuilder;

    .line 397
    .line 398
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 399
    .line 400
    .line 401
    const-string v2, "REFERER : "

    .line 402
    .line 403
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mReferer:Ljava/lang/String;

    .line 407
    .line 408
    if-eqz v2, :cond_2

    .line 409
    .line 410
    move-object v3, v4

    .line 411
    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    new-instance v0, Ljava/lang/StringBuilder;

    .line 422
    .line 423
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 424
    .line 425
    .line 426
    const-string v2, "TOTAL   : "

    .line 427
    .line 428
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mTotalBytes:J

    .line 432
    .line 433
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    new-instance v0, Ljava/lang/StringBuilder;

    .line 444
    .line 445
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 446
    .line 447
    .line 448
    const-string v2, "CURRENT : "

    .line 449
    .line 450
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mCurrentBytes:J

    .line 454
    .line 455
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    new-instance v0, Ljava/lang/StringBuilder;

    .line 466
    .line 467
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 468
    .line 469
    .line 470
    const-string v2, "ETAG    : "

    .line 471
    .line 472
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mETag:Ljava/lang/String;

    .line 476
    .line 477
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    new-instance v0, Ljava/lang/StringBuilder;

    .line 488
    .line 489
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 490
    .line 491
    .line 492
    const-string v2, "DELETED : "

    .line 493
    .line 494
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    iget-boolean v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mDeleted:Z

    .line 498
    .line 499
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    return-void
.end method

.method public nextAction(J)J
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/Downloads;->isStatusCompleted(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-wide/16 p1, -0x1

    .line 10
    .line 11
    return-wide p1

    .line 12
    :cond_0
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 13
    .line 14
    const/16 v1, 0xc2

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    return-wide v2

    .line 21
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->restartTime(J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    cmp-long v4, v0, p1

    .line 26
    .line 27
    if-gtz v4, :cond_2

    .line 28
    .line 29
    return-wide v2

    .line 30
    :cond_2
    sub-long/2addr v0, p1

    .line 31
    return-wide v0
.end method

.method public notifyPauseDueToSize(Z)V
    .locals 0

    return-void
.end method

.method public restartTime(J)J
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mNumFailed:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-wide p1

    .line 6
    :cond_0
    iget p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mRetryAfter:I

    .line 7
    .line 8
    if-lez p1, :cond_1

    .line 9
    .line 10
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mLastMod:J

    .line 11
    .line 12
    int-to-long p1, p1

    .line 13
    add-long/2addr v0, p1

    .line 14
    return-wide v0

    .line 15
    :cond_1
    iget-wide p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mLastMod:J

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mFuzz:I

    .line 18
    .line 19
    add-int/lit16 v1, v1, 0x3e8

    .line 20
    .line 21
    mul-int/lit8 v1, v1, 0x1e

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    sub-int/2addr v0, v2

    .line 25
    shl-int v0, v2, v0

    .line 26
    .line 27
    mul-int v1, v1, v0

    .line 28
    .line 29
    int-to-long v0, v1

    .line 30
    add-long/2addr p1, v0

    .line 31
    return-wide p1
.end method

.method public sendIntentIfRequested()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mPackage:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mIsPublicApi:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    new-instance v0, Landroid/content/Intent;

    .line 11
    .line 12
    const-string v1, "com.auraudio.music.action.DOWNLOAD_COMPLETE"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mPackage:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    const-string v1, "extra_download_id"

    .line 23
    .line 24
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mClass:Ljava/lang/String;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 36
    .line 37
    const-string v1, "android.intent.action.DOWNLOAD_COMPLETED"

    .line 38
    .line 39
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mPackage:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mClass:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mExtras:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    const-string v2, "notificationextras"

    .line 54
    .line 55
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getMyDownloadsUri()Landroid/net/Uri;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mContext:Landroid/content/Context;

    .line 66
    .line 67
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public startIfReady(J)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->isReadyToStart(J)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-boolean p1, Lcom/auraudio/music/dingfang/libdownloadmanager/Constants;->LOGV:Z

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    new-instance p1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string p2, "Service spawning thread to handle download "

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mId:J

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p2, ",threadId:"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Ljava/lang/Thread;->getId()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string p2, "DownloadManager"

    .line 48
    .line 49
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHasActiveThread:Z

    .line 53
    .line 54
    if-nez p1, :cond_3

    .line 55
    .line 56
    iget p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 57
    .line 58
    const/16 p2, 0xc0

    .line 59
    .line 60
    if-eq p1, p2, :cond_2

    .line 61
    .line 62
    iput p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 63
    .line 64
    new-instance p1, Landroid/content/ContentValues;

    .line 65
    .line 66
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 67
    .line 68
    .line 69
    iget p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mStatus:I

    .line 70
    .line 71
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    const-string v0, "status"

    .line 76
    .line 77
    invoke-virtual {p1, v0, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 78
    .line 79
    .line 80
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mContext:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {p2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->getAllDownloadsUri()Landroid/net/Uri;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-virtual {p2, v0, p1, v1, v1}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_2
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;

    .line 96
    .line 97
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mContext:Landroid/content/Context;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 100
    .line 101
    invoke-direct {p1, p2, v0, p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;-><init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;)V

    .line 102
    .line 103
    .line 104
    const/4 p2, 0x1

    .line 105
    iput-boolean p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mHasActiveThread:Z

    .line 106
    .line 107
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadInfo;->mSystemFacade:Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;

    .line 108
    .line 109
    invoke-interface {p2, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/SystemFacade;->startThread(Ljava/lang/Thread;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 114
    .line 115
    const-string p2, "Multiple threads on same download"

    .line 116
    .line 117
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p1
.end method
