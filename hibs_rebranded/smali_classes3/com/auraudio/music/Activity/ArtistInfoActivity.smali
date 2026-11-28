.class public Lcom/auraudio/music/Activity/ArtistInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/j$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/ArtistInfoActivity$j;
    }
.end annotation


# instance fields
.field public C:Lcom/auraudio/music/widget/m;

.field public D:LY7/a;

.field public E:LS7/c;

.field public H:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final K:I

.field public final L:I

.field public final M:I

.field public O:I

.field public Q:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public T:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public X:Z

.field public Y:Z

.field public Z:Lcom/google/android/material/appbar/AppBarLayout;

.field public a:Landroid/content/Context;

.field public b:Landroid/widget/ImageView;

.field public b1:LP6/A;

.field public c:Landroid/widget/ImageView;

.field public d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public e:Landroidx/appcompat/widget/Toolbar;

.field public f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

.field public g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

.field public g1:Landroid/widget/ImageView;

.field public h:Landroid/widget/TextView;

.field public h1:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Lt5/j;

.field public k:Landroid/widget/TextView;

.field public k0:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public k1:Landroid/widget/TextView;

.field public l:Landroid/widget/ImageButton;

.field public m:Landroid/widget/ImageButton;

.field public n:Landroid/widget/ImageButton;

.field public o:Landroid/widget/ImageButton;

.field public p:Landroid/view/View;

.field public p1:Landroid/widget/TextView;

.field public q:Landroid/view/View;

.field public q1:Landroid/widget/EditText;

.field public final r:Ljava/lang/String;

.field public final s:Ljava/lang/String;

.field public t:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

.field public u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public v:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public w:Landroidx/recyclerview/widget/GridLayoutManager;

.field public x:Ljava/lang/String;

.field public x1:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public y1:Landroid/widget/FrameLayout;

