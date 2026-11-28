.class public Lo6/c;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/widget/SectionIndexer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo6/c$d;,
        Lo6/c$e;,
        Lo6/c$b;,
        Lo6/c$a;,
        Lo6/c$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/view/View$OnLongClickListener;",
        "Landroid/widget/SectionIndexer;"
    }
.end annotation


# static fields
.field public static final m:I = 0x4

.field public static final n:I = 0x5

.field public static final o:I = 0x6

.field public static final p:I = 0x7

.field public static final q:I = 0x8

.field public static final r:I = 0x9

.field public static final s:I = 0xa


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lo6/c$d;

.field public c:Lo6/c$e;

.field public d:Landroid/view/View$OnClickListener;

.field public e:Z

.field public f:I

.field public g:LI2/b;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field public i:I

.field public j:Z

.field public k:Ljava/lang/String;

.field public l:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lo6/c;->e:Z

    .line 6
    .line 7
    iput v0, p0, Lo6/c;->f:I

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lo6/c;->h:Ljava/util/List;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lo6/c;->i:I

    .line 18
    .line 19
    iput-boolean v0, p0, Lo6/c;->j:Z

    .line 20
    .line 21
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 22
    .line 23
    iput-object v0, p0, Lo6/c;->k:Ljava/lang/String;

    .line 24
    .line 25
    iput-object p1, p0, Lo6/c;->a:Landroid/content/Context;

    .line 26
    .line 27
    iput p2, p0, Lo6/c;->f:I

    .line 28
    .line 29
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, LI2/b;->g0()LI2/b;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object p2, LO2/c;->f:LO2/c;

    .line 48
    .line 49
    invoke-virtual {p1, p2}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const p2, 0x7f08048f

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p2}, LI2/b;->y0(I)LI2/b;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, LI2/b;->k0()LI2/b;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const/16 p2, 0xc8

    .line 65
    .line 66
    invoke-virtual {p1, p2, p2}, LI2/b;->x0(II)LI2/b;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Lo6/c;->g:LI2/b;

    .line 71
    .line 72
    return-void
.end method

