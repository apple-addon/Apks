.class public final Lcom/apple/android/music/collection/mediaapi/controller/e;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

.field public final synthetic b:Lkotlin/jvm/internal/D;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

.field public final synthetic d:Lq8/l3;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;Lkotlin/jvm/internal/D;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lq8/l3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->b:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->d:Lq8/l3;

    .line 8
    .line 9
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/v;->d:Landroidx/recyclerview/widget/e;

    .line 4
    .line 5
    iget-object v1, v1, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->b:Lkotlin/jvm/internal/D;

    .line 12
    .line 13
    iget v3, v2, Lkotlin/jvm/internal/D;->a:I

    .line 14
    .line 15
    if-le v1, v3, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroidx/viewpager2/widget/ViewPager2;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget v2, v2, Lkotlin/jvm/internal/D;->a:I

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {v1, v2, v3}, Landroidx/viewpager2/widget/ViewPager2;->d(IZ)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final b(II)V
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->b:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iget v0, p1, Lkotlin/jvm/internal/D;->a:I

    .line 6
    .line 7
    if-lt p2, v0, :cond_1

    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroidx/viewpager2/widget/ViewPager2;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget p1, p1, Lkotlin/jvm/internal/D;->a:I

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p2, p1, v0}, Landroidx/viewpager2/widget/ViewPager2;->d(IZ)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final d(II)V
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->b:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iget v0, p1, Lkotlin/jvm/internal/D;->a:I

    .line 6
    .line 7
    if-lt p2, v0, :cond_1

    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->d:Lq8/l3;

    .line 10
    .line 11
    iget-object p2, p2, Lq8/l3;->Y:Lcom/google/android/material/tabs/TabLayout;

    .line 12
    .line 13
    const-string v0, "editplaylistArtworkTablayout"

    .line 14
    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->c:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 19
    .line 20
    invoke-static {v0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$createTabLayout(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/google/android/material/tabs/TabLayout;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroidx/viewpager2/widget/ViewPager2;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    iget p1, p1, Lkotlin/jvm/internal/D;->a:I

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p2, p1, v0}, Landroidx/viewpager2/widget/ViewPager2;->d(IZ)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/e;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method
