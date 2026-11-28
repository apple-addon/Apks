.class public Lcom/auraudio/music/tools/NavigationUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;
    }
.end annotation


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

.method public static getNavigationMode(Landroid/content/Context;)Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->THREE_BUTTON:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "navigation_mode"

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-static {p0, v0, v1}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    if-eq p0, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    if-eq p0, v0, :cond_1

    .line 28
    .line 29
    sget-object p0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->UNKNOWN:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 30
    .line 31
    return-object p0

    .line 32
    :catch_0
    move-exception p0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object p0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->GESTURE:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_2
    sget-object p0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->TWO_BUTTON:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_3
    sget-object p0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->THREE_BUTTON:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    return-object p0

    .line 43
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->UNKNOWN:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 47
    .line 48
    return-object p0
.end method

.method public static isGestureNavigation(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/NavigationUtils;->getNavigationMode(Landroid/content/Context;)Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->GESTURE:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    :goto_0
    return p0
.end method

.method public static isThreeButtonNavigation(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/NavigationUtils;->getNavigationMode(Landroid/content/Context;)Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;->THREE_BUTTON:Lcom/auraudio/music/tools/NavigationUtils$NavigationMode;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    :goto_0
    return p0
.end method
