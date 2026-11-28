.class public Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;,
        Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MOnItemClickListener;
    }
.end annotation


# static fields
.field public static final RESULT_ARTIST_TYPE:Ljava/lang/String; = "artisttype"

.field public static final RESULT_MENU_ID:Ljava/lang/String; = "menuid"

.field public static final RESULT_TYPE_ID:Ljava/lang/String; = "type"

.field private static final TAG:Ljava/lang/String; = "getMenuContent"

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

.field private classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

.field private hasDownload:Z

.field private isLoading:Z

.field private mOnItemClickListener:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MOnItemClickListener;

.field private menuid:I

.field private myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

.field private navbar_back:Landroid/widget/ImageButton;

.field private navber_title:Landroid/widget/TextView;

.field play_bar_layout:Landroid/widget/RelativeLayout;

.field private singerclassify_lv:Landroid/widget/ListView;

.field private singerclassify_mBar:Landroid/widget/ProgressBar;

.field private startCount:I

.field private sumCount:I

.field private type:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->logger:Lorg/apache/log4j/Logger;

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
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->isLoading:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->albumList:Ljava/util/List;

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->startCount:I

    .line 15
    .line 16
    const/16 v1, 0xa

    .line 17
    .line 18
    iput v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->Count:I

    .line 19
    .line 20
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->sumCount:I

    .line 21
    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->hasDownload:Z

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->hasDownload:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1012(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->startCount:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->startCount:I

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->hasDownload:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1112(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->sumCount:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->sumCount:I

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->isLoading:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->menuid:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Lcom/auraudio/music/dingfang/ClassifySingerInfo;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->classifySingerInfo:Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->albumList:Ljava/util/List;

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

.method private getData()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "menuid"

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->menuid:I

    .line 13
    .line 14
    const-string v1, "artisttype"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "type"

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->type:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->navber_title:Landroid/widget/TextView;

    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v1, ""

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->navber_title:Landroid/widget/TextView;

    .line 51
    .line 52
    const/16 v1, 0x11

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 55
    .line 56
    .line 57
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->menuid:I

    .line 58
    .line 59
    int-to-long v0, v0

    .line 60
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->getMenuContent(J)V

    .line 61
    .line 62
    .line 63
    return-void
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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MOnItemClickListener;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MOnItemClickListener;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->mOnItemClickListener:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MOnItemClickListener;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$1;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d0102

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
    new-instance v1, Lcom/auraudio/music/dingfang/i0;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/i0;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_lv:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_mBar:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->navber_title:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->navbar_back:Landroid/widget/ImageButton;

    .line 76
    .line 77
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->myListViewAdapter:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->singerclassify_lv:Landroid/widget/ListView;

    .line 85
    .line 86
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 87
    .line 88
    .line 89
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

.method public static synthetic u3(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
.method public getMenuContent(J)V
    .locals 3

    .line 1
    const-string v0, "hiby://hibymusic/content/menu/id"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v0, p1, p2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance p2, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->startCount:I

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v2, "startIndex"

    .line 35
    .line 36
    invoke-interface {p2, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->Count:I

    .line 40
    .line 41
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v2, "maxCount"

    .line 46
    .line 47
    invoke-interface {p2, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;

    .line 51
    .line 52
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V

    .line 53
    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-interface {v1, p1, p2, v2, v0}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->updatePlayBar(Z)V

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->getData()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->initListener()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->initBottomBar()V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    const p1, 0x7f0a01ec

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
