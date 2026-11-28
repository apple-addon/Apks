.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$e;
.super LM9/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final synthetic c:Lcom/apple/android/music/common/fragment/MusicContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$e;->c:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    invoke-direct {p0}, LM9/e;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 7
    .line 8
    iput-object p1, p0, LM9/e;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final b(F)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$e;->c:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget v1, p0, LM9/e;->b:F

    .line 15
    .line 16
    mul-float/2addr v1, p1

    .line 17
    iget-object p0, p0, LM9/e;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const-string v3, "binding"

    .line 21
    .line 22
    if-eqz p0, :cond_3

    .line 23
    .line 24
    iget-object p0, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 25
    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v2

    .line 35
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v2

    .line 39
    :cond_3
    :goto_0
    const/16 p0, 0xff

    .line 40
    .line 41
    int-to-float p0, p0

    .line 42
    mul-float/2addr v1, p0

    .line 43
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    const/high16 v1, -0x1000000

    .line 48
    .line 49
    invoke-static {v1, p0}, Ln2/a;->i(II)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    iget-object v1, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 54
    .line 55
    if-eqz v1, :cond_9

    .line 56
    .line 57
    iget-object v1, v1, Lq8/Q4;->c0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 58
    .line 59
    invoke-virtual {v1, p0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x1

    .line 63
    int-to-float p0, p0

    .line 64
    const/16 v1, -0x14

    .line 65
    .line 66
    int-to-float v1, v1

    .line 67
    mul-float/2addr v1, p1

    .line 68
    float-to-double v4, v1

    .line 69
    invoke-static {v4, v5}, Ljava/lang/Math;->exp(D)D

    .line 70
    .line 71
    .line 72
    move-result-wide v4

    .line 73
    double-to-float p1, v4

    .line 74
    sub-float/2addr p0, p1

    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Ljava/lang/Integer;

    .line 88
    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    const/4 p1, 0x0

    .line 97
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 98
    .line 99
    if-eqz v1, :cond_8

    .line 100
    .line 101
    iget-object v1, v1, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 102
    .line 103
    if-eqz v1, :cond_5

    .line 104
    .line 105
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    add-int/2addr v4, p1

    .line 110
    int-to-float v4, v4

    .line 111
    mul-float/2addr v4, p0

    .line 112
    invoke-virtual {v1, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 113
    .line 114
    .line 115
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    :cond_5
    iget-object v0, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 118
    .line 119
    if-eqz v0, :cond_7

    .line 120
    .line 121
    iget-object v0, v0, Lq8/Q4;->Y:Leightbitlab/com/blurview/BlurView;

    .line 122
    .line 123
    if-eqz v0, :cond_6

    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    add-int/2addr v1, p1

    .line 130
    int-to-float p1, v1

    .line 131
    mul-float/2addr p0, p1

    .line 132
    invoke-virtual {v0, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    :cond_6
    :goto_2
    return-void

    .line 138
    :cond_7
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw v2

    .line 142
    :cond_8
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw v2

    .line 146
    :cond_9
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw v2
.end method

.method public final c(I)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$e;->c:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v2, Lx2/W;

    .line 23
    .line 24
    invoke-direct {v2, v1, v0}, Lx2/W;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x3

    .line 28
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->Q:Lcom/apple/android/music/common/fragment/MusicContentFragment$f;

    .line 29
    .line 30
    if-eq p1, v0, :cond_4

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    if-eq p1, v0, :cond_1

    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :cond_1
    invoke-virtual {v1}, Le/t;->e()V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->g:Ljava/lang/Boolean;

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {v2, p1}, Lx2/W;->b(Z)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->h:Ljava/lang/Boolean;

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {v2, p1}, Lx2/W;->a(Z)V

    .line 59
    .line 60
    .line 61
    :cond_3
    const/4 p1, 0x0

    .line 62
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->g:Ljava/lang/Boolean;

    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->h:Ljava/lang/Boolean;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-eqz p1, :cond_5

    .line 72
    .line 73
    invoke-virtual {p1}, Le/i;->m0()Le/y;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_5

    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v3, "getViewLifecycleOwner(...)"

    .line 84
    .line 85
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0, v1}, Le/y;->a(Landroidx/lifecycle/C;Le/t;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->g:Ljava/lang/Boolean;

    .line 92
    .line 93
    if-nez p1, :cond_6

    .line 94
    .line 95
    iget-object p1, v2, Lx2/W;->a:Lx2/W$a;

    .line 96
    .line 97
    invoke-virtual {p1}, Lx2/W$a;->b()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->g:Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {p1}, Lx2/W$a;->a()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->h:Ljava/lang/Boolean;

    .line 116
    .line 117
    :cond_6
    const/4 p0, 0x0

    .line 118
    invoke-virtual {v2, p0}, Lx2/W;->b(Z)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, p0}, Lx2/W;->a(Z)V

    .line 122
    .line 123
    .line 124
    return-void
.end method
