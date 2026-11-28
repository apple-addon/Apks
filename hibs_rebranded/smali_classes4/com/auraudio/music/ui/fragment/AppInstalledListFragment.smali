.class public Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;,
        Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;
    }
.end annotation


# static fields
.field public static final l:Ljava/lang/String; = "AppFragment"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/app/Activity;

.field public c:Landroid/os/Handler;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/ListView;

.field public f:Landroid/widget/TextView;

.field public g:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;

.field public h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/tools/AppInstalledInfo;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public j:LD4/a;

.field public k:Ljava/util/Comparator;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->c:Landroid/os/Handler;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->h:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->i:Ljava/util/ArrayList;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$a;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$a;-><init>(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->k:Ljava/util/Comparator;

    .line 31
    .line 32
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->d:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a029b

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->f:Landroid/widget/TextView;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->a:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->b:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;-><init>(Landroid/content/Context;Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->g:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->d:Landroid/view/View;

    .line 26
    .line 27
    const v1, 0x7f0a029a

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroid/widget/ListView;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->e:Landroid/widget/ListView;

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->g:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->setType(I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->e:Landroid/widget/ListView;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->g:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->e:Landroid/widget/ListView;

    .line 52
    .line 53
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;-><init>(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->e:Landroid/widget/ListView;

    .line 62
    .line 63
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;

    .line 64
    .line 65
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;-><init>(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)LD4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->j:LD4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->C1(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A1(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "com.auraudio.music"

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-string v0, "com.aspiro.tidal"

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x118

    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/Util;->setDensity(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p2}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const/high16 v0, 0x10200000

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 40
    .line 41
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->a:Landroid/content/Context;

    .line 42
    .line 43
    const-class v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 44
    .line 45
    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method

.method public B1(LD4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->j:LD4/a;

    .line 2
    .line 3
    return-void
.end method

.method public final C1(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "package:"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Landroid/content/Intent;

    .line 29
    .line 30
    const-string v1, "android.intent.action.DELETE"

    .line 31
    .line 32
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->b:Landroid/app/Activity;

    .line 36
    .line 37
    const/16 v1, 0x65

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final E1()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/AppInstalledInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->setAddAppButton(Z)V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f130052

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->setApp_label(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->setSystemApp(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->b:Landroid/app/Activity;

    .line 25
    .line 26
    const v2, 0x7f080089

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->h:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 42
    .line 43
    const/16 v1, 0x18

    .line 44
    .line 45
    if-lt v0, v1, :cond_0

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->h:Ljava/util/ArrayList;

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->k:Ljava/util/Comparator;

    .line 50
    .line 51
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/F0;->a(Ljava/util/ArrayList;Ljava/util/Comparator;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->g:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->h:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->setData(Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->g:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 64
    .line 65
    .line 66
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
    if-lt p1, p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->s1()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->E1()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d007d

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->d:Landroid/view/View;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->a:Landroid/content/Context;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->b:Landroid/app/Activity;

    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->initUI()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->z1()V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->d:Landroid/view/View;

    .line 52
    .line 53
    return-object p1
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

.method public final s1()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->a:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getInstalledPackages(I)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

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
    move-result v3

    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/content/pm/PackageInfo;

    .line 36
    .line 37
    iget-object v4, v3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 38
    .line 39
    iget v5, v4, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 40
    .line 41
    const/4 v6, 0x1

    .line 42
    and-int/2addr v5, v6

    .line 43
    if-eqz v5, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v6, 0x0

    .line 47
    :goto_1
    new-instance v5, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 48
    .line 49
    iget v8, v4, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 50
    .line 51
    invoke-virtual {v0, v4}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    iget-object v4, v3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 60
    .line 61
    iget-object v10, v4, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v4, v0}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    iget v13, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 68
    .line 69
    move-object v7, v5

    .line 70
    move v12, v6

    .line 71
    invoke-direct/range {v7 .. v13}, Lcom/auraudio/music/tools/AppInstalledInfo;-><init>(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;ZI)V

    .line 72
    .line 73
    .line 74
    if-eqz v6, :cond_2

    .line 75
    .line 76
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->i:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v5}, Lcom/auraudio/music/tools/AppInstalledInfo;->getPackage_name()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_0

    .line 87
    .line 88
    :cond_2
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->h:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    return-void
.end method

.method public final z1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->s1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->E1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
