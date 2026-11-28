.class public final Lcom/apple/android/music/player/fragment/u;
.super Lv5/s;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lv5/p;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;


# direct methods
.method public constructor <init>(Lv5/p;Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/u;->a:Lv5/p;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/u;->b:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(Lv5/p;)V
    .locals 3

    .line 1
    const-string v0, "transition"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/u;->a:Lv5/p;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lv5/p;->y(Lv5/p$d;)Lv5/p;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/u;->b:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->p0:Ljava/util/LinkedList;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    :cond_0
    :goto_0
    invoke-virtual {p1}, Ljava/util/LinkedList;->peek()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Runnable;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    new-instance v2, Lcom/apple/android/music/player/fragment/t;

    .line 42
    .line 43
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/player/fragment/t;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;Ljava/lang/Runnable;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 p1, 0x0

    .line 51
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->p0:Ljava/util/LinkedList;

    .line 52
    .line 53
    return-void
.end method
