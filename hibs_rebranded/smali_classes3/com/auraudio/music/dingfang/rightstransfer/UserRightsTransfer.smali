.class public Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;,
        Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;
    }
.end annotation


# static fields
.field private static mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;


# instance fields
.field private DEBUG:Z

.field private mContext:Landroid/content/Context;

.field private mResponse:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;

.field private mURTInterface:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->DEBUG:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;-><init>(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mResponse:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mURTInterface:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public SendRightsTransfer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/ApIConfig;->getChannel()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    iget-object v5, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mResponse:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    move-object v1, p2

    .line 9
    move-object v2, p3

    .line 10
    move-object v3, p4

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->exchangeUserStage1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getSecurityCode(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/ApIConfig;->getChannel()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    iget-object v5, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mResponse:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    move-object v1, p2

    .line 9
    move-object v2, p3

    .line 10
    move-object v3, p4

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->exchangeUserStage2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setUserRightsTransferListener(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mURTInterface:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 2
    .line 3
    return-void
.end method

.method public toDoRightsTransfer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/ApIConfig;->getChannel()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    iget-object v5, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->mResponse:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    move-object v1, p2

    .line 9
    move-object v2, p3

    .line 10
    move-object v3, p4

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtilsV3;->exchangeUserStage3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
