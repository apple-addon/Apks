.class public final synthetic LI3/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/e1$c;
.implements LDh/e;
.implements Lcom/apple/android/music/player/PlayerTransitionImageView$a;
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/J;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LI3/J;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LI3/J;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Throwable;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$a;

    .line 11
    .line 12
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$a;->a:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void

    .line 23
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 24
    .line 25
    const-string p0, "svQueryResults"

    .line 26
    .line 27
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 31
    .line 32
    .line 33
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 34
    .line 35
    check-cast v0, Lcom/apple/android/music/AppleMusicApplication$d;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Lcom/apple/android/music/AppleMusicApplication$d;->a(Lcom/apple/android/medialibrary/results/l;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public e(LJ4/r;I)V
    .locals 2

    .line 1
    iget-object p0, p0, LI3/J;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    invoke-virtual {p0}, LJ4/e1;->x0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x6

    .line 10
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    invoke-interface {p1, p0, p2}, LJ4/r;->s3(LJ4/q;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    invoke-interface {p1, p0, p2, v0}, LJ4/r;->y2(LJ4/q;IF)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/m;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LI3/J;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->G(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LI3/s0;

    .line 6
    .line 7
    iget-object p0, p0, LI3/s0;->f:LI3/k;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onPlayerError(Lz3/D;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public run()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, LI3/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->g1()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
