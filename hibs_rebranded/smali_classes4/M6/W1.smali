.class public LM6/W1;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/W1$h;,
        LM6/W1$i;,
        LM6/W1$g;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/ListView;

.field public c:LM6/W1$h;

.field public d:Ljava/lang/String;

.field public e:Z

.field public f:Z

.field public g:Landroid/widget/ProgressBar;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

.field public j:Z

.field public k:I

.field public l:I

.field public m:Landroid/widget/TextView;

.field public n:LM6/W1$i;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/String;

.field public s:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;",
            ">;>;"
        }
    .end annotation
.end field

.field public t:Z

.field public u:I

.field public v:I

.field public final w:I

.field public final x:I

.field public final y:I

.field public z:Ljava/util/List;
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
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, LM6/W1;->d:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, LM6/W1;->e:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iput-boolean v2, p0, LM6/W1;->f:Z

    .line 13
    .line 14
    new-instance v3, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v3, p0, LM6/W1;->h:Ljava/util/List;

    .line 20
    .line 21
    iput-boolean v2, p0, LM6/W1;->j:Z

    .line 22
    .line 23
    const/16 v2, 0x14

    .line 24
    .line 25
    iput v2, p0, LM6/W1;->k:I

    .line 26
    .line 27
    iput v1, p0, LM6/W1;->l:I

    .line 28
    .line 29
    new-instance v2, LM6/W1$i;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-direct {v2, p0, v3}, LM6/W1$i;-><init>(LM6/W1;Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, LM6/W1;->n:LM6/W1$i;

    .line 39
    .line 40
    iput-object v0, p0, LM6/W1;->o:Ljava/lang/String;

    .line 41
    .line 42
    iput-object v0, p0, LM6/W1;->p:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v0, p0, LM6/W1;->q:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v0, p0, LM6/W1;->r:Ljava/lang/String;

    .line 47
    .line 48
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LM6/W1;->s:Ljava/util/Map;

    .line 54
    .line 55
    iput-boolean v1, p0, LM6/W1;->t:Z

    .line 56
    .line 57
    const/4 v0, -0x1

    .line 58
    iput v0, p0, LM6/W1;->u:I

    .line 59
    .line 60
    iput v0, p0, LM6/W1;->v:I

    .line 61
    .line 62
    iput v1, p0, LM6/W1;->w:I

    .line 63
    .line 64
    const/4 v0, 0x2

    .line 65
    iput v0, p0, LM6/W1;->x:I

    .line 66
    .line 67
    const/4 v0, 0x3

    .line 68
    iput v0, p0, LM6/W1;->y:I

    .line 69
    .line 70
    new-instance v0, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, LM6/W1;->z:Ljava/util/List;

    .line 76
    .line 77
    return-void
.end method

.method public static synthetic A1(LM6/W1;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/W1;->j:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B1(LM6/W1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/W1;->i:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(LM6/W1;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/W1;->s:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E1(LM6/W1;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/W1;->i:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F1(LM6/W1;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/W1;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(LM6/W1;Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/W1;->m2(Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1(LM6/W1;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LM6/W1;->t:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic M1(LM6/W1;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/W1;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N1(LM6/W1;Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/W1;->f2(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic O1(LM6/W1;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/W1;->onClickOptionButton(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P1(LM6/W1;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/W1;->onClickItem(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q1(LM6/W1;)LM6/W1$h;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/W1;->c:LM6/W1$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S1(LM6/W1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/W1;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T1(LM6/W1;)I
    .locals 0

    .line 1
    iget p0, p0, LM6/W1;->k:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic U1(LM6/W1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/W1;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V1(LM6/W1;)I
    .locals 0

    .line 1
    iget p0, p0, LM6/W1;->v:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic W1(LM6/W1;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/W1;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X1(LM6/W1;I)I
    .locals 0

    .line 1
    iput p1, p0, LM6/W1;->l:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic Z1(LM6/W1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/W1;->i2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a2(LM6/W1;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/W1;->g:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b2(LM6/W1;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/W1;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c2(LM6/W1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/W1;->setPlayOrPausePlayAnimation(Z)V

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
    iget-object v1, p0, LM6/W1;->z:Ljava/util/List;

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
    iget-object v1, p0, LM6/W1;->z:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, LM6/W1;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, LM6/W1;->z:Ljava/util/List;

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
    iget-object v1, p0, LM6/W1;->h:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0, v0}, LM6/W1;->g2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, LM6/W1;->c:LM6/W1$h;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, LM6/W1$h;->d(I)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, LM6/W1;->c:LM6/W1$h;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, LM6/W1$h;->b(I)V

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-direct {p0, v1}, LM6/W1;->setPlayOrPausePlayAnimation(Z)V

    .line 41
    .line 42
    .line 43
    iget v1, p0, LM6/W1;->u:I

    .line 44
    .line 45
    const/4 v2, -0x1

    .line 46
    if-eq v1, v2, :cond_2

    .line 47
    .line 48
    if-eq v1, v0, :cond_2

    .line 49
    .line 50
    const/4 v2, 0x3

    .line 51
    invoke-direct {p0, v2, v1}, LM6/W1;->setListViewAnimation(II)V

    .line 52
    .line 53
    .line 54
    :cond_2
    iput v0, p0, LM6/W1;->u:I

    .line 55
    .line 56
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v0, 0x7f08048f

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic e2(LM6/W1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/W1;->l2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private f2(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v1, LO2/c;->f:LO2/c;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v1, LM6/W1$f;

    .line 33
    .line 34
    invoke-direct {v1, p0, v0}, LM6/W1$f;-><init>(LM6/W1;Landroid/widget/ImageView;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method private synthetic h2()Z
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/W1;->j2()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return v0
.end method

.method private i2(Z)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->J3()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iput-object v1, p0, LM6/W1;->r:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->M3()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, LM6/W1;->o:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->L3()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, LM6/W1;->p:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->N3()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, LM6/W1;->q:Ljava/lang/String;

    .line 38
    .line 39
    :cond_0
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    iput p1, p0, LM6/W1;->l:I

    .line 43
    .line 44
    iget-object p1, p0, LM6/W1;->g:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, LM6/W1;->s:Ljava/util/Map;

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v2, p0, LM6/W1;->d:Ljava/lang/String;

    .line 60
    .line 61
    iget-boolean p1, p0, LM6/W1;->t:Z

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    const-string p1, "S"

    .line 66
    .line 67
    :goto_0
    move-object v3, p1

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const-string p1, "D"

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :goto_1
    iget-object v4, p0, LM6/W1;->r:Ljava/lang/String;

    .line 73
    .line 74
    iget-object v5, p0, LM6/W1;->o:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v6, p0, LM6/W1;->p:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v7, p0, LM6/W1;->q:Ljava/lang/String;

    .line 79
    .line 80
    iget v8, p0, LM6/W1;->k:I

    .line 81
    .line 82
    iget v9, p0, LM6/W1;->l:I

    .line 83
    .line 84
    new-instance v10, LM6/W1$e;

    .line 85
    .line 86
    invoke-direct {v10, p0}, LM6/W1$e;-><init>(LM6/W1;)V

    .line 87
    .line 88
    .line 89
    const-string v1, "track"

    .line 90
    .line 91
    invoke-virtual/range {v0 .. v10}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0962

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, LM6/W1;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a04a0

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/ListView;

    .line 20
    .line 21
    iput-object v0, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 22
    .line 23
    new-instance v0, LM6/W1$h;

    .line 24
    .line 25
    invoke-direct {v0, p0}, LM6/W1$h;-><init>(LM6/W1;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LM6/W1;->c:LM6/W1$h;

    .line 29
    .line 30
    iget-object v1, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, LM6/W1$g;

    .line 36
    .line 37
    invoke-direct {v0, p0}, LM6/W1$g;-><init>(LM6/W1;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 43
    .line 44
    .line 45
    const v0, 0x7f0a06b6

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/ProgressBar;

    .line 53
    .line 54
    iput-object v0, p0, LM6/W1;->g:Landroid/widget/ProgressBar;

    .line 55
    .line 56
    const v0, 0x7f0a0340

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Landroid/widget/TextView;

    .line 64
    .line 65
    iput-object p1, p0, LM6/W1;->m:Landroid/widget/TextView;

    .line 66
    .line 67
    const/16 v0, 0x8

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, LM6/W1;->m:Landroid/widget/TextView;

    .line 73
    .line 74
    new-instance v0, LM6/W1$a;

    .line 75
    .line 76
    invoke-direct {v0, p0}, LM6/W1$a;-><init>(LM6/W1;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 83
    .line 84
    new-instance v0, LM6/W1$b;

    .line 85
    .line 86
    invoke-direct {v0, p0}, LM6/W1$b;-><init>(LM6/W1;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method private j2()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LM6/W1;->f:Z

    .line 3
    .line 4
    iget-boolean v1, p0, LM6/W1;->t:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, LM6/W1;->m:Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LM6/W1;->d:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0}, LM6/W1;->i2(Z)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private k2()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    const-string v1, "tag-n debug 5-24  ########### Looper is running ###########"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, LM6/V1;

    .line 17
    .line 18
    invoke-direct {v1, p0}, LM6/V1;-><init>(LM6/W1;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private l2()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/W1;->c:LM6/W1$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-virtual {v0, v1}, LM6/W1$h;->d(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object v1, p0, LM6/W1;->z:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, LM6/W1;->z:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Integer;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-direct {p0, v2, v1}, LM6/W1;->setListViewAnimation(II)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v0, p0, LM6/W1;->z:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private m2(Ljava/util/List;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;",
            ">;",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LM6/W1;->g:Landroid/widget/ProgressBar;

    .line 3
    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, LM6/W1;->a:Landroid/widget/TextView;

    .line 18
    .line 19
    const v1, 0x7f1305dd

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, LM6/W1;->a:Landroid/widget/TextView;

    .line 27
    .line 28
    const v2, 0x7f130648

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCount()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const/4 v3, 0x2

    .line 44
    new-array v3, v3, [Ljava/lang/Object;

    .line 45
    .line 46
    const-string v4, "\u6b4c\u66f2"

    .line 47
    .line 48
    aput-object v4, v3, v0

    .line 49
    .line 50
    const/4 v4, 0x1

    .line 51
    aput-object p2, v3, v4

    .line 52
    .line 53
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    iget-object p2, p0, LM6/W1;->c:LM6/W1$h;

    .line 61
    .line 62
    invoke-static {p2, p1}, LM6/W1$h;->a(LM6/W1$h;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iget p2, p0, LM6/W1;->k:I

    .line 70
    .line 71
    if-ne p1, p2, :cond_1

    .line 72
    .line 73
    iget-object p1, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setSelection(I)V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method

.method private onClickItem(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/W1;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;

    .line 8
    .line 9
    iget-boolean v1, p0, LM6/W1;->t:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p1}, LM6/W1;->setLoadPosition(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v3, LM6/W1$c;

    .line 29
    .line 30
    invoke-direct {v3, p0, p1}, LM6/W1$c;-><init>(LM6/W1;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/c;->L(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 44
    .line 45
    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getAlbumId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, ""

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const-string v2, "id"

    .line 70
    .line 71
    invoke-virtual {p1, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    const-string v1, "tracks"

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    return-void
.end method

.method private onClickOptionButton(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/W1;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v1, LM6/W1$d;

    .line 18
    .line 19
    invoke-direct {v1, p0}, LM6/W1$d;-><init>(LM6/W1;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private playSong(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LM6/W1;->setPlayOrPausePlayAnimation(Z)V

    .line 3
    .line 4
    .line 5
    invoke-direct {p0, p1}, LM6/W1;->setLoadPosition(I)V

    .line 6
    .line 7
    .line 8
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
    iget-object v0, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-lt p2, v0, :cond_0

    .line 15
    .line 16
    if-gt p2, v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, LM6/W1;->b:Landroid/widget/ListView;

    .line 19
    .line 20
    sub-int v0, p2, v0

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LM6/W1$h$a;

    .line 31
    .line 32
    iget-object v0, v0, LM6/W1$h$a;->b:Landroid/widget/TextView;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v0, v2

    .line 36
    :goto_0
    if-nez v0, :cond_1

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    const/4 v1, 0x1

    .line 40
    if-eq p1, v1, :cond_4

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    if-eq p1, v1, :cond_3

    .line 44
    .line 45
    const/4 p2, 0x3

    .line 46
    if-eq p1, p2, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    iget-object p1, p0, LM6/W1;->c:LM6/W1$h;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, LM6/W1$h;->d(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_4
    iget-object p1, p0, LM6/W1;->c:LM6/W1$h;

    .line 67
    .line 68
    iget p1, p1, LM6/W1$h;->b:I

    .line 69
    .line 70
    const/4 p2, -0x1

    .line 71
    if-ne p1, p2, :cond_5

    .line 72
    .line 73
    return-void

    .line 74
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 2

    .line 1
    iput p1, p0, LM6/W1;->v:I

    .line 2
    .line 3
    invoke-direct {p0}, LM6/W1;->cancelLoadPosition()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM6/W1;->z:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LM6/W1;->c:LM6/W1$h;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LM6/W1$h;->d(I)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    invoke-direct {p0, v0, p1}, LM6/W1;->setListViewAnimation(II)V

    .line 22
    .line 23
    .line 24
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, LM6/W1;->g2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget p1, p0, LM6/W1;->u:I

    .line 17
    .line 18
    :goto_0
    const/4 v0, 0x1

    .line 19
    invoke-direct {p0, v0, p1}, LM6/W1;->setListViewAnimation(II)V

    .line 20
    .line 21
    .line 22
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

.method public static synthetic y1(LM6/W1;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/W1;->h2()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic z1(LM6/W1;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LM6/W1;->j:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final g2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "[sony]"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-string p1, ""

    .line 32
    .line 33
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_3

    .line 38
    .line 39
    iget-object v0, p0, LM6/W1;->h:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-lez v0, :cond_3

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    :goto_1
    iget-object v1, p0, LM6/W1;->h:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-ge v0, v1, :cond_3

    .line 55
    .line 56
    iget-object v1, p0, LM6/W1;->h:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    return v0

    .line 75
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    const/4 p1, -0x1

    .line 79
    return p1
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
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p2, 0x7f0d029f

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
    invoke-direct {p0, p1}, LM6/W1;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, LM6/W1;->registerEventBus()V

    .line 13
    .line 14
    .line 15
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/W1;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, LM6/y;->onDestroyView()V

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

    move-result v0

    const/16 v1, 0xd

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, LM6/W1;->d:Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, LH4/h;->e()Z

    move-result p1

    iput-boolean p1, p0, LM6/W1;->t:Z

    .line 4
    iget-boolean p1, p0, LM6/W1;->e:Z

    if-nez p1, :cond_1

    .line 5
    invoke-direct {p0}, LM6/W1;->k2()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, LM6/W1;->f:Z

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 7
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, LM6/W1;->f:Z

    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LM6/W1;->e:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, LM6/W1;->f:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, LM6/W1;->k2()V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/W1;->c:LM6/W1$h;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, LM6/W1;->checkPlayPosition()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LM6/W1;->c:LM6/W1$h;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LM6/W1;->n:LM6/W1$i;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/W1;->n:LM6/W1$i;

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
    iget-object v1, p0, LM6/W1;->n:LM6/W1$i;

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
    iget-object v0, p0, LM6/W1;->c:LM6/W1$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
