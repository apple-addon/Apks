.class public final synthetic Landroidx/lifecycle/m;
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
    iput p2, p0, Landroidx/lifecycle/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/lifecycle/m;->b:Ljava/lang/Object;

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
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/m;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Landroidx/lifecycle/m;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/b;->n0:I

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 20
    .line 21
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 22
    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onPersistentIdUpdated(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void

    .line 29
    :pswitch_0
    move-object v3, p1

    .line 30
    check-cast v3, Ljava/util/List;

    .line 31
    .line 32
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 33
    .line 34
    const-string p0, "headerSectionsList"

    .line 35
    .line 36
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    move-object v1, v0

    .line 40
    check-cast v1, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    move-object v2, p0

    .line 55
    check-cast v2, Lcom/apple/android/music/library2/I;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    move-object v4, p0

    .line 70
    check-cast v4, Ljava/util/List;

    .line 71
    .line 72
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    move-object v5, p0

    .line 85
    check-cast v5, Lcom/apple/android/music/library2/a;

    .line 86
    .line 87
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    move-object v6, p0

    .line 100
    check-cast v6, LQ7/e;

    .line 101
    .line 102
    new-instance v0, Lcom/apple/android/music/library2/o;

    .line 103
    .line 104
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library2/o;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :pswitch_1
    check-cast v0, LPj/t;

    .line 112
    .line 113
    invoke-interface {v0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