.method public static synthetic c(Lo6/c;LH4/u;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lo6/c;->lambda$onBindViewHolder$0(LH4/u;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lo6/c;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-boolean v2, p0, Lo6/c;->j:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x3

    .line 22
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    const/16 v2, 0x8

    .line 29
    .line 30
    :cond_1
    iget-object v3, p0, Lo6/c;->a:Landroid/content/Context;

    .line 31
    .line 32
    const/high16 v4, 0x41c00000    # 24.0f

    .line 33
    .line 34
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    sub-int/2addr v0, v3

    .line 39
    div-int/2addr v0, v2

    .line 40
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 41
    .line 42
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 43
    .line 44
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final d(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    return p1
.end method

.method public final e(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/c;->l:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;->onClick(Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public f(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lo6/c;->i:I

    .line 2
    .line 3
    iget-object p1, p0, Lo6/c;->h:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lo6/c;->h:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {p1, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/c;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    return v0
.end method

.method public getItemViewType(I)I
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p0}, Lo6/c;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, -0x1

    .line 10
    .line 11
    if-ne v0, p1, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x5

    .line 14
    return p1

    .line 15
    :cond_1
    iget p1, p0, Lo6/c;->f:I

    .line 16
    .line 17
    const/16 v0, 0x9

    .line 18
    .line 19
    if-ne p1, v0, :cond_2

    .line 20
    .line 21
    return v0

    .line 22
    :cond_2
    const/16 v0, 0xa

    .line 23
    .line 24
    if-ne p1, v0, :cond_3

    .line 25
    .line 26
    return v0

    .line 27
    :cond_3
    const/4 v0, 0x7

    .line 28
    if-ne p1, v0, :cond_4

    .line 29
    .line 30
    return v0

    .line 31
    :cond_4
    return p1
.end method

.method public getPositionForSection(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public getSectionForPosition(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public getSections()[Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lo6/c;->k:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object v2, p0, Lo6/c;->k:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lo6/c;->k:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    aput-object v2, v0, v1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public final initCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    if-nez p2, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 4
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 5
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    goto :goto_0

    .line 6
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 7
    :goto_0
    iget-object v0, p0, Lo6/c;->a:Landroid/content/Context;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    goto :goto_1

    .line 8
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    :cond_4
    :goto_1
    return-void
.end method

.method public final initCurrentPlayViewIv(Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 2

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 10
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    if-eqz v1, :cond_4

    if-nez p2, :cond_1

    goto :goto_1

    .line 11
    :cond_1
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 13
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    goto :goto_0

    .line 14
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 15
    :goto_0
    iget-object v0, p0, Lo6/c;->a:Landroid/content/Context;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    goto :goto_1

    .line 16
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    :cond_4
    :goto_1
    return-void
.end method

.method public final initOnlineCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 4

    .line 1
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 53
    .line 54
    :goto_0
    iget-object v0, p0, Lo6/c;->a:Landroid/content/Context;

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    return-void
.end method

.method public final synthetic lambda$onBindViewHolder$0(LH4/u;ILandroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lo6/c;->e(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 7

    .line 1
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x5

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x4

    .line 8
    if-eq v0, v3, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lo6/c;->h:Ljava/util/List;

    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lo6/c;->d(I)I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    move-object v0, v2

    .line 31
    :goto_1
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-ne v3, v4, :cond_2

    .line 36
    .line 37
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 38
    .line 39
    const v0, 0x7f0a0962

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/RecyclerCommonViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p0, p1, p2}, Lo6/c;->updateTitleText(Landroid/widget/TextView;I)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_2
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-ne v1, v3, :cond_3

    .line 58
    .line 59
    check-cast p1, Lo6/c$b;

    .line 60
    .line 61
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 62
    .line 63
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p1, Lo6/c$b;->a:Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-virtual {p0, p1, p2}, Lo6/c;->updateLoadMoreText(Landroid/widget/TextView;I)V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :cond_3
    const/16 v1, 0x8

    .line 78
    .line 79
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-ne v1, v3, :cond_4

    .line 84
    .line 85
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->isMmqMusic()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    check-cast p1, LH4/u;

    .line 94
    .line 95
    iget-object v4, p1, LH4/u;->a:Landroid/view/View;

    .line 96
    .line 97
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v4, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object v4, p1, LH4/u;->c:Landroid/widget/TextView;

    .line 105
    .line 106
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, p0, Lo6/c;->a:Landroid/content/Context;

    .line 110
    .line 111
    iget-object v4, p1, LH4/u;->e:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 112
    .line 113
    invoke-static {v2, v4, v1}, LH4/u;->j(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iget-object v1, p1, LH4/u;->f:Landroid/widget/ImageView;

    .line 117
    .line 118
    iget v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 119
    .line 120
    iget v4, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 121
    .line 122
    iget-wide v5, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 123
    .line 124
    long-to-int v6, v5

    .line 125
    invoke-static {v1, v2, v4, v6, v3}, LH4/u;->k(Landroid/widget/ImageView;IIIZ)V

    .line 126
    .line 127
    .line 128
    iget-object v1, p1, LH4/u;->h:Landroid/widget/CheckBox;

    .line 129
    .line 130
    iget-object v2, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 131
    .line 132
    iget-object v4, p0, Lo6/c;->d:Landroid/view/View$OnClickListener;

    .line 133
    .line 134
    invoke-static {p2, v1, v2, v4}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 135
    .line 136
    .line 137
    iget-object v1, p1, LH4/u;->l:Landroid/widget/ImageView;

    .line 138
    .line 139
    invoke-static {v3, v1}, LH4/u;->initMmqShow(ZLandroid/widget/ImageView;)V

    .line 140
    .line 141
    .line 142
    iget-object v1, p0, Lo6/c;->a:Landroid/content/Context;

    .line 143
    .line 144
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const v1, 0x7f080492

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0, v1}, LI2/b;->y0(I)LI2/b;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    iget-object v1, p1, LH4/u;->j:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 166
    .line 167
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 168
    .line 169
    .line 170
    iget-object v0, p1, LH4/u;->g:Landroid/widget/ImageView;

    .line 171
    .line 172
    new-instance v1, Lo6/b;

    .line 173
    .line 174
    invoke-direct {v1, p0, p1, p2}, Lo6/b;-><init>(Lo6/c;LH4/u;I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    goto/16 :goto_2

    .line 181
    .line 182
    :cond_4
    const/4 v1, 0x7

    .line 183
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    const/16 v4, 0xa

    .line 188
    .line 189
    if-eq v1, v3, :cond_5

    .line 190
    .line 191
    const/16 v1, 0x9

    .line 192
    .line 193
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-eq v1, v3, :cond_5

    .line 198
    .line 199
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-ne v4, v1, :cond_7

    .line 204
    .line 205
    :cond_5
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 206
    .line 207
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 208
    .line 209
    check-cast p1, Lo6/c$a;

    .line 210
    .line 211
    iget-object v5, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 212
    .line 213
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    iget-object v5, p1, Lo6/c$a;->d:Landroid/widget/TextView;

    .line 221
    .line 222
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    iget-object v1, p1, Lo6/c$a;->f:Landroid/widget/CheckBox;

    .line 226
    .line 227
    invoke-static {p2, v1, v2, v2}, LH4/u;->b(ILandroid/widget/CheckBox;Landroid/widget/ImageView;Landroid/view/View$OnClickListener;)V

    .line 228
    .line 229
    .line 230
    iget-object v1, p1, Lo6/c$a;->a:Landroid/widget/RelativeLayout;

    .line 231
    .line 232
    iget-object v2, p1, Lo6/c$a;->e:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 233
    .line 234
    invoke-virtual {p0, v1, v2}, Lo6/c;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 235
    .line 236
    .line 237
    iget-object v1, p1, Lo6/c$a;->d:Landroid/widget/TextView;

    .line 238
    .line 239
    invoke-virtual {p0, v1, v0}, Lo6/c;->initOnlineCurrentPlayViewIv(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, p2}, Lo6/c;->getItemViewType(I)I

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    if-ne v4, p2, :cond_6

    .line 247
    .line 248
    iget-object p2, p1, Lo6/c$a;->c:Landroid/widget/TextView;

    .line 249
    .line 250
    const-string v1, ""

    .line 251
    .line 252
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 253
    .line 254
    .line 255
    iget-object p2, p0, Lo6/c;->a:Landroid/content/Context;

    .line 256
    .line 257
    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 262
    .line 263
    invoke-virtual {p2, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 264
    .line 265
    .line 266
    move-result-object p2

    .line 267
    invoke-virtual {p2}, LI2/g;->K0()LI2/c;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    const v0, 0x7f080491

    .line 272
    .line 273
    .line 274
    invoke-virtual {p2, v0}, LI2/b;->y0(I)LI2/b;

    .line 275
    .line 276
    .line 277
    move-result-object p2

    .line 278
    iget-object p1, p1, Lo6/c$a;->e:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 279
    .line 280
    invoke-virtual {p2, p1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 281
    .line 282
    .line 283
    goto :goto_2

    .line 284
    :cond_6
    iget-object p2, p0, Lo6/c;->a:Landroid/content/Context;

    .line 285
    .line 286
    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 291
    .line 292
    invoke-virtual {p2, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 293
    .line 294
    .line 295
    move-result-object p2

    .line 296
    invoke-virtual {p2}, LI2/g;->K0()LI2/c;

    .line 297
    .line 298
    .line 299
    move-result-object p2

    .line 300
    const v0, 0x7f08048f

    .line 301
    .line 302
    .line 303
    invoke-virtual {p2, v0}, LI2/b;->y0(I)LI2/b;

    .line 304
    .line 305
    .line 306
    move-result-object p2

    .line 307
    iget-object v0, p1, Lo6/c$a;->e:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 308
    .line 309
    invoke-virtual {p2, v0}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 310
    .line 311
    .line 312
    iget-object p1, p1, Lo6/c$a;->c:Landroid/widget/TextView;

    .line 313
    .line 314
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    :cond_7
    :goto_2
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Lo6/c;->getItemViewType(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x4

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, p0, Lo6/c;->b:Lo6/c$d;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v1, p1, v0}, Lo6/c$d;->onItemClick(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 2

    .line 1
    const/4 p1, 0x4

    .line 2
    const/4 v0, 0x0

    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lo6/c;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const p2, 0x7f0d0110

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance p2, Lcom/auraudio/music/tools/RecyclerCommonViewHolder;

    .line 19
    .line 20
    invoke-direct {p2, p1}, Lcom/auraudio/music/tools/RecyclerCommonViewHolder;-><init>(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-object p2

    .line 24
    :cond_0
    const/4 p1, 0x5

    .line 25
    const/4 v1, 0x1

    .line 26
    if-ne p2, p1, :cond_2

    .line 27
    .line 28
    iget-object p1, p0, Lo6/c;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const p2, 0x7f0d010f

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    new-instance p2, Lo6/c$b;

    .line 57
    .line 58
    invoke-direct {p2, p1}, Lo6/c$b;-><init>(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    return-object p2

    .line 62
    :cond_2
    const/16 p1, 0x8

    .line 63
    .line 64
    if-ne p2, p1, :cond_4

    .line 65
    .line 66
    iget-object p1, p0, Lo6/c;->a:Landroid/content/Context;

    .line 67
    .line 68
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const p2, 0x7f0d01a2

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-eqz p2, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    new-instance p2, LH4/u;

    .line 98
    .line 99
    invoke-direct {p2, p1}, LH4/u;-><init>(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
    return-object p2

    .line 103
    :cond_4
    const/4 p1, 0x7

    .line 104
    if-eq p2, p1, :cond_6

    .line 105
    .line 106
    const/16 p1, 0xa

    .line 107
    .line 108
    if-eq p2, p1, :cond_6

    .line 109
    .line 110
    const/16 p1, 0x9

    .line 111
    .line 112
    if-ne p2, p1, :cond_5

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_5
    return-object v0

    .line 116
    :cond_6
    :goto_0
    iget-object p1, p0, Lo6/c;->a:Landroid/content/Context;

    .line 117
    .line 118
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    const p2, 0x7f0d0199

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    if-eqz p2, :cond_7

    .line 140
    .line 141
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 145
    .line 146
    .line 147
    :cond_7
    new-instance p2, Lo6/c$a;

    .line 148
    .line 149
    invoke-direct {p2, p0, p1}, Lo6/c$a;-><init>(Lo6/c;Landroid/view/View;)V

    .line 150
    .line 151
    .line 152
    return-object p2
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Lo6/c;->getItemViewType(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x4

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, v0}, Lo6/c;->getItemViewType(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x5

    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v0, p0, Lo6/c;->c:Lo6/c$e;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-interface {v0, p1, v1}, Lo6/c$e;->onItemLongClick(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1
.end method

.method public setOnCLickOptionListener(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/c;->l:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lo6/c$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/c;->b:Lo6/c$d;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lo6/c$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/c;->c:Lo6/c$e;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/c;->d:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnlineResultTotalCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo6/c;->i:I

    .line 2
    .line 3
    return-void
.end method

.method public final updateLoadMoreText(Landroid/widget/TextView;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lo6/c;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    iget v0, p0, Lo6/c;->i:I

    .line 8
    .line 9
    if-lt p2, v0, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lo6/c;->a:Landroid/content/Context;

    .line 12
    .line 13
    const v0, 0x7f130362

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p2, p0, Lo6/c;->a:Landroid/content/Context;

    .line 25
    .line 26
    const v0, 0x7f130361

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method public final updateTitleText(Landroid/widget/TextView;I)V
    .locals 3

    .line 1
    iget-object p2, p0, Lo6/c;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x3

    .line 8
    const/4 v1, 0x0

    .line 9
    if-lez p2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lo6/c;->a:Landroid/content/Context;

    .line 12
    .line 13
    iget v2, p0, Lo6/c;->i:I

    .line 14
    .line 15
    invoke-static {p2, p1, v1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p2, p0, Lo6/c;->a:Landroid/content/Context;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-static {p2, p1, v2, v1, v0}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method
