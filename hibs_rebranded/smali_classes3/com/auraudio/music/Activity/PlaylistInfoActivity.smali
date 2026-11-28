.class public Lcom/auraudio/music/Activity/PlaylistInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/M$a;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

.field public D:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public E:Landroid/view/View;

.field public H:I

.field public I:Landroid/widget/FrameLayout;

.field public a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/ImageView;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

.field public k:Lt5/M;

.field public l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public m:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public n:Landroid/view/View;

.field public o:Landroid/view/View;

.field public p:Lcom/auraudio/music/widget/m;

.field public final q:I

.field public final r:I

.field public final s:I

.field public t:I

.field public u:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public v:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public w:Z

.field public x:Z

.field public final y:Ljava/lang/String;

.field public final z:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->m:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    iput v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->q:I

    .line 13
    .line 14
    const/4 v0, 0x3

    .line 15
    iput v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->r:I

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    iput v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->s:I

    .line 19
    .line 20
    const/4 v0, -0x1

    .line 21
    iput v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->t:I

    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->u:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->v:Ljava/util/ArrayList;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->w:Z

    .line 39
    .line 40
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->x:Z

    .line 41
    .line 42
    const-string v0, "remove_sdcard_file"

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->y:Ljava/lang/String;

    .line 45
    .line 46
    const-string v0, "com.auraudio.music.delete.db.playlistinfoactivity"

    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->z:Ljava/lang/String;

    .line 49
    .line 50
    return-void
.end method

