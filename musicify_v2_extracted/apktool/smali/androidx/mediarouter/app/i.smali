.class public final Landroidx/mediarouter/app/i;
.super Landroidx/appcompat/app/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/mediarouter/app/i$j;,
        Landroidx/mediarouter/app/i$k;,
        Landroidx/mediarouter/app/i$h;,
        Landroidx/mediarouter/app/i$l;,
        Landroidx/mediarouter/app/i$m;,
        Landroidx/mediarouter/app/i$i;
    }
.end annotation


# static fields
.field public static final R0:I


# instance fields
.field public A0:Landroid/net/Uri;

.field public B0:Z

.field public C0:Landroid/graphics/Bitmap;

.field public D0:I

.field public E0:Z

.field public F0:Z

.field public G0:Z

.field public H:Landroid/widget/Button;

.field public H0:Z

.field public I0:Z

.field public J0:I

.field public K0:I

.field public L:Landroid/widget/Button;

.field public L0:I

.field public M:Landroid/widget/ImageButton;

.field public M0:Landroid/view/animation/Interpolator;

.field public final N0:Landroid/view/animation/Interpolator;

.field public final O0:Landroid/view/animation/Interpolator;

.field public final P0:Landroid/view/accessibility/AccessibilityManager;

.field public Q:Landroidx/mediarouter/app/MediaRouteExpandCollapseButton;

.field public final Q0:Landroidx/mediarouter/app/i$a;

.field public T:Landroid/widget/FrameLayout;

.field public U:Landroid/widget/LinearLayout;

.field public V:Landroid/widget/FrameLayout;

.field public W:Landroid/widget/ImageView;

.field public X:Landroid/widget/TextView;

.field public Y:Landroid/widget/TextView;

.field public Z:Landroid/widget/TextView;

.field public final a0:Z

.field public final b0:Z

.field public c0:Landroid/widget/LinearLayout;

.field public d0:Landroid/widget/RelativeLayout;

.field public e0:Landroid/widget/LinearLayout;

.field public f0:Landroid/view/View;

.field public final g:LN4/m;

.field public g0:Landroidx/mediarouter/app/OverlayListView;

.field public final h:Landroidx/mediarouter/app/i$k;

.field public h0:Landroidx/mediarouter/app/i$m;

.field public i0:Ljava/util/ArrayList;

.field public final j:LN4/m$g;

.field public j0:Ljava/util/HashSet;

.field public final k:Landroid/content/Context;

.field public k0:Ljava/util/HashSet;

.field public l:Z

.field public l0:Ljava/util/HashSet;

.field public m0:Landroid/widget/SeekBar;

.field public n0:Landroidx/mediarouter/app/i$l;

.field public o0:LN4/m$g;

.field public p0:I

.field public q0:I

.field public r0:I

.field public final s0:I

.field public t0:Ljava/util/HashMap;

.field public u0:Landroid/support/v4/media/session/MediaControllerCompat;

.field public final v0:Landroidx/mediarouter/app/i$j;

.field public w0:Landroid/support/v4/media/session/PlaybackStateCompat;

.field public x:Z

.field public x0:Landroid/support/v4/media/MediaDescriptionCompat;

.field public y:I

.field public y0:Landroidx/mediarouter/app/i$i;

