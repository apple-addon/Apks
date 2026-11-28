.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$e$a;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 p2, 0x1

    .line 2
    check-cast p1, Ljava/lang/Boolean;

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$e$a;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x0

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, p2, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->populateCoversData$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-interface {p1, v0}, LJ9/a;->k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    new-instance v0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 46
    .line 47
    invoke-direct {v0, p1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 48
    .line 49
    .line 50
    sget-object v1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    new-instance v3, LY9/h;

    .line 64
    .line 65
    invoke-direct {v3, p1, p2, p0}, LY9/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0;

    .line 69
    .line 70
    invoke-direct {p0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 77
    .line 78
    .line 79
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0
.end method