.method private C3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->c:Landroid/widget/ImageView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private D3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->m:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1, v1}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/Activity/Z2;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Z2;-><init>(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/Activity/a3;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/a3;-><init>(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 42
    .line 43
    new-instance v1, Lcom/auraudio/music/Activity/b3;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/b3;-><init>(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter$OnRecyclerItemLongClickListener;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 52
    .line 53
    new-instance v1, Lcom/auraudio/music/Activity/PlaylistInfoActivity$b;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity$b;-><init>(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private synthetic F3(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-long v4, p2

    .line 5
    move-object v2, p1

    .line 6
    move v3, p2

    .line 7
    invoke-interface/range {v0 .. v5}, Lt5/M;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic G3(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    int-to-long v4, p2

    .line 7
    move-object v2, p1

    .line 8
    move v3, p2

    .line 9
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private H3()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->m:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->m:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;->RecyclerView:Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;

    .line 16
    .line 17
    invoke-interface {v0, v1, v2, v3}, Lt5/M;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, -0x1

    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getItemCount()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x1

    .line 32
    if-lt v0, v1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->getItemCount()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sub-int/2addr v0, v2

    .line 41
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v3, "find_play_music_mode"

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const/4 v5, 0x2

    .line 52
    invoke-virtual {v1, v3, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-ne v2, v1, :cond_2

    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    if-ne v5, v1, :cond_3

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01c8

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->I:Landroid/widget/FrameLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->p:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->i:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->c:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->e:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->f:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private initUI()V
    .locals 4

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
    new-instance v1, Lcom/auraudio/music/Activity/c3;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/c3;-><init>(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a01f8

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->n:Landroid/view/View;

    .line 26
    .line 27
    const v0, 0x7f0a01f7

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->o:Landroid/view/View;

    .line 35
    .line 36
    const v0, 0x7f0a0a20

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/ImageView;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->b:Landroid/widget/ImageView;

    .line 46
    .line 47
    const v0, 0x7f0a0a21

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/TextView;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->g:Landroid/widget/TextView;

    .line 57
    .line 58
    const v0, 0x7f0a0a23

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/widget/TextView;

    .line 66
    .line 67
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->i:Landroid/widget/TextView;

    .line 68
    .line 69
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    const v0, 0x7f0a06f2

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 84
    .line 85
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 86
    .line 87
    const/4 v1, 0x0

    .line 88
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 89
    .line 90
    .line 91
    const v0, 0x7f0a03e9

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Landroid/widget/ImageView;

    .line 99
    .line 100
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->c:Landroid/widget/ImageView;

    .line 101
    .line 102
    const/4 v2, 0x1

    .line 103
    invoke-virtual {v0, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->c:Landroid/widget/ImageView;

    .line 107
    .line 108
    const v2, 0x7f1300fa

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 116
    .line 117
    .line 118
    const v0, 0x7f0a040b

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Landroid/widget/ImageView;

    .line 126
    .line 127
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->d:Landroid/widget/ImageView;

    .line 128
    .line 129
    const v0, 0x7f0a094a

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Landroid/widget/TextView;

    .line 137
    .line 138
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->h:Landroid/widget/TextView;

    .line 139
    .line 140
    const v0, 0x7f0a0a1f

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Landroid/widget/ImageView;

    .line 148
    .line 149
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->e:Landroid/widget/ImageView;

    .line 150
    .line 151
    const/4 v2, 0x4

    .line 152
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 153
    .line 154
    .line 155
    const v0, 0x7f0a0a1e

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Landroid/widget/ImageView;

    .line 163
    .line 164
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->f:Landroid/widget/ImageView;

    .line 165
    .line 166
    const v0, 0x7f0a0a1d

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->initListener()V

    .line 174
    .line 175
    .line 176
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-eqz v3, :cond_0

    .line 181
    .line 182
    iget-object v3, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->h:Landroid/widget/TextView;

    .line 183
    .line 184
    invoke-virtual {v3, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 185
    .line 186
    .line 187
    const/16 v3, 0x8

    .line 188
    .line 189
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 190
    .line 191
    .line 192
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    iget-object v3, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->b:Landroid/widget/ImageView;

    .line 197
    .line 198
    invoke-virtual {v2, v3, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 199
    .line 200
    .line 201
    const v1, 0x7f0a045a

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    check-cast v1, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 209
    .line 210
    iput-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->D:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 211
    .line 212
    new-instance v2, Lcom/auraudio/music/Activity/PlaylistInfoActivity$a;

    .line 213
    .line 214
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity$a;-><init>(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->E:Landroid/view/View;

    .line 225
    .line 226
    if-eqz v0, :cond_1

    .line 227
    .line 228
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    iput v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->H:I

    .line 233
    .line 234
    :cond_1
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

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/PlaylistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->E3(Landroid/view/View;)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->I:Landroid/widget/FrameLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/Activity/PlaylistInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->G3(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/PlaylistInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->F3(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/PlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->H3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/PlaylistInfoActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->D:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A3()V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-ne v0, v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    goto :goto_1

    .line 30
    :catch_0
    move-exception v0

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 33
    :goto_1
    const v2, 0x7f0a01c8

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    const/16 v1, 0x8

    .line 43
    .line 44
    :cond_2
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    :goto_3
    return-void
.end method

.method public B3()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.delete.db.playlistinfoactivity"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->r(Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final synthetic E3(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, p1, v1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->i:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->n:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->o:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public g2(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->m:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->g:Landroid/widget/TextView;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f1306e6

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const/4 v3, 0x1

    .line 55
    new-array v3, v3, [Ljava/lang/Object;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    aput-object v2, v3, v4

    .line 59
    .line 60
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->setDeleteActivityName(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->h:Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 76
    .line 77
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->E:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->H:I

    .line 2
    .line 3
    return v0
.end method

.method public o(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setLoadingItem(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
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
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const v0, 0x7f0a0a23

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    packed-switch p1, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/M;->onClickPlayAllButton()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 26
    .line 27
    invoke-interface {p1}, Lt5/M;->onClickChangeShowButton()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 32
    .line 33
    invoke-interface {p1}, Lt5/M;->onClickBatchModeButton()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 38
    .line 39
    invoke-interface {p1}, Lt5/M;->onClickPlayRandomButton()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void

    .line 47
    :pswitch_data_0
    .packed-switch 0x7f0a0a1e
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->updatePlayBar(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0068

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->initBottomPlayBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->D3()V

    .line 17
    .line 18
    .line 19
    new-instance p1, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;

    .line 20
    .line 21
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-interface {p1, p0, p0, v0}, Lt5/M;->getView(Lt5/M$a;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->B3()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->C3()V

    .line 40
    .line 41
    .line 42
    :cond_0
    const p1, 0x7f0a01ec

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->removeBottomPlayBar()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 32
    .line 33
    .line 34
    :cond_2
    const-string v0, ""

    .line 35
    .line 36
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->setDeleteActivityName(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/M;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->A3()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/M;->onStart()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->k:Lt5/M;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/M;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public updateCover(Landroid/graphics/Bitmap;)V
    .locals 0

    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PlaylistInfoActivity;->j:Lcom/auraudio/music/ui/adapters/PlaylistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
