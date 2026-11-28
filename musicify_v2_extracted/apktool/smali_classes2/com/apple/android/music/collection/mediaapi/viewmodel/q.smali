.class public final synthetic Lcom/apple/android/music/collection/mediaapi/viewmodel/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object v7, p1

    .line 9
    check-cast v7, LQ7/e;

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 12
    .line 13
    move-object v2, v0

    .line 14
    check-cast v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    move-object v3, p0

    .line 29
    check-cast v3, Lcom/apple/android/music/library2/I;

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    move-object v4, p0

    .line 44
    check-cast v4, Ljava/util/List;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    move-object v5, p0

    .line 59
    check-cast v5, Ljava/util/List;

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    move-object v6, p0

    .line 74
    check-cast v6, Lcom/apple/android/music/library2/a;

    .line 75
    .line 76
    new-instance v1, Lcom/apple/android/music/library2/o;

    .line 77
    .line 78
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/library2/o;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2, v1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 82
    .line 83
    .line 84
    if-eqz v7, :cond_0

    .line 85
    .line 86
    iget-object p0, v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 87
    .line 88
    if-eqz p0, :cond_0

    .line 89
    .line 90
    new-instance p1, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b;

    .line 91
    .line 92
    invoke-direct {p1, v2}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 96
    .line 97
    .line 98
    :cond_0
    return-void

    .line 99
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 100
    .line 101
    check-cast p1, Landroidx/paging/T;

    .line 102
    .line 103
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->f(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
