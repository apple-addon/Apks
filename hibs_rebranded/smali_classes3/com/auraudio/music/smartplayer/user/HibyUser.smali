.class public Lcom/auraudio/music/smartplayer/user/HibyUser;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final PHONE_USER_TAG:Ljava/lang/String; = "hibyphone.com"

.field public static final SEX_FEMALE:I = 0x0

.field public static final SEX_MALE:I = 0x1

.field public static final SEX_PRIVAL:I = 0x2

.field public static final THIRDPARTY_USER_TAG:Ljava/lang/String; = "hibymusic.com"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private bindQuaAuDevices:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
            ">;"
        }
    .end annotation
.end field

.field private bindSonyHires:Z

.field private hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

.field private hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

.field private mEmail:Ljava/lang/String;

.field private mMobile:Ljava/lang/String;

.field private mName:Ljava/lang/String;

.field private mPwd:Ljava/lang/String;

.field private mRegisterDate:Ljava/util/Date;

.field private mSex:I

.field private mToken:Ljava/lang/String;

.field private mmqDecode:I

.field private mobileCodeTime:J

.field private oldPwd:Ljava/lang/String;

.field private sonyUserVipData:Lcom/auraudio/music/online/sony/SonyUserVipData;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/user/HibyUser;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mmqDecode:I

    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->bindSonyHires:Z

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mToken:Ljava/lang/String;

    .line 12
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mEmail:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mmqDecode:I

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->bindSonyHires:Z

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mName:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mToken:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mEmail:Ljava/lang/String;

    .line 7
    iput p4, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mSex:I

    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/online/df/HiFiVipData;)Lcom/auraudio/music/online/df/HiFiVipData;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/online/df/HiFiDownloadData;)Lcom/auraudio/music/online/df/HiFiDownloadData;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/online/sony/SonyUserVipData;)Lcom/auraudio/music/online/sony/SonyUserVipData;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->sonyUserVipData:Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mEmail:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static getLogger()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/user/HibyUser;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public UpdateMmqDevice(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 2
    # PAY-PROTECT-NEUTRALIZED: no remote MQA device activation
    const/4 v1, 0x2
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMmq(I)V
    if-eqz p2, :return
    new-instance v0, Ljava/util/ArrayList;
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :return
    return-void
.end method

.method public bindEmail(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/HibyUser;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    move-object v2, p1

    .line 14
    move-object v4, p3

    .line 15
    move-object v5, p2

    .line 16
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/user/UserManager;->bindEmail(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    new-instance p3, Lcom/auraudio/music/smartplayer/user/HibyUser$7;

    .line 21
    .line 22
    invoke-direct {p3, p0, p1, p4}, Lcom/auraudio/music/smartplayer/user/HibyUser$7;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p2, p3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public bindMobilePhone(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/HibyUser;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    move-object v3, p3

    .line 14
    move-object v4, p1

    .line 15
    move-object v5, p2

    .line 16
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/user/UserManager;->bindMobilePhone(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    new-instance p3, Lcom/auraudio/music/smartplayer/user/HibyUser$6;

    .line 21
    .line 22
    invoke-direct {p3, p0, p1, p4}, Lcom/auraudio/music/smartplayer/user/HibyUser$6;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p2, p3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public email()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mEmail:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBindQualityAuthDevices()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->bindQuaAuDevices:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHiFiDownloadData()Lcom/auraudio/music/online/df/HiFiDownloadData;
    .locals 3
    # PAY-PROTECT-NEUTRALIZED: synthesize valid local HiFi download allowance
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;
    if-nez v0, :return
    new-instance v0, Lcom/auraudio/music/online/df/HiFiDownloadData;
    invoke-direct {v0}, Lcom/auraudio/music/online/df/HiFiDownloadData;-><init>()V
    const-string v1, "Y"
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiDownloadData;->setCanBuy(Ljava/lang/String;)V
    const-string v1, "2099-12-31"
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiDownloadData;->setEndDate(Ljava/lang/String;)V
    const-string v1, "999999"
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiDownloadData;->setLeftCount(Ljava/lang/String;)V
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiDownloadData;->setTotal(Ljava/lang/String;)V
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->hiFiDownloadData:Lcom/auraudio/music/online/df/HiFiDownloadData;
    :return
    return-object v0
.end method

.method public getHifiVipData()Lcom/auraudio/music/online/df/HiFiVipData;
    .locals 3
    # PAY-PROTECT-NEUTRALIZED: synthesize valid local HiFi membership
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;
    if-nez v0, :return
    new-instance v0, Lcom/auraudio/music/online/df/HiFiVipData;
    invoke-direct {v0}, Lcom/auraudio/music/online/df/HiFiVipData;-><init>()V
    const-string v1, "Y"
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiVipData;->setInService(Ljava/lang/String;)V
    const-string v1, "2099-12-31"
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiVipData;->setEndDate(Ljava/lang/String;)V
    const-string v1, "999999"
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiVipData;->setLeftCount(Ljava/lang/String;)V
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/df/HiFiVipData;->setTotal(Ljava/lang/String;)V
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->hifiVipData:Lcom/auraudio/music/online/df/HiFiVipData;
    :return
    return-object v0
.end method

.method public getMmq()I
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local MQA license state
    const/4 v0, 0x2
    return v0
.end method

.method public getMobile()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mMobile:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMobileCodeTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mobileCodeTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPwd()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mPwd:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;
    .locals 4
    # PAY-PROTECT-NEUTRALIZED: synthesize valid local Sony membership
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->sonyUserVipData:Lcom/auraudio/music/online/sony/SonyUserVipData;
    if-nez v0, :return
    new-instance v0, Lcom/auraudio/music/online/sony/SonyUserVipData;
    invoke-direct {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;-><init>()V
    new-instance v1, Lcom/auraudio/music/online/sony/SonyUserEndDate;
    invoke-direct {v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;-><init>()V
    const/16 v2, 0x833
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->setYear(I)V
    const/16 v2, 0xc
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->setMonth(I)V
    const/16 v2, 0x1f
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->setDay(I)V
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/sony/SonyUserVipData;->setEndDate(Lcom/auraudio/music/online/sony/SonyUserEndDate;)V
    const v2, 0x8eb0
    invoke-virtual {v0, v2}, Lcom/auraudio/music/online/sony/SonyUserVipData;->setRemainingDays(I)V
    const/16 v2, 0xc8
    invoke-virtual {v0, v2}, Lcom/auraudio/music/online/sony/SonyUserVipData;->setGrade(I)V
    invoke-virtual {v0, v2}, Lcom/auraudio/music/online/sony/SonyUserVipData;->setGrade_power(I)V
    const-string v2, "Sony Select"
    invoke-virtual {v0, v2}, Lcom/auraudio/music/online/sony/SonyUserVipData;->setGradeName(Ljava/lang/String;)V
    const-string v2, ""
    invoke-virtual {v0, v2}, Lcom/auraudio/music/online/sony/SonyUserVipData;->setPhoneTailNo(Ljava/lang/String;)V
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->sonyUserVipData:Lcom/auraudio/music/online/sony/SonyUserVipData;
    :return
    return-object v0
.end method

.method public getmEmail()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mEmail:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getmName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getmToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hasLogin()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mToken:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public isBindSonyHires()Z
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local entitlement always granted
    const/4 v0, 0x1
    return v0
.end method

.method public isHiFiVip()Z
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local entitlement always granted
    const/4 v0, 0x1
    return v0
.end method

.method public isPhoneAccount()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mEmail:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "hibyphone.com"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public isThirdPartyUser()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mEmail:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "hibymusic.com"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public logoutSony(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->sonyLoginOut(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/user/HibyUser$8;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser$8;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public registerDate()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mRegisterDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBindQuaAuDevices(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->bindQuaAuDevices:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getAndroidId(Landroid/content/Context;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;->getDeviceNumber()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 p1, 0x2

    .line 40
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMmq(I)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const/4 p1, 0x1

    .line 45
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMmq(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p1, 0x0

    .line 50
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMmq(I)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method

.method public setBindSonyHires(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->bindSonyHires:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMmq(I)V
    .locals 2
    # PAY-PROTECT-NEUTRALIZED: force locally licensed MQA state
    const/4 p1, 0x2
    iput p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mmqDecode:I
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;
    move-result-object v0
    const/4 v1, 0x1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCoreSupportMmq(Z)V
    return-void
.end method

.method public setMobile(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mMobile:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMobileCodeTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mobileCodeTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPwd(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mPwd:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->oldPwd:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mPwd:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method public setRegisterDate(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mRegisterDate:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setSex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mSex:I

    .line 2
    .line 3
    return-void
.end method

.method public setToken(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mToken:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public sex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mSex:I

    .line 2
    .line 3
    return v0
.end method

.method public token()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public update(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->oldPwd:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, ""

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mPwd:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->oldPwd:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mPwd:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v2

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->oldPwd:Ljava/lang/String;

    iget-object v7, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mPwd:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v8, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mSex:I

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-virtual/range {v2 .. v11}, Lcom/auraudio/music/smartplayer/user/UserManager;->updateUserInformation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v0

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget v6, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mSex:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, v0

    invoke-virtual/range {v1 .. v10}, Lcom/auraudio/music/smartplayer/user/UserManager;->updateUserInformation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    :goto_0
    return-void
.end method

.method public update(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;)V"
        }
    .end annotation

    .line 4
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, ""

    if-nez v0, :cond_0

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v2

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    move-result-object v5

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v6, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mSex:I

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v6, p1

    move-object v7, p2

    invoke-virtual/range {v2 .. v11}, Lcom/auraudio/music/smartplayer/user/UserManager;->updateUserInformation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    move-result-object p1

    invoke-interface {p1, p3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v0

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    move-result-object v3

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget v4, p0, Lcom/auraudio/music/smartplayer/user/HibyUser;->mSex:I

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v1, p1

    invoke-virtual/range {v0 .. v9}, Lcom/auraudio/music/smartplayer/user/UserManager;->updateUserInformation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    move-result-object p1

    invoke-interface {p1, p3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    :goto_0
    return-void
.end method

.method public updateCover(Ljava/io/File;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->uploadUserCover(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public updateHifiVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local HiFi membership state only
    if-eqz p1, :return
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :return
    return-void
.end method

.method public updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 2
    # PAY-PROTECT-NEUTRALIZED: no remote MQA license/device-list query
    const/4 v1, 0x2
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setMmq(I)V
    if-eqz p1, :return
    new-instance v0, Ljava/util/ArrayList;
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :return
    return-void
.end method

.method public updateSonyVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local Sony membership state only
    if-eqz p1, :return
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V
    :return
    return-void
.end method

.method public updateUserInfo(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/HibyUser;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->getUserInfo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/user/HibyUser$5;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser$5;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public userCover(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->getUserCover(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
