.class public Lcom/auraudio/music/Presenter/LoginActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/D;
.implements Lcom/tencent/mm/opensdk/diffdev/OAuthListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/LoginActivityPresenter$LoginCallback;,
        Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;
    }
.end annotation


# static fields
.field public static final APP_AUTHORITIES:Ljava/lang/String; = "com.tencent.sample.fileprovider"

.field private static final RESULT:Ljava/lang/String; = "Result"

.field private static final SAVETIME:Ljava/lang/String; = "savetime"

.field private static final WEIXIN_SDK_TICKET:Ljava/lang/String; = "weixin_sdk_ticket"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private IsGetQrCode:Z

.field private facebookId:Ljava/lang/String;

.field private isGoogleLogin:Z

.field loginListener:Lcom/tencent/tauth/IUiListener;

.field mActivity:Landroid/app/Activity;

.field private mIntent:Landroid/content/Intent;

.field mIsShowPassword:Z

.field private mTencent:Lcom/tencent/tauth/Tencent;

.field mView:Lt5/D$a;

.field private mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

.field private qqId:Ljava/lang/String;

.field private wechatId:Ljava/lang/String;

.field private weiboId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mIsShowPassword:Z

    .line 6
    .line 7
    const-string v1, "com.tencent.mobileqq"

    .line 8
    .line 9
    iput-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->qqId:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "com.tencent.mm"

    .line 12
    .line 13
    iput-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->wechatId:Ljava/lang/String;

    .line 14
    .line 15
    const-string v1, "com.sina.weibo"

    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->weiboId:Ljava/lang/String;

    .line 18
    .line 19
    const-string v1, "com.facebook.katana"

    .line 20
    .line 21
    iput-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->facebookId:Ljava/lang/String;

    .line 22
    .line 23
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->isGoogleLogin:Z

    .line 24
    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->IsGetQrCode:Z

    .line 26
    .line 27
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$12;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$12;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->loginListener:Lcom/tencent/tauth/IUiListener;

    .line 33
    .line 34
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->gotoLoginCompleteActivity(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->closeDown()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->saveResultTargetTime(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->dealwithResult(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->initOpenidAndToken(Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->getQQUserinfo(Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private closeDown()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/D$a;->c1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private dealwithResult(Ljava/lang/String;)V
    .locals 11

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p1, "ticket"

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "-"

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/16 v3, 0x10

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v1, "appid=wx6710a239fadd104a&noncestr="

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v1, "&sdk_ticket="

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string p1, "&timestamp="

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/user/encryption/EncryptionUtil;->sha1(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    invoke-static {}, Lcom/tencent/mm/opensdk/diffdev/DiffDevOAuthFactory;->getDiffDevOAuth()Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    const-string v5, "wx6710a239fadd104a"

    .line 96
    .line 97
    const-string v6, "snsapi_userinfo"

    .line 98
    .line 99
    move-object v10, p0

    .line 100
    invoke-interface/range {v4 .. v10}, Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;->auth(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/opensdk/diffdev/OAuthListener;)Z

    .line 101
    .line 102
    .line 103
    const/4 p1, 0x1

    .line 104
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->IsGetQrCode:Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :catch_0
    move-exception p1

    .line 108
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    :goto_0
    return-void
.end method

.method private getCallback()Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private getQQUserinfo(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mTencent:Lcom/tencent/tauth/Tencent;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/tencent/tauth/Tencent;->isSessionValid()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lorg/json/JSONObject;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/tencent/connect/UserInfo;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mTencent:Lcom/tencent/tauth/Tencent;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/tencent/tauth/Tencent;->getQQToken()Lcom/tencent/connect/auth/QQToken;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-direct {p1, v1, v2}, Lcom/tencent/connect/UserInfo;-><init>(Landroid/content/Context;Lcom/tencent/connect/auth/QQToken;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/tencent/connect/UserInfo;->getUserInfo(Lcom/tencent/tauth/IUiListener;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method private getSaveResult()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    const-string v3, "weixin_sdk_ticket"

    .line 10
    .line 11
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "savetime"

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    const-string v0, "Result"

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "expires_in"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 45
    .line 46
    .line 47
    move-result-wide v6

    .line 48
    sub-long/2addr v6, v2

    .line 49
    const-wide/16 v1, 0x3e8

    .line 50
    .line 51
    div-long/2addr v6, v1

    .line 52
    cmp-long v1, v6, v4

    .line 53
    .line 54
    if-gez v1, :cond_0

    .line 55
    .line 56
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    return-object v0

    .line 61
    :catch_0
    move-exception v0

    .line 62
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    const/4 v0, 0x0

    .line 66
    return-object v0
.end method

.method private getWeiXinUserInfomation(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/RetrofitHelper;->getWeiXinUS()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/smartplayer/user/HibyUserService;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/user/HibyUserService;

    .line 12
    .line 13
    const-string v1, "ac87fcff5b5b7616005443b512c2162e"

    .line 14
    .line 15
    const-string v2, "authorization_code"

    .line 16
    .line 17
    const-string v3, "wx6710a239fadd104a"

    .line 18
    .line 19
    invoke-interface {v0, v3, v1, p1, v2}, Lcom/auraudio/music/smartplayer/user/HibyUserService;->getWeiXinAccessToken(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p1, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, Lcom/auraudio/music/Presenter/LoginActivityPresenter$10;

    .line 32
    .line 33
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$10;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/smartplayer/user/HibyUserService;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$9;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$8;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private gotoLoginCompleteActivity(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 2

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->isGoogleLogin:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->isSonyForward()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    instance-of p1, p1, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    new-instance p1, Landroid/content/Intent;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 23
    .line 24
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    const-class v1, Lcom/auraudio/music/Activity/Activity3/UserFunctionActivity;

    .line 38
    .line 39
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method private initOpenidAndToken(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "access_token"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "expires_in"

    .line 8
    .line 9
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "openid"

    .line 14
    .line 15
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mTencent:Lcom/tencent/tauth/Tencent;

    .line 38
    .line 39
    invoke-virtual {v2, v0, v1}, Lcom/tencent/tauth/Tencent;->setAccessToken(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mTencent:Lcom/tencent/tauth/Tencent;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Lcom/tencent/tauth/Tencent;->setOpenId(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    :catch_0
    :cond_0
    return-void
.end method

.method private isSonyForward()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mIntent:Landroid/content/Intent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const-string v2, "sonyHires"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    :cond_0
    return v1
.end method

.method private saveResultTargetTime(Ljava/lang/String;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "Result"

    .line 12
    .line 13
    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 14
    .line 15
    .line 16
    const-string v0, "savetime"

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {p1, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "weixin_sdk_ticket"

    .line 30
    .line 31
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v2, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception p1

    .line 42
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method private startWebsiteSelf(I)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/UserArguementActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "position"

    .line 16
    .line 17
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private startWeiXinQrCodeGet()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->getSaveResult()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->dealwithResult(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/RetrofitHelper;->getWeiXinRet()Lretrofit2/Retrofit;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-class v1, Lcom/auraudio/music/smartplayer/user/HibyUserService;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/user/HibyUserService;

    .line 26
    .line 27
    const-string v1, "wx6710a239fadd104a"

    .line 28
    .line 29
    const-string v2, "ac87fcff5b5b7616005443b512c2162e"

    .line 30
    .line 31
    const-string v3, "client_credential"

    .line 32
    .line 33
    invoke-interface {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/user/HibyUserService;->getWeiXinToken(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    new-instance v2, Lcom/auraudio/music/Presenter/LoginActivityPresenter$7;

    .line 46
    .line 47
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/smartplayer/user/HibyUserService;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;

    .line 63
    .line 64
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method

.method private stest()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "ddddd"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "value"

    .line 9
    .line 10
    const-string v2, "low"

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public onAuthFinish(Lcom/tencent/mm/opensdk/diffdev/OAuthErrCode;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/D$a;->u1()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/D$a;->i1()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/tencent/mm/opensdk/diffdev/OAuthErrCode;->WechatAuth_Err_OK:Lcom/tencent/mm/opensdk/diffdev/OAuthErrCode;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->getWeiXinUserInfomation(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object p2, Lcom/tencent/mm/opensdk/diffdev/OAuthErrCode;->WechatAuth_Err_Cancel:Lcom/tencent/mm/opensdk/diffdev/OAuthErrCode;

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 24
    .line 25
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onCancel()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 30
    .line 31
    const/4 p2, -0x1

    .line 32
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onError(I)V

    .line 33
    .line 34
    .line 35
    :goto_0
    const/4 p1, 0x0

    .line 36
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->IsGetQrCode:Z

    .line 37
    .line 38
    return-void
.end method

.method public onAuthGotQrcode(Ljava/lang/String;[B)V
    .locals 2

    .line 1
    array-length p1, p2

    .line 2
    const/4 v0, 0x0

    .line 3
    invoke-static {p2, v0, p1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const v1, 0x7f1307b3

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p2, p1, v0}, Lt5/D$a;->n0(Landroid/graphics/Bitmap;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onClickFacebookLogin(Z)V
    .locals 3

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const v0, 0x7f130371

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v0, 0x7f130376

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->facebookId:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HibyPayTool;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_3

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 55
    .line 56
    const v0, 0x7f130378

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 68
    .line 69
    invoke-interface {p1}, Lt5/D$a;->u1()V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 73
    .line 74
    invoke-interface {p1}, Lt5/D$a;->t()Landroid/app/Activity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$LoginCallback;

    .line 79
    .line 80
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$LoginCallback;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->getCallback()Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-static {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->facebookLogin(Landroid/app/Activity;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public onClickForgetPassword()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/RetrievePasswordActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onClickLoginButton(Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const v0, 0x7f130371

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v0, 0x7f130376

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 45
    .line 46
    invoke-interface {p1}, Lt5/D$a;->T0()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 63
    .line 64
    const v0, 0x7f130257

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 76
    .line 77
    const v0, 0x7f13003d

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    return-void

    .line 88
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 89
    .line 90
    invoke-interface {p1}, Lt5/D$a;->getPassword()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_5

    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 101
    .line 102
    const v0, 0x7f130558

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 114
    .line 115
    invoke-interface {p1}, Lt5/D$a;->u1()V

    .line 116
    .line 117
    .line 118
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 123
    .line 124
    invoke-interface {v0}, Lt5/D$a;->T0()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 129
    .line 130
    invoke-interface {v1}, Lt5/D$a;->getPassword()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->securityLogin(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;

    .line 139
    .line 140
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public onClickPasswordShowSwitch()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mIsShowPassword:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mIsShowPassword:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lt5/D$a;->C0(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onClickQQLogin(Z)V
    .locals 3

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const v0, 0x7f130371

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v0, 0x7f130376

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void

    .line 35
    :cond_1
    invoke-static {p1}, Lcom/tencent/tauth/Tencent;->setIsPermissionGranted(Z)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_2

    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 48
    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    new-instance p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter$2;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 57
    .line 58
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->qqId:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HibyPayTool;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 69
    .line 70
    invoke-interface {p1}, Lt5/D$a;->u1()V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 75
    .line 76
    const-string v0, "com.tencent.sample.fileprovider"

    .line 77
    .line 78
    const-string v1, "1103565891"

    .line 79
    .line 80
    invoke-static {v1, p1, v0}, Lcom/tencent/tauth/Tencent;->createInstance(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Lcom/tencent/tauth/Tencent;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mTencent:Lcom/tencent/tauth/Tencent;

    .line 85
    .line 86
    if-nez p1, :cond_5

    .line 87
    .line 88
    const-class p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const-string v0, "mTencent is null"

    .line 95
    .line 96
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 100
    .line 101
    const-string v0, "SDK err"

    .line 102
    .line 103
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_5
    new-instance p1, Ljava/util/HashMap;

    .line 108
    .line 109
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 113
    .line 114
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const-string v1, "KEY_FORCE_QR_LOGIN"

    .line 119
    .line 120
    const/4 v2, 0x1

    .line 121
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 125
    .line 126
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    sget-object v0, Lcom/tencent/connect/common/Constants;->KEY_RESTORE_LANDSCAPE:Ljava/lang/String;

    .line 133
    .line 134
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    :cond_6
    sget-object v0, Lcom/tencent/connect/common/Constants;->KEY_SCOPE:Ljava/lang/String;

    .line 140
    .line 141
    const-string v1, "all"

    .line 142
    .line 143
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    sget-object v0, Lcom/tencent/connect/common/Constants;->KEY_QRCODE:Ljava/lang/String;

    .line 147
    .line 148
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 149
    .line 150
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    sget-object v0, Lcom/tencent/connect/common/Constants;->KEY_ENABLE_SHOW_DOWNLOAD_URL:Ljava/lang/String;

    .line 154
    .line 155
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mTencent:Lcom/tencent/tauth/Tencent;

    .line 161
    .line 162
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 163
    .line 164
    iget-object v2, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->loginListener:Lcom/tencent/tauth/IUiListener;

    .line 165
    .line 166
    invoke-virtual {v0, v1, v2, p1}, Lcom/tencent/tauth/Tencent;->login(Landroid/app/Activity;Lcom/tencent/tauth/IUiListener;Ljava/util/Map;)I

    .line 167
    .line 168
    .line 169
    :goto_1
    return-void
.end method

.method public onClickRegisterByEmail()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/content/Intent;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const-class v2, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    const-class v2, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 27
    .line 28
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method public onClickSinaLogin(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const v0, 0x7f130371

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v0, 0x7f130376

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 45
    .line 46
    invoke-interface {p1}, Lt5/D$a;->u1()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onClickUserArgumentPrivacy(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->startWebsiteSelf(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickWXLogin(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    const v0, 0x7f130371

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v0, 0x7f130376

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 45
    .line 46
    if-nez p1, :cond_3

    .line 47
    .line 48
    new-instance p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;

    .line 49
    .line 50
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mWeiXinthirdPartyLoginCallback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 54
    .line 55
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->wechatId:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/HibyPayTool;->isAppInstalled(Landroid/content/Context;Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 66
    .line 67
    invoke-interface {p1}, Lt5/D$a;->u1()V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->startWeiXinQrCodeGet()V

    .line 72
    .line 73
    .line 74
    :goto_1
    return-void
.end method

.method public onQrcodeScanned()V
    .locals 0

    return-void
.end method

.method public setGoogleLogin(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->isGoogleLogin:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIntent(Landroid/content/Intent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mIntent:Landroid/content/Intent;

    .line 2
    .line 3
    return-void
.end method

.method public setView(Lt5/D$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->updateDatas()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mIsShowPassword:Z

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lt5/D$a;->C0(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public weiXinQRcodedismiss()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->IsGetQrCode:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/tencent/mm/opensdk/diffdev/DiffDevOAuthFactory;->getDiffDevOAuth()Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;->stopAuth()Z

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/tencent/mm/opensdk/diffdev/DiffDevOAuthFactory;->getDiffDevOAuth()Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/tencent/mm/opensdk/diffdev/IDiffDevOAuth;->detach()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
