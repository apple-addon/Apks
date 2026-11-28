.class public Lcom/auraudio/music/ui/fragment/e0;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/h$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/e0$i;,
        Lcom/auraudio/music/ui/fragment/e0$l;,
        Lcom/auraudio/music/ui/fragment/e0$j;,
        Lcom/auraudio/music/ui/fragment/e0$k;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final h1:I = 0x1

.field public static final k1:I


# instance fields
.field public C:Lt5/h;

.field public D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

.field public E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

.field public I:Lcom/auraudio/music/ui/adapters3/b;

.field public K:Landroid/view/View;

.field public L:Lcom/auraudio/music/ui/fragment/e0$k;

.field public M:Landroid/view/View;

.field public O:I

.field public Q:Landroid/graphics/drawable/BitmapDrawable;

.field public T:Landroid/view/View;

.field public X:I

.field public Y:Landroid/widget/TextView;

.field public Z:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public b1:LS7/c;

.field public c:Landroid/widget/ProgressBar;

.field public d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

.field public e:Landroid/view/View;

.field public f:Landroid/app/Activity;

.field public final g:I

.field public g1:Landroid/os/Handler;

.field public h:Lcom/auraudio/music/sortlistview/SideBar;

.field public i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public j:I

.field public k:I

.field public k0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/ImageView;

.field public p:Landroid/widget/ImageView;

.field public q:Landroid/widget/TextView;

.field public final r:Ljava/lang/String;

.field public final s:Ljava/lang/String;

.field public final t:Ljava/lang/String;

.field public final u:Ljava/lang/String;

.field public final v:Ljava/lang/String;

.field public w:Landroid/view/View;

.field public x:I

.field public y:Lcom/auraudio/music/ui/fragment/e0$l;

