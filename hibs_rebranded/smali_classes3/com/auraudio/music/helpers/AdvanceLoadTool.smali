.class public Lcom/auraudio/music/helpers/AdvanceLoadTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static volatile mInstance:Lcom/auraudio/music/helpers/AdvanceLoadTool;


# instance fields
.field mAudioPlayActivityLayout:Landroid/view/View;

.field mDrawable_PlayMode_Random:Landroid/graphics/drawable/Drawable;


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

.method public static synthetic a(Lcom/auraudio/music/helpers/AdvanceLoadTool;Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->lambda$initWhenIdle$0(Landroid/content/Context;)Z

    move-result p0

    return p0
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/AdvanceLoadTool;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mInstance:Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mInstance:Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mInstance:Lcom/auraudio/music/helpers/AdvanceLoadTool;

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
    sget-object v0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mInstance:Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 27
    .line 28
    return-object v0
.end method

.method private inflateView(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const v0, 0x7f0d006f

    .line 13
    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonCayin()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->isAdaptEnabled(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    const v0, 0x7f0d0023

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const v0, 0x7f0d0022

    .line 46
    .line 47
    .line 48
    :goto_0
    invoke-static {p1, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    const v0, 0x7f0d004b

    .line 56
    .line 57
    .line 58
    invoke-static {p1, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 63
    .line 64
    :cond_4
    :goto_2
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->initDrawable(Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method private initDrawable(Landroid/content/Context;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mDrawable_PlayMode_Random:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f0804b9

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mDrawable_PlayMode_Random:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private synthetic lambda$initWhenIdle$0(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->inflateView(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return p1
.end method


# virtual methods
.method public getAudioPlayActivityLayout(Landroid/content/Context;)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Configuration:Ljava/lang/String;

    .line 14
    .line 15
    const-string v3, "1"

    .line 16
    .line 17
    invoke-virtual {v1, v2, p1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Landroid/content/res/Configuration;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Configuration:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/content/res/Configuration;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v1, v2, v0, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    iput-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 46
    .line 47
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 48
    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->inflateView(Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 55
    .line 56
    return-object p1
.end method

.method public getDrawablePlayModeRandom(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mDrawable_PlayMode_Random:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->initDrawable(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mDrawable_PlayMode_Random:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    return-object p1
.end method

.method public initWhenIdle(Landroid/content/Context;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/auraudio/music/helpers/f;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/helpers/f;-><init>(Lcom/auraudio/music/helpers/AdvanceLoadTool;Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public isAdaptEnabled(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x0

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const-string v0, "window"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroid/view/WindowManager;

    .line 22
    .line 23
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 28
    .line 29
    .line 30
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/view/Display;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    const/16 v0, 0x5a0

    .line 39
    .line 40
    if-lt p1, v0, :cond_0

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    :cond_0
    return v2
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mInstance:Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mAudioPlayActivityLayout:Landroid/view/View;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/helpers/AdvanceLoadTool;->mDrawable_PlayMode_Random:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    return-void
.end method
