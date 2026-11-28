.class public Le6/E;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le6/E$f;
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public b:Lf6/g;

.field public c:Z

.field public d:Z

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public f:I

.field public g:Z

.field public h:Landroid/widget/ProgressBar;

.field public i:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public j:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/os/Handler;

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field public q:Lcom/auraudio/music/online/onlinesource/b;

.field public r:Le6/E$f;

.field public s:I

.field public t:I

.field public final u:I

.field public final v:I

.field public final w:I

.field public x:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Le6/E;->c:Z

    const/4 v1, 0x0

    .line 3
    iput-boolean v1, p0, Le6/E;->d:Z

    const/16 v2, 0x1b

    .line 4
    iput v2, p0, Le6/E;->f:I

    .line 5
    iput-boolean v1, p0, Le6/E;->g:Z

    .line 6
    const-string v1, ""

    iput-object v1, p0, Le6/E;->l:Ljava/lang/String;

    .line 7
    iput-object v1, p0, Le6/E;->m:Ljava/lang/String;

    .line 8
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Le6/E;->p:Ljava/util/List;

    .line 9
    new-instance v1, Le6/E$f;

    invoke-direct {v1, p0}, Le6/E$f;-><init>(Le6/E;)V

    iput-object v1, p0, Le6/E;->r:Le6/E$f;

    const/4 v1, -0x1

    .line 10
    iput v1, p0, Le6/E;->s:I

    .line 11
    iput v1, p0, Le6/E;->t:I

    .line 12
    iput v0, p0, Le6/E;->u:I

    const/4 v0, 0x2

    .line 13
    iput v0, p0, Le6/E;->v:I

    const/4 v0, 0x3

    .line 14
    iput v0, p0, Le6/E;->w:I

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le6/E;->x:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ValidFragment"
        }
    .end annotation

    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Le6/E;->c:Z

    const/4 v1, 0x0

    .line 18
    iput-boolean v1, p0, Le6/E;->d:Z

    const/16 v2, 0x1b

    .line 19
    iput v2, p0, Le6/E;->f:I

    .line 20
    iput-boolean v1, p0, Le6/E;->g:Z

    .line 21
    const-string v1, ""

    iput-object v1, p0, Le6/E;->l:Ljava/lang/String;

    .line 22
    iput-object v1, p0, Le6/E;->m:Ljava/lang/String;

    .line 23
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Le6/E;->p:Ljava/util/List;

    .line 24
    new-instance v1, Le6/E$f;

    invoke-direct {v1, p0}, Le6/E$f;-><init>(Le6/E;)V

    iput-object v1, p0, Le6/E;->r:Le6/E$f;

    const/4 v1, -0x1

    .line 25
    iput v1, p0, Le6/E;->s:I

    .line 26
    iput v1, p0, Le6/E;->t:I

    .line 27
    iput v0, p0, Le6/E;->u:I

    const/4 v0, 0x2

    .line 28
    iput v0, p0, Le6/E;->v:I

    const/4 v0, 0x3

    .line 29
    iput v0, p0, Le6/E;->w:I

    .line 30
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le6/E;->x:Ljava/util/List;

    .line 31
    iput-object p1, p0, Le6/E;->l:Ljava/lang/String;

    return-void
.end method

