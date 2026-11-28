.class public Lcom/auraudio/music/ui/fragment/N0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "NewApi"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/N0$m;,
        Lcom/auraudio/music/ui/fragment/N0$l;,
        Lcom/auraudio/music/ui/fragment/N0$o;,
        Lcom/auraudio/music/ui/fragment/N0$n;,
        Lcom/auraudio/music/ui/fragment/N0$k;
    }
.end annotation


# static fields
.field public static C1:Z = true

.field public static I1:Ljava/lang/String; = "LOCATION_ITEM_ID__"

.field public static T1:Ljava/lang/String; = "ConfigFragment.UPDATE_ACTION"

.field public static V1:Ljava/lang/String; = "ADDTAGE_LAN"

.field public static b2:Ljava/lang/String; = "ADDTAGE_BAIDU"

.field public static g2:Ljava/lang/String; = "ADDTAGE_DROPBOX"

.field public static h2:Ljava/lang/String; = "ADDTAGE_LOGIN"

.field public static p2:I

.field public static q2:Lcom/auraudio/music/ui/fragment/N0$k;


# instance fields
.field public C:Landroid/view/View;

.field public D:F

.field public E:Lcom/auraudio/music/ui/fragment/N0$n;

.field public H:Z

.field public I:Z

.field public K:Z

.field public L:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

.field public M:Landroid/widget/ImageView;

.field public O:Landroid/widget/ImageView;

.field public Q:Lcom/auraudio/music/ui/fragment/N0$m;

.field public T:Landroid/widget/RelativeLayout;

.field public X:Landroid/app/Activity;

.field public Y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public Z:Landroid/widget/Button;

.field public a:I

.field public b:Landroid/widget/TextView;

.field public b1:Z

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:LP6/A;

.field public g:Ljava/lang/String;

.field public g1:Landroid/view/View;

.field public h:Landroidx/fragment/app/FragmentManager;

.field public h1:Landroid/os/Handler;

.field public i:Landroidx/fragment/app/D;

.field public j:Lcom/auraudio/music/ui/fragment/L0;

.field public k:Lcom/auraudio/music/ui/fragment/f1;

.field public k0:Landroid/widget/RelativeLayout;

.field public k1:Landroid/widget/RelativeLayout;

.field public l:Lcom/auraudio/music/ui/fragment/h1;

.field public m:Lcom/auraudio/music/ui/fragment/R0;

.field public n:Lcom/auraudio/music/ui/fragment/H0;

.field public o:Lcom/auraudio/music/ui/fragment/Z;

.field public p:Lcom/auraudio/music/ui/fragment/S;

.field public p1:Ljava/util/Timer;

.field public q:Lcom/auraudio/music/ui/fragment/T0;

.field public q1:Ljava/util/TimerTask;

.field public r:Lcom/auraudio/music/ui/fragment/P1;

.field public s:Lcom/auraudio/music/ui/fragment/Z0;

.field public t:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public u:Landroidx/fragment/app/Fragment;

.field public v:Landroid/widget/LinearLayout;

.field public w:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;"
        }
    .end annotation
.end field

.field public x:Lcom/auraudio/music/ui/widgets/MenuItemView;

.field public x1:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public y1:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

