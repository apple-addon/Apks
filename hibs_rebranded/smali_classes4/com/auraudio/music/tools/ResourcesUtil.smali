.class public Lcom/auraudio/music/tools/ResourcesUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/ResourcesUtil$InstanceHolder;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/ResourcesUtil$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/ResourcesUtil;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/ResourcesUtil;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil$InstanceHolder;->access$100()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public getResources(Landroid/content/Context;)Landroid/content/res/Resources;
    .locals 1

    if-nez p1, :cond_0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    return-object p1

    .line 2
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/res/Resources;Landroid/content/Context;)Landroid/content/res/Resources;

    move-result-object p1

    return-object p1
.end method

.method public getResources(Landroid/content/res/Resources;Landroid/content/Context;)Landroid/content/res/Resources;
    .locals 6

    .line 4
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->FONT_SIZE_SETTINGS:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    move-result v3

    invoke-virtual {v1, v2, p2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    move-result p2

    if-nez p2, :cond_0

    .line 6
    iget p2, v0, Landroid/content/res/Configuration;->fontScale:F

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float/2addr p2, v1

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    float-to-double v2, p2

    const-wide v4, 0x3f847ae147ae147bL    # 0.01

    cmpl-double p2, v2, v4

    if-ltz p2, :cond_0

    .line 7
    iput v1, v0, Landroid/content/res/Configuration;->fontScale:F

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    .line 8
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/tools/LanguageTool;->getAppLanguageLocale()Ljava/util/Locale;

    move-result-object v1

    .line 9
    iget-object v2, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    invoke-virtual {v2, v1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    .line 10
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x18

    if-lt p2, v2, :cond_1

    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    goto :goto_1

    .line 12
    :cond_1
    iput-object v1, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    goto :goto_1

    :cond_2
    if-eqz p2, :cond_3

    .line 13
    :goto_1
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    invoke-virtual {p1, v0, p2}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    :cond_3
    return-object p1
.end method
