.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;,
        Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;,
        Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;
    }
.end annotation


# static fields
.field public static final Q:Lorg/apache/log4j/Logger;

.field public static final T:Ljava/lang/String; = "TidalPlaylistInfoActivi"


# instance fields
.field public C:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public D:I

.field public E:Landroid/widget/RelativeLayout;

.field public final H:I

.field public final I:I

.field public final K:I

.field public L:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public M:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/online/onlinesource/b;",
            ">;"
        }
    .end annotation
.end field

.field public O:I

.field public a:Landroid/widget/ImageView;

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/ImageButton;

.field public i:Landroid/widget/ImageButton;

.field public j:Landroid/widget/ListView;

.field public k:Lcom/auraudio/music/dingfang/MoreTextView;

.field public l:Lo6/g;

.field public m:Landroid/widget/ProgressBar;

.field public n:Lcom/auraudio/music/widget/m;

.field public o:Lp6/d;

.field public p:LS7/c;

.field public q:LS7/c;

.field public r:Lcom/google/android/material/appbar/AppBarLayout;

.field public s:Landroidx/appcompat/widget/Toolbar;

.field public t:Landroid/os/Handler;

.field public u:Landroid/os/Handler;

.field public v:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;

.field public w:I

.field public x:I

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->Q:Lorg/apache/log4j/Logger;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;

    .line 8
    .line 9
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->v:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w:I

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x:I

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->y:Ljava/util/List;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->z:Z

    .line 28
    .line 29
    const/16 v1, 0x32

    .line 30
    .line 31
    iput v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->D:I

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    iput v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->H:I

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    iput v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->I:I

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    iput v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->K:I

    .line 41
    .line 42
    new-instance v1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 48
    .line 49
    new-instance v1, Ljava/util/TreeMap;

    .line 50
    .line 51
    invoke-direct {v1}, Ljava/util/TreeMap;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->M:Ljava/util/Map;

    .line 55
    .line 56
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O:I

    .line 57
    .line 58
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->y:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->U3(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->S3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->R3(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->Q3(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->T3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Landroidx/appcompat/widget/Toolbar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->s:Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->g:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private S3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->m:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->z:Z

    .line 10
    .line 11
    return-void
.end method

.method private T3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->m:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->y:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->y:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->y:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 35
    .line 36
    const/4 v1, -0x1

    .line 37
    invoke-virtual {v0, v1}, Lo6/g;->e(I)V

    .line 38
    .line 39
    .line 40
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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lo6/g;->e(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lo6/g;->c(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w:I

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w:I

    .line 57
    .line 58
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->C:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->C:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->C:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    return-object v0
.end method

.method private initBottomBar()V
    .locals 2

    .line 1
    const v0, 0x7f0a0679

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->n:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->E:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method private initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$g;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$g;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->u:Landroid/os/Handler;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private initImageLoader()V
    .locals 6

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->t:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v0, LS7/c$b;

    .line 9
    .line 10
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v2, 0x7f0800a4

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v2}, LS7/c$b;->S(I)LS7/c$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v3, LT7/d;->e:LT7/d;

    .line 30
    .line 31
    invoke-virtual {v0, v3}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 36
    .line 37
    invoke-virtual {v0, v4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v5, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 42
    .line 43
    invoke-direct {v5, v2}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v5}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$e;

    .line 51
    .line 52
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$e;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v2, Landroid/os/Handler;

    .line 60
    .line 61
    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->p:LS7/c;

    .line 73
    .line 74
    new-instance v0, LS7/c$b;

    .line 75
    .line 76
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const v5, 0x7f08048f

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v0, v2}, LS7/c$b;->V(Landroid/graphics/drawable/Drawable;)LS7/c$b;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v0, v2}, LS7/c$b;->T(Landroid/graphics/drawable/Drawable;)LS7/c$b;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0, v1}, LS7/c$b;->K(Z)LS7/c$b;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0, v1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const/4 v1, 0x2

    .line 119
    invoke-virtual {v0, v1}, LS7/c$b;->L(I)LS7/c$b;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0, v3}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0, v4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v1, LW7/e;

    .line 132
    .line 133
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    new-instance v1, Landroid/os/Handler;

    .line 141
    .line 142
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->q:LS7/c;

    .line 154
    .line 155
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, Lm6/D;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lm6/D;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a0489

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a047e

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->r:Lcom/google/android/material/appbar/AppBarLayout;

    .line 39
    .line 40
    const v0, 0x7f0a06ba

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/ProgressBar;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->m:Landroid/widget/ProgressBar;

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->m:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 58
    .line 59
    .line 60
    const v0, 0x7f0a0488

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 68
    .line 69
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->s:Landroidx/appcompat/widget/Toolbar;

    .line 70
    .line 71
    const v1, 0x7f0a05f2

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroid/widget/ImageView;

    .line 79
    .line 80
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->a:Landroid/widget/ImageView;

    .line 81
    .line 82
    const v1, 0x7f0a05ef

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Landroid/widget/ImageView;

    .line 90
    .line 91
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->b:Landroid/widget/ImageView;

    .line 92
    .line 93
    const v1, 0x7f0a05f9

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Landroid/widget/TextView;

    .line 101
    .line 102
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->d:Landroid/widget/TextView;

    .line 103
    .line 104
    const v1, 0x7f0a05f3

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Landroid/widget/TextView;

    .line 112
    .line 113
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->e:Landroid/widget/TextView;

    .line 114
    .line 115
    const v1, 0x7f0a0122

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Landroid/widget/ImageButton;

    .line 123
    .line 124
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->g:Landroid/widget/ImageButton;

    .line 125
    .line 126
    const v1, 0x7f0a05ff

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Landroid/widget/ImageButton;

    .line 134
    .line 135
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->h:Landroid/widget/ImageButton;

    .line 136
    .line 137
    const v1, 0x7f0a05fa

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    check-cast v1, Landroid/widget/ImageButton;

    .line 145
    .line 146
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->i:Landroid/widget/ImageButton;

    .line 147
    .line 148
    const v1, 0x7f0a05f8

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Landroid/widget/ListView;

    .line 156
    .line 157
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->j:Landroid/widget/ListView;

    .line 158
    .line 159
    new-instance v2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;

    .line 160
    .line 161
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 165
    .line 166
    .line 167
    const v1, 0x7f0a05f7

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Lcom/auraudio/music/dingfang/MoreTextView;

    .line 175
    .line 176
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->k:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 177
    .line 178
    const v1, 0x7f0a05f6

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Landroid/widget/ImageView;

    .line 186
    .line 187
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->c:Landroid/widget/ImageView;

    .line 188
    .line 189
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;

    .line 190
    .line 191
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$j;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 192
    .line 193
    .line 194
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->g:Landroid/widget/ImageButton;

    .line 195
    .line 196
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 197
    .line 198
    .line 199
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->h:Landroid/widget/ImageButton;

    .line 200
    .line 201
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->i:Landroid/widget/ImageButton;

    .line 205
    .line 206
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->j:Landroid/widget/ListView;

    .line 217
    .line 218
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;

    .line 219
    .line 220
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->r:Lcom/google/android/material/appbar/AppBarLayout;

    .line 227
    .line 228
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$b;

    .line 229
    .line 230
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout;->addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V

    .line 234
    .line 235
    .line 236
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private playSong(I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setPlayOrPausePlayAnimation(Z)V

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

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->j:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->j:Landroid/widget/ListView;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->j:Landroid/widget/ListView;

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
    check-cast v0, Lo6/g$e;

    .line 31
    .line 32
    iget-object v0, v0, Lo6/g$e;->a:Landroid/widget/TextView;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lo6/g;->e(I)V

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 63
    .line 64
    iget p1, p1, Lo6/g;->c:I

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
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->u:Landroid/os/Handler;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->u:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->y:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private stopAllLoadPosition()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$f;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$f;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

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

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->lambda$initUI$0(Z)V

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->z:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->t:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lo6/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final Q3(Z)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->z:Z

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->M:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O:I

    .line 22
    .line 23
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 28
    .line 29
    invoke-virtual {v1}, Lp6/d;->p()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, ""

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget v4, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->D:I

    .line 44
    .line 45
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget v3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O:I

    .line 61
    .line 62
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    new-instance v4, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;

    .line 70
    .line 71
    invoke-direct {v4, p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getItemsOnPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final R3(Z)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->z:Z

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->M:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O:I

    .line 22
    .line 23
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 28
    .line 29
    invoke-virtual {v1}, Lp6/d;->p()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, ""

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget v4, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->D:I

    .line 44
    .line 45
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget v3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->O:I

    .line 61
    .line 62
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    new-instance v4, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$i;

    .line 70
    .line 71
    invoke-direct {v4, p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$i;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getTracksOnAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final U3(Z)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 4
    .line 5
    invoke-virtual {v0}, Lp6/d;->n()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->f:Landroid/widget/TextView;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 15
    .line 16
    invoke-virtual {v0}, Lp6/d;->n()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 24
    .line 25
    invoke-virtual {p1}, Lp6/d;->o()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "albums"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 38
    .line 39
    invoke-virtual {p1}, Lp6/d;->o()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string v0, "ALBUMS"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->e:Landroid/widget/TextView;

    .line 53
    .line 54
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 60
    .line 61
    invoke-virtual {v1}, Lp6/d;->l()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v1, " "

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const v2, 0x7f1306ee

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->k:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 95
    .line 96
    const v0, 0x7f130521

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/MoreTextView;->setText(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->e:Landroid/widget/TextView;

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 110
    .line 111
    invoke-virtual {v0}, Lp6/d;->b()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 116
    .line 117
    .line 118
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->c:Landroid/widget/ImageView;

    .line 119
    .line 120
    const/4 v0, 0x0

    .line 121
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->a:Landroid/widget/ImageView;

    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;

    .line 131
    .line 132
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$c;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 136
    .line 137
    .line 138
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 143
    .line 144
    invoke-virtual {v1}, Lp6/d;->d()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->b:Landroid/widget/ImageView;

    .line 149
    .line 150
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->q:LS7/c;

    .line 151
    .line 152
    invoke-virtual {p1, v1, v2, v3}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 156
    .line 157
    invoke-virtual {p1}, Lp6/d;->e()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-nez p1, :cond_2

    .line 166
    .line 167
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->k:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 168
    .line 169
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 170
    .line 171
    invoke-virtual {v1}, Lp6/d;->e()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {p1, v1}, Lcom/auraudio/music/dingfang/MoreTextView;->setText(Ljava/lang/CharSequence;)V

    .line 176
    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->k:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 180
    .line 181
    const/16 v1, 0x8

    .line 182
    .line 183
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 187
    .line 188
    if-nez p1, :cond_3

    .line 189
    .line 190
    new-instance p1, Lo6/g;

    .line 191
    .line 192
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->j:Landroid/widget/ListView;

    .line 193
    .line 194
    invoke-direct {p1, p0, v1}, Lo6/g;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 195
    .line 196
    .line 197
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 198
    .line 199
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;

    .line 200
    .line 201
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1, v1}, Lo6/g;->setOnOptionClickListener(Lo6/g$b;)V

    .line 205
    .line 206
    .line 207
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->j:Landroid/widget/ListView;

    .line 208
    .line 209
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 210
    .line 211
    invoke-virtual {p1, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 212
    .line 213
    .line 214
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 215
    .line 216
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 217
    .line 218
    invoke-virtual {v1}, Lp6/d;->i()Ljava/util/List;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {p1, v1}, Lo6/g;->d(Ljava/util/List;)V

    .line 223
    .line 224
    .line 225
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->checkPlayPosition()V

    .line 226
    .line 227
    .line 228
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 229
    .line 230
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 231
    .line 232
    .line 233
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->z:Z

    .line 234
    .line 235
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->n:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->n:Lcom/auraudio/music/widget/m;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 34
    .line 35
    if-ne v1, v4, :cond_1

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
    invoke-static {p1, p0}, Lm6/C;->N(Landroid/content/res/Configuration;Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    const p1, 0x7f0d0263

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->initUI()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->initBottomBar()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->initImageLoader()V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->registerEventBus()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->n:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->unregisterEventBus()V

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
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    move-result v0

    const/16 v1, 0x27

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp6/d;

    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->T3()V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    invoke-virtual {v0}, Lp6/d;->o()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ALBUMS"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->R3(Z)V

    goto :goto_0

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->o:Lp6/d;

    invoke-virtual {v0}, Lp6/d;->o()Ljava/lang/String;

    move-result-object v0

    const-string v2, "albums"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p0, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->R3(Z)V

    goto :goto_0

    .line 8
    :cond_2
    invoke-virtual {p0, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->Q3(Z)V

    .line 9
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/CookErrorEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/CookErrorEvent;->getAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    .line 15
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x:I

    if-ltz v0, :cond_1

    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v0

    iget v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x:I

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, Lo6/g;->e(I)V

    const/4 p1, 0x3

    .line 18
    iget v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x:I

    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->setListViewAnimation(II)V

    :cond_1
    return-void
.end method

.method public onEvent(Ln6/c;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 10
    invoke-virtual {p1}, Ln6/c;->a()Ljava/lang/String;

    move-result-object v0

    const-string v1, "EDITORIAL"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->T3()V

    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->Q3(Z)V

    .line 13
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->y:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->checkPlayPosition()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->l:Lo6/g;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->v:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 20
    .line 21
    .line 22
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->v:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->v:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$l;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
