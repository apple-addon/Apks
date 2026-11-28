.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment;
.super Lcom/apple/android/music/common/fragment/a;
.source "MusicApp"

# interfaces
.implements Lha/e;
.implements Lcom/apple/android/music/player/D0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/fragment/MusicContentFragment$c;,
        Lcom/apple/android/music/common/fragment/MusicContentFragment$d;,
        Lcom/apple/android/music/common/fragment/MusicContentFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0006\u0007\u0008B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0013\u00b2\u0006\u000c\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\r\u001a\n \u000c*\u0004\u0018\u00010\u000b0\u000b8\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/common/fragment/MusicContentFragment;",
        "Lcom/apple/android/music/common/fragment/a;",
        "Lha/e;",
        "Lcom/apple/android/music/player/D0;",
        "<init>",
        "()V",
        "e",
        "c",
        "d",
        "Lcom/apple/android/music/common/BaseActivityFragmentViewModel;",
        "eventNotifier",
        "LBa/l0;",
        "kotlin.jvm.PlatformType",
        "colorScheme",
        "",
        "Lcom/apple/android/music/common/y;",
        "navTabList",
        "",
        "libraryTabName",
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
.field public static final synthetic U:I


# instance fields
.field public final H:Landroidx/lifecycle/d0;

.field public final L:Landroidx/lifecycle/d0;

.field public M:Lcom/apple/android/music/common/fragment/k;

.field public final Q:Lcom/apple/android/music/common/fragment/MusicContentFragment$f;

.field public final T:Lh/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh/c<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field public a:Lq8/Q4;

.field public b:Landroid/graphics/drawable/LayerDrawable;

.field public c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/apple/android/music/common/fragment/MusicContentFragment$i;

.field public e:Lcom/apple/android/music/common/fragment/p;

.field public final f:Ljava/util/ArrayList;

.field public g:Ljava/lang/Boolean;

.field public h:Ljava/lang/Boolean;

.field public j:LNj/s;

.field public final k:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

.field public final l:Lcom/apple/android/music/common/fragment/MusicContentFragment$d;

.field public final x:Landroidx/lifecycle/d0;

.field public final y:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->f:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, LNj/s;

    .line 12
    .line 13
    invoke-direct {v0}, LNj/s;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->j:LNj/s;

    .line 17
    .line 18
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->k:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$d;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$d;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->l:Lcom/apple/android/music/common/fragment/MusicContentFragment$d;

    .line 31
    .line 32
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 33
    .line 34
    const-class v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$u;

    .line 41
    .line 42
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$u;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$v;

    .line 46
    .line 47
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$v;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, Lcom/apple/android/music/common/fragment/MusicContentFragment$w;

    .line 51
    .line 52
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$w;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->x:Landroidx/lifecycle/d0;

    .line 60
    .line 61
    const-class v1, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$x;

    .line 68
    .line 69
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$x;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 70
    .line 71
    .line 72
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$y;

    .line 73
    .line 74
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$y;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 75
    .line 76
    .line 77
    new-instance v4, Lcom/apple/android/music/common/fragment/MusicContentFragment$z;

    .line 78
    .line 79
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$z;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->y:Landroidx/lifecycle/d0;

    .line 87
    .line 88
    const-class v1, Lcom/apple/android/music/radio3/RadioViewModel;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$A;

    .line 95
    .line 96
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$A;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 97
    .line 98
    .line 99
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$B;

    .line 100
    .line 101
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$B;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 102
    .line 103
    .line 104
    new-instance v4, Lcom/apple/android/music/common/fragment/MusicContentFragment$C;

    .line 105
    .line 106
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$C;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->H:Landroidx/lifecycle/d0;

    .line 114
    .line 115
    const-class v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    new-instance v1, Lcom/apple/android/music/common/fragment/MusicContentFragment$r;

    .line 122
    .line 123
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$r;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 124
    .line 125
    .line 126
    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$s;

    .line 127
    .line 128
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$s;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 129
    .line 130
    .line 131
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$t;

    .line 132
    .line 133
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$t;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 134
    .line 135
    .line 136
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->L:Landroidx/lifecycle/d0;

    .line 141
    .line 142
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$f;

    .line 143
    .line 144
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$f;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 145
    .line 146
    .line 147
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->Q:Lcom/apple/android/music/common/fragment/MusicContentFragment$f;

    .line 148
    .line 149
    new-instance v0, Li/f;

    .line 150
    .line 151
    invoke-direct {v0}, Li/a;-><init>()V

    .line 152
    .line 153
    .line 154
    new-instance v1, LI3/v;

    .line 155
    .line 156
    const/4 v2, 0x6

    .line 157
    invoke-direct {v1, p0, v2}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/o;->registerForActivityResult(Li/a;Lh/b;)Lh/c;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    const-string v1, "registerForActivityResult(...)"

    .line 165
    .line 166
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->T:Lh/c;

    .line 170
    .line 171
    return-void
.end method

