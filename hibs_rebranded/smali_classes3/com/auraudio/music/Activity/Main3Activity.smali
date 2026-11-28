.class public Lcom/auraudio/music/Activity/Main3Activity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/F$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Main3Activity$p;,
        Lcom/auraudio/music/Activity/Main3Activity$q;,
        Lcom/auraudio/music/Activity/Main3Activity$l;,
        Lcom/auraudio/music/Activity/Main3Activity$n;,
        Lcom/auraudio/music/Activity/Main3Activity$k;,
        Lcom/auraudio/music/Activity/Main3Activity$m;,
        Lcom/auraudio/music/Activity/Main3Activity$v;,
        Lcom/auraudio/music/Activity/Main3Activity$o;,
        Lcom/auraudio/music/Activity/Main3Activity$u;,
        Lcom/auraudio/music/Activity/Main3Activity$r;,
        Lcom/auraudio/music/Activity/Main3Activity$t;,
        Lcom/auraudio/music/Activity/Main3Activity$s;
    }
.end annotation


# static fields
.field public static final h1:Lorg/apache/log4j/Logger;

.field public static final k1:I = 0xdd

.field public static final p1:I = 0x7

.field public static final q1:Ljava/lang/String; = "Main3Activity"


# instance fields
.field public C:Landroid/widget/FrameLayout;

.field public D:Landroid/widget/FrameLayout;

.field public E:Landroid/widget/RelativeLayout;

.field public H:Landroid/widget/ImageView;

.field public I:Landroid/widget/ImageView;

.field public K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public L:I

.field public M:Landroid/widget/RelativeLayout;

.field public O:Lcom/auraudio/music/Activity/Main3Activity$m;

.field public Q:Lcom/auraudio/music/Activity/Main3Activity$l;

.field public T:Z

.field public X:Ljava/lang/String;

.field public Y:Landroid/content/BroadcastReceiver;

.field public Z:Lcom/auraudio/music/Activity/Main3Activity$k;

.field public a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public b:Lcom/auraudio/music/ui/adapters3/v;

.field public b1:F

.field public c:Lcom/auraudio/music/ui/adapters3/v;

.field public d:Landroid/widget/ImageView;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/ImageView;

.field public g1:I

.field public h:Landroid/widget/ImageView;

.field public i:Landroid/widget/ImageView;

.field public j:Landroid/widget/ImageView;

.field public k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

.field public k0:Landroid/view/View;

.field public l:LP6/F1;

.field public m:Landroid/widget/RelativeLayout;

.field public n:Landroid/widget/ImageView;

.field public o:Lcom/auraudio/music/widget/m;

.field public p:Z

