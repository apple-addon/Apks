.class public Lcom/auraudio/music/online/qobuz/QobuzUserCache;
.super Lcom/auraudio/music/online/onlinesource/c;
.source "SourceFile"


# static fields
.field private static final KEY_ACCESS_TOKEN:Ljava/lang/String; = "access_token"

.field private static final KEY_ACCESS_TOKEN_TIME:Ljava/lang/String; = "token_time"

.field private static final KEY_REFRESH_TOKEN:Ljava/lang/String; = "refresh_token"

.field private static final TAG:Ljava/lang/String; = "QobuzUserCache"

.field private static needRefresh:Z = false

.field private static userCache:Lcom/auraudio/music/online/qobuz/QobuzUserCache;


# instance fields
.field public USER_NAME:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "QobuzUserCache_"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/online/onlinesource/c;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->USER_NAME:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static getAccessToken(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "access_token"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/online/onlinesource/c;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static getAccessTokenTime(Landroid/content/Context;)J
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "token_time"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p0}, Lcom/auraudio/music/online/onlinesource/c;->getLongSharedPreference(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public static getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->userCache:Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->userCache:Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->userCache:Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->userCache:Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 27
    .line 28
    return-object v0
.end method

.method public static getRefreshToken(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "refresh_token"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/online/onlinesource/c;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static isRefresh()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->needRefresh:Z

    .line 2
    .line 3
    return v0
.end method

.method public static resetToken(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "access_token"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, p0}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static saveQobuzToken(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 5

    .line 1
    const-string v0, "refresh_token"

    .line 2
    .line 3
    const-string v1, "access_token"

    .line 4
    .line 5
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {v2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    const/4 p1, 0x0

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    :try_start_1
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    goto :goto_1

    .line 29
    :catch_1
    move-exception v2

    .line 30
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    const-string v3, ""

    .line 34
    .line 35
    move-object v2, v3

    .line 36
    :goto_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_2

    .line 41
    .line 42
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4, v1, v3, p0}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1, v0, v2, p0}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "token_time"

    .line 76
    .line 77
    invoke-virtual {v0, v2, v1, p0}, Lcom/auraudio/music/online/onlinesource/c;->setLongSharedPreference(Ljava/lang/String;Ljava/lang/Long;Landroid/content/Context;)V

    .line 78
    .line 79
    .line 80
    sput-boolean p1, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->needRefresh:Z

    .line 81
    .line 82
    const/4 p0, 0x1

    .line 83
    return p0

    .line 84
    :cond_2
    :goto_2
    return p1
.end method

.method public static setRefresh()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->needRefresh:Z

    .line 3
    .line 4
    return-void
.end method

.method public static updateToken(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 5

    .line 1
    const-string v0, "refresh_token"

    .line 2
    .line 3
    const-string v1, "access_token"

    .line 4
    .line 5
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {v2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    const/4 p1, 0x0

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    :try_start_1
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    goto :goto_1

    .line 29
    :catch_1
    move-exception v2

    .line 30
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    const-string v3, ""

    .line 34
    .line 35
    move-object v2, v3

    .line 36
    :goto_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_2

    .line 41
    .line 42
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4, v1, v3, p0}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1, v0, v2, p0}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "token_time"

    .line 76
    .line 77
    invoke-virtual {v0, v2, v1, p0}, Lcom/auraudio/music/online/onlinesource/c;->setLongSharedPreference(Ljava/lang/String;Ljava/lang/Long;Landroid/content/Context;)V

    .line 78
    .line 79
    .line 80
    sput-boolean p1, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->needRefresh:Z

    .line 81
    .line 82
    const/4 p0, 0x1

    .line 83
    return p0

    .line 84
    :cond_2
    :goto_2
    return p1
.end method


# virtual methods
.method public clearLoginStatus(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "access_token"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "refresh_token"

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/online/onlinesource/c;->SP_KEY_USERINFO:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public createUserFromCache(Landroid/content/Context;)Lcom/auraudio/music/online/qobuz/QobuzUserBean;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/online/onlinesource/c;->SP_KEY_USERINFO:Ljava/lang/String;

    .line 10
    .line 11
    const-string v3, ""

    .line 12
    .line 13
    invoke-virtual {v1, v2, p1, v3}, Lcom/auraudio/music/online/onlinesource/c;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    const-class v0, Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 25
    .line 26
    invoke-static {p1, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 31
    .line 32
    return-object p1
.end method

.method public getQobuzUserInfo(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/online/onlinesource/c;->SP_KEY_USERINFO:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/online/onlinesource/c;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public saveQobuzUserInfo(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/online/onlinesource/c;->SP_KEY_USERINFO:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p2, p1}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public saveUserInfo(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/online/onlinesource/c;->saveUserInfo(Landroid/content/Context;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/online/onlinesource/c;->SP_KEY_USERINFO:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1, p2, p1}, Lcom/auraudio/music/online/onlinesource/c;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