.field public z:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "remove_sdcard_file"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->r:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "com.auraudio.music.delete.db.artistinfoactivity"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->s:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->v:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 18
    .line 19
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    invoke-direct {v0, p0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->w:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    iput v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->K:I

    .line 29
    .line 30
    iput v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->L:I

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    iput v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->M:I

    .line 34
    .line 35
    const/4 v0, -0x1

    .line 36
    iput v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->O:I

    .line 37
    .line 38
    new-instance v0, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->Q:Ljava/util/ArrayList;

    .line 44
    .line 45
    new-instance v0, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->T:Ljava/util/ArrayList;

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->X:Z

    .line 54
    .line 55
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->Y:Z

    .line 56
    .line 57
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->h4(Z)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->g4(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->m4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->o4(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k4(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j4(Landroid/graphics/Bitmap;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q1:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->V3(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->r4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k0:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Ljava/lang/String;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q4(Ljava/lang/String;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->g1:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Lt5/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->x1:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic T3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->h1:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic U3(Lcom/auraudio/music/Activity/ArtistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->p1:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method private V3(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 8
    .line 9
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/Activity/ArtistInfoActivity$b;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity$b;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 21
    .line 22
    check-cast v1, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 23
    .line 24
    invoke-virtual {v1, p1, v0}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->loadAvatar(Ljava/lang/String;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 28
    .line 29
    check-cast v1, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 30
    .line 31
    new-instance v2, Lcom/auraudio/music/Activity/ArtistInfoActivity$c;

    .line 32
    .line 33
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/ArtistInfoActivity$c;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->loadIntro(Ljava/lang/String;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method private X3()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->E:LS7/c;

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
    const v1, 0x7f080490

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, LT7/d;->e:LT7/d;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, LW7/e;

    .line 39
    .line 40
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Landroid/os/Handler;

    .line 48
    .line 49
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->E:LS7/c;

    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->E:LS7/c;

    .line 63
    .line 64
    return-object v0
.end method

.method private Z3()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->X3()LS7/c;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-direct {v0, p0, v1, v2}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/Activity/B;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/B;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/Activity/C;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/C;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/Activity/D;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/D;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private a4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->l:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a0487

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->m:Landroid/widget/ImageButton;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->n:Landroid/widget/ImageButton;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k0:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/Activity/ArtistInfoActivity$f;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity$f;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private c4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private d4()V
    .locals 2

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->w:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    invoke-direct {v0, p0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->w:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 23
    .line 24
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->Z3()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->O1()V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 47
    .line 48
    new-instance v1, Lcom/auraudio/music/Activity/ArtistInfoActivity$g;

    .line 49
    .line 50
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity$g;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;

    .line 57
    .line 58
    const/16 v1, 0x10

    .line 59
    .line 60
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Activity/ArtistInfoActivity$h;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;I)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method private synthetic h4(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/j;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic i4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->v4()V

    .line 2
    .line 3
    .line 4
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->C:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->y1:Landroid/widget/FrameLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->C:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->C:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->updatePlayBar(Z)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->H:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/I;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/I;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->p:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 48
    .line 49
    const v0, 0x7f0a0402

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 59
    .line 60
    const v0, 0x7f0a0404

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/widget/ImageView;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->c:Landroid/widget/ImageView;

    .line 70
    .line 71
    const v0, 0x7f0a0488

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    .line 79
    .line 80
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->e:Landroidx/appcompat/widget/Toolbar;

    .line 81
    .line 82
    const v0, 0x7f0a0122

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 92
    .line 93
    const v1, 0x7f1300fa

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const v2, 0x7f060414

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 117
    .line 118
    .line 119
    const v0, 0x7f0a0489

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Landroid/widget/TextView;

    .line 127
    .line 128
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 129
    .line 130
    const v0, 0x7f0a0487

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Landroid/widget/TextView;

    .line 138
    .line 139
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->h:Landroid/widget/TextView;

    .line 140
    .line 141
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    const v0, 0x7f0a0480

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 156
    .line 157
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 158
    .line 159
    const/4 v1, 0x0

    .line 160
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/CollapsingToolbarLayout;->setTitleEnabled(Z)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 164
    .line 165
    const/16 v2, 0x11

    .line 166
    .line 167
    invoke-virtual {v0, v2}, Lcom/google/android/material/appbar/CollapsingToolbarLayout;->setCollapsedTitleGravity(I)V

    .line 168
    .line 169
    .line 170
    const v0, 0x7f0a0957

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Landroid/widget/TextView;

    .line 178
    .line 179
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k:Landroid/widget/TextView;

    .line 180
    .line 181
    const v0, 0x7f0a03f2

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    check-cast v0, Landroid/widget/ImageButton;

    .line 189
    .line 190
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->l:Landroid/widget/ImageButton;

    .line 191
    .line 192
    const v0, 0x7f0a03e6

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    check-cast v0, Landroid/widget/ImageButton;

    .line 200
    .line 201
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->m:Landroid/widget/ImageButton;

    .line 202
    .line 203
    const v0, 0x7f0a03e5

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    check-cast v0, Landroid/widget/ImageButton;

    .line 211
    .line 212
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->n:Landroid/widget/ImageButton;

    .line 213
    .line 214
    const v0, 0x7f0a047e

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    .line 222
    .line 223
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->Z:Lcom/google/android/material/appbar/AppBarLayout;

    .line 224
    .line 225
    const v0, 0x7f0a045a

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 233
    .line 234
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k0:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 235
    .line 236
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 237
    .line 238
    if-eqz v0, :cond_0

    .line 239
    .line 240
    invoke-virtual {v0}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    const/4 v3, 0x1

    .line 245
    invoke-virtual {v0, v2, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 246
    .line 247
    .line 248
    :cond_0
    const v0, 0x7f0a03c1

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    if-eqz v0, :cond_2

    .line 256
    .line 257
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_1

    .line 262
    .line 263
    goto :goto_0

    .line 264
    :cond_1
    const/16 v1, 0x8

    .line 265
    .line 266
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 267
    .line 268
    .line 269
    new-instance v1, Lcom/auraudio/music/Activity/J;

    .line 270
    .line 271
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/J;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 275
    .line 276
    .line 277
    :cond_2
    return-void
.end method

.method private synthetic o4(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->updateCover(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z0(Landroid/graphics/Bitmap;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic p4(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/A;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/A;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private r4()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->v:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->v:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-interface {v0, v1, v2, v3}, Lt5/j;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getItemCount()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sub-int/2addr v0, v2

    .line 41
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->Z:Lcom/google/android/material/appbar/AppBarLayout;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 81
    .line 82
    .line 83
    :goto_0
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->C:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->C:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private s4(Landroid/widget/TextView;)V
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

.method private t4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    const v1, 0x7f080490

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/ArtistInfoActivity;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->n4(LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private u4()V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, LP6/A;

    .line 7
    .line 8
    const v2, 0x7f140154

    .line 9
    .line 10
    .line 11
    const/16 v3, 0x5e

    .line 12
    .line 13
    invoke-direct {v0, p0, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 17
    .line 18
    new-instance v0, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 25
    .line 26
    .line 27
    new-instance v3, Landroid/widget/EditText;

    .line 28
    .line 29
    invoke-direct {v3, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v4, 0x7f130091

    .line 33
    .line 34
    .line 35
    invoke-static {p0, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const v5, 0x7f0603e3

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 54
    .line 55
    .line 56
    const/high16 v4, 0x41700000    # 15.0f

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 70
    .line 71
    .line 72
    const/4 v6, 0x0

    .line 73
    invoke-virtual {v3, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 74
    .line 75
    .line 76
    new-instance v6, Lcom/auraudio/music/Activity/ArtistInfoActivity$d;

    .line 77
    .line 78
    invoke-direct {v6, p0, v3}, Lcom/auraudio/music/Activity/ArtistInfoActivity$d;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/widget/EditText;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 82
    .line 83
    .line 84
    iput-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q1:Landroid/widget/EditText;

    .line 85
    .line 86
    iget-object v6, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    .line 92
    .line 93
    const/4 v7, -0x2

    .line 94
    invoke-direct {v6, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 95
    .line 96
    .line 97
    const/16 v8, 0x11

    .line 98
    .line 99
    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 100
    .line 101
    invoke-virtual {v3, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 105
    .line 106
    .line 107
    new-instance v3, Landroid/widget/ImageView;

    .line 108
    .line 109
    invoke-direct {v3, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 110
    .line 111
    .line 112
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    .line 113
    .line 114
    const/high16 v9, 0x43160000    # 150.0f

    .line 115
    .line 116
    invoke-static {p0, v9}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 117
    .line 118
    .line 119
    move-result v10

    .line 120
    invoke-static {p0, v9}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    invoke-direct {v6, v10, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 125
    .line 126
    .line 127
    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 128
    .line 129
    invoke-virtual {v3, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 130
    .line 131
    .line 132
    const/high16 v6, 0x41200000    # 10.0f

    .line 133
    .line 134
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    invoke-virtual {v3, v6, v6, v6, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 139
    .line 140
    .line 141
    const-string v9, "window"

    .line 142
    .line 143
    invoke-virtual {p0, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    check-cast v9, Landroid/view/WindowManager;

    .line 148
    .line 149
    invoke-interface {v9}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    invoke-virtual {v9}, Landroid/view/Display;->getHeight()I

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    new-instance v10, Landroidx/core/widget/NestedScrollView;

    .line 158
    .line 159
    invoke-direct {v10, p0}, Landroidx/core/widget/NestedScrollView;-><init>(Landroid/content/Context;)V

    .line 160
    .line 161
    .line 162
    iput-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->g1:Landroid/widget/ImageView;

    .line 163
    .line 164
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 165
    .line 166
    .line 167
    new-instance v3, Landroid/widget/TextView;

    .line 168
    .line 169
    invoke-direct {v3, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 170
    .line 171
    .line 172
    iput-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 173
    .line 174
    invoke-virtual {v3, v6, v1, v6, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 175
    .line 176
    .line 177
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 178
    .line 179
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 180
    .line 181
    .line 182
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 183
    .line 184
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 185
    .line 186
    .line 187
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    invoke-virtual {v11, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setTextColor(I)V

    .line 198
    .line 199
    .line 200
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 201
    .line 202
    new-instance v11, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    const-string v12, "<a>"

    .line 208
    .line 209
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const v12, 0x7f1305fb

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v12, "</a>"

    .line 223
    .line 224
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 232
    .line 233
    .line 234
    move-result-object v11

    .line 235
    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 239
    .line 240
    const/16 v11, 0x8

    .line 241
    .line 242
    invoke-virtual {v3, v11}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 246
    .line 247
    new-instance v11, Lcom/auraudio/music/Activity/F;

    .line 248
    .line 249
    invoke-direct {v11, p0}, Lcom/auraudio/music/Activity/F;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v3, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 253
    .line 254
    .line 255
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 256
    .line 257
    invoke-direct {v3, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 258
    .line 259
    .line 260
    iput v8, v3, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 261
    .line 262
    iget-object v11, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 263
    .line 264
    invoke-virtual {v11, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 265
    .line 266
    .line 267
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 268
    .line 269
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 270
    .line 271
    .line 272
    new-instance v3, Landroid/widget/TextView;

    .line 273
    .line 274
    invoke-direct {v3, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 275
    .line 276
    .line 277
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 278
    .line 279
    .line 280
    move-result-object v11

    .line 281
    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setLinksClickable(Z)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v3, v1, v1, v1, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 294
    .line 295
    .line 296
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 297
    .line 298
    .line 299
    move-result-object v11

    .line 300
    invoke-virtual {v11, v3, v5}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 301
    .line 302
    .line 303
    const v11, 0x7f130364

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v11

    .line 310
    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 311
    .line 312
    .line 313
    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    .line 314
    .line 315
    invoke-direct {v11, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 316
    .line 317
    .line 318
    iput v8, v11, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 319
    .line 320
    invoke-virtual {v3, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 321
    .line 322
    .line 323
    iput-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->p1:Landroid/widget/TextView;

    .line 324
    .line 325
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 326
    .line 327
    .line 328
    new-instance v3, Landroid/widget/TextView;

    .line 329
    .line 330
    invoke-direct {v3, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 331
    .line 332
    .line 333
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 334
    .line 335
    .line 336
    move-result-object v8

    .line 337
    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setLinksClickable(Z)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v3, v6, v6, v6, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 350
    .line 351
    .line 352
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-virtual {v2, v3, v5}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 357
    .line 358
    .line 359
    iput-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->h1:Landroid/widget/TextView;

    .line 360
    .line 361
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 362
    .line 363
    .line 364
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 365
    .line 366
    const/4 v3, -0x1

    .line 367
    invoke-direct {v2, v3, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v10, v0}, Landroidx/core/widget/NestedScrollView;->addView(Landroid/view/View;)V

    .line 374
    .line 375
    .line 376
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 377
    .line 378
    div-int/lit8 v9, v9, 0x2

    .line 379
    .line 380
    invoke-direct {v0, v3, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v10, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 384
    .line 385
    .line 386
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 387
    .line 388
    invoke-virtual {v0, v10}, LP6/A;->p(Landroid/view/View;)V

    .line 389
    .line 390
    .line 391
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 392
    .line 393
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 394
    .line 395
    .line 396
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 397
    .line 398
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 399
    .line 400
    .line 401
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 402
    .line 403
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 404
    .line 405
    const v1, 0x7f130092

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 409
    .line 410
    .line 411
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 412
    .line 413
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 414
    .line 415
    new-instance v1, Lcom/auraudio/music/Activity/G;

    .line 416
    .line 417
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/G;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 421
    .line 422
    .line 423
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 424
    .line 425
    invoke-virtual {v0}, LP6/A;->show()V

    .line 426
    .line 427
    .line 428
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->y1:Landroid/widget/FrameLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->p4(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method private v4()V
    .locals 6

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const v3, 0x7f130458

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 40
    .line 41
    check-cast v3, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v3}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_0

    .line 54
    .line 55
    const v3, 0x7f13073d

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const v4, 0x7f0a0258

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Landroid/widget/ListView;

    .line 77
    .line 78
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 79
    .line 80
    iget-object v5, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    new-instance v4, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    invoke-direct {v4, p0, v2, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 92
    .line 93
    .line 94
    new-instance v1, Lcom/auraudio/music/Activity/H;

    .line 95
    .line 96
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/H;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;LP6/A;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, LP6/A;->show()V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->l4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->i4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->e4(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f4(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public G1(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->w:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 34
    .line 35
    invoke-interface {v0}, Lt5/j;->getState()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 44
    .line 45
    invoke-interface {v3}, Lt5/j;->getAlbumImageLoaderOptions()LS7/c;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;LS7/c;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public N1(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->v:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 34
    .line 35
    invoke-interface {v0}, Lt5/j;->getState()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;LS7/c;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public O1()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 6
    .line 7
    invoke-virtual {v3}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    invoke-interface {v3}, Lt5/j;->getState()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/4 v4, 0x2

    .line 22
    if-ne v3, v4, :cond_0

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v3, 0x0

    .line 29
    :goto_0
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :goto_1
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    :cond_1
    invoke-virtual {v2, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 48
    .line 49
    .line 50
    :goto_2
    return-void
.end method

.method public V(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->m:Landroid/widget/ImageButton;

    .line 4
    .line 5
    const v0, 0x7f08045b

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->n:Landroid/widget/ImageButton;

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->m:Landroid/widget/ImageButton;

    .line 29
    .line 30
    const v0, 0x7f08045a

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->n:Landroid/widget/ImageButton;

    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public final W3()Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f080490

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lcom/auraudio/music/tools/BitmapTool;->drawableToBitmap(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Y3()LY7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->D:LY7/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/ArtistInfoActivity$i;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity$i;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->D:LY7/a;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->D:LY7/a;

    .line 13
    .line 14
    return-object v0
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b4()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->t:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.delete.db.artistinfoactivity"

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
    iget-object v2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->t:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->t:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->o(Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->p:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic e4(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lt5/j;->onItemLongClick(Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final synthetic f4(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic g4(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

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
    invoke-interface/range {v0 .. v5}, Lt5/j;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->y:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->x:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 29
    .line 30
    return-void
.end method

.method public final synthetic j4(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->updateCover(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z0(Landroid/graphics/Bitmap;Z)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 13
    .line 14
    check-cast p1, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->addArtistCoverConfig(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 22
    .line 23
    const/16 p2, 0x8

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final synthetic k4(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/z;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/Activity/z;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/graphics/Bitmap;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic l4(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->x1:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "empty cover url"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->x1:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/Activity/y;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/y;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q4(Ljava/lang/String;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public m1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->W3()Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z0(Landroid/graphics/Bitmap;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic m4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b1:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic n4(LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    if-nez p4, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->u4()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q1:Landroid/widget/EditText;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->V3(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x1

    .line 24
    if-ne p4, p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 27
    .line 28
    check-cast p1, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 29
    .line 30
    iget-object p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->deleteArtistCoverConfig(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 36
    .line 37
    invoke-interface {p1}, Lt5/p;->updateUI()V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lt5/j;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    :cond_0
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
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 10
    .line 11
    invoke-interface {p1}, Lt5/j;->onClickPlayRandomButton()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 16
    .line 17
    invoke-interface {p1}, Lt5/j;->onClickPlayAllMusicButton()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/j;->onClickChangeSortButton()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/j;->onClickBatchModeButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 34
    .line 35
    invoke-interface {p1}, Lt5/j;->onClickBackButton()V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :sswitch_data_0
    .sparse-switch
        0x7f0a0122 -> :sswitch_4
        0x7f0a03e5 -> :sswitch_3
        0x7f0a03e6 -> :sswitch_2
        0x7f0a03f2 -> :sswitch_1
        0x7f0a0487 -> :sswitch_0
    .end sparse-switch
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->updatePlayBar(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->w:Landroidx/recyclerview/widget/GridLayoutManager;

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
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    const p1, 0x7f0d001f

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    iput-object p0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->a:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->initUI()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->d4()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->a4()V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->initBottomPlayBar()V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->t4()V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->a:Landroid/content/Context;

    .line 31
    .line 32
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->y:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->a:Landroid/content/Context;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const v0, 0x7f130737

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->x:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b4()V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->c4()V

    .line 72
    .line 73
    .line 74
    :cond_0
    const p1, 0x7f0a0488

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 82
    .line 83
    .line 84
    const p1, 0x7f0a0728

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    new-instance p1, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 95
    .line 96
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    invoke-interface {p1, p0, p0, v0}, Lt5/j;->getView(Lt5/j$a;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->removeBottomPlayBar()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->t:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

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
    iget-object v2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->t:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->t:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 40
    .line 41
    :cond_2
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/j;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->C:Lcom/auraudio/music/widget/m;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->O1()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/j;->onStart()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/j;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final q4(Ljava/lang/String;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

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
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget-object v0, LO2/c;->e:LO2/c;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/16 v0, 0xc8

    .line 24
    .line 25
    invoke-virtual {p1, v0, v0}, LI2/b;->x0(II)LI2/b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v0, Lcom/auraudio/music/Activity/ArtistInfoActivity$e;

    .line 30
    .line 31
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity$e;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public s(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->X3()LS7/c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->Y3()LY7/a;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v0, p1, v1, v2, v3}, LS7/e;->t(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public updateCover(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b:Landroid/widget/ImageView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->k:Landroid/widget/TextView;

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

.method public y(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 2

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 9
    .line 10
    check-cast v0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->isServerCover(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->j:Lt5/j;

    .line 21
    .line 22
    check-cast p1, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->z:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Lcom/auraudio/music/Activity/E;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/E;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->q4(Ljava/lang/String;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->m1()V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_4

    .line 111
    .line 112
    :cond_3
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 113
    .line 114
    :cond_4
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const-class v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 119
    .line 120
    invoke-virtual {p1, v0}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    sget-object v0, LO2/c;->e:LO2/c;

    .line 129
    .line 130
    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    iget-object v0, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->I:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 135
    .line 136
    invoke-virtual {p1, v0}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    const/16 v0, 0xc8

    .line 141
    .line 142
    invoke-virtual {p1, v0, v0}, LI2/b;->x0(II)LI2/b;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    new-instance v0, Lcom/auraudio/music/Activity/ArtistInfoActivity$a;

    .line 147
    .line 148
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ArtistInfoActivity$a;-><init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public z0(Landroid/graphics/Bitmap;Z)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity;->c:Landroid/widget/ImageView;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 25
    .line 26
    .line 27
    :cond_2
    return-void
.end method
