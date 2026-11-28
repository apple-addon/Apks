.class public final synthetic LJ3/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LDh/e;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/u;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ3/u;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    iget-object v2, p0, LJ3/u;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, [I

    .line 25
    .line 26
    aget v1, v2, v1

    .line 27
    .line 28
    sub-int/2addr v0, v1

    .line 29
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Lcom/apple/android/music/events/SnackBarEvent;

    .line 34
    .line 35
    sget-object v3, LW7/d$c;->ADD_TO_PLAYLIST_SONGS:LW7/d$c;

    .line 36
    .line 37
    iget-object p0, p0, LJ3/u;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v2, v3, p0, v0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    iget-object v0, p0, LJ3/u;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LJ3/b$a;

    .line 6
    .line 7
    iget-object p0, p0, LJ3/u;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, LR3/t;

    .line 10
    .line 11
    invoke-interface {p1, v0, p0}, LJ3/b;->b(LJ3/b$a;LR3/t;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/C1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, LJ3/u;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    iget-object p0, p0, LJ3/u;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->J(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
