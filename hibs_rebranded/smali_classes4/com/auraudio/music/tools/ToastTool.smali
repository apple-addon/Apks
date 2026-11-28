.class public Lcom/auraudio/music/tools/ToastTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static mainHandler:Landroid/os/Handler;

.field private static oldMsg:Ljava/lang/String;

.field private static oneTime:J

.field private static toast:Landroid/widget/Toast;

.field private static twoTime:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/ToastTool;->mainHandler:Landroid/os/Handler;

    .line 11
    .line 12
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

.method public static synthetic a(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->lambda$showToast$0(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method private static synthetic lambda$showToast$0(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showUiToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static setToast(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/Util;->isUiThread()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setUiToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, Landroid/os/Looper;->prepare()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setUiToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Landroid/os/Looper;->loop()V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method private static setUiToast(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sput-object p0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public static showToast(Landroid/content/Context;I)V
    .locals 1

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public static showToast(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/Util;->isUiThread()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showUiToast2(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_0

    .line 3
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/ToastTool;->mainHandler:Landroid/os/Handler;

    new-instance v1, Lcom/auraudio/music/tools/r2;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/r2;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 4
    :goto_0
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method

.method public static showUiToast(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sput-object p0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    sput-wide v0, Lcom/auraudio/music/tools/ToastTool;->oneTime:J

    .line 25
    .line 26
    sput-object p1, Lcom/auraudio/music/tools/ToastTool;->oldMsg:Ljava/lang/String;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    sput-wide v0, Lcom/auraudio/music/tools/ToastTool;->twoTime:J

    .line 34
    .line 35
    sget-object p0, Lcom/auraudio/music/tools/ToastTool;->oldMsg:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    sget-wide v0, Lcom/auraudio/music/tools/ToastTool;->twoTime:J

    .line 44
    .line 45
    sget-wide v2, Lcom/auraudio/music/tools/ToastTool;->oneTime:J

    .line 46
    .line 47
    sub-long/2addr v0, v2

    .line 48
    const-wide/16 v2, 0x0

    .line 49
    .line 50
    cmp-long p0, v0, v2

    .line 51
    .line 52
    if-lez p0, :cond_3

    .line 53
    .line 54
    sget-object p0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroid/widget/Toast;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    sput-object p1, Lcom/auraudio/music/tools/ToastTool;->oldMsg:Ljava/lang/String;

    .line 66
    .line 67
    sget-object p0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Landroid/widget/Toast;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 75
    .line 76
    .line 77
    :cond_3
    :goto_0
    sget-wide p0, Lcom/auraudio/music/tools/ToastTool;->twoTime:J

    .line 78
    .line 79
    sput-wide p0, Lcom/auraudio/music/tools/ToastTool;->oneTime:J

    .line 80
    .line 81
    :cond_4
    :goto_1
    return-void
.end method

.method public static showUiToast2(Landroid/content/Context;Ljava/lang/String;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    sget-object v2, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    sget-object v2, Lcom/auraudio/music/tools/ToastTool;->oldMsg:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    sget-wide v2, Lcom/auraudio/music/tools/ToastTool;->oneTime:J

    .line 23
    .line 24
    sub-long v2, v0, v2

    .line 25
    .line 26
    const-wide/16 v4, 0x1f4

    .line 27
    .line 28
    cmp-long v6, v2, v4

    .line 29
    .line 30
    if-lez v6, :cond_3

    .line 31
    .line 32
    :cond_1
    sget-object v2, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2}, Landroid/widget/Toast;->cancel()V

    .line 37
    .line 38
    .line 39
    :cond_2
    const/4 v2, 0x0

    .line 40
    invoke-static {p0, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sput-object p0, Lcom/auraudio/music/tools/ToastTool;->toast:Landroid/widget/Toast;

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 47
    .line 48
    .line 49
    sput-wide v0, Lcom/auraudio/music/tools/ToastTool;->oneTime:J

    .line 50
    .line 51
    sput-object p1, Lcom/auraudio/music/tools/ToastTool;->oldMsg:Ljava/lang/String;

    .line 52
    .line 53
    :cond_3
    :goto_0
    return-void
.end method
