.class public Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;
.super Lcom/apple/android/music/player/fragment/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;,
        Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;,
        Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;
    }
.end annotation


# static fields
.field public static final o1:Ljava/lang/String;

.field public static final p1:Landroid/view/animation/PathInterpolator;


# instance fields
.field public A0:[I

.field public B0:[F

.field public final C0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

.field public final D0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

.field public final E0:Landroidx/databinding/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/databinding/j<",
            "Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;",
            ">;"
        }
    .end annotation
.end field

.field public final F0:Landroidx/databinding/i;

.field public G0:I

.field public H0:I

.field public I0:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public J0:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public K0:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public L0:Landroid/util/SparseIntArray;

.field public M0:Z

.field public N0:[Landroid/view/View;

.field public O0:Z

.field public P0:Z

.field public Q0:Z

.field public R0:Z

.field public S0:Lcom/apple/android/music/player/fragment/d0;

.field public T0:Z

.field public U0:Z

.field public final V0:Ljava/util/LinkedList;

.field public W0:Lcom/apple/android/music/player/fragment/H;

.field public X0:Lcom/apple/android/music/player/fragment/K;

.field public Y0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;

.field public Z0:Lcom/apple/android/music/ttml/f;

.field public a1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

.field public b1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;

.field public c1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;

.field public d1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;

.field public e1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;

.field public f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

.field public g1:I

.field public h1:Z

.field public i1:Z

.field public j1:Z

.field public k1:Z

.field public l0:Lq8/X4;

.field public l1:Landroid/widget/PopupWindow;

.field public m0:Lcom/apple/android/music/player/E0;

.field public m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

.field public n0:Lcom/apple/android/music/player/i1;

.field public n1:Lcom/apple/android/music/utils/W0;

.field public o0:Lcom/apple/android/music/player/V0;

.field public p0:Lcom/apple/android/music/player/A;

.field public q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

.field public r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

.field public s0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;

.field public t0:Lcom/apple/android/music/player/fragment/M;

.field public u0:[I

.field public v0:[F

.field public w0:[I

.field public x0:[F

.field public y0:[I

.field public z0:[F


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-class v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, ".DO_HANDLE_NO_LYRICS"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 16
    .line 17
    const/high16 v1, 0x3f400000    # 0.75f

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/high16 v3, 0x3e800000    # 0.25f

    .line 21
    .line 22
    const/high16 v4, 0x3f800000    # 1.0f

    .line 23
    .line 24
    invoke-direct {v0, v1, v2, v3, v4}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p1:Landroid/view/animation/PathInterpolator;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/fragment/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->M0:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->V0:Ljava/util/LinkedList;

    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 15
    .line 16
    invoke-direct {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->C0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 22
    .line 23
    invoke-direct {v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 27
    .line 28
    new-instance v1, Landroidx/databinding/j;

    .line 29
    .line 30
    invoke-direct {v1}, Landroidx/databinding/a;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, v1, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 34
    .line 35
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->E0:Landroidx/databinding/j;

    .line 36
    .line 37
    new-instance v0, Landroidx/databinding/i;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, v1}, Landroidx/databinding/i;-><init>(Z)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 44
    .line 45
    return-void
.end method

.method public static d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->suggestLineOffset(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n2()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, LJ4/B;->getPlaybackState()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y2(I)J

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public static e2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-gez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-gt v0, p1, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-lt p0, p1, :cond_1

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public static f2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Z)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/LinkedList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    int-to-long v3, v2

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->size()J

    .line 20
    .line 21
    .line 22
    move-result-wide v5

    .line 23
    cmp-long v5, v3, v5

    .line 24
    .line 25
    if-gez v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getLyricsLine()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getWordId()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getDuration()I

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    invoke-virtual {v4, v5, v6, v7, p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->notifyWordHighlight(IIIZ)V

    .line 58
    .line 59
    .line 60
    new-instance v4, Landroid/util/Pair;

    .line 61
    .line 62
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getWordId()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-direct {v4, v5, v6}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v4}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getLyricsLine()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-interface {v0, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    const/4 p1, 0x0

    .line 107
    const-string p2, ","

    .line 108
    .line 109
    const-string v2, ""

    .line 110
    .line 111
    if-lez p0, :cond_1

    .line 112
    .line 113
    invoke-static {v0, p2, v2, v2, p1}, Lbi/v;->i0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Loi/l;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    :cond_1
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-lez p0, :cond_2

    .line 121
    .line 122
    invoke-static {v1, p2, v2, v2, p1}, Lbi/v;->i0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Loi/l;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    :cond_2
    return-void
.end method

.method public static g2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Landroid/view/View;Lcom/apple/android/music/player/i1;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->k1:Z

    .line 3
    .line 4
    const v1, 0x7f0a0735

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lcom/apple/android/music/player/i1$b;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p2, v1, v0}, Lcom/apple/android/music/player/i1;->F(IZ)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {p1}, Lcom/apple/android/music/player/f1;->f(Landroid/view/View;)Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p2(Landroid/view/View;)Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->clone()Lcom/apple/android/music/model/CollectionItemView;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    instance-of v3, v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 41
    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    move-object v3, v2

    .line 45
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    iput-object v4, v3, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 49
    .line 50
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v2, v1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    move-object v1, v2

    .line 58
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p0, p1, v1, p2, v0}, Lcom/apple/android/music/common/r;->k0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;ILandroid/os/Bundle;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static h2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 4
    .line 5
    iget-object v2, v2, Lq8/X4;->i0:Lq8/t2;

    .line 6
    .line 7
    iget-object v2, v2, Lq8/t2;->h0:Lq8/pb;

    .line 8
    .line 9
    iget-object v2, v2, Lq8/pb;->b0:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 10
    .line 11
    const v3, 0x7f0a06af

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Landroid/animation/Animator;

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/animation/Animator;->cancel()V

    .line 27
    .line 28
    .line 29
    :cond_0
    sget-object v3, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 30
    .line 31
    const-string v4, "position"

    .line 32
    .line 33
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v3, v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 45
    .line 46
    iget-object v4, v4, Lcom/apple/android/music/player/A;->P:[I

    .line 47
    .line 48
    array-length v5, v4

    .line 49
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([II)[I

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const-string v5, "copyOf(...)"

    .line 54
    .line 55
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-virtual {v3, v4, v6, v6}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 60
    .line 61
    .line 62
    sget-object v3, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->ON:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 63
    .line 64
    sget-object v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p1:Landroid/view/animation/PathInterpolator;

    .line 65
    .line 66
    const-wide/16 v6, 0x3e8

    .line 67
    .line 68
    if-ne p1, v3, :cond_2

    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 71
    .line 72
    iget-object p1, p1, Lq8/X4;->i0:Lq8/t2;

    .line 73
    .line 74
    iget-object p1, p1, Lq8/t2;->h0:Lq8/pb;

    .line 75
    .line 76
    iget-object p1, p1, Lq8/pb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 77
    .line 78
    const v3, 0x7f1405c5

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_1

    .line 97
    .line 98
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 99
    .line 100
    iget-object v3, v3, Lcom/apple/android/music/player/A;->R:[I

    .line 101
    .line 102
    array-length v8, v3

    .line 103
    invoke-static {v3, v8}, Ljava/util/Arrays;->copyOf([II)[I

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 112
    .line 113
    iget-object v3, v3, Lcom/apple/android/music/player/A;->Q:[I

    .line 114
    .line 115
    array-length v8, v3

    .line 116
    invoke-static {v3, v8}, Ljava/util/Arrays;->copyOf([II)[I

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :goto_0
    const/4 v5, 0x2

    .line 124
    new-array v5, v5, [F

    .line 125
    .line 126
    fill-array-data v5, :array_0

    .line 127
    .line 128
    .line 129
    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v5, v6, v7}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 134
    .line 135
    .line 136
    const-wide/16 v8, 0x7d0

    .line 137
    .line 138
    invoke-virtual {v5, v8, v9}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 142
    .line 143
    .line 144
    new-instance v8, Lcom/apple/android/music/player/fragment/e0;

    .line 145
    .line 146
    invoke-direct {v8, p0, p1, v2, v3}, Lcom/apple/android/music/player/fragment/e0;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;ZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5, v8}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 150
    .line 151
    .line 152
    new-instance p0, Lcom/apple/android/music/player/fragment/f0;

    .line 153
    .line 154
    invoke-direct {p0, v2}, Lcom/apple/android/music/player/fragment/f0;-><init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v5, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->start()V

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 165
    .line 166
    iget-object p0, p0, Lq8/X4;->i0:Lq8/t2;

    .line 167
    .line 168
    iget-object p0, p0, Lq8/t2;->h0:Lq8/pb;

    .line 169
    .line 170
    iget-object p0, p0, Lq8/pb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 171
    .line 172
    const p1, 0x7f1405c4

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 176
    .line 177
    .line 178
    :goto_1
    sget-object p0, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 179
    .line 180
    new-array p1, v0, [F

    .line 181
    .line 182
    const/4 v3, 0x0

    .line 183
    aput v3, p1, v1

    .line 184
    .line 185
    invoke-static {v2, p0, p1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {p1, v6, v7}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 190
    .line 191
    .line 192
    const-wide/16 v8, 0x352

    .line 193
    .line 194
    invoke-virtual {p1, v8, v9}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v0}, Landroid/animation/ObjectAnimator;->setAutoCancel(Z)V

    .line 201
    .line 202
    .line 203
    new-instance v3, Lcom/apple/android/music/player/fragment/g0;

    .line 204
    .line 205
    invoke-direct {v3, v2}, Lcom/apple/android/music/player/fragment/g0;-><init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 209
    .line 210
    .line 211
    new-array v3, v0, [F

    .line 212
    .line 213
    const/high16 v5, 0x3f800000    # 1.0f

    .line 214
    .line 215
    aput v5, v3, v1

    .line 216
    .line 217
    invoke-static {v2, p0, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    invoke-virtual {p0, v6, v7}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, v6, v7}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 225
    .line 226
    .line 227
    invoke-virtual {p0, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {p0, v0}, Landroid/animation/ObjectAnimator;->setAutoCancel(Z)V

    .line 231
    .line 232
    .line 233
    new-instance v0, Lcom/apple/android/music/player/fragment/h0;

    .line 234
    .line 235
    invoke-direct {v0, p1}, Lcom/apple/android/music/player/fragment/h0;-><init>(Landroid/animation/ObjectAnimator;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0}, Landroid/animation/ObjectAnimator;->start()V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    nop

    .line 249
    :array_0
    .array-data 4
        0x0
        0x40200000    # 2.5f
    .end array-data
.end method

.method public static newInstance(Landroid/os/Bundle;)Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static x2(Landroidx/fragment/app/t;)V
    .locals 3

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    and-int/lit8 v1, v0, 0x2

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    and-int/lit16 v0, v0, -0x1003

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public final A1(Z)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->A1(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 5
    .line 6
    iget-object v0, v0, Lq8/X4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    move v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 28
    .line 29
    invoke-virtual {v4}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentLyricsAdamId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    move v1, v2

    .line 40
    :cond_1
    if-eqz p1, :cond_3

    .line 41
    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n1:Lcom/apple/android/music/utils/W0;

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/utils/W0;->invoke()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    :cond_3
    return-void
.end method

.method public final A2(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/i1;->R(Z)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 7
    .line 8
    iget-object p0, p0, Lq8/X4;->Z:Landroid/view/View;

    .line 9
    .line 10
    xor-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final B2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Z)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 3
    .line 4
    iget-object v1, v1, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 17
    .line 18
    const v3, 0x7f0a077a

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 26
    .line 27
    const-wide/16 v4, 0x7d0

    .line 28
    .line 29
    invoke-virtual {v3, v2, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 30
    .line 31
    .line 32
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->h1:Z

    .line 33
    .line 34
    :cond_0
    const-wide/16 v2, -0x1

    .line 35
    .line 36
    if-nez p2, :cond_e

    .line 37
    .line 38
    if-eqz p1, :cond_6

    .line 39
    .line 40
    invoke-static {}, Lja/i0;->b()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/4 v4, 0x2

    .line 45
    if-eq p2, v4, :cond_2

    .line 46
    .line 47
    if-ne p2, v0, :cond_1

    .line 48
    .line 49
    invoke-static {}, Lja/u0;->g()Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move p2, v1

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_0
    move p2, v0

    .line 59
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    sget-object v5, LDk/a;->Word:LDk/a;

    .line 68
    .line 69
    if-ne v4, v5, :cond_3

    .line 70
    .line 71
    if-eqz p2, :cond_3

    .line 72
    .line 73
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 74
    .line 75
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 76
    .line 77
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 78
    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    const/16 v4, -0x64

    .line 86
    .line 87
    invoke-virtual {p2, v4}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->suggestWordOffset(I)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o0:Lcom/apple/android/music/player/V0;

    .line 92
    .line 93
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 94
    .line 95
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 96
    .line 97
    if-eqz p2, :cond_4

    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p2, v1}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->suggestWordOffset(I)V

    .line 104
    .line 105
    .line 106
    :cond_4
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    if-eqz p2, :cond_5

    .line 111
    .line 112
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 113
    .line 114
    invoke-virtual {p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationAvailableLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 123
    .line 124
    iget-object v5, v5, Lcom/apple/android/music/player/i1;->g:Lcom/apple/android/music/collection/mediaapi/fragment/b;

    .line 125
    .line 126
    invoke-virtual {p2, v4, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 127
    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$52;

    .line 135
    .line 136
    invoke-direct {v4, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$52;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, p0, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 140
    .line 141
    .line 142
    :cond_6
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 143
    .line 144
    iget-object p2, p2, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 145
    .line 146
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 151
    .line 152
    if-eq p2, v4, :cond_7

    .line 153
    .line 154
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 155
    .line 156
    iget-object p2, p2, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 157
    .line 158
    invoke-virtual {p2, v4}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 159
    .line 160
    .line 161
    :cond_7
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 162
    .line 163
    invoke-virtual {p2}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    if-eqz p2, :cond_8

    .line 168
    .line 169
    move p2, v0

    .line 170
    goto :goto_4

    .line 171
    :cond_8
    move p2, v1

    .line 172
    :goto_4
    if-eqz p2, :cond_9

    .line 173
    .line 174
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 175
    .line 176
    invoke-virtual {v2}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 185
    .line 186
    .line 187
    move-result-wide v2

    .line 188
    :cond_9
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 189
    .line 190
    invoke-virtual {v4}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    if-eqz v4, :cond_b

    .line 195
    .line 196
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 197
    .line 198
    invoke-virtual {v4}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    if-eqz v4, :cond_b

    .line 207
    .line 208
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 209
    .line 210
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 211
    .line 212
    invoke-virtual {v5}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 221
    .line 222
    invoke-static {v4, v5, v6}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    if-eqz v4, :cond_a

    .line 227
    .line 228
    goto :goto_5

    .line 229
    :cond_a
    move v0, v1

    .line 230
    :cond_b
    :goto_5
    if-eqz p1, :cond_d

    .line 231
    .line 232
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    new-instance v5, Lcom/apple/android/music/ttml/j;

    .line 241
    .line 242
    invoke-direct {v5, v4}, Lcom/apple/android/music/ttml/j;-><init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/j;->b()I

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    if-lez v4, :cond_c

    .line 250
    .line 251
    invoke-virtual {v5, v1}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    goto :goto_6

    .line 264
    :cond_c
    move v4, v1

    .line 265
    :goto_6
    iput v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->g1:I

    .line 266
    .line 267
    :cond_d
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 268
    .line 269
    invoke-virtual {v4, p1}, Lcom/apple/android/music/player/i1;->S(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 270
    .line 271
    .line 272
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 273
    .line 274
    const/4 v5, -0x1

    .line 275
    iput v5, v4, Lmc/y;->u:I

    .line 276
    .line 277
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 278
    .line 279
    invoke-virtual {v4, v1, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 280
    .line 281
    .line 282
    goto/16 :goto_e

    .line 283
    .line 284
    :cond_e
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 285
    .line 286
    iget-object p2, p2, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 287
    .line 288
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    instance-of v4, p2, Lcom/apple/android/music/player/L;

    .line 293
    .line 294
    if-eqz v4, :cond_11

    .line 295
    .line 296
    check-cast p2, Lcom/apple/android/music/player/L;

    .line 297
    .line 298
    invoke-virtual {p2}, Lcom/apple/android/music/player/L;->d()I

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    if-lez v4, :cond_f

    .line 303
    .line 304
    move v4, v0

    .line 305
    goto :goto_7

    .line 306
    :cond_f
    move v4, v1

    .line 307
    :goto_7
    iget-wide v5, p2, Lcom/apple/android/music/player/L;->g:J

    .line 308
    .line 309
    :cond_10
    :goto_8
    move v7, v0

    .line 310
    goto :goto_b

    .line 311
    :cond_11
    new-instance p2, Lcom/apple/android/music/player/L;

    .line 312
    .line 313
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 314
    .line 315
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    invoke-direct {p2, v4}, Lcom/apple/android/music/player/L;-><init>(Landroid/content/Context;)V

    .line 320
    .line 321
    .line 322
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 323
    .line 324
    iget-object v4, v4, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 325
    .line 326
    invoke-virtual {v4, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 327
    .line 328
    .line 329
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 330
    .line 331
    invoke-virtual {v4}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    if-eqz v4, :cond_12

    .line 336
    .line 337
    move v4, v0

    .line 338
    goto :goto_9

    .line 339
    :cond_12
    move v4, v1

    .line 340
    :goto_9
    if-eqz v4, :cond_13

    .line 341
    .line 342
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 343
    .line 344
    invoke-virtual {v5}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 349
    .line 350
    .line 351
    move-result-object v5

    .line 352
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 353
    .line 354
    .line 355
    move-result-wide v5

    .line 356
    goto :goto_a

    .line 357
    :cond_13
    move-wide v5, v2

    .line 358
    :goto_a
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 359
    .line 360
    invoke-virtual {v7}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 361
    .line 362
    .line 363
    move-result-object v7

    .line 364
    if-eqz v7, :cond_10

    .line 365
    .line 366
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 367
    .line 368
    invoke-virtual {v7}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    invoke-virtual {v7}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    if-eqz v7, :cond_10

    .line 377
    .line 378
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 379
    .line 380
    iget-object v8, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 381
    .line 382
    invoke-virtual {v8}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 383
    .line 384
    .line 385
    move-result-object v8

    .line 386
    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 387
    .line 388
    .line 389
    move-result-object v8

    .line 390
    iget-object v9, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 391
    .line 392
    invoke-static {v7, v8, v9}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 393
    .line 394
    .line 395
    move-result v7

    .line 396
    if-eqz v7, :cond_14

    .line 397
    .line 398
    goto :goto_8

    .line 399
    :cond_14
    move v7, v1

    .line 400
    :goto_b
    if-eqz p1, :cond_17

    .line 401
    .line 402
    const-string v2, ""

    .line 403
    .line 404
    iput-object v2, p2, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 405
    .line 406
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-virtual {v3, v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->generateLegacyLyricsLines(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 415
    .line 416
    .line 417
    move-result-wide v8

    .line 418
    long-to-int v3, v8

    .line 419
    :goto_c
    if-ge v1, v3, :cond_16

    .line 420
    .line 421
    if-lez v1, :cond_15

    .line 422
    .line 423
    new-instance v8, Ljava/lang/StringBuilder;

    .line 424
    .line 425
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 426
    .line 427
    .line 428
    iget-object v9, p2, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 429
    .line 430
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    const-string v9, "\n"

    .line 434
    .line 435
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v8

    .line 442
    iput-object v8, p2, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 443
    .line 444
    :cond_15
    new-instance v8, Ljava/lang/StringBuilder;

    .line 445
    .line 446
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 447
    .line 448
    .line 449
    iget-object v9, p2, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 450
    .line 451
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    int-to-long v9, v1

    .line 455
    invoke-virtual {v2, v9, v10}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v9

    .line 459
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v8

    .line 466
    iput-object v8, p2, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 467
    .line 468
    add-int/2addr v1, v0

    .line 469
    goto :goto_c

    .line 470
    :cond_16
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->k(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Ljava/lang/CharSequence;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    iput-object v0, p2, Lcom/apple/android/music/player/L;->f:Ljava/lang/CharSequence;

    .line 475
    .line 476
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 481
    .line 482
    .line 483
    move-result-wide v0

    .line 484
    iput-wide v0, p2, Lcom/apple/android/music/player/L;->g:J

    .line 485
    .line 486
    goto :goto_d

    .line 487
    :cond_17
    const/4 v0, 0x0

    .line 488
    iput-object v0, p2, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 489
    .line 490
    iput-object v0, p2, Lcom/apple/android/music/player/L;->f:Ljava/lang/CharSequence;

    .line 491
    .line 492
    iput-wide v2, p2, Lcom/apple/android/music/player/L;->g:J

    .line 493
    .line 494
    :goto_d
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 495
    .line 496
    .line 497
    move p2, v4

    .line 498
    move-wide v2, v5

    .line 499
    move v0, v7

    .line 500
    :goto_e
    if-eqz p1, :cond_18

    .line 501
    .line 502
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o2()V

    .line 503
    .line 504
    .line 505
    :cond_18
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 510
    .line 511
    .line 512
    move-result v4

    .line 513
    if-nez v4, :cond_1c

    .line 514
    .line 515
    const/4 v4, 0x3

    .line 516
    invoke-virtual {p0, v4}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 517
    .line 518
    .line 519
    move-result v4

    .line 520
    if-eqz v4, :cond_1c

    .line 521
    .line 522
    iget-boolean v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->O0:Z

    .line 523
    .line 524
    if-nez v4, :cond_1c

    .line 525
    .line 526
    if-eqz v1, :cond_1c

    .line 527
    .line 528
    if-eqz p1, :cond_1a

    .line 529
    .line 530
    invoke-virtual {v1}, LJ4/B;->getCurrentPosition()J

    .line 531
    .line 532
    .line 533
    move-result-wide v0

    .line 534
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 535
    .line 536
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 537
    .line 538
    .line 539
    move-result-object p2

    .line 540
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->t2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Z

    .line 541
    .line 542
    .line 543
    move-result v2

    .line 544
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 545
    .line 546
    .line 547
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 548
    .line 549
    .line 550
    move-result-object p2

    .line 551
    invoke-virtual {p2, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setIsPronunciationDisplayed(Z)V

    .line 552
    .line 553
    .line 554
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 555
    .line 556
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 557
    .line 558
    .line 559
    move-result-object p2

    .line 560
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->u2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Z

    .line 561
    .line 562
    .line 563
    move-result v2

    .line 564
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 565
    .line 566
    .line 567
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 568
    .line 569
    .line 570
    move-result-object p2

    .line 571
    invoke-virtual {p2, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setIsTranslationDisplayed(Z)V

    .line 572
    .line 573
    .line 574
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 575
    .line 576
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 577
    .line 578
    .line 579
    move-result-object p0

    .line 580
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/ttml/g;->b(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 584
    .line 585
    .line 586
    move-result-object p0

    .line 587
    if-eqz p0, :cond_19

    .line 588
    .line 589
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 590
    .line 591
    .line 592
    move-result-object p0

    .line 593
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 594
    .line 595
    .line 596
    move-result-wide p0

    .line 597
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 598
    .line 599
    .line 600
    move-result-object p0

    .line 601
    goto :goto_f

    .line 602
    :cond_19
    const-string p0, "null"

    .line 603
    .line 604
    :goto_f
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    return-void

    .line 608
    :cond_1a
    if-eqz p2, :cond_1c

    .line 609
    .line 610
    invoke-virtual {v1}, LJ4/B;->c()Lz3/w;

    .line 611
    .line 612
    .line 613
    move-result-object p1

    .line 614
    if-eqz p1, :cond_1b

    .line 615
    .line 616
    iget-object p1, p1, Lz3/w;->d:Lz3/y;

    .line 617
    .line 618
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 619
    .line 620
    if-eqz p1, :cond_1b

    .line 621
    .line 622
    const-string p2, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 623
    .line 624
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 625
    .line 626
    .line 627
    move-result-wide p1

    .line 628
    cmp-long p1, v2, p1

    .line 629
    .line 630
    if-nez p1, :cond_1b

    .line 631
    .line 632
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 633
    .line 634
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackDuration()J

    .line 635
    .line 636
    .line 637
    move-result-wide p1

    .line 638
    goto :goto_10

    .line 639
    :cond_1b
    invoke-virtual {v1}, LJ4/B;->getCurrentPosition()J

    .line 640
    .line 641
    .line 642
    move-result-wide p1

    .line 643
    :goto_10
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 644
    .line 645
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 646
    .line 647
    .line 648
    move-result-object p0

    .line 649
    invoke-virtual {p0, p1, p2, v0}, Lcom/apple/android/music/ttml/g;->a(JZ)V

    .line 650
    .line 651
    .line 652
    :cond_1c
    return-void
.end method

.method public final C2(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lja/i0;->e()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lja/i0;->p:Ljava/lang/Integer;

    .line 14
    .line 15
    sget-object v0, Lja/i0;->a:Lja/i0;

    .line 16
    .line 17
    invoke-static {}, Lja/i0;->h()Lja/E0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lja/i0;->e:LO2/e$a;

    .line 22
    .line 23
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v1, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 31
    .line 32
    iget-object v0, v0, Lq8/X4;->n0:Lq8/T0;

    .line 33
    .line 34
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-static {}, Lja/i0;->d()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    if-lt p1, v0, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S1()Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 60
    .line 61
    iget-object p0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 62
    .line 63
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 64
    .line 65
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 70
    .line 71
    iget-object p1, p1, Lq8/X4;->n0:Lq8/T0;

    .line 72
    .line 73
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    const/16 v0, 0x8

    .line 80
    .line 81
    if-eq p1, v0, :cond_1

    .line 82
    .line 83
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 84
    .line 85
    iget-object p0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 86
    .line 87
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    :cond_1
    return-void
.end method

.method public final D0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, v1, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 16
    .line 17
    iget-object v1, v1, Lq8/X4;->l0:Landroid/widget/LinearLayout;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 23
    .line 24
    iget-object v1, v1, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 30
    .line 31
    iget-object v1, v1, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 37
    .line 38
    iget-object v1, v1, Lq8/X4;->Y:Landroid/widget/FrameLayout;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 44
    .line 45
    iget-object v1, v1, Lq8/X4;->c0:Landroid/widget/FrameLayout;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 51
    .line 52
    iget-object v1, v1, Lq8/X4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 58
    .line 59
    iget-object v1, v1, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 65
    .line 66
    iget-object v1, v1, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 72
    .line 73
    iget-object v1, v1, Lq8/X4;->p0:Lq8/T0;

    .line 74
    .line 75
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 81
    .line 82
    iget-object p0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 83
    .line 84
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_0
    return-object v0
.end method

.method public final D1()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/e;->D1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lja/u0;->g()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 14
    .line 15
    iget-object v0, v0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 16
    .line 17
    new-instance v1, LAa/a;

    .line 18
    .line 19
    const/16 v2, 0x9

    .line 20
    .line 21
    invoke-direct {v1, p0, v2}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final D2(Z)V
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 6
    .line 7
    iget-object v1, v1, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v1, v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S1()Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 24
    .line 25
    iget-object v1, v1, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 31
    .line 32
    iget-object v1, v1, Lq8/X4;->s0:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 40
    .line 41
    iget-object v0, v0, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y0:[I

    .line 44
    .line 45
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z0:[F

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c([I[F)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 52
    .line 53
    iget-object v0, v0, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A0:[I

    .line 56
    .line 57
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B0:[F

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c([I[F)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 64
    .line 65
    iget-object v1, v1, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eq v1, v0, :cond_2

    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 74
    .line 75
    iget-object v1, v1, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 76
    .line 77
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 81
    .line 82
    iget-object v1, v1, Lq8/X4;->s0:Landroid/view/View;

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 88
    .line 89
    iget-object v0, v0, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A0:[I

    .line 92
    .line 93
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B0:[F

    .line 94
    .line 95
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c([I[F)V

    .line 96
    .line 97
    .line 98
    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->E2(Z)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final E2(Z)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 6
    .line 7
    iget-object p1, p1, Lq8/X4;->p0:Lq8/T0;

    .line 8
    .line 9
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lja/u0;->f()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S1()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 32
    .line 33
    iget-object p0, p0, Lq8/X4;->p0:Lq8/T0;

    .line 34
    .line 35
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 42
    .line 43
    iget-object p1, p1, Lq8/X4;->p0:Lq8/T0;

    .line 44
    .line 45
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eq p1, v0, :cond_1

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 54
    .line 55
    iget-object p0, p0, Lq8/X4;->p0:Lq8/T0;

    .line 56
    .line 57
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method

.method public final F2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz p1, :cond_4

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_4

    .line 17
    .line 18
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_4

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 45
    .line 46
    invoke-virtual {v3}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v2, v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setTranslation(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getPronunciationLanguages()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-static {v3}, Lcom/apple/android/music/playback/util/LocaleUtil;->matchToSystemLyricsScript(Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    if-eqz v3, :cond_1

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4, v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setPronunciation(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    move v3, v0

    .line 78
    :goto_0
    if-nez v2, :cond_3

    .line 79
    .line 80
    if-eqz v3, :cond_2

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    move v4, v0

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    :goto_1
    move v4, v1

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    move v2, v0

    .line 88
    move v3, v2

    .line 89
    move v4, v3

    .line 90
    :goto_2
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 91
    .line 92
    invoke-virtual {v5}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationAvailableLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-static {v5, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 104
    .line 105
    invoke-virtual {v5}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationAvailableLiveResult()Landroidx/lifecycle/MutableLiveData;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-static {v5, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 117
    .line 118
    iput-boolean v3, v5, Lcom/apple/android/music/player/e1;->f0:Z

    .line 119
    .line 120
    iput-boolean v2, v5, Lcom/apple/android/music/player/e1;->e0:Z

    .line 121
    .line 122
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 123
    .line 124
    iget-object v5, v5, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 125
    .line 126
    if-eqz v4, :cond_5

    .line 127
    .line 128
    move v6, v0

    .line 129
    goto :goto_3

    .line 130
    :cond_5
    const/16 v6, 0x8

    .line 131
    .line 132
    :goto_3
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    if-eqz v2, :cond_6

    .line 136
    .line 137
    if-eqz v3, :cond_6

    .line 138
    .line 139
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 140
    .line 141
    iget-object v2, v2, Lq8/X4;->n0:Lq8/T0;

    .line 142
    .line 143
    const v3, 0x7f14027e

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2, v3}, Lq8/T0;->y0(I)V

    .line 147
    .line 148
    .line 149
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 150
    .line 151
    iget-object v2, v2, Lq8/X4;->n0:Lq8/T0;

    .line 152
    .line 153
    const v3, 0x7f14027d

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v3}, Lq8/T0;->x0(I)V

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_6
    if-eqz v2, :cond_7

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 163
    .line 164
    iget-object v2, v2, Lq8/X4;->n0:Lq8/T0;

    .line 165
    .line 166
    const v3, 0x7f140280

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2, v3}, Lq8/T0;->y0(I)V

    .line 170
    .line 171
    .line 172
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 173
    .line 174
    iget-object v2, v2, Lq8/X4;->n0:Lq8/T0;

    .line 175
    .line 176
    const v3, 0x7f14027f

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2, v3}, Lq8/T0;->x0(I)V

    .line 180
    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_7
    if-eqz v3, :cond_8

    .line 184
    .line 185
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 186
    .line 187
    iget-object v2, v2, Lq8/X4;->n0:Lq8/T0;

    .line 188
    .line 189
    const v3, 0x7f14027c

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2, v3}, Lq8/T0;->y0(I)V

    .line 193
    .line 194
    .line 195
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 196
    .line 197
    iget-object v2, v2, Lq8/X4;->n0:Lq8/T0;

    .line 198
    .line 199
    const v3, 0x7f14027b

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2, v3}, Lq8/T0;->x0(I)V

    .line 203
    .line 204
    .line 205
    :cond_8
    :goto_4
    invoke-virtual {p0, v4}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->C2(Z)V

    .line 206
    .line 207
    .line 208
    if-eqz p1, :cond_d

    .line 209
    .line 210
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 211
    .line 212
    if-eqz v2, :cond_d

    .line 213
    .line 214
    if-eqz v4, :cond_9

    .line 215
    .line 216
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->u2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Z

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    if-eqz v3, :cond_9

    .line 221
    .line 222
    move v3, v1

    .line 223
    goto :goto_5

    .line 224
    :cond_9
    move v3, v0

    .line 225
    :goto_5
    iget-boolean v5, v2, Lcom/apple/android/music/player/i1;->d:Z

    .line 226
    .line 227
    if-eq v5, v3, :cond_a

    .line 228
    .line 229
    iput-boolean v3, v2, Lcom/apple/android/music/player/i1;->d:Z

    .line 230
    .line 231
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 236
    .line 237
    sget-object v5, Lcom/apple/android/music/player/i1;->h:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {v2, v0, v3, v5}, Landroidx/recyclerview/widget/RecyclerView$g;->d(IILjava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_a
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 243
    .line 244
    if-eqz v4, :cond_b

    .line 245
    .line 246
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->t2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Z

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    if-eqz p1, :cond_b

    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_b
    move v1, v0

    .line 254
    :goto_6
    iget-boolean p1, v2, Lcom/apple/android/music/player/i1;->e:Z

    .line 255
    .line 256
    if-eq p1, v1, :cond_c

    .line 257
    .line 258
    iput-boolean v1, v2, Lcom/apple/android/music/player/i1;->e:Z

    .line 259
    .line 260
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    iget-object v1, v2, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 265
    .line 266
    sget-object v2, Lcom/apple/android/music/player/i1;->i:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v1, v0, p1, v2}, Landroidx/recyclerview/widget/RecyclerView$g;->d(IILjava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    :cond_c
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 272
    .line 273
    if-eqz p1, :cond_d

    .line 274
    .line 275
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    if-eqz p1, :cond_d

    .line 280
    .line 281
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 288
    .line 289
    iget-boolean v0, v0, Lcom/apple/android/music/player/i1;->e:Z

    .line 290
    .line 291
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    .line 293
    .line 294
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setIsPronunciationDisplayed(Z)V

    .line 299
    .line 300
    .line 301
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 302
    .line 303
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 308
    .line 309
    iget-boolean p0, p0, Lcom/apple/android/music/player/i1;->d:Z

    .line 310
    .line 311
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 312
    .line 313
    .line 314
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setIsTranslationDisplayed(Z)V

    .line 319
    .line 320
    .line 321
    :cond_d
    return-void
.end method

.method public final G2(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    iget-object v0, v0, Lq8/X4;->Z:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 18
    .line 19
    iget-object p1, p1, Lq8/X4;->Y:Landroid/widget/FrameLayout;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 27
    .line 28
    iget-object p1, p1, Lq8/X4;->k0:Landroidx/constraintlayout/widget/Guideline;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    :goto_0
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;->i:I

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 37
    .line 38
    iget-object p0, p0, Lq8/X4;->Z:Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    new-instance p0, Ljava/lang/Throwable;

    .line 48
    .line 49
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final O(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;",
            ")",
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/util/ArrayMap;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/ArrayMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 7
    .line 8
    iget-object v1, v1, Lq8/X4;->e0:Lcom/google/android/material/card/MaterialCardView;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_CONTAINER:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 20
    .line 21
    iget-object v1, v1, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 22
    .line 23
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_IMAGE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 33
    .line 34
    iget-object p0, p0, Lq8/X4;->q0:Landroid/view/TextureView;

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->VIDEO_SURFACE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p0, p1}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public final P1()Lcom/apple/android/music/player/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m0:Lcom/apple/android/music/player/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final Q1(I)Landroid/animation/Animator;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [F

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 6
    .line 7
    aput v3, v1, v2

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    instance-of v4, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    move-object v4, v3

    .line 24
    check-cast v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 25
    .line 26
    iget-object v4, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 27
    .line 28
    iget-object v4, v4, Lq8/Z4;->e0:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const v6, 0x7f050007

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    aput v4, v1, v2

    .line 52
    .line 53
    :cond_0
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 54
    .line 55
    iget-object v4, v4, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 56
    .line 57
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getBottomFadePositions()[F

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    const/4 v5, 0x0

    .line 62
    const/high16 v6, 0x3f800000    # 1.0f

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    if-nez v4, :cond_2

    .line 66
    .line 67
    aget v4, v1, v2

    .line 68
    .line 69
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    move-object v4, v5

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    :goto_0
    const/4 v4, 0x2

    .line 79
    new-array v4, v4, [F

    .line 80
    .line 81
    fill-array-data v4, :array_0

    .line 82
    .line 83
    .line 84
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    new-instance v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;

    .line 89
    .line 90
    invoke-direct {v8, p0, p1, v1, v3}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I[FLandroidx/fragment/app/o;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4, v8}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 94
    .line 95
    .line 96
    :goto_1
    invoke-static {}, Lja/u0;->f()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_4

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 103
    .line 104
    iget-object v1, v1, Lq8/X4;->p0:Lq8/T0;

    .line 105
    .line 106
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 107
    .line 108
    sget-object v3, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 109
    .line 110
    if-nez p1, :cond_3

    .line 111
    .line 112
    move v8, v6

    .line 113
    goto :goto_2

    .line 114
    :cond_3
    move v8, v7

    .line 115
    :goto_2
    new-array v9, v0, [F

    .line 116
    .line 117
    aput v8, v9, v2

    .line 118
    .line 119
    invoke-static {v1, v3, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    goto :goto_3

    .line 124
    :cond_4
    move-object v1, v5

    .line 125
    :goto_3
    invoke-static {}, Lja/i0;->d()Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-nez v3, :cond_6

    .line 130
    .line 131
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 132
    .line 133
    iget-object v3, v3, Lq8/X4;->n0:Lq8/T0;

    .line 134
    .line 135
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 136
    .line 137
    sget-object v5, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 138
    .line 139
    if-nez p1, :cond_5

    .line 140
    .line 141
    move v8, v6

    .line 142
    goto :goto_4

    .line 143
    :cond_5
    move v8, v7

    .line 144
    :goto_4
    new-array v9, v0, [F

    .line 145
    .line 146
    aput v8, v9, v2

    .line 147
    .line 148
    invoke-static {v3, v5, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    :cond_6
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 153
    .line 154
    iget-object v3, v3, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 155
    .line 156
    sget-object v8, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 157
    .line 158
    if-nez p1, :cond_7

    .line 159
    .line 160
    move v9, v6

    .line 161
    goto :goto_5

    .line 162
    :cond_7
    move v9, v7

    .line 163
    :goto_5
    new-array v10, v0, [F

    .line 164
    .line 165
    aput v9, v10, v2

    .line 166
    .line 167
    invoke-static {v3, v8, v10}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 172
    .line 173
    iget-object p0, p0, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 174
    .line 175
    if-nez p1, :cond_8

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_8
    move v6, v7

    .line 179
    :goto_6
    new-array p1, v0, [F

    .line 180
    .line 181
    aput v6, p1, v2

    .line 182
    .line 183
    invoke-static {p0, v8, p1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    new-instance p1, Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    if-eqz v4, :cond_9

    .line 199
    .line 200
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    :cond_9
    if-eqz v1, :cond_a

    .line 204
    .line 205
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    :cond_a
    if-eqz v5, :cond_b

    .line 209
    .line 210
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    :cond_b
    new-instance p0, Landroid/animation/AnimatorSet;

    .line 214
    .line 215
    invoke-direct {p0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0, p1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 219
    .line 220
    .line 221
    return-object p0

    .line 222
    nop

    .line 223
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final R1()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, v0, Lq8/X4;->i0:Lq8/t2;

    .line 12
    .line 13
    iget-object p0, p0, Lq8/t2;->Y:Lq8/nb;

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object p0, v0, Lq8/X4;->i0:Lq8/t2;

    .line 19
    .line 20
    iget-object p0, p0, Lq8/t2;->h0:Lq8/pb;

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public final S1()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/X4;->i0:Lq8/t2;

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 6
    .line 7
    return-object p0
.end method

.method public final T1()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/X4;->Z:Landroid/view/View;

    .line 4
    .line 5
    return-object p0
.end method

.method public final U1()LDh/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/e<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Y0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final V1(Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getCodecs()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getCodecs()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string v0, "ec+3"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p0, p1}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor;->applyLyricsOffset(Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final W1()Z
    .locals 15

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 4
    .line 5
    iget-object v2, v2, Lq8/X4;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    if-lez v2, :cond_1

    .line 14
    .line 15
    int-to-float v5, v2

    .line 16
    const v6, 0x3d8f5c29    # 0.07f

    .line 17
    .line 18
    .line 19
    mul-float/2addr v6, v5

    .line 20
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 25
    .line 26
    iget-object v7, v7, Lq8/X4;->Y:Landroid/widget/FrameLayout;

    .line 27
    .line 28
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    sub-int v7, v2, v7

    .line 33
    .line 34
    const v8, 0x3e8e147b    # 0.2775f

    .line 35
    .line 36
    .line 37
    mul-float v9, v5, v8

    .line 38
    .line 39
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 40
    .line 41
    .line 42
    move-result v10

    .line 43
    add-int/2addr v10, v7

    .line 44
    int-to-float v7, v7

    .line 45
    div-float/2addr v7, v5

    .line 46
    iget-object v11, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 47
    .line 48
    iget-object v11, v11, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 49
    .line 50
    invoke-virtual {v11, v6, v10}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d(II)V

    .line 51
    .line 52
    .line 53
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 54
    .line 55
    iget-object v6, v6, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 56
    .line 57
    const/high16 v10, -0x1000000

    .line 58
    .line 59
    filled-new-array {v4, v10}, [I

    .line 60
    .line 61
    .line 62
    move-result-object v11

    .line 63
    const/4 v12, 0x0

    .line 64
    const/high16 v13, 0x3f800000    # 1.0f

    .line 65
    .line 66
    new-array v14, v1, [F

    .line 67
    .line 68
    fill-array-data v14, :array_0

    .line 69
    .line 70
    .line 71
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    iput-object v11, v6, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a:[I

    .line 75
    .line 76
    iput-object v14, v6, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e:[F

    .line 77
    .line 78
    iget v11, v6, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 79
    .line 80
    or-int/2addr v11, v3

    .line 81
    iput v11, v6, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 82
    .line 83
    if-eqz v11, :cond_0

    .line 84
    .line 85
    invoke-virtual {v6}, Landroid/view/View;->invalidate()V

    .line 86
    .line 87
    .line 88
    :cond_0
    sget-object v6, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 89
    .line 90
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    const v11, 0x7f060044

    .line 95
    .line 96
    .line 97
    invoke-virtual {v6, v11}, Landroid/content/Context;->getColor(I)I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    filled-new-array {v10, v6, v4, v4}, [I

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    iput-object v6, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->u0:[I

    .line 106
    .line 107
    add-float/2addr v7, v8

    .line 108
    const v11, 0x3e75c28f    # 0.24f

    .line 109
    .line 110
    .line 111
    div-float/2addr v11, v7

    .line 112
    div-float/2addr v8, v7

    .line 113
    new-array v7, v0, [F

    .line 114
    .line 115
    aput v12, v7, v4

    .line 116
    .line 117
    aput v11, v7, v3

    .line 118
    .line 119
    aput v8, v7, v1

    .line 120
    .line 121
    const/4 v1, 0x3

    .line 122
    aput v13, v7, v1

    .line 123
    .line 124
    iput-object v7, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v0:[F

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 127
    .line 128
    iget-object v1, v1, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 129
    .line 130
    invoke-virtual {v1, v6, v7}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b([I[F)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const v6, 0x7f060046

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v6}, Landroid/content/Context;->getColor(I)I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    const v7, 0x7f060040

    .line 149
    .line 150
    .line 151
    invoke-virtual {v6, v7}, Landroid/content/Context;->getColor(I)I

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    filled-new-array {v10, v1, v6, v4}, [I

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->w0:[I

    .line 160
    .line 161
    new-array v0, v0, [F

    .line 162
    .line 163
    fill-array-data v0, :array_1

    .line 164
    .line 165
    .line 166
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->x0:[F

    .line 167
    .line 168
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 169
    .line 170
    iget-object v0, v0, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 171
    .line 172
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y0:[I

    .line 173
    .line 174
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z0:[F

    .line 175
    .line 176
    invoke-virtual {v0, v1, v6}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c([I[F)V

    .line 177
    .line 178
    .line 179
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    const v1, 0x7f07022a

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    const v6, 0x7f070228

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    const v7, 0x3da3d70a    # 0.08f

    .line 202
    .line 203
    .line 204
    mul-float/2addr v5, v7

    .line 205
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 206
    .line 207
    .line 208
    move-result v5

    .line 209
    sub-int/2addr v5, v1

    .line 210
    const v7, 0x7f07021a

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 214
    .line 215
    .line 216
    move-result v7

    .line 217
    sub-int/2addr v7, v1

    .line 218
    sub-int/2addr v7, v6

    .line 219
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S1()Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    add-int/2addr v6, v1

    .line 232
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->C0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 233
    .line 234
    iput v5, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->a:I

    .line 235
    .line 236
    iput v7, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->b:I

    .line 237
    .line 238
    iput v6, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->c:I

    .line 239
    .line 240
    const v1, 0x7f070227

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    const v5, 0x7f070226

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 255
    .line 256
    iput v1, v5, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->a:I

    .line 257
    .line 258
    iput v0, v5, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->b:I

    .line 259
    .line 260
    iput v6, v5, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->c:I

    .line 261
    .line 262
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 263
    .line 264
    iget-object p0, p0, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 265
    .line 266
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->S()V

    .line 267
    .line 268
    .line 269
    :cond_1
    if-lez v2, :cond_2

    .line 270
    .line 271
    return v3

    .line 272
    :cond_2
    return v4

    .line 273
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    :array_1
    .array-data 4
        0x0
        0x3e99999a    # 0.3f
        0x3f19999a    # 0.6f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final X1(I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    invoke-interface {v1}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, LJ4/B;->getCurrentPosition()J

    .line 14
    .line 15
    .line 16
    move-result-wide v5

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide v5, v3

    .line 19
    :goto_0
    const/4 v7, 0x3

    .line 20
    const/4 v8, 0x1

    .line 21
    const/4 v9, 0x0

    .line 22
    if-eqz v2, :cond_5

    .line 23
    .line 24
    invoke-virtual {v2}, LJ4/B;->g()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v10

    .line 28
    const-string v11, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE"

    .line 29
    .line 30
    invoke-virtual {v10, v11, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 31
    .line 32
    .line 33
    move-result v12

    .line 34
    if-eqz v12, :cond_2

    .line 35
    .line 36
    if-ne v12, v8, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v12, v9

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    :goto_1
    move v12, v8

    .line 42
    :goto_2
    iget-object v13, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 43
    .line 44
    if-eqz v13, :cond_3

    .line 45
    .line 46
    iget-object v14, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 47
    .line 48
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 49
    .line 50
    .line 51
    move-result-object v13

    .line 52
    iget-object v15, v1, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 53
    .line 54
    invoke-static {v14, v13, v15}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    move v13, v8

    .line 60
    :goto_3
    invoke-virtual {v10, v11}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    if-nez v13, :cond_4

    .line 64
    .line 65
    if-eqz v12, :cond_4

    .line 66
    .line 67
    move v10, v8

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    move v10, v9

    .line 70
    :goto_4
    invoke-virtual {v1, v10}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D2(Z)V

    .line 71
    .line 72
    .line 73
    iget-object v10, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 74
    .line 75
    iput-boolean v12, v10, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 76
    .line 77
    goto :goto_5

    .line 78
    :cond_5
    iget-object v10, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 79
    .line 80
    iput-boolean v9, v10, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 81
    .line 82
    :goto_5
    iget-object v10, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 83
    .line 84
    iget-object v11, v1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 85
    .line 86
    invoke-virtual {v10, v11}, Lq8/X4;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 87
    .line 88
    .line 89
    if-eqz v2, :cond_6

    .line 90
    .line 91
    invoke-virtual {v2}, LJ4/B;->isPlaying()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_6

    .line 96
    .line 97
    move v2, v8

    .line 98
    goto :goto_6

    .line 99
    :cond_6
    move v2, v9

    .line 100
    :goto_6
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v2(Z)V

    .line 101
    .line 102
    .line 103
    const/4 v10, 0x2

    .line 104
    if-eq v0, v10, :cond_11

    .line 105
    .line 106
    if-eq v0, v7, :cond_7

    .line 107
    .line 108
    goto/16 :goto_8

    .line 109
    .line 110
    :cond_7
    const/16 v7, 0x8

    .line 111
    .line 112
    if-eqz v2, :cond_c

    .line 113
    .line 114
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 115
    .line 116
    invoke-virtual {v2}, Lcom/apple/android/music/player/i1;->L()V

    .line 117
    .line 118
    .line 119
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 120
    .line 121
    iget-object v2, v2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 122
    .line 123
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eq v2, v7, :cond_9

    .line 128
    .line 129
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 130
    .line 131
    iget-object v2, v2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 132
    .line 133
    iput-boolean v9, v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;->M:Z

    .line 134
    .line 135
    iget-object v3, v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 136
    .line 137
    if-eqz v3, :cond_8

    .line 138
    .line 139
    const-string v4, "Audio playback resumed"

    .line 140
    .line 141
    invoke-static {v3, v4}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    :cond_8
    const/4 v3, 0x0

    .line 145
    iput-object v3, v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 146
    .line 147
    :cond_9
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n2()V

    .line 148
    .line 149
    .line 150
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->I0:Ljava/util/Collection;

    .line 151
    .line 152
    if-eqz v2, :cond_a

    .line 153
    .line 154
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-nez v2, :cond_a

    .line 159
    .line 160
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 161
    .line 162
    new-instance v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;

    .line 163
    .line 164
    invoke-direct {v3, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 168
    .line 169
    .line 170
    :cond_a
    invoke-virtual/range {p0 .. p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y2(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v2

    .line 174
    const-wide/16 v7, 0x1b58

    .line 175
    .line 176
    cmp-long v0, v2, v7

    .line 177
    .line 178
    if-ltz v0, :cond_e

    .line 179
    .line 180
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 181
    .line 182
    iget-boolean v0, v0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 183
    .line 184
    if-nez v0, :cond_b

    .line 185
    .line 186
    iget-boolean v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->h1:Z

    .line 187
    .line 188
    if-nez v0, :cond_e

    .line 189
    .line 190
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->i2()Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-nez v0, :cond_e

    .line 195
    .line 196
    :cond_b
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 197
    .line 198
    iget-boolean v0, v0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 199
    .line 200
    iget-object v7, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 201
    .line 202
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;

    .line 203
    .line 204
    move-wide v4, v5

    .line 205
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;JJ)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v7, v0}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 209
    .line 210
    .line 211
    goto/16 :goto_7

    .line 212
    .line 213
    :cond_c
    move-wide v2, v3

    .line 214
    move-wide v4, v5

    .line 215
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 216
    .line 217
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->K()V

    .line 218
    .line 219
    .line 220
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 221
    .line 222
    iget-object v0, v0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 223
    .line 224
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eq v0, v7, :cond_d

    .line 229
    .line 230
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 231
    .line 232
    iget-object v0, v0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 233
    .line 234
    iput-boolean v8, v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->M:Z

    .line 235
    .line 236
    iget-object v6, v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 237
    .line 238
    iget-object v6, v6, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 239
    .line 240
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 241
    .line 242
    .line 243
    move-result v6

    .line 244
    if-nez v6, :cond_d

    .line 245
    .line 246
    iget-object v6, v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 247
    .line 248
    if-nez v6, :cond_d

    .line 249
    .line 250
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->p()LNj/r0;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    iput-object v6, v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 255
    .line 256
    :cond_d
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 257
    .line 258
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->x()Ljava/util/TreeSet;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    iput-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->I0:Ljava/util/Collection;

    .line 263
    .line 264
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 265
    .line 266
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    new-instance v6, Landroid/util/SparseArray;

    .line 270
    .line 271
    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 272
    .line 273
    .line 274
    iget-object v0, v0, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    .line 275
    .line 276
    invoke-static {v6, v0}, LE1/M;->r(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 277
    .line 278
    .line 279
    iput-object v6, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->J0:Landroid/util/SparseArray;

    .line 280
    .line 281
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 282
    .line 283
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    new-instance v6, Landroid/util/SparseArray;

    .line 287
    .line 288
    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 289
    .line 290
    .line 291
    iget-object v0, v0, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    .line 292
    .line 293
    invoke-static {v6, v0}, LE1/M;->r(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 294
    .line 295
    .line 296
    iput-object v6, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->K0:Landroid/util/SparseArray;

    .line 297
    .line 298
    cmp-long v0, v4, v2

    .line 299
    .line 300
    if-nez v0, :cond_e

    .line 301
    .line 302
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 303
    .line 304
    iget-boolean v0, v0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 305
    .line 306
    if-eqz v0, :cond_e

    .line 307
    .line 308
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 309
    .line 310
    invoke-virtual {v0, v9}, Landroidx/recyclerview/widget/RecyclerView$f;->f(I)I

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    if-ne v0, v10, :cond_e

    .line 315
    .line 316
    iget-object v12, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 317
    .line 318
    if-eqz v12, :cond_e

    .line 319
    .line 320
    iget-object v11, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 321
    .line 322
    iget-object v13, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->a1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 323
    .line 324
    iget-object v14, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->b1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;

    .line 325
    .line 326
    iget-object v15, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->c1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;

    .line 327
    .line 328
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;

    .line 329
    .line 330
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;

    .line 331
    .line 332
    move-object/from16 v16, v0

    .line 333
    .line 334
    move-object/from16 v17, v2

    .line 335
    .line 336
    invoke-virtual/range {v11 .. v17}, Lcom/apple/android/music/ttml/f;->d(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;)J

    .line 337
    .line 338
    .line 339
    move-result-wide v2

    .line 340
    iget-object v6, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 341
    .line 342
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;

    .line 343
    .line 344
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;JJ)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v6, v0}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 348
    .line 349
    .line 350
    :cond_e
    :goto_7
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 351
    .line 352
    iget-boolean v0, v0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 353
    .line 354
    if-eqz v0, :cond_10

    .line 355
    .line 356
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 357
    .line 358
    invoke-static {v0}, Lcom/apple/android/music/player/f1;->i(Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    if-eqz v0, :cond_10

    .line 363
    .line 364
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 365
    .line 366
    iput-boolean v9, v0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 367
    .line 368
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->i2()Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    if-eqz v0, :cond_f

    .line 373
    .line 374
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 375
    .line 376
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->w()V

    .line 377
    .line 378
    .line 379
    :cond_f
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 380
    .line 381
    new-instance v2, Lcom/apple/android/music/player/fragment/c0;

    .line 382
    .line 383
    invoke-direct {v2, v1}, Lcom/apple/android/music/player/fragment/c0;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 387
    .line 388
    .line 389
    :cond_10
    :goto_8
    return-void

    .line 390
    :cond_11
    iget-object v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 391
    .line 392
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->J()V

    .line 393
    .line 394
    .line 395
    return-void
.end method

.method public final Y1(IZ)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/fragment/e;->Y1(IZ)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-nez p2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    const/4 p2, 0x3

    .line 21
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 32
    .line 33
    invoke-static {p2, v0}, Lcom/apple/android/music/player/f1;->g(Landroidx/fragment/app/t;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 37
    .line 38
    iget-object p2, p2, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 39
    .line 40
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/16 v0, 0x8

    .line 45
    .line 46
    if-eq p2, v0, :cond_0

    .line 47
    .line 48
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 49
    .line 50
    iget-object p2, p2, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lja/i0;->d()Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-nez p2, :cond_0

    .line 60
    .line 61
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 62
    .line 63
    iget-object p2, p2, Lq8/X4;->n0:Lq8/T0;

    .line 64
    .line 65
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 71
    .line 72
    iget-object p2, p2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 73
    .line 74
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eq p2, v0, :cond_1

    .line 79
    .line 80
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 81
    .line 82
    iget-object p2, p2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 83
    .line 84
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 88
    .line 89
    iget-object p2, p2, Lq8/X4;->s0:Landroid/view/View;

    .line 90
    .line 91
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lja/u0;->f()Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-nez p2, :cond_1

    .line 99
    .line 100
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 101
    .line 102
    iget-object p0, p0, Lq8/X4;->p0:Lq8/T0;

    .line 103
    .line 104
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 105
    .line 106
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    :cond_1
    return-void
.end method

.method public final Z1(I)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->Z1(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_3

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->x2(Landroidx/fragment/app/t;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 33
    .line 34
    iget-object v0, v0, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/16 v1, 0x8

    .line 41
    .line 42
    if-eq v0, v1, :cond_0

    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 45
    .line 46
    iget-object v0, v0, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lja/i0;->d()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    invoke-static {}, Lja/i0;->e()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const/4 v2, 0x2

    .line 62
    if-lt v0, v2, :cond_0

    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 65
    .line 66
    iget-object v0, v0, Lq8/X4;->n0:Lq8/T0;

    .line 67
    .line 68
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 74
    .line 75
    iget-object v0, v0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 76
    .line 77
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eq v0, v1, :cond_1

    .line 82
    .line 83
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 84
    .line 85
    iget-object v0, v0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 86
    .line 87
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 91
    .line 92
    iget-object v0, v0, Lq8/X4;->s0:Landroid/view/View;

    .line 93
    .line 94
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lja/u0;->f()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_1

    .line 102
    .line 103
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 104
    .line 105
    iget-object v0, v0, Lq8/X4;->p0:Lq8/T0;

    .line 106
    .line 107
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 110
    .line 111
    .line 112
    :cond_1
    const/4 p1, 0x1

    .line 113
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G2(Z)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_2
    const/4 p1, 0x0

    .line 118
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G2(Z)V

    .line 119
    .line 120
    .line 121
    :cond_3
    return-void
.end method

.method public final b2(Lz3/y;Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/fragment/e$c;)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/player/fragment/e;->b2(Lz3/y;Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/fragment/e$c;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 5
    .line 6
    if-eqz v0, :cond_b

    .line 7
    .line 8
    iget-boolean v0, p3, Lcom/apple/android/music/player/fragment/e$c;->a:Z

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q2()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S0:Lcom/apple/android/music/player/fragment/d0;

    .line 28
    .line 29
    if-nez p1, :cond_b

    .line 30
    .line 31
    new-instance p1, Lcom/apple/android/music/player/fragment/d0;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/d0;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S0:Lcom/apple/android/music/player/fragment/d0;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 39
    .line 40
    const-wide/16 p2, 0x1f4

    .line 41
    .line 42
    invoke-virtual {p0, p1, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S0:Lcom/apple/android/music/player/fragment/d0;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 51
    .line 52
    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    iput-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->S0:Lcom/apple/android/music/player/fragment/d0;

    .line 56
    .line 57
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 58
    .line 59
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 60
    .line 61
    invoke-virtual {v0, v4}, Lq8/X4;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 65
    .line 66
    iget-object v0, v0, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 67
    .line 68
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 69
    .line 70
    if-eqz v4, :cond_2

    .line 71
    .line 72
    move v4, v2

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    move v4, v1

    .line 75
    :goto_0
    invoke-virtual {v0, v4}, Landroid/view/View;->setEnabled(Z)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 79
    .line 80
    invoke-virtual {v0, p2}, Lq8/X4;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 84
    .line 85
    if-eqz p1, :cond_3

    .line 86
    .line 87
    const-string p2, "com.apple.android.music.playback.metadata.ARTIST_ID"

    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 94
    .line 95
    invoke-virtual {p2, p1}, Lq8/X4;->setArtistId(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 103
    .line 104
    invoke-virtual {p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_4

    .line 113
    .line 114
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 115
    .line 116
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {p2, v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->setCurrentSystemLyricsLanguage(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    iget-boolean p2, p3, Lcom/apple/android/music/player/fragment/e$c;->a:Z

    .line 124
    .line 125
    if-nez p2, :cond_5

    .line 126
    .line 127
    iget-boolean p2, p3, Lcom/apple/android/music/player/fragment/e$c;->c:Z

    .line 128
    .line 129
    if-eqz p2, :cond_8

    .line 130
    .line 131
    :cond_5
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 132
    .line 133
    if-eqz p2, :cond_8

    .line 134
    .line 135
    if-eqz p1, :cond_6

    .line 136
    .line 137
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-eqz p1, :cond_6

    .line 142
    .line 143
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 144
    .line 145
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 150
    .line 151
    invoke-virtual {p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentLyricsAdamId()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-nez p1, :cond_8

    .line 160
    .line 161
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->E0:Landroidx/databinding/j;

    .line 162
    .line 163
    iget-object p1, p1, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 164
    .line 165
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 166
    .line 167
    if-ne p1, p2, :cond_7

    .line 168
    .line 169
    move v1, v2

    .line 170
    :cond_7
    invoke-virtual {p0, v3, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Z)V

    .line 171
    .line 172
    .line 173
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n1:Lcom/apple/android/music/utils/W0;

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/apple/android/music/utils/W0;->invoke()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    goto/16 :goto_1

    .line 179
    .line 180
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 181
    .line 182
    if-eqz p1, :cond_9

    .line 183
    .line 184
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    if-eqz p1, :cond_9

    .line 189
    .line 190
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 191
    .line 192
    if-eqz p1, :cond_9

    .line 193
    .line 194
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    if-eqz p1, :cond_9

    .line 199
    .line 200
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 201
    .line 202
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 207
    .line 208
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 213
    .line 214
    .line 215
    move-result-wide p2

    .line 216
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-eqz p1, :cond_9

    .line 225
    .line 226
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 227
    .line 228
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getQueueId()J

    .line 229
    .line 230
    .line 231
    move-result-wide p1

    .line 232
    const-wide/16 v0, 0x0

    .line 233
    .line 234
    cmp-long p1, p1, v0

    .line 235
    .line 236
    if-eqz p1, :cond_9

    .line 237
    .line 238
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 239
    .line 240
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getQueueId()J

    .line 241
    .line 242
    .line 243
    move-result-wide p1

    .line 244
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 245
    .line 246
    invoke-virtual {p3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 247
    .line 248
    .line 249
    move-result-object p3

    .line 250
    invoke-virtual {p3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getQueueId()J

    .line 251
    .line 252
    .line 253
    move-result-wide v0

    .line 254
    cmp-long p1, p1, v0

    .line 255
    .line 256
    if-eqz p1, :cond_9

    .line 257
    .line 258
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 259
    .line 260
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 265
    .line 266
    invoke-interface {p2}, Lcom/apple/android/music/model/PlaybackItem;->getQueueId()J

    .line 267
    .line 268
    .line 269
    move-result-wide p2

    .line 270
    invoke-virtual {p1, p2, p3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setQueueId(J)V

    .line 271
    .line 272
    .line 273
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 274
    .line 275
    iget-object p1, p1, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 276
    .line 277
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 282
    .line 283
    .line 284
    move-result p1

    .line 285
    if-nez p1, :cond_a

    .line 286
    .line 287
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 288
    .line 289
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    check-cast p1, Lkotlin/Pair;

    .line 298
    .line 299
    if-eqz p1, :cond_a

    .line 300
    .line 301
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    check-cast p2, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 306
    .line 307
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    check-cast p1, Ljava/lang/Exception;

    .line 312
    .line 313
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->w2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 314
    .line 315
    .line 316
    :cond_a
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 317
    .line 318
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 319
    .line 320
    .line 321
    :cond_b
    return-void
.end method

.method public final c2(Lz3/M;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f1()V
    .locals 1

    .line 1
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->N0:[Landroid/view/View;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->k([Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    return-object p0
.end method

.method public final i2()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    :goto_0
    if-gt v0, v1, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 16
    .line 17
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->f(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x2

    .line 22
    if-ne v2, v3, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final j2()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->i1:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->i1:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 9
    .line 10
    const v1, 0x7f0a077a

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 18
    .line 19
    const-wide/16 v2, 0x7d0

    .line 20
    .line 21
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n1:Lcom/apple/android/music/utils/W0;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/utils/W0;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    return v1
.end method

.method public final k2(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q1()LN8/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 13
    .line 14
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 15
    .line 16
    iget-object p0, p1, LN8/e;->d:Ljava/lang/String;

    .line 17
    .line 18
    const-string v0, "NowPlaying"

    .line 19
    .line 20
    invoke-static {v0, p0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p1, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->j1:Z

    .line 30
    .line 31
    return-void
.end method

.method public final l2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Lcom/apple/android/music/utils/G;->o:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "ARGS_METRICS_METRICS_PAGE_ID"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    instance-of v1, v1, Lcom/apple/android/music/common/MainActivity;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    const-string v1, "NowPlaying"

    .line 35
    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    invoke-virtual/range {p0 .. p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)LN8/e;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    new-instance v12, Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v2, v6, LN8/e;->d:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    const-string v4, "LyricsStatic"

    .line 53
    .line 54
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-nez v4, :cond_1

    .line 59
    .line 60
    const-string v4, "LyricsSyllable"

    .line 61
    .line 62
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_0

    .line 67
    .line 68
    const-string v2, "timeSync"

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    const-string v2, "syllable"

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const-string v2, "static"

    .line 75
    .line 76
    :goto_0
    const-string v4, "lyricsType"

    .line 77
    .line 78
    invoke-virtual {v12, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    const-string v2, "kind"

    .line 82
    .line 83
    const-string v4, "song"

    .line 84
    .line 85
    invoke-virtual {v12, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 89
    .line 90
    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 91
    .line 92
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 93
    .line 94
    iget-boolean v2, v2, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 95
    .line 96
    invoke-static {v1, v5}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    const/4 v13, 0x0

    .line 101
    const-string v14, "button"

    .line 102
    .line 103
    const-string v9, "showLyrics"

    .line 104
    .line 105
    const/4 v10, 0x0

    .line 106
    const/4 v11, 0x0

    .line 107
    invoke-static/range {v6 .. v15}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 108
    .line 109
    .line 110
    :cond_2
    iget-boolean v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->j1:Z

    .line 111
    .line 112
    if-eqz v2, :cond_3

    .line 113
    .line 114
    iput-boolean v3, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->j1:Z

    .line 115
    .line 116
    invoke-virtual/range {p0 .. p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)LN8/e;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 121
    .line 122
    iget-boolean v0, v0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 123
    .line 124
    iget-object v0, v2, LN8/e;->d:Ljava/lang/String;

    .line 125
    .line 126
    invoke-static {v1, v0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-static {v2, v0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 131
    .line 132
    .line 133
    :cond_3
    return-void
.end method

.method public final m1()Lcom/apple/android/music/player/PlayerTransitionImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final m2()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->R0:Z

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Q0:Z

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->P0:Z

    .line 17
    .line 18
    if-nez v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isStateSaved()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->R0:Z

    .line 34
    .line 35
    new-instance v0, Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 38
    .line 39
    .line 40
    sget-object v1, Lcom/apple/android/music/utils/G;->k:Ljava/lang/String;

    .line 41
    .line 42
    const v3, 0x7f14078e

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/utils/G;->l:Ljava/lang/String;

    .line 49
    .line 50
    const v3, 0x7f140790

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {p0, v0}, Lcom/apple/android/music/player/e1;->K0(Landroid/content/Context;Landroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v2}, Lja/i0;->o(Z)V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void

    .line 72
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isStateSaved()Z

    .line 73
    .line 74
    .line 75
    iput-boolean v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->R0:Z

    .line 76
    .line 77
    return-void
.end method

.method public final n1()Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/X4;->i0:Lq8/t2;

    .line 6
    .line 7
    iget-object p0, p0, Lq8/t2;->Z:Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final n2()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 2
    .line 3
    const v0, 0x7f0a0778

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final o1()[Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->N0:[Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 2
    .line 3
    const v1, 0x7f0a077a

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 10
    .line 11
    iget-object p0, p0, Lq8/X4;->c0:Landroid/widget/FrameLayout;

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onBottomSheetSlide(F)V
    .locals 1

    .line 1
    const v0, 0x3e99999a    # 0.3f

    .line 2
    .line 3
    .line 4
    cmpg-float p1, p1, v0

    .line 5
    .line 6
    if-gtz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->x2(Landroidx/fragment/app/t;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->onCreate(Landroid/os/Bundle;)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 6
    .line 7
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 8
    .line 9
    iput-object v2, v1, Lcom/apple/android/music/player/e1;->d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "owner"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v4, "factory"

    .line 33
    .line 34
    invoke-static {v3, v4, v2, v3, v1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-class v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 39
    .line 40
    invoke-static {v2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 51
    .line 52
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v1, v3, v2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 61
    .line 62
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    if-eqz p1, :cond_0

    .line 66
    .line 67
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->R0:Z

    .line 74
    .line 75
    :cond_0
    new-instance p1, Lcom/apple/android/music/ttml/f;

    .line 76
    .line 77
    invoke-direct {p1}, Lcom/apple/android/music/ttml/f;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const/16 v2, -0x1f4

    .line 87
    .line 88
    invoke-virtual {p1, v2}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->suggestLineOffset(I)V

    .line 89
    .line 90
    .line 91
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;

    .line 92
    .line 93
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 94
    .line 95
    .line 96
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Y0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;

    .line 97
    .line 98
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 99
    .line 100
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->a1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 104
    .line 105
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;

    .line 106
    .line 107
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 108
    .line 109
    .line 110
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->b1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;

    .line 111
    .line 112
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;

    .line 113
    .line 114
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 115
    .line 116
    .line 117
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->c1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;

    .line 118
    .line 119
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;

    .line 120
    .line 121
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;

    .line 125
    .line 126
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;

    .line 127
    .line 128
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 129
    .line 130
    .line 131
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;

    .line 132
    .line 133
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    const v2, 0x7f050016

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    const/high16 v2, -0x1000000

    .line 145
    .line 146
    if-eqz p1, :cond_1

    .line 147
    .line 148
    filled-new-array {v1, v1, v2}, [I

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y0:[I

    .line 153
    .line 154
    new-array p1, v0, [F

    .line 155
    .line 156
    fill-array-data p1, :array_0

    .line 157
    .line 158
    .line 159
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z0:[F

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_1
    filled-new-array {v2, v1, v1}, [I

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y0:[I

    .line 167
    .line 168
    new-array p1, v0, [F

    .line 169
    .line 170
    fill-array-data p1, :array_1

    .line 171
    .line 172
    .line 173
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z0:[F

    .line 174
    .line 175
    :goto_0
    filled-new-array {v2, v2, v2}, [I

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A0:[I

    .line 180
    .line 181
    new-array p1, v0, [F

    .line 182
    .line 183
    fill-array-data p1, :array_2

    .line 184
    .line 185
    .line 186
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B0:[F

    .line 187
    .line 188
    new-instance p1, Landroid/util/SparseIntArray;

    .line 189
    .line 190
    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    .line 191
    .line 192
    .line 193
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    .line 194
    .line 195
    return-void

    .line 196
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 197
    .line 198
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 199
    .line 200
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw p0

    .line 204
    nop

    :array_0
    .array-data 4
        0x0
        0x3f7d70a4    # 0.99f
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3c23d70a    # 0.01f
        0x3f800000    # 1.0f
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x7

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x1

    .line 8
    const-wide/16 v6, 0x1

    .line 9
    .line 10
    sget-object v8, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-virtual {v0, v6, v7, v8}, Landroidx/fragment/app/o;->postponeEnterTransition(JLjava/util/concurrent/TimeUnit;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 16
    .line 17
    .line 18
    move-result-object v11

    .line 19
    new-instance v14, LO4/A;

    .line 20
    .line 21
    const/4 v6, 0x4

    .line 22
    invoke-direct {v14, v0, v6}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    const-string v7, "owner"

    .line 26
    .line 27
    invoke-static {v11, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v10, Lkotlin/jvm/internal/F;

    .line 31
    .line 32
    invoke-direct {v10}, Lkotlin/jvm/internal/F;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v9, Lcom/apple/android/music/utils/W0;

    .line 36
    .line 37
    const-wide/16 v12, 0x12c

    .line 38
    .line 39
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/utils/W0;-><init>(Lkotlin/jvm/internal/F;Landroidx/lifecycle/C;JLoi/a;)V

    .line 40
    .line 41
    .line 42
    iput-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n1:Lcom/apple/android/music/utils/W0;

    .line 43
    .line 44
    iput-boolean v5, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 45
    .line 46
    const/4 v7, -0x1

    .line 47
    iput v7, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G0:I

    .line 48
    .line 49
    iput v7, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->H0:I

    .line 50
    .line 51
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 52
    .line 53
    invoke-virtual {v7, v5}, Landroidx/databinding/i;->k(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v8, Lcom/apple/android/music/player/V0;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 63
    .line 64
    new-instance v11, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;

    .line 65
    .line 66
    invoke-direct {v11, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {v8, v9, v10, v11}, Lcom/apple/android/music/player/V0;-><init>(Landroid/content/Context;Lcom/apple/android/music/player/e1;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;)V

    .line 70
    .line 71
    .line 72
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o0:Lcom/apple/android/music/player/V0;

    .line 73
    .line 74
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 75
    .line 76
    new-instance v12, Lcom/apple/android/music/player/A;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v13

    .line 82
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 83
    .line 84
    invoke-virtual {v8}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLiveWordHighlightProperties()Landroidx/lifecycle/H;

    .line 85
    .line 86
    .line 87
    move-result-object v14

    .line 88
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 89
    .line 90
    .line 91
    move-result-object v15

    .line 92
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 93
    .line 94
    new-instance v9, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$t;

    .line 95
    .line 96
    invoke-direct {v9, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$t;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 97
    .line 98
    .line 99
    move-object/from16 v16, v8

    .line 100
    .line 101
    move-object/from16 v17, v9

    .line 102
    .line 103
    invoke-direct/range {v12 .. v17}, Lcom/apple/android/music/player/A;-><init>(Landroid/content/Context;Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lcom/apple/android/music/player/e1;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$t;)V

    .line 104
    .line 105
    .line 106
    iput-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 107
    .line 108
    new-instance v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 109
    .line 110
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    invoke-direct {v8, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 114
    .line 115
    .line 116
    iput-boolean v5, v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;->h0:Z

    .line 117
    .line 118
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 119
    .line 120
    new-instance v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;

    .line 121
    .line 122
    invoke-direct {v8}, Landroidx/recyclerview/widget/RecyclerView$m;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->s0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;

    .line 126
    .line 127
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->E0:Landroidx/databinding/j;

    .line 128
    .line 129
    iget-object v10, v9, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 130
    .line 131
    iput-object v10, v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 132
    .line 133
    new-instance v8, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 134
    .line 135
    invoke-direct {v8, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 136
    .line 137
    .line 138
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 139
    .line 140
    sget-object v10, Lcom/apple/android/music/utils/G;->i:Landroid/view/animation/PathInterpolator;

    .line 141
    .line 142
    sput-object v10, Lmc/y;->w:Landroid/view/animation/PathInterpolator;

    .line 143
    .line 144
    sput-object v10, Lmc/y;->x:Landroid/view/animation/PathInterpolator;

    .line 145
    .line 146
    const/16 v10, 0x19

    .line 147
    .line 148
    sput v10, Lmc/y;->y:I

    .line 149
    .line 150
    const-wide/16 v10, 0x2ee

    .line 151
    .line 152
    iput-wide v10, v8, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    .line 153
    .line 154
    iget-object v8, v8, Lmc/y;->s:Landroid/util/SparseIntArray;

    .line 155
    .line 156
    const/16 v10, 0x3e8

    .line 157
    .line 158
    const v11, 0x7f0a0733

    .line 159
    .line 160
    .line 161
    invoke-virtual {v8, v11, v10}, Landroid/util/SparseIntArray;->put(II)V

    .line 162
    .line 163
    .line 164
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 165
    .line 166
    iget-object v8, v8, Lmc/y;->t:Landroid/util/SparseArray;

    .line 167
    .line 168
    const/high16 v10, 0x3f800000    # 1.0f

    .line 169
    .line 170
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-virtual {v8, v11, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    new-instance v8, Lcom/apple/android/music/player/E0;

    .line 178
    .line 179
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 180
    .line 181
    const/4 v11, 0x0

    .line 182
    invoke-direct {v8, v11, v10}, Lcom/apple/android/music/player/E0;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/player/e1;)V

    .line 183
    .line 184
    .line 185
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m0:Lcom/apple/android/music/player/E0;

    .line 186
    .line 187
    const v10, 0x7f0d0250

    .line 188
    .line 189
    .line 190
    move-object/from16 v12, p1

    .line 191
    .line 192
    move-object/from16 v13, p2

    .line 193
    .line 194
    invoke-static {v12, v10, v13, v4, v8}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    check-cast v8, Lq8/X4;

    .line 199
    .line 200
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 201
    .line 202
    iget-object v8, v8, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 203
    .line 204
    new-instance v10, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$a;

    .line 205
    .line 206
    invoke-direct {v10, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$a;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v8, v10}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnResourceAction(Lcom/apple/android/music/player/PlayerTransitionImageView$b;)V

    .line 210
    .line 211
    .line 212
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 213
    .line 214
    iget-object v8, v8, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 215
    .line 216
    new-instance v10, LI3/J;

    .line 217
    .line 218
    invoke-direct {v10, v0, v6}, LI3/J;-><init>(Ljava/lang/Object;I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v8, v10}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnLoadFailedAction(Lcom/apple/android/music/player/PlayerTransitionImageView$a;)V

    .line 222
    .line 223
    .line 224
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 225
    .line 226
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 227
    .line 228
    invoke-virtual {v8, v10}, Lq8/X4;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 229
    .line 230
    .line 231
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 232
    .line 233
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 234
    .line 235
    invoke-virtual {v8, v10}, Lq8/X4;->q0(Lcom/apple/android/music/player/e1;)V

    .line 236
    .line 237
    .line 238
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 239
    .line 240
    iget-object v8, v8, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 241
    .line 242
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 243
    .line 244
    invoke-virtual {v8, v10}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 245
    .line 246
    .line 247
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 248
    .line 249
    iget-object v8, v8, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 250
    .line 251
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 252
    .line 253
    invoke-virtual {v8, v10}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 254
    .line 255
    .line 256
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 257
    .line 258
    iget-object v8, v8, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 259
    .line 260
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 261
    .line 262
    invoke-virtual {v8, v10}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$k;)V

    .line 263
    .line 264
    .line 265
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 266
    .line 267
    iget-object v8, v8, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 268
    .line 269
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->s0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;

    .line 270
    .line 271
    invoke-virtual {v8, v10}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 272
    .line 273
    .line 274
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 275
    .line 276
    iget-object v8, v8, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 277
    .line 278
    invoke-virtual {v8, v5}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 279
    .line 280
    .line 281
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 282
    .line 283
    iget-object v8, v8, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 284
    .line 285
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 286
    .line 287
    if-eqz v10, :cond_0

    .line 288
    .line 289
    move v10, v5

    .line 290
    goto :goto_0

    .line 291
    :cond_0
    move v10, v4

    .line 292
    :goto_0
    invoke-virtual {v8, v10}, Landroid/view/View;->setEnabled(Z)V

    .line 293
    .line 294
    .line 295
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 296
    .line 297
    iget-object v8, v8, Lq8/X4;->i0:Lq8/t2;

    .line 298
    .line 299
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 300
    .line 301
    invoke-virtual {v8, v10}, Lq8/t2;->r0(Ljava/lang/Boolean;)V

    .line 302
    .line 303
    .line 304
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 305
    .line 306
    iget-object v8, v8, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 307
    .line 308
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    invoke-virtual {v8, v10}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->setLifecycleOwner(Landroidx/lifecycle/C;)V

    .line 313
    .line 314
    .line 315
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 316
    .line 317
    iget-object v8, v8, Lq8/X4;->i0:Lq8/t2;

    .line 318
    .line 319
    iget-object v8, v8, Lq8/t2;->h0:Lq8/pb;

    .line 320
    .line 321
    iget-object v8, v8, Lq8/pb;->b0:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 322
    .line 323
    new-instance v10, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$b;

    .line 324
    .line 325
    invoke-direct {v10, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$b;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 326
    .line 327
    .line 328
    invoke-static {v8, v10}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 329
    .line 330
    .line 331
    invoke-static {}, Lja/u0;->f()Z

    .line 332
    .line 333
    .line 334
    move-result v8

    .line 335
    if-eqz v8, :cond_1

    .line 336
    .line 337
    goto :goto_1

    .line 338
    :cond_1
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 339
    .line 340
    iget-object v8, v8, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 341
    .line 342
    new-instance v10, LVi/G;

    .line 343
    .line 344
    invoke-direct {v10, v0, v5}, LVi/G;-><init>(Ljava/lang/Object;I)V

    .line 345
    .line 346
    .line 347
    invoke-static {v8, v10}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 348
    .line 349
    .line 350
    :goto_1
    invoke-static {}, Lja/i0;->d()Z

    .line 351
    .line 352
    .line 353
    move-result v8

    .line 354
    if-eqz v8, :cond_2

    .line 355
    .line 356
    goto :goto_2

    .line 357
    :cond_2
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 358
    .line 359
    iget-object v8, v8, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 360
    .line 361
    new-instance v10, LVi/H;

    .line 362
    .line 363
    invoke-direct {v10, v0, v5}, LVi/H;-><init>(Ljava/lang/Object;I)V

    .line 364
    .line 365
    .line 366
    invoke-static {v8, v10}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 367
    .line 368
    .line 369
    :goto_2
    new-instance v8, Landroid/graphics/Paint;

    .line 370
    .line 371
    invoke-direct {v8, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 372
    .line 373
    .line 374
    new-instance v10, Landroid/graphics/PorterDuffXfermode;

    .line 375
    .line 376
    sget-object v12, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 377
    .line 378
    invoke-direct {v10, v12}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v8, v10}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 382
    .line 383
    .line 384
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 385
    .line 386
    iget-object v10, v10, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 387
    .line 388
    invoke-virtual {v10, v8}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->setCanvasLayerPaint(Landroid/graphics/Paint;)V

    .line 389
    .line 390
    .line 391
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 392
    .line 393
    iget-object v10, v8, Lq8/X4;->l0:Landroid/widget/LinearLayout;

    .line 394
    .line 395
    iget-object v12, v8, Lq8/X4;->i0:Lq8/t2;

    .line 396
    .line 397
    iget-object v12, v12, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 398
    .line 399
    iget-object v13, v8, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 400
    .line 401
    iget-object v14, v8, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 402
    .line 403
    iget-object v15, v8, Lq8/X4;->a0:Landroid/widget/ImageView;

    .line 404
    .line 405
    move/from16 p3, v4

    .line 406
    .line 407
    iget-object v4, v8, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 408
    .line 409
    iget-object v8, v8, Lq8/X4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 410
    .line 411
    move/from16 v16, v6

    .line 412
    .line 413
    new-array v6, v3, [Landroid/view/View;

    .line 414
    .line 415
    aput-object v10, v6, p3

    .line 416
    .line 417
    aput-object v15, v6, v5

    .line 418
    .line 419
    aput-object v4, v6, v2

    .line 420
    .line 421
    aput-object v12, v6, v1

    .line 422
    .line 423
    aput-object v8, v6, v16

    .line 424
    .line 425
    const/4 v4, 0x5

    .line 426
    aput-object v13, v6, v4

    .line 427
    .line 428
    const/4 v4, 0x6

    .line 429
    aput-object v14, v6, v4

    .line 430
    .line 431
    iput-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->N0:[Landroid/view/View;

    .line 432
    .line 433
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 438
    .line 439
    iget-object v6, v6, Lq8/X4;->i0:Lq8/t2;

    .line 440
    .line 441
    iget-object v6, v6, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 442
    .line 443
    invoke-virtual {v6, v5}, Landroid/widget/ImageView;->setSelected(Z)V

    .line 444
    .line 445
    .line 446
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 447
    .line 448
    iget-object v8, v6, Lq8/X4;->m0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 449
    .line 450
    iget-object v6, v6, Lq8/X4;->q0:Landroid/view/TextureView;

    .line 451
    .line 452
    new-array v10, v2, [Landroid/view/View;

    .line 453
    .line 454
    aput-object v8, v10, p3

    .line 455
    .line 456
    aput-object v6, v10, v5

    .line 457
    .line 458
    move/from16 v6, p3

    .line 459
    .line 460
    :goto_3
    if-ge v6, v2, :cond_3

    .line 461
    .line 462
    aget-object v8, v10, v6

    .line 463
    .line 464
    invoke-virtual {v8, v5}, Landroid/view/View;->setClipToOutline(Z)V

    .line 465
    .line 466
    .line 467
    new-instance v12, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$c;

    .line 468
    .line 469
    invoke-direct {v12, v4}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$c;-><init>(Landroid/content/res/Resources;)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v8, v12}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 473
    .line 474
    .line 475
    add-int/2addr v6, v5

    .line 476
    goto :goto_3

    .line 477
    :cond_3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 478
    .line 479
    .line 480
    move-result-object v2

    .line 481
    const v4, 0x7f0603d2

    .line 482
    .line 483
    .line 484
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 485
    .line 486
    .line 487
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/m;->w1()V

    .line 488
    .line 489
    .line 490
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 491
    .line 492
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    .line 493
    .line 494
    .line 495
    move-result-object v2

    .line 496
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    new-instance v5, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$14;

    .line 501
    .line 502
    invoke-direct {v5, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$14;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v2, v4, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 506
    .line 507
    .line 508
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 509
    .line 510
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLiveShareLyricsLifetime()Landroidx/lifecycle/H;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 515
    .line 516
    .line 517
    move-result-object v4

    .line 518
    new-instance v5, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 519
    .line 520
    new-instance v6, LS/M0;

    .line 521
    .line 522
    const/16 v8, 0xb

    .line 523
    .line 524
    invoke-direct {v6, v0, v8}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 525
    .line 526
    .line 527
    invoke-direct {v5, v6}, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;-><init>(Loi/l;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v2, v4, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 531
    .line 532
    .line 533
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 534
    .line 535
    iget-object v2, v2, Lq8/X4;->i0:Lq8/t2;

    .line 536
    .line 537
    iget-object v4, v2, Lq8/t2;->j0:Landroid/widget/ImageView;

    .line 538
    .line 539
    iget-object v5, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 540
    .line 541
    new-instance v6, Lcom/apple/android/music/player/fragment/k;

    .line 542
    .line 543
    iget-object v8, v2, Lq8/t2;->e0:Landroid/widget/ImageView;

    .line 544
    .line 545
    iget-object v2, v2, Lq8/t2;->X:Landroid/widget/ImageView;

    .line 546
    .line 547
    invoke-direct {v6, v0, v8, v4, v2}, Lcom/apple/android/music/player/fragment/k;-><init>(Lcom/apple/android/music/player/fragment/m;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v5, v6}, Landroidx/databinding/a;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 551
    .line 552
    .line 553
    new-instance v2, Lcom/apple/android/music/player/fragment/F;

    .line 554
    .line 555
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/fragment/F;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v9, v2}, Landroidx/databinding/a;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 559
    .line 560
    .line 561
    new-instance v2, Lcom/apple/android/music/player/fragment/G;

    .line 562
    .line 563
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/fragment/G;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v7, v2}, Landroidx/databinding/a;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 567
    .line 568
    .line 569
    new-instance v2, Lcom/apple/android/music/player/fragment/H;

    .line 570
    .line 571
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/fragment/H;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 572
    .line 573
    .line 574
    iput-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->W0:Lcom/apple/android/music/player/fragment/H;

    .line 575
    .line 576
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 577
    .line 578
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 579
    .line 580
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->W0:Lcom/apple/android/music/player/fragment/H;

    .line 585
    .line 586
    invoke-virtual {v2, v4}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 587
    .line 588
    .line 589
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 590
    .line 591
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 592
    .line 593
    new-instance v4, Lcom/apple/android/music/player/fragment/J;

    .line 594
    .line 595
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/J;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v2, v4}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 599
    .line 600
    .line 601
    new-instance v2, Lcom/apple/android/music/player/fragment/K;

    .line 602
    .line 603
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/fragment/K;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 604
    .line 605
    .line 606
    iput-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->X0:Lcom/apple/android/music/player/fragment/K;

    .line 607
    .line 608
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o0:Lcom/apple/android/music/player/V0;

    .line 609
    .line 610
    iput-object v2, v4, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 611
    .line 612
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->p0:Lcom/apple/android/music/player/A;

    .line 613
    .line 614
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 615
    .line 616
    .line 617
    iput-object v2, v4, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 618
    .line 619
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 620
    .line 621
    iget-object v2, v2, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 622
    .line 623
    new-instance v4, Lcom/apple/android/music/player/fragment/L;

    .line 624
    .line 625
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/L;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v2, v4}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 629
    .line 630
    .line 631
    new-instance v2, Lcom/apple/android/music/player/fragment/M;

    .line 632
    .line 633
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/fragment/M;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 634
    .line 635
    .line 636
    iput-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->t0:Lcom/apple/android/music/player/fragment/M;

    .line 637
    .line 638
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 639
    .line 640
    iget-object v4, v4, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 641
    .line 642
    invoke-virtual {v4, v2}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getEnterTransition()Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v2

    .line 649
    check-cast v2, Lv5/p;

    .line 650
    .line 651
    if-eqz v2, :cond_4

    .line 652
    .line 653
    new-instance v4, Lcom/apple/android/music/player/fragment/N;

    .line 654
    .line 655
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/N;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 656
    .line 657
    .line 658
    invoke-virtual {v2, v4}, Lv5/p;->a(Lv5/p$d;)V

    .line 659
    .line 660
    .line 661
    :cond_4
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getSharedElementEnterTransition()Ljava/lang/Object;

    .line 662
    .line 663
    .line 664
    move-result-object v2

    .line 665
    check-cast v2, Lv5/p;

    .line 666
    .line 667
    if-eqz v2, :cond_5

    .line 668
    .line 669
    new-instance v4, Lcom/apple/android/music/player/fragment/O;

    .line 670
    .line 671
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/O;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v2, v4}, Lv5/p;->a(Lv5/p$d;)V

    .line 675
    .line 676
    .line 677
    :cond_5
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 678
    .line 679
    iget-object v2, v2, Lq8/X4;->e0:Lcom/google/android/material/card/MaterialCardView;

    .line 680
    .line 681
    new-instance v4, Lcom/apple/android/music/player/fragment/P;

    .line 682
    .line 683
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/P;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 687
    .line 688
    .line 689
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 690
    .line 691
    new-instance v4, Lcom/apple/android/music/player/fragment/Q;

    .line 692
    .line 693
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/Q;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 694
    .line 695
    .line 696
    iput-object v4, v2, Lcom/apple/android/music/player/e1;->Y:Lcom/apple/android/music/player/fragment/Q;

    .line 697
    .line 698
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 699
    .line 700
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLiveLyricsDeeplink()Landroidx/lifecycle/H;

    .line 701
    .line 702
    .line 703
    move-result-object v2

    .line 704
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 705
    .line 706
    .line 707
    move-result-object v4

    .line 708
    new-instance v5, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 709
    .line 710
    new-instance v6, LO4/D;

    .line 711
    .line 712
    invoke-direct {v6, v0, v3}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 713
    .line 714
    .line 715
    invoke-direct {v5, v6}, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;-><init>(Loi/l;)V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v2, v4, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 719
    .line 720
    .line 721
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 722
    .line 723
    iget-object v2, v2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 724
    .line 725
    new-instance v3, Lcom/apple/android/music/player/fragment/T;

    .line 726
    .line 727
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/T;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v2, v3}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 731
    .line 732
    .line 733
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 734
    .line 735
    iget-object v2, v2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 736
    .line 737
    new-instance v3, Lcom/apple/android/music/player/fragment/U;

    .line 738
    .line 739
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/U;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->setOnTouchStateListener(Lcom/apple/android/music/common/views/VocalAttenuationControl$c;)V

    .line 743
    .line 744
    .line 745
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 746
    .line 747
    iget-object v2, v2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 748
    .line 749
    new-instance v3, Lcom/apple/android/music/player/fragment/V;

    .line 750
    .line 751
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/V;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 752
    .line 753
    .line 754
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->setOnStateTransitionListener(Lcom/apple/android/music/common/views/VocalAttenuationControl$b;)V

    .line 755
    .line 756
    .line 757
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 758
    .line 759
    iget-object v2, v2, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 760
    .line 761
    new-instance v3, Lcom/apple/android/music/player/fragment/W;

    .line 762
    .line 763
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 764
    .line 765
    .line 766
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->setOnSliderChangedListener(Lcom/apple/android/music/common/views/VocalAttenuationControl$a;)V

    .line 767
    .line 768
    .line 769
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 770
    .line 771
    iget-object v2, v2, Lq8/X4;->s0:Landroid/view/View;

    .line 772
    .line 773
    new-instance v3, Lcom/apple/android/music/player/fragment/X;

    .line 774
    .line 775
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/X;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 776
    .line 777
    .line 778
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 779
    .line 780
    .line 781
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 782
    .line 783
    iget-object v2, v2, Lq8/X4;->p0:Lq8/T0;

    .line 784
    .line 785
    iget-object v2, v2, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 786
    .line 787
    new-instance v3, Lcom/apple/android/music/player/fragment/Y;

    .line 788
    .line 789
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/Y;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 790
    .line 791
    .line 792
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 793
    .line 794
    .line 795
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 796
    .line 797
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationOrPronunciationSelectedLiveResult()Landroidx/lifecycle/MediatorLiveData;

    .line 798
    .line 799
    .line 800
    move-result-object v2

    .line 801
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 802
    .line 803
    .line 804
    move-result-object v3

    .line 805
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$35;

    .line 806
    .line 807
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$35;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 808
    .line 809
    .line 810
    invoke-virtual {v2, v3, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 811
    .line 812
    .line 813
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 814
    .line 815
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 816
    .line 817
    .line 818
    move-result-object v2

    .line 819
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 820
    .line 821
    .line 822
    move-result-object v3

    .line 823
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$36;

    .line 824
    .line 825
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$36;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v2, v3, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 829
    .line 830
    .line 831
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 832
    .line 833
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 834
    .line 835
    .line 836
    move-result-object v2

    .line 837
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 838
    .line 839
    .line 840
    move-result-object v3

    .line 841
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;

    .line 842
    .line 843
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 844
    .line 845
    .line 846
    invoke-virtual {v2, v3, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 847
    .line 848
    .line 849
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 850
    .line 851
    iget-object v2, v2, Lq8/X4;->o0:Landroid/widget/ImageView;

    .line 852
    .line 853
    new-instance v3, Lcom/apple/android/music/player/fragment/Z;

    .line 854
    .line 855
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/Z;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 859
    .line 860
    .line 861
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 862
    .line 863
    iget-object v2, v2, Lq8/X4;->n0:Lq8/T0;

    .line 864
    .line 865
    iget-object v2, v2, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 866
    .line 867
    new-instance v3, Lcom/apple/android/music/player/fragment/a0;

    .line 868
    .line 869
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/a0;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 870
    .line 871
    .line 872
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 873
    .line 874
    .line 875
    invoke-static {}, Lja/i0;->i()LQj/b0;

    .line 876
    .line 877
    .line 878
    move-result-object v2

    .line 879
    invoke-static {v2, v11, v1}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 880
    .line 881
    .line 882
    move-result-object v1

    .line 883
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 884
    .line 885
    .line 886
    move-result-object v2

    .line 887
    new-instance v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$40;

    .line 888
    .line 889
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$40;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 893
    .line 894
    .line 895
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 896
    .line 897
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 898
    .line 899
    return-object v0
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/apple/android/music/ttml/f;->b:Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    iput-object v1, v0, Lcom/apple/android/music/ttml/f;->b:Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 15
    .line 16
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->a1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->b1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->c1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;

    .line 25
    .line 26
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 29
    .line 30
    return-void
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/m;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->t0:Lcom/apple/android/music/player/fragment/M;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget-object v2, v2, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->k0(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->t0:Lcom/apple/android/music/player/fragment/M;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->W0:Lcom/apple/android/music/player/fragment/H;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 25
    .line 26
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->W0:Lcom/apple/android/music/player/fragment/H;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->removeOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/util/SparseIntArray;->clear()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, v2}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLiveShareLyricsLifetime()Landroidx/lifecycle/H;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v0, v2}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLiveLyricsDeeplink()Landroidx/lifecycle/H;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0, v2}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v0, v2}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v0, v2}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationOrPronunciationSelectedLiveResult()Landroidx/lifecycle/MediatorLiveData;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v0, v2}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, Lja/i0;->i()LQj/b0;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const/4 v2, 0x3

    .line 125
    invoke-static {v0, v1, v2}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public final onHiddenChanged(Z)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 8
    .line 9
    :cond_0
    const/4 v1, 0x3

    .line 10
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    xor-int/lit8 v2, p1, 0x1

    .line 17
    .line 18
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 19
    .line 20
    invoke-virtual {v3, v2}, Landroidx/databinding/i;->k(Z)V

    .line 21
    .line 22
    .line 23
    :cond_1
    xor-int/lit8 v2, p1, 0x1

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v2(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->j2()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->k2(Z)V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 44
    .line 45
    iget-object p0, p0, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    .line 47
    xor-int/2addr p1, v0

    .line 48
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/m;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n2()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v2(Z)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroidx/databinding/i;->k(Z)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/m;->onResume()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v2(Z)V

    .line 6
    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Landroidx/databinding/i;->k(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->R0:Z

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->P0:Z

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Q0:Z

    .line 31
    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 35
    .line 36
    new-instance v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$d;

    .line 37
    .line 38
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$d;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->j2()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->k2(Z)V

    .line 62
    .line 63
    .line 64
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    new-array v2, v1, [I

    .line 69
    .line 70
    invoke-virtual {p0, v1, v2}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    iget v1, v1, Lcom/apple/android/music/player/Y0;->d:I

    .line 78
    .line 79
    if-ne v1, v0, :cond_3

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 82
    .line 83
    .line 84
    :cond_3
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 5
    .line 6
    iget-boolean p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->R0:Z

    .line 7
    .line 8
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p2(Landroid/view/View;)Landroid/os/Bundle;
    .locals 5

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v1, Landroid/graphics/Rect;

    .line 17
    .line 18
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 22
    .line 23
    .line 24
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 27
    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    iget-object v2, v2, Lq8/Z4;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :goto_0
    invoke-virtual {v2, p1, v1}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    iget p1, v1, Landroid/graphics/Rect;->top:I

    .line 41
    .line 42
    iget v2, v1, Landroid/graphics/Rect;->left:I

    .line 43
    .line 44
    iget v3, v1, Landroid/graphics/Rect;->right:I

    .line 45
    .line 46
    sub-int/2addr v3, v2

    .line 47
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 48
    .line 49
    sub-int/2addr v1, p1

    .line 50
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 51
    .line 52
    invoke-static {v3, v1, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    new-instance v3, Landroid/graphics/Canvas;

    .line 57
    .line 58
    invoke-direct {v3, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 59
    .line 60
    .line 61
    neg-int v2, v2

    .line 62
    int-to-float v2, v2

    .line 63
    neg-int p1, p1

    .line 64
    int-to-float p1, p1

    .line 65
    invoke-virtual {v3, v2, p1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 69
    .line 70
    iget-object p0, p0, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 71
    .line 72
    invoke-virtual {p0, v3}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 73
    .line 74
    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    new-instance p0, Ljava/io/ByteArrayOutputStream;

    .line 78
    .line 79
    invoke-direct {p0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 80
    .line 81
    .line 82
    sget-object p1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 83
    .line 84
    const/16 v2, 0x64

    .line 85
    .line 86
    invoke-virtual {v1, p1, v2, p0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 87
    .line 88
    .line 89
    sget-object p1, Lcom/apple/android/music/utils/G;->v:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v0, p1, p0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 96
    .line 97
    .line 98
    :cond_1
    return-object v0
.end method

.method public final q1()LN8/e;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)LN8/e;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, LN8/e;

    .line 15
    .line 16
    new-instance v0, LN8/b;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    const-string v2, ""

    .line 23
    .line 24
    invoke-direct {p0, v2, v2, v1, v0}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public final q2()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_2

    .line 9
    :cond_0
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {v2}, Lgc/d;->c(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v2, 0x1

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    invoke-interface {v3}, Lcom/apple/android/music/model/PlaybackItem;->hasOfflineLyrics()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v3, v1

    .line 37
    :goto_0
    if-eqz v3, :cond_2

    .line 38
    .line 39
    move v3, v2

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move v3, v1

    .line 42
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 43
    .line 44
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->i(Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    if-nez v3, :cond_3

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    :cond_3
    return v2

    .line 55
    :cond_4
    :goto_2
    return v1
.end method

.method public final r1(Landroid/os/Message;)Landroid/util/SparseArray;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Message;",
            ")",
            "Landroid/util/SparseArray<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->r1(Landroid/os/Message;)Landroid/util/SparseArray;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$h;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$h;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f0a0778

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$i;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$i;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 19
    .line 20
    .line 21
    const v1, 0x7f0a077a

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$j;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$j;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V

    .line 30
    .line 31
    .line 32
    const p0, 0x7f0a0777

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p0, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object p1
.end method

.method public final r2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)LN8/e;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    invoke-static {v1, p1, v2}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v0

    .line 14
    :goto_0
    invoke-static {}, Lja/i0;->b()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x2

    .line 19
    if-eq v2, v3, :cond_2

    .line 20
    .line 21
    if-ne v2, v0, :cond_1

    .line 22
    .line 23
    invoke-static {}, Lja/u0;->g()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :cond_2
    :goto_1
    if-eqz v1, :cond_3

    .line 32
    .line 33
    const-string v0, "LyricsStatic"

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    sget-object v3, LDk/a;->Word:LDk/a;

    .line 41
    .line 42
    if-ne v2, v3, :cond_4

    .line 43
    .line 44
    if-eqz v0, :cond_4

    .line 45
    .line 46
    const-string v0, "LyricsSyllable"

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_4
    const-string v0, "LyricsTimeSync"

    .line 50
    .line 51
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, LM9/p;->j(Landroid/content/Context;)Landroidx/fragment/app/o;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    instance-of v2, p0, LN8/q;

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    check-cast p0, LN8/q;

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_5
    const/4 p0, 0x0

    .line 67
    :goto_3
    if-nez p0, :cond_6

    .line 68
    .line 69
    new-instance p0, LN8/b;

    .line 70
    .line 71
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 72
    .line 73
    .line 74
    :cond_6
    new-instance v2, LN8/e;

    .line 75
    .line 76
    if-eqz p1, :cond_7

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    :goto_4
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v2, v0, p1, v1, p0}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 92
    .line 93
    .line 94
    return-object v2
.end method

.method public final s1()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/X4;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 4
    .line 5
    return-object p0
.end method

.method public final s2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 2
    .line 3
    const v1, 0x7f0a0777

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->U0:Z

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->V0:Ljava/util/LinkedList;

    .line 13
    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Runnable;

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public final t1()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/X4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 4
    .line 5
    return-object p0
.end method

.method public final t2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getPronunciationLanguages()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lcom/apple/android/music/playback/util/LocaleUtil;->matchToSystemLyricsScript(Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    move p1, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move p1, v1

    .line 28
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    return v0

    .line 49
    :cond_1
    return v1
.end method

.method public final u1()Landroid/view/TextureView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, v0, Lq8/X4;->q0:Landroid/view/TextureView;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final u2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1, v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->hasTranslation(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    move p1, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move p1, v0

    .line 30
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    return v1

    .line 51
    :cond_1
    return v0
.end method

.method public final v2(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lcom/apple/android/music/player/Y0;->d:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0, p1}, Lcom/apple/android/music/player/L0;->R(Landroidx/fragment/app/t;Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final w2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    const-wide/16 v3, -0x1

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-interface {v2}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    :try_start_0
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 17
    .line 18
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v6
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-wide v6, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-wide v6, v3

    .line 30
    move v2, v5

    .line 31
    :goto_0
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 38
    .line 39
    .line 40
    move-result-wide v8

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-wide v8, v3

    .line 43
    :goto_1
    cmp-long v10, v8, v6

    .line 44
    .line 45
    if-eqz v10, :cond_2

    .line 46
    .line 47
    if-nez v2, :cond_2

    .line 48
    .line 49
    goto/16 :goto_e

    .line 50
    .line 51
    :cond_2
    cmp-long v2, v8, v3

    .line 52
    .line 53
    if-nez v2, :cond_3

    .line 54
    .line 55
    cmp-long v2, v6, v3

    .line 56
    .line 57
    if-nez v2, :cond_3

    .line 58
    .line 59
    goto/16 :goto_e

    .line 60
    .line 61
    :cond_3
    const/4 v2, 0x1

    .line 62
    iput-boolean v2, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->M0:Z

    .line 63
    .line 64
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    .line 65
    .line 66
    invoke-virtual {v8}, Landroid/util/SparseIntArray;->clear()V

    .line 67
    .line 68
    .line 69
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 70
    .line 71
    if-eqz v8, :cond_4

    .line 72
    .line 73
    invoke-virtual {v8}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    const/16 v9, -0x1f4

    .line 78
    .line 79
    invoke-virtual {v8, v9}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->suggestLineOffset(I)V

    .line 80
    .line 81
    .line 82
    :cond_4
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 83
    .line 84
    const-wide/16 v9, 0x2ee

    .line 85
    .line 86
    iput-wide v9, v8, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    .line 87
    .line 88
    const-wide/16 v8, 0x0

    .line 89
    .line 90
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 91
    .line 92
    iget-object v11, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->E0:Landroidx/databinding/j;

    .line 93
    .line 94
    const/4 v12, 0x3

    .line 95
    const/4 v13, -0x1

    .line 96
    if-eqz v1, :cond_e

    .line 97
    .line 98
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 99
    .line 100
    .line 101
    move-result-object v14

    .line 102
    if-eqz v14, :cond_e

    .line 103
    .line 104
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 123
    .line 124
    if-ne v3, v1, :cond_5

    .line 125
    .line 126
    goto/16 :goto_e

    .line 127
    .line 128
    :cond_5
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 129
    .line 130
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 131
    .line 132
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 137
    .line 138
    invoke-static {v3, v1, v4}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_6

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_6
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->C0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 146
    .line 147
    :goto_2
    iget-object v3, v11, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 148
    .line 149
    if-eq v10, v3, :cond_7

    .line 150
    .line 151
    iput-object v10, v11, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 152
    .line 153
    invoke-virtual {v11}, Landroidx/databinding/a;->notifyChange()V

    .line 154
    .line 155
    .line 156
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n2()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z2(Z)V

    .line 160
    .line 161
    .line 162
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 163
    .line 164
    invoke-interface {v3}, Lcom/apple/android/music/model/PlaybackItem;->getQueueId()J

    .line 165
    .line 166
    .line 167
    move-result-wide v3

    .line 168
    cmp-long v6, v3, v8

    .line 169
    .line 170
    if-eqz v6, :cond_8

    .line 171
    .line 172
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 173
    .line 174
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getQueueId()J

    .line 179
    .line 180
    .line 181
    move-result-wide v6

    .line 182
    cmp-long v6, v3, v6

    .line 183
    .line 184
    if-eqz v6, :cond_8

    .line 185
    .line 186
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 187
    .line 188
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 189
    .line 190
    .line 191
    move-result-object v6

    .line 192
    invoke-virtual {v6, v3, v4}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setQueueId(J)V

    .line 193
    .line 194
    .line 195
    :cond_8
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 196
    .line 197
    invoke-virtual {v0, v3, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Z)V

    .line 198
    .line 199
    .line 200
    invoke-interface {v0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    if-eqz v3, :cond_9

    .line 205
    .line 206
    invoke-virtual {v3}, LJ4/B;->g()Landroid/os/Bundle;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    const-string v6, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE"

    .line 211
    .line 212
    invoke-virtual {v4, v6, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 213
    .line 214
    .line 215
    move-result v12

    .line 216
    :cond_9
    if-eqz v12, :cond_b

    .line 217
    .line 218
    if-ne v12, v2, :cond_a

    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_a
    move v4, v5

    .line 222
    goto :goto_4

    .line 223
    :cond_b
    :goto_3
    move v4, v2

    .line 224
    :goto_4
    if-nez v1, :cond_c

    .line 225
    .line 226
    if-eqz v4, :cond_c

    .line 227
    .line 228
    goto :goto_5

    .line 229
    :cond_c
    move v2, v5

    .line 230
    :goto_5
    invoke-virtual {v0, v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D2(Z)V

    .line 231
    .line 232
    .line 233
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 234
    .line 235
    iput-boolean v4, v1, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 236
    .line 237
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 238
    .line 239
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 240
    .line 241
    .line 242
    if-eqz v3, :cond_d

    .line 243
    .line 244
    invoke-virtual {v3}, LJ4/B;->getPlaybackState()I

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y2(I)J

    .line 249
    .line 250
    .line 251
    move-result-wide v1

    .line 252
    const-wide/16 v6, 0x1b58

    .line 253
    .line 254
    cmp-long v4, v1, v6

    .line 255
    .line 256
    if-ltz v4, :cond_d

    .line 257
    .line 258
    invoke-virtual {v3}, LJ4/B;->getCurrentPosition()J

    .line 259
    .line 260
    .line 261
    move-result-wide v3

    .line 262
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 263
    .line 264
    new-instance v7, Ljava/util/LinkedList;

    .line 265
    .line 266
    invoke-direct {v7}, Ljava/util/LinkedList;-><init>()V

    .line 267
    .line 268
    .line 269
    long-to-int v1, v1

    .line 270
    new-instance v2, Landroid/util/Pair;

    .line 271
    .line 272
    sget-object v8, Lcom/apple/android/music/player/i1$a;->PLAYBACK_POSITION:Lcom/apple/android/music/player/i1$a;

    .line 273
    .line 274
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-direct {v2, v8, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    filled-new-array {v2}, [Landroid/util/Pair;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v6, v7, v1, v2}, Lcom/apple/android/music/player/i1;->P(Ljava/util/List;I[Landroid/util/Pair;)V

    .line 286
    .line 287
    .line 288
    :cond_d
    iput v13, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G0:I

    .line 289
    .line 290
    iput v13, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->H0:I

    .line 291
    .line 292
    invoke-virtual {v0, v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A2(Z)V

    .line 293
    .line 294
    .line 295
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 296
    .line 297
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)V

    .line 302
    .line 303
    .line 304
    goto/16 :goto_e

    .line 305
    .line 306
    :cond_e
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 307
    .line 308
    const/4 v14, 0x0

    .line 309
    if-eqz v1, :cond_19

    .line 310
    .line 311
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    if-eqz v1, :cond_19

    .line 316
    .line 317
    invoke-virtual {v0, v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z2(Z)V

    .line 318
    .line 319
    .line 320
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 321
    .line 322
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->customLyrics()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 327
    .line 328
    iget-object v10, v10, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 329
    .line 330
    invoke-virtual {v10}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 331
    .line 332
    .line 333
    move-result-object v10

    .line 334
    invoke-virtual {v10}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 335
    .line 336
    .line 337
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 338
    .line 339
    iget-object v10, v10, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 340
    .line 341
    invoke-virtual {v10}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 342
    .line 343
    .line 344
    move-result-object v10

    .line 345
    instance-of v11, v10, Lcom/apple/android/music/player/L;

    .line 346
    .line 347
    if-eqz v11, :cond_10

    .line 348
    .line 349
    check-cast v10, Lcom/apple/android/music/player/L;

    .line 350
    .line 351
    invoke-virtual {v10}, Lcom/apple/android/music/player/L;->d()I

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    if-lez v3, :cond_f

    .line 356
    .line 357
    move v3, v2

    .line 358
    goto :goto_6

    .line 359
    :cond_f
    move v3, v5

    .line 360
    :goto_6
    iget-wide v8, v10, Lcom/apple/android/music/player/L;->g:J

    .line 361
    .line 362
    goto :goto_9

    .line 363
    :cond_10
    new-instance v10, Lcom/apple/android/music/player/L;

    .line 364
    .line 365
    sget-object v8, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 366
    .line 367
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 368
    .line 369
    .line 370
    move-result-object v8

    .line 371
    invoke-direct {v10, v8}, Lcom/apple/android/music/player/L;-><init>(Landroid/content/Context;)V

    .line 372
    .line 373
    .line 374
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 375
    .line 376
    iget-object v8, v8, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 377
    .line 378
    invoke-virtual {v8, v10}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 379
    .line 380
    .line 381
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 382
    .line 383
    invoke-virtual {v8}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 384
    .line 385
    .line 386
    move-result-object v8

    .line 387
    if-eqz v8, :cond_11

    .line 388
    .line 389
    move v8, v2

    .line 390
    goto :goto_7

    .line 391
    :cond_11
    move v8, v5

    .line 392
    :goto_7
    if-eqz v8, :cond_12

    .line 393
    .line 394
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 395
    .line 396
    invoke-virtual {v3}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 405
    .line 406
    .line 407
    move-result-wide v3

    .line 408
    :cond_12
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 409
    .line 410
    invoke-virtual {v9}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 411
    .line 412
    .line 413
    move-result-object v9

    .line 414
    if-eqz v9, :cond_14

    .line 415
    .line 416
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 417
    .line 418
    invoke-virtual {v9}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 419
    .line 420
    .line 421
    move-result-object v9

    .line 422
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 423
    .line 424
    .line 425
    move-result-object v9

    .line 426
    if-eqz v9, :cond_14

    .line 427
    .line 428
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 429
    .line 430
    iget-object v11, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 431
    .line 432
    invoke-virtual {v11}, Lcom/apple/android/music/player/i1;->z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 433
    .line 434
    .line 435
    move-result-object v11

    .line 436
    invoke-virtual {v11}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 437
    .line 438
    .line 439
    move-result-object v11

    .line 440
    iget-object v13, v0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 441
    .line 442
    invoke-static {v9, v11, v13}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 443
    .line 444
    .line 445
    move-result v9

    .line 446
    if-eqz v9, :cond_13

    .line 447
    .line 448
    goto :goto_8

    .line 449
    :cond_13
    move v2, v5

    .line 450
    :cond_14
    :goto_8
    move-wide v15, v3

    .line 451
    move v3, v8

    .line 452
    move-wide v8, v15

    .line 453
    :goto_9
    const-string v4, ""

    .line 454
    .line 455
    if-eqz v1, :cond_15

    .line 456
    .line 457
    const/16 v11, 0xd

    .line 458
    .line 459
    const/16 v13, 0xa

    .line 460
    .line 461
    invoke-virtual {v1, v11, v13}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    goto :goto_a

    .line 466
    :cond_15
    move-object v1, v4

    .line 467
    :goto_a
    iput-object v1, v10, Lcom/apple/android/music/player/L;->e:Ljava/lang/String;

    .line 468
    .line 469
    iput-object v4, v10, Lcom/apple/android/music/player/L;->f:Ljava/lang/CharSequence;

    .line 470
    .line 471
    iput-wide v6, v10, Lcom/apple/android/music/player/L;->g:J

    .line 472
    .line 473
    invoke-virtual {v10}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o2()V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 480
    .line 481
    .line 482
    move-result v1

    .line 483
    if-nez v1, :cond_18

    .line 484
    .line 485
    invoke-virtual {v0, v12}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    if-eqz v1, :cond_18

    .line 490
    .line 491
    iget-boolean v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->O0:Z

    .line 492
    .line 493
    if-nez v1, :cond_18

    .line 494
    .line 495
    if-eqz v3, :cond_18

    .line 496
    .line 497
    invoke-interface {v0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    if-eqz v1, :cond_17

    .line 502
    .line 503
    invoke-virtual {v1}, LJ4/B;->c()Lz3/w;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    if-eqz v3, :cond_16

    .line 508
    .line 509
    iget-object v3, v3, Lz3/w;->d:Lz3/y;

    .line 510
    .line 511
    iget-object v3, v3, Lz3/y;->J:Landroid/os/Bundle;

    .line 512
    .line 513
    if-eqz v3, :cond_16

    .line 514
    .line 515
    const-string v4, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 516
    .line 517
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 518
    .line 519
    .line 520
    move-result-wide v3

    .line 521
    cmp-long v3, v8, v3

    .line 522
    .line 523
    if-nez v3, :cond_16

    .line 524
    .line 525
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 526
    .line 527
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackDuration()J

    .line 528
    .line 529
    .line 530
    move-result-wide v3

    .line 531
    :goto_b
    move-wide v8, v3

    .line 532
    goto :goto_c

    .line 533
    :cond_16
    invoke-virtual {v1}, LJ4/B;->getCurrentPosition()J

    .line 534
    .line 535
    .line 536
    move-result-wide v3

    .line 537
    goto :goto_b

    .line 538
    :cond_17
    const-wide/16 v8, 0x0

    .line 539
    .line 540
    :goto_c
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 541
    .line 542
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    .line 543
    .line 544
    .line 545
    move-result-object v1

    .line 546
    invoke-virtual {v1, v8, v9, v2}, Lcom/apple/android/music/ttml/g;->a(JZ)V

    .line 547
    .line 548
    .line 549
    :cond_18
    invoke-virtual {v0, v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D2(Z)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0, v14}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 553
    .line 554
    .line 555
    goto :goto_e

    .line 556
    :cond_19
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n2()V

    .line 557
    .line 558
    .line 559
    iget-object v1, v11, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 560
    .line 561
    if-ne v1, v10, :cond_1a

    .line 562
    .line 563
    move v1, v2

    .line 564
    goto :goto_d

    .line 565
    :cond_1a
    move v1, v5

    .line 566
    :goto_d
    invoke-virtual {v0, v14, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Z)V

    .line 567
    .line 568
    .line 569
    invoke-virtual {v0, v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z2(Z)V

    .line 570
    .line 571
    .line 572
    invoke-virtual {v0, v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->D2(Z)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v0, v14}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m2()V

    .line 579
    .line 580
    .line 581
    iput v13, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G0:I

    .line 582
    .line 583
    iput v13, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->H0:I

    .line 584
    .line 585
    invoke-virtual {v0, v5}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A2(Z)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v0, v14}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)V

    .line 589
    .line 590
    .line 591
    :goto_e
    return-void
.end method

.method public final x1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 11
    .line 12
    const v0, 0x7f0a0166

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    return v1
.end method

.method public final y1(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->y1(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroidx/databinding/i;->k(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->x2(Landroidx/fragment/app/t;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v2(Z)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final y2(I)J
    .locals 12

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 6
    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 16
    .line 17
    const v2, 0x7f0a0778

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0}, LJ4/B;->isPlaying()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, LJ4/B;->getCurrentPosition()J

    .line 33
    .line 34
    .line 35
    move-result-wide v5

    .line 36
    sget-object v1, Lcom/apple/android/music/utils/L0;->a:Ljava/util/Formatter;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 63
    .line 64
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :goto_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string v0, "com.apple.android.music.IS_REMOTE_PLAYBACK"

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_1

    .line 82
    .line 83
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 84
    .line 85
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 86
    .line 87
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->a1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 88
    .line 89
    iget-object v8, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->b1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;

    .line 90
    .line 91
    iget-object v9, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->c1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;

    .line 92
    .line 93
    iget-object v10, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;

    .line 94
    .line 95
    iget-object v11, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;

    .line 96
    .line 97
    invoke-virtual/range {v3 .. v11}, Lcom/apple/android/music/ttml/f;->c(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;)J

    .line 98
    .line 99
    .line 100
    move-result-wide v0

    .line 101
    goto :goto_1

    .line 102
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 103
    .line 104
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 105
    .line 106
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->a1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 107
    .line 108
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->b1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;

    .line 109
    .line 110
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->c1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;

    .line 111
    .line 112
    iget-object v8, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;

    .line 113
    .line 114
    iget-object v9, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e1:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;

    .line 115
    .line 116
    invoke-virtual/range {v3 .. v9}, Lcom/apple/android/music/ttml/f;->d(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$g;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$n;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$p;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$r;)J

    .line 117
    .line 118
    .line 119
    move-result-wide v0

    .line 120
    :goto_1
    const-wide/16 v3, 0x0

    .line 121
    .line 122
    cmp-long p1, v0, v3

    .line 123
    .line 124
    if-lez p1, :cond_2

    .line 125
    .line 126
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 127
    .line 128
    invoke-virtual {p1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 133
    .line 134
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 135
    .line 136
    .line 137
    :cond_2
    return-wide v0

    .line 138
    :cond_3
    const-wide/16 p0, -0x1

    .line 139
    .line 140
    return-wide p0
.end method

.method public final z1(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->z1(I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->F0:Landroidx/databinding/i;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroidx/databinding/i;->k(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v2(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->j2()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->k2(Z)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final z2(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o2()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 7
    .line 8
    iget-object p0, p0, Lq8/X4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 16
    .line 17
    iget-object p0, p0, Lq8/X4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/16 p1, 0x8

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
