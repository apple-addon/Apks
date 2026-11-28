.class public Lcom/auraudio/music/Activity/StyleInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/o0$a;
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final H:Ljava/lang/String; = "StyleInfoActivity"


# instance fields
.field public C:Landroid/view/View;

.field public D:I

.field public E:Landroid/widget/FrameLayout;

.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/ImageView;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/ImageView;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

.field public l:Lt5/o0;

.field public m:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public n:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public o:Landroidx/recyclerview/widget/GridLayoutManager;

.field public p:Landroid/view/View;

.field public q:Landroid/view/View;

.field public r:Ljava/lang/String;

.field public s:Ljava/lang/String;

.field public t:Ljava/lang/String;

.field public u:Lcom/auraudio/music/widget/m;

.field public v:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public final w:Ljava/lang/String;

.field public final x:Ljava/lang/String;

.field public y:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

.field public z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;


# direct methods
.method public constructor <init>()V
    .locals 2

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->n:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 10
    .line 11
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {v0, p0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->o:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 18
    .line 19
    const-string v0, "remove_sdcard_file"

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->w:Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "com.auraudio.music.delete.db.styleinfoactivity"

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->x:Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method private B3()V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 8
    .line 9
    const/4 v1, 0x5

    .line 10
    invoke-direct {v0, p0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->o:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->n:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, p0, v1, v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 36
    .line 37
    new-instance v1, Lcom/auraudio/music/Activity/W3;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/W3;-><init>(Lcom/auraudio/music/Activity/StyleInfoActivity;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 46
    .line 47
    new-instance v1, Lcom/auraudio/music/Activity/X3;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/X3;-><init>(Lcom/auraudio/music/Activity/StyleInfoActivity;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 56
    .line 57
    new-instance v1, Lcom/auraudio/music/Activity/Y3;

    .line 58
    .line 59
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Y3;-><init>(Lcom/auraudio/music/Activity/StyleInfoActivity;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/4 v1, 0x0

    .line 72
    const/4 v2, 0x1

    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 94
    .line 95
    .line 96
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 97
    .line 98
    new-instance v1, Lcom/auraudio/music/Activity/StyleInfoActivity$b;

    .line 99
    .line 100
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/StyleInfoActivity$b;-><init>(Lcom/auraudio/music/Activity/StyleInfoActivity;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method private synthetic D3(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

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
    invoke-interface/range {v0 .. v5}, Lt5/o0;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic E3(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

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
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic F3(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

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

.method private G3()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->n:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->n:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-interface {v0, v1, v2, v3}, Lt5/o0;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->getItemCount()I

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->u:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->E:Landroid/widget/FrameLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->u:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->u:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/Activity/StyleInfoActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initFoucsMove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->i:Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->d:Landroid/widget/ImageView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->d:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->f:Landroid/widget/ImageView;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->g:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->c:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    const v0, 0x7f0a0a23

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/Activity/StyleInfoActivity$a;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/StyleInfoActivity$a;-><init>(Lcom/auraudio/music/Activity/StyleInfoActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->v:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/V3;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/V3;-><init>(Lcom/auraudio/music/Activity/StyleInfoActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->p:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->q:Landroid/view/View;

    .line 37
    .line 38
    const v0, 0x7f0a0a20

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->c:Landroid/widget/ImageView;

    .line 48
    .line 49
    const v0, 0x7f0a0a23

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/TextView;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->j:Landroid/widget/TextView;

    .line 59
    .line 60
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    const v0, 0x7f0a0a21

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroid/widget/TextView;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->h:Landroid/widget/TextView;

    .line 77
    .line 78
    const v0, 0x7f0a06f2

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 88
    .line 89
    const v0, 0x7f0a03e9

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroid/widget/ImageView;

    .line 97
    .line 98
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->d:Landroid/widget/ImageView;

    .line 99
    .line 100
    const/4 v1, 0x1

    .line 101
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->d:Landroid/widget/ImageView;

    .line 105
    .line 106
    const v1, 0x7f1300fa

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    const v0, 0x7f0a040b

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Landroid/widget/ImageView;

    .line 124
    .line 125
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 126
    .line 127
    const v0, 0x7f0a094a

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Landroid/widget/TextView;

    .line 135
    .line 136
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->i:Landroid/widget/TextView;

    .line 137
    .line 138
    const v0, 0x7f0a0a1f

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Landroid/widget/ImageView;

    .line 146
    .line 147
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->f:Landroid/widget/ImageView;

    .line 148
    .line 149
    const v0, 0x7f0a0a1e

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Landroid/widget/ImageView;

    .line 157
    .line 158
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->g:Landroid/widget/ImageView;

    .line 159
    .line 160
    const v0, 0x7f0a045a

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 168
    .line 169
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 170
    .line 171
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->c:Landroid/widget/ImageView;

    .line 176
    .line 177
    const/4 v2, 0x0

    .line 178
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 179
    .line 180
    .line 181
    const v0, 0x7f0a0a1d

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->C:Landroid/view/View;

    .line 189
    .line 190
    if-eqz v0, :cond_0

    .line 191
    .line 192
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    iput v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->D:I

    .line 197
    .line 198
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->initListener()V

    .line 199
    .line 200
    .line 201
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
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->u:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->u:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/StyleInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/StyleInfoActivity;->D3(Landroid/view/View;I)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->E:Landroid/widget/FrameLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/Activity/StyleInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/StyleInfoActivity;->E3(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/StyleInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/StyleInfoActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/StyleInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/StyleInfoActivity;->F3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/StyleInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->G3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/StyleInfoActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A3()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->y:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.delete.db.styleinfoactivity"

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
    iget-object v2, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->y:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->y:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->s(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final C3(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f130279

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_d

    .line 25
    .line 26
    const-string v0, "rock"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto/16 :goto_6

    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const v1, 0x7f130277

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_c

    .line 54
    .line 55
    const-string v0, "pop"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const v1, 0x7f130271

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_b

    .line 83
    .line 84
    const-string v0, "blues"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    goto/16 :goto_4

    .line 93
    .line 94
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 95
    .line 96
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const v1, 0x7f130272

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_a

    .line 112
    .line 113
    const-string v0, "classical"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_3

    .line 120
    .line 121
    goto/16 :goto_3

    .line 122
    .line 123
    :cond_3
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const-string v1, "hiphop"

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_9

    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v1, "hip-hop"

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_4

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_4
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 153
    .line 154
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    const v2, 0x7f130275

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-nez v0, :cond_8

    .line 170
    .line 171
    const-string v0, "jazz"

    .line 172
    .line 173
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_5

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->r:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-nez v0, :cond_7

    .line 187
    .line 188
    const-string v0, "unknow"

    .line 189
    .line 190
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-nez v0, :cond_7

    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->s:Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_6

    .line 203
    .line 204
    goto :goto_0

    .line 205
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 206
    .line 207
    const v0, 0x7f08031b

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 211
    .line 212
    .line 213
    goto :goto_7

    .line 214
    :cond_7
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 215
    .line 216
    const v0, 0x7f08031e

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 220
    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_8
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 224
    .line 225
    const v0, 0x7f08031a

    .line 226
    .line 227
    .line 228
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 229
    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_9
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 233
    .line 234
    const v0, 0x7f080319

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 238
    .line 239
    .line 240
    goto :goto_7

    .line 241
    :cond_a
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 242
    .line 243
    const v0, 0x7f080318

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 247
    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_b
    :goto_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 251
    .line 252
    const v0, 0x7f080317

    .line 253
    .line 254
    .line 255
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 256
    .line 257
    .line 258
    goto :goto_7

    .line 259
    :cond_c
    :goto_5
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 260
    .line 261
    const v0, 0x7f08031c

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 265
    .line 266
    .line 267
    goto :goto_7

    .line 268
    :cond_d
    :goto_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 269
    .line 270
    const v0, 0x7f08031d

    .line 271
    .line 272
    .line 273
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 274
    .line 275
    .line 276
    :goto_7
    return-void
.end method

.method public H3(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->u:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public M0(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->m:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->n:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->m:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 41
    .line 42
    invoke-interface {v0}, Lt5/o0;->getState()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->m:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    iget-object v3, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->t:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public V(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->f:Landroid/widget/ImageView;

    .line 8
    .line 9
    const v1, 0x7f0804c2

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->g:Landroid/widget/ImageView;

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->f:Landroid/widget/ImageView;

    .line 37
    .line 38
    const v1, 0x7f0804c1

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->g:Landroid/widget/ImageView;

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_0
    return-void
.end method

.method public Y0(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->m:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->o:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->m:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 41
    .line 42
    invoke-interface {v0}, Lt5/o0;->getState()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->m:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 49
    .line 50
    invoke-interface {v2}, Lt5/o0;->getAlbumImageLoaderOptions()LS7/c;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v3, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->t:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->j:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->p:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->q:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->s:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->i:Landroid/widget/TextView;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->r:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->i:Landroid/widget/TextView;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->e:Landroid/widget/ImageView;

    .line 25
    .line 26
    const/16 v1, 0x8

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->t:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->updataStyleName(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->C:Landroid/view/View;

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
    iget v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->D:I

    .line 2
    .line 3
    return v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lt5/o0;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    :cond_0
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
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/o0;->onClickPlayAllMusicButton()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 26
    .line 27
    invoke-interface {p1}, Lt5/o0;->onClickChangeShowButton()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 32
    .line 33
    invoke-interface {p1}, Lt5/o0;->onClickBatchModeButton()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 38
    .line 39
    invoke-interface {p1}, Lt5/o0;->onClickPlayRandomButton()V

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
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->updatePlayBar(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->o:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 16
    .line 17
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    if-ne p1, v1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 p1, 0x5

    .line 24
    :goto_1
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/GridLayoutManager;->b0(I)V

    .line 25
    .line 26
    .line 27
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
    iput-object p0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->initUI()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->B3()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->initBottomPlayBar()V

    .line 19
    .line 20
    .line 21
    new-instance p1, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;

    .line 22
    .line 23
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 27
    .line 28
    invoke-interface {p1, p0, p0}, Lt5/o0;->getView(Lt5/o0$a;Landroid/app/Activity;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 32
    .line 33
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 34
    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->s:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->a:Landroid/content/Context;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const v0, 0x7f130737

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->r:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->A3()V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_0

    .line 71
    .line 72
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->initFoucsMove()V

    .line 73
    .line 74
    .line 75
    :cond_0
    const p1, 0x7f0a01ec

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StyleInfoActivity;->removeBottomPlayBar()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->y:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v2, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->y:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->y:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 40
    .line 41
    :cond_2
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/o0;->onStart()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->l:Lt5/o0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/o0;->onStop()V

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
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->k:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StyleInfoActivity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f1306e6

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v2, 0x1

    .line 19
    new-array v2, v2, [Ljava/lang/Object;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    aput-object p1, v2, v3

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
