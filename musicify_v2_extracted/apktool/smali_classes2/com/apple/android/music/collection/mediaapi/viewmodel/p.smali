.class public final synthetic Lcom/apple/android/music/collection/mediaapi/viewmodel/p;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;->b:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object v3, p1

    .line 9
    check-cast v3, Lcom/apple/android/music/library2/I;

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 12
    .line 13
    const-string p0, "titles"

    .line 14
    .line 15
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object v2, v0

    .line 19
    check-cast v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    move-object v4, p0

    .line 34
    check-cast v4, Ljava/util/List;

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    move-object v5, p0

    .line 49
    check-cast v5, Ljava/util/List;

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    move-object v6, p0

    .line 64
    check-cast v6, Lcom/apple/android/music/library2/a;

    .line 65
    .line 66
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    move-object v7, p0

    .line 79
    check-cast v7, LQ7/e;

    .line 80
    .line 81
    new-instance v1, Lcom/apple/android/music/library2/o;

    .line 82
    .line 83
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/library2/o;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 91
    .line 92
    check-cast p1, LA9/a;

    .line 93
    .line 94
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->e(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;LA9/a;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