.field public z:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/fragment/N0;->a:I

    .line 6
    .line 7
    const-string v1, "ConfigFragment"

    .line 8
    .line 9
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->g:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/ui/fragment/f1;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/f1;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->k:Lcom/auraudio/music/ui/fragment/f1;

    .line 17
    .line 18
    new-instance v1, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 24
    .line 25
    new-instance v1, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 31
    .line 32
    new-instance v1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    iput v1, p0, Lcom/auraudio/music/ui/fragment/N0;->D:F

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/N0;->H:Z

    .line 44
    .line 45
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0;->I:Z

    .line 46
    .line 47
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0;->K:Z

    .line 48
    .line 49
    new-instance v1, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->Y:Ljava/util/List;

    .line 55
    .line 56
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0;->b1:Z

    .line 57
    .line 58
    new-instance v0, Landroid/os/Handler;

    .line 59
    .line 60
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->h1:Landroid/os/Handler;

    .line 64
    .line 65
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$f;

    .line 66
    .line 67
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$f;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->x1:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 71
    .line 72
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$g;

    .line 73
    .line 74
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$g;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y1:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 78
    .line 79
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/N0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/N0;->b1:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/N0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/N0;->b1:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/N0;)Ljava/util/Timer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->p1:Ljava/util/Timer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/N0;)Ljava/util/TimerTask;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->q1:Ljava/util/TimerTask;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/N0;Ljava/util/TimerTask;)Ljava/util/TimerTask;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->q1:Ljava/util/TimerTask;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->k0:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/N0;Lcom/auraudio/music/ui/widgets/MenuItemView;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/N0;->p2(Lcom/auraudio/music/ui/widgets/MenuItemView;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/N0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->g2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q1(Lcom/auraudio/music/ui/fragment/N0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/N0;->f2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic T1(Lcom/auraudio/music/ui/fragment/N0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->n2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic V1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->y1:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic W1(Lcom/auraudio/music/ui/fragment/N0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->o2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/N0;->c2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a028f

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->k0:Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    const v0, 0x7f0a05b6

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->T:Landroid/widget/RelativeLayout;

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->T:Landroid/widget/RelativeLayout;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2, v0, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 45
    .line 46
    .line 47
    const v0, 0x7f0a047b

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->k1:Landroid/widget/RelativeLayout;

    .line 57
    .line 58
    const v0, 0x7f0a07cf

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/widget/TextView;

    .line 66
    .line 67
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->b:Landroid/widget/TextView;

    .line 68
    .line 69
    const v0, 0x7f0a0774

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Landroid/widget/ImageView;

    .line 77
    .line 78
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->M:Landroid/widget/ImageView;

    .line 79
    .line 80
    const v0, 0x7f0a0a39

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Landroid/widget/ImageView;

    .line 88
    .line 89
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->O:Landroid/widget/ImageView;

    .line 90
    .line 91
    const v0, 0x7f0a0467

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Landroid/widget/Button;

    .line 99
    .line 100
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->Z:Landroid/widget/Button;

    .line 101
    .line 102
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$b;

    .line 103
    .line 104
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$b;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->b:Landroid/widget/TextView;

    .line 111
    .line 112
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$c;

    .line 113
    .line 114
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$c;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->M:Landroid/widget/ImageView;

    .line 121
    .line 122
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$d;

    .line 123
    .line 124
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$d;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->O:Landroid/widget/ImageView;

    .line 131
    .line 132
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$e;

    .line 133
    .line 134
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$e;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->L:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/N0;->x1:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public X1(Ljava/lang/Integer;I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/high16 v1, 0x42180000    # 38.0f

    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    new-instance v1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-direct {v1, v2}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-virtual {v3, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    new-instance p1, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 85
    .line 86
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v2, Lcom/auraudio/music/ui/fragment/N0;->I1:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 99
    .line 100
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 101
    .line 102
    invoke-virtual {p1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntegerArray(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 107
    .line 108
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-virtual {v2, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    move-object v1, p1

    .line 125
    check-cast v1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 126
    .line 127
    :goto_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 128
    .line 129
    .line 130
    const/4 p1, 0x1

    .line 131
    invoke-virtual {p0, v1, p1}, Lcom/auraudio/music/ui/fragment/N0;->p2(Lcom/auraudio/music/ui/widgets/MenuItemView;Z)V

    .line 132
    .line 133
    .line 134
    if-eqz v1, :cond_2

    .line 135
    .line 136
    invoke-virtual {v1, v0, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 137
    .line 138
    .line 139
    :cond_2
    return-void
.end method

.method public final Z1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 33
    .line 34
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 35
    .line 36
    .line 37
    const-class v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/16 v2, 0x9

    .line 51
    .line 52
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 61
    .line 62
    invoke-virtual {v2, v3, v0}, Lcom/auraudio/music/tools/Recorder;->getOptinByString(Landroid/content/Context;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 67
    .line 68
    .line 69
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 76
    .line 77
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/fragment/N0;->p2(Lcom/auraudio/music/ui/widgets/MenuItemView;Z)V

    .line 78
    .line 79
    .line 80
    :cond_2
    return-void
.end method

.method public final a2()V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Recorder;->refreshCache()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->h:Landroidx/fragment/app/FragmentManager;

    .line 9
    .line 10
    if-eqz v0, :cond_7

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 13
    .line 14
    if-eqz v1, :cond_7

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->o:Lcom/auraudio/music/ui/fragment/Z;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 45
    .line 46
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->p:Lcom/auraudio/music/ui/fragment/S;

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 63
    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 77
    .line 78
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->n:Lcom/auraudio/music/ui/fragment/H0;

    .line 86
    .line 87
    if-eqz v0, :cond_2

    .line 88
    .line 89
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 90
    .line 91
    invoke-virtual {v1, v0}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 95
    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_2

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 110
    .line 111
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->r:Lcom/auraudio/music/ui/fragment/P1;

    .line 119
    .line 120
    if-eqz v0, :cond_3

    .line 121
    .line 122
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 123
    .line 124
    invoke-virtual {v1, v0}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 128
    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    const/4 v1, 0x2

    .line 132
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_3

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 143
    .line 144
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->j:Lcom/auraudio/music/ui/fragment/L0;

    .line 152
    .line 153
    if-eqz v0, :cond_4

    .line 154
    .line 155
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 156
    .line 157
    invoke-virtual {v1, v0}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 161
    .line 162
    if-eqz v0, :cond_4

    .line 163
    .line 164
    const/4 v1, 0x4

    .line 165
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_4

    .line 174
    .line 175
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 176
    .line 177
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->s:Lcom/auraudio/music/ui/fragment/Z0;

    .line 185
    .line 186
    if-eqz v0, :cond_5

    .line 187
    .line 188
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 189
    .line 190
    invoke-virtual {v1, v0}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 191
    .line 192
    .line 193
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 194
    .line 195
    if-eqz v0, :cond_5

    .line 196
    .line 197
    const/4 v1, 0x3

    .line 198
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-eqz v0, :cond_5

    .line 207
    .line 208
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 209
    .line 210
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->m:Lcom/auraudio/music/ui/fragment/R0;

    .line 218
    .line 219
    if-eqz v0, :cond_6

    .line 220
    .line 221
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 222
    .line 223
    invoke-virtual {v1, v0}, Landroidx/fragment/app/D;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 227
    .line 228
    if-eqz v0, :cond_6

    .line 229
    .line 230
    const/4 v1, 0x5

    .line 231
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_6

    .line 240
    .line 241
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 242
    .line 243
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 251
    .line 252
    invoke-virtual {v0}, Landroidx/fragment/app/D;->r()I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 253
    .line 254
    .line 255
    :catch_0
    :cond_7
    const/4 v0, 0x0

    .line 256
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->p:Lcom/auraudio/music/ui/fragment/S;

    .line 257
    .line 258
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->o:Lcom/auraudio/music/ui/fragment/Z;

    .line 259
    .line 260
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->n:Lcom/auraudio/music/ui/fragment/H0;

    .line 261
    .line 262
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->r:Lcom/auraudio/music/ui/fragment/P1;

    .line 263
    .line 264
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->j:Lcom/auraudio/music/ui/fragment/L0;

    .line 265
    .line 266
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->s:Lcom/auraudio/music/ui/fragment/Z0;

    .line 267
    .line 268
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->m:Lcom/auraudio/music/ui/fragment/R0;

    .line 269
    .line 270
    return-void
.end method

.method public final b2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->E:Lcom/auraudio/music/ui/fragment/N0$n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->E:Lcom/auraudio/music/ui/fragment/N0$n;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final c2(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a079f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->C:Landroid/view/View;

    .line 9
    .line 10
    const v0, 0x7f0a03bd

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    const v0, 0x7f0a076d

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->z:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 39
    .line 40
    const/high16 v1, 0x42040000    # 33.0f

    .line 41
    .line 42
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    sub-int/2addr p1, v0

    .line 47
    div-int/lit8 p1, p1, 0x4

    .line 48
    .line 49
    sput p1, Lcom/auraudio/music/ui/fragment/N0;->p2:I

    .line 50
    .line 51
    return-void
.end method

.method public final e2()V
    .locals 5

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "scanfile_broadcast"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->a2()V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0;->H:Z

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->Z1()V

    .line 26
    .line 27
    .line 28
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/N0;->H:Z

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->x:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getStringID()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 52
    .line 53
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->x:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 54
    .line 55
    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/tools/Recorder;->getOptinByString(Landroid/content/Context;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/fragment/N0;->p2(Lcom/auraudio/music/ui/widgets/MenuItemView;Z)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->Z1()V

    .line 95
    .line 96
    .line 97
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const v3, 0x7f13022d

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 131
    .line 132
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 133
    .line 134
    const/16 v3, 0xb

    .line 135
    .line 136
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 143
    .line 144
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    const v3, 0x7f130203

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    if-eqz v0, :cond_4

    .line 160
    .line 161
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 162
    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 176
    .line 177
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 178
    .line 179
    const/16 v3, 0xa

    .line 180
    .line 181
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 185
    .line 186
    .line 187
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 188
    .line 189
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    const/high16 v3, 0x7f130000

    .line 194
    .line 195
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    if-eqz v0, :cond_5

    .line 204
    .line 205
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 206
    .line 207
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 220
    .line 221
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 222
    .line 223
    const/16 v3, 0xc

    .line 224
    .line 225
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 229
    .line 230
    .line 231
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 232
    .line 233
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    const v3, 0x7f130349

    .line 238
    .line 239
    .line 240
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    if-eqz v0, :cond_6

    .line 249
    .line 250
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 251
    .line 252
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 265
    .line 266
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 267
    .line 268
    const/4 v3, 0x7

    .line 269
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 273
    .line 274
    .line 275
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 276
    .line 277
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    const v3, 0x7f13007c

    .line 282
    .line 283
    .line 284
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    if-eqz v0, :cond_7

    .line 293
    .line 294
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 295
    .line 296
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 309
    .line 310
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 311
    .line 312
    const/4 v3, 0x4

    .line 313
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 317
    .line 318
    .line 319
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 320
    .line 321
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    const v3, 0x7f130065

    .line 326
    .line 327
    .line 328
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    if-eqz v0, :cond_8

    .line 337
    .line 338
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 339
    .line 340
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 353
    .line 354
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 355
    .line 356
    const/4 v3, 0x1

    .line 357
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 361
    .line 362
    .line 363
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 364
    .line 365
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    const v3, 0x7f130692

    .line 370
    .line 371
    .line 372
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    if-eqz v0, :cond_9

    .line 381
    .line 382
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 383
    .line 384
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 397
    .line 398
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 399
    .line 400
    const/4 v3, 0x2

    .line 401
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 405
    .line 406
    .line 407
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 408
    .line 409
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 410
    .line 411
    .line 412
    move-result-object v2

    .line 413
    const v3, 0x7f130091

    .line 414
    .line 415
    .line 416
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    if-eqz v0, :cond_a

    .line 425
    .line 426
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 427
    .line 428
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 441
    .line 442
    new-instance v2, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 443
    .line 444
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 448
    .line 449
    .line 450
    :cond_a
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 451
    .line 452
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    const v2, 0x7f1302b6

    .line 457
    .line 458
    .line 459
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    if-eqz v0, :cond_b

    .line 468
    .line 469
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 470
    .line 471
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 472
    .line 473
    .line 474
    move-result-object v1

    .line 475
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 484
    .line 485
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 486
    .line 487
    const/4 v2, 0x5

    .line 488
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 492
    .line 493
    .line 494
    :cond_b
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 495
    .line 496
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    const v2, 0x7f130633

    .line 501
    .line 502
    .line 503
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    if-eqz v0, :cond_c

    .line 512
    .line 513
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 514
    .line 515
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 528
    .line 529
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$l;

    .line 530
    .line 531
    const/4 v2, 0x3

    .line 532
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/N0$l;-><init>(Lcom/auraudio/music/ui/fragment/N0;I)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 536
    .line 537
    .line 538
    :cond_c
    return-void
.end method

.method public final f2(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Lcom/auraudio/music/widget/t;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/widget/t;-><init>(Landroid/content/Context;I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->g1:Landroid/view/View;

    .line 17
    .line 18
    const v1, 0x7f0a08a7

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/ImageView;

    .line 26
    .line 27
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$j;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/fragment/N0$j;-><init>(Lcom/auraudio/music/ui/fragment/N0;Lcom/auraudio/music/widget/t;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 36
    .line 37
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$a;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N0$a;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->k1:Landroid/widget/RelativeLayout;

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 50
    .line 51
    const/high16 v2, 0x42200000    # 40.0f

    .line 52
    .line 53
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-virtual {p1, v0, v2, v1}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->k0:Landroid/widget/RelativeLayout;

    .line 62
    .line 63
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->z:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 67
    .line 68
    const/4 v0, 0x4

    .line 69
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final g2()V
    .locals 0

    .line 1
    return-void
.end method

.method public h2()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->i2()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lcom/auraudio/music/ui/fragment/N0;->I1:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntegerArray(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 41
    .line 42
    const v1, 0x7f13022d

    .line 43
    .line 44
    .line 45
    const v2, 0x7f130633

    .line 46
    .line 47
    .line 48
    const v3, 0x7f130692

    .line 49
    .line 50
    .line 51
    const v4, 0x7f130091

    .line 52
    .line 53
    .line 54
    const v5, 0x7f130065

    .line 55
    .line 56
    .line 57
    const v6, 0x7f1302b6

    .line 58
    .line 59
    .line 60
    const v7, 0x7f13007c

    .line 61
    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    const/high16 v9, 0x7f130000

    .line 65
    .line 66
    if-eqz v0, :cond_7

    .line 67
    .line 68
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_3

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    const/4 v10, 0x0

    .line 81
    :goto_0
    iget-object v11, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    if-ge v10, v11, :cond_6

    .line 88
    .line 89
    iget-object v11, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 90
    .line 91
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v11

    .line 95
    check-cast v11, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v12

    .line 101
    if-eq v12, v7, :cond_4

    .line 102
    .line 103
    if-eq v12, v6, :cond_4

    .line 104
    .line 105
    if-eq v12, v5, :cond_4

    .line 106
    .line 107
    if-eq v12, v4, :cond_4

    .line 108
    .line 109
    if-eq v12, v3, :cond_4

    .line 110
    .line 111
    if-eq v12, v2, :cond_4

    .line 112
    .line 113
    const v13, 0x7f130349

    .line 114
    .line 115
    .line 116
    if-eq v12, v13, :cond_4

    .line 117
    .line 118
    if-eq v12, v1, :cond_4

    .line 119
    .line 120
    if-ne v12, v9, :cond_5

    .line 121
    .line 122
    :cond_4
    invoke-interface {v0, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    :cond_5
    add-int/lit8 v10, v10, 0x1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_7
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 132
    .line 133
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 141
    .line 142
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 150
    .line 151
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 159
    .line 160
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 168
    .line 169
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 177
    .line 178
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 186
    .line 187
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->Y:Ljava/util/List;

    .line 192
    .line 193
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 194
    .line 195
    .line 196
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    const/high16 v3, 0x42180000    # 38.0f

    .line 201
    .line 202
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    const/4 v3, 0x0

    .line 207
    :cond_8
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    if-eqz v4, :cond_c

    .line 212
    .line 213
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    check-cast v4, Ljava/lang/Integer;

    .line 218
    .line 219
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    iget-object v6, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 224
    .line 225
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->isLogin()Z

    .line 230
    .line 231
    .line 232
    move-result v6

    .line 233
    if-nez v6, :cond_9

    .line 234
    .line 235
    const v6, 0x7f130203

    .line 236
    .line 237
    .line 238
    if-eq v5, v6, :cond_8

    .line 239
    .line 240
    if-eq v5, v1, :cond_8

    .line 241
    .line 242
    if-ne v5, v9, :cond_9

    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_9
    iget-object v6, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 246
    .line 247
    const-string v7, "UMENG_CHANNEL"

    .line 248
    .line 249
    invoke-static {v6, v7}, Lcom/auraudio/music/tools/Util;->getAppMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    const-string v7, "GooglePlay"

    .line 254
    .line 255
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v6

    .line 259
    if-eqz v6, :cond_a

    .line 260
    .line 261
    if-ne v5, v9, :cond_a

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_a
    iget-object v6, p0, Lcom/auraudio/music/ui/fragment/N0;->Y:Ljava/util/List;

    .line 265
    .line 266
    invoke-interface {v6, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v6

    .line 270
    if-eqz v6, :cond_b

    .line 271
    .line 272
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 273
    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_b
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/N0;->Y:Ljava/util/List;

    .line 277
    .line 278
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    new-instance v3, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 282
    .line 283
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 284
    .line 285
    invoke-direct {v3, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3, v2, v8}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v3, v5}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 303
    .line 304
    .line 305
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 306
    .line 307
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 308
    .line 309
    .line 310
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 311
    .line 312
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    goto :goto_3

    .line 324
    :cond_c
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    sget-object v1, Lcom/auraudio/music/ui/fragment/N0;->I1:Ljava/lang/String;

    .line 329
    .line 330
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 331
    .line 332
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 333
    .line 334
    invoke-virtual {v0, v1, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntegerArray(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->e2()V

    .line 338
    .line 339
    .line 340
    if-eqz v3, :cond_d

    .line 341
    .line 342
    invoke-virtual {v3, v2, v2}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 343
    .line 344
    .line 345
    :cond_d
    return-void
.end method

.method public final i2()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 12
    .line 13
    const v1, 0x7f13007c

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 24
    .line 25
    const v1, 0x7f130633

    .line 26
    .line 27
    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 36
    .line 37
    const v1, 0x7f130065

    .line 38
    .line 39
    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/high16 v2, 0x42180000    # 38.0f

    .line 58
    .line 59
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    const/4 v2, 0x0

    .line 64
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->Y:Ljava/util/List;

    .line 81
    .line 82
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    new-instance v2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 86
    .line 87
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 88
    .line 89
    invoke-direct {v2, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 90
    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    invoke-virtual {v2, v1, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 108
    .line 109
    .line 110
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->v:Landroid/widget/LinearLayout;

    .line 111
    .line 112
    invoke-virtual {v4, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 113
    .line 114
    .line 115
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/N0;->w:Ljava/util/HashMap;

    .line 116
    .line 117
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v4, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_0
    if-eqz v2, :cond_1

    .line 130
    .line 131
    invoke-virtual {v2, v1, v1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 132
    .line 133
    .line 134
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->e2()V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method public final j2()V
    .locals 5

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/Recorder;->getOptinByString(Landroid/content/Context;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/16 v0, 0x9

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 56
    .line 57
    .line 58
    :goto_0
    return-void
.end method

.method public final k2()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$n;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->E:Lcom/auraudio/music/ui/fragment/N0$n;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    sget-object v1, Lcom/auraudio/music/ui/fragment/N0;->T1:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->E:Lcom/auraudio/music/ui/fragment/N0$n;

    .line 22
    .line 23
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final l2()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "scanfileing_broadcast"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/ui/fragment/N0;->b2:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/auraudio/music/ui/fragment/N0;->V1:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/auraudio/music/ui/fragment/N0;->g2:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v1, LP6/F1;->N:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v1, LP6/F1;->M:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object v1, LP6/F1;->J:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget-object v1, LP6/F1;->L:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v1, "JNIManager.hi.server.connect"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v1, "JNIManager.hi.server.disconnect"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->Q:Lcom/auraudio/music/ui/fragment/N0$m;

    .line 57
    .line 58
    if-nez v1, :cond_0

    .line 59
    .line 60
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$m;

    .line 61
    .line 62
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N0$m;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->Q:Lcom/auraudio/music/ui/fragment/N0$m;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 68
    .line 69
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->Q:Lcom/auraudio/music/ui/fragment/N0$m;

    .line 74
    .line 75
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 76
    .line 77
    .line 78
    :cond_0
    return-void
.end method

.method public m2(I)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "scanfile_broadcast"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->a2()V

    .line 18
    .line 19
    .line 20
    if-lez p1, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 v2, 0x1

    .line 33
    new-array v2, v2, [Ljava/lang/Object;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    aput-object p1, v2, v3

    .line 37
    .line 38
    const p1, 0x7f1305c1

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->Z1()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/16 p1, 0x9

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 55
    .line 56
    .line 57
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->x1()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final n2()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LP6/A;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 8
    .line 9
    const v2, 0x7f140154

    .line 10
    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 17
    .line 18
    const v1, 0x7f0d0268

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 25
    .line 26
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const v1, 0x7f0a05bd

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/TextView;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->c:Landroid/widget/TextView;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 42
    .line 43
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const v1, 0x7f0a0210

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/TextView;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->d:Landroid/widget/TextView;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 59
    .line 60
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const v1, 0x7f0a0211

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/TextView;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->e:Landroid/widget/TextView;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 76
    .line 77
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 80
    .line 81
    const v2, 0x7f1300ec

    .line 82
    .line 83
    .line 84
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 92
    .line 93
    iget-object v1, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 94
    .line 95
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 96
    .line 97
    const v3, 0x7f1305d2

    .line 98
    .line 99
    .line 100
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$h;

    .line 108
    .line 109
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N0$h;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    .line 114
    .line 115
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->c:Landroid/widget/TextView;

    .line 116
    .line 117
    const-string v1, ""

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->d:Landroid/widget/TextView;

    .line 123
    .line 124
    const-string v1, "0"

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->e:Landroid/widget/TextView;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 132
    .line 133
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const v2, 0x7f1301b9

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 148
    .line 149
    invoke-virtual {v0}, LP6/A;->show()V

    .line 150
    .line 151
    .line 152
    const/4 v0, 0x0

    .line 153
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0;->b1:Z

    .line 154
    .line 155
    new-instance v0, Ljava/util/Timer;

    .line 156
    .line 157
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->p1:Ljava/util/Timer;

    .line 161
    .line 162
    new-instance v0, Lcom/auraudio/music/ui/fragment/N0$o;

    .line 163
    .line 164
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/N0$o;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 165
    .line 166
    .line 167
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->q1:Ljava/util/TimerTask;

    .line 168
    .line 169
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->p1:Ljava/util/Timer;

    .line 170
    .line 171
    const-wide/16 v2, 0x64

    .line 172
    .line 173
    invoke-virtual {v1, v0, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public final o2()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$i;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N0$i;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_state(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 5
    .line 6
    check-cast p1, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->O0()Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->L:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->k2()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/N0;->h:Landroidx/fragment/app/FragmentManager;

    .line 6
    .line 7
    const p3, 0x7f0d0232

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->g1:Landroid/view/View;

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/N0;->initUI(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->h2()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->j2()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->l2()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->g1:Landroid/view/View;

    .line 30
    .line 31
    return-object p1
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->b2()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->Q:Lcom/auraudio/music/ui/fragment/N0$m;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->X:Landroid/app/Activity;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->Q:Lcom/auraudio/music/ui/fragment/N0$m;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/N0;->h2()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0;->I:Z

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->f:LP6/A;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final p2(Lcom/auraudio/music/ui/widgets/MenuItemView;Z)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/N0;->x:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p2, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0;->x:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 16
    .line 17
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/N0;->z:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/N0;->C:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    sget v0, Lcom/auraudio/music/ui/fragment/N0;->p2:I

    .line 29
    .line 30
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->C:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/N0;->w1(Lcom/auraudio/music/ui/widgets/MenuItemView;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public s1(I)V
    .locals 6

    .line 1
    sput-object p0, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    const/16 v1, 0xe

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    if-eq p1, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/Recorder;->set_which_menu_option(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v2, 0x2

    .line 23
    const/4 v3, 0x4

    .line 24
    const/4 v4, 0x1

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 28
    .line 29
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 30
    .line 31
    .line 32
    const-class v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 33
    .line 34
    invoke-virtual {v0, v5}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    if-eq p1, v3, :cond_1

    .line 45
    .line 46
    if-eq p1, v4, :cond_1

    .line 47
    .line 48
    if-eq p1, v2, :cond_1

    .line 49
    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    :cond_1
    const/16 p1, 0x9

    .line 53
    .line 54
    :cond_2
    if-eqz p1, :cond_10

    .line 55
    .line 56
    if-eq p1, v4, :cond_f

    .line 57
    .line 58
    if-eq p1, v2, :cond_d

    .line 59
    .line 60
    const/4 v0, 0x3

    .line 61
    if-eq p1, v0, :cond_b

    .line 62
    .line 63
    if-eq p1, v3, :cond_9

    .line 64
    .line 65
    const/4 v0, 0x5

    .line 66
    if-eq p1, v0, :cond_7

    .line 67
    .line 68
    if-eq p1, v1, :cond_5

    .line 69
    .line 70
    const/16 v0, 0x15

    .line 71
    .line 72
    if-eq p1, v0, :cond_3

    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    goto/16 :goto_0

    .line 76
    .line 77
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->l:Lcom/auraudio/music/ui/fragment/h1;

    .line 78
    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    new-instance v0, Lcom/auraudio/music/ui/fragment/h1;

    .line 82
    .line 83
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/h1;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->l:Lcom/auraudio/music/ui/fragment/h1;

    .line 87
    .line 88
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->l:Lcom/auraudio/music/ui/fragment/h1;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->k:Lcom/auraudio/music/ui/fragment/f1;

    .line 92
    .line 93
    if-nez v0, :cond_6

    .line 94
    .line 95
    new-instance v0, Lcom/auraudio/music/ui/fragment/f1;

    .line 96
    .line 97
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/f1;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->k:Lcom/auraudio/music/ui/fragment/f1;

    .line 101
    .line 102
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->k:Lcom/auraudio/music/ui/fragment/f1;

    .line 103
    .line 104
    invoke-virtual {v0, p0}, Lcom/auraudio/music/ui/fragment/g1;->y1(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->k:Lcom/auraudio/music/ui/fragment/f1;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->m:Lcom/auraudio/music/ui/fragment/R0;

    .line 111
    .line 112
    if-nez v0, :cond_8

    .line 113
    .line 114
    new-instance v0, Lcom/auraudio/music/ui/fragment/R0;

    .line 115
    .line 116
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/R0;-><init>()V

    .line 117
    .line 118
    .line 119
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->m:Lcom/auraudio/music/ui/fragment/R0;

    .line 120
    .line 121
    :cond_8
    sget-boolean v0, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 122
    .line 123
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->m:Lcom/auraudio/music/ui/fragment/R0;

    .line 126
    .line 127
    iget-object v1, v0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 128
    .line 129
    if-eqz v1, :cond_12

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->j:Lcom/auraudio/music/ui/fragment/L0;

    .line 136
    .line 137
    if-nez v0, :cond_a

    .line 138
    .line 139
    new-instance v0, Lcom/auraudio/music/ui/fragment/E0;

    .line 140
    .line 141
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/E0;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->j:Lcom/auraudio/music/ui/fragment/L0;

    .line 145
    .line 146
    :cond_a
    sput-boolean v4, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 147
    .line 148
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->j:Lcom/auraudio/music/ui/fragment/L0;

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_b
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->s:Lcom/auraudio/music/ui/fragment/Z0;

    .line 152
    .line 153
    if-nez v0, :cond_c

    .line 154
    .line 155
    new-instance v0, Lcom/auraudio/music/ui/fragment/Z0;

    .line 156
    .line 157
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/Z0;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->s:Lcom/auraudio/music/ui/fragment/Z0;

    .line 161
    .line 162
    :cond_c
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->s:Lcom/auraudio/music/ui/fragment/Z0;

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_d
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->r:Lcom/auraudio/music/ui/fragment/P1;

    .line 166
    .line 167
    if-nez v0, :cond_e

    .line 168
    .line 169
    new-instance v0, Lcom/auraudio/music/ui/fragment/P1;

    .line 170
    .line 171
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/P1;-><init>()V

    .line 172
    .line 173
    .line 174
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->r:Lcom/auraudio/music/ui/fragment/P1;

    .line 175
    .line 176
    :cond_e
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->r:Lcom/auraudio/music/ui/fragment/P1;

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_f
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->o:Lcom/auraudio/music/ui/fragment/Z;

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->n:Lcom/auraudio/music/ui/fragment/H0;

    .line 183
    .line 184
    if-nez v0, :cond_11

    .line 185
    .line 186
    new-instance v0, Lcom/auraudio/music/ui/fragment/H0;

    .line 187
    .line 188
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/H0;-><init>()V

    .line 189
    .line 190
    .line 191
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->n:Lcom/auraudio/music/ui/fragment/H0;

    .line 192
    .line 193
    :cond_11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->n:Lcom/auraudio/music/ui/fragment/H0;

    .line 194
    .line 195
    :cond_12
    :goto_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v1}, Lcom/auraudio/music/tools/Recorder;->refreshCache()V

    .line 200
    .line 201
    .line 202
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->h:Landroidx/fragment/app/FragmentManager;

    .line 203
    .line 204
    invoke-virtual {v1}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 209
    .line 210
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 211
    .line 212
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-nez v1, :cond_14

    .line 221
    .line 222
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->u:Landroidx/fragment/app/Fragment;

    .line 223
    .line 224
    if-eqz v1, :cond_13

    .line 225
    .line 226
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 227
    .line 228
    invoke-virtual {v2, v1}, Landroidx/fragment/app/D;->y(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 229
    .line 230
    .line 231
    goto :goto_1

    .line 232
    :catch_0
    move-exception p1

    .line 233
    goto :goto_3

    .line 234
    :cond_13
    :goto_1
    if-eqz v0, :cond_16

    .line 235
    .line 236
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 237
    .line 238
    const v2, 0x7f0a051b

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v2, v0}, Landroidx/fragment/app/D;->f(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_14
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->u:Landroidx/fragment/app/Fragment;

    .line 246
    .line 247
    if-eqz v1, :cond_15

    .line 248
    .line 249
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 250
    .line 251
    invoke-virtual {v2, v1}, Landroidx/fragment/app/D;->y(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 252
    .line 253
    .line 254
    :cond_15
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 255
    .line 256
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 257
    .line 258
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    check-cast v2, Landroidx/fragment/app/Fragment;

    .line 267
    .line 268
    invoke-virtual {v1, v2}, Landroidx/fragment/app/D;->T(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 269
    .line 270
    .line 271
    :cond_16
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 272
    .line 273
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 278
    .line 279
    .line 280
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->i:Landroidx/fragment/app/D;

    .line 281
    .line 282
    invoke-virtual {v1}, Landroidx/fragment/app/D;->r()I

    .line 283
    .line 284
    .line 285
    if-eqz v0, :cond_17

    .line 286
    .line 287
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0;->t:Ljava/util/HashMap;

    .line 288
    .line 289
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    :cond_17
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->u:Landroidx/fragment/app/Fragment;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 297
    .line 298
    goto :goto_4

    .line 299
    :goto_3
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 300
    .line 301
    new-instance v1, Ljava/lang/StringBuilder;

    .line 302
    .line 303
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 304
    .line 305
    .line 306
    const-string v2, "Exception:"

    .line 307
    .line 308
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    :goto_4
    return-void
.end method

.method public final t1()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 11
    .line 12
    .line 13
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 23
    .line 24
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 25
    .line 26
    .line 27
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Album;->clearCache()V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 40
    .line 41
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 42
    .line 43
    .line 44
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Style;->clearCache()V

    .line 54
    .line 55
    .line 56
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 57
    .line 58
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 59
    .line 60
    .line 61
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/Artist;->clearCache()V

    .line 71
    .line 72
    .line 73
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 74
    .line 75
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 76
    .line 77
    .line 78
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->clearCache()V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public u1()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x5

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->m:Lcom/auraudio/music/ui/fragment/R0;

    .line 13
    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R0;->E2()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x2

    .line 40
    if-ne v0, v1, :cond_3

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->r:Lcom/auraudio/music/ui/fragment/P1;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    iput-object v2, v0, Lcom/auraudio/music/ui/fragment/P1;->f:Ljava/lang/String;

    .line 51
    .line 52
    :cond_2
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/fragment/N0;->s1(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const/4 v1, 0x3

    .line 65
    if-ne v0, v1, :cond_4

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 73
    .line 74
    .line 75
    :cond_5
    :goto_0
    return-void
.end method

.method public final w1(Lcom/auraudio/music/ui/widgets/MenuItemView;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/N0;->D:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v0, v0, v1

    .line 5
    .line 6
    if-ltz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    cmpg-float v0, v0, v1

    .line 13
    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getStringID()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->y:Ljava/util/List;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getStringID()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v0, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_0
    new-instance v2, Landroid/view/animation/TranslateAnimation;

    .line 52
    .line 53
    iget v3, p0, Lcom/auraudio/music/ui/fragment/N0;->D:F

    .line 54
    .line 55
    sget v4, Lcom/auraudio/music/ui/fragment/N0;->p2:I

    .line 56
    .line 57
    mul-int v0, v0, v4

    .line 58
    .line 59
    int-to-float v0, v0

    .line 60
    invoke-direct {v2, v3, v0, v1, v1}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    invoke-virtual {v2, v0}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 65
    .line 66
    .line 67
    const-wide/16 v0, 0x12c

    .line 68
    .line 69
    invoke-virtual {v2, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0;->C:Landroid/view/View;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    iput p1, p0, Lcom/auraudio/music/ui/fragment/N0;->D:F

    .line 82
    .line 83
    :cond_2
    :goto_1
    return-void
.end method

.method public final x1()V
    .locals 4

    .line 1
    new-instance v0, Landroid/view/animation/TranslateAnimation;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1, v1, v1}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v2}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v2, 0x12c

    .line 12
    .line 13
    invoke-virtual {v0, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0;->C:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 19
    .line 20
    .line 21
    iput v1, p0, Lcom/auraudio/music/ui/fragment/N0;->D:F

    .line 22
    .line 23
    return-void
.end method