.method public static synthetic A1(Le6/E;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Le6/E;->W1(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Le6/E;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;
    .locals 0

    .line 1
    iput-object p1, p0, Le6/E;->q:Lcom/auraudio/music/online/onlinesource/b;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic C1(Le6/E;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Le6/E;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(Le6/E;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le6/E;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(Le6/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Le6/E;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(Le6/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Le6/E;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1(Le6/E;)I
    .locals 0

    .line 1
    iget p0, p0, Le6/E;->t:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic M1(Le6/E;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/E;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N1(Le6/E;)Lf6/g;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/E;->b:Lf6/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O1(Le6/E;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Le6/E;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic P1(Le6/E;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le6/E;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic Q1(Le6/E;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Le6/E;->g:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic S1(Le6/E;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/E;->h:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic T1(Le6/E;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/E;->n:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic U1(Le6/E;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le6/E;->onClickItem(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V1(Le6/E;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le6/E;->onClickOptionButton(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Le6/E;->x:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Le6/E;->x:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x3

    .line 23
    invoke-direct {p0, v2, v1}, Le6/E;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Le6/E;->x:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private checkPlayPosition()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0}, Le6/E;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-direct {p0}, Le6/E;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Le6/E;->b:Lf6/g;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lf6/g;->setLoadPlayPosition(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Le6/E;->b:Lf6/g;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lf6/g;->setCurrentPlayPosition(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Le6/E;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Le6/E;->s:I

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    if-eq v1, v2, :cond_2

    .line 49
    .line 50
    if-eq v1, v0, :cond_2

    .line 51
    .line 52
    const/4 v2, 0x3

    .line 53
    invoke-direct {p0, v2, v1}, Le6/E;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Le6/E;->s:I

    .line 57
    .line 58
    return-void
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    iget-object v0, p0, Le6/E;->e:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Le6/E;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Le6/E;->e:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Le6/E;->e:Ljava/util/List;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Le6/E;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Le6/E;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    return-object v0
.end method

.method private initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Le6/E;->o:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Le6/E$e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Le6/E$e;-><init>(Le6/E;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Le6/E;->o:Landroid/os/Handler;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private initRecyclerView()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Le6/E;->i:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    .line 12
    iget-object v0, p0, Le6/E;->b:Lf6/g;

    .line 13
    .line 14
    new-instance v1, Le6/E$b;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Le6/E$b;-><init>(Le6/E;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lf6/g;->setOnItemClickListener(Lf6/g$a;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Le6/E;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Le6/E;->i:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Le6/E;->e:Ljava/util/List;

    .line 35
    .line 36
    iget-object v0, p0, Le6/E;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 37
    .line 38
    iget-object v1, p0, Le6/E;->b:Lf6/g;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Le6/E;->b:Lf6/g;

    .line 44
    .line 45
    new-instance v1, Le6/E$c;

    .line 46
    .line 47
    invoke-direct {v1, p0}, Le6/E$c;-><init>(Le6/E;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lf6/g;->setOnOptionClickListener(Lf6/g$b;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Le6/E;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 54
    .line 55
    new-instance v1, Le6/E$d;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Le6/E$d;-><init>(Le6/E;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a06ee

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 9
    .line 10
    iput-object v0, p0, Le6/E;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 11
    .line 12
    const v0, 0x7f0a06b6

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/ProgressBar;

    .line 20
    .line 21
    iput-object v0, p0, Le6/E;->h:Landroid/widget/ProgressBar;

    .line 22
    .line 23
    new-instance v0, Lf6/g;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Le6/E;->l:Ljava/lang/String;

    .line 30
    .line 31
    invoke-direct {v0, v1, v2}, Lf6/g;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Le6/E;->b:Lf6/g;

    .line 35
    .line 36
    const v0, 0x7f0a077b

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroid/widget/TextView;

    .line 44
    .line 45
    iput-object p1, p0, Le6/E;->n:Landroid/widget/TextView;

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object v0, p0, Le6/E;->h:Landroid/widget/ProgressBar;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private onClickItem(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "TRACKS"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, p1}, Le6/E;->playSong(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "ALBUMS"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "PLAYLISTS"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 37
    .line 38
    const-string v1, "ARTISTS"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    iget-object v0, p0, Le6/E;->e:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Le6/E;->X1(Lcom/auraudio/music/online/onlinesource/a;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_0
    iget-object v0, p0, Le6/E;->e:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 65
    .line 66
    invoke-virtual {p0, p1}, Le6/E;->Z1(Lcom/auraudio/music/online/onlinesource/a;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_1
    return-void
.end method

.method private onClickOptionButton(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "TRACKS"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {p0}, Le6/E;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v0, v1, v2, p1}, Le6/x;->U(Landroid/content/Context;ILcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 25
    .line 26
    const-string v1, "ALBUMS"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 35
    .line 36
    const-string v1, "PLAYLISTS"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 46
    .line 47
    const-string v1, "ARTISTS"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x4

    .line 60
    iget-object v2, p0, Le6/E;->e:Ljava/util/List;

    .line 61
    .line 62
    invoke-static {v0, v1, v2, p1}, Le6/x;->W(Landroid/content/Context;ILjava/util/List;I)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/4 v1, 0x3

    .line 71
    iget-object v2, p0, Le6/E;->e:Ljava/util/List;

    .line 72
    .line 73
    invoke-static {v0, v1, v2, p1}, Le6/x;->W(Landroid/content/Context;ILjava/util/List;I)V

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_1
    return-void
.end method

.method private playSong(I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Le6/E;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Le6/E;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->init()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Le6/E;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->insertAndPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 24
    .line 25
    .line 26
    :cond_0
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

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Le6/E;->i:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sub-int v0, p2, v0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ltz v0, :cond_3

    .line 14
    .line 15
    iget-object v0, p0, Le6/E;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v2, p0, Le6/E;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    iget-object v2, p0, Le6/E;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lf6/g$c;

    .line 41
    .line 42
    iget-object v0, v0, Lf6/g$c;->b:Landroid/widget/TextView;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    :goto_0
    return-void

    .line 46
    :cond_3
    move-object v0, v1

    .line 47
    :goto_1
    if-nez v0, :cond_4

    .line 48
    .line 49
    return-void

    .line 50
    :cond_4
    const/4 v2, 0x1

    .line 51
    if-eq p1, v2, :cond_7

    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    if-eq p1, v2, :cond_6

    .line 55
    .line 56
    const/4 p2, 0x3

    .line 57
    if-eq p1, p2, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_5
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_6
    iget-object p1, p0, Le6/E;->b:Lf6/g;

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Lf6/g;->setLoadPlayPosition(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_7
    iget-object p1, p0, Le6/E;->b:Lf6/g;

    .line 78
    .line 79
    iget p1, p1, Lf6/g;->c:I

    .line 80
    .line 81
    const/4 p2, -0x1

    .line 82
    if-ne p1, p2, :cond_8

    .line 83
    .line 84
    return-void

    .line 85
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 90
    .line 91
    .line 92
    :goto_2
    iget-object p1, p0, Le6/E;->b:Lf6/g;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 3

    .line 1
    iput p1, p0, Le6/E;->t:I

    .line 2
    .line 3
    invoke-direct {p0}, Le6/E;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Le6/E;->o:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Le6/E;->o:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Le6/E;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Le6/E;->x:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private setPlayOrPausePlayAnimation(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0}, Le6/E;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget p1, p0, Le6/E;->s:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Le6/E;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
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

.method public static synthetic y1(Le6/E;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/E;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Le6/E;)Lcom/auraudio/music/online/onlinesource/b;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/E;->q:Lcom/auraudio/music/online/onlinesource/b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final W1(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Le6/E;->g:Z

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Le6/E;->h:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Le6/E;->e:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p1, p0, Le6/E;->e:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Le6/E;->m:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v2, p0, Le6/E;->l:Ljava/lang/String;

    .line 30
    .line 31
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v4, ""

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v5, p0, Le6/E;->f:I

    .line 42
    .line 43
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v5, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    new-instance v5, Le6/E$a;

    .line 66
    .line 67
    invoke-direct {v5, p0}, Le6/E$a;-><init>(Le6/E;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public X1(Lcom/auraudio/music/online/onlinesource/a;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->create(Lcom/auraudio/music/online/onlinesource/a;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzArtistInfoActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 17
    .line 18
    const-string v2, "ClassifyName"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    const-string v1, "Name"

    .line 24
    .line 25
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    const-string v1, "CoverUrl"

    .line 31
    .line 32
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, ""

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const-string v1, "ArtistId"

    .line 57
    .line 58
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public Z1(Lcom/auraudio/music/online/onlinesource/a;)V
    .locals 14

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->create(Lcom/auraudio/music/online/onlinesource/a;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, LH4/h;

    .line 24
    .line 25
    new-instance v11, Lp6/d;

    .line 26
    .line 27
    iget-object v3, p0, Le6/E;->l:Ljava/lang/String;

    .line 28
    .line 29
    iget-wide v4, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 30
    .line 31
    long-to-int v4, v4

    .line 32
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v7, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v8, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDescription:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v9, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 41
    .line 42
    iget-wide v12, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtistId:J

    .line 43
    .line 44
    long-to-int v10, v12

    .line 45
    move-object v2, v11

    .line 46
    invoke-direct/range {v2 .. v10}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    const/16 p1, 0x2e

    .line 50
    .line 51
    const/16 v2, 0x2d

    .line 52
    .line 53
    invoke-direct {v1, p1, v2, v11}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const p2, 0x7f0d017c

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
    invoke-direct {p0, p1}, Le6/E;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Le6/E;->initRecyclerView()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Le6/E;->registerEventBus()V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Le6/E;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xd

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/String;

    .line 15
    .line 16
    iput-object p1, p0, Le6/E;->m:Ljava/lang/String;

    .line 17
    .line 18
    iget-boolean p1, p0, Le6/E;->c:Z

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1}, Le6/E;->W1(Z)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, p0, Le6/E;->d:Z

    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Le6/E;->c:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, Le6/E;->d:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Le6/E;->W1(Z)V

    .line 15
    .line 16
    .line 17
    iput-boolean p1, p0, Le6/E;->d:Z

    .line 18
    .line 19
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Le6/E;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "TRACKS"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Le6/E;->b:Lf6/g;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Le6/E;->checkPlayPosition()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Le6/E;->b:Lf6/g;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Le6/E;->r:Le6/E$f;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Le6/E;->r:Le6/E$f;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Le6/E;->r:Le6/E$f;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public updateUIForCall()V
    .locals 1

    .line 1
    iget-object v0, p0, Le6/E;->b:Lf6/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