.field public z:Lcom/auraudio/music/ui/fragment/e0$j;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x3ec

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/fragment/e0;->g:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/ui/fragment/e0;->j:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/fragment/e0;->k:I

    .line 12
    .line 13
    const-string v1, "com.auraudio.music.remove.sdcard.data"

    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->r:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "remove_sdcard_file"

    .line 18
    .line 19
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->s:Ljava/lang/String;

    .line 20
    .line 21
    const-string v1, "com.auraudio.music.delete.db"

    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->t:Ljava/lang/String;

    .line 24
    .line 25
    const-string v1, "com.auraudio.music.update.sdcard.data"

    .line 26
    .line 27
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->u:Ljava/lang/String;

    .line 28
    .line 29
    const-string v1, "updata_sdcard_file"

    .line 30
    .line 31
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->v:Ljava/lang/String;

    .line 32
    .line 33
    iput v0, p0, Lcom/auraudio/music/ui/fragment/e0;->x:I

    .line 34
    .line 35
    const/4 v0, -0x1

    .line 36
    iput v0, p0, Lcom/auraudio/music/ui/fragment/e0;->O:I

    .line 37
    .line 38
    new-instance v0, Lcom/auraudio/music/ui/fragment/e0$i;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/fragment/e0$i;-><init>(Lcom/auraudio/music/ui/fragment/e0;Lcom/auraudio/music/ui/fragment/e0$a;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->g1:Landroid/os/Handler;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->Z1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/e0;)Lt5/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->X1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/e0;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e0;->g1:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/e0;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/e0;->e:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method private H1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->L:Lcom/auraudio/music/ui/fragment/e0$k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/e0$k;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/fragment/e0$k;-><init>(Lcom/auraudio/music/ui/fragment/e0;Lcom/auraudio/music/ui/fragment/e0$a;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->L:Lcom/auraudio/music/ui/fragment/e0$k;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private N1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->o:Landroid/widget/ImageView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/e0$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e0$b;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->Y:Landroid/widget/TextView;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/e0$c;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e0$c;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->p:Landroid/widget/ImageView;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/ui/fragment/e0$d;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e0$d;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/ui/fragment/e0$e;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e0$e;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private P1(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a009f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setFastScrollEnabled(Z)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/ui/adapters3/b;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Lcom/auraudio/music/ui/adapters3/b;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters3/b;->setmMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->H1()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->L:Lcom/auraudio/music/ui/fragment/e0$k;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->L:Lcom/auraudio/music/ui/fragment/e0$k;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private S1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/ui/fragment/d0;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/d0;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->H1()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 24
    .line 25
    new-instance v1, Lcom/auraudio/music/ui/fragment/e0$g;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e0$g;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 34
    .line 35
    new-instance v1, Lcom/auraudio/music/ui/fragment/e0$h;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e0$h;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->k0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 44
    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    new-instance v0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 48
    .line 49
    invoke-direct {v0}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->k0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 53
    .line 54
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->k0:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->limit(Landroid/widget/AbsListView;Landroid/content/Context;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->getRecyclerScrollListener()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void
.end method

.method public static synthetic V1(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 2

    .line 1
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "tag-n debug 3-28 fragment bitmap == null"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p0}, LX7/a;->e(Landroid/graphics/Bitmap;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private X1()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->Z:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->Z:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-interface {v0, v1, v2, v3}, Lt5/h;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 59
    .line 60
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    if-ne v5, v1, :cond_3

    .line 65
    .line 66
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 67
    .line 68
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 78
    .line 79
    invoke-static {v3}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_6

    .line 84
    .line 85
    if-ne v2, v1, :cond_4

    .line 86
    .line 87
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 88
    .line 89
    invoke-virtual {v1, v0, v0}, Landroid/widget/AbsListView;->smoothScrollToPosition(II)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    if-ne v5, v1, :cond_5

    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setSelection(I)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 102
    .line 103
    invoke-virtual {v1, v0, v0}, Landroid/widget/AbsListView;->smoothScrollToPosition(II)V

    .line 104
    .line 105
    .line 106
    :cond_6
    :goto_1
    return-void
.end method

.method private Z1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->q:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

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

.method public static synthetic y1(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/e0;->V1(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/e0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/e0;->W1(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public A()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->Z1()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public D()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->e:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/e0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public G1(Landroid/content/Context;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->Z1()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public H0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public M1()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->b1:LS7/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LS7/c$b;

    .line 6
    .line 7
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LT7/d;->e:LT7/d;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/auraudio/music/ui/fragment/c0;

    .line 28
    .line 29
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/c0;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->b1:LS7/c;

    .line 41
    .line 42
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->b1:LS7/c;

    .line 43
    .line 44
    return-object v0
.end method

.method public O1()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.delete.db"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public Q1()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/e0$j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/e0$j;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->z:Lcom/auraudio/music/ui/fragment/e0$j;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.update.sdcard.data"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->z:Lcom/auraudio/music/ui/fragment/e0$j;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 30
    .line 31
    const-string v1, "tag -n Registered  insertionSdCardBroadcastReceiver  Success"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public T1()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/e0$l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/e0$l;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->y:Lcom/auraudio/music/ui/fragment/e0$l;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.remove.sdcard.data"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->y:Lcom/auraudio/music/ui/fragment/e0$l;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 30
    .line 31
    const-string v1, "tag -n Registered  removeSdCardFileBroadcastReceiver  Success"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public U1(Landroid/view/View;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a0564

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 14
    .line 15
    const v0, 0x7f0a001b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/ProgressBar;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->c:Landroid/widget/ProgressBar;

    .line 25
    .line 26
    const v0, 0x7f0a07bb

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 36
    .line 37
    const v0, 0x7f0a0254

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 64
    .line 65
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->Z:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 71
    .line 72
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 73
    .line 74
    .line 75
    const v0, 0x7f0a048d

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->M:Landroid/view/View;

    .line 83
    .line 84
    const/4 v2, 0x0

    .line 85
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    const v1, 0x7f0a01f8

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->w:Landroid/view/View;

    .line 96
    .line 97
    const v1, 0x7f0a0a20

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Landroid/widget/ImageView;

    .line 105
    .line 106
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->o:Landroid/widget/ImageView;

    .line 107
    .line 108
    const v1, 0x7f0a0a1e

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Landroid/widget/ImageView;

    .line 116
    .line 117
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->p:Landroid/widget/ImageView;

    .line 118
    .line 119
    const v1, 0x7f0a0a21

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, Landroid/widget/TextView;

    .line 127
    .line 128
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->q:Landroid/widget/TextView;

    .line 129
    .line 130
    const v1, 0x7f0a045a

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 138
    .line 139
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 140
    .line 141
    const v1, 0x7f0a00a0

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->K:Landroid/view/View;

    .line 149
    .line 150
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/e0;->o:Landroid/widget/ImageView;

    .line 155
    .line 156
    const v4, 0x7f0804ca

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1, v3, v4}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 160
    .line 161
    .line 162
    const v1, 0x7f0a0a23

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    check-cast v1, Landroid/widget/TextView;

    .line 170
    .line 171
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->Y:Landroid/widget/TextView;

    .line 172
    .line 173
    invoke-static {}, LR4/i;->j()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 178
    .line 179
    .line 180
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 181
    .line 182
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-eqz v1, :cond_1

    .line 187
    .line 188
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/e0;->P1(Landroid/view/View;)V

    .line 189
    .line 190
    .line 191
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->S1()V

    .line 192
    .line 193
    .line 194
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->N1()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->T:Landroid/view/View;

    .line 202
    .line 203
    if-eqz p1, :cond_2

    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    iput p1, p0, Lcom/auraudio/music/ui/fragment/e0;->X:I

    .line 210
    .line 211
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 212
    .line 213
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    if-eqz p1, :cond_3

    .line 218
    .line 219
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 220
    .line 221
    const/4 v0, 0x1

    .line 222
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 223
    .line 224
    .line 225
    goto :goto_0

    .line 226
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 227
    .line 228
    invoke-virtual {p1, v2}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 229
    .line 230
    .line 231
    :goto_0
    return-void
.end method

.method public final synthetic W1(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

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

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->removePlayStateListener()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->Y:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b2(Landroid/widget/AbsListView;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/auraudio/music/ui/fragment/e0;->j:I

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v1, p0, Lcom/auraudio/music/ui/fragment/e0;->j:I

    .line 17
    .line 18
    sub-int/2addr v0, v1

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    iput v2, p0, Lcom/auraudio/music/ui/fragment/e0;->k:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iput v1, p0, Lcom/auraudio/music/ui/fragment/e0;->k:I

    .line 38
    .line 39
    :goto_0
    add-int/lit8 v2, v0, 0x1

    .line 40
    .line 41
    if-ge v1, v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const v3, 0x7f0a04b4

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Landroid/widget/ImageView;

    .line 55
    .line 56
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/e0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 57
    .line 58
    iget v4, p0, Lcom/auraudio/music/ui/fragment/e0;->j:I

    .line 59
    .line 60
    add-int/2addr v4, v1

    .line 61
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 66
    .line 67
    if-nez v3, :cond_2

    .line 68
    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v3, "audioInfo is null ,position is # "

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v3, " # for show cover"

    .line 83
    .line 84
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v3, "AllSongPlaylistFragment"

    .line 92
    .line 93
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 98
    .line 99
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    new-instance v5, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    const-string v6, "audio-meta-file://"

    .line 115
    .line 116
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/e0;->M1()LS7/c;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v4, v3, v2, v5}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 131
    .line 132
    .line 133
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_3
    return-void
.end method

.method public c2(Landroid/graphics/Bitmap;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->K:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->M:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/e0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 56
    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/e0;->M:Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_0
    return-void
.end method

.method public e1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->T:Landroid/view/View;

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
    iget v0, p0, Lcom/auraudio/music/ui/fragment/e0;->X:I

    .line 2
    .line 3
    return v0
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o0()Lcom/auraudio/music/sortlistview/SideBar;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 2
    .line 3
    return-object v0
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/e0;->O:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/e0;->O:I

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->dismisSongInfoDialog()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/e0;->a2()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p3}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    const p3, 0x7f0d013f

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->a:Landroid/view/View;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const p3, 0x7f0d013a

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->a:Landroid/view/View;

    .line 28
    .line 29
    :goto_0
    new-instance p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 30
    .line 31
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->a:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/e0;->U1(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-interface {p1, p0, p2}, Lt5/h;->getView(Lt5/h$a;Landroid/app/Activity;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/e0;->T1()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/e0;->Q1()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/e0;->O1()V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->a:Landroid/view/View;

    .line 60
    .line 61
    return-object p1
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->y:Lcom/auraudio/music/ui/fragment/e0$l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->y:Lcom/auraudio/music/ui/fragment/e0$l;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->y:Lcom/auraudio/music/ui/fragment/e0$l;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->z:Lcom/auraudio/music/ui/fragment/e0$j;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->z:Lcom/auraudio/music/ui/fragment/e0$j;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->z:Lcom/auraudio/music/ui/fragment/e0$j;

    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 57
    .line 58
    :cond_2
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/h;->removeScanFileListener()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/p;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/e0;->a2()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/ui/fragment/e0$a;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e0$a;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/e0;->onHiddenChanged(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->addPlayStateListener()V

    .line 47
    .line 48
    .line 49
    :cond_2
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->Y:Landroid/widget/TextView;

    .line 53
    .line 54
    invoke-static {}, LR4/i;->j()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/h;->onStart()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public r(Landroid/widget/CheckBox;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public s()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/e0;->w:Landroid/view/View;

    .line 10
    .line 11
    new-instance v3, Lcom/auraudio/music/ui/fragment/e0$f;

    .line 12
    .line 13
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/e0$f;-><init>(Lcom/auraudio/music/ui/fragment/e0;)V

    .line 14
    .line 15
    .line 16
    sget-object v4, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->Z1()V

    .line 27
    .line 28
    .line 29
    const/16 v0, 0x8

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/e0;->i(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/e0;->H0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/fragment/e0;->x(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/b;->setmMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/e0;->Z1()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public v()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e0;->o:Landroid/widget/ImageView;

    .line 6
    .line 7
    const v2, 0x7f0804ca

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public w()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->f:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/b;->setmMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
