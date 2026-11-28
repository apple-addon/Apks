.class public final synthetic LI3/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$b;
.implements LJ4/e1$c;
.implements LZ7/d$a;
.implements Lzh/e;
.implements LDh/e;
.implements Lcom/apple/android/music/player/PlayerTransitionImageView$b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lz3/q;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/u;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v0, Lz3/F$b;

    .line 11
    .line 12
    invoke-direct {v0, p2}, Lz3/F$b;-><init>(Lz3/q;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->f:Landroidx/media3/exoplayer/c;

    .line 16
    .line 17
    invoke-interface {p1, p0, v0}, Lz3/F$c;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Throwable;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->d(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public b(Ljava/util/List;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Landroidx/paging/e0$c;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/paging/e0$c;->a(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d(LIh/e$b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/common/N;->a(Lcom/apple/android/music/common/N;LIh/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->B3(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object p0, p0, LI3/u;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, -0x1

    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1, v0, v0}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    iget-object v0, v0, Lq8/oa;->Z:Lq8/d8;

    .line 40
    .line 41
    iget-object v0, v0, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 42
    .line 43
    new-instance v1, Lcom/apple/android/music/player/fragment/q;

    .line 44
    .line 45
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/player/fragment/q;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 53
    .line 54
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    throw p0

    .line 59
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->g1()V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
.end method
