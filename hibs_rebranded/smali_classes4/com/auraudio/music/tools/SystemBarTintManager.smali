.class public Lcom/auraudio/music/tools/SystemBarTintManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;
    }
.end annotation


# static fields
.field public static final DEFAULT_TINT_COLOR:I

.field private static sNavBarOverride:Ljava/lang/String;


# instance fields
.field private final mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

.field private mNavBarAvailable:Z

.field private mNavBarTintEnabled:Z

.field private mNavBarTintView:Landroid/view/View;

.field private mStatusBarAvailable:Z

.field private mStatusBarTintEnabled:Z

.field private mStatusBarTintView:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "android.os.SystemProperties"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "get"

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    new-array v4, v3, [Ljava/lang/Class;

    .line 12
    .line 13
    const-class v5, Ljava/lang/String;

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    aput-object v5, v4, v6

    .line 17
    .line 18
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 23
    .line 24
    .line 25
    new-array v2, v3, [Ljava/lang/Object;

    .line 26
    .line 27
    const-string v3, "qemu.hw.mainkeys"

    .line 28
    .line 29
    aput-object v3, v2, v6

    .line 30
    .line 31
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/String;

    .line 36
    .line 37
    sput-object v1, Lcom/auraudio/music/tools/SystemBarTintManager;->sNavBarOverride:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    sput-object v0, Lcom/auraudio/music/tools/SystemBarTintManager;->sNavBarOverride:Ljava/lang/String;

    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 6
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    const v2, 0x10103ef

    .line 15
    .line 16
    .line 17
    const v3, 0x10103f0

    .line 18
    .line 19
    .line 20
    filled-new-array {v2, v3}, [I

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p1, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x0

    .line 29
    :try_start_0
    invoke-virtual {v2, v3, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    iput-boolean v4, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    invoke-virtual {v2, v4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    iput-boolean v5, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 50
    .line 51
    const/high16 v2, 0x4000000

    .line 52
    .line 53
    and-int/2addr v2, v0

    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    iput-boolean v4, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 57
    .line 58
    :cond_0
    const/high16 v2, 0x8000000

    .line 59
    .line 60
    and-int/2addr v0, v2

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iput-boolean v4, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 64
    .line 65
    :cond_1
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 66
    .line 67
    iget-boolean v2, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 68
    .line 69
    iget-boolean v4, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    invoke-direct {v0, p1, v2, v4, v5}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;-><init>(Landroid/app/Activity;ZZLcom/auraudio/music/tools/SystemBarTintManager$1;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->hasNavigtionBar()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_2

    .line 82
    .line 83
    iput-boolean v3, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 84
    .line 85
    :cond_2
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 86
    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setupStatusBarView(Landroid/content/Context;Landroid/view/ViewGroup;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 93
    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setupNavBarView(Landroid/content/Context;Landroid/view/ViewGroup;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    return-void

    .line 100
    :catchall_0
    move-exception p1

    .line 101
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 102
    .line 103
    .line 104
    throw p1
.end method

.method public static synthetic access$100()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SystemBarTintManager;->sNavBarOverride:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private setupNavBarView(Landroid/content/Context;Landroid/view/ViewGroup;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/View;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->isNavigationAtBottom()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, -0x1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getNavigationBarHeight()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-direct {p1, v0, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 26
    .line 27
    .line 28
    const/16 v0, 0x50

    .line 29
    .line 30
    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getNavigationBarWidth()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-direct {p1, v1, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x5

    .line 45
    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 46
    .line 47
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 59
    .line 60
    const/16 v0, 0x8

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method private setupStatusBarView(Landroid/content/Context;Landroid/view/ViewGroup;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/View;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 7
    .line 8
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-direct {p1, v1, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 18
    .line 19
    .line 20
    const/16 v0, 0x30

    .line 21
    .line 22
    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->isNavigationAtBottom()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getNavigationBarWidth()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 56
    .line 57
    const/16 v0, 0x8

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mConfig:Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 2
    .line 3
    return-object v0
.end method

.method public isNavBarTintEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStatusBarTintEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public setNavigationBarAlpha(F)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setNavigationBarTintColor(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setNavigationBarTintDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setNavigationBarTintEnabled(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintEnabled:Z

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 p1, 0x8

    .line 14
    .line 15
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public setNavigationBarTintResource(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mNavBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setStatusBarAlpha(F)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setStatusBarTintColor(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setStatusBarTintDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setStatusBarTintEnabled(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintEnabled:Z

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 p1, 0x8

    .line 14
    .line 15
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public setStatusBarTintResource(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarAvailable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemBarTintManager;->mStatusBarTintView:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setTintAlpha(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setStatusBarAlpha(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setNavigationBarAlpha(F)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setTintColor(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setStatusBarTintColor(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setNavigationBarTintColor(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setTintDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setStatusBarTintDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setNavigationBarTintDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setTintResource(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setStatusBarTintResource(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/SystemBarTintManager;->setNavigationBarTintResource(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
