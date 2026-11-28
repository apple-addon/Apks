.class public final Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;
.super Lcom/apple/android/music/player/fragment/e;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;",
        "Lcom/apple/android/music/player/fragment/e;",
        "<init>",
        "()V",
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
.field public static final J0:Ljava/lang/String;

.field public static K0:Landroid/os/Parcelable;


# instance fields
.field public A0:[F

.field public B0:[I

.field public C0:[F

.field public D0:[Landroid/view/View;

.field public E0:Ljava/lang/String;

.field public final F0:LAh/a;

.field public final G0:Landroidx/lifecycle/d0;

.field public final H0:Landroidx/lifecycle/d0;

.field public final I0:LG8/w;

.field public l0:Z

.field public m0:Z

.field public n0:Z

.field public o0:Ljava/lang/Boolean;

.field public p0:Ljava/util/LinkedList;

.field public q0:Z

.field public r0:Lq8/oa;

.field public s0:Lcom/apple/android/music/player/E0;

.field public t0:Lea/a;

.field public u0:Lcom/apple/android/music/player/b;

.field public v0:Z

.field public w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

.field public x0:Z

.field public y0:Z

.field public z0:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, ".BUNDLE_RECYCLER_LAYOUT"

    .line 14
    .line 15
    invoke-static {v0, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/fragment/e;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 7
    .line 8
    new-instance v0, LAh/a;

    .line 9
    .line 10
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->F0:LAh/a;

    .line 14
    .line 15
    new-instance v0, LI/q0;

    .line 16
    .line 17
    const/4 v1, 0x4

    .line 18
    invoke-direct {v0, p0, v1}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$h;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$h;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 24
    .line 25
    .line 26
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 27
    .line 28
    new-instance v3, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$i;

    .line 29
    .line 30
    invoke-direct {v3, v1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$i;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$h;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 38
    .line 39
    const-class v3, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$j;

    .line 46
    .line 47
    invoke-direct {v4, v1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$j;-><init>(Lai/k;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$k;

    .line 51
    .line 52
    invoke-direct {v5, v1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$k;-><init>(Lai/k;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->G0:Landroidx/lifecycle/d0;

    .line 60
    .line 61
    const-class v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 62
    .line 63
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$e;

    .line 68
    .line 69
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$e;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$f;

    .line 73
    .line 74
    invoke-direct {v2, p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$f;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 75
    .line 76
    .line 77
    new-instance v3, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$g;

    .line 78
    .line 79
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$g;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->H0:Landroidx/lifecycle/d0;

    .line 87
    .line 88
    new-instance v0, LG8/w;

    .line 89
    .line 90
    const/4 v1, 0x6

    .line 91
    invoke-direct {v0, p0, v1}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->I0:LG8/w;

    .line 95
    .line 96
    return-void
.end method

.method public static final newInstance(Landroid/os/Bundle;)Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final D0()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 2
    .line 3
    if-eqz p0, :cond_7

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const-string v1, "queueSheetBinding"

    .line 7
    .line 8
    if-eqz p0, :cond_6

    .line 9
    .line 10
    iget-object v2, p0, Lq8/oa;->Z:Lq8/d8;

    .line 11
    .line 12
    iget-object v3, v2, Lq8/d8;->c0:Landroid/widget/LinearLayout;

    .line 13
    .line 14
    if-eqz p0, :cond_5

    .line 15
    .line 16
    iget-object v4, p0, Lq8/oa;->a0:Lq8/h8;

    .line 17
    .line 18
    iget-object v4, v4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 19
    .line 20
    if-eqz p0, :cond_4

    .line 21
    .line 22
    iget-object v5, v2, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    iget-object v2, v2, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 27
    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lq8/oa;->Y:Landroid/widget/FrameLayout;

    .line 35
    .line 36
    iget-object v1, p0, Lq8/oa;->e0:Landroid/widget/FrameLayout;

    .line 37
    .line 38
    iget-object p0, p0, Lq8/oa;->d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 39
    .line 40
    const/4 v6, 0x7

    .line 41
    new-array v6, v6, [Landroid/view/View;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    aput-object v3, v6, v7

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    aput-object v4, v6, v3

    .line 48
    .line 49
    const/4 v3, 0x2

    .line 50
    aput-object v5, v6, v3

    .line 51
    .line 52
    const/4 v3, 0x3

    .line 53
    aput-object v2, v6, v3

    .line 54
    .line 55
    const/4 v2, 0x4

    .line 56
    aput-object v1, v6, v2

    .line 57
    .line 58
    const/4 v1, 0x5

    .line 59
    aput-object p0, v6, v1

    .line 60
    .line 61
    const/4 p0, 0x6

    .line 62
    aput-object v0, v6, p0

    .line 63
    .line 64
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v0

    .line 89
    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_7
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 98
    .line 99
    return-object p0
.end method

.method public final D1()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/e;->D1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lq8/oa;->q0(Lcom/apple/android/music/player/e1;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 23
    .line 24
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    throw p0

    .line 29
    :cond_1
    return-void
.end method

.method public final O(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)Ljava/util/Map;
    .locals 5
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
    const-string v0, "destination"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/util/ArrayMap;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/util/ArrayMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v3, "queueSheetBinding"

    .line 15
    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    iget-object v1, v1, Lq8/oa;->Z:Lq8/d8;

    .line 19
    .line 20
    iget-object v1, v1, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 21
    .line 22
    sget-object v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_CONTAINER:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 23
    .line 24
    invoke-virtual {p1, v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-interface {v0, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v1, v1, Lq8/oa;->Z:Lq8/d8;

    .line 36
    .line 37
    iget-object v1, v1, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 38
    .line 39
    sget-object v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_IMAGE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 40
    .line 41
    invoke-virtual {p1, v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-interface {v0, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 49
    .line 50
    if-eqz p0, :cond_0

    .line 51
    .line 52
    iget-object p0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 53
    .line 54
    iget-object p0, p0, Lq8/d8;->e0:Landroid/view/TextureView;

    .line 55
    .line 56
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->VIDEO_SURFACE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 57
    .line 58
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v2

    .line 70
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v2

    .line 74
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v2
.end method

.method public final P1()Lcom/apple/android/music/player/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->s0:Lcom/apple/android/music/player/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final Q1(I)Landroid/animation/Animator;
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->B0:[I

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 18
    .line 19
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v1, Landroid/view/animation/AccelerateInterpolator;

    .line 27
    .line 28
    invoke-direct {v1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    new-instance v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;

    .line 35
    .line 36
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$a;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-object v0

    .line 43
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final R1()Landroid/view/View;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 4
    .line 5
    const-string v1, "getRoot(...)"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "queueSheetBinding"

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 17
    .line 18
    iget-object p0, p0, Lq8/t2;->Y:Lq8/nb;

    .line 19
    .line 20
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 21
    .line 22
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v2

    .line 30
    :cond_1
    if-eqz p0, :cond_2

    .line 31
    .line 32
    iget-object p0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 33
    .line 34
    iget-object p0, p0, Lq8/t2;->h0:Lq8/pb;

    .line 35
    .line 36
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 37
    .line 38
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v2
.end method

.method public final S1()Landroid/view/View;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 8
    .line 9
    const-string v0, "getRoot(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method

.method public final T1()Landroid/view/View;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final U1()LDh/e;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/e<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->I0:LG8/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final V1(Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final W1()Z
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const-string v5, "queueSheetBinding"

    .line 8
    .line 9
    if-eqz v3, :cond_4

    .line 10
    .line 11
    iget-object v3, v3, Lq8/oa;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 12
    .line 13
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 18
    .line 19
    if-eqz v6, :cond_3

    .line 20
    .line 21
    iget-object v6, v6, Lq8/oa;->Y:Landroid/widget/FrameLayout;

    .line 22
    .line 23
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    sub-int v6, v3, v6

    .line 28
    .line 29
    sget-object v7, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    const v8, 0x7f070559

    .line 40
    .line 41
    .line 42
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    add-int/2addr v6, v7

    .line 47
    iget-object v8, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 48
    .line 49
    if-eqz v8, :cond_2

    .line 50
    .line 51
    iget-object v8, v8, Lq8/oa;->d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 52
    .line 53
    invoke-virtual {v8, v2, v6}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d(II)V

    .line 54
    .line 55
    .line 56
    const/high16 v8, -0x1000000

    .line 57
    .line 58
    filled-new-array {v8, v2, v2}, [I

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    iput-object v9, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->z0:[I

    .line 63
    .line 64
    int-to-float v7, v7

    .line 65
    int-to-float v6, v6

    .line 66
    div-float/2addr v7, v6

    .line 67
    const/4 v6, 0x0

    .line 68
    const/high16 v10, 0x3f800000    # 1.0f

    .line 69
    .line 70
    new-array v11, v1, [F

    .line 71
    .line 72
    aput v6, v11, v2

    .line 73
    .line 74
    aput v7, v11, v0

    .line 75
    .line 76
    const/4 v6, 0x2

    .line 77
    aput v10, v11, v6

    .line 78
    .line 79
    iput-object v11, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->A0:[F

    .line 80
    .line 81
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 82
    .line 83
    if-eqz v6, :cond_1

    .line 84
    .line 85
    iget-object v4, v6, Lq8/oa;->d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 86
    .line 87
    invoke-virtual {v4, v9, v11}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b([I[F)V

    .line 88
    .line 89
    .line 90
    filled-new-array {v8, v8, v8}, [I

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    iput-object v4, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->B0:[I

    .line 95
    .line 96
    new-array v1, v1, [F

    .line 97
    .line 98
    fill-array-data v1, :array_0

    .line 99
    .line 100
    .line 101
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->C0:[F

    .line 102
    .line 103
    if-lez v3, :cond_0

    .line 104
    .line 105
    return v0

    .line 106
    :cond_0
    return v2

    .line 107
    :cond_1
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v4

    .line 111
    :cond_2
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw v4

    .line 115
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw v4

    .line 119
    :cond_4
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw v4

    .line 123
    :array_0
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final X1(I)V
    .locals 4

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, LJ4/B;->g()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "getSessionExtras(...)"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 24
    .line 25
    iput-boolean v0, v2, Lcom/apple/android/music/player/Y0;->Y:Z

    .line 26
    .line 27
    const/16 v0, 0x43

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 30
    .line 31
    .line 32
    const-string v0, "com.apple.android.music.playback.playbackstate.EXTRA_NUM_REPEATABLE_TRACKS"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    invoke-interface {v2}, Lcom/apple/android/music/model/PlaybackItem;->getTrackNumber()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v2, v3

    .line 57
    :goto_0
    invoke-virtual {v0, p1, v2}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateNumberOfMoreSongsTitle(ILjava/lang/Integer;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->e2()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v0, v2, p1}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateRepeatModeTitle(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->v0:Z

    .line 72
    .line 73
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 74
    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 78
    .line 79
    invoke-virtual {p1, p0}, Lq8/oa;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_1
    const-string p0, "queueSheetBinding"

    .line 84
    .line 85
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v3

    .line 89
    :cond_2
    return-void
.end method

.method public final a2()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b2(Lz3/y;Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/fragment/e$c;)V
    .locals 3

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v0, v1

    .line 17
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->E0:Ljava/lang/String;

    .line 18
    .line 19
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/player/fragment/e;->b2(Lz3/y;Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/fragment/e$c;)V

    .line 20
    .line 21
    .line 22
    iget-boolean p3, p3, Lcom/apple/android/music/player/fragment/e$c;->a:Z

    .line 23
    .line 24
    if-eqz p3, :cond_8

    .line 25
    .line 26
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 27
    .line 28
    const-string v0, "queueSheetBinding"

    .line 29
    .line 30
    if-eqz p3, :cond_7

    .line 31
    .line 32
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 33
    .line 34
    invoke-virtual {p3, v2}, Lq8/oa;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 35
    .line 36
    .line 37
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 38
    .line 39
    if-eqz p3, :cond_6

    .line 40
    .line 41
    iget-object p3, p3, Lq8/oa;->Z:Lq8/d8;

    .line 42
    .line 43
    iget-object p3, p3, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 46
    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/4 v2, 0x0

    .line 52
    :goto_1
    invoke-virtual {p3, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 53
    .line 54
    .line 55
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 56
    .line 57
    if-eqz p3, :cond_5

    .line 58
    .line 59
    invoke-virtual {p3, p2}, Lq8/oa;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    const-string p2, "com.apple.android.music.playback.metadata.ARTIST_ID"

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    move-object p1, v1

    .line 74
    :goto_2
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 75
    .line 76
    if-eqz p2, :cond_4

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Lq8/oa;->setArtistId(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 82
    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->e2()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateContinuePlayingSubtitle(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_3
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v1

    .line 104
    :cond_4
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v1

    .line 108
    :cond_5
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v1

    .line 112
    :cond_6
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v1

    .line 116
    :cond_7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v1

    .line 120
    :cond_8
    return-void
.end method

.method public final c2(Lz3/M;)V
    .locals 2

    .line 1
    new-instance v0, LX3/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1, p1}, LX3/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->p0:Ljava/util/LinkedList;

    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/player/fragment/p;

    .line 22
    .line 23
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/player/fragment/p;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;LX3/l;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    invoke-virtual {p1, v0}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final d2(Lcom/apple/android/medialibrary/results/l;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 26
    .line 27
    .line 28
    new-instance p1, LC3/h0;

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    invoke-direct {p1, p0, v1, v0}, LC3/h0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->p0:Ljava/util/LinkedList;

    .line 35
    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    new-instance v1, Lcom/apple/android/music/player/fragment/r;

    .line 49
    .line 50
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/player/fragment/r;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;LC3/h0;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void

    .line 57
    :cond_3
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final e2()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p0, v1

    .line 20
    :goto_0
    if-eqz p0, :cond_1

    .line 21
    .line 22
    const-string v0, "com.apple.android.music.playback.playbackstate.EXTRA_SOURCE_CONTAINER_TITLE"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    return-object v1
.end method

.method public final f1()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->D0:[Landroid/view/View;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, [Landroid/view/View;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->k([Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->G0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final g2()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->q0:Z

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    const/4 v1, 0x0

    .line 27
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->q0:Z

    .line 28
    .line 29
    new-instance p0, Lcom/apple/android/music/metrics/a;

    .line 30
    .line 31
    const-string v1, "NowPlaying"

    .line 32
    .line 33
    const-string v3, "UpNext"

    .line 34
    .line 35
    invoke-direct {p0, v1, v3, v0}, Lcom/apple/android/music/metrics/a;-><init>(Ljava/lang/String;Ljava/lang/String;LN8/q;)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 39
    .line 40
    invoke-static {p0, v2}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "queueMainContent"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final m1()Lcom/apple/android/music/player/PlayerTransitionImageView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 6
    .line 7
    iget-object p0, p0, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 8
    .line 9
    const-string v0, "thumbnail"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method

.method public final n1()Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/oa;->b0:Lq8/t2;

    .line 6
    .line 7
    iget-object p0, p0, Lq8/t2;->Z:Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 8
    .line 9
    const-string v0, "mediaRouteButton"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method

.method public final o1()[Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->D0:[Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->F0:LAh/a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->k0()Lzh/m;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v1, LI3/w;

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    invoke-direct {v1, p0, v2}, LI3/w;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    new-instance v2, LI3/x;

    .line 32
    .line 33
    const/4 v3, 0x5

    .line 34
    invoke-direct {v2, p0, v3}, LI3/x;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1, v1, v2}, Lcom/apple/android/music/common/fragment/a;->bindToUIAndSubscribeSingle(Lzh/m;LDh/e;LDh/e;)LAh/b;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    sget-object p1, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 46
    .line 47
    new-instance v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$b;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$b;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    new-instance p0, LKh/o;

    .line 56
    .line 57
    invoke-direct {p0, p1, v1}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$c;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$c;

    .line 61
    .line 62
    new-instance v1, Lcom/apple/android/music/common/D0;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p0, p1, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final onBottomSheetSlide(F)V
    .locals 2

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->y0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget v1, v1, Lea/a;->n:I

    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-virtual {p1, v1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string p0, "adapter"

    .line 23
    .line 24
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    throw p0

    .line 29
    :cond_1
    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->y0:Z

    .line 30
    .line 31
    :cond_2
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/player/e1;->d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 9
    .line 10
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 12

    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "inflater"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->p0:Ljava/util/LinkedList;

    .line 13
    .line 14
    const-wide/16 v1, 0x1

    .line 15
    .line 16
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-virtual {p0, v1, v2, v3}, Landroidx/fragment/app/o;->postponeEnterTransition(JLjava/util/concurrent/TimeUnit;)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x1

    .line 23
    if-eqz p3, :cond_1

    .line 24
    .line 25
    sget-object v3, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p3, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    invoke-virtual {p3, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    sput-object p3, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->K0:Landroid/os/Parcelable;

    .line 38
    .line 39
    :cond_0
    iput-boolean v2, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->l0:Z

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->l0:Z

    .line 43
    .line 44
    :goto_0
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->v0:Z

    .line 45
    .line 46
    new-instance p3, Lea/a;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    const-string v4, "requireContext(...)"

    .line 53
    .line 54
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    const-string v6, "getViewLifecycleOwner(...)"

    .line 62
    .line 63
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 67
    .line 68
    const-string v7, "viewController"

    .line 69
    .line 70
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->H0:Landroidx/lifecycle/d0;

    .line 74
    .line 75
    invoke-virtual {v7}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    check-cast v7, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 80
    .line 81
    invoke-direct {p3, v3, v5, v6, v7}, Lea/a;-><init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/player/e1;Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;)V

    .line 82
    .line 83
    .line 84
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 85
    .line 86
    new-instance p3, Lcom/apple/android/music/player/E0;

    .line 87
    .line 88
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    const-string v6, "adapter"

    .line 92
    .line 93
    if-eqz v3, :cond_1b

    .line 94
    .line 95
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 96
    .line 97
    invoke-direct {p3, v3, v7}, Lcom/apple/android/music/player/E0;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/player/e1;)V

    .line 98
    .line 99
    .line 100
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->s0:Lcom/apple/android/music/player/E0;

    .line 101
    .line 102
    const v3, 0x7f0d047b

    .line 103
    .line 104
    .line 105
    invoke-static {p1, v3, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Lq8/oa;

    .line 110
    .line 111
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 112
    .line 113
    const-string p2, "queueSheetBinding"

    .line 114
    .line 115
    if-eqz p1, :cond_1a

    .line 116
    .line 117
    iget-object p1, p1, Lq8/oa;->Z:Lq8/d8;

    .line 118
    .line 119
    iget-object p1, p1, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 120
    .line 121
    new-instance p3, LI3/u;

    .line 122
    .line 123
    invoke-direct {p3, p0}, LI3/u;-><init>(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, p3}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnResourceAction(Lcom/apple/android/music/player/PlayerTransitionImageView$b;)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 130
    .line 131
    if-eqz p1, :cond_19

    .line 132
    .line 133
    iget-object p1, p1, Lq8/oa;->Z:Lq8/d8;

    .line 134
    .line 135
    iget-object p1, p1, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 136
    .line 137
    new-instance p3, LI3/v;

    .line 138
    .line 139
    const/16 v3, 0x8

    .line 140
    .line 141
    invoke-direct {p3, p0, v3}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, p3}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnLoadFailedAction(Lcom/apple/android/music/player/PlayerTransitionImageView$a;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 148
    .line 149
    if-eqz p1, :cond_18

    .line 150
    .line 151
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 152
    .line 153
    invoke-virtual {p1, p3}, Lq8/oa;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 154
    .line 155
    .line 156
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 157
    .line 158
    if-eqz p1, :cond_17

    .line 159
    .line 160
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 161
    .line 162
    invoke-virtual {p1, p3}, Lq8/oa;->q0(Lcom/apple/android/music/player/e1;)V

    .line 163
    .line 164
    .line 165
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 166
    .line 167
    if-eqz p1, :cond_16

    .line 168
    .line 169
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 170
    .line 171
    if-eqz p3, :cond_15

    .line 172
    .line 173
    iget-object p1, p1, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 174
    .line 175
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 179
    .line 180
    .line 181
    new-instance p1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 182
    .line 183
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 184
    .line 185
    .line 186
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 187
    .line 188
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 189
    .line 190
    if-eqz p3, :cond_14

    .line 191
    .line 192
    iget-object p3, p3, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 193
    .line 194
    invoke-virtual {p3, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 195
    .line 196
    .line 197
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 198
    .line 199
    if-eqz p1, :cond_13

    .line 200
    .line 201
    iget-object p1, p1, Lq8/oa;->Z:Lq8/d8;

    .line 202
    .line 203
    iget-object p1, p1, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 204
    .line 205
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 206
    .line 207
    if-eqz p3, :cond_2

    .line 208
    .line 209
    move p3, v2

    .line 210
    goto :goto_1

    .line 211
    :cond_2
    move p3, v1

    .line 212
    :goto_1
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 213
    .line 214
    .line 215
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 216
    .line 217
    if-eqz p1, :cond_12

    .line 218
    .line 219
    iget-object p1, p1, Lq8/oa;->b0:Lq8/t2;

    .line 220
    .line 221
    iget-object p1, p1, Lq8/t2;->e0:Landroid/widget/ImageView;

    .line 222
    .line 223
    const-string p3, "playerQueue"

    .line 224
    .line 225
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setSelected(Z)V

    .line 229
    .line 230
    .line 231
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 232
    .line 233
    if-eqz p1, :cond_11

    .line 234
    .line 235
    iget-object p3, p1, Lq8/oa;->Z:Lq8/d8;

    .line 236
    .line 237
    iget-object v3, p3, Lq8/d8;->c0:Landroid/widget/LinearLayout;

    .line 238
    .line 239
    iget-object v7, p1, Lq8/oa;->a0:Lq8/h8;

    .line 240
    .line 241
    iget-object v7, v7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 242
    .line 243
    iget-object v8, p1, Lq8/oa;->b0:Lq8/t2;

    .line 244
    .line 245
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 246
    .line 247
    iget-object p1, p1, Lq8/oa;->e0:Landroid/widget/FrameLayout;

    .line 248
    .line 249
    iget-object v9, p3, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 250
    .line 251
    iget-object v10, p3, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 252
    .line 253
    const/4 v11, 0x6

    .line 254
    new-array v11, v11, [Landroid/view/View;

    .line 255
    .line 256
    aput-object v3, v11, v1

    .line 257
    .line 258
    aput-object v7, v11, v2

    .line 259
    .line 260
    aput-object v9, v11, v0

    .line 261
    .line 262
    const/4 v3, 0x3

    .line 263
    aput-object v10, v11, v3

    .line 264
    .line 265
    const/4 v3, 0x4

    .line 266
    aput-object p1, v11, v3

    .line 267
    .line 268
    const/4 p1, 0x5

    .line 269
    aput-object v8, v11, p1

    .line 270
    .line 271
    iput-object v11, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->D0:[Landroid/view/View;

    .line 272
    .line 273
    iget-object p1, p3, Lq8/d8;->e0:Landroid/view/TextureView;

    .line 274
    .line 275
    iget-object p3, p3, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 276
    .line 277
    new-array v3, v0, [Landroid/view/View;

    .line 278
    .line 279
    aput-object p3, v3, v1

    .line 280
    .line 281
    aput-object p1, v3, v2

    .line 282
    .line 283
    :goto_2
    if-ge v1, v0, :cond_3

    .line 284
    .line 285
    aget-object p1, v3, v1

    .line 286
    .line 287
    invoke-virtual {p1, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 288
    .line 289
    .line 290
    new-instance p3, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$d;

    .line 291
    .line 292
    invoke-direct {p3}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 293
    .line 294
    .line 295
    invoke-virtual {p1, p3}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 296
    .line 297
    .line 298
    add-int/2addr v1, v2

    .line 299
    goto :goto_2

    .line 300
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    const p3, 0x7f0603d2

    .line 305
    .line 306
    .line 307
    invoke-virtual {p1, p3}, Landroid/content/Context;->getColor(I)I

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->w1()V

    .line 311
    .line 312
    .line 313
    new-instance p1, Lcom/apple/android/music/player/b;

    .line 314
    .line 315
    new-instance p3, Lcom/apple/android/music/player/z0;

    .line 316
    .line 317
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 325
    .line 326
    if-eqz v2, :cond_10

    .line 327
    .line 328
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    invoke-direct {p3, v1, v2, v3}, Lcom/apple/android/music/player/z0;-><init>(Landroid/content/Context;Lea/a;Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;)V

    .line 333
    .line 334
    .line 335
    invoke-direct {p1, p3}, Lcom/apple/android/music/player/b;-><init>(Lcom/apple/android/music/player/z0;)V

    .line 336
    .line 337
    .line 338
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->u0:Lcom/apple/android/music/player/b;

    .line 339
    .line 340
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 341
    .line 342
    if-eqz p3, :cond_f

    .line 343
    .line 344
    iget-object p3, p3, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 345
    .line 346
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 347
    .line 348
    .line 349
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 350
    .line 351
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->u0:Lcom/apple/android/music/player/b;

    .line 352
    .line 353
    if-eqz p3, :cond_e

    .line 354
    .line 355
    iput-object p3, p1, Lcom/apple/android/music/player/e1;->W:Landroidx/recyclerview/widget/p;

    .line 356
    .line 357
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 358
    .line 359
    if-eqz p3, :cond_d

    .line 360
    .line 361
    iget-object v1, p3, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 362
    .line 363
    iput-object v1, p1, Lcom/apple/android/music/player/e1;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 364
    .line 365
    const-string p1, "controls"

    .line 366
    .line 367
    iget-object p3, p3, Lq8/oa;->Y:Landroid/widget/FrameLayout;

    .line 368
    .line 369
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {p3}, Landroid/view/View;->isLaidOut()Z

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    if-eqz p1, :cond_5

    .line 377
    .line 378
    invoke-virtual {p3}, Landroid/view/View;->isLayoutRequested()Z

    .line 379
    .line 380
    .line 381
    move-result p1

    .line 382
    if-nez p1, :cond_5

    .line 383
    .line 384
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 385
    .line 386
    if-eqz p1, :cond_4

    .line 387
    .line 388
    const-string v1, "queueMainContent"

    .line 389
    .line 390
    iget-object p1, p1, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 391
    .line 392
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    .line 396
    .line 397
    .line 398
    move-result p3

    .line 399
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 408
    .line 409
    .line 410
    move-result v3

    .line 411
    invoke-virtual {p1, v1, v2, v3, p3}, Landroid/view/View;->setPadding(IIII)V

    .line 412
    .line 413
    .line 414
    goto :goto_3

    .line 415
    :cond_4
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    throw v5

    .line 419
    :cond_5
    new-instance p1, Lcom/apple/android/music/player/fragment/s;

    .line 420
    .line 421
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/s;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {p3, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 425
    .line 426
    .line 427
    :goto_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getEnterTransition()Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    instance-of p3, p1, Lv5/p;

    .line 432
    .line 433
    if-eqz p3, :cond_6

    .line 434
    .line 435
    check-cast p1, Lv5/p;

    .line 436
    .line 437
    goto :goto_4

    .line 438
    :cond_6
    move-object p1, v5

    .line 439
    :goto_4
    if-eqz p1, :cond_7

    .line 440
    .line 441
    new-instance p3, Lcom/apple/android/music/player/fragment/u;

    .line 442
    .line 443
    invoke-direct {p3, p1, p0}, Lcom/apple/android/music/player/fragment/u;-><init>(Lv5/p;Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {p1, p3}, Lv5/p;->a(Lv5/p$d;)V

    .line 447
    .line 448
    .line 449
    goto :goto_5

    .line 450
    :cond_7
    iput-object v5, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->p0:Ljava/util/LinkedList;

    .line 451
    .line 452
    :goto_5
    new-instance p1, Lcom/apple/android/music/player/fragment/C;

    .line 453
    .line 454
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/C;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 455
    .line 456
    .line 457
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 458
    .line 459
    if-eqz p3, :cond_c

    .line 460
    .line 461
    iget-object p3, p3, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 462
    .line 463
    invoke-virtual {p3, p1}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 464
    .line 465
    .line 466
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 467
    .line 468
    if-eqz p3, :cond_b

    .line 469
    .line 470
    new-instance v1, Lcom/apple/android/music/player/fragment/y;

    .line 471
    .line 472
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/player/fragment/y;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;Lcom/apple/android/music/player/fragment/C;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {p3, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 476
    .line 477
    .line 478
    new-instance p1, Lcom/apple/android/music/player/fragment/B;

    .line 479
    .line 480
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/B;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 481
    .line 482
    .line 483
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 484
    .line 485
    .line 486
    move-result-object p3

    .line 487
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->F0:LAh/a;

    .line 488
    .line 489
    if-eqz p3, :cond_8

    .line 490
    .line 491
    check-cast p3, Lcom/apple/android/medialibrary/library/a;

    .line 492
    .line 493
    sget-object v2, LWh/a;->c:LOh/f;

    .line 494
    .line 495
    iget-object p3, p3, Lcom/apple/android/medialibrary/library/a;->t:LXh/b;

    .line 496
    .line 497
    invoke-virtual {p3, v2}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 498
    .line 499
    .line 500
    move-result-object p3

    .line 501
    invoke-virtual {p3, p1}, Lzh/i;->d(Lzh/k;)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v1, p1}, LAh/a;->c(LAh/b;)Z

    .line 505
    .line 506
    .line 507
    goto :goto_6

    .line 508
    :cond_8
    sget-object p3, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 509
    .line 510
    new-instance v2, LZc/c;

    .line 511
    .line 512
    invoke-direct {v2, p1, p0}, LZc/c;-><init>(Lcom/apple/android/music/player/fragment/B;Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 516
    .line 517
    .line 518
    new-instance p1, LKh/o;

    .line 519
    .line 520
    invoke-direct {p1, p3, v2}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 521
    .line 522
    .line 523
    sget-object p3, Lcom/apple/android/music/player/fragment/A;->a:Lcom/apple/android/music/player/fragment/A;

    .line 524
    .line 525
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 526
    .line 527
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    invoke-virtual {p1, p3, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 535
    .line 536
    .line 537
    move-result-object p1

    .line 538
    invoke-virtual {v1, p1}, LAh/a;->c(LAh/b;)Z

    .line 539
    .line 540
    .line 541
    :goto_6
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 542
    .line 543
    if-eqz p1, :cond_a

    .line 544
    .line 545
    iget-object p1, p1, Lq8/oa;->Z:Lq8/d8;

    .line 546
    .line 547
    iget-object p1, p1, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 548
    .line 549
    new-instance p3, Lbb/d;

    .line 550
    .line 551
    invoke-direct {p3, p0, v0}, Lbb/d;-><init>(Ljava/lang/Object;I)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->S1()Landroid/view/View;

    .line 558
    .line 559
    .line 560
    move-result-object p1

    .line 561
    new-instance p3, Lcom/apple/android/music/player/fragment/z;

    .line 562
    .line 563
    invoke-direct {p3, p0}, Lcom/apple/android/music/player/fragment/z;-><init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 567
    .line 568
    .line 569
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 570
    .line 571
    if-eqz p0, :cond_9

    .line 572
    .line 573
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 574
    .line 575
    const-string p1, "getRoot(...)"

    .line 576
    .line 577
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    return-object p0

    .line 581
    :cond_9
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    throw v5

    .line 585
    :cond_a
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    throw v5

    .line 589
    :cond_b
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    throw v5

    .line 593
    :cond_c
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    throw v5

    .line 597
    :cond_d
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    throw v5

    .line 601
    :cond_e
    const-string p0, "itemTouchHelper"

    .line 602
    .line 603
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    throw v5

    .line 607
    :cond_f
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    throw v5

    .line 611
    :cond_10
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    throw v5

    .line 615
    :cond_11
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    throw v5

    .line 619
    :cond_12
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    throw v5

    .line 623
    :cond_13
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    throw v5

    .line 627
    :cond_14
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    throw v5

    .line 631
    :cond_15
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    throw v5

    .line 635
    :cond_16
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    throw v5

    .line 639
    :cond_17
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    throw v5

    .line 643
    :cond_18
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    throw v5

    .line 647
    :cond_19
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    throw v5

    .line 651
    :cond_1a
    invoke-static {p2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    throw v5

    .line 655
    :cond_1b
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 656
    .line 657
    .line 658
    throw v5
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/m;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->v0:Z

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->F0:LAh/a;

    .line 11
    .line 12
    invoke-virtual {v0}, LAh/a;->d()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->getDataItems()Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onHiddenChanged(Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    xor-int/lit8 v1, p1, 0x1

    .line 9
    .line 10
    iget-object v0, v0, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 18
    .line 19
    new-instance v0, LI3/y;

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    invoke-direct {v0, p0, v1}, LI3/y;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v1, 0x1f4

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const/4 p1, 0x3

    .line 32
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->g2()V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    :cond_2
    const-string p0, "queueSheetBinding"

    .line 43
    .line 44
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 p0, 0x0

    .line 48
    throw p0
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/m;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->q0:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->g2()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v1

    .line 26
    :goto_0
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->w0()Landroid/os/Parcelable;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :cond_1
    sget-object p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1, p0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/fragment/e;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->f2()Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->getDataItems()Landroidx/lifecycle/MutableLiveData;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, LI/E0;

    .line 22
    .line 23
    const/4 v1, 0x6

    .line 24
    invoke-direct {v0, p0, v1}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$sam$androidx_lifecycle_Observer$0;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->g2()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final q1()LN8/e;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-nez p0, :cond_0

    .line 26
    .line 27
    new-instance p0, LN8/b;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    :cond_0
    new-instance v0, LN8/e;

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string v3, "UpNext"

    .line 39
    .line 40
    invoke-direct {v0, v3, v2, v1, p0}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 41
    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_1
    return-object v1
.end method

.method public final s1()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 6
    .line 7
    iget-object p0, p0, Lq8/d8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    const-string v0, "miniPlayerSubtitle"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method

.method public final t1()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 6
    .line 7
    iget-object p0, p0, Lq8/d8;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    const-string v0, "miniPlayerTitle"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method

.method public final u1()Landroid/view/TextureView;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lq8/oa;->Z:Lq8/d8;

    .line 11
    .line 12
    iget-object p0, p0, Lq8/d8;->e0:Landroid/view/TextureView;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v1

    .line 21
    :cond_1
    return-object v1
.end method

.method public final x1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final y1(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->y1(I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->y0:Z

    .line 6
    .line 7
    return-void
.end method

.method public final z1(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/e;->z1(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->q0:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->g2()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
