.class public Lcom/auraudio/music/Activity/MainMusicActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/MainMusicActivity$h;,
        Lcom/auraudio/music/Activity/MainMusicActivity$m;,
        Lcom/auraudio/music/Activity/MainMusicActivity$j;,
        Lcom/auraudio/music/Activity/MainMusicActivity$i;,
        Lcom/auraudio/music/Activity/MainMusicActivity$PlayService;,
        Lcom/auraudio/music/Activity/MainMusicActivity$n;,
        Lcom/auraudio/music/Activity/MainMusicActivity$o;,
        Lcom/auraudio/music/Activity/MainMusicActivity$l;,
        Lcom/auraudio/music/Activity/MainMusicActivity$q;,
        Lcom/auraudio/music/Activity/MainMusicActivity$u;,
        Lcom/auraudio/music/Activity/MainMusicActivity$s;,
        Lcom/auraudio/music/Activity/MainMusicActivity$t;,
        Lcom/auraudio/music/Activity/MainMusicActivity$p;,
        Lcom/auraudio/music/Activity/MainMusicActivity$r;,
        Lcom/auraudio/music/Activity/MainMusicActivity$k;
    }
.end annotation


# static fields
.field public static final u:Ljava/lang/String; = "IS_SHOWPROTOCOL"

.field public static v:I = 0x1

.field public static w:I

.field public static x:Lcom/auraudio/music/ui/fragment/N0;

.field public static y:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Activity/MainMusicActivity;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:Landroid/widget/ImageView;

.field public b:Lcom/auraudio/music/ui/widgets/BlockingImageView;

.field public c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public d:LI6/a;

.field public e:I

.field public f:LS7/c;

.field public g:Landroid/os/Handler;

.field public h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

.field public i:Lcom/auraudio/music/Activity/MainMusicActivity$i;

.field public j:LP6/F1;

.field public k:Lcom/auraudio/music/Activity/MainMusicActivity$n;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Lcom/auraudio/music/Activity/MainMusicActivity$h;

.field public p:LP6/A;

.field public q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

.field public r:Landroid/content/ComponentName;

.field public s:Landroid/content/Intent;

