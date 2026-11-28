.class public final Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/EpoxyAppInsetsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/common/MainActivity;Landroidx/lifecycle/C;ZZ)Landroidx/lifecycle/MediatorLiveData;
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/f;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroidx/lifecycle/d0;

    .line 7
    .line 8
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v3, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    new-instance v3, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/g;

    .line 17
    .line 18
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/g;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/h;

    .line 22
    .line 23
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/h;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v2, v3, v0, v4}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 27
    .line 28
    .line 29
    new-instance p0, Landroidx/lifecycle/MediatorLiveData;

    .line 30
    .line 31
    invoke-direct {p0}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v2, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;

    .line 45
    .line 46
    invoke-direct {v2, p0, p2, p3, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;-><init>(Landroidx/lifecycle/MediatorLiveData;ZZLandroidx/lifecycle/d0;)V

    .line 47
    .line 48
    .line 49
    new-instance v3, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0;

    .line 50
    .line 51
    invoke-direct {v3, v2}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0, v3}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 55
    .line 56
    .line 57
    if-eqz p2, :cond_0

    .line 58
    .line 59
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 64
    .line 65
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    new-instance v0, LY9/g;

    .line 70
    .line 71
    const/4 v2, 0x3

    .line 72
    invoke-direct {v0, p0, v2, v1}, LY9/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance v2, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0;

    .line 76
    .line 77
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p2, v2}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    if-eqz p3, :cond_1

    .line 84
    .line 85
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    new-instance p3, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;

    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    invoke-direct {p3, p0, v0, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    new-instance v0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0;

    .line 102
    .line 103
    invoke-direct {v0, p3}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, p2, v0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 107
    .line 108
    .line 109
    :cond_1
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance p2, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/i;

    .line 114
    .line 115
    invoke-direct {p2, p0, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/i;-><init>(Landroidx/lifecycle/MediatorLiveData;Landroidx/lifecycle/d0;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, p2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 119
    .line 120
    .line 121
    return-object p0
.end method
