.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$h;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;
    }
.end annotation


# static fields
.field public static final M:Lorg/apache/log4j/Logger;

.field public static final O:Ljava/lang/String;


# instance fields
.field public C:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

.field public D:Ljava/lang/String;

.field public E:Ljava/lang/String;

.field public H:Ljava/lang/String;

.field public I:Ljava/lang/String;

.field public K:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;",
            ">;>;"
        }
    .end annotation
.end field

.field public L:Landroid/widget/RelativeLayout;

.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$h;

.field public c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;

.field public d:Landroid/widget/ProgressBar;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/ImageButton;

.field public i:Z

.field public j:Lcom/auraudio/music/widget/m;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:I

.field public p:I

.field public q:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

.field public r:Landroidx/drawerlayout/widget/DrawerLayout;

.field public s:Landroid/widget/LinearLayout;

.field public t:Landroid/widget/GridView;

.field public u:Landroid/widget/GridView;

.field public v:Landroid/widget/GridView;

.field public w:I

.field public x:I

.field public y:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

.field public z:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->M:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    invoke-virtual {v0}, Lorg/apache/log4j/Category;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->O:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->e:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->i:Z

    .line 13
    .line 14
    const-string v0, ""

    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->m:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->n:Ljava/lang/String;

    .line 19
    .line 20
    const/16 v1, 0x1e

    .line 21
    .line 22
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->o:I

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->p:I

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->D:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->E:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->H:Ljava/lang/String;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->I:Ljava/lang/String;

    .line 34
    .line 35
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->K:Ljava/util/Map;

    .line 41
    .line 42
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->R3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->g:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->o:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->p:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->requestDatasOnline(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->K:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f08048f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private getDeviceWightForCount()I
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
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    div-int/lit16 v0, v0, 0x190

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    if-ge v0, v1, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    :cond_0
    if-le v0, v1, :cond_1

    .line 24
    .line 25
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 26
    .line 27
    const-string v3, "25113PN0EC"

    .line 28
    .line 29
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 36
    .line 37
    const-string v3, "Xiaomi"

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    return v1

    .line 46
    :cond_1
    return v0
.end method

.method private initBottom()V
    .locals 2

    .line 1
    const v0, 0x7f0a054e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->L:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->L:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initListener(Landroid/content/Intent;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$h;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->a:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->a:Landroid/widget/ListView;

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$a;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->h:Landroid/widget/ImageButton;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "albumSubId"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->k:Ljava/lang/String;

    .line 35
    .line 36
    const-string v0, "categoryId"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->l:Ljava/lang/String;

    .line 43
    .line 44
    const-string v0, "name"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->f:Landroid/widget/TextView;

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->updateDatas()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d027e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a07d2

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 15
    .line 16
    new-instance v1, Lh6/d;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lh6/d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x7f0a07bf

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/ListView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->a:Landroid/widget/ListView;

    .line 34
    .line 35
    const v0, 0x7f0a07c0

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/ProgressBar;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a094a

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/TextView;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->f:Landroid/widget/TextView;

    .line 65
    .line 66
    const v0, 0x7f0a03e9

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/ImageButton;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->h:Landroid/widget/ImageButton;

    .line 76
    .line 77
    const v0, 0x7f0a0814

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/widget/LinearLayout;

    .line 85
    .line 86
    const v1, 0x7f0a0815

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Landroid/widget/TextView;

    .line 94
    .line 95
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->g:Landroid/widget/TextView;

    .line 96
    .line 97
    const v1, 0x7f0a0338

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Landroid/widget/LinearLayout;

    .line 105
    .line 106
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    .line 111
    .line 112
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;

    .line 113
    .line 114
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 115
    .line 116
    .line 117
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;

    .line 118
    .line 119
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->a:Landroid/widget/ListView;

    .line 120
    .line 121
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->Q3()V

    .line 125
    .line 126
    .line 127
    const v0, 0x7f0a01ec

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method private synthetic lambda$initView$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private onRequestFailed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->i:Z

    .line 15
    .line 16
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;->a(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$j;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->a:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->i:Z

    .line 20
    .line 21
    return-void
.end method

.method private requestDatasOnline(Z)V
    .locals 14

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->p:I

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->K:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->l:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->k:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->m:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->n:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->D:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v8, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->E:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v9, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->H:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v10, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->I:Ljava/lang/String;

    .line 36
    .line 37
    iget v11, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->p:I

    .line 38
    .line 39
    iget v12, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->o:I

    .line 40
    .line 41
    new-instance v13, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;

    .line 42
    .line 43
    invoke-direct {v13, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 44
    .line 45
    .line 46
    const-string v2, "S"

    .line 47
    .line 48
    invoke-virtual/range {v1 .. v13}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestAlbumList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->requestDatasOnline(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->L:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->q:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->q:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final P3()I
    .locals 1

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

.method public final Q3()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->getDeviceWightForCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x:I

    .line 6
    .line 7
    const v0, 0x7f0a028d

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->r:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 17
    .line 18
    const v0, 0x7f0a028c

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/LinearLayout;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    const v0, 0x7f0a028b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/Button;

    .line 37
    .line 38
    const v1, 0x7f0a028a

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Landroid/widget/Button;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/4 v3, 0x1

    .line 58
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 66
    .line 67
    .line 68
    const v0, 0x7f0a06b2

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/GridView;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->t:Landroid/widget/GridView;

    .line 78
    .line 79
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 80
    .line 81
    new-instance v1, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const v3, 0x7f03000d

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 99
    .line 100
    .line 101
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/util/List;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 105
    .line 106
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->t:Landroid/widget/GridView;

    .line 107
    .line 108
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->t:Landroid/widget/GridView;

    .line 112
    .line 113
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x:I

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->t:Landroid/widget/GridView;

    .line 119
    .line 120
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$b;

    .line 121
    .line 122
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 126
    .line 127
    .line 128
    const v0, 0x7f0a0099

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Landroid/widget/GridView;

    .line 136
    .line 137
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->u:Landroid/widget/GridView;

    .line 138
    .line 139
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 140
    .line 141
    new-instance v1, Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    const v3, 0x7f03000c

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 159
    .line 160
    .line 161
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/util/List;)V

    .line 162
    .line 163
    .line 164
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->u:Landroid/widget/GridView;

    .line 167
    .line 168
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->u:Landroid/widget/GridView;

    .line 172
    .line 173
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$c;

    .line 174
    .line 175
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 179
    .line 180
    .line 181
    const v0, 0x7f0a00ea

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    check-cast v0, Landroid/widget/TextView;

    .line 189
    .line 190
    const/4 v1, 0x0

    .line 191
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    const v0, 0x7f0a06e0

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Landroid/widget/GridView;

    .line 202
    .line 203
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->v:Landroid/widget/GridView;

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 206
    .line 207
    .line 208
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 209
    .line 210
    new-instance v1, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    const v3, 0x7f030009

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 228
    .line 229
    .line 230
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Ljava/util/List;)V

    .line 231
    .line 232
    .line 233
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 234
    .line 235
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->v:Landroid/widget/GridView;

    .line 236
    .line 237
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 238
    .line 239
    .line 240
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->v:Landroid/widget/GridView;

    .line 241
    .line 242
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x:I

    .line 243
    .line 244
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 245
    .line 246
    .line 247
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->v:Landroid/widget/GridView;

    .line 248
    .line 249
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$d;

    .line 250
    .line 251
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 255
    .line 256
    .line 257
    return-void
.end method

.method public final R3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "id"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    const-string v1, "resourceType"

    .line 18
    .line 19
    const-string v2, "album"

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    const-string v1, "icon"

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getSmall()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final S3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->getDeviceWightForCount()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->P3()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    mul-int/lit8 v1, v1, 0x8

    .line 18
    .line 19
    div-int/lit8 v1, v1, 0xa

    .line 20
    .line 21
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->t:Landroid/widget/GridView;

    .line 29
    .line 30
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->u:Landroid/widget/GridView;

    .line 36
    .line 37
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->v:Landroid/widget/GridView;

    .line 43
    .line 44
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->x:I

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v1, LO2/c;->f:LO2/c;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$f;

    .line 25
    .line 26
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;Landroid/widget/ImageView;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    new-instance p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$g;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    invoke-static {p0, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/d;->J(Landroid/content/Context;ILcom/auraudio/music/onlinesource/sonyhires/d$r;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :sswitch_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :sswitch_2
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->i:Z

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->r:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroidx/drawerlayout/widget/DrawerLayout;->M(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->c(I)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->c(I)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->c(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->D:Ljava/lang/String;

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->E:Ljava/lang/String;

    .line 68
    .line 69
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity$i;->b()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->H:Ljava/lang/String;

    .line 76
    .line 77
    const/4 p1, 0x1

    .line 78
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->requestDatasOnline(Z)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->r:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 82
    .line 83
    invoke-virtual {p1}, Landroidx/drawerlayout/widget/DrawerLayout;->h()V

    .line 84
    .line 85
    .line 86
    :goto_0
    return-void

    .line 87
    :sswitch_data_0
    .sparse-switch
        0x7f0a028a -> :sswitch_4
        0x7f0a028b -> :sswitch_3
        0x7f0a0338 -> :sswitch_2
        0x7f0a03e9 -> :sswitch_1
        0x7f0a0814 -> :sswitch_0
    .end sparse-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->w:I

    .line 5
    .line 6
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->S3()V

    .line 11
    .line 12
    .line 13
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->w:I

    .line 16
    .line 17
    :cond_0
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->updatePlayBar(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->initListener(Landroid/content/Intent;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->initBottom()V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    const-string p1, ""

    .line 21
    .line 22
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->m:Ljava/lang/String;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->n:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->S3()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
