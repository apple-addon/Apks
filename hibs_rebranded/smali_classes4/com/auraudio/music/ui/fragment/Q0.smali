.class public Lcom/auraudio/music/ui/fragment/Q0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/Q0$g;,
        Lcom/auraudio/music/ui/fragment/Q0$j;,
        Lcom/auraudio/music/ui/fragment/Q0$i;,
        Lcom/auraudio/music/ui/fragment/Q0$h;,
        Lcom/auraudio/music/ui/fragment/Q0$f;,
        Lcom/auraudio/music/ui/fragment/Q0$k;
    }
.end annotation


# static fields
.field public static o:Lorg/apache/log4j/Logger; = null

.field public static final p:I = 0x0

.field public static final q:I = 0x1

.field public static final r:I = 0x2

.field public static final s:I = 0x3

.field public static final t:I = 0x4

.field public static final u:I = 0x5

.field public static final v:I = 0x6

.field public static w:Ljava/lang/String; = null

.field public static x:Ljava/lang/String; = null

.field public static y:Ljava/lang/String; = null

.field public static final z:I = 0x7d0


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Landroid/content/Context;

.field public c:Landroid/os/Handler;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/LinearLayout;

.field public f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/Button;

.field public i:Landroid/widget/ProgressBar;

.field public j:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/auraudio/music/ui/fragment/Q0$i;

.field public m:Z

