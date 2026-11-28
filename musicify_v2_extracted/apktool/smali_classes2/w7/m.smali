.class public final synthetic Lw7/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/m;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/m;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/String;

    .line 4
    .line 5
    const-string v0, "bgColor"

    .line 6
    .line 7
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget v0, Lw7/i0;->a:I

    .line 11
    .line 12
    iget-object v0, p0, Lw7/m;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    new-instance v1, Lw7/q0;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v1, v0, p1, p2}, Lw7/q0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lw7/m;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onFirstTrackInfoChanged(Lw7/q0;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
