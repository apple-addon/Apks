.class public Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;,
        Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$c;
    }
.end annotation


# static fields
.field public static final i:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/tidal/EditorialClassify;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;

.field public d:Landroid/widget/ImageButton;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ProgressBar;

.field public g:Lcom/auraudio/music/widget/m;

.field public h:Landroid/widget/RelativeLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->i:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getNetData()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->testGetArtistGroup()V

    .line 2
    .line 3
    .line 4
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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->h:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->g:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->h:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->g:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initData()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->c:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->a:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->getNetData()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->d:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->a:Landroid/widget/ListView;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$c;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$c;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d0106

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
    new-instance v1, Lm6/p;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lm6/p;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->a:Landroid/widget/ListView;

    .line 34
    .line 35
    const v0, 0x7f0a03e9

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/ImageButton;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->d:Landroid/widget/ImageButton;

    .line 45
    .line 46
    const v0, 0x7f0a094a

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/TextView;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->e:Landroid/widget/TextView;

    .line 56
    .line 57
    const v0, 0x7f0a07c0

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/ProgressBar;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->f:Landroid/widget/ProgressBar;

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->f:Landroid/widget/ProgressBar;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->e:Landroid/widget/TextView;

    .line 78
    .line 79
    const-string v1, "Genres"

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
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

.method private praseJson(Lorg/json/JSONArray;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/SingerClassifyInfo;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    :cond_1
    const/4 v1, 0x0

    .line 17
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ge v1, v2, :cond_2

    .line 22
    .line 23
    new-instance v2, Lcom/auraudio/music/dingfang/SingerClassifyInfo;

    .line 24
    .line 25
    invoke-direct {v2}, Lcom/auraudio/music/dingfang/SingerClassifyInfo;-><init>()V

    .line 26
    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lorg/json/JSONObject;

    .line 33
    .line 34
    const-string v4, "name"

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v2, v4}, Lcom/auraudio/music/dingfang/SingerClassifyInfo;->setName(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v4, "id"

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/SingerClassifyInfo;->setId(I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :catch_0
    move-exception v2

    .line 57
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    return-object v0
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->lambda$initView$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->h:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->c:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->f:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->updatePlayBar(Z)V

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->initData()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->initBottomBar()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->initListener()V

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->g:Lcom/auraudio/music/widget/m;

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

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public testGetArtistGroup()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "genres"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getEditorialListPath(Ljava/lang/String;Lc6/a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