.field public t:Lcom/auraudio/music/Activity/MainMusicActivity$m;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x12c

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->e:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->l:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->m:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->n:Z

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$m;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$m;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->t:Lcom/auraudio/music/Activity/MainMusicActivity$m;

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/MainMusicActivity;)LP6/F1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->j:LP6/F1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/MainMusicActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->c4(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/MainMusicActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/MainMusicActivity;)LI6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->d:LI6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/ui/widgets/BlockingImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->b:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->g:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/MainMusicActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->m:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->m:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/MainMusicActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->l:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/MainMusicActivity;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/MainMusicActivity;->Y3(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->O3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private O3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$o;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connect()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->g:Landroid/os/Handler;

    .line 42
    .line 43
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$u;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const v3, 0x7f130301

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const/4 v3, 0x1

    .line 57
    invoke-direct {v1, p0, v3, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$u;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->g:Landroid/os/Handler;

    .line 65
    .line 66
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$s;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const v3, 0x7f13030f

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/MainMusicActivity$s;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 83
    .line 84
    .line 85
    :goto_1
    return-void
.end method

.method public static R3()Lcom/auraudio/music/Activity/MainMusicActivity;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/Activity/MainMusicActivity;->y:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 8
    .line 9
    return-object v0
.end method

.method private V3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setMode(I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setTouchModeAbove(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 25
    .line 26
    const v2, 0x7f07040e

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setShadowWidthRes(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 33
    .line 34
    const v2, 0x7f08046c

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setShadowDrawable(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 41
    .line 42
    const v2, 0x3eb33333    # 0.35f

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setFadeDegree(F)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 49
    .line 50
    const v2, 0x7f070412

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindOffsetRes(I)V

    .line 54
    .line 55
    .line 56
    const-string v0, "window"

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/view/WindowManager;

    .line 63
    .line 64
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    int-to-float v0, v0

    .line 73
    const v2, 0x3f1e353f    # 0.618f

    .line 74
    .line 75
    .line 76
    mul-float v0, v0, v2

    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 79
    .line 80
    float-to-int v0, v0

    .line 81
    invoke-virtual {v2, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindWidth(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 85
    .line 86
    invoke-virtual {v0, p0, v1, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->f(Landroid/app/Activity;IZ)V

    .line 87
    .line 88
    .line 89
    new-instance v0, LP6/F1;

    .line 90
    .line 91
    invoke-direct {v0, p0}, LP6/F1;-><init>(Landroid/content/Context;)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->j:LP6/F1;

    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 97
    .line 98
    invoke-virtual {v0}, LP6/F1;->r()Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v1, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setMenu(Landroid/view/View;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method private W3()V
    .locals 2

    .line 1
    const v0, 0x7f0a00d0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a00cf

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->b:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const v1, 0x7f0800a4

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->X3()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->V3()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private X3()V
    .locals 4

    .line 1
    const v0, 0x7f0a0464

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0;

    .line 28
    .line 29
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/N0;-><init>()V

    .line 30
    .line 31
    .line 32
    sput-object v1, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 33
    .line 34
    :cond_0
    sget-object v1, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Lcom/auraudio/music/ui/fragment/I0;

    .line 40
    .line 41
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/I0;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 48
    .line 49
    invoke-direct {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->permitAll()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const v3, 0x7f0b004c

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    invoke-virtual {v1, v2}, Landroidx/viewpager/widget/ViewPager;->setPageMargin(I)V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 80
    .line 81
    sget-object v2, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setTransitionEffect(Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager$c;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->getCount()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    invoke-virtual {v1, v2}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 101
    .line 102
    sget v1, Lcom/auraudio/music/Activity/MainMusicActivity;->w:I

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 108
    .line 109
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$q;

    .line 110
    .line 111
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$q;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->P3()V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->d:LI6/a;

    .line 121
    .line 122
    iget v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->e:I

    .line 123
    .line 124
    invoke-virtual {v0, v1}, LI6/a;->b(I)V

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 132
    .line 133
    const/4 v2, 0x0

    .line 134
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method private c4(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 12
    .line 13
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 27
    .line 28
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 34
    .line 35
    invoke-virtual {p1}, LP6/A;->show()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f0d025f

    .line 44
    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const v1, 0x7f0a06b6

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Landroid/widget/ProgressBar;

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 65
    .line 66
    .line 67
    new-instance v1, LP6/A;

    .line 68
    .line 69
    const v2, 0x7f140154

    .line 70
    .line 71
    .line 72
    const/4 v3, 0x1

    .line 73
    invoke-direct {v1, p0, v2, v3}, LP6/A;-><init>(Landroid/content/Context;IZ)V

    .line 74
    .line 75
    .line 76
    iput-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 83
    .line 84
    iget-object v1, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 85
    .line 86
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 90
    .line 91
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 95
    .line 96
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$f;

    .line 97
    .line 98
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$f;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->p:LP6/A;

    .line 105
    .line 106
    invoke-virtual {p1}, LP6/A;->show()V

    .line 107
    .line 108
    .line 109
    :goto_0
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/Activity/MainMusicActivity$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->o:Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/MainMusicActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/MainMusicActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->n:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->n:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public final N3()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0;->z:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, v1, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->b:Lcom/jeremyfeinstein/slidingmenu/lib/CustomViewAbove;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {v1, v2, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/CustomViewAbove;->t(II)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public O0()Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    return-object v0
.end method

.method public final P3()V
    .locals 4

    .line 1
    :try_start_0
    const-class v0, Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    const-string v1, "j"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LI6/a;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Landroid/view/animation/LinearInterpolator;

    .line 22
    .line 23
    invoke-direct {v3}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v2, v3}, LI6/a;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->d:LI6/a;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 32
    .line 33
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    :catch_0
    return-void
.end method

.method public Q3()Landroid/widget/ImageView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object v0
.end method

.method public final S3()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ISFIRSTSETDRIVEMODE"

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v0, v1, v3, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isTablet(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, v1, v3, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final T3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Lcom/hiby/music/sdk/util/DspUtil;->getSavePath(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspChainLoad(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final U3()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HibyMusic_Login_email"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v3, "HibyMusic_Login_token"

    .line 18
    .line 19
    invoke-virtual {v1, v3, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/Activity/MainMusicActivity$a;

    .line 36
    .line 37
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$a;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-static {p0, v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->getUserInfo(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final Y3(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->g:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$c;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Z3()V
    .locals 4

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->f:LS7/c;

    .line 8
    .line 9
    const-string v3, "drawable://2131230884"

    .line 10
    .line 11
    invoke-virtual {v0, v3, v1, v2}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public a4()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->l:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 33
    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->f:LS7/c;

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 43
    .line 44
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/lang/String;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    if-eqz v1, :cond_2

    .line 52
    .line 53
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v2, "audio-meta-file://"

    .line 59
    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const-string v0, ""

    .line 74
    .line 75
    :goto_0
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 80
    .line 81
    iget-object v3, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->f:LS7/c;

    .line 82
    .line 83
    iget-object v4, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->t:Lcom/auraudio/music/Activity/MainMusicActivity$m;

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2, v3, v4}, LS7/e;->t(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->m:Z

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->m:Z

    .line 94
    .line 95
    const-wide/16 v0, 0x0

    .line 96
    .line 97
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->Y3(J)V

    .line 98
    .line 99
    .line 100
    :cond_4
    return-void
.end method

.method public b4(Lcom/auraudio/music/Activity/MainMusicActivity$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->o:Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 2
    .line 3
    return-void
.end method

.method public final d4()V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "IS_SHOWPROTOCOL"

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v0, v2, v1, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, LP6/A;

    .line 27
    .line 28
    const v2, 0x7f140154

    .line 29
    .line 30
    .line 31
    invoke-direct {v1, p0, v2}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const v4, 0x7f130556

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const v5, 0x7f130557

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 57
    .line 58
    .line 59
    iget-object v3, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    const/high16 v7, 0x41700000    # 15.0f

    .line 70
    .line 71
    invoke-static {v6, v7}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    int-to-float v6, v6

    .line 76
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/GetSize;->px2dip(Landroid/content/Context;F)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    int-to-float v5, v5

    .line 81
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 82
    .line 83
    .line 84
    iget-object v3, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    new-instance v3, Landroid/widget/TextView;

    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-direct {v3, v4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 96
    .line 97
    .line 98
    new-instance v4, Landroid/widget/RelativeLayout$LayoutParams;

    .line 99
    .line 100
    const/4 v5, -0x1

    .line 101
    const/4 v6, -0x2

    .line 102
    invoke-direct {v4, v5, v6}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    .line 107
    .line 108
    const/16 v4, 0x28

    .line 109
    .line 110
    const/16 v5, 0xa

    .line 111
    .line 112
    invoke-virtual {v3, v4, v5, v4, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 113
    .line 114
    .line 115
    const/high16 v4, 0x41600000    # 14.0f

    .line 116
    .line 117
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    const v4, 0x7f0603e2

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v3}, LP6/A;->p(Landroid/view/View;)V

    .line 138
    .line 139
    .line 140
    iget-object v2, v1, LP6/A;->c:Landroid/widget/TextView;

    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    const v4, 0x7f1307d7

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    iget-object v2, v1, LP6/A;->d:Landroid/widget/TextView;

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    const v4, 0x7f13046c

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    .line 171
    .line 172
    iget-object v2, v1, LP6/A;->c:Landroid/widget/TextView;

    .line 173
    .line 174
    new-instance v3, Lcom/auraudio/music/Activity/MainMusicActivity$d;

    .line 175
    .line 176
    invoke-direct {v3, p0, v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity$d;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;LP6/A;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 180
    .line 181
    .line 182
    iget-object v2, v1, LP6/A;->d:Landroid/widget/TextView;

    .line 183
    .line 184
    new-instance v3, Lcom/auraudio/music/Activity/MainMusicActivity$e;

    .line 185
    .line 186
    invoke-direct {v3, p0, v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity$e;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;LP6/A;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, LP6/A;->show()V

    .line 193
    .line 194
    .line 195
    :cond_0
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->N3()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public e4()V
    .locals 2

    .line 1
    const-string v0, "audio"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/media/AudioManager;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->r:Landroid/content/ComponentName;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->unregisterMediaButtonEventReceiver(Landroid/content/ComponentName;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/16 v0, 0x21

    .line 8
    .line 9
    if-ne p1, v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string p2, "/tree/primary"

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const p1, 0x7f130527

    .line 34
    .line 35
    .line 36
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/FileFitVersionTool;->getInstance()Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->getRequestContentProviderCallBack()Lcom/auraudio/music/Activity/MainMusicActivity$l;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1, p3}, Lcom/auraudio/music/Activity/MainMusicActivity$l;->createProvicerResult(Landroid/content/Intent;)V

    .line 49
    .line 50
    .line 51
    const p1, 0x7f1303fa

    .line 52
    .line 53
    .line 54
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void

    .line 58
    :cond_3
    invoke-static {p0, p1, p2, p3}, LE6/b;->y(Landroid/content/Context;IILandroid/content/Intent;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->addActivity(Landroid/app/Activity;)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {p1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sput-object p1, Lcom/auraudio/music/Activity/MainMusicActivity;->y:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    new-instance p1, Lcom/auraudio/music/Activity/MainMusicActivity$j;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$j;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->g:Landroid/os/Handler;

    .line 20
    .line 21
    const p1, 0x7f0d01f6

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 34
    .line 35
    const-string v1, "player null"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v0, 0x3

    .line 42
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setVolumeControlStream(I)V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->W3()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->u3()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->U3()V

    .line 52
    .line 53
    .line 54
    :goto_0
    if-eqz p1, :cond_1

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, LS7/e;->f()V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_1

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_1

    .line 88
    .line 89
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 94
    .line 95
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Ljava/lang/String;

    .line 100
    .line 101
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->a:Landroid/widget/ImageView;

    .line 102
    .line 103
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->f:LS7/c;

    .line 104
    .line 105
    invoke-virtual {v0, p1, v1, v2}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 106
    .line 107
    .line 108
    :cond_1
    new-instance p1, Landroid/content/IntentFilter;

    .line 109
    .line 110
    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v0, "scanfile_broadcast"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const-string v0, "viewpager_broadcast"

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    sget-object v0, LP6/F1;->J:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    sget-object v0, LP6/F1;->L:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string v0, "data_reset"

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->i:Lcom/auraudio/music/Activity/MainMusicActivity$i;

    .line 139
    .line 140
    if-nez v0, :cond_2

    .line 141
    .line 142
    new-instance v0, Lcom/auraudio/music/Activity/MainMusicActivity$i;

    .line 143
    .line 144
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$i;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 145
    .line 146
    .line 147
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->i:Lcom/auraudio/music/Activity/MainMusicActivity$i;

    .line 148
    .line 149
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->i:Lcom/auraudio/music/Activity/MainMusicActivity$i;

    .line 154
    .line 155
    invoke-virtual {v0, v1, p1}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 156
    .line 157
    .line 158
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->g:Landroid/os/Handler;

    .line 159
    .line 160
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->initTool(Landroid/content/Context;Landroid/os/Handler;)V

    .line 161
    .line 162
    .line 163
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    const-string v0, "SEAMLESSPLAY"

    .line 168
    .line 169
    const/4 v1, 0x1

    .line 170
    invoke-virtual {p1, v0, p0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seamless(Z)V

    .line 179
    .line 180
    .line 181
    new-instance p1, Landroid/content/Intent;

    .line 182
    .line 183
    const-class v0, Lcom/auraudio/music/Activity/MainMusicActivity$PlayService;

    .line 184
    .line 185
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 186
    .line 187
    .line 188
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->s:Landroid/content/Intent;

    .line 189
    .line 190
    invoke-virtual {p0, p1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    const-string v0, "UMENG_CHANNEL"

    .line 198
    .line 199
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/Util;->getAppMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    const-string v0, "GooglePlay"

    .line 204
    .line 205
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-eqz p1, :cond_3

    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->d4()V

    .line 212
    .line 213
    .line 214
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->T3()V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->S3()V

    .line 218
    .line 219
    .line 220
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->k:Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 221
    .line 222
    if-nez p1, :cond_4

    .line 223
    .line 224
    new-instance p1, Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 225
    .line 226
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$n;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 227
    .line 228
    .line 229
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->k:Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 230
    .line 231
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->k:Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 236
    .line 237
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 238
    .line 239
    .line 240
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->k:Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->s:Landroid/content/Intent;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->j:LP6/F1;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, LP6/F1;->H()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->i:Lcom/auraudio/music/Activity/MainMusicActivity$i;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->i:Lcom/auraudio/music/Activity/MainMusicActivity$i;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/MainMusicActivity;->e4()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->q:Lcom/auraudio/music/Activity/MainMusicActivity$o;

    .line 53
    .line 54
    :cond_2
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_3

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    sget p2, Lcom/auraudio/music/Activity/MainMusicActivity;->w:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-ne p1, p2, :cond_2

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->h:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->m()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object p1, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    sget-boolean p1, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 34
    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    sget-object p1, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/N0;->u1()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->d:LI6/a;

    .line 44
    .line 45
    const/16 p2, 0x64

    .line 46
    .line 47
    invoke-virtual {p1, p2}, LI6/a;->b(I)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 51
    .line 52
    sget p2, Lcom/auraudio/music/Activity/MainMusicActivity;->v:I

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return v0

    .line 58
    :cond_2
    invoke-virtual {p0, v0}, Landroid/app/Activity;->moveTaskToBack(Z)Z

    .line 59
    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    return p1

    .line 63
    :cond_3
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    return p1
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

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final u3()V
    .locals 2

    .line 1
    new-instance v0, LS7/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LT7/d;->e:LT7/d;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/MainMusicActivity$b;-><init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Landroid/os/Handler;

    .line 33
    .line 34
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity;->f:LS7/c;

    .line 46
    .line 47
    return-void
.end method
