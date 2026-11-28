.class public final Lcom/apple/android/music/common/ReactionsFragment;
.super Lcom/google/android/material/bottomsheet/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/ReactionsFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/common/ReactionsFragment;",
        "Lcom/google/android/material/bottomsheet/c;",
        "<init>",
        "()V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public a:Lq8/i5;

.field public final b:Landroidx/lifecycle/d0;

.field public final c:Landroidx/lifecycle/d0;

.field public d:Landroid/support/v4/media/session/MediaControllerCompat;

.field public final e:Lcom/apple/android/music/common/ReactionsFragment$a;

.field public f:Z


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/common/ReactionsFragment$d;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/ReactionsFragment$d;-><init>(Lcom/apple/android/music/common/ReactionsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/common/ReactionsFragment$e;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/ReactionsFragment$e;-><init>(Lcom/apple/android/music/common/ReactionsFragment$d;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v3, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v4, Lcom/apple/android/music/common/ReactionsFragment$f;

    .line 29
    .line 30
    invoke-direct {v4, v0}, Lcom/apple/android/music/common/ReactionsFragment$f;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v5, Lcom/apple/android/music/common/ReactionsFragment$g;

    .line 34
    .line 35
    invoke-direct {v5, v0}, Lcom/apple/android/music/common/ReactionsFragment$g;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v6, Lcom/apple/android/music/common/ReactionsFragment$h;

    .line 39
    .line 40
    invoke-direct {v6, p0, v0}, Lcom/apple/android/music/common/ReactionsFragment$h;-><init>(Lcom/apple/android/music/common/ReactionsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v3, v4, v5, v6}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->b:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/common/ReactionsFragment$i;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/ReactionsFragment$i;-><init>(Lcom/apple/android/music/common/ReactionsFragment;)V

    .line 52
    .line 53
    .line 54
    new-instance v3, Lcom/apple/android/music/common/ReactionsFragment$j;

    .line 55
    .line 56
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/ReactionsFragment$j;-><init>(Lcom/apple/android/music/common/ReactionsFragment$i;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v1, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-class v1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v2, Lcom/apple/android/music/common/ReactionsFragment$k;

    .line 70
    .line 71
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/ReactionsFragment$k;-><init>(Lai/k;)V

    .line 72
    .line 73
    .line 74
    new-instance v3, Lcom/apple/android/music/common/ReactionsFragment$l;

    .line 75
    .line 76
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/ReactionsFragment$l;-><init>(Lai/k;)V

    .line 77
    .line 78
    .line 79
    new-instance v4, Lcom/apple/android/music/common/ReactionsFragment$c;

    .line 80
    .line 81
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/common/ReactionsFragment$c;-><init>(Lcom/apple/android/music/common/ReactionsFragment;Lai/k;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iput-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->c:Landroidx/lifecycle/d0;

    .line 89
    .line 90
    new-instance v0, Lcom/apple/android/music/common/ReactionsFragment$a;

    .line 91
    .line 92
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/ReactionsFragment$a;-><init>(Lcom/apple/android/music/common/ReactionsFragment;)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->e:Lcom/apple/android/music/common/ReactionsFragment$a;

    .line 96
    .line 97
    const/4 v0, 0x1

    .line 98
    iput-boolean v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->f:Z

    .line 99
    .line 100
    return-void
.end method


# virtual methods
.method public final d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/ReactionsFragment;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e1(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "binding"

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-object v0, v0, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v3, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 15
    .line 16
    if-eqz v3, :cond_2

    .line 17
    .line 18
    iget-object v3, v3, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 19
    .line 20
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    div-int/lit8 v3, v3, 0x2

    .line 25
    .line 26
    sub-int/2addr v0, v3

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    iget-object v3, v3, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 32
    .line 33
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-static {v4}, Lcom/apple/android/music/utils/f1;->i(Landroid/content/Context;)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    sub-int/2addr v3, v4

    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const v5, 0x7f0700e6

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    sub-int/2addr v3, v4

    .line 58
    new-instance v4, Lcom/apple/android/music/common/EmojiModel;

    .line 59
    .line 60
    int-to-float v0, v0

    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-static {v0, v5}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    float-to-int v0, v0

    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    const v6, 0x7f0b0079

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getInteger(I)I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    div-int/lit8 v5, v5, 0x2

    .line 82
    .line 83
    sub-int/2addr v0, v5

    .line 84
    int-to-float v3, v3

    .line 85
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-static {v3, v5}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    float-to-int v3, v3

    .line 94
    invoke-direct {v4, p1, v0, v3}, Lcom/apple/android/music/common/EmojiModel;-><init>(Ljava/util/List;II)V

    .line 95
    .line 96
    .line 97
    new-instance p1, Lcom/apple/android/music/common/views/Z;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const-string v3, "requireContext(...)"

    .line 104
    .line 105
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    new-instance v3, LBa/c0;

    .line 109
    .line 110
    const/4 v5, 0x5

    .line 111
    invoke-direct {v3, p0, v5}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    invoke-direct {p1, v0, v4, v3}, Lcom/apple/android/music/common/views/Z;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/EmojiModel;Loi/l;)V

    .line 115
    .line 116
    .line 117
    iget-object p0, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 118
    .line 119
    if-eqz p0, :cond_0

    .line 120
    .line 121
    iget-object p0, p0, Lq8/i5;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 122
    .line 123
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v1

    .line 131
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw v1

    .line 135
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw v1

    .line 139
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v1
.end method

.method public final getTheme()I
    .locals 0

    .line 1
    const p0, 0x7f150171

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    .line 1
    new-instance p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const v0, 0x7f150171

    .line 8
    .line 9
    .line 10
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/actionsheet/v;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/Window;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v1, 0x7f060032

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p0, v0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-object p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 5

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v0, 0x7f0d0256

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lq8/i5;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    const-string p3, "binding"

    .line 22
    .line 23
    if-eqz p1, :cond_4

    .line 24
    .line 25
    iget-object p1, p1, Lq8/i5;->a0:Lcom/google/android/material/tabs/TabLayout;

    .line 26
    .line 27
    const-string v0, "tabLayout"

    .line 28
    .line 29
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    iget-object v0, v0, Lq8/i5;->Z:Landroidx/viewpager2/widget/ViewPager2;

    .line 37
    .line 38
    const-string v2, "pager"

    .line 39
    .line 40
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 44
    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    iget-object v2, v2, Lq8/i5;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 48
    .line 49
    const-string v3, "layoutReactionsBaseLayout"

    .line 50
    .line 51
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v3, Lcom/apple/android/music/commerce/fragments/t;

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    invoke-direct {v3, p0, v4}, Lcom/apple/android/music/commerce/fragments/t;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->parseArguments(Landroid/os/Bundle;)Z

    .line 72
    .line 73
    .line 74
    new-instance v2, Lcom/apple/android/music/common/z0;

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/common/z0;-><init>(Lcom/apple/android/music/common/ReactionsFragment;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v2}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 84
    .line 85
    .line 86
    new-instance v2, Lcom/apple/android/music/common/ReactionsFragment$b;

    .line 87
    .line 88
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/ReactionsFragment$b;-><init>(Landroidx/viewpager2/widget/ViewPager2;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v2}, Landroidx/viewpager2/widget/ViewPager2;->b(Landroidx/viewpager2/widget/ViewPager2$g;)V

    .line 92
    .line 93
    .line 94
    new-instance v2, Lcom/google/android/material/tabs/c;

    .line 95
    .line 96
    new-instance v3, LJ4/o3;

    .line 97
    .line 98
    const/4 v4, 0x2

    .line 99
    invoke-direct {v3, p0, v4}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 100
    .line 101
    .line 102
    invoke-direct {v2, p1, v0, v1, v3}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/c$b;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2}, Lcom/google/android/material/tabs/c;->a()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getCurrentUsersReactionLiveData()Landroidx/lifecycle/H;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    new-instance v2, LGj/l;

    .line 121
    .line 122
    const/4 v3, 0x4

    .line 123
    invoke-direct {v2, p0, v3}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 124
    .line 125
    .line 126
    new-instance v3, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;

    .line 127
    .line 128
    invoke-direct {v3, v2}, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 135
    .line 136
    if-eqz p1, :cond_1

    .line 137
    .line 138
    iget-object p1, p1, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->getOnEmojiBarEmojiSelectedLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    new-instance v2, Lcom/apple/android/music/common/A0;

    .line 149
    .line 150
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/A0;-><init>(Lcom/apple/android/music/common/ReactionsFragment;)V

    .line 151
    .line 152
    .line 153
    new-instance v3, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;

    .line 154
    .line 155
    invoke-direct {v3, v2}, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getCollabPageLiveData()Landroidx/lifecycle/H;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    new-instance v2, LBa/a0;

    .line 174
    .line 175
    const/4 v3, 0x6

    .line 176
    invoke-direct {v2, v0, v3}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 177
    .line 178
    .line 179
    new-instance v0, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;

    .line 180
    .line 181
    invoke-direct {v0, v2}, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1, v1, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 185
    .line 186
    .line 187
    iget-object p0, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 188
    .line 189
    if-eqz p0, :cond_0

    .line 190
    .line 191
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 192
    .line 193
    const-string p1, "getRoot(...)"

    .line 194
    .line 195
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    return-object p0

    .line 199
    :cond_0
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p2

    .line 203
    :cond_1
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw p2

    .line 207
    :cond_2
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    throw p2

    .line 211
    :cond_3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw p2

    .line 215
    :cond_4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw p2
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->f:Z

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    new-instance v0, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getLatestReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getLatestReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v1, 0x0

    .line 54
    :goto_0
    const-string v2, "reaction_fragment_latest"

    .line 55
    .line 56
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    const-string v1, "reaction_fragment"

    .line 62
    .line 63
    invoke-static {v0, p0, v1}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->d:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v0}, Landroid/support/v4/media/session/MediaControllerCompat;->a(Landroid/app/Activity;)Landroid/support/v4/media/session/MediaControllerCompat;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v1

    .line 21
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->d:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->d:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/apple/android/music/common/ReactionsFragment;->e:Lcom/apple/android/music/common/ReactionsFragment$a;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/support/v4/media/session/MediaControllerCompat;->e(Landroid/support/v4/media/session/MediaControllerCompat$a;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/common/ReactionsFragment;->d:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 33
    .line 34
    if-eqz p0, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0, v2, v1}, Landroid/support/v4/media/session/MediaControllerCompat;->d(Landroid/support/v4/media/session/MediaControllerCompat$a;Landroid/os/Handler;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->d:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/ReactionsFragment;->e:Lcom/apple/android/music/common/ReactionsFragment$a;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroid/support/v4/media/session/MediaControllerCompat;->e(Landroid/support/v4/media/session/MediaControllerCompat$a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
