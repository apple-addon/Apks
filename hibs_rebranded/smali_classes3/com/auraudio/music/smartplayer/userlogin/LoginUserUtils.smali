.class public Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;,
        Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;,
        Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ErrListener;,
        Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;,
        Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;,
        Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ThirdPartyLoginCallback;
    }
.end annotation


# static fields
.field public static final COMMAND_POTS_COVER:Ljava/lang/String; = "postcover"

.field public static final RESPONSE_EXCEPTION:I = -0x1

.field private static callbackmanager:Lcom/facebook/CallbackManager;

.field public static emails:[Ljava/lang/String;

.field private static intent:Landroid/content/Intent;

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

.field private static mMetaThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;


# instance fields
.field listener:LG2/o$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v6, "http://www.139.com"

    .line 10
    .line 11
    const-string v7, "http://mail.google.com"

    .line 12
    .line 13
    const-string v1, "http://mail.163.com"

    .line 14
    .line 15
    const-string v2, "http://www.126.com"

    .line 16
    .line 17
    const-string v3, "http://mail.sina.com.cn"

    .line 18
    .line 19
    const-string v4, "http://mail.qq.com"

    .line 20
    .line 21
    const-string v5, "http://mail.sina.cn"

    .line 22
    .line 23
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->emails:[Ljava/lang/String;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$13;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$13;-><init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->listener:LG2/o$b;

    .line 10
    .line 11
    return-void
.end method

.method public static Logout(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public static UploadImage(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mMetaThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mMetaThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 11
    .line 12
    :cond_0
    new-instance p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;

    .line 13
    .line 14
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mMetaThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 18
    .line 19
    const-string p2, "postcover"

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->hasCommand(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mMetaThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->cancel(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mMetaThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static synthetic access$000(Lcom/facebook/AccessToken;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->handleFackbookLogin(Lcom/facebook/AccessToken;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static cancel(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getRequestQueue()LG2/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, LG2/n;->c(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static checkActivate(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: account activation treated as complete
    if-eqz p2, :return
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;->ctrlsuccess()V
    :return
    return-void
.end method

.method public static checkEmail(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$1;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$2;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$2;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, v0, p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->checkEmail(Landroid/content/Context;Ljava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static createUserBaseInfoFromJson(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/gson/GsonBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$18;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$18;-><init>()V

    .line 9
    .line 10
    .line 11
    const-class v2, Ljava/util/Date;

    .line 12
    .line 13
    invoke-virtual {v0, v2, v1}, Lcom/google/gson/GsonBuilder;->registerTypeAdapter(Ljava/lang/reflect/Type;Ljava/lang/Object;)Lcom/google/gson/GsonBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->logger:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    new-instance v2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "createUserBaseInfoFromJson = "

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-class v1, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 52
    .line 53
    invoke-virtual {v0, p0, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception p0

    .line 61
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    :goto_0
    return-object p0
.end method

.method public static downLoadImagge(Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->downLoadImage(Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static downLoadImagge(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/io/File;)V
    .locals 0

    .line 2
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->downLoadImage(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/io/File;)V

    return-void
.end method

.method public static errorInfo(ILandroid/content/Context;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_0

    .line 10
    :pswitch_0
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_success:I

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    goto :goto_0

    .line 17
    :pswitch_1
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_incalid_param:I

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    goto :goto_0

    .line 24
    :pswitch_2
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_pwd_incorrect:I

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    goto :goto_0

    .line 31
    :pswitch_3
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_user_not_exist:I

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    goto :goto_0

    .line 38
    :pswitch_4
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_user_not_acticate:I

    .line 39
    .line 40
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    goto :goto_0

    .line 45
    :pswitch_5
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_bad_token:I

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    goto :goto_0

    .line 52
    :pswitch_6
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_calidate_code_not_correct:I

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    goto :goto_0

    .line 59
    :pswitch_7
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_user_already_activate:I

    .line 60
    .line 61
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    goto :goto_0

    .line 66
    :pswitch_8
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_iiegal_request:I

    .line 67
    .line 68
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    goto :goto_0

    .line 73
    :pswitch_9
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_server_error:I

    .line 74
    .line 75
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    goto :goto_0

    .line 80
    :pswitch_a
    sget p0, Lcom/auraudio/music/smartplayer/R$string;->err_user_already_exist:I

    .line 81
    .line 82
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    :goto_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 87
    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v1, "errorInfo:  "

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    return-object p0

    .line 109
    :pswitch_data_0
    .packed-switch -0xa
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static facebookLogin(Landroid/app/Activity;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->callbackmanager:Lcom/facebook/CallbackManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/facebook/CallbackManager$Factory;->create()Lcom/facebook/CallbackManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->callbackmanager:Lcom/facebook/CallbackManager;

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 21
    .line 22
    invoke-static {}, Lcom/facebook/login/LoginManager;->getInstance()Lcom/facebook/login/LoginManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->callbackmanager:Lcom/facebook/CallbackManager;

    .line 27
    .line 28
    sget-object v2, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/facebook/login/LoginManager;->registerCallback(Lcom/facebook/CallbackManager;Lcom/facebook/FacebookCallback;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-direct {v0, v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;-><init>(Landroid/content/Context;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 41
    .line 42
    .line 43
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ErrListener;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-direct {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ErrListener;-><init>(Landroid/content/Context;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->setListener(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 55
    .line 56
    .line 57
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->setLoginListener(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->setErrorListener(LG2/o$a;)V

    .line 65
    .line 66
    .line 67
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->mFbCb:Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;

    .line 68
    .line 69
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$FbCallback;->setThirdPartyLoginCallback(Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lcom/facebook/login/LoginManager;->getInstance()Lcom/facebook/login/LoginManager;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string p2, "public_profile"

    .line 77
    .line 78
    filled-new-array {p2}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p1, p0, p2}, Lcom/facebook/login/LoginManager;->logInWithReadPermissions(Landroid/app/Activity;Ljava/util/Collection;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public static forgetPWD(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$7;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$7;-><init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$8;

    .line 7
    .line 8
    invoke-direct {v1, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$8;-><init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->forgetPWD(Landroid/content/Context;Ljava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static getEmailUri(Ljava/lang/String;)Landroid/net/Uri;
    .locals 7

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->emails:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v4, v2

    .line 7
    :goto_0
    if-ge v3, v1, :cond_3

    .line 8
    .line 9
    aget-object v5, v0, v3

    .line 10
    .line 11
    const-string v6, "http://mail."

    .line 12
    .line 13
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    const/16 v4, 0xc

    .line 20
    .line 21
    invoke-virtual {v5, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const-string v6, "http://www."

    .line 27
    .line 28
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_1

    .line 33
    .line 34
    const/16 v4, 0xb

    .line 35
    .line 36
    invoke-virtual {v5, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    :cond_1
    :goto_1
    invoke-virtual {p0, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    move-object v2, v5

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    :goto_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-eqz p0, :cond_4

    .line 56
    .line 57
    const-string p0, "http://www.hiby.cd"

    .line 58
    .line 59
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v0, "/"

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    :goto_3
    return-object p0
.end method

.method public static getUserInfo(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 7

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->setToken(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->setEmail(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v5, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;

    .line 16
    .line 17
    invoke-direct {v5, p0, p4, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$3;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;Z)V

    .line 18
    .line 19
    .line 20
    new-instance v6, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$4;

    .line 21
    .line 22
    invoke-direct {v6, p2, p0, p4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$4;-><init>(ZLandroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    move-object v1, p0

    .line 27
    move-object v2, p1

    .line 28
    move-object v3, p3

    .line 29
    invoke-static/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getUserInfo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILG2/o$b;LG2/o$a;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private static handleFackbookLogin(Lcom/facebook/AccessToken;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/AccessToken;",
            "Lorg/json/JSONObject;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            "Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/AccessToken;->getToken()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const-string p0, "id"

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const-string p0, "name"

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    :try_start_0
    const-string p0, "gender"

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string p1, "male"

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception p0

    .line 36
    goto :goto_1

    .line 37
    :goto_0
    throw p0

    .line 38
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :goto_2
    const/4 v5, 0x1

    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v4, ""

    .line 47
    .line 48
    move-object v6, p4

    .line 49
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/user/UserManager;->handleFacebookLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private static handleQQLogin(Ljava/util/Map;LG2/o$b;LG2/o$a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v5, v1

    .line 12
    move-object v6, v5

    .line 13
    move-object v8, v6

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eqz v3, :cond_8

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ljava/lang/String;

    .line 26
    .line 27
    const-string v7, "name"

    .line 28
    .line 29
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-nez v7, :cond_7

    .line 34
    .line 35
    const-string v7, "screen_name"

    .line 36
    .line 37
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_1

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const-string v7, "gender"

    .line 45
    .line 46
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Ljava/lang/String;

    .line 57
    .line 58
    const-string v3, "\u5973"

    .line 59
    .line 60
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    xor-int/2addr v2, v4

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const-string v4, "uid"

    .line 67
    .line 68
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Ljava/lang/String;

    .line 79
    .line 80
    move-object v8, v3

    .line 81
    goto :goto_0

    .line 82
    :cond_3
    const-string v4, "accessToken"

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-nez v4, :cond_6

    .line 89
    .line 90
    const-string v4, "access_token"

    .line 91
    .line 92
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_4

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    const-string v4, "iconurl"

    .line 100
    .line 101
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-nez v4, :cond_5

    .line 106
    .line 107
    const-string v4, "profile_image_url"

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_0

    .line 114
    .line 115
    :cond_5
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    check-cast v3, Ljava/lang/String;

    .line 120
    .line 121
    move-object v5, v3

    .line 122
    goto :goto_0

    .line 123
    :cond_6
    :goto_1
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, Ljava/lang/String;

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_7
    :goto_2
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    check-cast v3, Ljava/lang/String;

    .line 135
    .line 136
    move-object v6, v3

    .line 137
    goto :goto_0

    .line 138
    :cond_8
    if-eqz v1, :cond_9

    .line 139
    .line 140
    new-instance p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;

    .line 141
    .line 142
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    move-object v2, p0

    .line 151
    move-object v4, v8

    .line 152
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 153
    .line 154
    .line 155
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/QQExtra;

    .line 156
    .line 157
    const-string v2, "1103565891"

    .line 158
    .line 159
    invoke-direct {v0, v1, v2, v8}, Lcom/auraudio/music/smartplayer/userlogin/QQExtra;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-static {p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->thirdPartyLogin(Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyUserExtra;LG2/o$b;LG2/o$a;)Z

    .line 163
    .line 164
    .line 165
    :cond_9
    return-void
.end method

.method private static handleWeiboLogin(Ljava/util/Map;LG2/o$b;LG2/o$a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "TestData"

    .line 2
    .line 3
    const-string v1, "handleWeiboLogin!"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v5, v1

    .line 19
    move-object v6, v5

    .line 20
    move-object v7, v6

    .line 21
    :goto_0
    const/4 v3, 0x0

    .line 22
    :cond_0
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_8

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Ljava/lang/String;

    .line 33
    .line 34
    const-string v8, "accessToken"

    .line 35
    .line 36
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    if-nez v8, :cond_7

    .line 41
    .line 42
    const-string v8, "access_token"

    .line 43
    .line 44
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    if-eqz v8, :cond_1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_1
    const-string v8, "uid"

    .line 52
    .line 53
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    if-eqz v8, :cond_2

    .line 58
    .line 59
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    check-cast v4, Ljava/lang/String;

    .line 64
    .line 65
    move-object v5, v4

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const-string v8, "name"

    .line 68
    .line 69
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-nez v8, :cond_6

    .line 74
    .line 75
    const-string v8, "screen_name"

    .line 76
    .line 77
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_3

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    const-string v8, "gender"

    .line 85
    .line 86
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_4

    .line 91
    .line 92
    :try_start_0
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    goto :goto_1

    .line 103
    :catch_0
    nop

    .line 104
    goto :goto_0

    .line 105
    :cond_4
    const-string v8, "iconurl"

    .line 106
    .line 107
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-nez v8, :cond_5

    .line 112
    .line 113
    const-string v8, "profile_image_url"

    .line 114
    .line 115
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    if-eqz v8, :cond_0

    .line 120
    .line 121
    :cond_5
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    check-cast v4, Ljava/lang/String;

    .line 126
    .line 127
    move-object v6, v4

    .line 128
    goto :goto_1

    .line 129
    :cond_6
    :goto_2
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    check-cast v4, Ljava/lang/String;

    .line 134
    .line 135
    move-object v7, v4

    .line 136
    goto :goto_1

    .line 137
    :cond_7
    :goto_3
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    check-cast v1, Ljava/lang/String;

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_8
    if-eqz v1, :cond_9

    .line 145
    .line 146
    new-instance p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;

    .line 147
    .line 148
    const/4 v0, 0x2

    .line 149
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    move-object v3, p0

    .line 158
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 159
    .line 160
    .line 161
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/WeiboExtra;

    .line 162
    .line 163
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/WeiboExtra;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-static {p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->thirdPartyLogin(Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyUserExtra;LG2/o$b;LG2/o$a;)Z

    .line 167
    .line 168
    .line 169
    :cond_9
    return-void
.end method

.method private static handleWeixinLogin(Ljava/util/Map;LG2/o$b;LG2/o$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LG2/o$b<",
            "Lorg/json/JSONObject;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string p1, "TestData"

    .line 2
    .line 3
    const-string p2, "handleWeixinLogin!"

    .line 4
    .line 5
    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_9

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "accessToken"

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_8

    .line 35
    .line 36
    const-string v0, "access_token"

    .line 37
    .line 38
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    const-string v0, "uid"

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_7

    .line 52
    .line 53
    const-string v0, "unionid"

    .line 54
    .line 55
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const-string v0, "name"

    .line 63
    .line 64
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_6

    .line 69
    .line 70
    const-string v0, "screen_name"

    .line 71
    .line 72
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    const-string v0, "gender"

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    const-string v0, "iconurl"

    .line 98
    .line 99
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_5

    .line 104
    .line 105
    const-string v0, "profile_image_url"

    .line 106
    .line 107
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_0

    .line 112
    .line 113
    :cond_5
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Ljava/lang/String;

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_6
    :goto_1
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    check-cast p2, Ljava/lang/String;

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_7
    :goto_2
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    check-cast p2, Ljava/lang/String;

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_8
    :goto_3
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    check-cast p2, Ljava/lang/String;

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_9
    return-void
.end method

.method public static hibyMusicLogin(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p3, p4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$LoginListener;-><init>(Landroid/content/Context;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ErrListener;

    .line 7
    .line 8
    invoke-direct {v1, p0, p3, p4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$ErrListener;-><init>(Landroid/content/Context;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->login(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static onActivityResult(Landroid/content/Context;IILandroid/content/Intent;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->callbackmanager:Lcom/facebook/CallbackManager;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2, p3}, Lcom/facebook/CallbackManager;->onActivityResult(IILandroid/content/Intent;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public static onFacebookActivityResult(IILandroid/content/Intent;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->callbackmanager:Lcom/facebook/CallbackManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0, p1, p2}, Lcom/facebook/CallbackManager;->onActivityResult(IILandroid/content/Intent;)Z

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public static reSendEmail(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$9;-><init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$10;

    .line 7
    .line 8
    invoke-direct {v1, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$10;-><init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->reSendEmail(Landroid/content/Context;Ljava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static regoster2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$14;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$15;

    .line 7
    .line 8
    invoke-direct {v1, p2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$15;-><init>(Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->register2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;LG2/o$b;LG2/o$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static sendLogout(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->intent:Landroid/content/Intent;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "HibyMusic_loginOut"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->intent:Landroid/content/Intent;

    .line 13
    .line 14
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->intent:Landroid/content/Intent;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static sendUsbInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$16;

    .line 2
    .line 3
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$16;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$17;

    .line 7
    .line 8
    invoke-direct {v1, p0, p3}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$17;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->sendUsbInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;ZLG2/o$b;LG2/o$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static updateUserBaseInfo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v4, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;

    .line 2
    .line 3
    invoke-direct {v4, p0, p4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$5;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 4
    .line 5
    .line 6
    new-instance v5, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$6;

    .line 7
    .line 8
    invoke-direct {v5, p0, p4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$6;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 9
    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move-object v3, p3

    .line 15
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->updateUserBaseInfo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;LG2/o$b;LG2/o$a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
