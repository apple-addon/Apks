.class public final synthetic LG4/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LD3/j$b;
.implements LC3/w$a;
.implements LDh/e;
.implements Luf/j$a;
.implements Lcom/airbnb/epoxy/e0;
.implements Lx2/q;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG4/E;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG4/E;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/view/MenuItem;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LG4/E;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LF7/p;

    .line 9
    .line 10
    invoke-virtual {p0}, LF7/p;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LG4/E;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LG4/E;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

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
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 33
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
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public b(JLC3/K;)V
    .locals 0

    .line 1
    iget-object p0, p0, LG4/E;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LG4/F;

    .line 4
    .line 5
    iget-object p0, p0, LG4/F;->b:[LZ3/M;

    .line 6
    .line 7
    invoke-static {p1, p2, p3, p0}, LZ3/f;->a(JLC3/K;[LZ3/M;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 0

    .line 1
    iget-object p0, p0, LG4/E;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/material/search/SearchView;

    .line 4
    .line 5
    invoke-static {p0, p2}, Lcom/google/android/material/search/SearchView;->e(Lcom/google/android/material/search/SearchView;Lx2/V;)V

    .line 6
    .line 7
    .line 8
    return-object p2
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/m;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LG4/E;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->D(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LG4/E;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LG4/E;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/o1$c;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/m4;->m:Lz3/y;

    .line 15
    .line 16
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaylistMetadataChanged(Lz3/y;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object p0, p0, LG4/E;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, LI3/s0;

    .line 23
    .line 24
    iget-object p0, p0, LI3/s0;->f:LI3/k;

    .line 25
    .line 26
    invoke-interface {p1, p0}, Lz3/F$c;->onPlayerErrorChanged(Lz3/D;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
