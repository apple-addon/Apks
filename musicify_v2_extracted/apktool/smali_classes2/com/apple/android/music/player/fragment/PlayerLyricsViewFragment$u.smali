.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;
.super Lmc/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic z:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;->z:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lmc/y;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Landroidx/recyclerview/widget/RecyclerView$D;Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$D;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final i(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/player/i1$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/player/i1$b;

    .line 6
    .line 7
    iget-object p0, p1, Lcom/apple/android/music/player/i1$b;->y:Ljava/util/LinkedHashSet;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final p(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;->z:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/i1;->G(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lcom/apple/android/music/player/A$a;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/music/player/A$a;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    instance-of p1, p1, Lq8/m9;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->M0:Z

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;->z:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/i1;->I(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final r(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;->z:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/i1;->M(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;->z:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/i1;->N(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
