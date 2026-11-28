.class public Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static mUserBaseinfo:Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

.field private static sp:Landroid/content/SharedPreferences;


# instance fields
.field private email:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field private mHibyUserBaseInfo:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

.field private token:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mUserBaseinfo:Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mUserBaseinfo:Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 11
    .line 12
    const-string v0, "OPTION"

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->sp:Landroid/content/SharedPreferences;

    .line 20
    .line 21
    sget-object v1, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mUserBaseinfo:Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 22
    .line 23
    const-string v2, "Hibymusic_user"

    .line 24
    .line 25
    const-string v3, ""

    .line 26
    .line 27
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->token:Ljava/lang/String;

    .line 32
    .line 33
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mUserBaseinfo:Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 34
    .line 35
    iput-object p0, v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mContext:Landroid/content/Context;

    .line 36
    .line 37
    return-object v0
.end method


# virtual methods
.method public clearUser()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mUserBaseinfo:Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->sp:Landroid/content/SharedPreferences;

    .line 5
    .line 6
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "HibyMusic_Login_email"

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    const-string v1, "HibyMusic_Login_token"

    .line 18
    .line 19
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public getEmail()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->email:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->token:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mHibyUserBaseInfo:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public isLogin()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mHibyUserBaseInfo:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->token:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->token:Ljava/lang/String;

    .line 14
    .line 15
    const-string v1, ""

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public setEmail(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->email:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setToken(Ljava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->token:Ljava/lang/String;

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->sp:Landroid/content/SharedPreferences;

    .line 4
    .line 5
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "Hibymusic_user"

    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setmHibyUserBaseInfo(Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->mHibyUserBaseInfo:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 2
    .line 3
    return-void
.end method
