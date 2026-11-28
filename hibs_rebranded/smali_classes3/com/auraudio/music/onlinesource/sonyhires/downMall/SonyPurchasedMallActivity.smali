.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;,
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$d;
    }
.end annotation


# static fields
.field public static final s:Lorg/apache/log4j/Logger;

.field public static final t:Ljava/lang/String; = "requestDatasOnline"


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$d;

.field public c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;

.field public d:Landroid/widget/ProgressBar;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ImageButton;

.field public h:Z

.field public i:I

.field public j:I

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;"
        }
    .end annotation
.end field

.field public l:Landroid/content/Context;

.field public m:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

.field public n:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public o:Lcom/auraudio/music/widget/m;

.field public p:Landroid/widget/TextView;

.field public q:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;>;"
        }
    .end annotation
.end field

.field public r:Landroid/widget/RelativeLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->s:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->h:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->i:I

    .line 8
    .line 9
    const/16 v0, 0xa

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->j:I

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->k:Ljava/util/List;

    .line 19
    .line 20
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->q:Ljava/util/Map;

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->N3(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->L3(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->O3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->i:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->requestDatasOnline(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->d:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->r:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->o:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->r:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->o:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initListener()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$d;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->a:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->a:Landroid/widget/ListView;

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$a;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->g:Landroid/widget/ImageButton;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$b;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->updateDownloadedAudios(Lc6/a;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "update"

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->P3(Z)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d0283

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
    new-instance v1, Lj6/l;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lj6/l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->a:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->d:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->d:Landroid/widget/ProgressBar;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a07c1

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->p:Landroid/widget/TextView;

    .line 65
    .line 66
    const v0, 0x7f0a094a

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/TextView;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->e:Landroid/widget/TextView;

    .line 76
    .line 77
    const-string v1, "\u5df2\u8d2d\u4e70\u97f3\u4e50"

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    const v0, 0x7f0a03e9

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Landroid/widget/ImageButton;

    .line 90
    .line 91
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->g:Landroid/widget/ImageButton;

    .line 92
    .line 93
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;

    .line 94
    .line 95
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;

    .line 99
    .line 100
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->a:Landroid/widget/ListView;

    .line 101
    .line 102
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 103
    .line 104
    .line 105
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->d:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->h:Z

    .line 15
    .line 16
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->a:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->d:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->h:Z

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->p:Landroid/widget/TextView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method private requestDatasOnline(Z)V
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->i:I

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->q:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->d:Landroid/widget/ProgressBar;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->n:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->n:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :goto_0
    move-object v2, p1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const-string p1, ""

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->n:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iget v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->i:I

    .line 60
    .line 61
    iget v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->j:I

    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->n:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    new-instance v6, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;

    .line 70
    .line 71
    invoke-direct {v6, p0, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getPaidMusicsNoDecrypt(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->r:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->m:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->m:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final L3(Ljava/lang/String;)I
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getCacheDownloadList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :try_start_0
    new-instance v2, Lorg/json/JSONArray;

    .line 11
    .line 12
    invoke-direct {v2, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    :try_start_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-ge p1, v4, :cond_2

    .line 22
    .line 23
    invoke-virtual {v2, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const/4 v5, 0x0

    .line 28
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-ge v5, v6, :cond_1

    .line 33
    .line 34
    const-string v6, "id"

    .line 35
    .line 36
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    check-cast v7, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 45
    .line 46
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 54
    if-eqz v6, :cond_0

    .line 55
    .line 56
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catch_0
    move-exception p1

    .line 62
    move v1, v3

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_1
    move-exception p1

    .line 68
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    move v3, v1

    .line 72
    :cond_2
    return v3
.end method

.method public final M3(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p1

    .line 13
    :catch_0
    move-exception p1

    .line 14
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const-string p1, ""

    .line 18
    .line 19
    return-object p1
.end method

.method public final N3(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const-string p1, ""

    .line 13
    .line 14
    return-object p1
.end method

.method public final O3(I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->k:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final P3(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->requestDatasOnline(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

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
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const v0, 0x7f0a03e9

    .line 13
    .line 14
    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->updatePlayBar(Z)V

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
    iput-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->l:Landroid/content/Context;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->initView()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->initListener()V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->initBottom()V

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    const p1, 0x7f0a01ec

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->o:Lcom/auraudio/music/widget/m;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
