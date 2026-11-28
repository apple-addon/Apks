.class public final synthetic Lcom/apple/android/music/library2/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/p;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lcom/apple/android/music/library2/a;

    .line 3
    .line 4
    sget p1, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/library2/p;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    move-object v2, p0

    .line 21
    check-cast v2, Lcom/apple/android/music/library2/I;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    move-object v3, p0

    .line 36
    check-cast v3, Ljava/util/List;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    move-object v4, p0

    .line 51
    check-cast v4, Ljava/util/List;

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    move-object v6, p0

    .line 66
    check-cast v6, LQ7/e;

    .line 67
    .line 68
    new-instance v0, Lcom/apple/android/music/library2/o;

    .line 69
    .line 70
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library2/o;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method
