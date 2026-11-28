.class public Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/j$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;
    }
.end annotation


# instance fields
.field public C:LY7/a;

.field public D:LS7/c;

.field public E:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final I:I

.field public final K:I

.field public final L:I

.field public M:I

.field public O:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public Q:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public T:Z

.field public X:Z

.field public Y:Lcom/google/android/material/appbar/AppBarLayout;

.field public Z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public a:Landroid/content/Context;

.field public b:Landroid/widget/ImageView;

.field public b1:LP6/A;

.field public c:Landroid/widget/ImageView;

.field public d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public e:Landroidx/appcompat/widget/Toolbar;

.field public f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

.field public g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

.field public g1:Landroid/widget/ImageView;

.field public h:Landroid/widget/TextView;

.field public h1:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Lt5/j;

.field public k:Landroid/widget/TextView;

.field public k0:Landroid/widget/FrameLayout;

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

.field public t:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public u:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public v:Landroidx/recyclerview/widget/GridLayoutManager;

.field public w:Ljava/lang/String;

.field public x:Ljava/lang/String;

.field public x1:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:Lcom/auraudio/music/widget/m;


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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->r:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "com.auraudio.music.delete.db.artistinfoactivity"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->s:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->u:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->v:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    iput v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->I:I

    .line 29
    .line 30
    iput v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K:I

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    iput v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->L:I

    .line 34
    .line 35
    const/4 v0, -0x1

    .line 36
    iput v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->M:I

    .line 37
    .line 38
    new-instance v0, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->O:Ljava/util/ArrayList;

    .line 44
    .line 45
    new-instance v0, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Q:Ljava/util/ArrayList;

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->T:Z

    .line 54
    .line 55
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->X:Z

    .line 56
    .line 57
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->m4(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->e4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->l4(LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f4(Z)V

    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k4(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->n4(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->c:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->h1:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->p1:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->q1:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->V3(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->p4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o4(Ljava/lang/String;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->g1:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic T3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Lt5/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic U3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->x1:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method private W3()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->D:LS7/c;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->D:LS7/c;

    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->D:LS7/c;

    .line 63
    .line 64
    return-object v0
.end method

.method private b4()V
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->v:Landroidx/recyclerview/widget/GridLayoutManager;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->v:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 23
    .line 24
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Y3()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->O1()V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 47
    .line 48
    new-instance v1, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$c;

    .line 49
    .line 50
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$c;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private synthetic g4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->t4()V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k0:Landroid/widget/FrameLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->E:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/l;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/l;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->p:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->q:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b:Landroid/widget/ImageView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->c:Landroid/widget/ImageView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->e:Landroidx/appcompat/widget/Toolbar;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const v2, 0x7f060414

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 108
    .line 109
    const v1, 0x7f1300fa

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->i:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->h:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 158
    .line 159
    const/4 v1, 0x0

    .line 160
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/CollapsingToolbarLayout;->setTitleEnabled(Z)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->g:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->l:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->m:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->n:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Y:Lcom/google/android/material/appbar/AppBarLayout;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 235
    .line 236
    const v0, 0x7f0a03c1

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    if-eqz v0, :cond_1

    .line 244
    .line 245
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    if-eqz v2, :cond_0

    .line 250
    .line 251
    goto :goto_0

    .line 252
    :cond_0
    const/16 v1, 0x8

    .line 253
    .line 254
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 255
    .line 256
    .line 257
    new-instance v1, Lcom/auraudio/music/Activity/b;

    .line 258
    .line 259
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/b;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 263
    .line 264
    .line 265
    :cond_1
    return-void
.end method

.method private synthetic m4(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->updateCover(Landroid/graphics/Bitmap;)V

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
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z0(Landroid/graphics/Bitmap;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private p4()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->u:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->u:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->getItemCount()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sub-int/2addr v0, v2

    .line 41
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Y:Lcom/google/android/material/appbar/AppBarLayout;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 65
    .line 66
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    if-ne v5, v1, :cond_3

    .line 71
    .line 72
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->g4(Landroid/view/View;)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k0:Landroid/widget/FrameLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->i4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d4(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->c4(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->h4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j4(Landroid/graphics/Bitmap;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public G1(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->t:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->v:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->t:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 34
    .line 35
    invoke-interface {v0}, Lt5/j;->getState()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->t:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 44
    .line 45
    invoke-interface {v3}, Lt5/j;->getAlbumImageLoaderOptions()LS7/c;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;LS7/c;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public N1(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->t:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->u:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->t:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 34
    .line 35
    invoke-interface {v0}, Lt5/j;->getState()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->t:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;LS7/c;)V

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
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 6
    .line 7
    invoke-virtual {v3}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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
    iget-object v2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->getSections()[Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->m:Landroid/widget/ImageButton;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->n:Landroid/widget/ImageButton;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->m:Landroid/widget/ImageButton;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->n:Landroid/widget/ImageButton;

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

.method public final V3(Ljava/lang/String;)V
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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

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
    new-instance v0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 21
    .line 22
    check-cast v1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 23
    .line 24
    invoke-virtual {v1, p1, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->loadAvatar(Ljava/lang/String;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 28
    .line 29
    check-cast v1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 30
    .line 31
    new-instance v2, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;

    .line 32
    .line 33
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->loadIntro(Ljava/lang/String;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public X3()LY7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->C:LY7/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$d;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->C:LY7/a;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->C:LY7/a;

    .line 13
    .line 14
    return-object v0
.end method

.method public final Y3()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->W3()LS7/c;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-direct {v0, p0, v1, v2}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->d:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/Activity/e;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/e;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/Activity/f;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/f;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/Activity/g;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/g;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final Z3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->l:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->h:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->m:Landroid/widget/ImageButton;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->n:Landroid/widget/ImageButton;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Z:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 27
    .line 28
    new-instance v1, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$b;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$b;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final a4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic c4(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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

.method public final synthetic d4(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->p:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic e4(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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

.method public final synthetic f4(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/j;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->q:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->x:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->w:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->i:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method

.method public final synthetic h4(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->x1:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->x1:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/Activity/a;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/a;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o4(Ljava/lang/String;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final synthetic i4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic j4(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->updateCover(Landroid/graphics/Bitmap;)V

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
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z0(Landroid/graphics/Bitmap;Z)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 13
    .line 14
    check-cast p1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->addArtistCoverConfig(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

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
    new-instance v0, Lcom/auraudio/music/Activity/j;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/Activity/j;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/graphics/Bitmap;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic l4(LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    if-nez p4, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->s4()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->q1:Landroid/widget/EditText;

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->V3(Ljava/lang/String;)V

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 27
    .line 28
    check-cast p1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 29
    .line 30
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->deleteArtistCoverConfig(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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

.method public m1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic n4(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/k;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/k;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final o4(Ljava/lang/String;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V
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
    new-instance v0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$h;

    .line 30
    .line 31
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$h;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 10
    .line 11
    invoke-interface {p1}, Lt5/j;->onClickPlayRandomButton()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 16
    .line 17
    invoke-interface {p1}, Lt5/j;->onClickPlayAllMusicButton()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/j;->onClickChangeSortButton()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/j;->onClickBatchModeButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->updatePlayBar(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->v:Landroidx/recyclerview/widget/GridLayoutManager;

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
    iput-object p0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->a:Landroid/content/Context;

    .line 14
    .line 15
    new-instance p1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 16
    .line 17
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-interface {p1, p0, p0, v0}, Lt5/j;->getView(Lt5/j$a;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->initUI()V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b4()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Z3()V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->initBottomPlayBar()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->r4()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->a:Landroid/content/Context;

    .line 42
    .line 43
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumArtistDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 44
    .line 45
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->x:Ljava/lang/String;

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->a:Landroid/content/Context;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const v0, 0x7f130737

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->w:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_0

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->a4()V

    .line 80
    .line 81
    .line 82
    :cond_0
    const p1, 0x7f0a0488

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 90
    .line 91
    .line 92
    const p1, 0x7f0a0728

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->removeBottomPlayBar()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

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
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z:Lcom/auraudio/music/widget/m;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->O1()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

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

.method public final q4(Landroid/widget/TextView;)V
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

.method public final r4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b:Landroid/widget/ImageView;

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

.method public s(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->W3()LS7/c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->X3()LY7/a;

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

.method public final s4()V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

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
    new-instance v6, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;

    .line 77
    .line 78
    invoke-direct {v6, p0, v3}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/widget/EditText;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 82
    .line 83
    .line 84
    iput-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->q1:Landroid/widget/EditText;

    .line 85
    .line 86
    iget-object v6, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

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
    iput-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->g1:Landroid/widget/ImageView;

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
    iput-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 173
    .line 174
    invoke-virtual {v3, v6, v1, v6, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 175
    .line 176
    .line 177
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 178
    .line 179
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 180
    .line 181
    .line 182
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 183
    .line 184
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 185
    .line 186
    .line 187
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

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
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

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
    const v12, 0x7f1305fa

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
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 239
    .line 240
    const/16 v11, 0x8

    .line 241
    .line 242
    invoke-virtual {v3, v11}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 246
    .line 247
    new-instance v11, Lcom/auraudio/music/Activity/h;

    .line 248
    .line 249
    invoke-direct {v11, p0}, Lcom/auraudio/music/Activity/h;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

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
    iget-object v11, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

    .line 263
    .line 264
    invoke-virtual {v11, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 265
    .line 266
    .line 267
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k1:Landroid/widget/TextView;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 297
    .line 298
    .line 299
    move-result-object v11

    .line 300
    invoke-virtual {v11, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 305
    .line 306
    .line 307
    const v5, 0x7f130364

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    .line 318
    .line 319
    invoke-direct {v5, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 320
    .line 321
    .line 322
    iput v8, v5, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 323
    .line 324
    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 325
    .line 326
    .line 327
    iput-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->p1:Landroid/widget/TextView;

    .line 328
    .line 329
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 330
    .line 331
    .line 332
    new-instance v3, Landroid/widget/TextView;

    .line 333
    .line 334
    invoke-direct {v3, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 335
    .line 336
    .line 337
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 338
    .line 339
    .line 340
    move-result-object v5

    .line 341
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setLinksClickable(Z)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v3, v6, v6, v6, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    const v4, 0x7f0603d6

    .line 361
    .line 362
    .line 363
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 368
    .line 369
    .line 370
    iput-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->h1:Landroid/widget/TextView;

    .line 371
    .line 372
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 373
    .line 374
    .line 375
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 376
    .line 377
    const/4 v3, -0x1

    .line 378
    invoke-direct {v2, v3, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v10, v0}, Landroidx/core/widget/NestedScrollView;->addView(Landroid/view/View;)V

    .line 385
    .line 386
    .line 387
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 388
    .line 389
    div-int/lit8 v9, v9, 0x2

    .line 390
    .line 391
    invoke-direct {v0, v3, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v10, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 395
    .line 396
    .line 397
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 398
    .line 399
    invoke-virtual {v0, v10}, LP6/A;->p(Landroid/view/View;)V

    .line 400
    .line 401
    .line 402
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 403
    .line 404
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 405
    .line 406
    .line 407
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 408
    .line 409
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 410
    .line 411
    .line 412
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 413
    .line 414
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 415
    .line 416
    const v1, 0x7f130092

    .line 417
    .line 418
    .line 419
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 420
    .line 421
    .line 422
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 423
    .line 424
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 425
    .line 426
    new-instance v1, Lcom/auraudio/music/Activity/i;

    .line 427
    .line 428
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/i;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 432
    .line 433
    .line 434
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b1:LP6/A;

    .line 435
    .line 436
    invoke-virtual {v0}, LP6/A;->show()V

    .line 437
    .line 438
    .line 439
    return-void
.end method

.method public final t4()V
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
    iget-object v3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 40
    .line 41
    check-cast v3, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 42
    .line 43
    iget-object v4, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v5, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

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
    new-instance v1, Lcom/auraudio/music/Activity/d;

    .line 95
    .line 96
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/d;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;LP6/A;)V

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

.method public updateCover(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b:Landroid/widget/ImageView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->f:Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->k:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 9
    .line 10
    check-cast v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->isServerCover(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->j:Lt5/j;

    .line 21
    .line 22
    check-cast p1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Lcom/auraudio/music/Activity/c;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/c;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o4(Ljava/lang/String;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->m1()V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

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
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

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
    new-instance v0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;

    .line 147
    .line 148
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->b:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->c:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
