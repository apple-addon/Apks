.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;
    }
.end annotation


# static fields
.field public static final O:Lorg/apache/log4j/Logger;

.field public static final Q:Ljava/lang/String; = "SonyTrackListForAlbumAc"


# instance fields
.field public C:Ljava/lang/String;

.field public D:Ljava/lang/String;

.field public E:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

.field public H:Landroid/widget/RelativeLayout;

.field public final I:I

.field public final K:I

.field public final L:I

.field public M:Lcom/auraudio/music/online/onlinesource/b;

.field public a:Landroid/widget/ImageView;

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/LinearLayout;

.field public i:Landroid/widget/LinearLayout;

.field public j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public k:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

.field public l:Li6/h;

.field public m:Landroid/widget/ScrollView;

.field public n:Landroid/widget/ProgressBar;

.field public o:Lcom/auraudio/music/widget/m;

.field public p:Ljava/lang/String;

.field public q:LS7/c;

.field public r:LS7/c;

.field public s:Landroid/os/Handler;

.field public t:Landroid/os/Handler;

.field public u:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

.field public v:Landroidx/recyclerview/widget/LinearLayoutManager;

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

.field public z:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->O:Lorg/apache/log4j/Logger;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->p:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

    .line 12
    .line 13
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->u:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

    .line 17
    .line 18
    const/4 v1, -0x1

    .line 19
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->w:I

    .line 20
    .line 21
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->x:I

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y:Ljava/util/List;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->C:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->D:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I:I

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->K:I

    .line 39
    .line 40
    const/4 v0, 0x3

    .line 41
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->L:I

    .line 42
    .line 43
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Li6/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->x:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->S3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->E:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->E:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->T3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->Q3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->w:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private Q3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->n:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private S3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->n:Landroid/widget/ProgressBar;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Li6/h;->setLoadPlayPosition(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Li6/h;->setCurrentPlayPosition(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->w:I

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->w:I

    .line 57
    .line 58
    return-void
.end method

.method private downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v1, LO2/c;->f:LO2/c;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$d;

    .line 25
    .line 26
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Landroid/widget/ImageView;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->E:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getSize()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->z:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->E:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getSize()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->E:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->z:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->z:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->H:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->o:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->H:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->o:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->t:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$g;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->t:Landroid/os/Handler;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->s:Landroid/os/Handler;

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
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e;

    .line 51
    .line 52
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->q:LS7/c;

    .line 73
    .line 74
    new-instance v0, LS7/c$b;

    .line 75
    .line 76
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 77
    .line 78
    .line 79
    const v2, 0x7f08048f

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v2}, LS7/c$b;->U(I)LS7/c$b;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0, v2}, LS7/c$b;->S(I)LS7/c$b;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0, v1}, LS7/c$b;->K(Z)LS7/c$b;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0, v1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/4 v1, 0x2

    .line 103
    invoke-virtual {v0, v1}, LS7/c$b;->L(I)LS7/c$b;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, v3}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0, v4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 116
    .line 117
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    new-instance v1, LW7/e;

    .line 125
    .line 126
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    new-instance v1, Landroid/os/Handler;

    .line 134
    .line 135
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->r:LS7/c;

    .line 147
    .line 148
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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->v:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Li6/h$a;

    .line 41
    .line 42
    iget-object v0, v0, Li6/h$a;->b:Landroid/widget/TextView;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Li6/h;->setLoadPlayPosition(I)V

    .line 67
    .line 68
    .line 69
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 74
    .line 75
    iget p1, p1, Li6/h;->c:I

    .line 76
    .line 77
    const/4 p2, -0x1

    .line 78
    if-ne p1, p2, :cond_8

    .line 79
    .line 80
    return-void

    .line 81
    :cond_8
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 82
    .line 83
    .line 84
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 85
    .line 86
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->x:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->t:Landroid/os/Handler;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->t:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->w:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->setListViewAnimation(II)V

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
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$f;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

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

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->H:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->C:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->stopAllLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->s:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final R3(Landroid/content/Intent;)V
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
    new-instance v1, Lh6/Q;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lh6/Q;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a06ba

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/ProgressBar;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->n:Landroid/widget/ProgressBar;

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->n:Landroid/widget/ProgressBar;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 36
    .line 37
    .line 38
    const v0, 0x7f0a05f2

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroid/widget/ImageView;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->a:Landroid/widget/ImageView;

    .line 48
    .line 49
    const v0, 0x7f0a05ef

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/ImageView;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->b:Landroid/widget/ImageView;

    .line 59
    .line 60
    const v0, 0x7f0a05f9

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/widget/TextView;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->c:Landroid/widget/TextView;

    .line 70
    .line 71
    const v0, 0x7f0a05f3

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroid/widget/TextView;

    .line 79
    .line 80
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->d:Landroid/widget/TextView;

    .line 81
    .line 82
    const v0, 0x7f0a05f1

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Landroid/widget/ImageButton;

    .line 90
    .line 91
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->f:Landroid/widget/ImageButton;

    .line 92
    .line 93
    const v0, 0x7f0a0600

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Landroid/widget/ImageButton;

    .line 101
    .line 102
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->g:Landroid/widget/ImageButton;

    .line 103
    .line 104
    const v0, 0x7f0a05f7

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 112
    .line 113
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->k:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 114
    .line 115
    const v0, 0x7f0a05fe

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Landroid/widget/ScrollView;

    .line 123
    .line 124
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->m:Landroid/widget/ScrollView;

    .line 125
    .line 126
    const v0, 0x7f0a0094

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Landroid/widget/TextView;

    .line 134
    .line 135
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->e:Landroid/widget/TextView;

    .line 136
    .line 137
    const v0, 0x7f0a07ff

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Landroid/widget/LinearLayout;

    .line 145
    .line 146
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->i:Landroid/widget/LinearLayout;

    .line 147
    .line 148
    const v0, 0x7f0a05f5

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Landroid/widget/LinearLayout;

    .line 156
    .line 157
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->h:Landroid/widget/LinearLayout;

    .line 158
    .line 159
    const v0, 0x7f0a0805

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 167
    .line 168
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 169
    .line 170
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;

    .line 171
    .line 172
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 173
    .line 174
    .line 175
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->f:Landroid/widget/ImageButton;

    .line 176
    .line 177
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->g:Landroid/widget/ImageButton;

    .line 181
    .line 182
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 183
    .line 184
    .line 185
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->i:Landroid/widget/LinearLayout;

    .line 186
    .line 187
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 188
    .line 189
    .line 190
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->i:Landroid/widget/LinearLayout;

    .line 195
    .line 196
    const v2, 0x7f08048c

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->f:Landroid/widget/ImageButton;

    .line 203
    .line 204
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/Util;->reservedStatusBar(Landroid/view/View;Landroid/app/Activity;)V

    .line 205
    .line 206
    .line 207
    const-string v0, "id"

    .line 208
    .line 209
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->C:Ljava/lang/String;

    .line 214
    .line 215
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 216
    .line 217
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

    .line 222
    .line 223
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 227
    .line 228
    .line 229
    return-void
