.class public LE6/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE6/b$e;
    }
.end annotation


# static fields
.field public static volatile h:LE6/b; = null

.field public static i:Z = false


# instance fields
.field public a:Landroid/app/Activity;

.field public b:LP6/A;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Landroid/graphics/Bitmap;

.field public g:Lcom/umeng/socialize/media/UMImage;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LE6/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, LE6/b;->e:Ljava/lang/String;

    .line 7
    .line 8
    sget-boolean v0, LE6/b;->i:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, LE6/b;->i(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public static synthetic a(LE6/b;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LE6/b;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic c(LE6/b;Lcom/umeng/socialize/media/UMImage;)Lcom/umeng/socialize/media/UMImage;
    .locals 0

    .line 1
    iput-object p1, p0, LE6/b;->g:Lcom/umeng/socialize/media/UMImage;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic d(LE6/b;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE6/b;->C(Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LE6/b;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, LE6/b;->b:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LE6/b;LP6/A;)LP6/A;
    .locals 0

    .line 1
    iput-object p1, p0, LE6/b;->b:LP6/A;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic g(LE6/b;Landroid/content/Context;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE6/b;->I(Landroid/content/Context;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static h()LE6/b;
    .locals 2

    .line 1
    sget-object v0, LE6/b;->h:LE6/b;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LE6/b;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LE6/b;->h:LE6/b;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LE6/b;

    .line 13
    .line 14
    invoke-direct {v1}, LE6/b;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LE6/b;->h:LE6/b;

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
    sget-object v0, LE6/b;->h:LE6/b;

    .line 27
    .line 28
    return-object v0
.end method

.method public static i(Landroid/content/Context;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static y(Landroid/content/Context;IILandroid/content/Intent;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public A(Lcom/umeng/socialize/media/UMImage;)V
    .locals 0

    .line 1
    iget-object p1, p0, LE6/b;->a:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public B(Lcom/umeng/socialize/media/UMImage;Ljava/lang/String;ZZZZZZ)V
    .locals 0

    .line 1
    iget-object p1, p0, LE6/b;->a:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final C(Lcom/umeng/socialize/bean/SHARE_MEDIA;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V
    .locals 0

    .line 1
    return-void
.end method

.method public E()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LE6/b;->a:Landroid/app/Activity;

    .line 3
    .line 4
    return-void
.end method

.method public F(Landroid/app/Activity;)LE6/b;
    .locals 0

    .line 1
    iput-object p1, p0, LE6/b;->a:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public G(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 4

    .line 1
    iput-object p2, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object p2, p0, LE6/b;->a:Landroid/app/Activity;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-object p2, p0, LE6/b;->a:Landroid/app/Activity;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const v1, 0x7f130605

    .line 33
    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    new-array v2, v2, [Ljava/lang/Object;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    aput-object p1, v2, v3

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LE6/b;->d:Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const v0, 0x7f130606

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, LE6/b;->d:Ljava/lang/String;

    .line 60
    .line 61
    :goto_1
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const v0, 0x7f13008a

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, LE6/b;->c:Ljava/lang/String;

    .line 73
    .line 74
    sget-object p1, LE6/a;->a:Ljava/lang/String;

    .line 75
    .line 76
    iput-object p1, p0, LE6/b;->e:Ljava/lang/String;

    .line 77
    .line 78
    iget-object p1, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 79
    .line 80
    if-eqz p1, :cond_2

    .line 81
    .line 82
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    :cond_2
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const v0, 0x7f080490

    .line 93
    .line 94
    .line 95
    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 100
    .line 101
    :cond_3
    new-instance p1, Ljava/lang/Thread;

    .line 102
    .line 103
    new-instance v0, LE6/b$b;

    .line 104
    .line 105
    invoke-direct {v0, p0, p2}, LE6/b$b;-><init>(LE6/b;Landroid/content/Context;)V

    .line 106
    .line 107
    .line 108
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iput-object p4, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object p4, p0, LE6/b;->a:Landroid/app/Activity;

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    invoke-virtual {p4}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    if-nez p4, :cond_0

    .line 12
    .line 13
    iget-object p4, p0, LE6/b;->a:Landroid/app/Activity;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iput-object p1, p0, LE6/b;->c:Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const v0, 0x7f130606

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, LE6/b;->c:Ljava/lang/String;

    .line 43
    .line 44
    :goto_1
    iput-object p2, p0, LE6/b;->d:Ljava/lang/String;

    .line 45
    .line 46
    iget-object p1, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    :cond_2
    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const p2, 0x7f080490

    .line 61
    .line 62
    .line 63
    invoke-static {p1, p2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, LE6/b;->f:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    :cond_3
    iput-object p3, p0, LE6/b;->e:Ljava/lang/String;

    .line 70
    .line 71
    new-instance p1, Ljava/lang/Thread;

    .line 72
    .line 73
    new-instance p2, LE6/b$a;

    .line 74
    .line 75
    invoke-direct {p2, p0, p4}, LE6/b$a;-><init>(LE6/b;Landroid/content/Context;)V

    .line 76
    .line 77
    .line 78
    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final I(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p1, p2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :catch_0
    move-exception p1

    .line 15
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return v0
.end method

.method public final synthetic j(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LE6/b;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic k(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LE6/b;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic l(Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p3, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN_CIRCLE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    invoke-virtual {p0, p3, p1, p2}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic m(Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p3, Lcom/umeng/socialize/bean/SHARE_MEDIA;->SINA:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    invoke-virtual {p0, p3, p1, p2}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic n(Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p3, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QQ:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    invoke-virtual {p0, p3, p1, p2}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic o(Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p3, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QZONE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    invoke-virtual {p0, p3, p1, p2}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic p(Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p3, Lcom/umeng/socialize/bean/SHARE_MEDIA;->TWITTER:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    invoke-virtual {p0, p3, p1, p2}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic q(Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p2, v0, p1}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic r(Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN_CIRCLE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p2, v0, p1}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic s(Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->SINA:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p2, v0, p1}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic t(Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QQ:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p2, v0, p1}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic u(Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QZONE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p2, v0, p1}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic v(Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->TWITTER:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p2, v0, p1}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic w(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LE6/b;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic x(Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p3, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 2
    .line 3
    invoke-virtual {p0, p3, p1, p2}, LE6/b;->D(Lcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;Lcom/umeng/socialize/media/UMImage;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z()V
    .locals 1

    .line 1
    iget-object v0, p0, LE6/b;->a:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
