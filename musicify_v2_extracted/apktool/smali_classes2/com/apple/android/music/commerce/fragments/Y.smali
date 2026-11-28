.class public final synthetic Lcom/apple/android/music/commerce/fragments/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/Y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/Y;->b:Landroidx/fragment/app/o;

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
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/commerce/fragments/Y;->b:Landroidx/fragment/app/o;

    .line 3
    .line 4
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/Y;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    move-object v6, p1

    .line 10
    check-cast v6, Ljava/util/List;

    .line 11
    .line 12
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 13
    .line 14
    const-string p0, "recents"

    .line 15
    .line 16
    invoke-static {v6, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    move-object v3, v1

    .line 20
    check-cast v3, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 21
    .line 22
    invoke-virtual {v3, v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->showLoader(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    move-object v4, p0

    .line 38
    check-cast v4, Lcom/apple/android/music/library2/I;

    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    move-object v5, p0

    .line 53
    check-cast v5, Ljava/util/List;

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    move-object v7, p0

    .line 68
    check-cast v7, Lcom/apple/android/music/library2/a;

    .line 69
    .line 70
    invoke-virtual {v3}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    move-object v8, p0

    .line 83
    check-cast v8, LQ7/e;

    .line 84
    .line 85
    new-instance v2, Lcom/apple/android/music/library2/o;

    .line 86
    .line 87
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/library2/o;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v2}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    .line 95
    .line 96
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 97
    .line 98
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 99
    .line 100
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-eq p0, p1, :cond_0

    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->setCurrentLibraryState(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->loadData()V

    .line 118
    .line 119
    .line 120
    :cond_0
    return-void

    .line 121
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 122
    .line 123
    check-cast v1, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 124
    .line 125
    if-nez p1, :cond_1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-nez p0, :cond_2

    .line 133
    .line 134
    invoke-virtual {v1, v0, v0}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 135
    .line 136
    .line 137
    :cond_2
    :goto_0
    if-nez p1, :cond_3

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    const/4 p1, 0x1

    .line 145
    if-ne p0, p1, :cond_4

    .line 146
    .line 147
    invoke-virtual {v1, p1, v0}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 148
    .line 149
    .line 150
    :cond_4
    :goto_1
    return-void

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