.method public static final i1(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    iget v1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 7
    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    iget v1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 14
    .line 15
    const/4 v2, 0x5

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-eqz p0, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 22
    .line 23
    .line 24
    :cond_2
    :goto_0
    return-void
.end method

.method public static final j1(Lcom/apple/android/music/common/fragment/MusicContentFragment;Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "binding"

    .line 5
    .line 6
    if-eqz v0, :cond_6

    .line 7
    .line 8
    const-string v3, "miniPlayerBlur"

    .line 9
    .line 10
    iget-object v0, v0, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 11
    .line 12
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    move v4, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v4, 0x8

    .line 21
    .line 22
    :goto_0
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 26
    .line 27
    if-eqz v0, :cond_5

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const/high16 v2, 0x3f800000    # 1.0f

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v2, v1

    .line 36
    :goto_1
    iget-object v0, v0, Lq8/Q4;->c0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/view/View;->isLayoutRequested()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_3

    .line 52
    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    int-to-float v1, v1

    .line 61
    :goto_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    new-instance v1, Lcom/apple/android/music/common/fragment/w;

    .line 66
    .line 67
    invoke-direct {v1, p1}, Lcom/apple/android/music/common/fragment/w;-><init>(Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 71
    .line 72
    .line 73
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const v1, 0x7f070406

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    const v1, 0x7f070407

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    add-int v3, p0, p1

    .line 106
    .line 107
    :cond_4
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-static {v0, p0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw v1

    .line 119
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw v1
.end method

.method public static final k1(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/z;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f050020

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    instance-of v2, v0, Lcom/apple/android/music/common/MainActivity;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v0, v1

    .line 27
    :goto_0
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/common/z;->n()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {v2, p1}, Lcom/google/android/material/navigation/NavigationView;->setCheckedItem(I)V

    .line 40
    .line 41
    .line 42
    :cond_1
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/google/android/material/navigation/NavigationView;->getCheckedItem()Landroid/view/MenuItem;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :cond_2
    if-eqz v1, :cond_4

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->M:Lcom/apple/android/music/common/fragment/k;

    .line 57
    .line 58
    if-eqz p0, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/fragment/k;->a(Landroid/view/MenuItem;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 65
    .line 66
    if-eqz p0, :cond_5

    .line 67
    .line 68
    iget-object p0, p0, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 69
    .line 70
    if-eqz p0, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/common/z;->n()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-virtual {p0, p1}, Luf/j;->setSelectedItemId(I)V

    .line 77
    .line 78
    .line 79
    :cond_4
    return-void

    .line 80
    :cond_5
    const-string p0, "binding"

    .line 81
    .line 82
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v1
.end method


# virtual methods
.method public final D0()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 6
    .line 7
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "binding"

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public final O(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;",
            ")",
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f1(Lz0/n;I)V
    .locals 10

    .line 1
    const v0, 0x6103a304

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p1, v0

    .line 18
    :goto_0
    or-int/2addr p1, p2

    .line 19
    and-int/lit8 p1, p1, 0x3

    .line 20
    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    :goto_1
    const p1, 0x1f68744a

    .line 35
    .line 36
    .line 37
    invoke-virtual {v7, p1}, Lz0/q;->P(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 51
    .line 52
    if-ne v0, p1, :cond_4

    .line 53
    .line 54
    :cond_3
    new-instance v0, LO4/u;

    .line 55
    .line 56
    const/4 p1, 0x2

    .line 57
    invoke-direct {v0, p0, p1}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_4
    move-object v1, v0

    .line 64
    check-cast v1, Loi/a;

    .line 65
    .line 66
    const/4 p1, 0x0

    .line 67
    invoke-virtual {v7, p1}, Lz0/q;->Y(Z)V

    .line 68
    .line 69
    .line 70
    sget-object v6, Lcom/apple/android/music/common/fragment/b;->c:LH0/h;

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v2, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    const/high16 v8, 0x180000

    .line 77
    .line 78
    const/16 v9, 0x3e

    .line 79
    .line 80
    invoke-static/range {v1 .. v9}, Lw0/N1;->b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V

    .line 81
    .line 82
    .line 83
    :goto_2
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_5

    .line 88
    .line 89
    new-instance v0, Lcom/apple/android/music/common/fragment/g;

    .line 90
    .line 91
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/fragment/g;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;I)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 95
    .line 96
    :cond_5
    return-void
.end method

.method public final g1(Lcom/apple/android/music/common/y;JLoi/l;Lz0/n;I)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/y;",
            "J",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/common/y;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    const v0, 0x7ad9f305

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p5

    .line 11
    .line 12
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v13

    .line 16
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v3, 0x2

    .line 21
    const/4 v4, 0x4

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    move v0, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v3

    .line 27
    :goto_0
    or-int v0, p6, v0

    .line 28
    .line 29
    move-wide/from16 v7, p2

    .line 30
    .line 31
    invoke-virtual {v13, v7, v8}, Lz0/q;->f(J)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    const/16 v6, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v6, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v0, v6

    .line 43
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    const/16 v9, 0x100

    .line 48
    .line 49
    if-eqz v6, :cond_2

    .line 50
    .line 51
    move v6, v9

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v6, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v6

    .line 56
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-eqz v6, :cond_3

    .line 61
    .line 62
    const/16 v6, 0x800

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v6, 0x400

    .line 66
    .line 67
    :goto_3
    or-int/2addr v0, v6

    .line 68
    and-int/lit16 v6, v0, 0x493

    .line 69
    .line 70
    const/16 v10, 0x492

    .line 71
    .line 72
    if-ne v6, v10, :cond_5

    .line 73
    .line 74
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-nez v6, :cond_4

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_a

    .line 85
    .line 86
    :cond_5
    :goto_4
    iget-object v6, v2, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    invoke-virtual {v10}, Lcom/apple/android/music/common/NavTabsViewModel;->getSelectedTab()Lcom/apple/android/music/common/z;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    const/4 v15, 0x0

    .line 97
    const/4 v11, 0x1

    .line 98
    if-ne v6, v10, :cond_6

    .line 99
    .line 100
    move v6, v11

    .line 101
    goto :goto_5

    .line 102
    :cond_6
    move v6, v15

    .line 103
    :goto_5
    sget-object v10, Lcom/apple/android/music/common/z;->SEARCH:Lcom/apple/android/music/common/z;

    .line 104
    .line 105
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    iget-object v14, v2, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 108
    .line 109
    if-ne v14, v10, :cond_b

    .line 110
    .line 111
    const v3, 0x6a9d1321

    .line 112
    .line 113
    .line 114
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 115
    .line 116
    .line 117
    const v3, 0x13f49f24

    .line 118
    .line 119
    .line 120
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 121
    .line 122
    .line 123
    and-int/lit16 v3, v0, 0x380

    .line 124
    .line 125
    if-ne v3, v9, :cond_7

    .line 126
    .line 127
    move v3, v11

    .line 128
    goto :goto_6

    .line 129
    :cond_7
    move v3, v15

    .line 130
    :goto_6
    and-int/lit8 v9, v0, 0xe

    .line 131
    .line 132
    if-ne v9, v4, :cond_8

    .line 133
    .line 134
    move v4, v11

    .line 135
    goto :goto_7

    .line 136
    :cond_8
    move v4, v15

    .line 137
    :goto_7
    or-int/2addr v3, v4

    .line 138
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    if-nez v3, :cond_9

    .line 143
    .line 144
    if-ne v4, v12, :cond_a

    .line 145
    .line 146
    :cond_9
    new-instance v4, Lcom/apple/android/music/common/fragment/e;

    .line 147
    .line 148
    const/4 v3, 0x0

    .line 149
    invoke-direct {v4, v5, v2, v3}, Lcom/apple/android/music/common/fragment/e;-><init>(Lai/f;Ljava/lang/Object;I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_a
    move-object v9, v4

    .line 156
    check-cast v9, Loi/a;

    .line 157
    .line 158
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 159
    .line 160
    .line 161
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$a;

    .line 162
    .line 163
    invoke-direct {v3, v6}, Lcom/apple/android/music/common/fragment/MusicContentFragment$a;-><init>(Z)V

    .line 164
    .line 165
    .line 166
    const v4, -0x4c5d0e1

    .line 167
    .line 168
    .line 169
    invoke-static {v4, v11, v3, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 170
    .line 171
    .line 172
    move-result-object v12

    .line 173
    const/high16 v3, 0x30000

    .line 174
    .line 175
    and-int/lit8 v0, v0, 0x70

    .line 176
    .line 177
    or-int v14, v0, v3

    .line 178
    .line 179
    const/4 v10, 0x0

    .line 180
    const/4 v11, 0x0

    .line 181
    invoke-static/range {v6 .. v14}, LSb/j1;->a(ZJLoi/a;LO0/i$a;ZLH0/h;Lz0/n;I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 185
    .line 186
    .line 187
    goto/16 :goto_a

    .line 188
    .line 189
    :cond_b
    const v7, 0x6aa75b96

    .line 190
    .line 191
    .line 192
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 193
    .line 194
    .line 195
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 196
    .line 197
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    check-cast v7, Lbc/l;

    .line 202
    .line 203
    iget v7, v7, Lbc/l;->c:F

    .line 204
    .line 205
    invoke-static {v7, v3}, LS/O0;->a(FI)LS/T0;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    const v7, 0x13f50344

    .line 210
    .line 211
    .line 212
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 213
    .line 214
    .line 215
    and-int/lit16 v7, v0, 0x380

    .line 216
    .line 217
    if-ne v7, v9, :cond_c

    .line 218
    .line 219
    move v7, v11

    .line 220
    goto :goto_8

    .line 221
    :cond_c
    move v7, v15

    .line 222
    :goto_8
    and-int/lit8 v8, v0, 0xe

    .line 223
    .line 224
    if-ne v8, v4, :cond_d

    .line 225
    .line 226
    move v4, v11

    .line 227
    goto :goto_9

    .line 228
    :cond_d
    move v4, v15

    .line 229
    :goto_9
    or-int/2addr v4, v7

    .line 230
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    if-nez v4, :cond_e

    .line 235
    .line 236
    if-ne v7, v12, :cond_f

    .line 237
    .line 238
    :cond_e
    new-instance v7, Lb9/i;

    .line 239
    .line 240
    const/4 v4, 0x2

    .line 241
    invoke-direct {v7, v5, v4, v2}, Lb9/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_f
    move-object v9, v7

    .line 248
    check-cast v9, Loi/a;

    .line 249
    .line 250
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 251
    .line 252
    .line 253
    new-instance v4, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;

    .line 254
    .line 255
    invoke-direct {v4, v1, v2, v6}, Lcom/apple/android/music/common/fragment/MusicContentFragment$b;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/y;Z)V

    .line 256
    .line 257
    .line 258
    const v7, -0x5d51a826

    .line 259
    .line 260
    .line 261
    invoke-static {v7, v11, v4, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    const/high16 v7, 0x6000000

    .line 266
    .line 267
    and-int/lit8 v0, v0, 0x70

    .line 268
    .line 269
    or-int/2addr v0, v7

    .line 270
    const/4 v10, 0x0

    .line 271
    const/4 v11, 0x0

    .line 272
    move v7, v15

    .line 273
    move v15, v0

    .line 274
    move v0, v7

    .line 275
    move-wide/from16 v7, p2

    .line 276
    .line 277
    move-object v12, v3

    .line 278
    move-object v14, v13

    .line 279
    move-object v13, v4

    .line 280
    invoke-static/range {v6 .. v15}, LSb/l1;->a(ZJLoi/a;LO0/i$a;ZLS/T0;LH0/h;Lz0/n;I)V

    .line 281
    .line 282
    .line 283
    move-object v13, v14

    .line 284
    invoke-virtual {v13, v0}, Lz0/q;->Y(Z)V

    .line 285
    .line 286
    .line 287
    :goto_a
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 288
    .line 289
    .line 290
    move-result-object v7

    .line 291
    if-eqz v7, :cond_10

    .line 292
    .line 293
    new-instance v0, Lcom/apple/android/music/common/fragment/f;

    .line 294
    .line 295
    move-wide/from16 v3, p2

    .line 296
    .line 297
    move/from16 v6, p6

    .line 298
    .line 299
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/fragment/f;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/y;JLoi/l;I)V

    .line 300
    .line 301
    .line 302
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 303
    .line 304
    :cond_10
    return-void
.end method

.method public final h1(LO4/H;LF7/p;Lz0/n;I)V
    .locals 10

    .line 1
    const v0, 0x65d35cf7

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x2

    .line 17
    :goto_0
    or-int/2addr v1, p4

    .line 18
    invoke-virtual {v0, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    const/16 v2, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v2, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v1, v2

    .line 30
    invoke-virtual {v0, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_2

    .line 35
    .line 36
    const/16 v5, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v5, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr v1, v5

    .line 42
    and-int/lit16 v1, v1, 0x93

    .line 43
    .line 44
    const/16 v5, 0x92

    .line 45
    .line 46
    if-ne v1, v5, :cond_4

    .line 47
    .line 48
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_7

    .line 59
    .line 60
    :cond_4
    :goto_3
    const v1, -0x14ee182a

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 64
    .line 65
    .line 66
    sget-object v1, Lf/g;->a:Lz0/J;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Landroid/app/Activity;

    .line 73
    .line 74
    instance-of v5, v1, Le/i;

    .line 75
    .line 76
    if-eqz v5, :cond_8

    .line 77
    .line 78
    check-cast v1, Landroidx/lifecycle/g0;

    .line 79
    .line 80
    instance-of v5, v1, Landroidx/lifecycle/q;

    .line 81
    .line 82
    if-eqz v5, :cond_5

    .line 83
    .line 84
    move-object v5, v1

    .line 85
    check-cast v5, Landroidx/lifecycle/q;

    .line 86
    .line 87
    invoke-interface {v5}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    goto :goto_4

    .line 92
    :cond_5
    sget-object v5, Ls3/a$a;->b:Ls3/a$a;

    .line 93
    .line 94
    :goto_4
    sget-object v6, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 95
    .line 96
    const-class v7, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 97
    .line 98
    invoke-virtual {v6, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-static {v6, v1, v5, v0}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    const/4 v7, 0x0

    .line 107
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 108
    .line 109
    .line 110
    check-cast v1, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v5}, Lcom/apple/android/music/common/MainActivityViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/MutableLiveData;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    sget-object v6, LBa/l0;->c:LBa/l0;

    .line 121
    .line 122
    const/16 v8, 0x30

    .line 123
    .line 124
    invoke-static {v5, v6, v0, v8}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    const v9, -0x3967520a

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v9}, Lz0/q;->P(I)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    check-cast v9, LBa/l0;

    .line 139
    .line 140
    invoke-static {v9, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    if-eqz v6, :cond_6

    .line 145
    .line 146
    invoke-static {v0}, LB3/h;->m(Lz0/n;)Z

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    :goto_5
    move v9, v6

    .line 151
    goto :goto_6

    .line 152
    :cond_6
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    check-cast v6, LBa/l0;

    .line 157
    .line 158
    iget-boolean v6, v6, LBa/l0;->a:Z

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :goto_6
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 162
    .line 163
    .line 164
    move-object v2, v1

    .line 165
    new-instance v1, Lcom/apple/android/music/common/fragment/o;

    .line 166
    .line 167
    move-object v3, p0

    .line 168
    move-object v6, p2

    .line 169
    move-object v4, v5

    .line 170
    move-object v5, p1

    .line 171
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/common/fragment/o;-><init>(Lcom/apple/android/music/common/NavTabsViewModel;Lcom/apple/android/music/common/fragment/MusicContentFragment;Lz0/t0;LO4/H;LF7/p;)V

    .line 172
    .line 173
    .line 174
    const v2, 0x19142b25

    .line 175
    .line 176
    .line 177
    const/4 v3, 0x1

    .line 178
    invoke-static {v2, v3, v1, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-static {v9, v1, v0, v8, v7}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 183
    .line 184
    .line 185
    :goto_7
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    if-eqz v0, :cond_7

    .line 190
    .line 191
    new-instance v1, Lcom/apple/android/music/collection2/fragment/a;

    .line 192
    .line 193
    const/4 v6, 0x1

    .line 194
    move-object v2, p0

    .line 195
    move-object v3, p1

    .line 196
    move-object v4, p2

    .line 197
    move v5, p4

    .line 198
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection2/fragment/a;-><init>(Lcom/apple/android/music/common/fragment/a;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 199
    .line 200
    .line 201
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 202
    .line 203
    :cond_7
    return-void

    .line 204
    :cond_8
    new-instance v0, Landroid/content/ActivityNotFoundException;

    .line 205
    .line 206
    if-eqz v1, :cond_9

    .line 207
    .line 208
    invoke-static {v1}, LC3/b;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    goto :goto_8

    .line 213
    :cond_9
    const/4 v1, 0x0

    .line 214
    :goto_8
    const-string v2, "Activity ("

    .line 215
    .line 216
    const-string v3, ") is not a ViewModelStoreOwner"

    .line 217
    .line 218
    invoke-static {v2, v1, v3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-direct {v0, v1}, Landroid/content/ActivityNotFoundException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw v0
.end method

.method public final i(LJ4/x;)V
    .locals 4

    .line 1
    const-string v0, "browser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->k:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v1, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 12
    .line 13
    iget-object v1, v1, Lcom/apple/android/music/common/fragment/MusicContentFragment;->L:Landroidx/lifecycle/d0;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 20
    .line 21
    invoke-virtual {p1}, LJ4/B;->getPlaybackState()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {p1}, LJ4/B;->getPlayWhenReady()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {v2, v3}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const/16 v3, 0x28

    .line 38
    .line 39
    invoke-virtual {v1, v3, v2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, LJ4/B;->i0()Lz3/y;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "getMediaMetadata(...)"

    .line 47
    .line 48
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->j(Lz3/y;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;

    .line 59
    .line 60
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LJ4/x;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final l1(Landroid/view/MenuItem;LO4/H;Landroidx/fragment/app/G;)Landroidx/fragment/app/a;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/common/z;->Companion:Lcom/apple/android/music/common/z$a;

    .line 2
    .line 3
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {v1}, Lcom/apple/android/music/common/z$a;->a(Ljava/lang/Integer;)Lcom/apple/android/music/common/z;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v0, p2, p3}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->m1(Lcom/apple/android/music/common/z;LO4/H;Landroidx/fragment/app/G;)Landroidx/fragment/app/a;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string p1, "Unrecognized navigation destination id: "

    .line 40
    .line 41
    invoke-static {p1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p2
.end method

.method public final m1(Lcom/apple/android/music/common/z;LO4/H;Landroidx/fragment/app/G;)Landroidx/fragment/app/a;
    .locals 5

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LM9/p;->a:LM9/p;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object v1, LM9/p;->d:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LM9/p;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const v1, 0x7f0a082e

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v1}, LO4/G;->f(I)LO4/q;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v3, 0x0

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    iget-object v1, v2, LO4/q;->c:Landroid/os/Bundle;

    .line 40
    .line 41
    iget v2, v2, LO4/q;->a:I

    .line 42
    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    new-instance v4, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    move v1, v2

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move v1, v2

    .line 56
    :cond_1
    move-object v4, v3

    .line 57
    :goto_0
    invoke-virtual {p2, v1}, LO4/H;->y(I)LO4/G;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    instance-of v1, p2, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 62
    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    move-object v1, p2

    .line 66
    check-cast v1, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move-object v1, v3

    .line 70
    :goto_1
    if-eqz v1, :cond_9

    .line 71
    .line 72
    if-nez v4, :cond_3

    .line 73
    .line 74
    new-instance v4, Landroid/os/Bundle;

    .line 75
    .line 76
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 77
    .line 78
    .line 79
    :cond_3
    invoke-virtual {v1, v4}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-eqz p2, :cond_4

    .line 84
    .line 85
    invoke-virtual {p2, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 86
    .line 87
    .line 88
    :cond_4
    invoke-virtual {v1}, Landroidx/navigation/fragment/FragmentNavigator$a;->u()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const/4 v1, 0x0

    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    const/16 v2, 0x2e

    .line 98
    .line 99
    if-ne v1, v2, :cond_5

    .line 100
    .line 101
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 102
    .line 103
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v1, v0}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    :cond_5
    new-instance v1, Landroidx/fragment/app/a;

    .line 116
    .line 117
    invoke-direct {v1, p3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 118
    .line 119
    .line 120
    const v2, 0x7f020022

    .line 121
    .line 122
    .line 123
    iput v2, v1, Landroidx/fragment/app/S;->b:I

    .line 124
    .line 125
    const v2, 0x7f020023

    .line 126
    .line 127
    .line 128
    iput v2, v1, Landroidx/fragment/app/S;->c:I

    .line 129
    .line 130
    const v2, 0x7f020024

    .line 131
    .line 132
    .line 133
    iput v2, v1, Landroidx/fragment/app/S;->d:I

    .line 134
    .line 135
    const v2, 0x7f020025

    .line 136
    .line 137
    .line 138
    iput v2, v1, Landroidx/fragment/app/S;->e:I

    .line 139
    .line 140
    iget-object v2, p3, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 141
    .line 142
    if-eqz v2, :cond_6

    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroidx/fragment/app/a;->l(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 145
    .line 146
    .line 147
    :cond_6
    invoke-virtual {p3, p1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    const/4 v4, 0x1

    .line 152
    if-eqz v2, :cond_7

    .line 153
    .line 154
    invoke-virtual {v1, v2}, Landroidx/fragment/app/a;->p(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_7
    invoke-virtual {p3}, Landroidx/fragment/app/G;->K()Landroidx/fragment/app/x;

    .line 159
    .line 160
    .line 161
    move-result-object p3

    .line 162
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 163
    .line 164
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {v2}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 169
    .line 170
    .line 171
    invoke-virtual {p3, v0}, Landroidx/fragment/app/x;->a(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    const p3, 0x7f0a0a9d

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1, p3, v2, p1, v4}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 179
    .line 180
    .line 181
    :goto_2
    invoke-virtual {v2, p2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v2}, Landroidx/fragment/app/a;->o(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 185
    .line 186
    .line 187
    iput-boolean v4, v1, Landroidx/fragment/app/S;->p:Z

    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    invoke-virtual {p2}, Lcom/apple/android/music/common/NavTabsViewModel;->getLastSeenBottomTabIdentifier()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    if-nez p2, :cond_8

    .line 202
    .line 203
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object p3

    .line 211
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    invoke-static {p3}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 215
    .line 216
    .line 217
    move-result p2

    .line 218
    if-eqz p2, :cond_8

    .line 219
    .line 220
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    const-string p3, "getViewLifecycleOwner(...)"

    .line 225
    .line 226
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-static {p2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    new-instance p3, Lcom/apple/android/music/common/fragment/u;

    .line 234
    .line 235
    invoke-direct {p3, p0, p1, v3}, Lcom/apple/android/music/common/fragment/u;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 236
    .line 237
    .line 238
    const/4 v0, 0x3

    .line 239
    invoke-static {p2, v3, v3, p3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/NavTabsViewModel;->setLastSeenBottomTabIdentifier(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    :cond_8
    return-object v1

    .line 250
    :cond_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 251
    .line 252
    const-string p1, "destination is not an instance of FragmentNavigator.Destination! "

    .line 253
    .line 254
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 265
    .line 266
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw p1
.end method

.method public final n1()Z
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    iget v1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 7
    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    iget v1, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 14
    .line 15
    const/4 v2, 0x5

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    :goto_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 23
    .line 24
    .line 25
    :cond_2
    const/4 p0, 0x1

    .line 26
    return p0
.end method

.method public final o1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->n1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->X:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v1, v2

    .line 24
    :goto_0
    sget-object v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 25
    .line 26
    if-eq v1, v3, :cond_2

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "getViewLifecycleOwner(...)"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/apple/android/music/common/fragment/MusicContentFragment$g;

    .line 44
    .line 45
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/fragment/MusicContentFragment$g;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x3

    .line 49
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0, v3, v2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_1
    invoke-static {}, LW7/d;->a()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lia/a;->a(Lia/a$a;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object v0, p1, LJ4/B;->c:LJ4/B$b;

    .line 17
    .line 18
    invoke-interface {v0}, LJ4/B$b;->k()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {p0, p1}, Lcom/apple/android/music/player/D0;->onBrowserConnected(LJ4/x;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {}, Lia/a;->b()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {}, Lia/a;->b()V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->k:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->l:Lcom/apple/android/music/common/fragment/MusicContentFragment$d;

    .line 41
    .line 42
    invoke-static {p0}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, LNj/s;

    .line 7
    .line 8
    invoke-direct {p1}, LNj/s;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->j:LNj/s;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 18
    .line 19
    const v1, 0x7f0d024b

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {p1, v1, p2, v2, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lq8/Q4;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p1, p2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2}, Lq8/Q4;->r0(Landroidx/lifecycle/H;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p1, p2}, Lq8/Q4;->p0(Landroidx/lifecycle/H;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p1, p2}, Lq8/Q4;->q0(Landroidx/lifecycle/H;)V

    .line 67
    .line 68
    .line 69
    iget-object p2, p1, Lq8/Q4;->d0:Landroidx/fragment/app/FragmentContainerView;

    .line 70
    .line 71
    invoke-static {p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    if-eqz p2, :cond_0

    .line 79
    .line 80
    iput-boolean v0, p2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->H:Z

    .line 81
    .line 82
    :cond_0
    const/4 p2, 0x0

    .line 83
    iget-object v1, p1, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 84
    .line 85
    if-eqz v1, :cond_1

    .line 86
    .line 87
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v3, :cond_1

    .line 92
    .line 93
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    goto :goto_0

    .line 98
    :cond_1
    move-object v3, p2

    .line 99
    :goto_0
    instance-of v4, v3, Landroid/graphics/drawable/LayerDrawable;

    .line 100
    .line 101
    if-eqz v4, :cond_2

    .line 102
    .line 103
    check-cast v3, Landroid/graphics/drawable/LayerDrawable;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    move-object v3, p2

    .line 107
    :goto_1
    iput-object v3, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->b:Landroid/graphics/drawable/LayerDrawable;

    .line 108
    .line 109
    if-eqz v1, :cond_4

    .line 110
    .line 111
    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_3

    .line 116
    .line 117
    invoke-virtual {v1}, Landroid/view/View;->isLayoutRequested()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-nez v2, :cond_3

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v2, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_3
    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$o;

    .line 144
    .line 145
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$o;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, v2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :goto_2
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    const v1, 0x7f050020

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    instance-of v2, v1, Lcom/apple/android/music/common/MainActivity;

    .line 185
    .line 186
    if-eqz v2, :cond_5

    .line 187
    .line 188
    check-cast v1, Lcom/apple/android/music/common/MainActivity;

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_5
    move-object v1, p2

    .line 192
    :goto_3
    const-string v2, "binding"

    .line 193
    .line 194
    if-nez p1, :cond_8

    .line 195
    .line 196
    iget-object v3, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 197
    .line 198
    if-eqz v3, :cond_7

    .line 199
    .line 200
    iget-object v3, v3, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 201
    .line 202
    if-eqz v3, :cond_6

    .line 203
    .line 204
    invoke-virtual {v3}, Luf/j;->getMenu()Landroid/view/Menu;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    goto :goto_4

    .line 209
    :cond_6
    move-object v3, p2

    .line 210
    goto :goto_4

    .line 211
    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw p2

    .line 215
    :cond_8
    if-eqz v1, :cond_6

    .line 216
    .line 217
    invoke-virtual {v1}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    if-eqz v3, :cond_6

    .line 222
    .line 223
    invoke-virtual {v3}, Lcom/google/android/material/navigation/NavigationView;->getMenu()Landroid/view/Menu;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    invoke-virtual {v4}, Lcom/apple/android/music/common/NavTabsViewModel;->getGetBottomTabsLiveData()Landroidx/lifecycle/H;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    new-instance v6, Lcom/apple/android/music/common/fragment/i;

    .line 240
    .line 241
    invoke-direct {v6, p0, v3, p3, p1}, Lcom/apple/android/music/common/fragment/i;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Landroid/view/Menu;Landroid/os/Bundle;Z)V

    .line 242
    .line 243
    .line 244
    new-instance p3, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;

    .line 245
    .line 246
    invoke-direct {p3, v6}, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v4, v5, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 250
    .line 251
    .line 252
    new-instance p3, LO4/w;

    .line 253
    .line 254
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    const-string v5, "requireContext(...)"

    .line 259
    .line 260
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    invoke-direct {p3, v4}, LO4/w;-><init>(Landroid/content/Context;)V

    .line 264
    .line 265
    .line 266
    iget-object v4, p3, LO4/w;->b:LR4/m;

    .line 267
    .line 268
    iget-object v4, v4, LR4/m;->s:LO4/T;

    .line 269
    .line 270
    new-instance v6, Landroidx/navigation/fragment/FragmentNavigator;

    .line 271
    .line 272
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    invoke-static {v7, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    const-string v8, "getChildFragmentManager(...)"

    .line 284
    .line 285
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    const v8, 0x7f0a0a9d

    .line 289
    .line 290
    .line 291
    invoke-direct {v6, v7, v5, v8}, Landroidx/navigation/fragment/FragmentNavigator;-><init>(Landroid/content/Context;Landroidx/fragment/app/G;I)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4, v6}, LO4/T;->a(LO4/S;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {p3}, LO4/w;->c()LO4/K;

    .line 298
    .line 299
    .line 300
    move-result-object p3

    .line 301
    const v4, 0x7f110007

    .line 302
    .line 303
    .line 304
    invoke-virtual {p3, v4}, LO4/K;->b(I)LO4/H;

    .line 305
    .line 306
    .line 307
    move-result-object p3

    .line 308
    new-instance v4, LF7/p;

    .line 309
    .line 310
    const/4 v5, 0x3

    .line 311
    invoke-direct {v4, p0, v5}, LF7/p;-><init>(Ljava/lang/Object;I)V

    .line 312
    .line 313
    .line 314
    if-nez p1, :cond_d

    .line 315
    .line 316
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 317
    .line 318
    if-eqz v0, :cond_c

    .line 319
    .line 320
    iget-object v0, v0, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 321
    .line 322
    if-eqz v0, :cond_9

    .line 323
    .line 324
    new-instance v1, Lcom/apple/android/music/common/fragment/j;

    .line 325
    .line 326
    invoke-direct {v1, p0, p3}, Lcom/apple/android/music/common/fragment/j;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LO4/H;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v1}, Luf/j;->setOnItemSelectedListener(Luf/j$b;)V

    .line 330
    .line 331
    .line 332
    :cond_9
    iget-object p3, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 333
    .line 334
    if-eqz p3, :cond_b

    .line 335
    .line 336
    iget-object p3, p3, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 337
    .line 338
    if-eqz p3, :cond_a

    .line 339
    .line 340
    new-instance v0, LG4/E;

    .line 341
    .line 342
    const/4 v1, 0x4

    .line 343
    invoke-direct {v0, v4, v1}, LG4/E;-><init>(Ljava/lang/Object;I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p3, v0}, Luf/j;->setOnItemReselectedListener(Luf/j$a;)V

    .line 347
    .line 348
    .line 349
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 350
    .line 351
    .line 352
    move-result-object p3

    .line 353
    invoke-virtual {p3, p2}, Lcom/apple/android/music/common/NavTabsViewModel;->setTopNavTabsCoordinates(Lm1/A;)V

    .line 354
    .line 355
    .line 356
    goto :goto_6

    .line 357
    :cond_b
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    throw p2

    .line 361
    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    throw p2

    .line 365
    :cond_d
    iget-object v5, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 366
    .line 367
    if-eqz v5, :cond_16

    .line 368
    .line 369
    iget-object v6, v5, Lq8/Q4;->g0:Landroidx/compose/ui/platform/ComposeView;

    .line 370
    .line 371
    if-eqz v6, :cond_e

    .line 372
    .line 373
    sget-object v7, Lp1/i1$c;->a:Lp1/i1$c;

    .line 374
    .line 375
    invoke-virtual {v6, v7}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 376
    .line 377
    .line 378
    new-instance v7, Lcom/apple/android/music/common/fragment/s;

    .line 379
    .line 380
    invoke-direct {v7, p0, p3, v4}, Lcom/apple/android/music/common/fragment/s;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LO4/H;LF7/p;)V

    .line 381
    .line 382
    .line 383
    new-instance v8, LH0/h;

    .line 384
    .line 385
    const v9, 0x2a796a8f

    .line 386
    .line 387
    .line 388
    invoke-direct {v8, v9, v7, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v6, v8}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 392
    .line 393
    .line 394
    :cond_e
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    instance-of v7, v0, Lcom/apple/android/music/common/MainActivity;

    .line 399
    .line 400
    if-eqz v7, :cond_f

    .line 401
    .line 402
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 403
    .line 404
    goto :goto_5

    .line 405
    :cond_f
    move-object v0, p2

    .line 406
    :goto_5
    if-eqz v0, :cond_10

    .line 407
    .line 408
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    if-eqz v0, :cond_10

    .line 413
    .line 414
    new-instance v7, Lcom/apple/android/music/common/fragment/t;

    .line 415
    .line 416
    iget-object v5, v5, Lq8/Q4;->f0:Leightbitlab/com/blurview/BlurView;

    .line 417
    .line 418
    invoke-direct {v7, v6, v5}, Lcom/apple/android/music/common/fragment/t;-><init>(Landroidx/compose/ui/platform/ComposeView;Leightbitlab/com/blurview/BlurView;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v0, v7}, Landroidx/drawerlayout/widget/DrawerLayout;->a(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 422
    .line 423
    .line 424
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->M:Lcom/apple/android/music/common/fragment/k;

    .line 425
    .line 426
    if-nez v0, :cond_11

    .line 427
    .line 428
    new-instance v0, Lcom/apple/android/music/common/fragment/k;

    .line 429
    .line 430
    invoke-direct {v0, p0, p3, v4, v1}, Lcom/apple/android/music/common/fragment/k;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LO4/H;LF7/p;Lcom/apple/android/music/common/MainActivity;)V

    .line 431
    .line 432
    .line 433
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->M:Lcom/apple/android/music/common/fragment/k;

    .line 434
    .line 435
    :cond_11
    if-eqz v1, :cond_12

    .line 436
    .line 437
    invoke-virtual {v1}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 438
    .line 439
    .line 440
    move-result-object p3

    .line 441
    if-eqz p3, :cond_12

    .line 442
    .line 443
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->M:Lcom/apple/android/music/common/fragment/k;

    .line 444
    .line 445
    invoke-virtual {p3, v0}, Lcom/google/android/material/navigation/NavigationView;->setNavigationItemSelectedListener(Lcom/google/android/material/navigation/NavigationView$c;)V

    .line 446
    .line 447
    .line 448
    :cond_12
    :goto_6
    new-instance p3, Ljava/lang/ref/WeakReference;

    .line 449
    .line 450
    invoke-direct {p3, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$i;

    .line 454
    .line 455
    invoke-direct {v0, p3, p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$i;-><init>(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/common/fragment/MusicContentFragment;Z)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment$i;->c()V

    .line 459
    .line 460
    .line 461
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 462
    .line 463
    .line 464
    move-result-object p1

    .line 465
    invoke-virtual {p1, v0}, Landroidx/fragment/app/G;->b(Landroidx/fragment/app/G$p;)V

    .line 466
    .line 467
    .line 468
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment$i;

    .line 469
    .line 470
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 471
    .line 472
    if-eqz p1, :cond_15

    .line 473
    .line 474
    iget-object p1, p1, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 475
    .line 476
    if-eqz p1, :cond_13

    .line 477
    .line 478
    new-instance p3, LI/B0;

    .line 479
    .line 480
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 481
    .line 482
    .line 483
    invoke-static {p1, p3}, Lrf/A;->b(Landroid/view/View;Lrf/A$b;)V

    .line 484
    .line 485
    .line 486
    :cond_13
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 487
    .line 488
    if-eqz p0, :cond_14

    .line 489
    .line 490
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 491
    .line 492
    const-string p1, "getRoot(...)"

    .line 493
    .line 494
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    return-object p0

    .line 498
    :cond_14
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 499
    .line 500
    .line 501
    throw p2

    .line 502
    :cond_15
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    throw p2

    .line 506
    :cond_16
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    throw p2
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->k:Lcom/apple/android/music/common/fragment/MusicContentFragment$c;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->l:Lcom/apple/android/music/common/fragment/MusicContentFragment$d;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    sget-object v0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, LJ4/B;->m(Lz3/F$c;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-static {}, Lcom/apple/android/music/player/e;->release()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onDestroyView()V
    .locals 9

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v0, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->s1()Lcom/apple/android/music/common/NavTabsViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/NavTabsViewModel;->setTopNavTabsCoordinates(Lm1/A;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    instance-of v3, v0, Lcom/apple/android/music/common/MainActivity;

    .line 44
    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move-object v0, v2

    .line 51
    :goto_0
    if-eqz v0, :cond_7

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const/4 v4, 0x1

    .line 58
    if-eqz v3, :cond_1

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Landroidx/drawerlayout/widget/DrawerLayout;->setDrawerLockMode(I)V

    .line 61
    .line 62
    .line 63
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationView;->getHeaderCount()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    move v5, v1

    .line 74
    :goto_1
    if-ge v5, v3, :cond_3

    .line 75
    .line 76
    iget-object v6, v0, Lcom/google/android/material/navigation/NavigationView;->j:Lrf/l;

    .line 77
    .line 78
    iget-object v7, v6, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 79
    .line 80
    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    iget-object v8, v6, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 85
    .line 86
    invoke-virtual {v8, v7}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 87
    .line 88
    .line 89
    iget-object v7, v6, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 90
    .line 91
    invoke-virtual {v7}, Landroid/view/ViewGroup;->getChildCount()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-lez v7, :cond_2

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_2
    iget-object v7, v6, Lrf/l;->a:Lcom/google/android/material/internal/NavigationMenuView;

    .line 99
    .line 100
    iget v6, v6, Lrf/l;->b0:I

    .line 101
    .line 102
    invoke-virtual {v7}, Landroid/view/View;->getPaddingBottom()I

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    invoke-virtual {v7, v1, v6, v1, v8}, Landroid/view/View;->setPadding(IIII)V

    .line 107
    .line 108
    .line 109
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationView;->getMenu()Landroid/view/Menu;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    const-string v5, "getMenu(...)"

    .line 117
    .line 118
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v3}, Landroid/view/Menu;->size()I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    sub-int/2addr v3, v4

    .line 126
    :goto_3
    const/4 v4, -0x1

    .line 127
    if-ge v4, v3, :cond_6

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationView;->getMenu()Landroid/view/Menu;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v4, v3}, Landroid/view/Menu;->getItem(I)Landroid/view/MenuItem;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-eqz v6, :cond_4

    .line 141
    .line 142
    invoke-interface {v6}, Landroid/view/MenuItem;->getItemId()I

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    invoke-interface {v4, v6}, Landroid/view/Menu;->removeItem(I)V

    .line 147
    .line 148
    .line 149
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_4
    move-object v4, v2

    .line 153
    :goto_4
    if-eqz v4, :cond_5

    .line 154
    .line 155
    add-int/lit8 v3, v3, -0x1

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_5
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 159
    .line 160
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 161
    .line 162
    .line 163
    throw p0

    .line 164
    :cond_6
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-eqz v3, :cond_7

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    instance-of v1, v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 175
    .line 176
    if-eqz v1, :cond_7

    .line 177
    .line 178
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->e:Lcom/apple/android/music/common/fragment/p;

    .line 179
    .line 180
    if-eqz v1, :cond_7

    .line 181
    .line 182
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 183
    .line 184
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    if-eqz v0, :cond_7

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 191
    .line 192
    .line 193
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->f:Ljava/util/ArrayList;

    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 196
    .line 197
    .line 198
    iput-object v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->e:Lcom/apple/android/music/common/fragment/p;

    .line 199
    .line 200
    iput-object v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->M:Lcom/apple/android/music/common/fragment/k;

    .line 201
    .line 202
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->r1()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/fragment/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 10
    .line 11
    const-string v0, "binding"

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz p2, :cond_3

    .line 15
    .line 16
    sget-object v2, Lp1/i1$c;->a:Lp1/i1$c;

    .line 17
    .line 18
    iget-object p2, p2, Lq8/Q4;->e0:Landroidx/compose/ui/platform/ComposeView;

    .line 19
    .line 20
    invoke-virtual {p2, v2}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 21
    .line 22
    .line 23
    sget-object v2, Lcom/apple/android/music/common/fragment/b;->b:LH0/h;

    .line 24
    .line 25
    invoke-virtual {p2, v2}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v2, "getDecorView(...)"

    .line 45
    .line 46
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lcom/apple/android/music/common/fragment/h;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-direct {v2, p2, v3, v0}, Lcom/apple/android/music/common/fragment/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p2, Lq8/Q4;->Y:Leightbitlab/com/blurview/BlurView;

    .line 56
    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/fragment/h;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    :cond_0
    iget-object v0, p2, Lq8/Q4;->f0:Leightbitlab/com/blurview/BlurView;

    .line 63
    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/fragment/h;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :cond_1
    const-string v0, "miniPlayerBlur"

    .line 70
    .line 71
    iget-object p2, p2, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 72
    .line 73
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p2}, Lcom/apple/android/music/common/fragment/h;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/common/MainActivityViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/MutableLiveData;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    new-instance v2, LO4/v;

    .line 92
    .line 93
    const/4 v3, 0x1

    .line 94
    invoke-direct {v2, p0, v3, p1}, LO4/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    new-instance v3, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;

    .line 98
    .line 99
    invoke-direct {v3, v2}, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2, v0, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    const-string v0, "getViewLifecycleOwner(...)"

    .line 110
    .line 111
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    new-instance v2, Lcom/apple/android/music/common/fragment/v;

    .line 119
    .line 120
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/common/fragment/v;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Landroid/view/View;Lkotlin/coroutines/Continuation;)V

    .line 121
    .line 122
    .line 123
    const/4 p1, 0x3

    .line 124
    invoke-static {p2, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {p2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$p;

    .line 139
    .line 140
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$p;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p2, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-static {p2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$q;

    .line 158
    .line 159
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$q;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 160
    .line 161
    .line 162
    invoke-static {p2, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v1

    .line 170
    :cond_3
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v1
.end method

.method public final p1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->n1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->X:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v1, v2

    .line 24
    :goto_0
    sget-object v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 25
    .line 26
    if-eq v1, v3, :cond_2

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "getViewLifecycleOwner(...)"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/apple/android/music/common/fragment/MusicContentFragment$h;

    .line 44
    .line 45
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/fragment/MusicContentFragment$h;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x3

    .line 49
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0, v3, v2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_1
    invoke-static {}, LW7/d;->a()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f0a08c5

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    instance-of v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public final r1()Lcom/apple/android/music/common/MainActivityViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->x:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final s1()Lcom/apple/android/music/common/NavTabsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->y:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
