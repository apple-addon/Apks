.class public Lcom/apple/android/music/player/fragment/PlayerMainFragment;
.super Lcom/apple/android/music/common/fragment/a;
.source "MusicApp"

# interfaces
.implements Lia/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;,
        Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;,
        Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;,
        Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;,
        Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;,
        Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;
    }
.end annotation


# static fields
.field public static final g0:Ljava/lang/String;

.field public static final h0:Ljava/lang/String;

.field public static final i0:Ljava/lang/String;

.field public static final j0:Ljava/lang/String;

.field public static final k0:Ljava/util/LinkedList;


# instance fields
.field public H:Lcom/apple/android/music/player/Y0;

.field public L:Lcom/apple/android/music/model/BaseContentItem;

.field public M:Lcom/apple/android/music/model/BaseContentItem;

.field public Q:I

.field public final T:Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;

.field public final U:Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;

.field public V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

.field public W:Lcom/apple/android/music/common/MainActivityViewModel;

.field public final X:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;",
            ">;"
        }
    .end annotation
.end field

.field public Y:Landroid/os/Handler;

.field public Z:Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;

.field public a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

.field public b:Z

.field public final b0:Ljava/util/LinkedList;

.field public c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final c0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;

.field public d:Lq8/Z4;

.field public final d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;

.field public e:Landroid/graphics/drawable/LayerDrawable;

.field public e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

.field public f:I

.field public f0:Lcom/apple/android/music/player/fragment/j0;

.field public g:I

.field public h:I

.field public j:Z

.field public k:Z

.field public l:Z

.field public x:Lcom/apple/android/music/player/E0;

.field public y:Lcom/apple/android/music/player/e1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, ".PLAYER_SONG_FRAGMENT_TAG"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sput-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, ".PLAYER_LYRICS_FRAGMENT_TAG"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sput-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h0:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, ".PLAYER_QUEUE_FRAGMENT_TAG"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sput-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->i0:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, ".MINI_PLAYER_VISIBILITY"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j0:Ljava/lang/String;

    .line 50
    .line 51
    new-instance v0, Ljava/util/LinkedList;

    .line 52
    .line 53
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 54
    .line 55
    .line 56
    sput-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k0:Ljava/util/LinkedList;

    .line 57
    .line 58
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f:I

    .line 6
    .line 7
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g:I

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h:I

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->T:Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;

    .line 17
    .line 18
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->U:Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;

    .line 24
    .line 25
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->X:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    new-instance v0, Ljava/util/LinkedList;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b0:Ljava/util/LinkedList;

    .line 38
    .line 39
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;

    .line 45
    .line 46
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;

    .line 47
    .line 48
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;

    .line 52
    .line 53
    return-void
.end method

