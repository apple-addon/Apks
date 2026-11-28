.class public final synthetic LJ4/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LVe/g;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/j1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/j1;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lz3/D;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lz3/F$c;->onPlayerErrorChanged(Lz3/D;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/q1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/j1;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->l(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/q1;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/j1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LAa/a;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->e(LAa/a;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
