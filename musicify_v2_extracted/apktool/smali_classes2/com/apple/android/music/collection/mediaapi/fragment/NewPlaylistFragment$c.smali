.class public final Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lde/f;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;->b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 2
    .line 3
    const/16 p1, 0xa

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lde/f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final X0(Lcom/airbnb/epoxy/w;)Z
    .locals 0

    .line 1
    check-cast p1, Lq7/f;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;->b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public final Z0(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p4, Lq7/f;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;->b:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getPlaylistPageController$p(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    if-eqz p3, :cond_2

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getRV_POSITION_ADJUSTMENT()I

    .line 25
    .line 26
    .line 27
    move-result p4

    .line 28
    sub-int/2addr p1, p4

    .line 29
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getRV_POSITION_ADJUSTMENT()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    sub-int/2addr p2, p3

    .line 34
    invoke-interface {p0, p1, p2}, LJ9/a;->moveItemToIdx(II)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    :goto_0
    if-nez p0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    return-void

    .line 45
    :cond_2
    :goto_1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    return-void
.end method
