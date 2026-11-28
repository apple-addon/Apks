.class public Lcom/auraudio/music/tools/VolAjustWindowUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static isShown:Ljava/lang/Boolean;

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mImage:Landroid/widget/ImageView;

.field private static mProgress:Landroid/widget/ProgressBar;

.field private static mView:Landroid/view/View;

.field private static mWindowManager:Landroid/view/WindowManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mView:Landroid/view/View;

    .line 11
    .line 12
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mWindowManager:Landroid/view/WindowManager;

    .line 13
    .line 14
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    .line 16
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->isShown:Ljava/lang/Boolean;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static hidePopupWindow()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->isShown:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mView:Landroid/view/View;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mWindowManager:Landroid/view/WindowManager;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 19
    .line 20
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->isShown:Ljava/lang/Boolean;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mView:Landroid/view/View;

    .line 24
    .line 25
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mProgress:Landroid/widget/ProgressBar;

    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public static setProgress(II)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mView:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mProgress:Landroid/widget/ProgressBar;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-ltz p0, :cond_0

    .line 10
    .line 11
    if-ltz p1, :cond_0

    .line 12
    .line 13
    if-lt p1, p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mProgress:Landroid/widget/ProgressBar;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x1

    .line 25
    invoke-virtual {v0, p0}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mProgress:Landroid/widget/ProgressBar;

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    invoke-virtual {p0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method private static setUpView(Landroid/content/Context;Lcom/auraudio/music/smartplayer/player/IPlayer;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f0d02ef

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const v0, 0x7f0a0a01

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const v1, 0x7f0a0a00

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroid/widget/ProgressBar;

    .line 28
    .line 29
    sput-object v1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mProgress:Landroid/widget/ProgressBar;

    .line 30
    .line 31
    const v1, 0x7f0a09ff

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/ImageView;

    .line 39
    .line 40
    sput-object v1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mImage:Landroid/widget/ImageView;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget-object v2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_0

    .line 55
    .line 56
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isLHDCDevice()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    :cond_0
    sget-object v1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mImage:Landroid/widget/ImageView;

    .line 63
    .line 64
    const v2, 0x7f0801f7

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    sget-object v1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mImage:Landroid/widget/ImageView;

    .line 72
    .line 73
    const v2, 0x7f080543

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 77
    .line 78
    .line 79
    :goto_0
    if-eqz p1, :cond_2

    .line 80
    .line 81
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_2

    .line 86
    .line 87
    sget-object v1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mProgress:Landroid/widget/ProgressBar;

    .line 88
    .line 89
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getMaxVolLevel()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-virtual {v1, p1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 94
    .line 95
    .line 96
    :cond_2
    new-instance p1, Lcom/auraudio/music/tools/VolAjustWindowUtils$1;

    .line 97
    .line 98
    invoke-direct {p1, v0}, Lcom/auraudio/music/tools/VolAjustWindowUtils$1;-><init>(Landroid/view/View;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 102
    .line 103
    .line 104
    return-object p0
.end method

.method public static showPopupWindow(Landroid/content/Context;Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->isShown:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->logger:Lorg/apache/log4j/Logger;

    .line 10
    .line 11
    const-string p1, "return cause already shown"

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    .line 19
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->isShown:Ljava/lang/Boolean;

    .line 20
    .line 21
    const-string v0, "window"

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/view/WindowManager;

    .line 28
    .line 29
    sput-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mWindowManager:Landroid/view/WindowManager;

    .line 30
    .line 31
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/VolAjustWindowUtils;->setUpView(Landroid/content/Context;Lcom/auraudio/music/smartplayer/player/IPlayer;)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    sput-object p0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mView:Landroid/view/View;

    .line 36
    .line 37
    new-instance p0, Landroid/view/WindowManager$LayoutParams;

    .line 38
    .line 39
    invoke-direct {p0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 40
    .line 41
    .line 42
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 43
    .line 44
    const/16 v0, 0x1a

    .line 45
    .line 46
    if-lt p1, v0, :cond_1

    .line 47
    .line 48
    const/16 p1, 0x7f6

    .line 49
    .line 50
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/16 p1, 0x7d3

    .line 54
    .line 55
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 56
    .line 57
    :goto_0
    const/16 p1, 0x8

    .line 58
    .line 59
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 60
    .line 61
    const/4 p1, -0x3

    .line 62
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 63
    .line 64
    const/4 p1, -0x1

    .line 65
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 66
    .line 67
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 68
    .line 69
    const/16 p1, 0x11

    .line 70
    .line 71
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 72
    .line 73
    sget-object p1, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mWindowManager:Landroid/view/WindowManager;

    .line 74
    .line 75
    sget-object v0, Lcom/auraudio/music/tools/VolAjustWindowUtils;->mView:Landroid/view/View;

    .line 76
    .line 77
    invoke-interface {p1, v0, p0}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
