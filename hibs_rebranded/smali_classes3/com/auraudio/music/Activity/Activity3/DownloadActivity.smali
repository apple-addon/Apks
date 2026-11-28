.class public Lcom/auraudio/music/Activity/Activity3/DownloadActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;
    }
.end annotation


# static fields
.field public static final w:I = 0x1


# instance fields
.field public a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/TextView;

.field public d:I

.field public e:I

.field public f:Lcom/auraudio/music/dingfang/DownloadingFragment3;

.field public g:LM6/w0;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/LinearLayout;

.field public j:Landroid/widget/RelativeLayout;

.field public k:Landroid/widget/Button;

.field public l:Z

.field public m:Lcom/auraudio/music/ui/fragment/O0;

.field public n:Z

.field public o:Landroid/content/Context;

.field public p:Landroid/widget/ImageButton;

.field public q:Landroid/widget/ImageButton;

.field public r:Lcom/auraudio/music/widget/m;

.field public s:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public t:Landroid/widget/FrameLayout;

.field public u:Landroid/os/Handler;

.field public v:Lcom/auraudio/music/ui/fragment/O0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->d:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->n:Z

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->u:Landroid/os/Handler;

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->e4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->Z3(Landroid/view/View;)V

    return-void
.end method

.method private E0(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LB4/U0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LB4/U0;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->h4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic H3(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->i4(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)LM6/w0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g:LM6/w0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l4(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Lcom/auraudio/music/dingfang/DownloadingFragment3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->f:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/FrameLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->d:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->E0(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private V3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->p:Landroid/widget/ImageButton;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->c:Landroid/widget/TextView;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->b:Landroid/widget/TextView;

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->k:Landroid/widget/Button;

    .line 30
    .line 31
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private W3()V
    .locals 4

    .line 1
    new-instance v0, Landroid/util/DisplayMetrics;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v0}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 15
    .line 16
    .line 17
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 18
    .line 19
    int-to-double v0, v0

    .line 20
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 21
    .line 22
    div-double/2addr v0, v2

    .line 23
    double-to-int v0, v0

    .line 24
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->e:I

    .line 25
    .line 26
    return-void
.end method

.method private synthetic X3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic Y3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic Z3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->k4(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic a4(Landroid/view/View;)V
    .locals 2

    .line 1
    sget-object p1, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    const-string v1, "/"

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    const-string v1, "/storage"

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->T3(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 47
    .line 48
    const v1, 0x7f1303fa

    .line 49
    .line 50
    .line 51
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->E0(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 63
    .line 64
    invoke-virtual {v0, v1, p1}, Lh5/i;->j(Landroid/content/Context;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l4(Z)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g:LM6/w0;

    .line 72
    .line 73
    invoke-virtual {p1}, LM6/w0;->onResume()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o4()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 81
    .line 82
    const v0, 0x7f1303f9

    .line 83
    .line 84
    .line 85
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->E0(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public static synthetic d4(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i4(Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/ToastTool;->showUiToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method private initUI()V
    .locals 4

    .line 1
    const v0, 0x7f0a027e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->b:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a0282

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->c:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->b:Landroid/widget/TextView;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 31
    .line 32
    .line 33
    const v0, 0x7f0a094a

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/TextView;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->h:Landroid/widget/TextView;

    .line 43
    .line 44
    const/high16 v1, 0x41900000    # 18.0f

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->h:Landroid/widget/TextView;

    .line 50
    .line 51
    const v1, 0x7f130221

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 55
    .line 56
    .line 57
    const v0, 0x7f0a09db

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 67
    .line 68
    const v0, 0x7f0a07d2

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->s:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 78
    .line 79
    new-instance v1, LB4/Z0;

    .line 80
    .line 81
    invoke-direct {v1, p0}, LB4/Z0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->s:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 88
    .line 89
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 92
    .line 93
    .line 94
    new-instance v0, LM6/w0;

    .line 95
    .line 96
    invoke-direct {v0}, LM6/w0;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g:LM6/w0;

    .line 100
    .line 101
    new-instance v0, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 108
    .line 109
    invoke-direct {v0, v1, v3}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 110
    .line 111
    .line 112
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g:LM6/w0;

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 115
    .line 116
    .line 117
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->c:Landroid/widget/TextView;

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    new-instance v1, Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 123
    .line 124
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/DownloadingFragment3;-><init>()V

    .line 125
    .line 126
    .line 127
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->f:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 130
    .line 131
    .line 132
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 133
    .line 134
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 143
    .line 144
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;

    .line 145
    .line 146
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 150
    .line 151
    .line 152
    const v0, 0x7f0a03ed

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Landroid/widget/ImageButton;

    .line 160
    .line 161
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 162
    .line 163
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-eqz v1, :cond_0

    .line 168
    .line 169
    const/16 v2, 0x8

    .line 170
    .line 171
    :cond_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 175
    .line 176
    const/4 v1, 0x1

    .line 177
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 178
    .line 179
    .line 180
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 181
    .line 182
    const v2, 0x7f130133

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 190
    .line 191
    .line 192
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 197
    .line 198
    const v3, 0x7f080494

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 202
    .line 203
    .line 204
    const v0, 0x7f0a03e9

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    check-cast v0, Landroid/widget/ImageButton;

    .line 212
    .line 213
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->p:Landroid/widget/ImageButton;

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 216
    .line 217
    .line 218
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->p:Landroid/widget/ImageButton;

    .line 219
    .line 220
    const v2, 0x7f1300fa

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 228
    .line 229
    .line 230
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->p:Landroid/widget/ImageButton;

    .line 231
    .line 232
    new-instance v2, LB4/a1;

    .line 233
    .line 234
    invoke-direct {v2, p0}, LB4/a1;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 238
    .line 239
    .line 240
    const v0, 0x7f0a0270

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    check-cast v0, Landroid/widget/LinearLayout;

    .line 248
    .line 249
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->i:Landroid/widget/LinearLayout;

    .line 250
    .line 251
    const v0, 0x7f0a026f

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 259
    .line 260
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->j:Landroid/widget/RelativeLayout;

    .line 261
    .line 262
    const v0, 0x7f0a011d

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    check-cast v0, Landroid/widget/Button;

    .line 270
    .line 271
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->k:Landroid/widget/Button;

    .line 272
    .line 273
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->k:Landroid/widget/Button;

    .line 278
    .line 279
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 280
    .line 281
    .line 282
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->b:Landroid/widget/TextView;

    .line 283
    .line 284
    new-instance v1, LB4/O0;

    .line 285
    .line 286
    invoke-direct {v1, p0}, LB4/O0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 290
    .line 291
    .line 292
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->c:Landroid/widget/TextView;

    .line 293
    .line 294
    new-instance v1, LB4/P0;

    .line 295
    .line 296
    invoke-direct {v1, p0}, LB4/P0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 300
    .line 301
    .line 302
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 303
    .line 304
    new-instance v1, LB4/Q0;

    .line 305
    .line 306
    invoke-direct {v1, p0}, LB4/Q0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 310
    .line 311
    .line 312
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->k:Landroid/widget/Button;

    .line 313
    .line 314
    new-instance v1, LB4/R0;

    .line 315
    .line 316
    invoke-direct {v1, p0}, LB4/R0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 320
    .line 321
    .line 322
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g:LM6/w0;

    .line 323
    .line 324
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$a;

    .line 325
    .line 326
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v1}, LM6/w0;->P1(LM6/w0$b;)V

    .line 330
    .line 331
    .line 332
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->r:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->r:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->Y3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->d4(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->X3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->f4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->c4(Landroid/content/Context;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->b4(Ljava/io/File;)V

    return-void
.end method


# virtual methods
.method public final T3(Ljava/lang/String;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final U3()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v0}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    sget-object v1, Lh5/i;->e:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_0
    return-object v0
.end method

.method public final synthetic b4(Ljava/io/File;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic c4(Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getDownloadRequests()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    const p2, 0x7f1300ef

    .line 18
    .line 19
    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->E0(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    const/4 p1, 0x1

    .line 29
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l4(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final synthetic e4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->k4(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic f4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic g4(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l4(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final synthetic h4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->v:Lcom/auraudio/music/ui/fragment/O0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/O0;->k2()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final initBottomBar()V
    .locals 2

    .line 1
    const v0, 0x7f0a01c8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/FrameLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->r:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->r:Lcom/auraudio/music/widget/m;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public final j4(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Lcom/auraudio/music/ui/fragment/O0;

    .line 12
    .line 13
    invoke-direct {p1}, Lcom/auraudio/music/ui/fragment/O0;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->v:Lcom/auraudio/music/ui/fragment/O0;

    .line 17
    .line 18
    new-instance v1, LB4/T0;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LB4/T0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Lcom/auraudio/music/ui/fragment/O0;->setOnFolderChangeListener(Lcom/auraudio/music/ui/fragment/O0$j;)V

    .line 24
    .line 25
    .line 26
    const p1, 0x7f0a01d4

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->v:Lcom/auraudio/music/ui/fragment/O0;

    .line 30
    .line 31
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/fragment/app/D;->q()I

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->v:Lcom/auraudio/music/ui/fragment/O0;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Landroidx/fragment/app/D;->q()I

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method public final k4(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0d00ca

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    const v2, 0x7f130223

    .line 24
    .line 25
    .line 26
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f0a092c

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->U3()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 54
    .line 55
    const v2, 0x7f1303f8

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 66
    .line 67
    new-instance v2, LB4/N0;

    .line 68
    .line 69
    invoke-direct {v2, p0, p1, v0}, LB4/N0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;Landroid/content/Context;LP6/A;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 76
    .line 77
    new-instance v1, LB4/S0;

    .line 78
    .line 79
    invoke-direct {v1, v0}, LB4/S0;-><init>(LP6/A;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, LP6/A;->show()V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final l4(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->n:Z

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setOnBackPressedCallbackEnable(Z)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const v0, 0x7f130511

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->E0(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->h:Landroid/widget/TextView;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 37
    .line 38
    const v3, 0x7f130223

    .line 39
    .line 40
    .line 41
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 53
    .line 54
    const v3, 0x7f08049d

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 61
    .line 62
    const v2, 0x7f130103

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {p1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 73
    .line 74
    new-instance v2, LB4/V0;

    .line 75
    .line 76
    invoke-direct {v2, p0}, LB4/V0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->p:Landroid/widget/ImageButton;

    .line 83
    .line 84
    new-instance v2, LB4/W0;

    .line 85
    .line 86
    invoke-direct {v2, p0}, LB4/W0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->i:Landroid/widget/LinearLayout;

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->j:Landroid/widget/RelativeLayout;

    .line 98
    .line 99
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 100
    .line 101
    .line 102
    const/4 p1, 0x1

    .line 103
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->j4(Z)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->h:Landroid/widget/TextView;

    .line 108
    .line 109
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 110
    .line 111
    const v3, 0x7f130221

    .line 112
    .line 113
    .line 114
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 119
    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 126
    .line 127
    const v3, 0x7f080494

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 134
    .line 135
    const v2, 0x7f130133

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {p1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->q:Landroid/widget/ImageButton;

    .line 146
    .line 147
    new-instance v2, LB4/X0;

    .line 148
    .line 149
    invoke-direct {v2, p0}, LB4/X0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->p:Landroid/widget/ImageButton;

    .line 156
    .line 157
    new-instance v2, LB4/Y0;

    .line 158
    .line 159
    invoke-direct {v2, p0}, LB4/Y0;-><init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 163
    .line 164
    .line 165
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->i:Landroid/widget/LinearLayout;

    .line 166
    .line 167
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->j:Landroid/widget/RelativeLayout;

    .line 171
    .line 172
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->j4(Z)V

    .line 176
    .line 177
    .line 178
    :goto_0
    return-void
.end method

.method public m4(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const v3, 0x7f13022c

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, "("

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, ")"

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public n4(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const v3, 0x7f130228

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, "("

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, ")"

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final o4()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->u:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->onActivityResult(IILandroid/content/Intent;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onBackPressed()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l4(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->updatePlayBar(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const p1, 0x7f0d0031

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const p1, 0x7f0d002f

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 21
    .line 22
    .line 23
    :goto_0
    iput-object p0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->registerEventBus()V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->W3()V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->initUI()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->initBottomBar()V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->V3()V

    .line 44
    .line 45
    .line 46
    :cond_1
    const p1, 0x7f0a01ec

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->removeBottomPlayBar()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget p1, p1, LH4/D;->b:I

    const/16 v0, 0x8

    const/4 v1, 0x0

    if-eqz p1, :cond_2

    const/16 v2, 0x1d

    if-eq p1, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l:Z

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    move-result p1

    if-nez p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    .line 7
    :cond_2
    iput-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->l:Z

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 9
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o4()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 10
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Downloaded:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 11
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o:Landroid/content/Context;

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->r:Lcom/auraudio/music/widget/m;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o4()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g:LM6/w0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->g:LM6/w0;

    .line 15
    .line 16
    invoke-virtual {v0}, LM6/w0;->onStart()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->o4()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->t:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method