.end method

.method public final T3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V
    .locals 8

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getTrackList()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getDescription()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getLarge()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getLabelList()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string v5, "albums"

    .line 25
    .line 26
    iput-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->p:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->c:Landroid/widget/TextView;

    .line 29
    .line 30
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->d:Landroid/widget/TextView;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getArtist()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->h:Landroid/widget/LinearLayout;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 45
    .line 46
    .line 47
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/4 v5, 0x0

    .line 52
    if-nez v1, :cond_1

    .line 53
    .line 54
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 55
    .line 56
    invoke-static {v4, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-lez v4, :cond_1

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-ge v4, v6, :cond_1

    .line 74
    .line 75
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    check-cast v6, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 80
    .line 81
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-direct {p0, v6}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->h:Landroid/widget/LinearLayout;

    .line 90
    .line 91
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    add-int/lit8 v4, v4, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->a:Landroid/widget/ImageView;

    .line 98
    .line 99
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v4, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$b;

    .line 104
    .line 105
    invoke-direct {v4, p0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v4}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->b:Landroid/widget/ImageView;

    .line 116
    .line 117
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->r:LS7/c;

    .line 118
    .line 119
    invoke-virtual {v1, v3, v4, v6}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-nez v1, :cond_3

    .line 127
    .line 128
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_2

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->k:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->k:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 145
    .line 146
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->k:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 151
    .line 152
    const/16 v2, 0x8

    .line 153
    .line 154
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 155
    .line 156
    .line 157
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->e:Landroid/widget/TextView;

    .line 158
    .line 159
    new-instance v2, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getFormat()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string v3, " | "

    .line 172
    .line 173
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getBitrate()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->i:Landroid/widget/LinearLayout;

    .line 191
    .line 192
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 196
    .line 197
    if-nez p1, :cond_5

    .line 198
    .line 199
    new-instance p1, Li6/h;

    .line 200
    .line 201
    invoke-direct {p1, p0}, Li6/h;-><init>(Landroid/content/Context;)V

    .line 202
    .line 203
    .line 204
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 205
    .line 206
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$c;

    .line 207
    .line 208
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Ljava/util/List;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, v1}, Li6/h;->setOnAudioItemClickListener(Li6/h$c;)V

    .line 212
    .line 213
    .line 214
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->v:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 215
    .line 216
    if-nez p1, :cond_4

    .line 217
    .line 218
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 219
    .line 220
    invoke-direct {p1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 221
    .line 222
    .line 223
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->v:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 224
    .line 225
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 226
    .line 227
    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 228
    .line 229
    .line 230
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->j:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 231
    .line 232
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 233
    .line 234
    invoke-virtual {p1, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 235
    .line 236
    .line 237
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 238
    .line 239
    invoke-virtual {p1, v0}, Li6/h;->d(Ljava/util/List;)V

    .line 240
    .line 241
    .line 242
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->checkPlayPosition()V

    .line 243
    .line 244
    .line 245
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 246
    .line 247
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 248
    .line 249
    .line 250
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->m:Landroid/widget/ScrollView;

    .line 251
    .line 252
    invoke-virtual {p1, v5, v5}, Landroid/widget/ScrollView;->smoothScrollTo(II)V

    .line 253
    .line 254
    .line 255
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->updatePlayBar(Z)V

    .line 12
    .line 13
    .line 14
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
    const p1, 0x7f0d02a7

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->R3(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->initBottomBar()V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->initImageLoader()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->o:Lcom/auraudio/music/widget/m;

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

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->y:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->checkPlayPosition()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->l:Li6/h;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->u:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->u:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->u:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