.field public n:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/ui/fragment/Q0;->o:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string v0, "https://pay.hiby.com/app/plugin/findPluginList"

    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/ui/fragment/Q0;->w:Ljava/lang/String;

    .line 16
    .line 17
    sput-object v0, Lcom/auraudio/music/ui/fragment/Q0;->x:Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "https://pay.hiby.com"

    .line 20
    .line 21
    sput-object v0, Lcom/auraudio/music/ui/fragment/Q0;->y:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "/app/plugin/findPluginList_v3.0?language=%s&channelType=%s&productName=%s&cpuBit=%s"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->a:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/ui/fragment/Q0$g;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/fragment/Q0$g;-><init>(Lcom/auraudio/music/ui/fragment/Q0$a;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->c:Landroid/os/Handler;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->m:Z

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/Q0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->m:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/Q0;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Q0;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/Q0;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/Q0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Q0;->j:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Q0;->i:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Q0;->c:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/ui/fragment/Q0;->o:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private O1()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "updata_pluginlist"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0;->l:Lcom/auraudio/music/ui/fragment/Q0$i;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q0$i;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Q0$i;-><init>(Lcom/auraudio/music/ui/fragment/Q0;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0;->l:Lcom/auraudio/music/ui/fragment/Q0$i;

    .line 21
    .line 22
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0;->l:Lcom/auraudio/music/ui/fragment/Q0$i;

    .line 29
    .line 30
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->d:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a02a1

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/LinearLayout;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->e:Landroid/widget/LinearLayout;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->d:Landroid/view/View;

    .line 15
    .line 16
    const v1, 0x7f0a02a0

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/widget/TextView;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->g:Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->d:Landroid/view/View;

    .line 28
    .line 29
    const v1, 0x7f0a029e

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/Button;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->h:Landroid/widget/Button;

    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q0$a;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Q0$a;-><init>(Lcom/auraudio/music/ui/fragment/Q0;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;-><init>(Landroid/content/Context;Z)V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->j:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->d:Landroid/view/View;

    .line 59
    .line 60
    const v1, 0x7f0a029f

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->j:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 72
    .line 73
    const/4 v1, 0x2

    .line 74
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->setType(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0;->j:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 85
    .line 86
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q0$h;

    .line 87
    .line 88
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Q0$h;-><init>(Lcom/auraudio/music/ui/fragment/Q0;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 95
    .line 96
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q0$b;

    .line 97
    .line 98
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Q0$b;-><init>(Lcom/auraudio/music/ui/fragment/Q0;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->setPullToRefreshListener(Lcom/auraudio/music/ui/widgets/PullToRefreshListView$a;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->d:Landroid/view/View;

    .line 105
    .line 106
    const v1, 0x7f0a02a8

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Landroid/widget/ProgressBar;

    .line 114
    .line 115
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->i:Landroid/widget/ProgressBar;

    .line 116
    .line 117
    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/Q0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Q0;->Q1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/ui/fragment/Q0;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/Q0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Q0;->S1(Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/Q0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Q0;->s1(Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/ui/fragment/Q0;->x:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/Q0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/Q0;->m:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public N1()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_0
    return-object v1
.end method

.method public final P1()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/auraudio/music/ui/fragment/Q0;->y:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/auraudio/music/ui/fragment/Q0;->y:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "/app/plugin/findPluginList"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/auraudio/music/ui/fragment/Q0;->w:Ljava/lang/String;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Q0;->N1()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 45
    .line 46
    const-string v3, " "

    .line 47
    .line 48
    const-string v4, ""

    .line 49
    .line 50
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const/4 v3, 0x4

    .line 55
    new-array v3, v3, [Ljava/lang/Object;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    aput-object v1, v3, v4

    .line 59
    .line 60
    const-string v1, "1"

    .line 61
    .line 62
    const/4 v4, 0x1

    .line 63
    aput-object v1, v3, v4

    .line 64
    .line 65
    const/4 v1, 0x2

    .line 66
    aput-object v2, v3, v1

    .line 67
    .line 68
    sget-object v1, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 69
    .line 70
    const/4 v2, 0x3

    .line 71
    aput-object v1, v3, v2

    .line 72
    .line 73
    const-string v1, "/app/plugin/findPluginList_v3.0?language=%s&channelType=%s&productName=%s&cpuBit=%s"

    .line 74
    .line 75
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sput-object v0, Lcom/auraudio/music/ui/fragment/Q0;->x:Ljava/lang/String;

    .line 87
    .line 88
    return-void
.end method

.method public final Q1(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->i:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->m:Z

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iput-boolean v2, p0, Lcom/auraudio/music/ui/fragment/Q0;->m:Z

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/PullToRefreshListView;->b()V

    .line 20
    .line 21
    .line 22
    :cond_1
    if-eqz p1, :cond_5

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    if-eq p1, v0, :cond_4

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    if-eq p1, v0, :cond_3

    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    if-eq p1, v0, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->e:Landroid/widget/LinearLayout;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->g:Landroid/widget/TextView;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->h:Landroid/widget/Button;

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->j:Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->g:Landroid/widget/TextView;

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const v3, 0x7f13023e

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->e:Landroid/widget/LinearLayout;

    .line 79
    .line 80
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->g:Landroid/widget/TextView;

    .line 84
    .line 85
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->h:Landroid/widget/Button;

    .line 94
    .line 95
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->e:Landroid/widget/LinearLayout;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->g:Landroid/widget/TextView;

    .line 105
    .line 106
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 110
    .line 111
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->h:Landroid/widget/Button;

    .line 115
    .line 116
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->e:Landroid/widget/LinearLayout;

    .line 121
    .line 122
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->g:Landroid/widget/TextView;

    .line 126
    .line 127
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->f:Lcom/auraudio/music/ui/widgets/PullToRefreshListView;

    .line 131
    .line 132
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->h:Landroid/widget/Button;

    .line 136
    .line 137
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    :goto_0
    return-void
.end method

.method public final S1(Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 5

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    const v3, 0x7f130543

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 28
    .line 29
    invoke-direct {v2, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v3, 0x7f13053e

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 39
    .line 40
    const/high16 v4, 0x41200000    # 10.0f

    .line 41
    .line 42
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 50
    .line 51
    .line 52
    const/high16 v1, 0x41700000    # 15.0f

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const v3, 0x7f0603e2

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 71
    .line 72
    new-instance v2, Lcom/auraudio/music/ui/fragment/Q0$c;

    .line 73
    .line 74
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/ui/fragment/Q0$c;-><init>(Lcom/auraudio/music/ui/fragment/Q0;LP6/A;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 81
    .line 82
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q0$d;

    .line 83
    .line 84
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/ui/fragment/Q0$d;-><init>(Lcom/auraudio/music/ui/fragment/Q0;LP6/A;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, LP6/A;->show()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public T1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_7

    .line 6
    .line 7
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    move-object p1, p2

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 23
    .line 24
    const-string v1, "Description"

    .line 25
    .line 26
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/Util;->getDescription(Ljava/lang/String;Landroid/content/Context;)LH4/i;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    new-instance v0, LH4/i;

    .line 33
    .line 34
    invoke-direct {v0}, LH4/i;-><init>()V

    .line 35
    .line 36
    .line 37
    :cond_2
    invoke-virtual {v0}, LH4/i;->a()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    new-instance v2, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, LH4/i;->b(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    const/4 v2, 0x0

    .line 52
    :goto_0
    invoke-virtual {v0}, LH4/i;->a()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-ge v2, v3, :cond_5

    .line 61
    .line 62
    invoke-virtual {v0}, LH4/i;->a()Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Lh5/h;

    .line 71
    .line 72
    invoke-virtual {v3}, Lh5/h;->b()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    invoke-virtual {v0}, LH4/i;->a()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Lh5/h;

    .line 87
    .line 88
    invoke-virtual {v3}, Lh5/h;->b()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    invoke-virtual {v0}, LH4/i;->a()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Lh5/h;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_5
    const/4 v2, 0x0

    .line 117
    :goto_1
    if-nez v2, :cond_6

    .line 118
    .line 119
    new-instance v2, Lh5/h;

    .line 120
    .line 121
    invoke-direct {v2}, Lh5/h;-><init>()V

    .line 122
    .line 123
    .line 124
    :cond_6
    invoke-virtual {v2, p3}, Lh5/h;->d(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, p1}, Lh5/h;->f(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2, p2}, Lh5/h;->e(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, LH4/i;->a()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 141
    .line 142
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/Util;->setDescription(LH4/i;Ljava/lang/String;Landroid/content/Context;)Z

    .line 143
    .line 144
    .line 145
    :cond_7
    :goto_2
    return-void
.end method

.method public U1(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const p2, 0x7f0d014b

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->d:Landroid/view/View;

    .line 10
    .line 11
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/content/Context;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Q0;->P1()V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Q0;->initUI()V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Q0;->O1()V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Q0;->Q1(I)V

    .line 39
    .line 40
    .line 41
    new-instance p1, Ljava/lang/Thread;

    .line 42
    .line 43
    new-instance p2, Lcom/auraudio/music/ui/fragment/Q0$j;

    .line 44
    .line 45
    const-wide/16 v0, 0x0

    .line 46
    .line 47
    sget-object p3, Lcom/auraudio/music/ui/fragment/Q0;->x:Ljava/lang/String;

    .line 48
    .line 49
    invoke-direct {p2, p0, v0, v1, p3}, Lcom/auraudio/music/ui/fragment/Q0$j;-><init>(Lcom/auraudio/music/ui/fragment/Q0;JLjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0;->d:Landroid/view/View;

    .line 59
    .line 60
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->l:Lcom/auraudio/music/ui/fragment/Q0$i;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0;->b:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0;->l:Lcom/auraudio/music/ui/fragment/Q0$i;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final s1(Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/DspUpgradeHelper;->getInstance()Lcom/auraudio/music/helpers/DspUpgradeHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q0$e;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/fragment/Q0$e;-><init>(Lcom/auraudio/music/ui/fragment/Q0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/helpers/DspUpgradeHelper;->startSaveOldPluginDataAndDeleteOldSoFile(Lcom/auraudio/music/helpers/DspUpgradeHelper$DspUpgradeHelperListener;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
