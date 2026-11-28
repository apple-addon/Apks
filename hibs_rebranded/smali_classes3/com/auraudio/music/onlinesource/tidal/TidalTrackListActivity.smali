.class public Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;,
        Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;,
        Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;
    }
.end annotation


# static fields
.field public static final y:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

.field public c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

.field public d:Landroid/widget/ProgressBar;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ImageButton;

.field public g:Z

.field public h:I

.field public i:Lcom/auraudio/music/widget/m;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public n:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;

.field public o:Lp6/a;

.field public p:Ln6/a;

.field public q:Z

.field public r:I

.field public s:I

.field public final t:I

.field public final u:I

.field public final v:I

.field public w:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public x:Landroid/widget/RelativeLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->y:Lorg/apache/log4j/Logger;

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
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->g:Z

    .line 6
    .line 7
    const/16 v1, 0x1e

    .line 8
    .line 9
    iput v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->h:I

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;

    .line 12
    .line 13
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->n:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->q:Z

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    iput v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->r:I

    .line 23
    .line 24
    iput v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->s:I

    .line 25
    .line 26
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->t:I

    .line 27
    .line 28
    const/4 v0, 0x2

    .line 29
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->u:I

    .line 30
    .line 31
    const/4 v0, 0x3

    .line 32
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->v:I

    .line 33
    .line 34
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->w:Ljava/util/List;

    .line 40
    .line 41
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->w:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->s:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->m:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->requestDatasOnline(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->d:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->N3(ILjava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private N3(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->o:Lp6/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lp6/a;->g(I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->a(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->d:Landroid/widget/ProgressBar;

    .line 18
    .line 19
    const/16 v0, 0x8

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    iput-boolean p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->q:Z

    .line 25
    .line 26
    return-void
.end method

.method private O3()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$c;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$c;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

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

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->w:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->w:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->w:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->d(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->b(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->r:I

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->r:I

    .line 57
    .line 58
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 2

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
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f08048f

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->m:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->m:Ljava/util/List;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->m:Ljava/util/List;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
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
    new-instance v1, Lcom/auraudio/music/widget/m;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->i:Lcom/auraudio/music/widget/m;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    const/16 v1, 0x8

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->m:Ljava/util/List;

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$a;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->f:Landroid/widget/ImageButton;

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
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
    new-instance v1, Lm6/L;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lm6/L;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->d:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->d:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->e:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->f:Landroid/widget/ImageButton;

    .line 76
    .line 77
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->d:Landroid/widget/ProgressBar;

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

.method private playSong(I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->m:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/auraudio/music/online/onlinesource/a;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 32
    .line 33
    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 36
    .line 37
    .line 38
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
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->q:Z

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->d:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->h:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->m:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->p:Ln6/a;

    .line 21
    .line 22
    new-instance v2, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;

    .line 23
    .line 24
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1, v0, v2}, Ln6/a;->h(IILn6/a$a;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->a:Landroid/widget/ListView;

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
    check-cast v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e$a;->b:Landroid/widget/TextView;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->d(I)V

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 63
    .line 64
    iget p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->b:I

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
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->s:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->cancelLoadPosition()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->w:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->d(I)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setListViewAnimation(II)V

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->r:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->lambda$initView$0(Z)V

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
    .locals 4

    .line 1
    new-instance v0, Lp6/a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->p:Ln6/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ln6/a;->a()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->p:Ln6/a;

    .line 10
    .line 11
    invoke-virtual {v2, p0}, Ln6/a;->b(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v0, v1, v2, v3}, Lp6/a;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->o:Lp6/a;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->e:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {v0}, Lp6/a;->c()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->e:Landroid/widget/TextView;

    .line 31
    .line 32
    const/16 v1, 0x11

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->requestDatasOnline(Z)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->q:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Lp6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->o:Lp6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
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
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->x:Landroid/widget/RelativeLayout;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->i:Lcom/auraudio/music/widget/m;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/16 v3, 0x8

    .line 16
    .line 17
    const/4 v4, 0x2

    .line 18
    if-ne v1, v4, :cond_0

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->i:Lcom/auraudio/music/widget/m;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 34
    .line 35
    if-ne p1, v4, :cond_1

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->initListener()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->initBottom()V

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->registerEventBus()V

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->i:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->unregisterEventBus()V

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
    const/16 v1, 0x29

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
    check-cast p1, Ln6/a;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->p:Ln6/a;

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->updateDatas()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->checkPlayPosition()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->c:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->n:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->n:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->n:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$f;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
