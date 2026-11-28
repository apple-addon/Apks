.class public Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;,
        Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$OnClickItemListener;
    }
.end annotation


# static fields
.field public static final RESULT_ARTIST_TYPE:Ljava/lang/String; = "artisttype"

.field public static final RESULT_MENU_ID:Ljava/lang/String; = "menuid"

.field public static final RESULT_TYPE_ID:Ljava/lang/String; = "type"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private Count:I

.field private albumList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;",
            ">;"
        }
    .end annotation
.end field

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private gridLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

.field private isLoading:Z

.field private listHashMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;>;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private menuid:I

.field private myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;

.field private navbar_back:Landroid/widget/ImageButton;

.field private navber_title:Landroid/widget/TextView;

.field play_bar_layout:Landroid/widget/RelativeLayout;

.field private playlistList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;"
        }
    .end annotation
.end field

.field private playlistRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field private singerclassify_mBar:Landroid/widget/ProgressBar;

.field private startCount:I

.field private toalCount:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->logger:Lorg/apache/log4j/Logger;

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
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->isLoading:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistList:Ljava/util/List;

    .line 13
    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->albumList:Ljava/util/List;

    .line 20
    .line 21
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->startCount:I

    .line 22
    .line 23
    const/16 v1, 0x1e

    .line 24
    .line 25
    iput v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->Count:I

    .line 26
    .line 27
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->toalCount:I

    .line 28
    .line 29
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->listHashMap:Ljava/util/Map;

    .line 35
    .line 36
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->toalCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->toalCount:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->requestDatasOnline(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->startCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->listHashMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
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
    const v0, 0x7f0801fa

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget-object v0, LO2/c;->c:LO2/c;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private getDeviceWightForCount()I
    .locals 2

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
    div-int/lit16 v0, v0, 0x1c2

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initListener(Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$1;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "menuid"

    .line 17
    .line 18
    const/4 v1, -0x1

    .line 19
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->menuid:I

    .line 24
    .line 25
    const-string v0, "artisttype"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->navber_title:Landroid/widget/TextView;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p1, ""

    .line 44
    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->updateDatas()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d0282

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
    new-instance v1, Lcom/auraudio/music/dingfang/j0;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/j0;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)V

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
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->navber_title:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 76
    .line 77
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 78
    .line 79
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->getDeviceWightForCount()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    invoke-direct {v0, p0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 84
    .line 85
    .line 86
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->gridLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 87
    .line 88
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->gridLayoutManager:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 94
    .line 95
    const/4 v1, 0x1

    .line 96
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;->b0(I)V

    .line 97
    .line 98
    .line 99
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;

    .line 100
    .line 101
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Landroid/content/Context;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;

    .line 105
    .line 106
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 107
    .line 108
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;

    .line 112
    .line 113
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$2;

    .line 114
    .line 115
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$2;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->setOnItemClickListener(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$OnClickItemListener;)V

    .line 119
    .line 120
    .line 121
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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->isLoading:Z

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
            "Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;->access$1100(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$MyPlayListViewAdapter;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->isLoading:Z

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->isLoading:Z

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->startCount:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->listHashMap:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->playlistList:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->startCount:I

    .line 27
    .line 28
    :goto_0
    const-string p1, "hiby://hibymusic/content/menu/playlist/id"

    .line 29
    .line 30
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "www.dfim.com"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->menuid:I

    .line 47
    .line 48
    int-to-long v1, v1

    .line 49
    invoke-static {p1, v1, v2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v1, Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->startCount:I

    .line 59
    .line 60
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const-string v3, "startIndex"

    .line 65
    .line 66
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->Count:I

    .line 70
    .line 71
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const-string v3, "maxCount"

    .line 76
    .line 77
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;

    .line 81
    .line 82
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)V

    .line 83
    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    invoke-interface {v0, p1, v1, v3, v2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->lambda$initView$0(Z)V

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->navber_title:Landroid/widget/TextView;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->requestDatasOnline(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->updatePlayBar(Z)V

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
    iput-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->initView()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->initListener(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->initBottom()V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->registerEventBus()V

    .line 23
    .line 24
    .line 25
    const p1, 0x7f0a01ec

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->unregisterEventBus()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method