.field public z0:Landroid/graphics/Bitmap;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "MediaRouteCtrlDialog"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    const-wide/16 v1, 0x1e

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    long-to-int v0, v0

    .line 16
    sput v0, Landroidx/mediarouter/app/i;->R0:I

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p2, p1, v0}, Landroidx/mediarouter/app/s;->a(ILandroid/content/Context;Z)Landroid/view/ContextThemeWrapper;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const p2, 0x7f0403e8

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2}, Landroidx/mediarouter/app/s;->g(Landroid/content/Context;I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Landroidx/mediarouter/app/s;->e(Landroid/content/Context;)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/appcompat/app/d;-><init>(Landroid/view/ContextThemeWrapper;I)V

    .line 20
    .line 21
    .line 22
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->a0:Z

    .line 23
    .line 24
    new-instance p2, Landroidx/mediarouter/app/i$a;

    .line 25
    .line 26
    invoke-direct {p2, p0}, Landroidx/mediarouter/app/i$a;-><init>(Landroidx/mediarouter/app/i;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Landroidx/mediarouter/app/i;->Q0:Landroidx/mediarouter/app/i$a;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iput-object p2, p0, Landroidx/mediarouter/app/i;->k:Landroid/content/Context;

    .line 36
    .line 37
    new-instance v0, Landroidx/mediarouter/app/i$j;

    .line 38
    .line 39
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/i$j;-><init>(Landroidx/mediarouter/app/i;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Landroidx/mediarouter/app/i;->v0:Landroidx/mediarouter/app/i$j;

    .line 43
    .line 44
    invoke-static {p2}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Landroidx/mediarouter/app/i;->g:LN4/m;

    .line 49
    .line 50
    invoke-static {}, LN4/m;->h()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->b0:Z

    .line 55
    .line 56
    new-instance v0, Landroidx/mediarouter/app/i$k;

    .line 57
    .line 58
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/i$k;-><init>(Landroidx/mediarouter/app/i;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Landroidx/mediarouter/app/i;->h:Landroidx/mediarouter/app/i$k;

    .line 62
    .line 63
    invoke-static {}, LN4/m;->g()LN4/m$g;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Landroidx/mediarouter/app/i;->j:LN4/m$g;

    .line 68
    .line 69
    invoke-static {}, LN4/m;->e()Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0, v0}, Landroidx/mediarouter/app/i;->o(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const v1, 0x7f070413

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iput v0, p0, Landroidx/mediarouter/app/i;->s0:I

    .line 88
    .line 89
    const-string v0, "accessibility"

    .line 90
    .line 91
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    check-cast p2, Landroid/view/accessibility/AccessibilityManager;

    .line 96
    .line 97
    iput-object p2, p0, Landroidx/mediarouter/app/i;->P0:Landroid/view/accessibility/AccessibilityManager;

    .line 98
    .line 99
    const p2, 0x7f0c0015

    .line 100
    .line 101
    .line 102
    invoke-static {p1, p2}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    iput-object p2, p0, Landroidx/mediarouter/app/i;->N0:Landroid/view/animation/Interpolator;

    .line 107
    .line 108
    const p2, 0x7f0c0014

    .line 109
    .line 110
    .line 111
    invoke-static {p1, p2}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iput-object p1, p0, Landroidx/mediarouter/app/i;->O0:Landroid/view/animation/Interpolator;

    .line 116
    .line 117
    return-void
.end method

.method public static n(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final f(Landroid/view/View;I)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 6
    .line 7
    new-instance v1, Landroidx/mediarouter/app/i$g;

    .line 8
    .line 9
    invoke-direct {v1, p1, v0, p2}, Landroidx/mediarouter/app/i$g;-><init>(Landroid/view/View;II)V

    .line 10
    .line 11
    .line 12
    iget p2, p0, Landroidx/mediarouter/app/i;->J0:I

    .line 13
    .line 14
    int-to-long v2, p2

    .line 15
    invoke-virtual {v1, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Landroidx/mediarouter/app/i;->M0:Landroid/view/animation/Interpolator;

    .line 19
    .line 20
    invoke-virtual {v1, p0}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->x0:Landroid/support/v4/media/MediaDescriptionCompat;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method public final i(Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    iget-object v3, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 10
    .line 11
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x1

    .line 16
    if-ge v2, v3, :cond_1

    .line 17
    .line 18
    iget-object v3, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 19
    .line 20
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    add-int v5, v0, v2

    .line 25
    .line 26
    iget-object v6, p0, Landroidx/mediarouter/app/i;->h0:Landroidx/mediarouter/app/i$m;

    .line 27
    .line 28
    invoke-virtual {v6, v5}, Landroid/widget/ArrayAdapter;->getItem(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    check-cast v5, LN4/m$g;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iget-object v6, p0, Landroidx/mediarouter/app/i;->j0:Ljava/util/HashSet;

    .line 37
    .line 38
    if-eqz v6, :cond_0

    .line 39
    .line 40
    invoke-virtual {v6, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const v5, 0x7f0a0b6a

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Landroid/widget/LinearLayout;

    .line 55
    .line 56
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    new-instance v5, Landroid/view/animation/AnimationSet;

    .line 60
    .line 61
    invoke-direct {v5, v4}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    .line 62
    .line 63
    .line 64
    new-instance v6, Landroid/view/animation/AlphaAnimation;

    .line 65
    .line 66
    const/high16 v7, 0x3f800000    # 1.0f

    .line 67
    .line 68
    invoke-direct {v6, v7, v7}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    .line 69
    .line 70
    .line 71
    const-wide/16 v7, 0x0

    .line 72
    .line 73
    invoke-virtual {v6, v7, v8}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, v6}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    .line 77
    .line 78
    .line 79
    new-instance v6, Landroid/view/animation/TranslateAnimation;

    .line 80
    .line 81
    const/4 v9, 0x0

    .line 82
    invoke-direct {v6, v9, v9, v9, v9}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6, v7, v8}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5, v4}, Landroid/view/animation/AnimationSet;->setFillAfter(Z)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, v4}, Landroid/view/animation/Animation;->setFillEnabled(Z)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Landroid/view/View;->clearAnimation()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3, v5}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 98
    .line 99
    .line 100
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 104
    .line 105
    iget-object v0, v0, Landroidx/mediarouter/app/OverlayListView;->a:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    :cond_2
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_3

    .line 116
    .line 117
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    check-cast v2, Landroidx/mediarouter/app/OverlayListView$a;

    .line 122
    .line 123
    iput-boolean v4, v2, Landroidx/mediarouter/app/OverlayListView$a;->j:Z

    .line 124
    .line 125
    iput-boolean v4, v2, Landroidx/mediarouter/app/OverlayListView$a;->k:Z

    .line 126
    .line 127
    iget-object v2, v2, Landroidx/mediarouter/app/OverlayListView$a;->l:Landroidx/mediarouter/app/f;

    .line 128
    .line 129
    if-eqz v2, :cond_2

    .line 130
    .line 131
    iget-object v3, v2, Landroidx/mediarouter/app/f;->b:Landroidx/mediarouter/app/i;

    .line 132
    .line 133
    iget-object v5, v3, Landroidx/mediarouter/app/i;->l0:Ljava/util/HashSet;

    .line 134
    .line 135
    iget-object v2, v2, Landroidx/mediarouter/app/f;->a:LN4/m$g;

    .line 136
    .line 137
    invoke-virtual {v5, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    iget-object v2, v3, Landroidx/mediarouter/app/i;->h0:Landroidx/mediarouter/app/i$m;

    .line 141
    .line 142
    invoke-virtual {v2}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_3
    if-nez p1, :cond_4

    .line 147
    .line 148
    invoke-virtual {p0, v1}, Landroidx/mediarouter/app/i;->j(Z)V

    .line 149
    .line 150
    .line 151
    :cond_4
    return-void
.end method

.method public final j(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/mediarouter/app/i;->j0:Ljava/util/HashSet;

    .line 3
    .line 4
    iput-object v0, p0, Landroidx/mediarouter/app/i;->k0:Ljava/util/HashSet;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->H0:Z

    .line 8
    .line 9
    iget-boolean v1, p0, Landroidx/mediarouter/app/i;->I0:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->I0:Z

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/i;->t(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final k(II)I
    .locals 1

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    if-lt p1, p2, :cond_0

    .line 4
    .line 5
    iget p0, p0, Landroidx/mediarouter/app/i;->y:I

    .line 6
    .line 7
    int-to-float p0, p0

    .line 8
    int-to-float p2, p2

    .line 9
    mul-float/2addr p0, p2

    .line 10
    int-to-float p1, p1

    .line 11
    :goto_0
    div-float/2addr p0, p1

    .line 12
    add-float/2addr p0, v0

    .line 13
    float-to-int p0, p0

    .line 14
    return p0

    .line 15
    :cond_0
    iget p0, p0, Landroidx/mediarouter/app/i;->y:I

    .line 16
    .line 17
    int-to-float p0, p0

    .line 18
    const/high16 p1, 0x41100000    # 9.0f

    .line 19
    .line 20
    mul-float/2addr p0, p1

    .line 21
    const/high16 p1, 0x41800000    # 16.0f

    .line 22
    .line 23
    goto :goto_0
.end method

.method public final l(Z)I
    .locals 2

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/mediarouter/app/i;->c0:Landroid/widget/LinearLayout;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Landroidx/mediarouter/app/i;->c0:Landroid/widget/LinearLayout;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    add-int/2addr v1, v0

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Landroidx/mediarouter/app/i;->d0:Landroid/widget/RelativeLayout;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    add-int/2addr v1, v0

    .line 36
    :cond_2
    iget-object v0, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    iget-object v0, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    add-int/2addr v1, v0

    .line 51
    :cond_3
    if-eqz p1, :cond_4

    .line 52
    .line 53
    iget-object p1, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_4

    .line 60
    .line 61
    iget-object p0, p0, Landroidx/mediarouter/app/i;->f0:Landroid/view/View;

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    add-int/2addr p0, v1

    .line 68
    return p0

    .line 69
    :cond_4
    return v1
.end method

.method public final m()Z
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/i;->j:LN4/m$g;

    .line 2
    .line 3
    invoke-virtual {p0}, LN4/m$g;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/4 v0, 0x1

    .line 20
    if-le p0, v0, :cond_0

    .line 21
    .line 22
    return v0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final o(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->u0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/mediarouter/app/i;->v0:Landroidx/mediarouter/app/i$j;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/MediaControllerCompat;->e(Landroid/support/v4/media/session/MediaControllerCompat$a;)V

    .line 9
    .line 10
    .line 11
    iput-object v2, p0, Landroidx/mediarouter/app/i;->u0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 12
    .line 13
    :cond_0
    if-nez p1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-boolean v0, p0, Landroidx/mediarouter/app/i;->x:Z

    .line 17
    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    :goto_0
    return-void

    .line 21
    :cond_2
    new-instance v0, Landroid/support/v4/media/session/MediaControllerCompat;

    .line 22
    .line 23
    iget-object v3, p0, Landroidx/mediarouter/app/i;->k:Landroid/content/Context;

    .line 24
    .line 25
    invoke-direct {v0, v3, p1}, Landroid/support/v4/media/session/MediaControllerCompat;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Landroidx/mediarouter/app/i;->u0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/support/v4/media/session/MediaControllerCompat;->d(Landroid/support/v4/media/session/MediaControllerCompat$a;Landroid/os/Handler;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Landroidx/mediarouter/app/i;->u0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/support/v4/media/session/MediaControllerCompat;->b()Landroid/support/v4/media/MediaMetadataCompat;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    invoke-virtual {p1}, Landroid/support/v4/media/MediaMetadataCompat;->a()Landroid/support/v4/media/MediaDescriptionCompat;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :goto_1
    iput-object v2, p0, Landroidx/mediarouter/app/i;->x0:Landroid/support/v4/media/MediaDescriptionCompat;

    .line 47
    .line 48
    iget-object p1, p0, Landroidx/mediarouter/app/i;->u0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/support/v4/media/session/MediaControllerCompat;->c()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->r()V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/i;->q(Z)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->x:Z

    .line 6
    .line 7
    sget-object v0, LN4/l;->c:LN4/l;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    iget-object v2, p0, Landroidx/mediarouter/app/i;->g:LN4/m;

    .line 11
    .line 12
    iget-object v3, p0, Landroidx/mediarouter/app/i;->h:Landroidx/mediarouter/app/i$k;

    .line 13
    .line 14
    invoke-virtual {v2, v0, v3, v1}, LN4/m;->a(LN4/l;LN4/m$a;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, LN4/m;->e()Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Landroidx/mediarouter/app/i;->o(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/d;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const v0, 0x106000d

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 12
    .line 13
    .line 14
    const p1, 0x7f0d0450

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lk/r;->setContentView(I)V

    .line 18
    .line 19
    .line 20
    const p1, 0x102001b

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/16 v0, 0x8

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    new-instance p1, Landroidx/mediarouter/app/i$h;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Landroidx/mediarouter/app/i$h;-><init>(Landroidx/mediarouter/app/i;)V

    .line 35
    .line 36
    .line 37
    const v1, 0x7f0a07e9

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/FrameLayout;

    .line 45
    .line 46
    iput-object v1, p0, Landroidx/mediarouter/app/i;->T:Landroid/widget/FrameLayout;

    .line 47
    .line 48
    new-instance v2, Landroidx/mediarouter/app/i$b;

    .line 49
    .line 50
    invoke-direct {v2, p0}, Landroidx/mediarouter/app/i$b;-><init>(Landroidx/mediarouter/app/i;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    const v1, 0x7f0a07e8

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Landroid/widget/LinearLayout;

    .line 64
    .line 65
    iput-object v1, p0, Landroidx/mediarouter/app/i;->U:Landroid/widget/LinearLayout;

    .line 66
    .line 67
    new-instance v2, Landroidx/mediarouter/app/i$c;

    .line 68
    .line 69
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Landroidx/mediarouter/app/i;->k:Landroid/content/Context;

    .line 76
    .line 77
    const v2, 0x7f04016d

    .line 78
    .line 79
    .line 80
    invoke-static {v1, v2}, Landroidx/mediarouter/app/s;->f(Landroid/content/Context;I)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    const v4, 0x1010031

    .line 85
    .line 86
    .line 87
    invoke-static {v1, v4}, Landroidx/mediarouter/app/s;->f(Landroid/content/Context;I)I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-static {v3, v4}, Ln2/a;->d(II)D

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    const-wide/high16 v6, 0x4008000000000000L    # 3.0

    .line 96
    .line 97
    cmpg-double v4, v4, v6

    .line 98
    .line 99
    if-gez v4, :cond_0

    .line 100
    .line 101
    const v3, 0x7f04014d

    .line 102
    .line 103
    .line 104
    invoke-static {v1, v3}, Landroidx/mediarouter/app/s;->f(Landroid/content/Context;I)I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    :cond_0
    const v4, 0x102001a

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v4}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, Landroid/widget/Button;

    .line 116
    .line 117
    iput-object v4, p0, Landroidx/mediarouter/app/i;->H:Landroid/widget/Button;

    .line 118
    .line 119
    const v5, 0x7f140719

    .line 120
    .line 121
    .line 122
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(I)V

    .line 123
    .line 124
    .line 125
    iget-object v4, p0, Landroidx/mediarouter/app/i;->H:Landroid/widget/Button;

    .line 126
    .line 127
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 128
    .line 129
    .line 130
    iget-object v4, p0, Landroidx/mediarouter/app/i;->H:Landroid/widget/Button;

    .line 131
    .line 132
    invoke-virtual {v4, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    const v4, 0x1020019

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, v4}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    check-cast v4, Landroid/widget/Button;

    .line 143
    .line 144
    iput-object v4, p0, Landroidx/mediarouter/app/i;->L:Landroid/widget/Button;

    .line 145
    .line 146
    const v5, 0x7f140720

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(I)V

    .line 150
    .line 151
    .line 152
    iget-object v4, p0, Landroidx/mediarouter/app/i;->L:Landroid/widget/Button;

    .line 153
    .line 154
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 155
    .line 156
    .line 157
    iget-object v3, p0, Landroidx/mediarouter/app/i;->L:Landroid/widget/Button;

    .line 158
    .line 159
    invoke-virtual {v3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    .line 161
    .line 162
    const v3, 0x7f0a07ed

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Landroid/widget/TextView;

    .line 170
    .line 171
    iput-object v3, p0, Landroidx/mediarouter/app/i;->Z:Landroid/widget/TextView;

    .line 172
    .line 173
    const v3, 0x7f0a07e0

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    check-cast v3, Landroid/widget/ImageButton;

    .line 181
    .line 182
    invoke-virtual {v3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 183
    .line 184
    .line 185
    const v3, 0x7f0a07e6

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    check-cast v3, Landroid/widget/FrameLayout;

    .line 193
    .line 194
    const v3, 0x7f0a07e7

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    check-cast v3, Landroid/widget/FrameLayout;

    .line 202
    .line 203
    iput-object v3, p0, Landroidx/mediarouter/app/i;->V:Landroid/widget/FrameLayout;

    .line 204
    .line 205
    new-instance v3, Landroidx/mediarouter/app/i$d;

    .line 206
    .line 207
    invoke-direct {v3, p0}, Landroidx/mediarouter/app/i$d;-><init>(Landroidx/mediarouter/app/i;)V

    .line 208
    .line 209
    .line 210
    const v4, 0x7f0a07bd

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0, v4}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    check-cast v4, Landroid/widget/ImageView;

    .line 218
    .line 219
    iput-object v4, p0, Landroidx/mediarouter/app/i;->W:Landroid/widget/ImageView;

    .line 220
    .line 221
    invoke-virtual {v4, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 222
    .line 223
    .line 224
    const v4, 0x7f0a07e5

    .line 225
    .line 226
    .line 227
    invoke-virtual {p0, v4}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    invoke-virtual {v4, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 232
    .line 233
    .line 234
    const v3, 0x7f0a07ec

    .line 235
    .line 236
    .line 237
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    check-cast v3, Landroid/widget/LinearLayout;

    .line 242
    .line 243
    iput-object v3, p0, Landroidx/mediarouter/app/i;->c0:Landroid/widget/LinearLayout;

    .line 244
    .line 245
    const v3, 0x7f0a07e1

    .line 246
    .line 247
    .line 248
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    iput-object v3, p0, Landroidx/mediarouter/app/i;->f0:Landroid/view/View;

    .line 253
    .line 254
    const v3, 0x7f0a07f4

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 262
    .line 263
    iput-object v3, p0, Landroidx/mediarouter/app/i;->d0:Landroid/widget/RelativeLayout;

    .line 264
    .line 265
    const v3, 0x7f0a07e4

    .line 266
    .line 267
    .line 268
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    check-cast v3, Landroid/widget/TextView;

    .line 273
    .line 274
    iput-object v3, p0, Landroidx/mediarouter/app/i;->X:Landroid/widget/TextView;

    .line 275
    .line 276
    const v3, 0x7f0a07e3

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    check-cast v3, Landroid/widget/TextView;

    .line 284
    .line 285
    iput-object v3, p0, Landroidx/mediarouter/app/i;->Y:Landroid/widget/TextView;

    .line 286
    .line 287
    const v3, 0x7f0a07e2

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, v3}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    check-cast v3, Landroid/widget/ImageButton;

    .line 295
    .line 296
    iput-object v3, p0, Landroidx/mediarouter/app/i;->M:Landroid/widget/ImageButton;

    .line 297
    .line 298
    invoke-virtual {v3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 299
    .line 300
    .line 301
    const p1, 0x7f0a07f6

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0, p1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    check-cast p1, Landroid/widget/LinearLayout;

    .line 309
    .line 310
    iput-object p1, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 311
    .line 312
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 313
    .line 314
    .line 315
    const p1, 0x7f0a07f9

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0, p1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    check-cast p1, Landroid/widget/SeekBar;

    .line 323
    .line 324
    iput-object p1, p0, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 325
    .line 326
    iget-object v0, p0, Landroidx/mediarouter/app/i;->j:LN4/m$g;

    .line 327
    .line 328
    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    new-instance p1, Landroidx/mediarouter/app/i$l;

    .line 332
    .line 333
    invoke-direct {p1, p0}, Landroidx/mediarouter/app/i$l;-><init>(Landroidx/mediarouter/app/i;)V

    .line 334
    .line 335
    .line 336
    iput-object p1, p0, Landroidx/mediarouter/app/i;->n0:Landroidx/mediarouter/app/i$l;

    .line 337
    .line 338
    iget-object v3, p0, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 339
    .line 340
    invoke-virtual {v3, p1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 341
    .line 342
    .line 343
    const p1, 0x7f0a07f7

    .line 344
    .line 345
    .line 346
    invoke-virtual {p0, p1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    check-cast p1, Landroidx/mediarouter/app/OverlayListView;

    .line 351
    .line 352
    iput-object p1, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 353
    .line 354
    new-instance p1, Ljava/util/ArrayList;

    .line 355
    .line 356
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 357
    .line 358
    .line 359
    iput-object p1, p0, Landroidx/mediarouter/app/i;->i0:Ljava/util/ArrayList;

    .line 360
    .line 361
    new-instance p1, Landroidx/mediarouter/app/i$m;

    .line 362
    .line 363
    iget-object v3, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 364
    .line 365
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    iget-object v4, p0, Landroidx/mediarouter/app/i;->i0:Ljava/util/ArrayList;

    .line 370
    .line 371
    invoke-direct {p1, p0, v3, v4}, Landroidx/mediarouter/app/i$m;-><init>(Landroidx/mediarouter/app/i;Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 372
    .line 373
    .line 374
    iput-object p1, p0, Landroidx/mediarouter/app/i;->h0:Landroidx/mediarouter/app/i$m;

    .line 375
    .line 376
    iget-object v3, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 377
    .line 378
    invoke-virtual {v3, p1}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 379
    .line 380
    .line 381
    new-instance p1, Ljava/util/HashSet;

    .line 382
    .line 383
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 384
    .line 385
    .line 386
    iput-object p1, p0, Landroidx/mediarouter/app/i;->l0:Ljava/util/HashSet;

    .line 387
    .line 388
    iget-object p1, p0, Landroidx/mediarouter/app/i;->c0:Landroid/widget/LinearLayout;

    .line 389
    .line 390
    iget-object v3, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 391
    .line 392
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->m()Z

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    invoke-static {v1, v2}, Landroidx/mediarouter/app/s;->f(Landroid/content/Context;I)I

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    const v5, 0x7f04016f

    .line 401
    .line 402
    .line 403
    invoke-static {v1, v5}, Landroidx/mediarouter/app/s;->f(Landroid/content/Context;I)I

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    if-eqz v4, :cond_1

    .line 408
    .line 409
    invoke-static {v1}, Landroidx/mediarouter/app/s;->b(Landroid/content/Context;)I

    .line 410
    .line 411
    .line 412
    move-result v4

    .line 413
    const/high16 v6, -0x22000000

    .line 414
    .line 415
    if-ne v4, v6, :cond_1

    .line 416
    .line 417
    const/4 v4, -0x1

    .line 418
    move v5, v2

    .line 419
    move v2, v4

    .line 420
    :cond_1
    invoke-virtual {p1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v3, v5}, Landroid/view/View;->setBackgroundColor(I)V

    .line 424
    .line 425
    .line 426
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    invoke-virtual {v3, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    iget-object p1, p0, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 441
    .line 442
    check-cast p1, Landroidx/mediarouter/app/MediaRouteVolumeSlider;

    .line 443
    .line 444
    iget-object v2, p0, Landroidx/mediarouter/app/i;->c0:Landroid/widget/LinearLayout;

    .line 445
    .line 446
    invoke-static {v1}, Landroidx/mediarouter/app/s;->b(Landroid/content/Context;)I

    .line 447
    .line 448
    .line 449
    move-result v3

    .line 450
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 451
    .line 452
    .line 453
    move-result v4

    .line 454
    const/16 v5, 0xff

    .line 455
    .line 456
    if-eq v4, v5, :cond_2

    .line 457
    .line 458
    invoke-virtual {v2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    check-cast v2, Ljava/lang/Integer;

    .line 463
    .line 464
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 465
    .line 466
    .line 467
    move-result v2

    .line 468
    invoke-static {v3, v2}, Ln2/a;->g(II)I

    .line 469
    .line 470
    .line 471
    move-result v3

    .line 472
    :cond_2
    invoke-virtual {p1, v3, v3}, Landroidx/mediarouter/app/MediaRouteVolumeSlider;->a(II)V

    .line 473
    .line 474
    .line 475
    new-instance p1, Ljava/util/HashMap;

    .line 476
    .line 477
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 478
    .line 479
    .line 480
    iput-object p1, p0, Landroidx/mediarouter/app/i;->t0:Ljava/util/HashMap;

    .line 481
    .line 482
    iget-object v2, p0, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 483
    .line 484
    invoke-virtual {p1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    const p1, 0x7f0a07ea

    .line 488
    .line 489
    .line 490
    invoke-virtual {p0, p1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 491
    .line 492
    .line 493
    move-result-object p1

    .line 494
    check-cast p1, Landroidx/mediarouter/app/MediaRouteExpandCollapseButton;

    .line 495
    .line 496
    iput-object p1, p0, Landroidx/mediarouter/app/i;->Q:Landroidx/mediarouter/app/MediaRouteExpandCollapseButton;

    .line 497
    .line 498
    new-instance v0, Landroidx/mediarouter/app/i$e;

    .line 499
    .line 500
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/i$e;-><init>(Landroidx/mediarouter/app/i;)V

    .line 501
    .line 502
    .line 503
    iput-object v0, p1, Landroidx/mediarouter/app/MediaRouteExpandCollapseButton;->j:Landroid/view/View$OnClickListener;

    .line 504
    .line 505
    iget-boolean p1, p0, Landroidx/mediarouter/app/i;->G0:Z

    .line 506
    .line 507
    if-eqz p1, :cond_3

    .line 508
    .line 509
    iget-object p1, p0, Landroidx/mediarouter/app/i;->N0:Landroid/view/animation/Interpolator;

    .line 510
    .line 511
    goto :goto_0

    .line 512
    :cond_3
    iget-object p1, p0, Landroidx/mediarouter/app/i;->O0:Landroid/view/animation/Interpolator;

    .line 513
    .line 514
    :goto_0
    iput-object p1, p0, Landroidx/mediarouter/app/i;->M0:Landroid/view/animation/Interpolator;

    .line 515
    .line 516
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 517
    .line 518
    .line 519
    move-result-object p1

    .line 520
    const v0, 0x7f0b0051

    .line 521
    .line 522
    .line 523
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 524
    .line 525
    .line 526
    move-result p1

    .line 527
    iput p1, p0, Landroidx/mediarouter/app/i;->J0:I

    .line 528
    .line 529
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    const v0, 0x7f0b0052

    .line 534
    .line 535
    .line 536
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 537
    .line 538
    .line 539
    move-result p1

    .line 540
    iput p1, p0, Landroidx/mediarouter/app/i;->K0:I

    .line 541
    .line 542
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 543
    .line 544
    .line 545
    move-result-object p1

    .line 546
    const v0, 0x7f0b0053

    .line 547
    .line 548
    .line 549
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 550
    .line 551
    .line 552
    move-result p1

    .line 553
    iput p1, p0, Landroidx/mediarouter/app/i;->L0:I

    .line 554
    .line 555
    const/4 p1, 0x1

    .line 556
    iput-boolean p1, p0, Landroidx/mediarouter/app/i;->l:Z

    .line 557
    .line 558
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->s()V

    .line 559
    .line 560
    .line 561
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->g:LN4/m;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/mediarouter/app/i;->h:Landroidx/mediarouter/app/i$k;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LN4/m;->j(LN4/m$a;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Landroidx/mediarouter/app/i;->o(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->x:Z

    .line 14
    .line 15
    invoke-super {p0}, Landroid/app/Dialog;->onDetachedFromWindow()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v1, 0x18

    .line 6
    .line 7
    if-ne p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/d;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_1
    :goto_0
    iget-boolean p2, p0, Landroidx/mediarouter/app/i;->b0:Z

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-nez p2, :cond_2

    .line 19
    .line 20
    iget-boolean p2, p0, Landroidx/mediarouter/app/i;->G0:Z

    .line 21
    .line 22
    if-nez p2, :cond_4

    .line 23
    .line 24
    :cond_2
    if-ne p1, v0, :cond_3

    .line 25
    .line 26
    const/4 p1, -0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_3
    move p1, v1

    .line 29
    :goto_1
    iget-object p0, p0, Landroidx/mediarouter/app/i;->j:LN4/m$g;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LN4/m$g;->k(I)V

    .line 32
    .line 33
    .line 34
    :cond_4
    return v1
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x18

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/d;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 16
    return p0
.end method

.method public final q(Z)V
    .locals 12

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->o0:LN4/m$g;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Landroidx/mediarouter/app/i;->E0:Z

    .line 7
    .line 8
    iget-boolean v0, p0, Landroidx/mediarouter/app/i;->F0:Z

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput-boolean p1, p0, Landroidx/mediarouter/app/i;->F0:Z

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->E0:Z

    .line 16
    .line 17
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->F0:Z

    .line 18
    .line 19
    iget-object v2, p0, Landroidx/mediarouter/app/i;->j:LN4/m$g;

    .line 20
    .line 21
    invoke-virtual {v2}, LN4/m$g;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1e

    .line 26
    .line 27
    invoke-virtual {v2}, LN4/m$g;->d()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    goto/16 :goto_12

    .line 34
    .line 35
    :cond_1
    iget-boolean v3, p0, Landroidx/mediarouter/app/i;->l:Z

    .line 36
    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    iget-object v3, p0, Landroidx/mediarouter/app/i;->Z:Landroid/widget/TextView;

    .line 41
    .line 42
    iget-object v4, v2, LN4/m$g;->d:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    iget-object v3, p0, Landroidx/mediarouter/app/i;->H:Landroid/widget/Button;

    .line 48
    .line 49
    iget-boolean v4, v2, LN4/m$g;->j:Z

    .line 50
    .line 51
    const/16 v5, 0x8

    .line 52
    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    move v4, v0

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    move v4, v5

    .line 58
    :goto_0
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    iget-boolean v3, p0, Landroidx/mediarouter/app/i;->B0:Z

    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    if-eqz v3, :cond_5

    .line 65
    .line 66
    iget-object v3, p0, Landroidx/mediarouter/app/i;->C0:Landroid/graphics/Bitmap;

    .line 67
    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    iget-object v3, p0, Landroidx/mediarouter/app/i;->C0:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    iget-object v3, p0, Landroidx/mediarouter/app/i;->W:Landroid/widget/ImageView;

    .line 83
    .line 84
    iget-object v6, p0, Landroidx/mediarouter/app/i;->C0:Landroid/graphics/Bitmap;

    .line 85
    .line 86
    invoke-virtual {v3, v6}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 87
    .line 88
    .line 89
    iget-object v3, p0, Landroidx/mediarouter/app/i;->W:Landroid/widget/ImageView;

    .line 90
    .line 91
    iget v6, p0, Landroidx/mediarouter/app/i;->D0:I

    .line 92
    .line 93
    invoke-virtual {v3, v6}, Landroid/view/View;->setBackgroundColor(I)V

    .line 94
    .line 95
    .line 96
    :goto_1
    iput-boolean v0, p0, Landroidx/mediarouter/app/i;->B0:Z

    .line 97
    .line 98
    iput-object v4, p0, Landroidx/mediarouter/app/i;->C0:Landroid/graphics/Bitmap;

    .line 99
    .line 100
    iput v0, p0, Landroidx/mediarouter/app/i;->D0:I

    .line 101
    .line 102
    :cond_5
    iget-boolean v3, p0, Landroidx/mediarouter/app/i;->b0:Z

    .line 103
    .line 104
    if-nez v3, :cond_7

    .line 105
    .line 106
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->m()Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_7

    .line 111
    .line 112
    iget-object v3, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 113
    .line 114
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 115
    .line 116
    .line 117
    iput-boolean v1, p0, Landroidx/mediarouter/app/i;->G0:Z

    .line 118
    .line 119
    iget-object v3, p0, Landroidx/mediarouter/app/i;->g0:Landroidx/mediarouter/app/OverlayListView;

    .line 120
    .line 121
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    iget-boolean v3, p0, Landroidx/mediarouter/app/i;->G0:Z

    .line 125
    .line 126
    if-eqz v3, :cond_6

    .line 127
    .line 128
    iget-object v3, p0, Landroidx/mediarouter/app/i;->N0:Landroid/view/animation/Interpolator;

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_6
    iget-object v3, p0, Landroidx/mediarouter/app/i;->O0:Landroid/view/animation/Interpolator;

    .line 132
    .line 133
    :goto_2
    iput-object v3, p0, Landroidx/mediarouter/app/i;->M0:Landroid/view/animation/Interpolator;

    .line 134
    .line 135
    invoke-virtual {p0, v0}, Landroidx/mediarouter/app/i;->t(Z)V

    .line 136
    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_7
    iget-boolean v6, p0, Landroidx/mediarouter/app/i;->G0:Z

    .line 140
    .line 141
    if-eqz v6, :cond_8

    .line 142
    .line 143
    if-eqz v3, :cond_b

    .line 144
    .line 145
    :cond_8
    iget-boolean v3, p0, Landroidx/mediarouter/app/i;->a0:Z

    .line 146
    .line 147
    if-eqz v3, :cond_b

    .line 148
    .line 149
    invoke-virtual {v2}, LN4/m$g;->e()Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_9

    .line 154
    .line 155
    invoke-static {}, LN4/m;->h()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-nez v3, :cond_9

    .line 160
    .line 161
    move v3, v0

    .line 162
    goto :goto_3

    .line 163
    :cond_9
    iget v3, v2, LN4/m$g;->o:I

    .line 164
    .line 165
    :goto_3
    if-ne v3, v1, :cond_b

    .line 166
    .line 167
    iget-object v3, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 168
    .line 169
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-ne v3, v5, :cond_c

    .line 174
    .line 175
    iget-object v3, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 176
    .line 177
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    iget-object v3, p0, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 181
    .line 182
    iget v6, v2, LN4/m$g;->q:I

    .line 183
    .line 184
    invoke-virtual {v3, v6}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 185
    .line 186
    .line 187
    iget-object v3, p0, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 188
    .line 189
    iget v6, v2, LN4/m$g;->p:I

    .line 190
    .line 191
    invoke-virtual {v3, v6}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 192
    .line 193
    .line 194
    iget-object v3, p0, Landroidx/mediarouter/app/i;->Q:Landroidx/mediarouter/app/MediaRouteExpandCollapseButton;

    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->m()Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    if-eqz v6, :cond_a

    .line 201
    .line 202
    move v6, v0

    .line 203
    goto :goto_4

    .line 204
    :cond_a
    move v6, v5

    .line 205
    :goto_4
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 206
    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_b
    iget-object v3, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 210
    .line 211
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 212
    .line 213
    .line 214
    :cond_c
    :goto_5
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->h()Z

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    if-eqz v3, :cond_1d

    .line 219
    .line 220
    iget-object v3, p0, Landroidx/mediarouter/app/i;->x0:Landroid/support/v4/media/MediaDescriptionCompat;

    .line 221
    .line 222
    if-nez v3, :cond_d

    .line 223
    .line 224
    move-object v3, v4

    .line 225
    goto :goto_6

    .line 226
    :cond_d
    iget-object v3, v3, Landroid/support/v4/media/MediaDescriptionCompat;->b:Ljava/lang/CharSequence;

    .line 227
    .line 228
    :goto_6
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 229
    .line 230
    .line 231
    move-result v6

    .line 232
    iget-object v7, p0, Landroidx/mediarouter/app/i;->x0:Landroid/support/v4/media/MediaDescriptionCompat;

    .line 233
    .line 234
    if-nez v7, :cond_e

    .line 235
    .line 236
    goto :goto_7

    .line 237
    :cond_e
    iget-object v4, v7, Landroid/support/v4/media/MediaDescriptionCompat;->c:Ljava/lang/CharSequence;

    .line 238
    .line 239
    :goto_7
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    iget v2, v2, LN4/m$g;->r:I

    .line 244
    .line 245
    const/4 v8, -0x1

    .line 246
    if-eq v2, v8, :cond_f

    .line 247
    .line 248
    iget-object v2, p0, Landroidx/mediarouter/app/i;->X:Landroid/widget/TextView;

    .line 249
    .line 250
    const v3, 0x7f140716

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 254
    .line 255
    .line 256
    :goto_8
    move v3, v0

    .line 257
    move v2, v1

    .line 258
    goto :goto_b

    .line 259
    :cond_f
    iget-object v2, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 260
    .line 261
    if-eqz v2, :cond_14

    .line 262
    .line 263
    iget v2, v2, Landroid/support/v4/media/session/PlaybackStateCompat;->a:I

    .line 264
    .line 265
    if-nez v2, :cond_10

    .line 266
    .line 267
    goto :goto_a

    .line 268
    :cond_10
    if-eqz v6, :cond_11

    .line 269
    .line 270
    if-eqz v7, :cond_11

    .line 271
    .line 272
    iget-object v2, p0, Landroidx/mediarouter/app/i;->X:Landroid/widget/TextView;

    .line 273
    .line 274
    const v3, 0x7f14071b

    .line 275
    .line 276
    .line 277
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 278
    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_11
    if-nez v6, :cond_12

    .line 282
    .line 283
    iget-object v2, p0, Landroidx/mediarouter/app/i;->X:Landroid/widget/TextView;

    .line 284
    .line 285
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 286
    .line 287
    .line 288
    move v2, v1

    .line 289
    goto :goto_9

    .line 290
    :cond_12
    move v2, v0

    .line 291
    :goto_9
    if-nez v7, :cond_13

    .line 292
    .line 293
    iget-object v3, p0, Landroidx/mediarouter/app/i;->Y:Landroid/widget/TextView;

    .line 294
    .line 295
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 296
    .line 297
    .line 298
    move v3, v1

    .line 299
    goto :goto_b

    .line 300
    :cond_13
    move v3, v0

    .line 301
    goto :goto_b

    .line 302
    :cond_14
    :goto_a
    iget-object v2, p0, Landroidx/mediarouter/app/i;->X:Landroid/widget/TextView;

    .line 303
    .line 304
    const v3, 0x7f14071c

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 308
    .line 309
    .line 310
    goto :goto_8

    .line 311
    :goto_b
    iget-object v4, p0, Landroidx/mediarouter/app/i;->X:Landroid/widget/TextView;

    .line 312
    .line 313
    if-eqz v2, :cond_15

    .line 314
    .line 315
    move v2, v0

    .line 316
    goto :goto_c

    .line 317
    :cond_15
    move v2, v5

    .line 318
    :goto_c
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 319
    .line 320
    .line 321
    iget-object v2, p0, Landroidx/mediarouter/app/i;->Y:Landroid/widget/TextView;

    .line 322
    .line 323
    if-eqz v3, :cond_16

    .line 324
    .line 325
    move v3, v0

    .line 326
    goto :goto_d

    .line 327
    :cond_16
    move v3, v5

    .line 328
    :goto_d
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 329
    .line 330
    .line 331
    iget-object v2, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 332
    .line 333
    if-eqz v2, :cond_1d

    .line 334
    .line 335
    const/4 v3, 0x6

    .line 336
    iget v2, v2, Landroid/support/v4/media/session/PlaybackStateCompat;->a:I

    .line 337
    .line 338
    if-eq v2, v3, :cond_18

    .line 339
    .line 340
    const/4 v3, 0x3

    .line 341
    if-ne v2, v3, :cond_17

    .line 342
    .line 343
    goto :goto_e

    .line 344
    :cond_17
    move v2, v0

    .line 345
    goto :goto_f

    .line 346
    :cond_18
    :goto_e
    move v2, v1

    .line 347
    :goto_f
    iget-object v3, p0, Landroidx/mediarouter/app/i;->M:Landroid/widget/ImageButton;

    .line 348
    .line 349
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    const-wide/16 v6, 0x0

    .line 354
    .line 355
    if-eqz v2, :cond_19

    .line 356
    .line 357
    iget-object v4, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 358
    .line 359
    iget-wide v8, v4, Landroid/support/v4/media/session/PlaybackStateCompat;->e:J

    .line 360
    .line 361
    const-wide/16 v10, 0x202

    .line 362
    .line 363
    and-long/2addr v8, v10

    .line 364
    cmp-long v4, v8, v6

    .line 365
    .line 366
    if-eqz v4, :cond_19

    .line 367
    .line 368
    const v2, 0x7f0403e3

    .line 369
    .line 370
    .line 371
    const v4, 0x7f14071d

    .line 372
    .line 373
    .line 374
    goto :goto_10

    .line 375
    :cond_19
    if-eqz v2, :cond_1a

    .line 376
    .line 377
    iget-object v4, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 378
    .line 379
    iget-wide v8, v4, Landroid/support/v4/media/session/PlaybackStateCompat;->e:J

    .line 380
    .line 381
    const-wide/16 v10, 0x1

    .line 382
    .line 383
    and-long/2addr v8, v10

    .line 384
    cmp-long v4, v8, v6

    .line 385
    .line 386
    if-eqz v4, :cond_1a

    .line 387
    .line 388
    const v2, 0x7f0403e7

    .line 389
    .line 390
    .line 391
    const v4, 0x7f14071f

    .line 392
    .line 393
    .line 394
    goto :goto_10

    .line 395
    :cond_1a
    if-nez v2, :cond_1b

    .line 396
    .line 397
    iget-object v2, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 398
    .line 399
    iget-wide v8, v2, Landroid/support/v4/media/session/PlaybackStateCompat;->e:J

    .line 400
    .line 401
    const-wide/16 v10, 0x204

    .line 402
    .line 403
    and-long/2addr v8, v10

    .line 404
    cmp-long v2, v8, v6

    .line 405
    .line 406
    if-eqz v2, :cond_1b

    .line 407
    .line 408
    const v2, 0x7f0403e4

    .line 409
    .line 410
    .line 411
    const v4, 0x7f14071e

    .line 412
    .line 413
    .line 414
    goto :goto_10

    .line 415
    :cond_1b
    move v1, v0

    .line 416
    move v2, v1

    .line 417
    move v4, v2

    .line 418
    :goto_10
    iget-object v6, p0, Landroidx/mediarouter/app/i;->M:Landroid/widget/ImageButton;

    .line 419
    .line 420
    if-eqz v1, :cond_1c

    .line 421
    .line 422
    goto :goto_11

    .line 423
    :cond_1c
    move v0, v5

    .line 424
    :goto_11
    invoke-virtual {v6, v0}, Landroid/view/View;->setVisibility(I)V

    .line 425
    .line 426
    .line 427
    if-eqz v1, :cond_1d

    .line 428
    .line 429
    iget-object v0, p0, Landroidx/mediarouter/app/i;->M:Landroid/widget/ImageButton;

    .line 430
    .line 431
    invoke-static {v3, v2}, Landroidx/mediarouter/app/s;->g(Landroid/content/Context;I)I

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 436
    .line 437
    .line 438
    iget-object v0, p0, Landroidx/mediarouter/app/i;->M:Landroid/widget/ImageButton;

    .line 439
    .line 440
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 449
    .line 450
    .line 451
    :cond_1d
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/i;->t(Z)V

    .line 452
    .line 453
    .line 454
    return-void

    .line 455
    :cond_1e
    :goto_12
    invoke-virtual {p0}, Lk/r;->dismiss()V

    .line 456
    .line 457
    .line 458
    return-void
.end method

.method public final r()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->x0:Landroid/support/v4/media/MediaDescriptionCompat;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move-object v2, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v2, v0, Landroid/support/v4/media/MediaDescriptionCompat;->e:Landroid/graphics/Bitmap;

    .line 9
    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    iget-object v1, v0, Landroid/support/v4/media/MediaDescriptionCompat;->f:Landroid/net/Uri;

    .line 14
    .line 15
    :goto_1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->y0:Landroidx/mediarouter/app/i$i;

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    iget-object v3, p0, Landroidx/mediarouter/app/i;->z0:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_2
    iget-object v3, v0, Landroidx/mediarouter/app/i$i;->a:Landroid/graphics/Bitmap;

    .line 23
    .line 24
    :goto_2
    if-nez v0, :cond_3

    .line 25
    .line 26
    iget-object v0, p0, Landroidx/mediarouter/app/i;->A0:Landroid/net/Uri;

    .line 27
    .line 28
    goto :goto_3

    .line 29
    :cond_3
    iget-object v0, v0, Landroidx/mediarouter/app/i$i;->b:Landroid/net/Uri;

    .line 30
    .line 31
    :goto_3
    if-eq v3, v2, :cond_4

    .line 32
    .line 33
    goto :goto_4

    .line 34
    :cond_4
    if-nez v3, :cond_9

    .line 35
    .line 36
    if-eqz v0, :cond_5

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_5

    .line 43
    .line 44
    goto :goto_5

    .line 45
    :cond_5
    if-nez v0, :cond_6

    .line 46
    .line 47
    if-nez v1, :cond_6

    .line 48
    .line 49
    goto :goto_5

    .line 50
    :cond_6
    :goto_4
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->m()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_7

    .line 55
    .line 56
    iget-boolean v0, p0, Landroidx/mediarouter/app/i;->b0:Z

    .line 57
    .line 58
    if-nez v0, :cond_7

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_7
    iget-object v0, p0, Landroidx/mediarouter/app/i;->y0:Landroidx/mediarouter/app/i$i;

    .line 62
    .line 63
    if-eqz v0, :cond_8

    .line 64
    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 67
    .line 68
    .line 69
    :cond_8
    new-instance v0, Landroidx/mediarouter/app/i$i;

    .line 70
    .line 71
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/i$i;-><init>(Landroidx/mediarouter/app/i;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Landroidx/mediarouter/app/i;->y0:Landroidx/mediarouter/app/i$i;

    .line 75
    .line 76
    const/4 p0, 0x0

    .line 77
    new-array p0, p0, [Ljava/lang/Void;

    .line 78
    .line 79
    invoke-virtual {v0, p0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 80
    .line 81
    .line 82
    :cond_9
    :goto_5
    return-void
.end method

.method public final s()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->k:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/mediarouter/app/n;->a(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, -0x2

    .line 12
    invoke-virtual {v2, v1, v3}, Landroid/view/Window;->setLayout(II)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    sub-int/2addr v1, v3

    .line 28
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    sub-int/2addr v1, v2

    .line 33
    iput v1, p0, Landroidx/mediarouter/app/i;->y:I

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const v1, 0x7f070411

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    iput v1, p0, Landroidx/mediarouter/app/i;->p0:I

    .line 47
    .line 48
    const v1, 0x7f070410

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    iput v1, p0, Landroidx/mediarouter/app/i;->q0:I

    .line 56
    .line 57
    const v1, 0x7f070412

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, Landroidx/mediarouter/app/i;->r0:I

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    iput-object v0, p0, Landroidx/mediarouter/app/i;->z0:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    iput-object v0, p0, Landroidx/mediarouter/app/i;->A0:Landroid/net/Uri;

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/mediarouter/app/i;->r()V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    invoke-virtual {p0, v0}, Landroidx/mediarouter/app/i;->q(Z)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final t(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->V:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/mediarouter/app/i;->V:Landroid/widget/FrameLayout;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Landroidx/mediarouter/app/i$f;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1}, Landroidx/mediarouter/app/i$f;-><init>(Landroidx/mediarouter/app/i;Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final u(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i;->f0:Landroid/view/View;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/16 v3, 0x8

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    move v1, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v1, v3

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Landroidx/mediarouter/app/i;->c0:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    iget-object p0, p0, Landroidx/mediarouter/app/i;->e0:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-ne p0, v3, :cond_1

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    move v2, v3

    .line 35
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
