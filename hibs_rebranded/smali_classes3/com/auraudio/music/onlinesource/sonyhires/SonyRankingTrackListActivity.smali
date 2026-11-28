.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;
    }
.end annotation


# static fields
.field public static final u:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;

.field public c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

.field public d:Landroid/widget/ProgressBar;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ImageButton;

.field public g:Z

.field public h:Lcom/auraudio/music/widget/m;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public m:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;

.field public n:I

.field public o:I

.field public final p:I

.field public final q:I

.field public final r:I

.field public s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public t:Landroid/widget/RelativeLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->u:Lorg/apache/log4j/Logger;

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
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->g:Z

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;

    .line 8
    .line 9
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->m:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->n:I

    .line 16
    .line 17
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->o:I

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->p:I

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->q:I

    .line 23
    .line 24
    const/4 v0, 0x3

    .line 25
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->r:I

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->s:Ljava/util/List;

    .line 33
    .line 34
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->o:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private M3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->i:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->j:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->g:Z

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->i:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->j:Ljava/lang/String;

    .line 30
    .line 31
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;

    .line 32
    .line 33
    invoke-direct {v3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackRankingByTypeCategoryList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    :goto_0
    return-void
.end method

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->s:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->s:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->s:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->c(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->n:I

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->n:I

    .line 57
    .line 58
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

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->k:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->l:Ljava/util/List;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->l:Ljava/util/List;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->k:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->k:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 27
    .line 28
    return-object v0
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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->t:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->h:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->t:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->h:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initListener(Landroid/content/Intent;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$c;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->f:Landroid/widget/ImageButton;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "rankingTypeId"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->i:Ljava/lang/String;

    .line 25
    .line 26
    const-string v0, "categoryId"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->j:Ljava/lang/String;

    .line 33
    .line 34
    const-string v0, "name"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->e:Landroid/widget/TextView;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->updateDatas()V

    .line 46
    .line 47
    .line 48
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
    new-instance v1, Lh6/J;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lh6/J;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->d:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->d:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->e:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->f:Landroid/widget/ImageButton;

    .line 76
    .line 77
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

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

.method private onRequestFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->d:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->a(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->d:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private playSong(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setLoadPosition(I)V

    .line 23
    .line 24
    .line 25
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->a:Landroid/widget/ListView;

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
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d$b;->b:Landroid/widget/TextView;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 63
    .line 64
    iget p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->b:I

    .line 65
    .line 66
    const/4 p2, -0x1

    .line 67
    if-ne p1, p2, :cond_5

    .line 68
    .line 69
    return-void

    .line 70
    :cond_5
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 71
    .line 72
    .line 73
    :goto_1
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->o:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->cancelLoadPosition()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->s:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;->e(I)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setListViewAnimation(II)V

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->n:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->lambda$initView$0(Z)V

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->M3()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->t:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->g:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->N3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final N3()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$b;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v2, 0x1f4

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 13
    .line 14
    .line 15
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->updatePlayBar(Z)V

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->initListener(Landroid/content/Intent;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->initBottom()V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    const p1, 0x7f0a01ec

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->h:Lcom/auraudio/music/widget/m;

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

.method public onEvent(LH4/h;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x36

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->updateDatas()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->checkPlayPosition()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$d;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->m:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;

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
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->m:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;->m:Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity$e;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
