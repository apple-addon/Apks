.class public final synthetic Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lw0/n4;

    .line 11
    .line 12
    invoke-virtual {p1}, Lw0/n4;->d()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setShowBottomSheet(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Lz0/t0;

    .line 38
    .line 39
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 47
    .line 48
    .line 49
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 50
    .line 51
    if-ne p0, p1, :cond_1

    .line 52
    .line 53
    invoke-static {}, Lja/Y;->s()V

    .line 54
    .line 55
    .line 56
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->c:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Landroidx/lifecycle/d0;

    .line 64
    .line 65
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Ljava/lang/Integer;

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    goto :goto_0

    .line 89
    :cond_2
    move v1, v2

    .line 90
    :goto_0
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Ljava/lang/Integer;

    .line 105
    .line 106
    if-eqz v0, :cond_3

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    :cond_3
    add-int/2addr v1, v2

    .line 113
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    add-int/2addr p1, v1

    .line 121
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;->b:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 128
    .line 129
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
