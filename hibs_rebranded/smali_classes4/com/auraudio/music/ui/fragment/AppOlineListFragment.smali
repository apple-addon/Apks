.class public Lcom/auraudio/music/ui/fragment/AppOlineListFragment;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;,
        Lcom/auraudio/music/ui/fragment/AppOlineListFragment$c;,
        Lcom/auraudio/music/ui/fragment/AppOlineListFragment$d;
    }
.end annotation


# static fields
.field public static final j:Ljava/lang/String; = "AppFragment"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/app/Activity;

.field public c:Landroid/view/View;

.field public d:Landroid/widget/ListView;

.field public e:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

.field public f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/tools/AppOnlineInfo;",
            ">;"
        }
    .end annotation
.end field

.field public g:Landroid/widget/TextView;

.field public h:Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;

.field public i:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->f:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$b;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$b;-><init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->i:Landroid/os/Handler;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->s1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->i:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method private E1()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->s1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->G1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->b:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;-><init>(Landroid/content/Context;Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->e:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->c:Landroid/view/View;

    .line 13
    .line 14
    const v1, 0x7f0a029a

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/widget/ListView;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->d:Landroid/widget/ListView;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->e:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->setType(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->d:Landroid/widget/ListView;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->e:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->d:Landroid/widget/ListView;

    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$c;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$c;-><init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->d:Landroid/widget/ListView;

    .line 49
    .line 50
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$d;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$d;-><init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->c:Landroid/view/View;

    .line 59
    .line 60
    const v1, 0x7f0a00ac

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/widget/TextView;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->g:Landroid/widget/TextView;

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->N1()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method private s1()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->initDownloadUtils(Landroid/content/Context;)Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "cayin"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->setData(Ljava/lang/String;)Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;-><init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getAppDataFromURL(Lc6/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->C1()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->e:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->N1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;Lcom/auraudio/music/tools/AppOnlineInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->H1(Lcom/auraudio/music/tools/AppOnlineInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final C1()Ljava/util/ArrayList;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/tools/AppInstalledInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getInstalledPackages(I)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    new-instance v3, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Landroid/content/pm/PackageInfo;

    .line 36
    .line 37
    iget-object v5, v4, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 38
    .line 39
    iget v6, v5, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 40
    .line 41
    const/4 v7, 0x1

    .line 42
    and-int/2addr v6, v7

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v7, 0x0

    .line 47
    :goto_1
    new-instance v6, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 48
    .line 49
    iget v9, v5, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 50
    .line 51
    invoke-virtual {v0, v5}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-interface {v5}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    iget-object v5, v4, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 60
    .line 61
    iget-object v11, v5, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v5, v0}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    iget v14, v4, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 68
    .line 69
    move-object v8, v6

    .line 70
    move v13, v7

    .line 71
    invoke-direct/range {v8 .. v14}, Lcom/auraudio/music/tools/AppInstalledInfo;-><init>(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;ZI)V

    .line 72
    .line 73
    .line 74
    if-nez v7, :cond_0

    .line 75
    .line 76
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    return-object v3
.end method

.method public final F1(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->C1()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->getPackage_name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public final G1()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "android.net.wifi.STATE_CHANGE"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->h:Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;-><init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->h:Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;

    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->h:Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;

    .line 23
    .line 24
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final H1(Lcom/auraudio/music/tools/AppOnlineInfo;)V
    .locals 6

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x5f

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    const-string v2, "\u5e94\u7528\u4fe1\u606f"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, Landroid/widget/TextView;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 27
    .line 28
    invoke-direct {v1, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 32
    .line 33
    const/high16 v3, 0x41200000    # 10.0f

    .line 34
    .line 35
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 40
    .line 41
    .line 42
    new-instance v2, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v3, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v4, "name: "

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppOnlineInfo;->getApp_label()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v4, "\n"

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    new-instance v3, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v5, "apkSize: "

    .line 82
    .line 83
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppOnlineInfo;->getApkSize()F

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    new-instance v3, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v5, "Version: "

    .line 109
    .line 110
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppOnlineInfo;->getVersion()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    const/high16 p1, 0x41700000    # 15.0f

    .line 138
    .line 139
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 140
    .line 141
    .line 142
    const p1, -0x777778

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, LP6/A;->show()V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final M1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->h:Lcom/auraudio/music/ui/fragment/AppOlineListFragment$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final N1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LR5/a;->a(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "updataViewShow: networkAvailable: "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "AppFragment"

    .line 25
    .line 26
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    const/16 v1, 0x8

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->g:Landroid/widget/TextView;

    .line 35
    .line 36
    const v3, 0x7f13023e

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->f:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-lez v0, :cond_0

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->d:Landroid/widget/ListView;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->g:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->d:Landroid/widget/ListView;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->g:Landroid/widget/TextView;

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->g:Landroid/widget/TextView;

    .line 73
    .line 74
    const v3, 0x7f13047a

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(I)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->d:Landroid/widget/ListView;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->g:Landroid/widget/TextView;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    :goto_0
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x65

    .line 5
    .line 6
    if-lt p1, p2, :cond_1

    .line 7
    .line 8
    const/16 p2, 0x66

    .line 9
    .line 10
    if-lt p1, p2, :cond_0

    .line 11
    .line 12
    sub-int/2addr p1, p2

    .line 13
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->f:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-le p2, p1, :cond_0

    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->f:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppOnlineInfo;->getPackage_name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->F1(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->e:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->getAppSavePath(Lcom/auraudio/music/tools/AppOnlineInfo;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Ljava/io/File;

    .line 46
    .line 47
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_0

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 57
    .line 58
    .line 59
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->e:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->f:Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 67
    .line 68
    .line 69
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->s1()V

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d0080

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->c:Landroid/view/View;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->a:Landroid/content/Context;

    .line 27
    .line 28
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroid/app/Activity;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->b:Landroid/app/Activity;

    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->initUI()V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->E1()V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->c:Landroid/view/View;

    .line 52
    .line 53
    return-object p1
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->M1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
