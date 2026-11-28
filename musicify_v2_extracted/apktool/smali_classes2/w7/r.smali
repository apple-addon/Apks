.class public final synthetic Lw7/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/lifecycle/C;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/r;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/r;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/r;->c:Landroidx/lifecycle/C;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    const-string v0, "$this$DisposableEffect"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lw7/r;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-interface {v0, v2}, LJ9/a;->k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    :cond_1
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lw7/r;->b:Ljava/lang/String;

    .line 39
    .line 40
    :cond_2
    new-instance v2, Lw7/m;

    .line 41
    .line 42
    invoke-direct {v2, v1, p1}, Lw7/m;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lw7/r;->c:Landroidx/lifecycle/C;

    .line 46
    .line 47
    invoke-static {v1, v0, p0, v2}, Ly7/O;->b(Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroidx/lifecycle/C;Loi/p;)LF7/z;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    new-instance p1, Lw7/x;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Lw7/x;-><init>(LF7/z;)V

    .line 54
    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_3
    new-instance p0, Lw7/y;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    return-object p0
.end method
