.class public Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private btn_loadmore:Landroid/widget/Button;

.field private classifyInfo:Lcom/auraudio/music/dingfang/ClassifyInfo;

.field private isLoading:Z

.field private mAddMaxCount:I

.field private mClassifyID:I

.field private mClassifyName:Ljava/lang/String;

.field private mCurrentMaxCount:I

.field private mList_songer:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;",
            ">;"
        }
    .end annotation
.end field

.field private mProgressBar:Landroid/widget/ProgressBar;

.field private mStartCount:I

.field private mgridview:Landroid/widget/GridView;

.field private myGridViewAdapter:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;

.field private navbar_back:Landroid/widget/ImageButton;

.field private navber_title:Landroid/widget/TextView;

.field private options:LS7/c;

.field play_bar_layout:Landroid/widget/RelativeLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->logger:Lorg/apache/log4j/Logger;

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
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->isLoading:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mStartCount:I

    .line 8
    .line 9
    const/16 v0, 0x42

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mCurrentMaxCount:I

    .line 12
    .line 13
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mAddMaxCount:I

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mList_songer:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mClassifyName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Landroid/widget/GridView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Lcom/auraudio/music/dingfang/ClassifyInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->classifyInfo:Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;Lcom/auraudio/music/dingfang/ClassifyInfo;)Lcom/auraudio/music/dingfang/ClassifyInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->classifyInfo:Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mCurrentMaxCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->isLoading:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->myGridViewAdapter:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method private initBottomBar()V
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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initData()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mList_songer:Ljava/util/ArrayList;

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->myGridViewAdapter:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "ClassifyID"

    .line 44
    .line 45
    const/4 v2, -0x1

    .line 46
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iput v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mClassifyID:I

    .line 51
    .line 52
    const-string v1, "name"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mClassifyName:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->navber_title:Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mClassifyID:I

    .line 66
    .line 67
    int-to-long v0, v0

    .line 68
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mStartCount:I

    .line 69
    .line 70
    iget v3, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mAddMaxCount:I

    .line 71
    .line 72
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->getArtistListByGroudId(JII)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private initImageLoader()V
    .locals 3

    .line 1
    new-instance v0, LS7/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f080491

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-virtual {v0, v2}, LS7/c$b;->y(Z)LS7/c$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, v2}, LS7/c$b;->B(Z)LS7/c$b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v2, LT7/d;->e:LT7/d;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 39
    .line 40
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Landroid/os/Handler;

    .line 48
    .line 49
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->options:LS7/c;

    .line 61
    .line 62
    return-void
.end method

.method private initListeren()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$1;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->btn_loadmore:Landroid/widget/Button;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$2;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$2;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d0101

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
    new-instance v1, Lcom/auraudio/music/dingfang/e0;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/e0;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x7f0a055c

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/GridView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 34
    .line 35
    const v0, 0x7f0a094a

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/TextView;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->navber_title:Landroid/widget/TextView;

    .line 45
    .line 46
    const v0, 0x7f0a03e9

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/ImageButton;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 56
    .line 57
    const v0, 0x7f0a011e

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/Button;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->btn_loadmore:Landroid/widget/Button;

    .line 67
    .line 68
    const/16 v1, 0x8

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    const v0, 0x7f0a06ba

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Landroid/widget/ProgressBar;

    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 83
    .line 84
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 91
    .line 92
    .line 93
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

.method public static synthetic u3(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
.method public getArtistListByGroudId(JII)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->isLoading:Z

    .line 9
    .line 10
    const-string v0, "hiby://hibymusic/content/artist/group"

    .line 11
    .line 12
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "www.dfim.com"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-static {v0, p1, p2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance p2, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    const-string v0, "startIndex"

    .line 42
    .line 43
    invoke-interface {p2, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    const-string p4, "maxCount"

    .line 51
    .line 52
    invoke-interface {p2, p4, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    new-instance p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;

    .line 56
    .line 57
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V

    .line 58
    .line 59
    .line 60
    const/4 p4, 0x0

    .line 61
    invoke-interface {v1, p1, p2, p4, p3}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    return-void
.end method

.method public loadMore()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->isLoading:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mStartCount:I

    .line 7
    .line 8
    iget v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mAddMaxCount:I

    .line 9
    .line 10
    add-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mStartCount:I

    .line 12
    .line 13
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mCurrentMaxCount:I

    .line 14
    .line 15
    add-int/2addr v2, v1

    .line 16
    iput v2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mCurrentMaxCount:I

    .line 17
    .line 18
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mClassifyID:I

    .line 19
    .line 20
    int-to-long v2, v2

    .line 21
    invoke-virtual {p0, v2, v3, v0, v1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->getArtistListByGroudId(JII)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->updatePlayBar(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->mgridview:Landroid/widget/GridView;

    .line 16
    .line 17
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    if-ne p1, v1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 p1, 0x5

    .line 24
    :goto_1
    invoke-virtual {v0, p1}, Landroid/widget/GridView;->setNumColumns(I)V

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->initData()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->initListeren()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->initBottomBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->initImageLoader()V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    const p1, 0x7f0a08ac

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
