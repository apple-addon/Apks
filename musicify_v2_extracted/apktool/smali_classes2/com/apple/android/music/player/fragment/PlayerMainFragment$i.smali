.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;
.super Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:F

.field public c:F

.field public d:F

.field public e:Z

.field public f:F

.field public final g:LM9/e;

.field public final synthetic h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 5

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 8
    .line 9
    const/high16 v0, -0x40800000    # -1.0f

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b:F

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->c:F

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->d:F

    .line 16
    .line 17
    const/high16 v0, -0x31000000

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->f:F

    .line 20
    .line 21
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    instance-of v0, v0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 26
    .line 27
    const/high16 v1, 0x3f800000    # 1.0f

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    const v0, 0x7f0a0167

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const v2, 0x7f0a0166

    .line 48
    .line 49
    .line 50
    if-nez v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p1, v2}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_0
    invoke-virtual {p1, v2}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    invoke-static {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;

    .line 67
    .line 68
    new-instance v3, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;

    .line 69
    .line 70
    iget-object v4, p1, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 71
    .line 72
    check-cast v4, Lcom/apple/android/music/player/PlayerBottomSheetBehavior;

    .line 73
    .line 74
    invoke-direct {v3, p1, v0, v2, v4}, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/view/View;Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    new-instance v3, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;

    .line 79
    .line 80
    iget-object v2, p1, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 81
    .line 82
    check-cast v2, Lcom/apple/android/music/player/PlayerBottomSheetBehavior;

    .line 83
    .line 84
    invoke-direct {v3, p1, v0, v2}, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/view/View;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    iput-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->g:LM9/e;

    .line 88
    .line 89
    invoke-virtual {v3}, LM9/e;->a()Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_2

    .line 94
    .line 95
    const/high16 v1, 0x3f000000    # 0.5f

    .line 96
    .line 97
    :cond_2
    iput v1, v3, LM9/e;->b:F

    .line 98
    .line 99
    return-void

    .line 100
    :cond_3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    instance-of v0, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 105
    .line 106
    if-eqz v0, :cond_4

    .line 107
    .line 108
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$e;

    .line 118
    .line 119
    invoke-direct {v0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$e;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 120
    .line 121
    .line 122
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->g:LM9/e;

    .line 123
    .line 124
    iput v1, v0, LM9/e;->b:F

    .line 125
    .line 126
    :cond_4
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;F)V
    .locals 4

    .line 1
    invoke-static {}, LW7/d;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_8

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    cmpg-float v1, p2, v0

    .line 14
    .line 15
    if-ltz v1, :cond_8

    .line 16
    .line 17
    iget v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->f:F

    .line 18
    .line 19
    cmpl-float v2, p2, v1

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_0
    if-lez v2, :cond_1

    .line 26
    .line 27
    move v2, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const v2, 0x3c23d70a    # 0.01f

    .line 30
    .line 31
    .line 32
    :goto_0
    cmpg-float v3, p2, v2

    .line 33
    .line 34
    if-gtz v3, :cond_3

    .line 35
    .line 36
    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 43
    .line 44
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 45
    .line 46
    iget-object v0, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    new-instance v1, Landroid/view/Surface;

    .line 59
    .line 60
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    const/4 v1, 0x0

    .line 65
    :goto_1
    if-eqz v1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    cmpl-float v0, p2, v2

    .line 72
    .line 73
    if-lez v0, :cond_4

    .line 74
    .line 75
    cmpg-float v0, v1, v2

    .line 76
    .line 77
    if-gtz v0, :cond_4

    .line 78
    .line 79
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k1()Landroid/view/Surface;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_2
    iput p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->f:F

    .line 91
    .line 92
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->g:LM9/e;

    .line 93
    .line 94
    if-eqz v0, :cond_6

    .line 95
    .line 96
    iget-object v1, v0, LM9/e;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 97
    .line 98
    if-nez v1, :cond_5

    .line 99
    .line 100
    iget-object v1, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 101
    .line 102
    iput-object v1, v0, LM9/e;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 103
    .line 104
    :cond_5
    invoke-virtual {v0, p2}, LM9/e;->b(F)V

    .line 105
    .line 106
    .line 107
    :cond_6
    :try_start_0
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->d(F)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    .line 109
    .line 110
    goto :goto_4

    .line 111
    :catch_0
    move-exception v0

    .line 112
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 113
    .line 114
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    const/4 v2, -0x1

    .line 119
    if-eq v1, v2, :cond_7

    .line 120
    .line 121
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 122
    .line 123
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 132
    .line 133
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    invoke-virtual {v1, p0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    goto :goto_3

    .line 142
    :cond_7
    const-string p0, "View.NO_ID"

    .line 143
    .line 144
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    const-string v2, "Current fragment: "

    .line 147
    .line 148
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 152
    .line 153
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string p1, "   coverArtContainerId: "

    .line 157
    .line 158
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string p0, "   slideOffset: "

    .line 165
    .line 166
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    new-instance p1, Ljava/lang/Exception;

    .line 177
    .line 178
    invoke-direct {p1, p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 179
    .line 180
    .line 181
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    :goto_4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    new-instance p1, Lcom/apple/android/music/events/PlayerFragmentSlideEvent;

    .line 189
    .line 190
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 191
    .line 192
    .line 193
    iput p2, p1, Lcom/apple/android/music/events/PlayerFragmentSlideEvent;->a:F

    .line 194
    .line 195
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_8
    :goto_5
    return-void
.end method

.method public final c(Landroid/view/View;I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x5

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x4

    .line 7
    const/4 v5, 0x3

    .line 8
    const/4 v6, 0x2

    .line 9
    if-ne p2, v6, :cond_0

    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :cond_0
    if-ne p2, v5, :cond_2

    .line 14
    .line 15
    const/high16 v7, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-virtual {p0, p1, v7}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b(Landroid/view/View;F)V

    .line 18
    .line 19
    .line 20
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 21
    .line 22
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 26
    .line 27
    iget-object v7, v7, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    invoke-virtual {v7, v8}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-eqz v7, :cond_1

    .line 38
    .line 39
    sget-object v7, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 40
    .line 41
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 42
    .line 43
    iget-object v7, v7, Lq8/Z4;->e0:Landroid/view/View;

    .line 44
    .line 45
    filled-new-array {v7}, [Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-static {v7}, Lcom/apple/android/music/player/f1;->k([Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->o1()V

    .line 53
    .line 54
    .line 55
    const/16 v7, 0x8

    .line 56
    .line 57
    invoke-virtual {p1, v7}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance v7, Lcom/apple/android/music/events/PlayerFragmentExpandedEvent;

    .line 65
    .line 66
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Landroidx/fragment/app/o;->hashCode()I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    iput v8, v7, Lcom/apple/android/music/events/PlayerFragmentExpandedEvent;->a:I

    .line 74
    .line 75
    invoke-virtual {p1, v7}, Llh/b;->f(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const/4 v7, 0x0

    .line 80
    if-ne p2, v4, :cond_5

    .line 81
    .line 82
    invoke-virtual {p0, p1, v7}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b(Landroid/view/View;F)V

    .line 83
    .line 84
    .line 85
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 86
    .line 87
    iget-object v8, v7, Lcom/apple/android/music/player/e1;->Z:Ljava/lang/Runnable;

    .line 88
    .line 89
    if-eqz v8, :cond_3

    .line 90
    .line 91
    invoke-interface {v8}, Ljava/lang/Runnable;->run()V

    .line 92
    .line 93
    .line 94
    iput-object v1, v7, Lcom/apple/android/music/player/e1;->Z:Ljava/lang/Runnable;

    .line 95
    .line 96
    :cond_3
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 97
    .line 98
    iget-object v7, v7, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 99
    .line 100
    invoke-virtual {v7, v3}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c(Z)V

    .line 101
    .line 102
    .line 103
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 104
    .line 105
    iget-object v7, v7, Lq8/Z4;->e0:Landroid/view/View;

    .line 106
    .line 107
    filled-new-array {v7}, [Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-static {v7}, Lcom/apple/android/music/player/f1;->e([Landroid/view/View;)V

    .line 112
    .line 113
    .line 114
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 115
    .line 116
    if-eqz v7, :cond_4

    .line 117
    .line 118
    sget-object v8, Lja/u0;->a:Lja/u0;

    .line 119
    .line 120
    sget-object v8, Lja/I0;->a:Lja/I0;

    .line 121
    .line 122
    sget-object v8, Lja/u0;->i:LO2/e$a;

    .line 123
    .line 124
    const-string v9, "key"

    .line 125
    .line 126
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    sget-object v9, Lja/I0;->a:Lja/I0;

    .line 134
    .line 135
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    sget-object v9, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 139
    .line 140
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    invoke-virtual {v9}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    invoke-virtual {v9, v8, v7}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->o1()V

    .line 152
    .line 153
    .line 154
    const/high16 v7, 0x10000

    .line 155
    .line 156
    invoke-virtual {p1, v7}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 157
    .line 158
    .line 159
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    new-instance v7, Lcom/apple/android/music/events/PlayerFragmentCollapsedEvent;

    .line 164
    .line 165
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0}, Landroidx/fragment/app/o;->hashCode()I

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    iput v8, v7, Lcom/apple/android/music/events/PlayerFragmentCollapsedEvent;->a:I

    .line 173
    .line 174
    invoke-virtual {p1, v7}, Llh/b;->f(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_5
    if-ne p2, v2, :cond_6

    .line 179
    .line 180
    invoke-virtual {p0, p1, v7}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b(Landroid/view/View;F)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->o1()V

    .line 184
    .line 185
    .line 186
    :cond_6
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->g:LM9/e;

    .line 187
    .line 188
    if-eqz p0, :cond_7

    .line 189
    .line 190
    invoke-virtual {p0, p2}, LM9/e;->c(I)V

    .line 191
    .line 192
    .line 193
    :cond_7
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b0:Ljava/util/LinkedList;

    .line 194
    .line 195
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-nez p1, :cond_8

    .line 200
    .line 201
    if-eq p2, v6, :cond_8

    .line 202
    .line 203
    if-eq p2, v3, :cond_8

    .line 204
    .line 205
    :goto_1
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-nez p1, :cond_8

    .line 210
    .line 211
    invoke-virtual {p0}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    check-cast p1, Ljava/lang/Runnable;

    .line 216
    .line 217
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 218
    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_8
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    instance-of p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 226
    .line 227
    if-eqz p0, :cond_e

    .line 228
    .line 229
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 234
    .line 235
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 236
    .line 237
    if-eqz p1, :cond_d

    .line 238
    .line 239
    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 240
    .line 241
    if-ne p1, v6, :cond_9

    .line 242
    .line 243
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 244
    .line 245
    goto :goto_2

    .line 246
    :cond_9
    if-ne p1, v5, :cond_a

    .line 247
    .line 248
    sget-object v1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->EXPAND_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_a
    if-ne p1, v4, :cond_b

    .line 252
    .line 253
    sget-object v1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->COLLAPSE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_b
    if-ne p1, v2, :cond_c

    .line 257
    .line 258
    sget-object v1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 259
    .line 260
    :cond_c
    :goto_2
    iput-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 261
    .line 262
    iget-boolean p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->g1:Z

    .line 263
    .line 264
    if-eqz p1, :cond_e

    .line 265
    .line 266
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->i1:Lcom/apple/android/music/common/activity/PlayerActivity$c;

    .line 267
    .line 268
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity$c;->run()V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    :cond_d
    sget-object p1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 273
    .line 274
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 275
    .line 276
    :cond_e
    return-void
.end method

.method public final d(F)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    cmpl-float v3, v1, v2

    .line 7
    .line 8
    iget-object v4, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->h:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    const/4 v6, 0x0

    .line 12
    const/high16 v7, 0x3f800000    # 1.0f

    .line 13
    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 17
    .line 18
    iget-object v8, v8, Lq8/Z4;->f0:Landroid/widget/FrameLayout;

    .line 19
    .line 20
    invoke-virtual {v8, v2}, Landroid/view/View;->setAlpha(F)V

    .line 21
    .line 22
    .line 23
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 24
    .line 25
    iget-object v8, v8, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 26
    .line 27
    invoke-virtual {v8, v5}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 32
    .line 33
    iget-object v8, v8, Lq8/Z4;->f0:Landroid/widget/FrameLayout;

    .line 34
    .line 35
    invoke-virtual {v8}, Landroid/view/View;->getAlpha()F

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    cmpl-float v8, v8, v2

    .line 40
    .line 41
    if-nez v8, :cond_1

    .line 42
    .line 43
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 44
    .line 45
    iget-object v8, v8, Lq8/Z4;->f0:Landroid/widget/FrameLayout;

    .line 46
    .line 47
    invoke-virtual {v8, v7}, Landroid/view/View;->setAlpha(F)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 51
    .line 52
    iget-object v8, v8, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 53
    .line 54
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-eqz v8, :cond_2

    .line 59
    .line 60
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 61
    .line 62
    iget-object v8, v8, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 63
    .line 64
    invoke-virtual {v8, v6}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    :cond_2
    :goto_0
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 68
    .line 69
    if-nez v8, :cond_3

    .line 70
    .line 71
    invoke-static {v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    iput-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 76
    .line 77
    :cond_3
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 78
    .line 79
    if-eqz v8, :cond_15

    .line 80
    .line 81
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-lez v8, :cond_15

    .line 86
    .line 87
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 88
    .line 89
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-lez v8, :cond_15

    .line 94
    .line 95
    iget v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b:F

    .line 96
    .line 97
    const/high16 v9, -0x40800000    # -1.0f

    .line 98
    .line 99
    cmpl-float v8, v8, v9

    .line 100
    .line 101
    if-nez v8, :cond_4

    .line 102
    .line 103
    const/4 v8, 0x1

    .line 104
    iput-boolean v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->e:Z

    .line 105
    .line 106
    iget-object v8, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 107
    .line 108
    invoke-virtual {v0, v8}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->f(Landroid/view/View;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    iput-boolean v6, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->e:Z

    .line 113
    .line 114
    :goto_1
    new-instance v8, Landroid/graphics/Rect;

    .line 115
    .line 116
    invoke-direct {v8}, Landroid/graphics/Rect;-><init>()V

    .line 117
    .line 118
    .line 119
    iget-object v9, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 120
    .line 121
    iget-object v9, v9, Lq8/Z4;->a0:Lq8/V9;

    .line 122
    .line 123
    iget-object v9, v9, Lq8/V9;->l0:Landroidx/cardview/widget/CardView;

    .line 124
    .line 125
    invoke-virtual {v9, v8}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 126
    .line 127
    .line 128
    iget-object v9, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 129
    .line 130
    iget-object v10, v9, Lq8/Z4;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 131
    .line 132
    iget-object v9, v9, Lq8/Z4;->a0:Lq8/V9;

    .line 133
    .line 134
    iget-object v9, v9, Lq8/V9;->l0:Landroidx/cardview/widget/CardView;

    .line 135
    .line 136
    invoke-virtual {v10, v9, v8}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 137
    .line 138
    .line 139
    iget v9, v8, Landroid/graphics/Rect;->left:I

    .line 140
    .line 141
    iget v8, v8, Landroid/graphics/Rect;->top:I

    .line 142
    .line 143
    iget-object v10, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 144
    .line 145
    iget-object v10, v10, Lq8/Z4;->a0:Lq8/V9;

    .line 146
    .line 147
    iget-object v10, v10, Lq8/V9;->l0:Landroidx/cardview/widget/CardView;

    .line 148
    .line 149
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    iget-object v11, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 154
    .line 155
    iget-object v11, v11, Lq8/Z4;->a0:Lq8/V9;

    .line 156
    .line 157
    iget-object v11, v11, Lq8/V9;->l0:Landroidx/cardview/widget/CardView;

    .line 158
    .line 159
    invoke-virtual {v11}, Landroid/view/View;->getHeight()I

    .line 160
    .line 161
    .line 162
    move-result v11

    .line 163
    iget-object v12, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 164
    .line 165
    iget-object v12, v12, Lq8/Z4;->a0:Lq8/V9;

    .line 166
    .line 167
    iget-object v12, v12, Lq8/V9;->l0:Landroidx/cardview/widget/CardView;

    .line 168
    .line 169
    invoke-virtual {v12}, Landroidx/cardview/widget/CardView;->getRadius()F

    .line 170
    .line 171
    .line 172
    move-result v12

    .line 173
    new-instance v13, Landroid/graphics/Rect;

    .line 174
    .line 175
    invoke-direct {v13}, Landroid/graphics/Rect;-><init>()V

    .line 176
    .line 177
    .line 178
    iget-object v14, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 179
    .line 180
    invoke-virtual {v14, v13}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 181
    .line 182
    .line 183
    iget-object v14, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 184
    .line 185
    iget-object v14, v14, Lq8/Z4;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 186
    .line 187
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 188
    .line 189
    invoke-virtual {v14, v15, v13}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 190
    .line 191
    .line 192
    iget v14, v13, Landroid/graphics/Rect;->left:I

    .line 193
    .line 194
    int-to-float v14, v14

    .line 195
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 196
    .line 197
    invoke-virtual {v15}, Landroid/view/View;->getPivotX()F

    .line 198
    .line 199
    .line 200
    move-result v15

    .line 201
    move/from16 v16, v6

    .line 202
    .line 203
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 204
    .line 205
    invoke-virtual {v6}, Landroid/view/View;->getScaleX()F

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    sub-float v6, v7, v6

    .line 210
    .line 211
    mul-float/2addr v6, v15

    .line 212
    add-float/2addr v6, v14

    .line 213
    iget v13, v13, Landroid/graphics/Rect;->top:I

    .line 214
    .line 215
    int-to-float v13, v13

    .line 216
    iget-object v14, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 217
    .line 218
    invoke-virtual {v14}, Landroid/view/View;->getPivotY()F

    .line 219
    .line 220
    .line 221
    move-result v14

    .line 222
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 223
    .line 224
    invoke-virtual {v15}, Landroid/view/View;->getScaleY()F

    .line 225
    .line 226
    .line 227
    move-result v15

    .line 228
    sub-float v15, v7, v15

    .line 229
    .line 230
    mul-float/2addr v15, v14

    .line 231
    add-float/2addr v15, v13

    .line 232
    iget-object v13, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 233
    .line 234
    invoke-virtual {v13}, Landroid/view/View;->getWidth()I

    .line 235
    .line 236
    .line 237
    move-result v13

    .line 238
    int-to-float v13, v13

    .line 239
    iget v14, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b:F

    .line 240
    .line 241
    mul-float/2addr v13, v14

    .line 242
    iget-object v14, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 243
    .line 244
    invoke-virtual {v14}, Landroid/view/View;->getHeight()I

    .line 245
    .line 246
    .line 247
    move-result v14

    .line 248
    int-to-float v14, v14

    .line 249
    move/from16 v17, v7

    .line 250
    .line 251
    iget v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->c:F

    .line 252
    .line 253
    mul-float/2addr v14, v7

    .line 254
    int-to-float v7, v9

    .line 255
    invoke-static {v6, v7, v1, v7}, LI6/P;->a(FFFF)F

    .line 256
    .line 257
    .line 258
    move-result v9

    .line 259
    int-to-float v8, v8

    .line 260
    invoke-static {v15, v8, v1, v8}, LI6/P;->a(FFFF)F

    .line 261
    .line 262
    .line 263
    move-result v18

    .line 264
    sub-float/2addr v9, v6

    .line 265
    sub-float v6, v18, v15

    .line 266
    .line 267
    int-to-float v10, v10

    .line 268
    invoke-static {v13, v10, v1, v10}, LI6/P;->a(FFFF)F

    .line 269
    .line 270
    .line 271
    move-result v13

    .line 272
    int-to-float v11, v11

    .line 273
    invoke-static {v14, v11, v1, v11}, LI6/P;->a(FFFF)F

    .line 274
    .line 275
    .line 276
    move-result v14

    .line 277
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 278
    .line 279
    invoke-virtual {v15}, Landroid/view/View;->getWidth()I

    .line 280
    .line 281
    .line 282
    move-result v15

    .line 283
    int-to-float v15, v15

    .line 284
    div-float/2addr v13, v15

    .line 285
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 286
    .line 287
    invoke-virtual {v15}, Landroid/view/View;->getHeight()I

    .line 288
    .line 289
    .line 290
    move-result v15

    .line 291
    int-to-float v15, v15

    .line 292
    div-float/2addr v14, v15

    .line 293
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 294
    .line 295
    invoke-virtual {v15, v9}, Landroid/view/View;->setTranslationX(F)V

    .line 296
    .line 297
    .line 298
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 299
    .line 300
    invoke-virtual {v9, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 301
    .line 302
    .line 303
    invoke-static {v13}, Ljava/lang/Float;->isInfinite(F)Z

    .line 304
    .line 305
    .line 306
    move-result v6

    .line 307
    if-nez v6, :cond_5

    .line 308
    .line 309
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 310
    .line 311
    invoke-virtual {v6, v13}, Landroid/view/View;->setScaleX(F)V

    .line 312
    .line 313
    .line 314
    :cond_5
    invoke-static {v14}, Ljava/lang/Float;->isInfinite(F)Z

    .line 315
    .line 316
    .line 317
    move-result v6

    .line 318
    if-nez v6, :cond_6

    .line 319
    .line 320
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 321
    .line 322
    invoke-virtual {v6, v14}, Landroid/view/View;->setScaleY(F)V

    .line 323
    .line 324
    .line 325
    :cond_6
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 326
    .line 327
    instance-of v9, v6, Landroidx/cardview/widget/CardView;

    .line 328
    .line 329
    if-eqz v9, :cond_7

    .line 330
    .line 331
    iget v9, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->d:F

    .line 332
    .line 333
    invoke-static {v9, v12, v1, v12}, LI6/P;->a(FFFF)F

    .line 334
    .line 335
    .line 336
    move-result v9

    .line 337
    check-cast v6, Landroidx/cardview/widget/CardView;

    .line 338
    .line 339
    div-float/2addr v9, v13

    .line 340
    invoke-virtual {v6, v9}, Landroidx/cardview/widget/CardView;->setRadius(F)V

    .line 341
    .line 342
    .line 343
    :cond_7
    invoke-virtual {v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    if-eqz v6, :cond_8

    .line 348
    .line 349
    instance-of v9, v6, Lcom/apple/android/music/player/fragment/m;

    .line 350
    .line 351
    if-eqz v9, :cond_8

    .line 352
    .line 353
    check-cast v6, Lcom/apple/android/music/player/fragment/m;

    .line 354
    .line 355
    invoke-virtual {v6}, Lcom/apple/android/music/player/fragment/m;->v1()Landroid/graphics/Matrix;

    .line 356
    .line 357
    .line 358
    move-result-object v6

    .line 359
    goto :goto_2

    .line 360
    :cond_8
    const/4 v6, 0x0

    .line 361
    :goto_2
    if-eqz v6, :cond_b

    .line 362
    .line 363
    iget-object v9, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 364
    .line 365
    iget-object v9, v9, Lq8/Z4;->a0:Lq8/V9;

    .line 366
    .line 367
    iget-object v9, v9, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 368
    .line 369
    iget-boolean v9, v9, Lcom/apple/android/music/player/NowPlayingContentView;->e:Z

    .line 370
    .line 371
    if-eqz v9, :cond_b

    .line 372
    .line 373
    invoke-static {v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)Landroid/view/TextureView;

    .line 374
    .line 375
    .line 376
    move-result-object v9

    .line 377
    if-eqz v9, :cond_b

    .line 378
    .line 379
    const/16 v9, 0x9

    .line 380
    .line 381
    new-array v9, v9, [F

    .line 382
    .line 383
    invoke-virtual {v6, v9}, Landroid/graphics/Matrix;->getValues([F)V

    .line 384
    .line 385
    .line 386
    aget v6, v9, v16

    .line 387
    .line 388
    aget v9, v9, v5

    .line 389
    .line 390
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 391
    .line 392
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 393
    .line 394
    .line 395
    move-result v12

    .line 396
    int-to-float v12, v12

    .line 397
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 398
    .line 399
    invoke-virtual {v15}, Landroid/view/View;->getHeight()I

    .line 400
    .line 401
    .line 402
    move-result v15

    .line 403
    int-to-float v15, v15

    .line 404
    div-float/2addr v12, v15

    .line 405
    iget-object v15, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 406
    .line 407
    invoke-virtual {v15}, Landroid/view/View;->getWidth()I

    .line 408
    .line 409
    .line 410
    move-result v15

    .line 411
    int-to-float v15, v15

    .line 412
    mul-float/2addr v15, v13

    .line 413
    iget-object v13, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 414
    .line 415
    invoke-virtual {v13}, Landroid/view/View;->getHeight()I

    .line 416
    .line 417
    .line 418
    move-result v13

    .line 419
    int-to-float v13, v13

    .line 420
    mul-float/2addr v13, v14

    .line 421
    div-float/2addr v15, v13

    .line 422
    new-instance v13, Landroid/graphics/Matrix;

    .line 423
    .line 424
    invoke-direct {v13}, Landroid/graphics/Matrix;-><init>()V

    .line 425
    .line 426
    .line 427
    cmpl-float v14, v12, v15

    .line 428
    .line 429
    const/high16 v18, 0x40000000    # 2.0f

    .line 430
    .line 431
    if-lez v14, :cond_9

    .line 432
    .line 433
    div-float/2addr v12, v15

    .line 434
    mul-float/2addr v12, v6

    .line 435
    iget-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 436
    .line 437
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 438
    .line 439
    .line 440
    move-result v6

    .line 441
    int-to-float v6, v6

    .line 442
    div-float v6, v6, v18

    .line 443
    .line 444
    iget-object v14, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 445
    .line 446
    invoke-virtual {v14}, Landroid/view/View;->getHeight()I

    .line 447
    .line 448
    .line 449
    move-result v14

    .line 450
    int-to-float v14, v14

    .line 451
    div-float v14, v14, v18

    .line 452
    .line 453
    invoke-virtual {v13, v12, v9, v6, v14}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 454
    .line 455
    .line 456
    goto :goto_3

    .line 457
    :cond_9
    cmpg-float v14, v12, v15

    .line 458
    .line 459
    if-gez v14, :cond_a

    .line 460
    .line 461
    div-float/2addr v15, v12

    .line 462
    mul-float/2addr v15, v9

    .line 463
    iget-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 464
    .line 465
    invoke-virtual {v9}, Landroid/view/View;->getWidth()I

    .line 466
    .line 467
    .line 468
    move-result v9

    .line 469
    int-to-float v9, v9

    .line 470
    div-float v9, v9, v18

    .line 471
    .line 472
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 473
    .line 474
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 475
    .line 476
    .line 477
    move-result v12

    .line 478
    int-to-float v12, v12

    .line 479
    div-float v12, v12, v18

    .line 480
    .line 481
    invoke-virtual {v13, v6, v15, v9, v12}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 482
    .line 483
    .line 484
    goto :goto_3

    .line 485
    :cond_a
    iget-object v12, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 486
    .line 487
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 488
    .line 489
    .line 490
    move-result v12

    .line 491
    int-to-float v12, v12

    .line 492
    div-float v12, v12, v18

    .line 493
    .line 494
    iget-object v14, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 495
    .line 496
    invoke-virtual {v14}, Landroid/view/View;->getHeight()I

    .line 497
    .line 498
    .line 499
    move-result v14

    .line 500
    int-to-float v14, v14

    .line 501
    div-float v14, v14, v18

    .line 502
    .line 503
    invoke-virtual {v13, v6, v9, v12, v14}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 504
    .line 505
    .line 506
    :goto_3
    invoke-static {v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)Landroid/view/TextureView;

    .line 507
    .line 508
    .line 509
    move-result-object v6

    .line 510
    invoke-virtual {v6, v13}, Landroid/view/TextureView;->setTransform(Landroid/graphics/Matrix;)V

    .line 511
    .line 512
    .line 513
    invoke-static {v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)Landroid/view/TextureView;

    .line 514
    .line 515
    .line 516
    move-result-object v6

    .line 517
    invoke-virtual {v6}, Landroid/view/View;->invalidate()V

    .line 518
    .line 519
    .line 520
    :cond_b
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 521
    .line 522
    sget-object v9, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 523
    .line 524
    if-ne v6, v9, :cond_f

    .line 525
    .line 526
    iget v6, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h:I

    .line 527
    .line 528
    iget-object v9, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 529
    .line 530
    iget-boolean v12, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->f:Z

    .line 531
    .line 532
    const/4 v13, -0x1

    .line 533
    if-eqz v12, :cond_c

    .line 534
    .line 535
    move v14, v13

    .line 536
    goto :goto_4

    .line 537
    :cond_c
    iget v14, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:I

    .line 538
    .line 539
    :goto_4
    sub-int/2addr v6, v14

    .line 540
    int-to-float v6, v6

    .line 541
    iget v14, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g:I

    .line 542
    .line 543
    if-eqz v12, :cond_d

    .line 544
    .line 545
    goto :goto_5

    .line 546
    :cond_d
    iget v13, v9, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e:I

    .line 547
    .line 548
    :goto_5
    sub-int v9, v14, v13

    .line 549
    .line 550
    int-to-float v9, v9

    .line 551
    div-float/2addr v6, v9

    .line 552
    sub-float v9, v6, v2

    .line 553
    .line 554
    cmpg-float v6, v1, v6

    .line 555
    .line 556
    if-gtz v6, :cond_e

    .line 557
    .line 558
    div-float v6, v1, v9

    .line 559
    .line 560
    goto :goto_6

    .line 561
    :cond_e
    move/from16 v6, v17

    .line 562
    .line 563
    :goto_6
    iget v9, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f:I

    .line 564
    .line 565
    int-to-float v9, v9

    .line 566
    int-to-float v12, v14

    .line 567
    invoke-static {v2, v7, v6, v7}, LI6/P;->a(FFFF)F

    .line 568
    .line 569
    .line 570
    move-result v7

    .line 571
    invoke-static {v2, v8, v6, v8}, LI6/P;->a(FFFF)F

    .line 572
    .line 573
    .line 574
    move-result v8

    .line 575
    sub-float/2addr v7, v2

    .line 576
    sub-float/2addr v8, v2

    .line 577
    invoke-static {v9, v10, v6, v10}, LI6/P;->a(FFFF)F

    .line 578
    .line 579
    .line 580
    move-result v9

    .line 581
    invoke-static {v12, v11, v6, v11}, LI6/P;->a(FFFF)F

    .line 582
    .line 583
    .line 584
    move-result v10

    .line 585
    iget-object v11, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 586
    .line 587
    iget-object v11, v11, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 588
    .line 589
    invoke-virtual {v11, v7}, Landroid/view/View;->setTranslationX(F)V

    .line 590
    .line 591
    .line 592
    iget-object v7, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 593
    .line 594
    iget-object v7, v7, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 595
    .line 596
    invoke-virtual {v7, v8}, Landroid/view/View;->setTranslationY(F)V

    .line 597
    .line 598
    .line 599
    iget-object v7, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 600
    .line 601
    iget-object v7, v7, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 602
    .line 603
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 604
    .line 605
    .line 606
    move-result-object v7

    .line 607
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 608
    .line 609
    .line 610
    move-result v8

    .line 611
    iput v8, v7, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 612
    .line 613
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 614
    .line 615
    .line 616
    move-result v8

    .line 617
    iput v8, v7, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 618
    .line 619
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 620
    .line 621
    iget-object v8, v8, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 622
    .line 623
    invoke-virtual {v8, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 624
    .line 625
    .line 626
    iget-object v7, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 627
    .line 628
    iget-object v7, v7, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 629
    .line 630
    invoke-virtual {v7}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 631
    .line 632
    .line 633
    move-result-object v7

    .line 634
    check-cast v7, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;

    .line 635
    .line 636
    sub-float v6, v17, v6

    .line 637
    .line 638
    iput v6, v7, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;->a:F

    .line 639
    .line 640
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 641
    .line 642
    iget-object v6, v6, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 643
    .line 644
    invoke-virtual {v6}, Landroid/view/View;->invalidateOutline()V

    .line 645
    .line 646
    .line 647
    :cond_f
    invoke-virtual {v4}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 648
    .line 649
    .line 650
    move-result-object v6

    .line 651
    iget-boolean v7, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->e:Z

    .line 652
    .line 653
    if-eqz v7, :cond_10

    .line 654
    .line 655
    cmpl-float v7, v1, v17

    .line 656
    .line 657
    if-ltz v7, :cond_15

    .line 658
    .line 659
    :cond_10
    float-to-double v7, v1

    .line 660
    invoke-static {v7, v8}, Ljava/lang/Math;->log(D)D

    .line 661
    .line 662
    .line 663
    move-result-wide v7

    .line 664
    const-wide/high16 v9, 0x3fe0000000000000L    # 0.5

    .line 665
    .line 666
    mul-double/2addr v7, v9

    .line 667
    double-to-float v7, v7

    .line 668
    add-float v7, v7, v17

    .line 669
    .line 670
    invoke-static {v2, v7}, Ljava/lang/Math;->max(FF)F

    .line 671
    .line 672
    .line 673
    move-result v7

    .line 674
    instance-of v8, v6, Lha/e;

    .line 675
    .line 676
    if-eqz v8, :cond_11

    .line 677
    .line 678
    check-cast v6, Lha/e;

    .line 679
    .line 680
    invoke-interface {v6}, Lha/e;->D0()Ljava/util/List;

    .line 681
    .line 682
    .line 683
    move-result-object v6

    .line 684
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 685
    .line 686
    .line 687
    move-result-object v6

    .line 688
    :goto_7
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 689
    .line 690
    .line 691
    move-result v8

    .line 692
    if-eqz v8, :cond_11

    .line 693
    .line 694
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v8

    .line 698
    check-cast v8, Landroid/view/View;

    .line 699
    .line 700
    invoke-virtual {v8, v7}, Landroid/view/View;->setAlpha(F)V

    .line 701
    .line 702
    .line 703
    goto :goto_7

    .line 704
    :cond_11
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 705
    .line 706
    iget-object v6, v6, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 707
    .line 708
    invoke-virtual {v6, v7}, Landroid/view/View;->setAlpha(F)V

    .line 709
    .line 710
    .line 711
    const/high16 v6, -0x3c6a0000    # -300.0f

    .line 712
    .line 713
    mul-float/2addr v6, v1

    .line 714
    float-to-double v6, v6

    .line 715
    invoke-static {v6, v7}, Ljava/lang/Math;->exp(D)D

    .line 716
    .line 717
    .line 718
    move-result-wide v6

    .line 719
    double-to-float v6, v6

    .line 720
    iget-object v7, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 721
    .line 722
    iget-object v7, v7, Lq8/Z4;->a0:Lq8/V9;

    .line 723
    .line 724
    iget-object v7, v7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 725
    .line 726
    invoke-virtual {v7, v6}, Landroid/view/View;->setAlpha(F)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 730
    .line 731
    .line 732
    move-result-object v7

    .line 733
    instance-of v8, v7, Lha/e;

    .line 734
    .line 735
    if-eqz v8, :cond_12

    .line 736
    .line 737
    check-cast v7, Lha/e;

    .line 738
    .line 739
    invoke-interface {v7}, Lha/e;->D0()Ljava/util/List;

    .line 740
    .line 741
    .line 742
    move-result-object v7

    .line 743
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 744
    .line 745
    .line 746
    move-result-object v7

    .line 747
    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 748
    .line 749
    .line 750
    move-result v8

    .line 751
    if-eqz v8, :cond_12

    .line 752
    .line 753
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    move-result-object v8

    .line 757
    check-cast v8, Landroid/view/View;

    .line 758
    .line 759
    invoke-virtual {v8, v6}, Landroid/view/View;->setAlpha(F)V

    .line 760
    .line 761
    .line 762
    goto :goto_8

    .line 763
    :cond_12
    cmpl-float v1, v1, v17

    .line 764
    .line 765
    if-nez v1, :cond_13

    .line 766
    .line 767
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 768
    .line 769
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 770
    .line 771
    iget-object v0, v0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 772
    .line 773
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 774
    .line 775
    .line 776
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 777
    .line 778
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 779
    .line 780
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 781
    .line 782
    invoke-virtual {v0, v2}, Landroid/view/View;->setElevation(F)V

    .line 783
    .line 784
    .line 785
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 786
    .line 787
    iget-object v0, v0, Lq8/Z4;->f0:Landroid/widget/FrameLayout;

    .line 788
    .line 789
    move/from16 v1, v17

    .line 790
    .line 791
    invoke-virtual {v0, v1}, Landroid/view/View;->setElevation(F)V

    .line 792
    .line 793
    .line 794
    return-void

    .line 795
    :cond_13
    if-nez v3, :cond_14

    .line 796
    .line 797
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 798
    .line 799
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 800
    .line 801
    .line 802
    return-void

    .line 803
    :cond_14
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 804
    .line 805
    move/from16 v1, v16

    .line 806
    .line 807
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 808
    .line 809
    .line 810
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 811
    .line 812
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 813
    .line 814
    iget-object v0, v0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 815
    .line 816
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 817
    .line 818
    .line 819
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 820
    .line 821
    iget-object v0, v0, Lq8/Z4;->a0:Lq8/V9;

    .line 822
    .line 823
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 824
    .line 825
    const/high16 v1, 0x3f800000    # 1.0f

    .line 826
    .line 827
    invoke-virtual {v0, v1}, Landroid/view/View;->setElevation(F)V

    .line 828
    .line 829
    .line 830
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 831
    .line 832
    iget-object v0, v0, Lq8/Z4;->f0:Landroid/widget/FrameLayout;

    .line 833
    .line 834
    invoke-virtual {v0, v2}, Landroid/view/View;->setElevation(F)V

    .line 835
    .line 836
    .line 837
    :cond_15
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b:F

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 11
    .line 12
    iget v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->c:F

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 18
    .line 19
    instance-of v1, v0, Landroidx/cardview/widget/CardView;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    check-cast v0, Landroidx/cardview/widget/CardView;

    .line 24
    .line 25
    iget v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->d:F

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroidx/cardview/widget/CardView;->setRadius(F)V

    .line 28
    .line 29
    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 32
    .line 33
    const/high16 v0, -0x40800000    # -1.0f

    .line 34
    .line 35
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b:F

    .line 36
    .line 37
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->c:F

    .line 38
    .line 39
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->d:F

    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final f(Landroid/view/View;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->b:F

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->c:F

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->a:Landroid/view/View;

    .line 18
    .line 19
    instance-of v0, p1, Landroidx/cardview/widget/CardView;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p1, Landroidx/cardview/widget/CardView;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/cardview/widget/CardView;->getRadius()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/high16 p1, -0x40800000    # -1.0f

    .line 31
    .line 32
    :goto_0
    iput p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->d:F

    .line 33
    .line 34
    return-void
.end method
