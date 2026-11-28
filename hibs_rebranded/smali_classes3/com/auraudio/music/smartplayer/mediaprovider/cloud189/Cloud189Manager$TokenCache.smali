.class public Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TokenCache"
.end annotation


# static fields
.field private static final LAST_ACCESS_TOKEN_KEY:Ljava/lang/String; = "LAST_ACCESS_TOKEN_KEY"

.field private static final LAST_ACCOUNT_KEY:Ljava/lang/String; = "LAST_ACCOUNT_KEY"

.field private static context:Landroid/content/Context;

.field private static editor:Landroid/content/SharedPreferences$Editor;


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

.method public static getLastAccessToken()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "LAST_ACCESS_TOKEN_KEY"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getLastAccount()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "LAST_ACCOUNT_KEY"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->context:Landroid/content/Context;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->context:Landroid/content/Context;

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
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 18
    .line 19
    invoke-interface {v0, p0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->editor:Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static saveLastAccessToken(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "LAST_ACCESS_TOKEN_KEY"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static saveLastAccount(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "LAST_ACCOUNT_KEY"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static setContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method
