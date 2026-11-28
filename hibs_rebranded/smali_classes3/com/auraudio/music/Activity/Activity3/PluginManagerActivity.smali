.class public Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/N$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/String; = "PluginManagerActivity"

.field public static i:Ljava/lang/String;

.field public static j:Ljava/lang/String;


# instance fields
.field public a:Landroid/widget/ImageButton;

.field public b:Landroid/widget/TextView;

.field public c:Landroidx/recyclerview/widget/RecyclerView;

.field public d:Lm4/d;

.field public e:Lm4/b;

.field public f:Lh4/a;

.field public g:Lt5/N;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v3, "Plugins"

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v4, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->g:Lt5/N;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/N;->setView(Lt5/N$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a03e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->a:Landroid/widget/ImageButton;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->a:Landroid/widget/ImageButton;

    .line 17
    .line 18
    const v1, 0x7f1300fa

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->a:Landroid/widget/ImageButton;

    .line 29
    .line 30
    new-instance v1, LB4/I2;

    .line 31
    .line 32
    invoke-direct {v1, p0}, LB4/I2;-><init>(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    const v0, 0x7f0a094a

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroid/widget/TextView;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->b:Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const v2, 0x7f13023c

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    const v0, 0x7f0a0252

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private synthetic lambda$initUI$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lh4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->f:Lh4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lt5/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->g:Lt5/N;

    .line 2
    .line 3
    return-object p0
.end method

.method private x3()V
    .locals 4

    .line 1
    const v0, 0x7f0a02a9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    new-instance v0, Lh4/a;

    .line 13
    .line 14
    invoke-direct {v0}, Lh4/a;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->f:Lh4/a;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    new-instance v1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-direct {v1, p0, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 43
    .line 44
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-direct {v1, p0, v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    new-instance v0, Lm4/b;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    invoke-direct {v0, v1}, Lm4/b;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->e:Lm4/b;

    .line 62
    .line 63
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;

    .line 64
    .line 65
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lm4/b;->setOnItemDragListener(Lo4/c;)V

    .line 69
    .line 70
    .line 71
    new-instance v0, Lm4/d;

    .line 72
    .line 73
    invoke-direct {v0}, Lm4/d;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->d:Lm4/d;

    .line 77
    .line 78
    const v1, 0x7f0a04e0

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Lm4/d;->k(Landroid/view/View;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method


# virtual methods
.method public L0(LE5/c;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;LE5/c;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->e:Lm4/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lm4/b;->y(Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public f2()Lm4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->d:Lm4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public o1()Lm4/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->e:Lm4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const v0, 0x7f0603c6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0d025a

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, "/Plugins/"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sput-object p1, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 45
    .line 46
    new-instance p1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, "/Plugins_Local/"

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sput-object p1, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 72
    .line 73
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->initUI()V

    .line 74
    .line 75
    .line 76
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->x3()V

    .line 77
    .line 78
    .line 79
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->initPresenter()V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_0

    .line 91
    .line 92
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->notifyRoonNotSupport(Landroid/app/Activity;)V

    .line 93
    .line 94
    .line 95
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/DspManagerUtils;->saveCurrentDspData(Landroid/content/Context;Z)V

    .line 7
    .line 8
    .line 9
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setStatusBarHeight(Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->setStatusBarHeight(Landroid/view/View;I)V

    return-void
.end method

.method public setStatusBarHeight(Landroid/view/View;I)V
    .locals 2

    .line 2
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isTranslucentStatusBar:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    return-void

    .line 3
    :cond_1
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 4
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    move-result v0

    const/16 v1, 0x48

    if-ne v1, v0, :cond_2

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isM300()Z

    move-result v1

    if-eqz v1, :cond_2

    add-int/lit8 p2, v0, -0x1e

    neg-int p2, p2

    :cond_2
    add-int/2addr v0, p2

    .line 7
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    move-result p2

    if-eqz p2, :cond_3

    const/high16 p2, 0x40800000    # 4.0f

    .line 8
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result p2

    sub-int/2addr v0, p2

    :cond_3
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p1, p2, v0, p2, p2}, Landroid/view/View;->setPadding(IIII)V

    return-void
.end method

.method public z1(LE5/f;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;LE5/f;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
