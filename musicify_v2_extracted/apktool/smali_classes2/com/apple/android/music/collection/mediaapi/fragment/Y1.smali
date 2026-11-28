.class public final Lcom/apple/android/music/collection/mediaapi/fragment/Y1;
.super Landroidx/recyclerview/widget/RecyclerView$q;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$q;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(II)Z
    .locals 3

    .line 1
    const/4 p1, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    if-gez p2, :cond_0

    .line 4
    .line 5
    move p2, p1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move p2, v0

    .line 8
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget-object v1, v1, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 15
    .line 16
    const-string v2, "collapsingSearchAppBar"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->F1()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move p1, v0

    .line 31
    :goto_1
    invoke-static {v1, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->N1(Lcom/google/android/material/appbar/AppBarLayout;Z)V

    .line 32
    .line 33
    .line 34
    return v0

    .line 35
    :cond_2
    const-string p0, "mBinding"

    .line 36
    .line 37
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    throw p0
.end method
