.class public final synthetic LI3/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LZf/g;
.implements LDh/e;
.implements LVe/f;
.implements Lzh/e;
.implements Lh/b;
.implements Lcom/apple/android/music/player/PlayerTransitionImageView$a;
.implements LVe/g;
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/v;->b:Ljava/lang/Object;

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
    iget v0, p0, LI3/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->w(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/l;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 17
    .line 18
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LZ7/d;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/paging/h;->c()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)LZf/q;
    .locals 0

    .line 1
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/R1;

    .line 4
    .line 5
    check-cast p1, LJ4/u;

    .line 6
    .line 7
    invoke-static {p0, p1}, LJ4/R1;->m(LJ4/R1;LJ4/u;)LZf/v;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lh/a;

    .line 2
    .line 3
    const-string v0, "result"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 9
    .line 10
    const v0, 0x7f0a0405

    .line 11
    .line 12
    .line 13
    iget p1, p1, Lh/a;->a:I

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 20
    .line 21
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$D;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$D;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public d(LIh/e$b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/common/N;->e(Lcom/apple/android/music/common/N;LIh/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->L3(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/L;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->m(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    new-instance p1, LN0/l;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p1, v0}, LN0/l;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    invoke-static {p0, p1}, LC3/b;->j(Ljava/lang/Object;Loi/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LI/y0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LI/y0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public run()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, LI3/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->g1()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