.method public static f1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)Landroid/view/View;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    instance-of v1, v0, Lha/e;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    check-cast v0, Lha/e;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lha/e;->O(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/util/Map$Entry;

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 46
    .line 47
    sget-object v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_CONTAINER:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Landroid/view/View;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_1
    const/4 p0, 0x0

    .line 67
    return-object p0
.end method

.method public static g1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)Landroid/view/TextureView;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    instance-of v0, p0, Lcom/apple/android/music/player/fragment/m;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/player/fragment/m;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public static h1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;ZLv5/p;)V
    .locals 15

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 4
    .line 5
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 8
    .line 9
    .line 10
    move-result v5

    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 12
    .line 13
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getY()F

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 20
    .line 21
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 28
    .line 29
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 36
    .line 37
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 40
    .line 41
    .line 42
    move-result v13

    .line 43
    const/high16 v1, 0x3f800000    # 1.0f

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    iget v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f:I

    .line 49
    .line 50
    iget v4, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g:I

    .line 51
    .line 52
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 53
    .line 54
    iget-object v10, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 55
    .line 56
    invoke-virtual {v10}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    sget-object v11, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 61
    .line 62
    filled-new-array {v11}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    invoke-static {v6, v10, v11}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    if-eqz v6, :cond_0

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_0

    .line 77
    .line 78
    move v6, v1

    .line 79
    goto :goto_0

    .line 80
    :cond_0
    move v6, v2

    .line 81
    :goto_0
    move v10, v3

    .line 82
    move v12, v4

    .line 83
    move v14, v6

    .line 84
    move v4, v2

    .line 85
    move v6, v4

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 88
    .line 89
    iget-object v3, v3, Lq8/Z4;->Y:Landroidx/constraintlayout/widget/Guideline;

    .line 90
    .line 91
    invoke-virtual {v3}, Landroid/view/View;->getX()F

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 96
    .line 97
    iget-object v4, v4, Lq8/Z4;->Z:Landroidx/constraintlayout/widget/Guideline;

    .line 98
    .line 99
    invoke-virtual {v4}, Landroid/view/View;->getY()F

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 104
    .line 105
    iget-object v6, v6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 106
    .line 107
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    const v10, 0x7f07051e

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    iget-object v10, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 119
    .line 120
    iget-object v10, v10, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 121
    .line 122
    invoke-virtual {v10}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    const v11, 0x7f050016

    .line 127
    .line 128
    .line 129
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    if-eqz v10, :cond_2

    .line 134
    .line 135
    int-to-float v10, v6

    .line 136
    sub-float/2addr v3, v10

    .line 137
    :cond_2
    move v14, v2

    .line 138
    move v10, v6

    .line 139
    move v12, v10

    .line 140
    move v6, v3

    .line 141
    :goto_1
    if-eqz v0, :cond_3

    .line 142
    .line 143
    const/4 v1, 0x2

    .line 144
    new-array v1, v1, [F

    .line 145
    .line 146
    fill-array-data v1, :array_0

    .line 147
    .line 148
    .line 149
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    iget-wide v2, v0, Lv5/p;->c:J

    .line 154
    .line 155
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 156
    .line 157
    .line 158
    iget-object v2, v0, Lv5/p;->d:Landroid/animation/TimeInterpolator;

    .line 159
    .line 160
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 161
    .line 162
    .line 163
    new-instance v2, Lcom/apple/android/music/player/fragment/n0;

    .line 164
    .line 165
    move-object v3, p0

    .line 166
    move v11, v9

    .line 167
    move v9, v8

    .line 168
    move v8, v4

    .line 169
    move/from16 v4, p1

    .line 170
    .line 171
    invoke-direct/range {v2 .. v14}, Lcom/apple/android/music/player/fragment/n0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;ZFFFFIIIIFF)V

    .line 172
    .line 173
    .line 174
    move v8, v9

    .line 175
    move v9, v11

    .line 176
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 177
    .line 178
    .line 179
    new-instance v2, Lcom/apple/android/music/player/fragment/o0;

    .line 180
    .line 181
    move-object v4, v1

    .line 182
    move v6, v5

    .line 183
    move v10, v13

    .line 184
    move/from16 v5, p1

    .line 185
    .line 186
    invoke-direct/range {v2 .. v10}, Lcom/apple/android/music/player/fragment/o0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Landroid/animation/ValueAnimator;ZFFIIF)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v2}, Lv5/p;->a(Lv5/p$d;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :cond_3
    move v8, v4

    .line 194
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 195
    .line 196
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 197
    .line 198
    invoke-virtual {v0}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;

    .line 203
    .line 204
    if-eqz p1, :cond_4

    .line 205
    .line 206
    move v1, v2

    .line 207
    :cond_4
    iput v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;->a:F

    .line 208
    .line 209
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 210
    .line 211
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 212
    .line 213
    invoke-virtual {v0}, Landroid/view/View;->invalidateOutline()V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 217
    .line 218
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 219
    .line 220
    invoke-virtual {v0, v6}, Landroid/view/View;->setX(F)V

    .line 221
    .line 222
    .line 223
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 224
    .line 225
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 226
    .line 227
    invoke-virtual {v0, v8}, Landroid/view/View;->setY(F)V

    .line 228
    .line 229
    .line 230
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 231
    .line 232
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 233
    .line 234
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    iput v10, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 239
    .line 240
    iput v12, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 241
    .line 242
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 243
    .line 244
    iget-object v1, v1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 245
    .line 246
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 247
    .line 248
    .line 249
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 250
    .line 251
    iget-object p0, p0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 252
    .line 253
    invoke-virtual {p0, v14}, Landroid/view/View;->setAlpha(F)V

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method


# virtual methods
.method public final i1()V
    .locals 5

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {v2}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    new-instance v2, LR4/j;

    .line 46
    .line 47
    const/4 v3, 0x5

    .line 48
    invoke-direct {v2, p0, v3}, LR4/j;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    new-instance v3, LSb/m0;

    .line 52
    .line 53
    const/4 v4, 0x1

    .line 54
    invoke-direct {v3, p0, v4}, LSb/m0;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout(LNj/G;Loi/l;Loi/p;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j1(Lcom/apple/android/music/storeapi/model/BagConfig;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final j1(Lcom/apple/android/music/storeapi/model/BagConfig;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 3
    .line 4
    if-nez v1, :cond_1

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->isDefaultLyricsOn()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 22
    .line 23
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 24
    .line 25
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-ne p1, v1, :cond_2

    .line 29
    .line 30
    move p1, v0

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    move p1, v2

    .line 33
    :goto_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->p1(Z)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->X:Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 39
    .line 40
    invoke-virtual {p1, v3}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    new-instance v3, Landroidx/fragment/app/a;

    .line 51
    .line 52
    invoke-direct {v3, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->a()Lcom/apple/android/music/common/fragment/a;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 62
    .line 63
    invoke-virtual {v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const v5, 0x7f0a08bf

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v5, p1, v4}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment$g;

    .line 74
    .line 75
    invoke-direct {v4, p0, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$g;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/common/fragment/a;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, v4}, Landroidx/fragment/app/S;->f(Ljava/lang/Runnable;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Landroidx/fragment/app/G;->Q()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {v3, v2}, Landroidx/fragment/app/a;->h(Z)I

    .line 92
    .line 93
    .line 94
    :cond_3
    iput-boolean v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b:Z

    .line 95
    .line 96
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, v2, p0, v2}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 104
    .line 105
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 106
    .line 107
    new-instance v3, Lcom/apple/android/music/player/fragment/r0;

    .line 108
    .line 109
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/fragment/r0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 116
    .line 117
    iget-object p1, p1, Lq8/Z4;->a0:Lq8/V9;

    .line 118
    .line 119
    iget-object p1, p1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    new-instance v3, Lcom/apple/android/music/player/fragment/s0;

    .line 126
    .line 127
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/fragment/s0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, v3}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 134
    .line 135
    iget-object p1, p1, Lq8/Z4;->a0:Lq8/V9;

    .line 136
    .line 137
    iget-object p1, p1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/player/NowPlayingContentView;->getArtworkView()Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    new-instance v3, Lcom/apple/android/music/player/fragment/i0;

    .line 144
    .line 145
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/fragment/i0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, v3}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnResourceAction(Lcom/apple/android/music/player/PlayerTransitionImageView$b;)V

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getCoverArtLiveResult()Landroidx/lifecycle/H;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment$11;

    .line 162
    .line 163
    invoke-direct {v4, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$11;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v3, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 167
    .line 168
    .line 169
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 170
    .line 171
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerBackgroundEnabledResult()Landroidx/lifecycle/H;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment$12;

    .line 180
    .line 181
    invoke-direct {v4, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$12;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1, v3, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 185
    .line 186
    .line 187
    new-instance p1, Lcom/apple/android/music/player/fragment/j0;

    .line 188
    .line 189
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/j0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 190
    .line 191
    .line 192
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f0:Lcom/apple/android/music/player/fragment/j0;

    .line 193
    .line 194
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 195
    .line 196
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 197
    .line 198
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f0:Lcom/apple/android/music/player/fragment/j0;

    .line 203
    .line 204
    invoke-virtual {p1, v3}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 205
    .line 206
    .line 207
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 208
    .line 209
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 210
    .line 211
    new-instance v3, LVi/J;

    .line 212
    .line 213
    invoke-direct {v3, p0, v0}, LVi/J;-><init>(Ljava/lang/Object;I)V

    .line 214
    .line 215
    .line 216
    invoke-static {p1, v3}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 217
    .line 218
    .line 219
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 220
    .line 221
    iget-object p1, p1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 222
    .line 223
    invoke-virtual {p1}, Landroid/widget/ViewAnimator;->getCurrentView()Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    sget-object v3, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 228
    .line 229
    invoke-static {p1}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    check-cast p1, Lq8/Xf;

    .line 234
    .line 235
    iget-object p1, p1, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 236
    .line 237
    new-instance v3, LVi/K;

    .line 238
    .line 239
    invoke-direct {v3, p0, v0}, LVi/K;-><init>(Ljava/lang/Object;I)V

    .line 240
    .line 241
    .line 242
    invoke-static {p1, v3}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 243
    .line 244
    .line 245
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;

    .line 250
    .line 251
    invoke-virtual {p1, v2, v3, v2}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 252
    .line 253
    .line 254
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 255
    .line 256
    iget-object p1, p1, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 257
    .line 258
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 259
    .line 260
    if-eq p0, v1, :cond_4

    .line 261
    .line 262
    goto :goto_2

    .line 263
    :cond_4
    move v0, v2

    .line 264
    :goto_2
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setReducedEffects(Z)V

    .line 265
    .line 266
    .line 267
    return-void
.end method

.method public final k1()Landroid/view/Surface;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/player/fragment/m;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/player/fragment/m;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    new-instance v1, Landroid/view/Surface;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 29
    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->L:Z

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->D1()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-object v1
.end method

.method public final l1()LN8/q;
    .locals 1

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
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance p0, LN8/b;

    .line 23
    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public final m1()Landroidx/fragment/app/o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final n1()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, -0x1

    .line 9
    :goto_0
    const/4 v0, 0x3

    .line 10
    if-ne p0, v0, :cond_1

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_1
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final o1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, LJ4/B;->O()Lz3/W;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget v3, v1, Lz3/W;->a:I

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    iget v1, v1, Lz3/W;->b:I

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, LJ4/B;->getPlaybackState()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x1

    .line 41
    if-eq v0, v1, :cond_0

    .line 42
    .line 43
    move v2, v1

    .line 44
    :cond_0
    invoke-static {p0, v2}, Lcom/apple/android/music/player/L0;->R(Landroidx/fragment/app/t;Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0, v2}, Lcom/apple/android/music/player/L0;->R(Landroidx/fragment/app/t;Z)V

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "owner"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v3, "factory"

    .line 26
    .line 27
    invoke-static {v2, v3, v1, v2, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-class v1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 32
    .line 33
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v4, "Local and anonymous classes can not be ViewModels"

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    const-string v5, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 46
    .line 47
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {p1, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 56
    .line 57
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {v1, v3, v0, v1, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const-class v0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 83
    .line 84
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_0

    .line 93
    .line 94
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 103
    .line 104
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->W:Lcom/apple/android/music/common/MainActivityViewModel;

    .line 105
    .line 106
    new-instance p1, Landroid/os/Handler;

    .line 107
    .line 108
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Y:Landroid/os/Handler;

    .line 112
    .line 113
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;

    .line 114
    .line 115
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Z:Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;

    .line 119
    .line 120
    return-void

    .line 121
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 122
    .line 123
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p0

    .line 127
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 128
    .line 129
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 3
    .line 4
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 5
    .line 6
    .line 7
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 8
    .line 9
    new-instance v1, Lcom/apple/android/music/player/Y0;

    .line 10
    .line 11
    invoke-direct {v1}, Lcom/apple/android/music/player/Y0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/player/e1;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 23
    .line 24
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/player/e1;-><init>(Landroid/content/Context;Lcom/apple/android/music/player/Y0;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 28
    .line 29
    new-instance v1, Lcom/apple/android/music/player/E0;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-direct {v1, v3, v2}, Lcom/apple/android/music/player/E0;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/player/e1;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->x:Lcom/apple/android/music/player/E0;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->x:Lcom/apple/android/music/player/E0;

    .line 46
    .line 47
    const v2, 0x7f0d0251

    .line 48
    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    invoke-static {p1, v2, p2, v4, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lq8/Z4;

    .line 56
    .line 57
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 58
    .line 59
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 62
    .line 63
    iput-object v1, p2, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 64
    .line 65
    iget-object p1, p1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 71
    .line 72
    iget-object p1, p1, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 73
    .line 74
    new-instance p2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;

    .line 75
    .line 76
    invoke-direct {p2, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, p2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 80
    .line 81
    .line 82
    new-instance p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$f;

    .line 83
    .line 84
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$f;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 85
    .line 86
    .line 87
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 88
    .line 89
    iget-object v1, p2, Lq8/Z4;->b0:Lq8/Xf;

    .line 90
    .line 91
    iget-object v1, v1, Lq8/Xf;->Z:Landroid/view/View;

    .line 92
    .line 93
    iget-object p2, p2, Lq8/Z4;->c0:Lq8/Xf;

    .line 94
    .line 95
    iget-object p2, p2, Lq8/Xf;->Z:Landroid/view/View;

    .line 96
    .line 97
    filled-new-array {v1, p2}, [Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    :goto_0
    const/4 v1, 0x2

    .line 102
    if-ge v4, v1, :cond_0

    .line 103
    .line 104
    aget-object v1, p2, v4

    .line 105
    .line 106
    new-instance v2, Landroid/graphics/drawable/PaintDrawable;

    .line 107
    .line 108
    invoke-direct {v2}, Landroid/graphics/drawable/PaintDrawable;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Landroid/graphics/drawable/ShapeDrawable;->getPaint()Landroid/graphics/Paint;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setDither(Z)V

    .line 119
    .line 120
    .line 121
    new-instance v5, Landroid/graphics/drawable/shapes/RectShape;

    .line 122
    .line 123
    invoke-direct {v5}, Landroid/graphics/drawable/shapes/RectShape;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, v5}, Landroid/graphics/drawable/ShapeDrawable;->setShape(Landroid/graphics/drawable/shapes/Shape;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, p1}, Landroid/graphics/drawable/ShapeDrawable;->setShaderFactory(Landroid/graphics/drawable/ShapeDrawable$ShaderFactory;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 133
    .line 134
    .line 135
    add-int/2addr v4, v0

    .line 136
    goto :goto_0

    .line 137
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Y:Landroid/os/Handler;

    .line 138
    .line 139
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Z:Lcom/apple/android/music/player/fragment/PlayerMainFragment$d;

    .line 140
    .line 141
    const-wide/16 v0, 0x2a

    .line 142
    .line 143
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 147
    .line 148
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 149
    .line 150
    invoke-virtual {p1, p2}, Lq8/Z4;->s0(Lcom/apple/android/music/player/Y0;)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 154
    .line 155
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 156
    .line 157
    invoke-virtual {p1, p2}, Lq8/Z4;->q0(Lcom/apple/android/music/player/e1;)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 161
    .line 162
    iget-object p1, p1, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 163
    .line 164
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p1, p2}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setViewLifecycleOwner(Landroidx/lifecycle/C;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    const p2, 0x7f050007

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    if-eqz p2, :cond_4

    .line 183
    .line 184
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 185
    .line 186
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-virtual {p2, v0}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    instance-of p2, p2, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 198
    .line 199
    if-eqz p2, :cond_2

    .line 200
    .line 201
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    check-cast p2, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 206
    .line 207
    const v0, 0x7f05001b

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-eqz p1, :cond_1

    .line 215
    .line 216
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 217
    .line 218
    iget-object v0, p2, Lcom/apple/android/music/common/activity/PlayerActivity;->W0:Landroidx/lifecycle/MutableLiveData;

    .line 219
    .line 220
    invoke-virtual {p1, v0}, Lq8/Z4;->t0(Landroidx/lifecycle/H;)V

    .line 221
    .line 222
    .line 223
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 224
    .line 225
    iget-object p2, p2, Lcom/apple/android/music/common/activity/PlayerActivity;->X0:Landroidx/lifecycle/MutableLiveData;

    .line 226
    .line 227
    invoke-virtual {p1, p2}, Lq8/Z4;->r0(Landroidx/lifecycle/H;)V

    .line 228
    .line 229
    .line 230
    goto :goto_1

    .line 231
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    instance-of p1, p1, Lcom/apple/android/music/common/MainActivity;

    .line 236
    .line 237
    if-eqz p1, :cond_4

    .line 238
    .line 239
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    const-string p2, "owner"

    .line 244
    .line 245
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    const-string v1, "factory"

    .line 261
    .line 262
    invoke-static {v0, v1, p2, v0, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    const-class p2, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 267
    .line 268
    invoke-static {p2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    invoke-interface {p2}, Lvi/d;->h()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    if-eqz v0, :cond_3

    .line 277
    .line 278
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 279
    .line 280
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {p1, v0, p2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    check-cast p1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 289
    .line 290
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 291
    .line 292
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p2, v0}, Lq8/Z4;->t0(Landroidx/lifecycle/H;)V

    .line 297
    .line 298
    .line 299
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 300
    .line 301
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    invoke-virtual {p2, p1}, Lq8/Z4;->r0(Landroidx/lifecycle/H;)V

    .line 306
    .line 307
    .line 308
    goto :goto_1

    .line 309
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 310
    .line 311
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 312
    .line 313
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    throw p0

    .line 317
    :cond_4
    :goto_1
    const-class p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 318
    .line 319
    sget-object p2, Lja/u0;->a:Lja/u0;

    .line 320
    .line 321
    sget-object p2, Lja/I0;->a:Lja/I0;

    .line 322
    .line 323
    sget-object p2, Lja/u0;->i:LO2/e$a;

    .line 324
    .line 325
    const-string v0, "key"

    .line 326
    .line 327
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-static {p2}, Lja/I0;->b(LO2/e$a;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    if-eqz p2, :cond_6

    .line 335
    .line 336
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    if-nez v0, :cond_5

    .line 341
    .line 342
    goto :goto_2

    .line 343
    :cond_5
    :try_start_0
    invoke-static {p1, p2}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 344
    .line 345
    .line 346
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 347
    :catch_0
    :cond_6
    :goto_2
    check-cast v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 348
    .line 349
    iput-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 350
    .line 351
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->i1()V

    .line 352
    .line 353
    .line 354
    if-eqz p3, :cond_7

    .line 355
    .line 356
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j0:Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 359
    .line 360
    .line 361
    move-result p2

    .line 362
    if-eqz p2, :cond_7

    .line 363
    .line 364
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 365
    .line 366
    .line 367
    move-result p1

    .line 368
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 369
    .line 370
    iget-object p2, p2, Lq8/Z4;->a0:Lq8/V9;

    .line 371
    .line 372
    iget-object p2, p2, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 373
    .line 374
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 375
    .line 376
    .line 377
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 378
    .line 379
    iget-object p1, p1, Lq8/Z4;->a0:Lq8/V9;

    .line 380
    .line 381
    iget-object p1, p1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 382
    .line 383
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    instance-of p2, p1, Landroid/graphics/drawable/LayerDrawable;

    .line 388
    .line 389
    if-eqz p2, :cond_8

    .line 390
    .line 391
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 392
    .line 393
    .line 394
    move-result-object p1

    .line 395
    check-cast p1, Landroid/graphics/drawable/LayerDrawable;

    .line 396
    .line 397
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e:Landroid/graphics/drawable/LayerDrawable;

    .line 398
    .line 399
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e:Landroid/graphics/drawable/LayerDrawable;

    .line 400
    .line 401
    if-eqz p1, :cond_9

    .line 402
    .line 403
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->W:Lcom/apple/android/music/common/MainActivityViewModel;

    .line 404
    .line 405
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/MutableLiveData;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 410
    .line 411
    .line 412
    move-result-object p2

    .line 413
    new-instance p3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;

    .line 414
    .line 415
    invoke-direct {p3, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 419
    .line 420
    .line 421
    :cond_9
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 422
    .line 423
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 424
    .line 425
    return-object p0
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Y:Landroid/os/Handler;

    .line 6
    .line 7
    return-void
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f0:Lcom/apple/android/music/player/fragment/j0;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f0:Lcom/apple/android/music/player/fragment/j0;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->removeOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f0:Lcom/apple/android/music/player/fragment/j0;

    .line 36
    .line 37
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Y:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 43
    .line 44
    iget-object v1, v1, Lq8/Z4;->b0:Lq8/Xf;

    .line 45
    .line 46
    iget-object v1, v1, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 47
    .line 48
    invoke-static {v1}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 52
    .line 53
    iget-object v1, v1, Lq8/Z4;->c0:Lq8/Xf;

    .line 54
    .line 55
    iget-object v1, v1, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 56
    .line 57
    invoke-static {v1}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->resetPlayerSize()V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Llh/b;->l(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const/4 v1, 0x0

    .line 82
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b:Z

    .line 83
    .line 84
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 85
    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 99
    .line 100
    invoke-interface {v1, v2}, LZ9/a;->f(LZ9/a$a;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 104
    .line 105
    :cond_2
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/eventbus/PlayerImageUpdate;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lq8/Z4;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->L:Lcom/apple/android/music/model/BaseContentItem;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lq8/Z4;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onPause()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Lcom/apple/android/music/player/L0;->R(Landroidx/fragment/app/t;Z)V

    .line 10
    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, -0x1

    .line 26
    :goto_0
    const/4 v2, 0x4

    .line 27
    if-ne v0, v2, :cond_1

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    :cond_1
    if-eqz v1, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public final onResume()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "null"

    .line 6
    .line 7
    :cond_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    .line 11
    .line 12
    .line 13
    :goto_0
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k0:Ljava/util/LinkedList;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/graphics/SurfaceTexture;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->release()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 32
    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 36
    .line 37
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 38
    .line 39
    iget-object v0, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 55
    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    iget v2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const/4 v2, -0x1

    .line 62
    :goto_1
    const/4 v3, 0x4

    .line 63
    if-ne v2, v3, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    const/4 v1, 0x0

    .line 67
    :goto_2
    if-eqz v1, :cond_4

    .line 68
    .line 69
    new-instance v1, Landroid/view/Surface;

    .line 70
    .line 71
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 78
    .line 79
    if-eqz v0, :cond_5

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->t1()V

    .line 82
    .line 83
    .line 84
    :cond_5
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface {v0}, LZ9/a;->k()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {v1}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-interface {v1}, LZ9/a;->c()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->v1(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lq8/Z4;->a0:Lq8/V9;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j0:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->T:Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->U:Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->r1()V

    .line 15
    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->i1()V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 33
    .line 34
    iget-object p0, p0, Lq8/Z4;->e0:Landroid/view/View;

    .line 35
    .line 36
    filled-new-array {p0}, [Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->k([Landroid/view/View;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public final onStop()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->T:Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->U:Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    sget-object v1, Lja/u0;->a:Lja/u0;

    .line 19
    .line 20
    sget-object v1, Lja/I0;->a:Lja/I0;

    .line 21
    .line 22
    sget-object v1, Lja/u0;->i:LO2/e$a;

    .line 23
    .line 24
    const-string v2, "key"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v2, Lja/I0;->a:Lja/I0;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 39
    .line 40
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 52
    .line 53
    iget-object p0, p0, Lq8/Z4;->e0:Landroid/view/View;

    .line 54
    .line 55
    filled-new-array {p0}, [Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->e([Landroid/view/View;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final p1(Z)V
    .locals 3

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_LYRICS_DISPLAYED"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    new-instance p1, LJ4/r4;

    .line 18
    .line 19
    const-string v1, "com.apple.android.music.playback.command.COMMAND_LYRICS_DISPLAYED"

    .line 20
    .line 21
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-direct {p1, v1, v2}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final q1(Landroidx/fragment/app/o;Ljava/util/ArrayList;)V
    .locals 5

    .line 1
    new-instance v0, Lha/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lha/f;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, v0, Lha/f;->k0:Lv5/e;

    .line 23
    .line 24
    iget-object v3, v2, Lv5/p;->g:Ljava/util/ArrayList;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    new-instance v3, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    iput-object v3, v2, Lv5/p;->g:Ljava/util/ArrayList;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    new-instance p2, Lcom/apple/android/music/player/fragment/p0;

    .line 48
    .line 49
    invoke-direct {p2, p0}, Lcom/apple/android/music/player/fragment/p0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p2}, Lv5/u;->K(Lcom/apple/android/music/player/fragment/p0;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setSharedElementEnterTransition(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, Lv5/f;

    .line 59
    .line 60
    invoke-direct {p2}, Lv5/B;-><init>()V

    .line 61
    .line 62
    .line 63
    const-wide/16 v0, 0x1f4

    .line 64
    .line 65
    iput-wide v0, p2, Lv5/p;->c:J

    .line 66
    .line 67
    sget-object v0, Lcom/apple/android/music/utils/G;->h:Landroid/view/animation/PathInterpolator;

    .line 68
    .line 69
    iput-object v0, p2, Lv5/p;->d:Landroid/animation/TimeInterpolator;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/player/fragment/q0;

    .line 72
    .line 73
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/q0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, v0}, Lv5/p;->a(Lv5/p$d;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, p2}, Landroidx/fragment/app/o;->setEnterTransition(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final r1()V
    .locals 9

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 8
    .line 9
    iget v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v1, v2, :cond_7

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-eq v1, v3, :cond_7

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->values()[Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    array-length v3, v1

    .line 22
    const/4 v4, 0x0

    .line 23
    move v5, v4

    .line 24
    :goto_0
    if-ge v5, v3, :cond_1

    .line 25
    .line 26
    aget-object v6, v1, v5

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    invoke-virtual {v6}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    invoke-virtual {v7, v6}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    instance-of v7, v6, Lcom/apple/android/music/player/fragment/m;

    .line 41
    .line 42
    if-eqz v7, :cond_0

    .line 43
    .line 44
    check-cast v6, Lcom/apple/android/music/player/fragment/m;

    .line 45
    .line 46
    iget-object v7, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 47
    .line 48
    iget-object v8, v6, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 49
    .line 50
    iput-object v7, v8, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 51
    .line 52
    invoke-virtual {v6}, Lcom/apple/android/music/player/fragment/m;->D1()V

    .line 53
    .line 54
    .line 55
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 59
    .line 60
    sget-object v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 61
    .line 62
    if-ne v1, v3, :cond_2

    .line 63
    .line 64
    move v1, v2

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move v1, v4

    .line 67
    :goto_1
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->p1(Z)V

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->T:Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;

    .line 71
    .line 72
    invoke-static {v1}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 76
    .line 77
    .line 78
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->U:Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;

    .line 79
    .line 80
    invoke-static {v3}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v3}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v1, v3}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;->onMediaMetadataChanged(Lz3/y;)V

    .line 91
    .line 92
    .line 93
    const/16 v3, 0x9

    .line 94
    .line 95
    const/4 v5, 0x4

    .line 96
    const/16 v6, 0x8

    .line 97
    .line 98
    filled-new-array {v5, v4, v6, v3}, [I

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-static {v3}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v1, v0, v3}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, LJ4/B;->O()Lz3/W;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$k;->onVideoSizeChanged(Lz3/W;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->o1()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_6

    .line 124
    .line 125
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 126
    .line 127
    if-eqz v0, :cond_3

    .line 128
    .line 129
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    const/4 v0, -0x1

    .line 133
    :goto_2
    if-ne v0, v2, :cond_4

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 137
    .line 138
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 139
    .line 140
    iget-object v0, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 141
    .line 142
    invoke-virtual {v0}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v0}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_5

    .line 151
    .line 152
    new-instance v1, Landroid/view/Surface;

    .line 153
    .line 154
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 155
    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_5
    const/4 v1, 0x0

    .line 159
    goto :goto_4

    .line 160
    :cond_6
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k1()Landroid/view/Surface;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    :goto_4
    if-eqz v1, :cond_7

    .line 165
    .line 166
    invoke-virtual {v1}, Landroid/view/Surface;->isValid()Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_7

    .line 171
    .line 172
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_7

    .line 177
    .line 178
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 179
    .line 180
    .line 181
    :cond_7
    return-void
.end method

.method public final s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "LyricsStatic"

    .line 8
    .line 9
    const-string v4, "LyricsSyllable"

    .line 10
    .line 11
    iget-boolean v5, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j:Z

    .line 12
    .line 13
    if-nez v5, :cond_0

    .line 14
    .line 15
    iget-boolean v5, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k:Z

    .line 16
    .line 17
    if-eqz v5, :cond_1

    .line 18
    .line 19
    :cond_0
    move-object v7, v2

    .line 20
    goto/16 :goto_16

    .line 21
    .line 22
    :cond_1
    const/4 v5, 0x1

    .line 23
    iput-boolean v5, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k:Z

    .line 24
    .line 25
    iput-boolean v5, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j:Z

    .line 26
    .line 27
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 28
    .line 29
    invoke-virtual {v8}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->e()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 33
    .line 34
    .line 35
    move-result-object v8

    .line 36
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 37
    .line 38
    invoke-virtual {v9}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    invoke-virtual {v8, v9}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    iget-object v10, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 47
    .line 48
    new-instance v11, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 54
    .line 55
    sget-object v13, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_IMAGE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 56
    .line 57
    invoke-virtual {v12, v13}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v12

    .line 61
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 65
    .line 66
    sget-object v14, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->VIDEO_SURFACE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 67
    .line 68
    invoke-virtual {v12, v14}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v12

    .line 72
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 76
    .line 77
    const/4 v15, 0x0

    .line 78
    if-ne v12, v1, :cond_2

    .line 79
    .line 80
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    sget-object v12, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 84
    .line 85
    iput-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 86
    .line 87
    sget-object v12, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 88
    .line 89
    if-ne v1, v12, :cond_5

    .line 90
    .line 91
    invoke-virtual {v0, v15}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->p1(Z)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 99
    .line 100
    sget-object v12, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 101
    .line 102
    if-eq v10, v12, :cond_3

    .line 103
    .line 104
    if-ne v1, v12, :cond_5

    .line 105
    .line 106
    :cond_3
    if-ne v1, v12, :cond_4

    .line 107
    .line 108
    move v1, v5

    .line 109
    goto :goto_0

    .line 110
    :cond_4
    move v1, v15

    .line 111
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->p1(Z)V

    .line 112
    .line 113
    .line 114
    :cond_5
    :goto_1
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->X:Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 117
    .line 118
    invoke-virtual {v1, v12}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 122
    .line 123
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v8, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    if-eqz v2, :cond_1c

    .line 132
    .line 133
    sget-object v12, Lcom/apple/android/music/utils/G;->m:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {v2, v12, v15}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 136
    .line 137
    .line 138
    move-result v12

    .line 139
    if-nez v12, :cond_6

    .line 140
    .line 141
    sget-object v12, Lcom/apple/android/music/utils/G;->n:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {v2, v12, v15}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 144
    .line 145
    .line 146
    move-result v12

    .line 147
    if-eqz v12, :cond_1c

    .line 148
    .line 149
    :cond_6
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l1()LN8/q;

    .line 150
    .line 151
    .line 152
    move-result-object v12

    .line 153
    if-eqz v12, :cond_1c

    .line 154
    .line 155
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 156
    .line 157
    if-eqz v12, :cond_1c

    .line 158
    .line 159
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 160
    .line 161
    sget-object v15, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 162
    .line 163
    const-string v16, "static"

    .line 164
    .line 165
    const-string v17, "syllable"

    .line 166
    .line 167
    const-string v18, "timeSync"

    .line 168
    .line 169
    const-string v6, "NowPlaying"

    .line 170
    .line 171
    const-string v5, "song"

    .line 172
    .line 173
    const-string v7, "kind"

    .line 174
    .line 175
    move-object/from16 v19, v1

    .line 176
    .line 177
    const-string v1, "lyricsType"

    .line 178
    .line 179
    const-string v20, "LyricsTimeSync"

    .line 180
    .line 181
    const/16 v21, 0x0

    .line 182
    .line 183
    if-ne v12, v15, :cond_10

    .line 184
    .line 185
    if-eqz v19, :cond_f

    .line 186
    .line 187
    move-object/from16 v12, v19

    .line 188
    .line 189
    check-cast v12, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 190
    .line 191
    iget-object v12, v12, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 192
    .line 193
    if-eqz v12, :cond_7

    .line 194
    .line 195
    invoke-virtual {v12}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 196
    .line 197
    .line 198
    move-result-object v12

    .line 199
    goto :goto_2

    .line 200
    :cond_7
    move-object/from16 v12, v21

    .line 201
    .line 202
    :goto_2
    if-eqz v12, :cond_f

    .line 203
    .line 204
    invoke-virtual {v12}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 205
    .line 206
    .line 207
    move-result-wide v22

    .line 208
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v15

    .line 212
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 213
    .line 214
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {v15, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    if-eqz v2, :cond_f

    .line 223
    .line 224
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 225
    .line 226
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->L:Lcom/apple/android/music/model/BaseContentItem;

    .line 227
    .line 228
    invoke-static {v2, v12, v15}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    invoke-static {}, Lja/i0;->b()I

    .line 233
    .line 234
    .line 235
    move-result v15

    .line 236
    move/from16 v22, v2

    .line 237
    .line 238
    const/4 v2, 0x2

    .line 239
    if-eq v15, v2, :cond_9

    .line 240
    .line 241
    const/4 v2, 0x1

    .line 242
    if-ne v15, v2, :cond_8

    .line 243
    .line 244
    invoke-static {}, Lja/u0;->g()Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_8

    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_8
    const/4 v2, 0x0

    .line 252
    goto :goto_4

    .line 253
    :cond_9
    :goto_3
    const/4 v2, 0x1

    .line 254
    :goto_4
    if-eqz v22, :cond_a

    .line 255
    .line 256
    move-object v2, v3

    .line 257
    goto :goto_5

    .line 258
    :cond_a
    invoke-virtual {v12}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 259
    .line 260
    .line 261
    move-result-object v15

    .line 262
    move/from16 p1, v2

    .line 263
    .line 264
    sget-object v2, LDk/a;->Word:LDk/a;

    .line 265
    .line 266
    if-ne v15, v2, :cond_b

    .line 267
    .line 268
    if-eqz p1, :cond_b

    .line 269
    .line 270
    move-object v2, v4

    .line 271
    goto :goto_5

    .line 272
    :cond_b
    move-object/from16 v2, v20

    .line 273
    .line 274
    :goto_5
    new-instance v15, LN8/e;

    .line 275
    .line 276
    invoke-virtual {v12}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    move-object/from16 v33, v9

    .line 281
    .line 282
    invoke-static/range {v22 .. v22}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 283
    .line 284
    .line 285
    move-result-object v9

    .line 286
    move-object/from16 v22, v8

    .line 287
    .line 288
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l1()LN8/q;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    invoke-direct {v15, v2, v12, v9, v8}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 293
    .line 294
    .line 295
    new-instance v2, Ljava/util/HashMap;

    .line 296
    .line 297
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 298
    .line 299
    .line 300
    iget-object v8, v15, LN8/e;->d:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    if-nez v3, :cond_d

    .line 310
    .line 311
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    if-nez v3, :cond_c

    .line 316
    .line 317
    move-object/from16 v3, v18

    .line 318
    .line 319
    goto :goto_6

    .line 320
    :cond_c
    move-object/from16 v3, v17

    .line 321
    .line 322
    goto :goto_6

    .line 323
    :cond_d
    move-object/from16 v3, v16

    .line 324
    .line 325
    :goto_6
    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v2, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    if-eqz v33, :cond_e

    .line 332
    .line 333
    move-object/from16 v9, v33

    .line 334
    .line 335
    check-cast v9, Lcom/apple/android/music/player/fragment/m;

    .line 336
    .line 337
    invoke-virtual {v9}, Lcom/apple/android/music/player/fragment/m;->q1()LN8/e;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    iget-object v1, v1, LN8/e;->d:Ljava/lang/String;

    .line 342
    .line 343
    goto :goto_7

    .line 344
    :cond_e
    move-object/from16 v1, v21

    .line 345
    .line 346
    :goto_7
    sget-object v24, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 347
    .line 348
    sget-object v25, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 349
    .line 350
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 351
    .line 352
    iget-boolean v3, v3, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 353
    .line 354
    invoke-static {v6, v1}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 355
    .line 356
    .line 357
    move-result-object v32

    .line 358
    const/16 v30, 0x0

    .line 359
    .line 360
    const-string v31, "button"

    .line 361
    .line 362
    const-string v26, "showLyrics"

    .line 363
    .line 364
    const/16 v27, 0x0

    .line 365
    .line 366
    const/16 v28, 0x0

    .line 367
    .line 368
    move-object/from16 v29, v2

    .line 369
    .line 370
    move-object/from16 v23, v15

    .line 371
    .line 372
    invoke-static/range {v23 .. v32}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 373
    .line 374
    .line 375
    goto/16 :goto_e

    .line 376
    .line 377
    :cond_f
    move-object/from16 v22, v8

    .line 378
    .line 379
    move-object/from16 v33, v9

    .line 380
    .line 381
    const/4 v1, 0x1

    .line 382
    goto/16 :goto_f

    .line 383
    .line 384
    :cond_10
    move-object/from16 v22, v8

    .line 385
    .line 386
    move-object/from16 v33, v9

    .line 387
    .line 388
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 389
    .line 390
    if-ne v12, v2, :cond_11

    .line 391
    .line 392
    move-object/from16 v9, v33

    .line 393
    .line 394
    check-cast v9, Lcom/apple/android/music/player/fragment/m;

    .line 395
    .line 396
    invoke-virtual {v9}, Lcom/apple/android/music/player/fragment/m;->q1()LN8/e;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    iget-object v1, v1, LN8/e;->d:Ljava/lang/String;

    .line 401
    .line 402
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l1()LN8/q;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 410
    .line 411
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 412
    .line 413
    const-string v5, "showUpNext"

    .line 414
    .line 415
    const/4 v6, 0x0

    .line 416
    const/4 v7, 0x0

    .line 417
    const/4 v8, 0x0

    .line 418
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 419
    .line 420
    .line 421
    goto/16 :goto_e

    .line 422
    .line 423
    :cond_11
    if-ne v10, v15, :cond_1b

    .line 424
    .line 425
    sget-object v8, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 426
    .line 427
    if-ne v12, v8, :cond_1b

    .line 428
    .line 429
    move-object/from16 v9, v33

    .line 430
    .line 431
    check-cast v9, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 432
    .line 433
    iget-object v2, v9, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 434
    .line 435
    if-eqz v2, :cond_12

    .line 436
    .line 437
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 438
    .line 439
    .line 440
    move-result-object v21

    .line 441
    :cond_12
    move-object/from16 v2, v21

    .line 442
    .line 443
    if-eqz v2, :cond_13

    .line 444
    .line 445
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 446
    .line 447
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->L:Lcom/apple/android/music/model/BaseContentItem;

    .line 448
    .line 449
    invoke-static {v8, v2, v9}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 450
    .line 451
    .line 452
    move-result v8

    .line 453
    goto :goto_8

    .line 454
    :cond_13
    const/4 v8, 0x1

    .line 455
    :goto_8
    invoke-static {}, Lja/i0;->b()I

    .line 456
    .line 457
    .line 458
    move-result v9

    .line 459
    const/4 v12, 0x2

    .line 460
    if-eq v9, v12, :cond_15

    .line 461
    .line 462
    const/4 v12, 0x1

    .line 463
    if-ne v9, v12, :cond_14

    .line 464
    .line 465
    invoke-static {}, Lja/u0;->g()Z

    .line 466
    .line 467
    .line 468
    move-result v9

    .line 469
    if-eqz v9, :cond_14

    .line 470
    .line 471
    goto :goto_9

    .line 472
    :cond_14
    const/4 v9, 0x0

    .line 473
    goto :goto_a

    .line 474
    :cond_15
    :goto_9
    const/4 v9, 0x1

    .line 475
    :goto_a
    if-eqz v8, :cond_16

    .line 476
    .line 477
    move-object v9, v3

    .line 478
    goto :goto_b

    .line 479
    :cond_16
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 480
    .line 481
    .line 482
    move-result-object v12

    .line 483
    sget-object v15, LDk/a;->Word:LDk/a;

    .line 484
    .line 485
    if-ne v12, v15, :cond_17

    .line 486
    .line 487
    if-eqz v9, :cond_17

    .line 488
    .line 489
    move-object v9, v4

    .line 490
    goto :goto_b

    .line 491
    :cond_17
    move-object/from16 v9, v20

    .line 492
    .line 493
    :goto_b
    new-instance v12, LN8/e;

    .line 494
    .line 495
    if-eqz v2, :cond_18

    .line 496
    .line 497
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    goto :goto_c

    .line 502
    :cond_18
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v2

    .line 506
    :goto_c
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 507
    .line 508
    .line 509
    move-result-object v8

    .line 510
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l1()LN8/q;

    .line 511
    .line 512
    .line 513
    move-result-object v15

    .line 514
    invoke-direct {v12, v9, v2, v8, v15}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 515
    .line 516
    .line 517
    iget-object v2, v12, LN8/e;->d:Ljava/lang/String;

    .line 518
    .line 519
    new-instance v8, Ljava/util/HashMap;

    .line 520
    .line 521
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 525
    .line 526
    .line 527
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    if-nez v3, :cond_1a

    .line 532
    .line 533
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    if-nez v3, :cond_19

    .line 538
    .line 539
    move-object/from16 v3, v18

    .line 540
    .line 541
    goto :goto_d

    .line 542
    :cond_19
    move-object/from16 v3, v17

    .line 543
    .line 544
    goto :goto_d

    .line 545
    :cond_1a
    move-object/from16 v3, v16

    .line 546
    .line 547
    :goto_d
    invoke-virtual {v8, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v8, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    sget-object v24, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 554
    .line 555
    sget-object v25, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 556
    .line 557
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->H:Lcom/apple/android/music/player/Y0;

    .line 558
    .line 559
    iget-boolean v1, v1, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 560
    .line 561
    invoke-static {v6, v2}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 562
    .line 563
    .line 564
    move-result-object v32

    .line 565
    const/16 v30, 0x0

    .line 566
    .line 567
    const-string v31, "button"

    .line 568
    .line 569
    const-string v26, "hideLyrics"

    .line 570
    .line 571
    const/16 v27, 0x0

    .line 572
    .line 573
    const/16 v28, 0x0

    .line 574
    .line 575
    move-object/from16 v29, v8

    .line 576
    .line 577
    move-object/from16 v23, v12

    .line 578
    .line 579
    invoke-static/range {v23 .. v32}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 580
    .line 581
    .line 582
    goto :goto_e

    .line 583
    :cond_1b
    if-ne v10, v2, :cond_1d

    .line 584
    .line 585
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 586
    .line 587
    if-ne v12, v1, :cond_1d

    .line 588
    .line 589
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l1()LN8/q;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 593
    .line 594
    .line 595
    move-result-object v2

    .line 596
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 597
    .line 598
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 599
    .line 600
    const-string v5, "hideUpNext"

    .line 601
    .line 602
    const/4 v6, 0x0

    .line 603
    const/4 v7, 0x0

    .line 604
    const/4 v8, 0x0

    .line 605
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 606
    .line 607
    .line 608
    goto :goto_e

    .line 609
    :cond_1c
    move-object/from16 v19, v1

    .line 610
    .line 611
    move-object/from16 v22, v8

    .line 612
    .line 613
    move-object/from16 v33, v9

    .line 614
    .line 615
    :cond_1d
    :goto_e
    const/4 v1, 0x0

    .line 616
    :goto_f
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 617
    .line 618
    invoke-virtual {v2, v13}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v2

    .line 622
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 626
    .line 627
    invoke-virtual {v2, v14}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v2

    .line 631
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    new-instance v2, Landroidx/fragment/app/a;

    .line 635
    .line 636
    move-object/from16 v3, v22

    .line 637
    .line 638
    invoke-direct {v2, v3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 639
    .line 640
    .line 641
    const/4 v12, 0x1

    .line 642
    iput-boolean v12, v2, Landroidx/fragment/app/S;->p:Z

    .line 643
    .line 644
    if-eqz v33, :cond_26

    .line 645
    .line 646
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 647
    .line 648
    .line 649
    move-result v4

    .line 650
    if-eqz v4, :cond_26

    .line 651
    .line 652
    move-object/from16 v4, v33

    .line 653
    .line 654
    instance-of v5, v4, Lha/e;

    .line 655
    .line 656
    if-eqz v5, :cond_25

    .line 657
    .line 658
    move-object v9, v4

    .line 659
    check-cast v9, Lha/e;

    .line 660
    .line 661
    iget-object v5, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 662
    .line 663
    invoke-interface {v9, v5}, Lha/e;->O(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)Ljava/util/Map;

    .line 664
    .line 665
    .line 666
    move-result-object v5

    .line 667
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 668
    .line 669
    .line 670
    move-result-object v5

    .line 671
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 672
    .line 673
    .line 674
    move-result-object v5

    .line 675
    :cond_1e
    :goto_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 676
    .line 677
    .line 678
    move-result v6

    .line 679
    if-eqz v6, :cond_24

    .line 680
    .line 681
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-result-object v6

    .line 685
    check-cast v6, Ljava/util/Map$Entry;

    .line 686
    .line 687
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v7

    .line 691
    check-cast v7, Landroid/view/View;

    .line 692
    .line 693
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v6

    .line 697
    check-cast v6, Ljava/lang/String;

    .line 698
    .line 699
    sget-object v8, Landroidx/fragment/app/T;->a:Landroidx/fragment/app/U;

    .line 700
    .line 701
    if-nez v8, :cond_1f

    .line 702
    .line 703
    sget-object v8, Landroidx/fragment/app/T;->b:Landroidx/fragment/app/Y;

    .line 704
    .line 705
    if-eqz v8, :cond_1e

    .line 706
    .line 707
    :cond_1f
    sget-object v8, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 708
    .line 709
    invoke-static {v7}, Lx2/E$d;->e(Landroid/view/View;)Ljava/lang/String;

    .line 710
    .line 711
    .line 712
    move-result-object v7

    .line 713
    if-eqz v7, :cond_23

    .line 714
    .line 715
    iget-object v8, v2, Landroidx/fragment/app/S;->n:Ljava/util/ArrayList;

    .line 716
    .line 717
    if-nez v8, :cond_20

    .line 718
    .line 719
    new-instance v8, Ljava/util/ArrayList;

    .line 720
    .line 721
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 722
    .line 723
    .line 724
    iput-object v8, v2, Landroidx/fragment/app/S;->n:Ljava/util/ArrayList;

    .line 725
    .line 726
    new-instance v8, Ljava/util/ArrayList;

    .line 727
    .line 728
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 729
    .line 730
    .line 731
    iput-object v8, v2, Landroidx/fragment/app/S;->o:Ljava/util/ArrayList;

    .line 732
    .line 733
    goto :goto_11

    .line 734
    :cond_20
    iget-object v8, v2, Landroidx/fragment/app/S;->o:Ljava/util/ArrayList;

    .line 735
    .line 736
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 737
    .line 738
    .line 739
    move-result v8

    .line 740
    const-string v9, "\' has already been added to the transaction."

    .line 741
    .line 742
    if-nez v8, :cond_22

    .line 743
    .line 744
    iget-object v8, v2, Landroidx/fragment/app/S;->n:Ljava/util/ArrayList;

    .line 745
    .line 746
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 747
    .line 748
    .line 749
    move-result v8

    .line 750
    if-nez v8, :cond_21

    .line 751
    .line 752
    :goto_11
    iget-object v8, v2, Landroidx/fragment/app/S;->n:Ljava/util/ArrayList;

    .line 753
    .line 754
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 755
    .line 756
    .line 757
    iget-object v7, v2, Landroidx/fragment/app/S;->o:Ljava/util/ArrayList;

    .line 758
    .line 759
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 760
    .line 761
    .line 762
    goto :goto_10

    .line 763
    :cond_21
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 764
    .line 765
    const-string v1, "A shared element with the source name \'"

    .line 766
    .line 767
    invoke-static {v1, v7, v9}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v1

    .line 771
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 772
    .line 773
    .line 774
    throw v0

    .line 775
    :cond_22
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 776
    .line 777
    const-string v1, "A shared element with the target name \'"

    .line 778
    .line 779
    invoke-static {v1, v6, v9}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v1

    .line 783
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 784
    .line 785
    .line 786
    throw v0

    .line 787
    :cond_23
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 788
    .line 789
    const-string v1, "Unique transitionNames are required for all sharedElements"

    .line 790
    .line 791
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    throw v0

    .line 795
    :cond_24
    new-instance v5, Lv5/f;

    .line 796
    .line 797
    invoke-direct {v5}, Lv5/B;-><init>()V

    .line 798
    .line 799
    .line 800
    const-wide/16 v6, 0x1f4

    .line 801
    .line 802
    iput-wide v6, v5, Lv5/p;->c:J

    .line 803
    .line 804
    sget-object v6, Lcom/apple/android/music/utils/G;->h:Landroid/view/animation/PathInterpolator;

    .line 805
    .line 806
    iput-object v6, v5, Lv5/p;->d:Landroid/animation/TimeInterpolator;

    .line 807
    .line 808
    invoke-virtual {v4, v5}, Landroidx/fragment/app/o;->setExitTransition(Ljava/lang/Object;)V

    .line 809
    .line 810
    .line 811
    :cond_25
    invoke-virtual {v2, v4}, Landroidx/fragment/app/a;->l(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 812
    .line 813
    .line 814
    goto :goto_12

    .line 815
    :cond_26
    move-object/from16 v4, v33

    .line 816
    .line 817
    :goto_12
    const-string v5, "ARGS_METRICS_METRICS_PAGE_ID"

    .line 818
    .line 819
    if-eqz v19, :cond_2a

    .line 820
    .line 821
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 822
    .line 823
    .line 824
    move-result v6

    .line 825
    if-eqz v6, :cond_2a

    .line 826
    .line 827
    if-eqz p2, :cond_27

    .line 828
    .line 829
    invoke-virtual/range {v19 .. v19}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 830
    .line 831
    .line 832
    move-result-object v6

    .line 833
    move-object/from16 v7, p2

    .line 834
    .line 835
    invoke-virtual {v6, v7}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 836
    .line 837
    .line 838
    :cond_27
    if-eqz v1, :cond_28

    .line 839
    .line 840
    invoke-virtual/range {v19 .. v19}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 841
    .line 842
    .line 843
    move-result-object v1

    .line 844
    sget-object v6, Lcom/apple/android/music/utils/G;->o:Ljava/lang/String;

    .line 845
    .line 846
    const/4 v12, 0x1

    .line 847
    invoke-virtual {v1, v6, v12}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 848
    .line 849
    .line 850
    if-eqz v4, :cond_28

    .line 851
    .line 852
    move-object v9, v4

    .line 853
    check-cast v9, Lcom/apple/android/music/player/fragment/m;

    .line 854
    .line 855
    invoke-virtual {v9}, Lcom/apple/android/music/player/fragment/m;->q1()LN8/e;

    .line 856
    .line 857
    .line 858
    move-result-object v6

    .line 859
    iget-object v6, v6, LN8/e;->d:Ljava/lang/String;

    .line 860
    .line 861
    invoke-virtual {v1, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 862
    .line 863
    .line 864
    :cond_28
    move-object/from16 v1, v19

    .line 865
    .line 866
    if-eqz v4, :cond_29

    .line 867
    .line 868
    invoke-virtual {v0, v1, v11}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->q1(Landroidx/fragment/app/o;Ljava/util/ArrayList;)V

    .line 869
    .line 870
    .line 871
    :cond_29
    invoke-virtual {v2, v1}, Landroidx/fragment/app/a;->p(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 872
    .line 873
    .line 874
    new-instance v4, Lcom/apple/android/music/player/fragment/l0;

    .line 875
    .line 876
    invoke-direct {v4, v0, v1, v10}, Lcom/apple/android/music/player/fragment/l0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Landroidx/fragment/app/o;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v2, v4}, Landroidx/fragment/app/S;->f(Ljava/lang/Runnable;)V

    .line 880
    .line 881
    .line 882
    const/4 v1, 0x0

    .line 883
    const/4 v12, 0x1

    .line 884
    goto :goto_14

    .line 885
    :cond_2a
    move-object/from16 v7, p2

    .line 886
    .line 887
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 888
    .line 889
    invoke-virtual {v6}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->a()Lcom/apple/android/music/common/fragment/a;

    .line 890
    .line 891
    .line 892
    move-result-object v6

    .line 893
    if-eqz v7, :cond_2b

    .line 894
    .line 895
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 896
    .line 897
    .line 898
    move-result-object v8

    .line 899
    invoke-virtual {v8, v7}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 900
    .line 901
    .line 902
    :cond_2b
    if-eqz v1, :cond_2c

    .line 903
    .line 904
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 905
    .line 906
    .line 907
    move-result-object v1

    .line 908
    sget-object v7, Lcom/apple/android/music/utils/G;->o:Ljava/lang/String;

    .line 909
    .line 910
    const/4 v12, 0x1

    .line 911
    invoke-virtual {v1, v7, v12}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 912
    .line 913
    .line 914
    if-eqz v4, :cond_2c

    .line 915
    .line 916
    move-object v9, v4

    .line 917
    check-cast v9, Lcom/apple/android/music/player/fragment/m;

    .line 918
    .line 919
    invoke-virtual {v9}, Lcom/apple/android/music/player/fragment/m;->q1()LN8/e;

    .line 920
    .line 921
    .line 922
    move-result-object v7

    .line 923
    iget-object v7, v7, LN8/e;->d:Ljava/lang/String;

    .line 924
    .line 925
    invoke-virtual {v1, v5, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    :cond_2c
    if-eqz v4, :cond_2d

    .line 929
    .line 930
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 931
    .line 932
    .line 933
    move-result v1

    .line 934
    if-eqz v1, :cond_2d

    .line 935
    .line 936
    invoke-virtual {v0, v6, v11}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->q1(Landroidx/fragment/app/o;Ljava/util/ArrayList;)V

    .line 937
    .line 938
    .line 939
    :cond_2d
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 940
    .line 941
    .line 942
    move-result v1

    .line 943
    const v4, 0x7f0a08bf

    .line 944
    .line 945
    .line 946
    if-eqz v1, :cond_2e

    .line 947
    .line 948
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 949
    .line 950
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 951
    .line 952
    .line 953
    move-result-object v1

    .line 954
    const/4 v12, 0x1

    .line 955
    invoke-virtual {v2, v4, v6, v1, v12}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 956
    .line 957
    .line 958
    const/4 v1, 0x0

    .line 959
    goto :goto_13

    .line 960
    :cond_2e
    const/4 v1, 0x0

    .line 961
    const/4 v12, 0x1

    .line 962
    iput-boolean v1, v2, Landroidx/fragment/app/S;->p:Z

    .line 963
    .line 964
    iget-object v5, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 965
    .line 966
    invoke-virtual {v5}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 967
    .line 968
    .line 969
    move-result-object v5

    .line 970
    invoke-virtual {v2, v4, v6, v5}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 971
    .line 972
    .line 973
    iput-boolean v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j:Z

    .line 974
    .line 975
    iput-boolean v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k:Z

    .line 976
    .line 977
    :goto_13
    new-instance v4, Lcom/apple/android/music/player/fragment/m0;

    .line 978
    .line 979
    invoke-direct {v4, v0, v6, v10}, Lcom/apple/android/music/player/fragment/m0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/common/fragment/a;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 980
    .line 981
    .line 982
    invoke-virtual {v2, v4}, Landroidx/fragment/app/S;->f(Ljava/lang/Runnable;)V

    .line 983
    .line 984
    .line 985
    :goto_14
    invoke-virtual {v3}, Landroidx/fragment/app/G;->Q()Z

    .line 986
    .line 987
    .line 988
    move-result v3

    .line 989
    if-nez v3, :cond_2f

    .line 990
    .line 991
    invoke-virtual {v2, v1}, Landroidx/fragment/app/a;->h(Z)I

    .line 992
    .line 993
    .line 994
    :cond_2f
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 995
    .line 996
    iget-object v2, v2, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 997
    .line 998
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 999
    .line 1000
    sget-object v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 1001
    .line 1002
    if-eq v0, v3, :cond_30

    .line 1003
    .line 1004
    move v5, v12

    .line 1005
    goto :goto_15

    .line 1006
    :cond_30
    move v5, v1

    .line 1007
    :goto_15
    invoke-virtual {v2, v5}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setReducedEffects(Z)V

    .line 1008
    .line 1009
    .line 1010
    return-void

    .line 1011
    :goto_16
    if-eqz v7, :cond_31

    .line 1012
    .line 1013
    sget-object v2, Lcom/apple/android/music/utils/G;->k:Ljava/lang/String;

    .line 1014
    .line 1015
    invoke-virtual {v7, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 1016
    .line 1017
    .line 1018
    move-result v3

    .line 1019
    if-eqz v3, :cond_31

    .line 1020
    .line 1021
    const v3, 0x7f14078e

    .line 1022
    .line 1023
    .line 1024
    invoke-virtual {v7, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1025
    .line 1026
    .line 1027
    move-result v2

    .line 1028
    if-ne v3, v2, :cond_31

    .line 1029
    .line 1030
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Y:Landroid/os/Handler;

    .line 1031
    .line 1032
    if-eqz v2, :cond_31

    .line 1033
    .line 1034
    new-instance v3, Lcom/apple/android/music/player/fragment/k0;

    .line 1035
    .line 1036
    invoke-direct {v3, v0, v1, v7}, Lcom/apple/android/music/player/fragment/k0;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 1037
    .line 1038
    .line 1039
    const-wide/16 v6, 0x1f4

    .line 1040
    .line 1041
    invoke-virtual {v2, v3, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1042
    .line 1043
    .line 1044
    :cond_31
    return-void
.end method

.method public final t1()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "owner"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v3, "factory"

    .line 23
    .line 24
    invoke-static {v2, v3, v1, v2, v0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-class v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 29
    .line 30
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 41
    .line 42
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getSharePlayConnected()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v1}, LZ9/a;->d()[Lwc/a;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    array-length v2, v1

    .line 71
    array-length v2, v1

    .line 72
    if-lez v2, :cond_2

    .line 73
    .line 74
    array-length v2, v1

    .line 75
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    array-length v3, v1

    .line 80
    const/4 v4, 0x0

    .line 81
    :goto_0
    if-ge v4, v3, :cond_2

    .line 82
    .line 83
    aget-object v5, v1, v4

    .line 84
    .line 85
    iget-boolean v6, v5, Lwc/a;->e:Z

    .line 86
    .line 87
    if-eqz v6, :cond_1

    .line 88
    .line 89
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v0, v3}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getRouteTypeString(Landroid/content/Context;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    iget-object v4, v5, Lwc/a;->d:Ljava/lang/String;

    .line 102
    .line 103
    if-nez v3, :cond_0

    .line 104
    .line 105
    const v3, 0x7f1409c3

    .line 106
    .line 107
    .line 108
    filled-new-array {v2, v4, v0}, [Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p0, v3, v0}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    goto :goto_1

    .line 117
    :cond_0
    const v0, 0x7f1409c4

    .line 118
    .line 119
    .line 120
    filled-new-array {v2, v4}, [Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {p0, v0, v2}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :goto_1
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 129
    .line 130
    iget-object v2, v2, Lq8/Z4;->a0:Lq8/V9;

    .line 131
    .line 132
    invoke-virtual {v2, v0}, Lq8/V9;->s0(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 136
    .line 137
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 138
    .line 139
    array-length v1, v1

    .line 140
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    const v2, 0x7f14079f

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v2, v1}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-virtual {v0, p0}, Lq8/V9;->t0(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_2
    return-void

    .line 163
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 164
    .line 165
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 166
    .line 167
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0
.end method

.method public final u1(Landroid/view/Surface;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final v1(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_e

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_e

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto/16 :goto_7

    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "owner"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v3, "factory"

    .line 47
    .line 48
    invoke-static {v2, v3, v1, v2, v0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-class v1, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 53
    .line 54
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_d

    .line 63
    .line 64
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 65
    .line 66
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->setIsSharePlayConnected(Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, p1}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->setRouteType(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    const/4 p2, 0x0

    .line 91
    if-eqz p1, :cond_8

    .line 92
    .line 93
    invoke-static {}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->values()[Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    array-length v1, p1

    .line 98
    :goto_0
    if-ge p2, v1, :cond_4

    .line 99
    .line 100
    aget-object v2, p1, p2

    .line 101
    .line 102
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v3, v2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    if-nez v2, :cond_1

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_1
    invoke-virtual {v2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    :goto_1
    instance-of v3, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 121
    .line 122
    if-eqz v3, :cond_2

    .line 123
    .line 124
    invoke-virtual {v2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    check-cast v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 128
    .line 129
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/m;->j1()V

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_2
    instance-of v3, v2, Lcom/apple/android/music/player/fragment/m;

    .line 134
    .line 135
    if-eqz v3, :cond_3

    .line 136
    .line 137
    invoke-virtual {v2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    check-cast v2, Lcom/apple/android/music/player/fragment/m;

    .line 141
    .line 142
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/m;->j1()V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_3
    add-int/lit8 p2, p2, 0x1

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_4
    :goto_2
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 158
    .line 159
    if-nez p2, :cond_5

    .line 160
    .line 161
    const-string p2, "null"

    .line 162
    .line 163
    :cond_5
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    if-nez p1, :cond_6

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 173
    .line 174
    if-nez p2, :cond_7

    .line 175
    .line 176
    new-instance p2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 177
    .line 178
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;-><init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;)V

    .line 179
    .line 180
    .line 181
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 182
    .line 183
    invoke-interface {p1, p2}, LZ9/a;->a(LZ9/a$a;)V

    .line 184
    .line 185
    .line 186
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 187
    .line 188
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_7
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->t1()V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 203
    .line 204
    iget-object p1, p1, Lq8/Z4;->a0:Lq8/V9;

    .line 205
    .line 206
    const/4 v0, 0x0

    .line 207
    invoke-virtual {p1, v0}, Lq8/V9;->s0(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 211
    .line 212
    if-eqz p1, :cond_9

    .line 213
    .line 214
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p1}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    if-eqz p1, :cond_9

    .line 223
    .line 224
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 225
    .line 226
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 233
    .line 234
    invoke-interface {p1, v1}, LZ9/a;->f(LZ9/a$a;)V

    .line 235
    .line 236
    .line 237
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$b;

    .line 238
    .line 239
    :cond_9
    invoke-static {}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->values()[Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    array-length v0, p1

    .line 244
    :goto_5
    if-ge p2, v0, :cond_e

    .line 245
    .line 246
    aget-object v1, p1, p2

    .line 247
    .line 248
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->e()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-virtual {v2, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    if-nez v1, :cond_a

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_a
    invoke-virtual {v1}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    :goto_6
    instance-of v2, v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 267
    .line 268
    if-eqz v2, :cond_b

    .line 269
    .line 270
    check-cast v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 271
    .line 272
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/m;->B1()V

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    :cond_b
    instance-of v2, v1, Lcom/apple/android/music/player/fragment/m;

    .line 277
    .line 278
    if-eqz v2, :cond_c

    .line 279
    .line 280
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    check-cast v1, Lcom/apple/android/music/player/fragment/m;

    .line 284
    .line 285
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/m;->B1()V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_c
    add-int/lit8 p2, p2, 0x1

    .line 290
    .line 291
    goto :goto_5

    .line 292
    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 293
    .line 294
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 295
    .line 296
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    throw p0

    .line 300
    :cond_e
    :goto_7
    return-void
.end method
