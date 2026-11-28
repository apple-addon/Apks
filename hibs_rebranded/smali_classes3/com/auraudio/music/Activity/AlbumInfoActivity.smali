.class public Lcom/auraudio/music/Activity/AlbumInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/e$a;
.implements Landroid/view/View$OnClickListener;
.implements Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;


# instance fields
.field public C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

.field public D:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public H:Landroid/widget/FrameLayout;

.field public a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/ImageView;

.field public d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public e:Landroidx/appcompat/widget/Toolbar;

.field public f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

.field public g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/TextView;

.field public m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/ImageButton;

.field public q:Landroid/widget/ImageButton;

.field public r:Landroid/widget/ImageButton;

.field public s:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public t:Landroid/view/View;

.field public u:Landroid/view/View;

.field public v:Lcom/google/android/material/appbar/AppBarLayout;

.field public w:Landroid/widget/ImageButton;

.field public x:Lcom/auraudio/music/widget/m;

.field public y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final z:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "com.auraudio.music.delete.db.albuminfoactivity"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->z:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->L3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->c:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method private E3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->p:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->q:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->r:Landroid/widget/ImageButton;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->w:Landroid/widget/ImageButton;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->o:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a0487

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->v:Lcom/google/android/material/appbar/AppBarLayout;

    .line 37
    .line 38
    new-instance v1, Lcom/auraudio/music/Activity/AlbumInfoActivity$a;

    .line 39
    .line 40
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity$a;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout;->addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 47
    .line 48
    new-instance v1, Lcom/auraudio/music/Activity/AlbumInfoActivity$b;

    .line 49
    .line 50
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity$b;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private G3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->p:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->w:Landroid/widget/ImageButton;

    .line 8
    .line 9
    const v1, 0x7f0603dc

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->q:Landroid/widget/ImageButton;

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->r:Landroid/widget/ImageButton;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private H3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->D:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, p0, v1, v1}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 33
    .line 34
    new-instance v1, Lcom/auraudio/music/Activity/v;

    .line 35
    .line 36
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/v;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 43
    .line 44
    new-instance v1, Lcom/auraudio/music/Activity/w;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/w;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 53
    .line 54
    new-instance v1, Lcom/auraudio/music/Activity/x;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/x;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 63
    .line 64
    new-instance v1, Lcom/auraudio/music/Activity/AlbumInfoActivity$c;

    .line 65
    .line 66
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity$c;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method private synthetic I3(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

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
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic J3(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic K3(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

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
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onClickOptionButton(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private L3()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->D:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->D:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->getItemCount()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sub-int/2addr v0, v2

    .line 41
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->v:Lcom/google/android/material/appbar/AppBarLayout;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-virtual {v1, v3}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-string v3, "find_play_music_mode"

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const/4 v5, 0x2

    .line 58
    invoke-virtual {v1, v3, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-ne v2, v1, :cond_2

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 65
    .line 66
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    if-ne v5, v1, :cond_3

    .line 71
    .line 72
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 81
    .line 82
    .line 83
    :goto_0
    return-void
.end method

.method private M3(Landroid/widget/TextView;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f080080

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/16 v2, 0x1e

    .line 14
    .line 15
    invoke-virtual {v0, v1, v1, v2, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v0, v1, v1, v1}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x5

    .line 23
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private N3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 6
    .line 7
    const v2, 0x7f08048f

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->x:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->H:Landroid/widget/FrameLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->x:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->x:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/u;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/u;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a01f8

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->t:Landroid/view/View;

    .line 28
    .line 29
    const v0, 0x7f0a01f7

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->u:Landroid/view/View;

    .line 37
    .line 38
    const v0, 0x7f0a06f2

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 51
    .line 52
    .line 53
    const v0, 0x7f0a0122

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/widget/ImageButton;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->p:Landroid/widget/ImageButton;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const v3, 0x7f060414

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->p:Landroid/widget/ImageButton;

    .line 79
    .line 80
    const v2, 0x7f1300fa

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    const v0, 0x7f0a0402

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/widget/ImageView;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 100
    .line 101
    const v0, 0x7f0a0404

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroid/widget/ImageView;

    .line 109
    .line 110
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->c:Landroid/widget/ImageView;

    .line 111
    .line 112
    const v0, 0x7f0a0488

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    .line 120
    .line 121
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->e:Landroidx/appcompat/widget/Toolbar;

    .line 122
    .line 123
    const v0, 0x7f0a0906

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroid/widget/TextView;

    .line 131
    .line 132
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->h:Landroid/widget/TextView;

    .line 133
    .line 134
    const v0, 0x7f0a090a

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Landroid/widget/TextView;

    .line 142
    .line 143
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->i:Landroid/widget/TextView;

    .line 144
    .line 145
    const v0, 0x7f0a0977

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    check-cast v0, Landroid/widget/TextView;

    .line 153
    .line 154
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->j:Landroid/widget/TextView;

    .line 155
    .line 156
    const v0, 0x7f0a097f

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Landroid/widget/TextView;

    .line 164
    .line 165
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->k:Landroid/widget/TextView;

    .line 166
    .line 167
    const v0, 0x7f0a03f2

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Landroid/widget/ImageButton;

    .line 175
    .line 176
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->w:Landroid/widget/ImageButton;

    .line 177
    .line 178
    const v2, 0x7f130125

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 186
    .line 187
    .line 188
    const v0, 0x7f0a0487

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Landroid/widget/TextView;

    .line 196
    .line 197
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->o:Landroid/widget/TextView;

    .line 198
    .line 199
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 204
    .line 205
    .line 206
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->o:Landroid/widget/TextView;

    .line 207
    .line 208
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 213
    .line 214
    .line 215
    const v0, 0x7f0a0480

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 223
    .line 224
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 225
    .line 226
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/CollapsingToolbarLayout;->setTitleEnabled(Z)V

    .line 227
    .line 228
    .line 229
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 230
    .line 231
    const/16 v1, 0x11

    .line 232
    .line 233
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/CollapsingToolbarLayout;->setCollapsedTitleGravity(I)V

    .line 234
    .line 235
    .line 236
    const v0, 0x7f0a0957

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    check-cast v0, Landroid/widget/TextView;

    .line 244
    .line 245
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->n:Landroid/widget/TextView;

    .line 246
    .line 247
    const v0, 0x7f0a03e6

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    check-cast v0, Landroid/widget/ImageButton;

    .line 255
    .line 256
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->q:Landroid/widget/ImageButton;

    .line 257
    .line 258
    const v0, 0x7f0a03e5

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    check-cast v0, Landroid/widget/ImageButton;

    .line 266
    .line 267
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->r:Landroid/widget/ImageButton;

    .line 268
    .line 269
    const v1, 0x7f130112

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 277
    .line 278
    .line 279
    const v0, 0x7f0a0489

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    check-cast v0, Landroid/widget/TextView;

    .line 287
    .line 288
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->l:Landroid/widget/TextView;

    .line 289
    .line 290
    const v0, 0x7f0a047e

    .line 291
    .line 292
    .line 293
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    .line 298
    .line 299
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->v:Lcom/google/android/material/appbar/AppBarLayout;

    .line 300
    .line 301
    const v0, 0x7f0a045a

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 309
    .line 310
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 311
    .line 312
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->i:Landroid/widget/TextView;

    .line 313
    .line 314
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 315
    .line 316
    .line 317
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->j:Landroid/widget/TextView;

    .line 318
    .line 319
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 320
    .line 321
    .line 322
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->h:Landroid/widget/TextView;

    .line 323
    .line 324
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 325
    .line 326
    .line 327
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->x:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->x:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/AlbumInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->I3(Landroid/view/View;I)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->H:Landroid/widget/FrameLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/Activity/AlbumInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/AlbumInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->J3(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/AlbumInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->K3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->l:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public F3()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.delete.db.albuminfoactivity"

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
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->m(Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->q(Lcom/auraudio/music/broadcast/RemoveFileBroadcast$b;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d1(Z)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 5
    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->t:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public e2(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    const v0, 0x7f130737

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultStyleString:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->j:Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->j:Landroid/widget/TextView;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    const-string p1, " : "

    .line 42
    .line 43
    const v1, 0x7f1306d4

    .line 44
    .line 45
    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->k:Landroid/widget/TextView;

    .line 49
    .line 50
    new-instance v2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->k:Landroid/widget/TextView;

    .line 77
    .line 78
    new-instance v2, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 109
    .line 110
    .line 111
    :goto_1
    return-void
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->u:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->onActivityResult(IILandroid/content/Intent;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->j:Landroid/widget/TextView;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y3(Landroid/widget/TextView;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->i:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y3(Landroid/widget/TextView;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->h:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y3(Landroid/widget/TextView;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onClickPlayRandomButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onClickPlayAllMusicButton()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :sswitch_5
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onClickChangeSortButton()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :sswitch_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onClickBatchModeButton()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :sswitch_7
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onClickBackButton()V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void

    .line 57
    :sswitch_data_0
    .sparse-switch
        0x7f0a0122 -> :sswitch_7
        0x7f0a03e5 -> :sswitch_6
        0x7f0a03e6 -> :sswitch_5
        0x7f0a03f2 -> :sswitch_4
        0x7f0a0487 -> :sswitch_3
        0x7f0a0906 -> :sswitch_2
        0x7f0a090a -> :sswitch_1
        0x7f0a0977 -> :sswitch_0
    .end sparse-switch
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->updatePlayBar(Z)V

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
    const p1, 0x7f0d001d

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->initUI()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->H3()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->E3()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->initBottomPlayBar()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->N3()V

    .line 26
    .line 27
    .line 28
    new-instance p1, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 29
    .line 30
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 34
    .line 35
    invoke-virtual {p1, p0, p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getView(Lt5/e$a;Landroid/app/Activity;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->F3()V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    invoke-virtual {p0, p1, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->e2(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->G3()V

    .line 59
    .line 60
    .line 61
    :cond_0
    const p1, 0x7f0a034c

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    const p1, 0x7f0a0488

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->removeBottomPlayBar()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 38
    .line 39
    :cond_1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onPause()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onResume()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->x:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateUI()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->onStop()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->s:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->h:Landroid/widget/TextView;

    .line 25
    .line 26
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    const-string v2, "\u672a\u77e5"

    .line 40
    .line 41
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-lez v2, :cond_2

    .line 52
    .line 53
    invoke-virtual {p3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    const-string v4, "sDefaultsArtistsName"

    .line 64
    .line 65
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->i:Landroid/widget/TextView;

    .line 72
    .line 73
    invoke-virtual {v2, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->i:Landroid/widget/TextView;

    .line 78
    .line 79
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {p2, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->i:Landroid/widget/TextView;

    .line 88
    .line 89
    invoke-virtual {v2, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    const v2, 0x7f1306e6

    .line 101
    .line 102
    .line 103
    if-eqz p2, :cond_3

    .line 104
    .line 105
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->n:Landroid/widget/TextView;

    .line 106
    .line 107
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    new-array v0, v0, [Ljava/lang/Object;

    .line 120
    .line 121
    aput-object v3, v0, v1

    .line 122
    .line 123
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->n:Landroid/widget/TextView;

    .line 132
    .line 133
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    new-array v0, v0, [Ljava/lang/Object;

    .line 146
    .line 147
    aput-object v3, v0, v1

    .line 148
    .line 149
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    :goto_1
    iput-object p3, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->s:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 157
    .line 158
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 159
    .line 160
    invoke-virtual {p2, p3}, Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 161
    .line 162
    .line 163
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->l:Landroid/widget/TextView;

    .line 164
    .line 165
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public s(Ljava/lang/String;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getImageLoaderOptions()LS7/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getIamgeLoaderListener()LY7/a;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "null"

    .line 22
    .line 23
    invoke-virtual {p1, v3, v0, v1, v2}, LS7/e;->t(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getImageLoaderOptions()LS7/c;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->m:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getIamgeLoaderListener()LY7/a;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v0, p1, v1, v2, v3}, LS7/e;->t(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method

.method public u(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_6

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_3

    .line 76
    .line 77
    :cond_2
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 78
    .line 79
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 80
    .line 81
    const/16 v0, 0xc8

    .line 82
    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_5

    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const-string v1, "http://"

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_4

    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const-string v1, "https://"

    .line 116
    .line 117
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_5

    .line 122
    .line 123
    :cond_4
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {p1, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    sget-object v1, LO2/c;->e:LO2/c;

    .line 142
    .line 143
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1, v0, v0}, LI2/b;->x0(II)LI2/b;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    new-instance v0, Lcom/auraudio/music/Activity/AlbumInfoActivity$d;

    .line 152
    .line 153
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity$d;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_5
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 165
    .line 166
    invoke-virtual {p1, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    sget-object v1, LO2/c;->c:LO2/c;

    .line 175
    .line 176
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->y:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 181
    .line 182
    invoke-virtual {p1, v1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p1, v0, v0}, LI2/b;->x0(II)LI2/b;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    new-instance v0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;

    .line 191
    .line 192
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;-><init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 196
    .line 197
    .line 198
    :cond_6
    :goto_0
    return-void
.end method

.method public updateCover(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity;->c:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public y3(Landroid/widget/TextView;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lcom/xujiaji/happybubble/a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/xujiaji/happybubble/a;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lcom/xujiaji/happybubble/a;->g(Landroid/view/View;)Lcom/xujiaji/happybubble/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lcom/xujiaji/happybubble/a;->n(Landroid/view/View;)Lcom/xujiaji/happybubble/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