.field public q:[I

.field public r:Lt5/F;

.field public s:Lcom/auraudio/music/Activity/Main3Activity$q;

.field public t:Lcom/auraudio/music/Activity/Main3Activity$n;

.field public u:Landroid/os/Handler;

.field public v:LP6/A;

.field public w:Landroid/widget/LinearLayout;

.field public x:I

.field public y:J

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Activity/Main3Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Activity/Main3Activity;->h1:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->p:Z

    .line 6
    .line 7
    const/16 v1, 0xb

    .line 8
    .line 9
    new-array v1, v1, [I

    .line 10
    .line 11
    fill-array-data v1, :array_0

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->q:[I

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->x:I

    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    iput-wide v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->y:J

    .line 21
    .line 22
    iput-wide v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->z:J

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->T:Z

    .line 26
    .line 27
    const-string v0, "def"

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->X:Ljava/lang/String;

    .line 30
    .line 31
    new-instance v0, Lcom/auraudio/music/Activity/Main3Activity$d;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Main3Activity$d;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->Y:Landroid/content/BroadcastReceiver;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    iput v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->b1:F

    .line 40
    .line 41
    const/4 v0, -0x1

    .line 42
    iput v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 43
    .line 44
    return-void

    .line 45
    :array_0
    .array-data 4
        0x7f080094
        0x7f080095
        0x7f080097
        0x7f080098
        0x7f080099
        0x7f08009a
        0x7f08009b
        0x7f08009c
        0x7f08009d
        0x7f08009e
        0x7f080096
    .end array-data
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Main3Activity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->A4(Z)V

    return-void
.end method

.method public static synthetic B3()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/Activity/Main3Activity;->z4()V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->t4()V

    return-void
.end method

.method private C4(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/qr/QR;->getInstance()Lcom/auraudio/music/qr/QR;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/qr/QR;->onDecode(Lcom/auraudio/music/Activity/BaseActivity;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->v4()V

    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Main3Activity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->C4(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->P4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/Main3Activity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->n:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/Main3Activity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->p:Z

    .line 2
    .line 3
    return p0
.end method

.method private H4()V
    .locals 3

    .line 1
    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2, v0, v2, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/Main3Activity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->p:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/Main3Activity;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->q:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/Main3Activity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->I4(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/Main3Activity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/Main3Activity;)LP6/F1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/Main3Activity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->U4(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/Main3Activity;)Lt5/F;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/Main3Activity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/Main3Activity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->M4(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/Main3Activity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Main3Activity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->G4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->V3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private d4()I
    .locals 5

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    sget-object v2, Lcom/auraudio/music/Activity/Main3Activity;->h1:Lorg/apache/log4j/Logger;

    .line 26
    .line 27
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v4, "width="

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v4, " height="

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    :cond_0
    return v1
.end method

.method private f4()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isTranslucentStatusBar:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x17

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    const/16 v0, 0xa

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const v2, 0x7f0a03a4

    .line 20
    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const v1, 0x7f0d0048

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const v1, 0x7f0d0046

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const v1, 0x7f0a01e0

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;I)V

    .line 66
    .line 67
    .line 68
    :goto_1
    const v0, 0x7f0a09f6

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->j4()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->m4()V

    .line 83
    .line 84
    .line 85
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->initBottomPlayBar()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->i4()V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->u:Landroid/os/Handler;

    .line 92
    .line 93
    if-nez v0, :cond_3

    .line 94
    .line 95
    new-instance v0, Lcom/auraudio/music/Activity/Main3Activity$p;

    .line 96
    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-direct {v0, v1}, Lcom/auraudio/music/Activity/Main3Activity$p;-><init>(Lcom/auraudio/music/Activity/Main3Activity$b;)V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->u:Landroid/os/Handler;

    .line 102
    .line 103
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 104
    .line 105
    if-nez v0, :cond_4

    .line 106
    .line 107
    new-instance v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 108
    .line 109
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 113
    .line 114
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 115
    .line 116
    invoke-interface {v0, p0, p0}, Lt5/F;->getView(Lt5/F$a;Landroid/app/Activity;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->o4()V

    .line 120
    .line 121
    .line 122
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->n4()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->p4()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->g4()V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_5

    .line 142
    .line 143
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 144
    .line 145
    if-eqz v0, :cond_5

    .line 146
    .line 147
    const/16 v1, 0x8

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 150
    .line 151
    .line 152
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->registerBroadcast()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->k4()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->h4()V

    .line 159
    .line 160
    .line 161
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->registerEventBus()V

    .line 162
    .line 163
    .line 164
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    new-instance v2, Lcom/auraudio/music/Activity/k2;

    .line 173
    .line 174
    invoke-direct {v2}, Lcom/auraudio/music/Activity/k2;-><init>()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer;->initRender(ZLcom/hiby/music/sdk/MediaPlayer$RenderInitListener;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->l4()V

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->o:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01c8

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->o:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    const v0, 0x7f0a01f0

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_0

    .line 56
    .line 57
    const/high16 v2, 0x42700000    # 60.0f

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 v2, 0x0

    .line 61
    :goto_0
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    iget v3, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 66
    .line 67
    if-eq v3, v2, :cond_1

    .line 68
    .line 69
    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    :goto_1
    return-void
.end method

.method private registerEventBus()V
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

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->o:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->o:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Main3Activity;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->B4(Landroid/content/Intent;)V

    return-void
.end method

.method public static synthetic u4()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setHibySpdifDevice()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private unregisterEventBus()V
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

.method public static synthetic v3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->x4()V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->s4()V

    return-void
.end method

.method public static synthetic x3()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/Activity/Main3Activity;->u4()V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Main3Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->w4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->y4()V

    return-void
.end method

.method public static synthetic z4()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->closeAllActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic A4(Z)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const v0, 0x7f0a01f0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/high16 p1, 0x42700000    # 60.0f

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    :goto_0
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 34
    .line 35
    if-eq v2, p1, :cond_2

    .line 36
    .line 37
    iput p1, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_1
    return-void
.end method

.method public final synthetic B4(Landroid/content/Intent;)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public C1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {v0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setTouchModeAbove(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    invoke-virtual {v0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setTouchModeAbove(I)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public final D4()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.change.android.tip"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Z:Lcom/auraudio/music/Activity/Main3Activity$k;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/Activity/Main3Activity$k;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Main3Activity$k;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Z:Lcom/auraudio/music/Activity/Main3Activity$k;

    .line 28
    .line 29
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Z:Lcom/auraudio/music/Activity/Main3Activity$k;

    .line 30
    .line 31
    invoke-static {p0, v1, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public E1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/Main3Activity$v;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v1, p0, v2, v3}, Lcom/auraudio/music/Activity/Main3Activity$v;-><init>(Lcom/auraudio/music/Activity/Main3Activity;ZLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final E4(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 13
    .line 14
    check-cast v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->onRecreateContentView()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->removeBottomPlayBar()V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, LI2/l;->n()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 44
    .line 45
    :cond_1
    const/4 v0, -0x1

    .line 46
    iput v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 47
    .line 48
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 52
    .line 53
    iput v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->L:I

    .line 54
    .line 55
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->f4()V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Main3Activity;->W0(I)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0, p1}, LP6/F1;->y(Landroid/content/res/Configuration;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    const p1, 0x7f0603c6

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    iput p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    const p1, 0x7f0603d6

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iput p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 93
    .line 94
    :goto_0
    const/4 p1, 0x1

    .line 95
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/Util;->updateNavigationBar(Landroid/app/Activity;Z)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final F4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/F1;->z()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final G4()V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "com.auraudio.music.Activity.SettingActivity.HibyLink_DisConnect_Filter"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final I4(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 2
    .line 3
    const-wide/16 v1, 0x2710

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 14
    .line 15
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 29
    .line 30
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 42
    .line 43
    invoke-virtual {p1, v1, v2}, LP6/A;->Q(J)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const v3, 0x7f0d025f

    .line 52
    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-virtual {v0, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const v3, 0x7f0a06b6

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Landroid/widget/ProgressBar;

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4, v3}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 73
    .line 74
    .line 75
    new-instance v3, LP6/A;

    .line 76
    .line 77
    const v4, 0x7f140154

    .line 78
    .line 79
    .line 80
    const/16 v5, 0x5f

    .line 81
    .line 82
    invoke-direct {v3, p0, v4, v5}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 83
    .line 84
    .line 85
    iput-object v3, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    invoke-virtual {v3, v4}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 92
    .line 93
    iget-object v3, v3, LP6/A;->f:Landroid/widget/TextView;

    .line 94
    .line 95
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 99
    .line 100
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 104
    .line 105
    new-instance v0, Lcom/auraudio/music/Activity/Main3Activity$i;

    .line 106
    .line 107
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Main3Activity$i;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_2

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->v:LP6/A;

    .line 120
    .line 121
    invoke-virtual {p1, v1, v2}, LP6/A;->Q(J)V

    .line 122
    .line 123
    .line 124
    :cond_2
    :goto_0
    return-void
.end method

.method public final J4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->Z:Lcom/auraudio/music/Activity/Main3Activity$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->Z:Lcom/auraudio/music/Activity/Main3Activity$k;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final K4(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->H:Landroid/widget/ImageView;

    .line 8
    .line 9
    const v2, 0x7f08012d

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->H:Landroid/widget/ImageView;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->H:Landroid/widget/ImageView;

    .line 27
    .line 28
    const v2, 0x7f0803ba

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->H:Landroid/widget/ImageView;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 42
    .line 43
    invoke-interface {v0, p1}, Lt5/F;->updataAlbumBackground(Z)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public L4(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->I:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_1
    const/4 p1, 0x4

    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final M4(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->D:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->d4()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    int-to-float v2, v2

    .line 17
    const v3, 0x3f4ccccd    # 0.8f

    .line 18
    .line 19
    .line 20
    mul-float v2, v2, v3

    .line 21
    .line 22
    float-to-int v2, v2

    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->e4()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->b4()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    sub-int/2addr v3, v4

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    iput v3, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    if-ge v1, v2, :cond_2

    .line 38
    .line 39
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iput v3, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->D:Landroid/widget/FrameLayout;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    .line 48
    .line 49
    iget p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 50
    .line 51
    if-ne p1, v2, :cond_3

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 p1, 0x0

    .line 56
    :goto_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->K4(Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final N4(I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->r4(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->S4(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->q4(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->Q4(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    const v0, 0x7f0603d7

    .line 23
    .line 24
    .line 25
    if-eqz p1, :cond_4

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    if-eq p1, v1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->e:Landroid/widget/ImageView;

    .line 38
    .line 39
    const v0, 0x7f080507

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->e:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_4
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->d:Landroid/widget/ImageView;

    .line 63
    .line 64
    const v0, 0x7f080500

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->d:Landroid/widget/ImageView;

    .line 76
    .line 77
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void
.end method

.method public final O4(I)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->r4(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/Main3Activity;->S4(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->q4(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->Q4(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    const v2, 0x7f0603d8

    .line 24
    .line 25
    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    if-eq p1, v1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->e:Landroid/widget/ImageView;

    .line 38
    .line 39
    const v0, 0x7f080508

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->e:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->e:Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->d:Landroid/widget/ImageView;

    .line 72
    .line 73
    const v0, 0x7f080501

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->d:Landroid/widget/ImageView;

    .line 85
    .line 86
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 87
    .line 88
    .line 89
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->d:Landroid/widget/ImageView;

    .line 94
    .line 95
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 96
    .line 97
    .line 98
    :goto_0
    return-void
.end method

.method public OnEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->r:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->s:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    invoke-interface {p1}, Lt5/F;->onClickHibyLinkButton()V

    goto :goto_0

    .line 6
    :cond_1
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v0, LH4/D;->t:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    invoke-interface {p1}, Lt5/F;->onClickLocalMusicButton()V

    :cond_2
    :goto_0
    return-void
.end method

.method public OnEvent(Ln5/b;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->ASYNC:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    invoke-virtual {p1}, Ln5/b;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "album"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p1}, Ln5/b;->c()Z

    move-result v0

    const-string v1, "id"

    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Landroid/content/Intent;

    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 11
    invoke-virtual {p1}, Ln5/b;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Landroid/content/Intent;

    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    invoke-virtual {p1}, Ln5/b;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 14
    :goto_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 15
    :cond_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public final P4()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    const v3, 0x7f0603d8

    .line 21
    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 32
    .line 33
    const v1, 0x7f0804ff

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 45
    .line 46
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_4

    .line 68
    .line 69
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 87
    .line 88
    const v1, 0x7f0804fd

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 100
    .line 101
    const v2, 0x7f0603d7

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 115
    .line 116
    const v1, 0x7f0804fe

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 128
    .line 129
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 137
    .line 138
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 139
    .line 140
    .line 141
    :goto_1
    return-void
.end method

.method public final Q4(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const v2, 0x7f0603d8

    .line 9
    .line 10
    .line 11
    if-ne p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 20
    .line 21
    const v0, 0x7f0804ff

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 33
    .line 34
    invoke-virtual {p1, v0, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 42
    .line 43
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_4

    .line 56
    .line 57
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 75
    .line 76
    const v0, 0x7f0804fd

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 88
    .line 89
    const v1, 0x7f0603d7

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_5

    .line 101
    .line 102
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 103
    .line 104
    const v0, 0x7f0804fe

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 116
    .line 117
    invoke-virtual {p1, v0, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 125
    .line 126
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 127
    .line 128
    .line 129
    :goto_1
    return-void
.end method

.method public final R2(Ljava/lang/String;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    sparse-switch v0, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :sswitch_0
    const-string v0, "SHORTCUT_QRSCAN"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :sswitch_1
    const-string v0, "SHORTCUT_ONLINE"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v1, 0x3

    .line 37
    goto :goto_0

    .line 38
    :sswitch_2
    const-string v0, "SHORTCUT_LOCAL"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const/4 v1, 0x2

    .line 48
    goto :goto_0

    .line 49
    :sswitch_3
    const-string v0, "reinit"

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_4

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    const/4 v1, 0x1

    .line 59
    goto :goto_0

    .line 60
    :sswitch_4
    const-string v0, "SHORTCUT_PLAY"

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_5

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_5
    const/4 v1, 0x0

    .line 70
    :goto_0
    const-wide/16 v2, 0x32

    .line 71
    .line 72
    packed-switch v1, :pswitch_data_0

    .line 73
    .line 74
    .line 75
    goto/16 :goto_1

    .line 76
    .line 77
    :pswitch_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v0, Lcom/auraudio/music/Activity/o2;

    .line 86
    .line 87
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/o2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 94
    .line 95
    instance-of v0, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 96
    .line 97
    if-eqz v0, :cond_8

    .line 98
    .line 99
    check-cast p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->cancelInitDriveMode()V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance v0, Lcom/auraudio/music/Activity/n2;

    .line 114
    .line 115
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/n2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 122
    .line 123
    instance-of v0, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 124
    .line 125
    if-eqz v0, :cond_8

    .line 126
    .line 127
    check-cast p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->cancelInitDriveMode()V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 134
    .line 135
    if-eqz p1, :cond_6

    .line 136
    .line 137
    invoke-interface {p1}, Lt5/F;->onClickLocalMusicButton()V

    .line 138
    .line 139
    .line 140
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 141
    .line 142
    instance-of v0, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 143
    .line 144
    if-eqz v0, :cond_8

    .line 145
    .line 146
    check-cast p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->cancelInitDriveMode()V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :pswitch_3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->E4(Landroid/content/res/Configuration;)V

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :pswitch_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    if-eqz p1, :cond_7

    .line 173
    .line 174
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->o:Lcom/auraudio/music/widget/m;

    .line 175
    .line 176
    if-eqz p1, :cond_7

    .line 177
    .line 178
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->k0()V

    .line 179
    .line 180
    .line 181
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 182
    .line 183
    instance-of v0, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 184
    .line 185
    if-eqz v0, :cond_8

    .line 186
    .line 187
    check-cast p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->cancelInitDriveMode()V

    .line 190
    .line 191
    .line 192
    :cond_8
    :goto_1
    return-void

    .line 193
    :sswitch_data_0
    .sparse-switch
        -0x53e8d473 -> :sswitch_4
        -0x37b6de3d -> :sswitch_3
        -0x2968b5ee -> :sswitch_2
        0x166a06c -> :sswitch_1
        0x50bc637 -> :sswitch_0
    .end sparse-switch

    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final R4()V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->X:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->X:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isDarkStatusText(Landroid/app/Activity;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/StatusBarUtil;->setStatusTextColor(ZLandroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isDarkStatusText(Landroid/app/Activity;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {p0, v0, v2}, Lcom/auraudio/music/tools/Util;->translucentStatusbar(Landroid/app/Activity;ZZ)Z

    .line 28
    .line 29
    .line 30
    iget v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Main3Activity;->O4(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->T4()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->o:Lcom/auraudio/music/widget/m;

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->F0()V

    .line 43
    .line 44
    .line 45
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, Lcom/auraudio/music/skinloader/a;->p()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 70
    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/Util;->updateNavigationBar(Landroid/app/Activity;Z)V

    .line 74
    .line 75
    .line 76
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_2

    .line 81
    .line 82
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isDarkStatusText(Landroid/app/Activity;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/StatusBarUtil;->setStatusTextColor(ZLandroid/app/Activity;)V

    .line 87
    .line 88
    .line 89
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isDarkStatusText(Landroid/app/Activity;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-static {p0, v0, v2}, Lcom/auraudio/music/tools/Util;->translucentStatusbar(Landroid/app/Activity;ZZ)Z

    .line 94
    .line 95
    .line 96
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_7

    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_3

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    const/4 v3, 0x2

    .line 120
    if-eqz v1, :cond_5

    .line 121
    .line 122
    iget v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 123
    .line 124
    if-ne v0, v3, :cond_4

    .line 125
    .line 126
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 131
    .line 132
    const v3, 0x7f08050a

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 136
    .line 137
    .line 138
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 143
    .line 144
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_4
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 153
    .line 154
    const v2, 0x7f080509

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_7

    .line 166
    .line 167
    iget v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 168
    .line 169
    if-ne v0, v3, :cond_6

    .line 170
    .line 171
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 176
    .line 177
    const v3, 0x7f080503

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 181
    .line 182
    .line 183
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 188
    .line 189
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 190
    .line 191
    .line 192
    goto :goto_0

    .line 193
    :cond_6
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 198
    .line 199
    const v2, 0x7f080502

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 203
    .line 204
    .line 205
    :cond_7
    :goto_0
    return-void
.end method

.method public final S4(Z)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const v1, 0x7f08050a

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const v1, 0x7f080509

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    const v1, 0x7f080503

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const v1, 0x7f080502

    .line 43
    .line 44
    .line 45
    :goto_1
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 46
    .line 47
    .line 48
    :goto_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 53
    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    const v2, 0x7f0603d8

    .line 57
    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    const v2, 0x7f0603d7

    .line 61
    .line 62
    .line 63
    :goto_3
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 64
    .line 65
    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 76
    .line 77
    .line 78
    :cond_4
    return-void
.end method

.method public final T4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->X:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "custom"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/F1;->L()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public U3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->t(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final U4(Z)V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 9
    .line 10
    xor-int/lit8 v1, p1, 0x1

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setPagingEnabled(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 26
    .line 27
    xor-int/lit8 v1, p1, 0x1

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setPagingEnabled(Z)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->H:Landroid/widget/ImageView;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->I:Landroid/widget/ImageView;

    .line 43
    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    xor-int/lit8 v1, p1, 0x1

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->I:Landroid/widget/ImageView;

    .line 52
    .line 53
    xor-int/lit8 p1, p1, 0x1

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public V1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final V3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/Main3Activity$v;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const v3, 0x7f130301

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v1, p0, v3, v2}, Lcom/auraudio/music/Activity/Main3Activity$v;-><init>(Lcom/auraudio/music/Activity/Main3Activity;ZLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    new-instance v0, Ljava/lang/Thread;

    .line 24
    .line 25
    new-instance v1, Lcom/auraudio/music/Activity/Main3Activity$h;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Main3Activity$h;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public W0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Main3Activity;->N4(I)V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->O4(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final W3()Landroid/graphics/drawable/Drawable;
    .locals 5

    .line 1
    const v0, 0x7f08046c

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x3

    .line 17
    if-ne v2, v1, :cond_0

    .line 18
    .line 19
    instance-of v1, v0, Landroid/graphics/drawable/GradientDrawable;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    check-cast v1, Landroid/graphics/drawable/GradientDrawable;

    .line 25
    .line 26
    const-string v2, "#00666666"

    .line 27
    .line 28
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const-string v3, "#11666666"

    .line 33
    .line 34
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const-string v4, "#33666666"

    .line 39
    .line 40
    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    filled-new-array {v2, v3, v4}, [I

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColors([I)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-object v0
.end method

.method public X1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->j:Landroid/widget/ImageView;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LP6/F1;->R(Landroid/widget/ImageView;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final X3()V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->createShortcuts(Landroid/app/Activity;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    :goto_0
    return-void
.end method

.method public final Y3()V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->removeBottomPlayBar()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public Z1(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->L4(Z)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->M4(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final Z3()V
    .locals 9

    .line 1
    const v0, 0x7f130550

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->x:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    add-int/2addr v2, v3

    .line 13
    iput v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->x:I

    .line 14
    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    iput-wide v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->y:J

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    if-ne v2, v3, :cond_3

    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 31
    .line 32
    .line 33
    move-result-wide v2

    .line 34
    iput-wide v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->z:J

    .line 35
    .line 36
    iget-wide v4, p0, Lcom/auraudio/music/Activity/Main3Activity;->y:J

    .line 37
    .line 38
    sub-long/2addr v2, v4

    .line 39
    const-wide/32 v4, 0xf4240

    .line 40
    .line 41
    .line 42
    div-long/2addr v2, v4

    .line 43
    const-wide/16 v4, 0x7d0

    .line 44
    .line 45
    const-wide/16 v6, 0x0

    .line 46
    .line 47
    cmp-long v8, v2, v4

    .line 48
    .line 49
    if-lez v8, :cond_1

    .line 50
    .line 51
    iput v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->x:I

    .line 52
    .line 53
    iput-wide v6, p0, Lcom/auraudio/music/Activity/Main3Activity;->y:J

    .line 54
    .line 55
    iput-wide v6, p0, Lcom/auraudio/music/Activity/Main3Activity;->z:J

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->disconnect()Z

    .line 69
    .line 70
    .line 71
    :cond_2
    new-instance v2, Lcom/auraudio/music/Activity/Main3Activity$j;

    .line 72
    .line 73
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Main3Activity$j;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 74
    .line 75
    .line 76
    new-instance v3, Ljava/util/Timer;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/util/Timer;-><init>()V

    .line 79
    .line 80
    .line 81
    const-wide/16 v4, 0x1f4

    .line 82
    .line 83
    invoke-virtual {v3, v2, v4, v5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/widget/Toast;->cancel()V

    .line 87
    .line 88
    .line 89
    const v0, 0x7f1302f5

    .line 90
    .line 91
    .line 92
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 93
    .line 94
    .line 95
    iput v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->x:I

    .line 96
    .line 97
    iput-wide v6, p0, Lcom/auraudio/music/Activity/Main3Activity;->y:J

    .line 98
    .line 99
    iput-wide v6, p0, Lcom/auraudio/music/Activity/Main3Activity;->z:J

    .line 100
    .line 101
    :cond_3
    :goto_0
    return-void
.end method

.method public final a4(I)Landroidx/fragment/app/Fragment;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->b:Lcom/auraudio/music/ui/adapters3/v;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-ltz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/v;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lt p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->b:Lcom/auraudio/music/ui/adapters3/v;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/v;->getItem(I)Landroidx/fragment/app/Fragment;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public final b4()I
    .locals 4

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const-string v0, "Main3Activity"

    .line 32
    .line 33
    const-string v1, "checkIsHarmonyCar() getPlayViewSize to 0"

    .line 34
    .line 35
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    return v0

    .line 40
    :cond_0
    int-to-float v2, v1

    .line 41
    int-to-float v3, v0

    .line 42
    div-float/2addr v2, v3

    .line 43
    const/high16 v3, 0x40000000    # 2.0f

    .line 44
    .line 45
    cmpg-float v2, v2, v3

    .line 46
    .line 47
    if-gez v2, :cond_1

    .line 48
    .line 49
    div-int/lit8 v1, v1, 0x2

    .line 50
    .line 51
    return v1

    .line 52
    :cond_1
    return v0
.end method

.method public final c4()F
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->d4()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    int-to-float v0, v0

    .line 12
    const v1, 0x3ea8f5c3    # 0.33f

    .line 13
    .line 14
    .line 15
    :goto_0
    mul-float v0, v0, v1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    int-to-float v0, v0

    .line 25
    const v1, 0x3e99999a    # 0.3f

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    int-to-float v0, v0

    .line 36
    const v1, 0x3f4ccccd    # 0.8f

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    int-to-float v0, v0

    .line 41
    const v1, 0x3f333333    # 0.7f

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :goto_1
    return v0
.end method

.method public final e4()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getWindowManager()Landroid/view/WindowManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public f1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->R4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g4()V
    .locals 3

    .line 1
    const v0, 0x7f0a09f7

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 20
    .line 21
    invoke-interface {v0}, Lt5/F;->getPlayViewDatas()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/auraudio/music/ui/adapters3/v;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-direct {v1, v2, v0}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->c:Lcom/auraudio/music/ui/adapters3/v;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h4()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->N3(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final i4()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongViewCast"
        }
    .end annotation

    .line 1
    const v0, 0x7f0a01f7

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 18
    .line 19
    invoke-virtual {v1, p0, v0, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initFootButtonSelectorListener(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final j4()V
    .locals 2

    .line 1
    const v0, 0x7f0a0522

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->j:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a01ff

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k0:Landroid/view/View;

    .line 20
    .line 21
    const v0, 0x7f0a0521

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/ImageView;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->d:Landroid/widget/ImageView;

    .line 31
    .line 32
    const v0, 0x7f0a0520

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/widget/ImageView;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->e:Landroid/widget/ImageView;

    .line 42
    .line 43
    const v0, 0x7f0a0523

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroid/widget/ImageView;

    .line 51
    .line 52
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 53
    .line 54
    const v0, 0x7f0a051f

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroid/widget/ImageView;

    .line 62
    .line 63
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->f:Landroid/widget/ImageView;

    .line 64
    .line 65
    const v0, 0x7f0a0524

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroid/widget/ImageView;

    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->i:Landroid/widget/ImageView;

    .line 75
    .line 76
    const v0, 0x7f0a051d

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 84
    .line 85
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->m:Landroid/widget/RelativeLayout;

    .line 86
    .line 87
    const v0, 0x7f0a051e

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Landroid/widget/ImageView;

    .line 95
    .line 96
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->n:Landroid/widget/ImageView;

    .line 97
    .line 98
    const/16 v1, 0x8

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    const v0, 0x7f0a0525

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Landroid/widget/ImageView;

    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g:Landroid/widget/ImageView;

    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 115
    .line 116
    if-nez v0, :cond_0

    .line 117
    .line 118
    new-instance v0, Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 119
    .line 120
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Main3Activity$l;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 121
    .line 122
    .line 123
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 124
    .line 125
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->O:Lcom/auraudio/music/Activity/Main3Activity$m;

    .line 126
    .line 127
    if-nez v0, :cond_1

    .line 128
    .line 129
    new-instance v0, Lcom/auraudio/music/Activity/Main3Activity$m;

    .line 130
    .line 131
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Main3Activity$m;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 132
    .line 133
    .line 134
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->O:Lcom/auraudio/music/Activity/Main3Activity$m;

    .line 135
    .line 136
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkServer()Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_2

    .line 141
    .line 142
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkClient()Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_2

    .line 147
    .line 148
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->m:Landroid/widget/RelativeLayout;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 151
    .line 152
    .line 153
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k0:Landroid/view/View;

    .line 154
    .line 155
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->d:Landroid/widget/ImageView;

    .line 161
    .line 162
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->e:Landroid/widget/ImageView;

    .line 168
    .line 169
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 175
    .line 176
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 177
    .line 178
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 182
    .line 183
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->O:Lcom/auraudio/music/Activity/Main3Activity$m;

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 186
    .line 187
    .line 188
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->m:Landroid/widget/RelativeLayout;

    .line 189
    .line 190
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 191
    .line 192
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->i:Landroid/widget/ImageView;

    .line 196
    .line 197
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->g:Landroid/widget/ImageView;

    .line 203
    .line 204
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 205
    .line 206
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->X1()V

    .line 210
    .line 211
    .line 212
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-nez v0, :cond_3

    .line 217
    .line 218
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-nez v0, :cond_3

    .line 223
    .line 224
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasTidalMusic()Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-nez v0, :cond_3

    .line 229
    .line 230
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasQobuzMusic()Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_4

    .line 235
    .line 236
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->h:Landroid/widget/ImageView;

    .line 237
    .line 238
    const/4 v1, 0x0

    .line 239
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 240
    .line 241
    .line 242
    :cond_4
    return-void
.end method

.method public final k4()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Main3Activity$q;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->u:Landroid/os/Handler;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/Activity/m2;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/m2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 26
    .line 27
    .line 28
    const-wide/16 v2, 0x3e8

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final l4()V
    .locals 2

    .line 1
    const v0, 0x7f0a045c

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
    if-eqz v0, :cond_1

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/j2;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/j2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/CameraUtil;->hasCamera()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/16 v1, 0x8

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/auraudio/music/Activity/Main3Activity$c;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Main3Activity$c;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/qr/QrManager;->setOnDecodeCallback(Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public final m4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setMode(I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setTouchModeAbove(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->W3()Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setShadowDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 42
    .line 43
    const v2, 0x3eb33333    # 0.35f

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setFadeDegree(F)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 50
    .line 51
    const v2, 0x7f070412

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindOffsetRes(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->c4()F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->b1:F

    .line 62
    .line 63
    iget-object v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 64
    .line 65
    float-to-int v0, v0

    .line 66
    invoke-virtual {v2, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindWidth(I)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 70
    .line 71
    invoke-virtual {v0, p0, v1, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->f(Landroid/app/Activity;IZ)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 75
    .line 76
    if-nez v0, :cond_1

    .line 77
    .line 78
    new-instance v0, LP6/F1;

    .line 79
    .line 80
    invoke-direct {v0, p0}, LP6/F1;-><init>(Landroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 84
    .line 85
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 86
    .line 87
    new-instance v2, Lcom/auraudio/music/Activity/Main3Activity$e;

    .line 88
    .line 89
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Main3Activity$e;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v2}, LP6/F1;->C(LP6/F1$t;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 96
    .line 97
    iget-object v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 98
    .line 99
    invoke-virtual {v2}, LP6/F1;->r()Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setMenu(Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 107
    .line 108
    new-instance v2, Lcom/auraudio/music/Activity/Main3Activity$f;

    .line 109
    .line 110
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Main3Activity$f;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnOpenListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$g;)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 117
    .line 118
    new-instance v2, Lcom/auraudio/music/Activity/g2;

    .line 119
    .line 120
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/g2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnOpenedListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$h;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 127
    .line 128
    new-instance v2, Lcom/auraudio/music/Activity/h2;

    .line 129
    .line 130
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/h2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnClosedListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$e;)V

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 137
    .line 138
    new-instance v2, Lcom/auraudio/music/Activity/Main3Activity$g;

    .line 139
    .line 140
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Main3Activity$g;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnCloseListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$d;)V

    .line 144
    .line 145
    .line 146
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 147
    .line 148
    new-instance v2, Lcom/auraudio/music/Activity/i2;

    .line 149
    .line 150
    invoke-direct {v2}, Lcom/auraudio/music/Activity/i2;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnErrorListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$f;)V

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-nez v0, :cond_2

    .line 161
    .line 162
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-eqz v0, :cond_3

    .line 167
    .line 168
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setContentTouchable(Z)V

    .line 171
    .line 172
    .line 173
    :cond_3
    return-void
.end method

.method public final n4()V
    .locals 2

    .line 1
    const v0, 0x7f0a01cf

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->D:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    const v0, 0x7f0a06e5

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->E:Landroid/widget/RelativeLayout;

    .line 22
    .line 23
    const v0, 0x7f0a0194

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/ImageView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->H:Landroid/widget/ImageView;

    .line 33
    .line 34
    const v0, 0x7f0a0195

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/ImageView;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->I:Landroid/widget/ImageView;

    .line 44
    .line 45
    const v0, 0x7f0a01ce

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/FrameLayout;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->C:Landroid/widget/FrameLayout;

    .line 55
    .line 56
    const v0, 0x7f0a037a

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->M:Landroid/widget/RelativeLayout;

    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->H:Landroid/widget/ImageView;

    .line 68
    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->I:Landroid/widget/ImageView;

    .line 77
    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Q:Lcom/auraudio/music/Activity/Main3Activity$l;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void
.end method

.method public final o4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/F;->getDatas()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/adapters3/v;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v1, v2, v0}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->b:Lcom/auraudio/music/ui/adapters3/v;

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 35
    .line 36
    .line 37
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->b:Lcom/auraudio/music/ui/adapters3/v;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xdd

    .line 5
    .line 6
    if-ne p1, v0, :cond_1

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    const-string p1, "result_type"

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    invoke-virtual {p3, p1, p2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 p2, 0x1

    .line 18
    if-ne p1, p2, :cond_0

    .line 19
    .line 20
    const-string p1, "result_data"

    .line 21
    .line 22
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->C4(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    const/16 v0, 0x14c

    .line 31
    .line 32
    if-ne p1, v0, :cond_2

    .line 33
    .line 34
    invoke-static {p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFloatPermission(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    const-string v0, "floating permission error"

    .line 41
    .line 42
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-interface {v0, p1, p2, p3}, Lt5/F;->onActivityResult(IILandroid/content/Intent;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    return-void
.end method

.method public onBackPressed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->Z3()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isPureMusicMode(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    invoke-virtual {v0, v1}, LP6/F1;->n(Z)V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void

    .line 58
    :cond_4
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 59
    .line 60
    const-string v1, "android.intent.action.MAIN"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const/high16 v1, 0x10000000

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 68
    .line 69
    .line 70
    const-string v1, "android.intent.category.HOME"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    new-instance v1, Ljava/lang/Exception;

    .line 81
    .line 82
    const-string v2, "###startActivity failed!###"

    .line 83
    .line 84
    invoke-direct {v1, v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 88
    .line 89
    .line 90
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->initLanguageSetting(Landroid/content/res/Configuration;)V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->L:I

    .line 8
    .line 9
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 10
    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-static {}, LP6/I;->c()LP6/I;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LP6/I;->b()V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isLandScreenSwitch()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDefaultLandScreen()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getLanShowValue(Landroid/content/Context;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iget v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->L:I

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    if-ne v0, v1, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->n4()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->p4()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->g4()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->E4(Landroid/content/res/Configuration;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    sget-boolean p1, Lcom/auraudio/music/Activity/StartActivity;->e:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->setAppScreenShowStyle()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->f4()V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getInstance()Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->initWhenIdle(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 36
    .line 37
    invoke-interface {p1}, Lt5/F;->onCreate()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 49
    .line 50
    iput p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->L:I

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->checkAutoUpdateVersion()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->adapterMusicChannelTips()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->X3()V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isDebugMode()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->setIsPrintStackTrace(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p0}, Lcom/auraudio/music/Activity/BaseActivity;->initDebugModeTips(Landroid/app/Activity;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 72
    .line 73
    invoke-interface {p1}, Lt5/F;->changeMusicChannel()V

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_1

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Landroid/view/Display;->getDisplayId()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_1

    .line 95
    .line 96
    invoke-static {p0}, LP6/q0;->c(Landroid/content/Context;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    sget-boolean p1, Lcom/auraudio/music/Activity/StartActivity;->e:Z

    .line 106
    .line 107
    if-eqz p1, :cond_2

    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 110
    .line 111
    .line 112
    :cond_2
    const/4 p1, 0x1

    .line 113
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setOnBackPressedCallbackEnable(Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/ui/fragment/d1;->A1()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->T:Z

    .line 127
    .line 128
    :cond_3
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->s:Lcom/auraudio/music/Activity/Main3Activity$q;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->t:Lcom/auraudio/music/Activity/Main3Activity$n;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->t:Lcom/auraudio/music/Activity/Main3Activity$n;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->Y:Landroid/content/BroadcastReceiver;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, LP6/F1;->H()V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->removeBottomPlayBar()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->F4()V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    invoke-interface {v0}, Lt5/F;->onDestroy()V

    .line 57
    .line 58
    .line 59
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->unregisterEventBus()V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lp5/a;->d()V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->waiteClientDisconnect()V

    .line 70
    .line 71
    .line 72
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p1, v0, :cond_5

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 16
    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->Z3()V

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 44
    .line 45
    .line 46
    return v1

    .line 47
    :cond_2
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isPureMusicMode(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p1, v1}, LP6/F1;->n(Z)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return v1

    .line 61
    :cond_4
    :try_start_0
    new-instance p1, Landroid/content/Intent;

    .line 62
    .line 63
    const-string p2, "android.intent.action.MAIN"

    .line 64
    .line 65
    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const/high16 p2, 0x10000000

    .line 69
    .line 70
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 71
    .line 72
    .line 73
    const-string p2, "android.intent.category.HOME"

    .line 74
    .line 75
    invoke-virtual {p1, p2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    new-instance p2, Ljava/lang/Exception;

    .line 84
    .line 85
    const-string v0, "###startActivity failed!###"

    .line 86
    .line 87
    invoke-direct {p2, v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 91
    .line 92
    .line 93
    :goto_0
    return v1

    .line 94
    :cond_5
    const/16 v0, 0x16

    .line 95
    .line 96
    if-ne p1, v0, :cond_6

    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 109
    .line 110
    .line 111
    return v1

    .line 112
    :cond_6
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    return p1
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v0, "to"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->R2(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/F;->onPause()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->J4()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->setOnBatchModeChangedListener(Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onPostResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, LJ4/p;->Q(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/ui/fragment/d1;->A1()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-boolean v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->T:Z

    .line 19
    .line 20
    if-eq v1, v2, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/ui/fragment/d1;->A1()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->T:Z

    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/ui/fragment/d1;->C1(Landroid/app/Activity;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f13013a

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->T:Z

    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    const v1, 0x7f13011a

    .line 51
    .line 52
    .line 53
    :goto_0
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    const v1, 0x7f130104

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->b:Lcom/auraudio/music/ui/adapters3/v;

    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    :try_start_0
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters3/v;->getFragments()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    :cond_2
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_4

    .line 90
    .line 91
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    check-cast v2, Landroidx/fragment/app/Fragment;

    .line 96
    .line 97
    instance-of v3, v2, LM6/s1;

    .line 98
    .line 99
    if-eqz v3, :cond_2

    .line 100
    .line 101
    move-object v3, v2

    .line 102
    check-cast v3, LM6/s1;

    .line 103
    .line 104
    invoke-virtual {v3}, LM6/s1;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    if-eqz v3, :cond_3

    .line 109
    .line 110
    check-cast v2, LM6/s1;

    .line 111
    .line 112
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-nez v2, :cond_2

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :catchall_0
    move-exception v1

    .line 120
    goto :goto_4

    .line 121
    :cond_3
    :goto_3
    const-string v2, "Main3Activity"

    .line 122
    .line 123
    const-string v3, "###\u90e8\u5206\u5b50fragment \u5f02\u5e38, \u91cd\u5efa###"

    .line 124
    .line 125
    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Activity/Main3Activity;->E4(Landroid/content/res/Configuration;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :goto_4
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    :cond_4
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 144
    .line 145
    if-eqz v1, :cond_5

    .line 146
    .line 147
    invoke-interface {v1}, Lt5/F;->onResume()V

    .line 148
    .line 149
    .line 150
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->i4()V

    .line 151
    .line 152
    .line 153
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 154
    .line 155
    invoke-virtual {v1}, LP6/F1;->A()V

    .line 156
    .line 157
    .line 158
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->o:Lcom/auraudio/music/widget/m;

    .line 159
    .line 160
    if-eqz v1, :cond_6

    .line 161
    .line 162
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->G0()V

    .line 163
    .line 164
    .line 165
    :cond_6
    iget v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->b1:F

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->c4()F

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    cmpl-float v1, v1, v2

    .line 172
    .line 173
    if-eqz v1, :cond_7

    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->c4()F

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    iput v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->b1:F

    .line 180
    .line 181
    iget-object v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 182
    .line 183
    float-to-int v1, v1

    .line 184
    invoke-virtual {v2, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindWidth(I)V

    .line 185
    .line 186
    .line 187
    :cond_7
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_8

    .line 192
    .line 193
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-eqz v1, :cond_8

    .line 198
    .line 199
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->p4()V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->g4()V

    .line 203
    .line 204
    .line 205
    :cond_8
    iget v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->g1:I

    .line 206
    .line 207
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/Main3Activity;->W0(I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->R4()V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->Y3()V

    .line 214
    .line 215
    .line 216
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    new-instance v2, Lcom/auraudio/music/Activity/p2;

    .line 221
    .line 222
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/p2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/BatchModeTool;->setOnBatchModeChangedListener(Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;)V

    .line 226
    .line 227
    .line 228
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    if-eqz v1, :cond_9

    .line 233
    .line 234
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 235
    .line 236
    if-eqz v1, :cond_9

    .line 237
    .line 238
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->W3()Landroid/graphics/drawable/Drawable;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v1, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setShadowDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 243
    .line 244
    .line 245
    :cond_9
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->l4()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->X1()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->D4()V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    iget v1, v1, Landroid/content/res/Configuration;->uiMode:I

    .line 263
    .line 264
    and-int/lit8 v1, v1, 0x30

    .line 265
    .line 266
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    const/16 v3, 0x20

    .line 271
    .line 272
    if-ne v1, v3, :cond_a

    .line 273
    .line 274
    const/4 v1, 0x1

    .line 275
    goto :goto_5

    .line 276
    :cond_a
    const/4 v1, 0x0

    .line 277
    :goto_5
    invoke-virtual {v2, v1}, Lcom/auraudio/music/skinloader/a;->e(Z)Z

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    if-eqz v1, :cond_b

    .line 282
    .line 283
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 284
    .line 285
    .line 286
    :cond_b
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public onShortcutEvent(Ln5/c;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ln5/c;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Main3Activity;->R2(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onShortcutEvent(Ln5/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/F;->onWindowFocusChange(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final p4()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Main3Activity;->d4()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->C:Landroid/widget/FrameLayout;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->b4()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 19
    .line 20
    iget-object v3, p0, Lcom/auraudio/music/Activity/Main3Activity;->C:Landroid/widget/FrameLayout;

    .line 21
    .line 22
    invoke-virtual {v3, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->D:Landroid/widget/FrameLayout;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sub-int/2addr v0, v2

    .line 32
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->D:Landroid/widget/FrameLayout;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public q0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Main3Activity;->R4()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->l:LP6/F1;

    .line 5
    .line 6
    invoke-virtual {v0}, LP6/F1;->N()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final q4(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->a4(I)Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of p1, p1, LM6/K0;

    .line 6
    .line 7
    return p1
.end method

.method public final r4(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->a4(I)Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of p1, p1, LM6/s1;

    .line 6
    .line 7
    return p1
.end method

.method public final registerBroadcast()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "scanfile_broadcast"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "viewpager_broadcast"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LP6/F1;->J:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, LP6/F1;->L:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "JNIManager.hi.server.connect"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v1, "JNIManager.hi.server.disconnect"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "JNIManager.hi.song.list.update"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->t:Lcom/auraudio/music/Activity/Main3Activity$n;

    .line 42
    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/Activity/Main3Activity$n;

    .line 46
    .line 47
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Main3Activity$n;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, Lcom/auraudio/music/Activity/Main3Activity;->t:Lcom/auraudio/music/Activity/Main3Activity$n;

    .line 51
    .line 52
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->t:Lcom/auraudio/music/Activity/Main3Activity$n;

    .line 57
    .line 58
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 62
    .line 63
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v1, "com.change.android.tip"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget-object v2, p0, Lcom/auraudio/music/Activity/Main3Activity;->Y:Landroid/content/BroadcastReceiver;

    .line 76
    .line 77
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final synthetic s4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Lt5/F;->onClickOnlineSourceButton(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public startAudioPlayActivityImpl()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    new-instance v0, Landroid/content/Intent;

    .line 33
    .line 34
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 35
    .line 36
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    new-instance v0, Landroid/content/Intent;

    .line 47
    .line 48
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 49
    .line 50
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 55
    .line 56
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 57
    .line 58
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/tools/NavigationUtils;->isGestureNavigation(Landroid/content/Context;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    new-instance v1, Landroid/os/Handler;

    .line 68
    .line 69
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 74
    .line 75
    .line 76
    new-instance v2, Lcom/auraudio/music/Activity/l2;

    .line 77
    .line 78
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/l2;-><init>(Lcom/auraudio/music/Activity/Main3Activity;Landroid/content/Intent;)V

    .line 79
    .line 80
    .line 81
    const-wide/16 v3, 0x64

    .line 82
    .line 83
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    const/4 v1, 0x7

    .line 88
    invoke-virtual {p0, v0, v1}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 89
    .line 90
    .line 91
    :goto_1
    const v0, 0x7f01000f

    .line 92
    .line 93
    .line 94
    const v1, 0x7f01002a

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final synthetic t4()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0xdd

    .line 6
    .line 7
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/qr/QrManager;->startScan(Landroid/app/Activity;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public updataBackground(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->M:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity;->M:Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/16 v0, 0x56

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic v4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->r:Lt5/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/F;->initHibyLink()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final synthetic w4(Landroid/view/View;)V
    .locals 6

    .line 1
    const-string p1, "android.permission.CAMERA"

    .line 2
    .line 3
    filled-new-array {p1}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const/4 p1, 0x0

    .line 8
    aget-object p1, v2, p1

    .line 9
    .line 10
    invoke-static {p0, p1}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 19
    .line 20
    .line 21
    const p1, 0x7f1304f8

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const p1, 0x7f130509

    .line 29
    .line 30
    .line 31
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    new-instance v5, Lcom/auraudio/music/Activity/Main3Activity$b;

    .line 36
    .line 37
    invoke-direct {v5, p0}, Lcom/auraudio/music/Activity/Main3Activity$b;-><init>(Lcom/auraudio/music/Activity/Main3Activity;)V

    .line 38
    .line 39
    .line 40
    move-object v1, p0

    .line 41
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/16 v0, 0xdd

    .line 50
    .line 51
    invoke-virtual {p1, p0, v0}, Lcom/auraudio/music/qr/QrManager;->startScan(Landroid/app/Activity;I)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final synthetic x4()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Main3Activity;->U4(Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 16
    .line 17
    const v1, 0x7f0a050b

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const v1, 0x7f13013e

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    const/16 v1, 0x8

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final synthetic y4()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Main3Activity;->U4(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
