.class public Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TokenCache"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;
    }
.end annotation


# static fields
.field private static final LAST_TOKEN_CONFIG_KEY:Ljava/lang/String; = "LAST_ONEDRIVE_TOKEN_CONFIG_KEY"

.field private static context:Landroid/content/Context;

.field private static editor:Landroid/content/SharedPreferences$Editor;

.field private static serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getLastTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "LAST_ONEDRIVE_TOKEN_CONFIG_KEY"

    .line 7
    .line 8
    const-string v1, ""

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 21
    .line 22
    invoke-static {v0, v2}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 34
    .line 35
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public static getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0, p1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static putString(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->context:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 18
    .line 19
    invoke-interface {v0, p0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;)V
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "LAST_ONEDRIVE_TOKEN_CONFIG_KEY"

    .line 5
    .line 6
    invoke-static {p0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 14
    .line 15
    return-void
.end method

.method public static setContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method
