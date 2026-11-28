.class public Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MOnItemClickListener;,
        Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String;

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private arrayMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lorg/json/JSONArray;",
            ">;"
        }
    .end annotation
.end field

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private infoList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/CustomPlaylistInfo;",
            ">;"
        }
    .end annotation
.end field

.field private isLoading:Z

.field private lastResultCount:I

.field private mOnItemClickListener:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MOnItemClickListener;

.field private mOrientation:I

.field private myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;

.field private navbar_add:Landroid/widget/ImageButton;

.field private navbar_back:Landroid/widget/ImageButton;

.field private navber_title:Landroid/widget/TextView;

.field private pageCount:I

.field play_bar_layout:Landroid/widget/RelativeLayout;

.field private singerclassify_lv:Landroid/widget/ListView;

.field private singerclassify_mBar:Landroid/widget/ProgressBar;

.field private startPos:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    invoke-virtual {v0}, Lorg/apache/log4j/Category;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->TAG:Ljava/lang/String;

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
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->isLoading:Z

    .line 6
    .line 7
    const/16 v1, 0x1e

    .line 8
    .line 9
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->pageCount:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->startPos:I

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->lastResultCount:I

    .line 15
    .line 16
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->arrayMap:Ljava/util/Map;

    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->infoList:Ljava/util/List;

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->lastResultCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$102(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->lastResultCount:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->startPlaylistForTrackListActivity(Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->pageCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->requestDatasOnline(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->startPos:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->arrayMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->infoList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->onRequestSuccess(Ljava/util/List;)V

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initContentUI(Landroid/content/Context;LP6/A;Landroid/widget/EditText;)V
    .locals 4

    .line 1
    const v0, 0x7f130338

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, LP6/A;->s()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0a0923

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-virtual {p2}, LP6/A;->s()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const v2, 0x7f0a0946

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/widget/TextView;

    .line 36
    .line 37
    const-string v2, "20"

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p2, LP6/A;->f:Landroid/widget/TextView;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const v3, 0x7f130460

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p2, LP6/A;->d:Landroid/widget/TextView;

    .line 59
    .line 60
    iget-object v2, p2, LP6/A;->c:Landroid/widget/TextView;

    .line 61
    .line 62
    new-instance v3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;

    .line 63
    .line 64
    invoke-direct {v3, p0, p3, v0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$3;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Landroid/widget/EditText;Landroid/widget/TextView;Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Lcom/auraudio/music/dingfang/x;

    .line 71
    .line 72
    invoke-direct {v0, p2}, Lcom/auraudio/music/dingfang/x;-><init>(LP6/A;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Lcom/auraudio/music/dingfang/y;

    .line 79
    .line 80
    invoke-direct {v0, p0, p3, p1, p2}, Lcom/auraudio/music/dingfang/y;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Landroid/widget/EditText;Landroid/content/Context;LP6/A;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method private initListener(Landroid/content/Intent;)V
    .locals 1

    .line 1
    new-instance p1, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MOnItemClickListener;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MOnItemClickListener;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->mOnItemClickListener:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MOnItemClickListener;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navber_title:Landroid/widget/TextView;

    .line 29
    .line 30
    const-string v0, "HiFi\u97f3\u4e50\u6b4c\u5355"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navber_title:Landroid/widget/TextView;

    .line 36
    .line 37
    const/16 v0, 0x11

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->updateDatas()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private initView()V
    .locals 3

    .line 1
    const v0, 0x7f0d0189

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
    new-instance v1, Lcom/auraudio/music/dingfang/A;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/A;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_lv:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navber_title:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 76
    .line 77
    const v0, 0x7f0a03ed

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/widget/ImageButton;

    .line 85
    .line 86
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_add:Landroid/widget/ImageButton;

    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_add:Landroid/widget/ImageButton;

    .line 93
    .line 94
    const v2, 0x7f0803d4

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_add:Landroid/widget/ImageButton;

    .line 101
    .line 102
    const/4 v1, 0x0

    .line 103
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_add:Landroid/widget/ImageButton;

    .line 107
    .line 108
    const/4 v1, 0x1

    .line 109
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_add:Landroid/widget/ImageButton;

    .line 113
    .line 114
    const v1, 0x7f130460

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;

    .line 125
    .line 126
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 132
    .line 133
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->navbar_add:Landroid/widget/ImageButton;

    .line 137
    .line 138
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method private static synthetic lambda$initContentUI$2(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$initContentUI$3(Landroid/widget/EditText;Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    if-eqz p4, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const p3, 0x7f130338

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/tools/StringUtilities;->containsEmoji(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p4

    .line 34
    if-eqz p4, :cond_1

    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p3, 0x7f130518

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 52
    .line 53
    .line 54
    move-result-object p4

    .line 55
    invoke-virtual {p4, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->addSongSheet(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance p4, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;

    .line 60
    .line 61
    invoke-direct {p4, p0, p2, p3}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$4;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Landroid/content/Context;LP6/A;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, p4}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 65
    .line 66
    .line 67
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

.method private static synthetic lambda$showCreatePlaylistDialog$1(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->showKeyboard(Landroid/widget/EditText;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static onEditTextTextChangeInCreatePlaylist(Landroid/widget/EditText;I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->stringFilterInCreatePlaylist(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-le v2, p1, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    add-int/lit8 v0, v0, -0x1

    .line 35
    .line 36
    if-le v0, p1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move p1, v0

    .line 40
    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-le p1, v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    :cond_2
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method private onRequestFailed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->isLoading:Z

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
            "Lcom/auraudio/music/dingfang/CustomPlaylistInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->access$900(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->isLoading:Z

    .line 20
    .line 21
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

.method private requestDatasOnline(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->startPos:I

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->arrayMap:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->infoList:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->startPos:I

    .line 24
    .line 25
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->startPos:I

    .line 30
    .line 31
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->pageCount:I

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->getSongSheetList(II)Lcom/auraudio/music/smartplayer/user/Call;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;

    .line 38
    .line 39
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$2;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private static showKeyboard(Landroid/widget/EditText;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "input_method"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, p0, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method private startPlaylistForTrackListActivity(Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/dingfang/OnlineCustomTrackListActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->playlistId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "contentid"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    const-string v1, "playlistname"

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static stringFilterInCreatePlaylist(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/regex/PatternSyntaxException;
        }
    .end annotation

    .line 1
    const-string v0, "[`~!$%^&*()+=|{}\':;\',\\[\\].<>/?~\uff01#\uffe5%\u2026\u2026&*\uff08\uff09\u2014\u2014+|{}\u3010\u3011\u2018\uff1b\uff1a\u201d\u201c\u2019\u3002\uff0c\u3001\uff1f]"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, ""

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic u3(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->lambda$showCreatePlaylistDialog$1(Landroid/widget/EditText;)V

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

.method private updateDatas()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->requestDatasOnline(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Landroid/widget/EditText;Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->lambda$initContentUI$3(Landroid/widget/EditText;Landroid/content/Context;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->lambda$initContentUI$2(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->lambda$initView$0(Z)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a03e9

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const v0, 0x7f0a03ed

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->showCreatePlaylistDialog()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 21
    .line 22
    .line 23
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
    iget v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->mOrientation:I

    .line 5
    .line 6
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 7
    .line 8
    if-eq v0, p1, :cond_0

    .line 9
    .line 10
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->mOrientation:I

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->updatePlayBar(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->initListener(Landroid/content/Intent;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->initBottom()V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->registerEventBus()V

    .line 21
    .line 22
    .line 23
    const p1, 0x7f0a01ec

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->unregisterEventBus()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget p1, p1, LH4/D;->b:I

    .line 2
    .line 3
    const/16 v0, 0x38

    .line 4
    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->updateDatas()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public showCreatePlaylistDialog()V
    .locals 5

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
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0d00c9

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const v2, 0x7f0a02bf

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroid/widget/EditText;

    .line 33
    .line 34
    invoke-direct {p0, p0, v0, v1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->initContentUI(Landroid/content/Context;LP6/A;Landroid/widget/EditText;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 v3, 0x5

    .line 42
    invoke-virtual {v2, v3}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, LP6/A;->show()V

    .line 46
    .line 47
    .line 48
    new-instance v0, Landroid/os/Handler;

    .line 49
    .line 50
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 55
    .line 56
    .line 57
    new-instance v2, Lcom/auraudio/music/dingfang/z;

    .line 58
    .line 59
    invoke-direct {v2, v1}, Lcom/auraudio/music/dingfang/z;-><init>(Landroid/widget/EditText;)V

    .line 60
    .line 61
    .line 62
    const-wide/16 v3, 0x1f4

    .line 63
    .line 64
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 65
    .line 66
    .line 67
    return-void
.end method
