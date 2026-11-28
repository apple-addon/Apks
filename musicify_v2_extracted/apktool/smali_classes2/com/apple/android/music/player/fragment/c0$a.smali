.class public final Lcom/apple/android/music/player/fragment/c0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/c0;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/c0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/c0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/c0$a;->a:Lcom/apple/android/music/player/fragment/c0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/c0$a;->a:Lcom/apple/android/music/player/fragment/c0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/c0;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->f(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x2

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/c0;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 14
    .line 15
    if-ne v0, v2, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 18
    .line 19
    iget-object p0, p0, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView;->u0(I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->g1:I

    .line 26
    .line 27
    const/16 v2, 0x3e8

    .line 28
    .line 29
    if-le v0, v2, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 32
    .line 33
    new-instance v2, Ljava/util/LinkedList;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 36
    .line 37
    .line 38
    const/4 v3, -0x1

    .line 39
    new-array v4, v1, [Landroid/util/Pair;

    .line 40
    .line 41
    invoke-virtual {v0, v2, v3, v4}, Lcom/apple/android/music/player/i1;->P(Ljava/util/List;I[Landroid/util/Pair;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->E0:Landroidx/databinding/j;

    .line 47
    .line 48
    iget-object p0, p0, Landroidx/databinding/j;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 49
    .line 50
    iget p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->a:I

    .line 51
    .line 52
    invoke-virtual {v0, v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
