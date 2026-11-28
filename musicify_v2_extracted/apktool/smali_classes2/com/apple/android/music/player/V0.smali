.class public final Lcom/apple/android/music/player/V0;
.super Lcom/apple/android/music/player/i1;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/V0$j;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/player/i1<",
        "Lcom/apple/android/music/player/V0$j;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic D:I


# instance fields
.field public A:Landroid/animation/AnimatorSet;

.field public B:Landroid/animation/ValueAnimator;

.field public C:Landroid/animation/ValueAnimator;

.field public final j:Landroid/view/LayoutInflater;

.field public final k:Lcom/apple/android/music/player/e1;

.field public l:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

.field public m:Lcom/apple/android/music/ttml/j;

.field public final n:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final o:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public p:Lcom/apple/android/music/player/fragment/K;

.field public final q:Lcom/apple/android/music/player/W0;

.field public final r:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;

.field public s:Z

.field public t:Z

.field public final u:F

.field public final v:F

.field public w:I

.field public x:I

.field public y:J

.field public z:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/player/e1;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/i1;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/TreeSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/TreeSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/player/V0;->n:Ljava/util/TreeSet;

    .line 10
    .line 11
    new-instance v0, Ljava/util/TreeSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/TreeSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/player/V0;->o:Ljava/util/TreeSet;

    .line 17
    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p0, Lcom/apple/android/music/player/V0;->w:I

    .line 20
    .line 21
    iput v0, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 22
    .line 23
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/player/V0;->j:Landroid/view/LayoutInflater;

    .line 28
    .line 29
    iput-object p2, p0, Lcom/apple/android/music/player/V0;->k:Lcom/apple/android/music/player/e1;

    .line 30
    .line 31
    iput-object p3, p0, Lcom/apple/android/music/player/V0;->r:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->u(Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    sget-object p3, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 42
    .line 43
    const p3, 0x7f07021d

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput p2, p0, Lcom/apple/android/music/player/V0;->u:F

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const p2, 0x7f07021e

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getFloat(I)F

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lcom/apple/android/music/player/V0;->v:F

    .line 64
    .line 65
    new-instance p1, Lcom/apple/android/music/player/W0;

    .line 66
    .line 67
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/W0;-><init>(Lcom/apple/android/music/player/V0;)V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, Lcom/apple/android/music/player/V0;->q:Lcom/apple/android/music/player/W0;

    .line 71
    .line 72
    return-void
.end method

.method public static X()Z
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "transition_animation_scale"

    .line 12
    .line 13
    const/high16 v2, 0x3f800000    # 1.0f

    .line 14
    .line 15
    invoke-static {v0, v1, v2}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v3, "window_animation_scale"

    .line 28
    .line 29
    invoke-static {v1, v3, v2}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x0

    .line 34
    cmpl-float v0, v0, v2

    .line 35
    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    cmpl-float v0, v1, v2

    .line 39
    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    return v0

    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    return v0
.end method


# virtual methods
.method public final B()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final D()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/V0;->t:Z

    .line 2
    .line 3
    return p0
.end method

.method public final F(IZ)I
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-ge p1, p0, :cond_1

    .line 8
    .line 9
    :goto_0
    return p1

    .line 10
    :cond_1
    if-eqz p2, :cond_2

    .line 11
    .line 12
    add-int/lit8 p1, p1, -0x1

    .line 13
    .line 14
    return p1

    .line 15
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    return p1
.end method

.method public final G(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p1, Lcom/apple/android/music/player/V0$j;

    .line 3
    .line 4
    if-eqz v1, :cond_1

    .line 5
    .line 6
    move-object v2, p1

    .line 7
    check-cast v2, Lcom/apple/android/music/player/V0$j;

    .line 8
    .line 9
    iget-object v2, v2, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    instance-of v3, v2, Lq8/m9;

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    check-cast v2, Lq8/m9;

    .line 20
    .line 21
    new-instance p1, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v1, v2, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    iget-object v1, v2, Lq8/m9;->Y:Landroid/widget/ImageView;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    iget-object v1, v2, Lq8/m9;->Z:Landroid/widget/ImageView;

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->W()I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-eqz v1, :cond_0

    .line 65
    .line 66
    invoke-static {p1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    :goto_0
    if-ge v2, v1, :cond_4

    .line 74
    .line 75
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Landroid/widget/ImageView;

    .line 80
    .line 81
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 86
    .line 87
    .line 88
    const/4 v4, 0x0

    .line 89
    invoke-virtual {v3, v4}, Landroid/view/View;->setAlpha(F)V

    .line 90
    .line 91
    .line 92
    sget-object v4, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 93
    .line 94
    const/4 v5, 0x2

    .line 95
    new-array v5, v5, [F

    .line 96
    .line 97
    fill-array-data v5, :array_0

    .line 98
    .line 99
    .line 100
    invoke-static {v3, v4, v5}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    new-instance v4, Landroid/view/animation/AccelerateInterpolator;

    .line 105
    .line 106
    invoke-direct {v4}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 110
    .line 111
    .line 112
    const-wide/16 v4, 0x2ee

    .line 113
    .line 114
    invoke-virtual {v3, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 115
    .line 116
    .line 117
    mul-int/lit8 v4, v2, 0x32

    .line 118
    .line 119
    int-to-long v4, v4

    .line 120
    invoke-virtual {v3, v4, v5}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3}, Landroid/animation/ObjectAnimator;->start()V

    .line 124
    .line 125
    .line 126
    add-int/2addr v2, v0

    .line 127
    goto :goto_0

    .line 128
    :cond_1
    if-eqz v1, :cond_4

    .line 129
    .line 130
    move-object v1, p1

    .line 131
    check-cast v1, Lcom/apple/android/music/player/V0$j;

    .line 132
    .line 133
    iget-object v2, v1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 134
    .line 135
    instance-of v3, v2, Lq8/k9;

    .line 136
    .line 137
    if-eqz v3, :cond_4

    .line 138
    .line 139
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->o:Ljava/util/TreeSet;

    .line 148
    .line 149
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-virtual {v0, v3}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_3

    .line 158
    .line 159
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->n:Ljava/util/TreeSet;

    .line 160
    .line 161
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v0, v3}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-nez v0, :cond_3

    .line 170
    .line 171
    iget-object p0, v1, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 172
    .line 173
    if-eqz p0, :cond_2

    .line 174
    .line 175
    return-void

    .line 176
    :cond_2
    check-cast v2, Lq8/k9;

    .line 177
    .line 178
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 179
    .line 180
    invoke-virtual {v2, p0}, Lq8/k9;->p0(Ljava/lang/Boolean;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_3
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/player/V0;->T(Lcom/apple/android/music/player/V0$j;I)V

    .line 185
    .line 186
    .line 187
    :cond_4
    return-void

    .line 188
    nop

    .line 189
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final H(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    check-cast v1, Lcom/apple/android/music/player/V0$j;

    .line 7
    .line 8
    iget-object v2, v1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    instance-of v2, v2, Lq8/k9;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/player/V0;->T(Lcom/apple/android/music/player/V0$j;I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    if-eqz v0, :cond_1

    .line 28
    .line 29
    check-cast p1, Lcom/apple/android/music/player/V0$j;

    .line 30
    .line 31
    iget-object p1, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 32
    .line 33
    instance-of v0, p1, Lq8/m9;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    check-cast p1, Lq8/m9;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, v1}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/V0;->U(Lq8/m9;Z)V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public final I(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/player/V0$j;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    instance-of v1, v1, Lq8/k9;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/V0;->T(Lcom/apple/android/music/player/V0$j;I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final J()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->pause()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->pause()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final K()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->pause()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->pause()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final L()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->resume()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->resume()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final M(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/player/V0$j;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    instance-of v0, v0, Lq8/m9;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->w()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;->h0:Z

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/player/i1;->B()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    const/16 p1, -0x1f4

    .line 40
    .line 41
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final N(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 12

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    instance-of v3, p1, Lcom/apple/android/music/player/V0$j;

    .line 5
    .line 6
    if-eqz v3, :cond_3

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/player/V0$j;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    instance-of v3, p1, Lq8/m9;

    .line 13
    .line 14
    if-eqz v3, :cond_3

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 17
    .line 18
    if-eqz v3, :cond_3

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    iget-object v3, v3, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 25
    .line 26
    iget-object v4, v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 27
    .line 28
    iget-object v4, v4, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView;->y0()V

    .line 31
    .line 32
    .line 33
    iget-object v3, v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 34
    .line 35
    iput-boolean v2, v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;->h0:Z

    .line 36
    .line 37
    :cond_0
    iget-object v3, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v3}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    check-cast p1, Lq8/m9;

    .line 56
    .line 57
    iget-object v4, p1, Lq8/m9;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 58
    .line 59
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 64
    .line 65
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    iget v7, v5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 70
    .line 71
    sub-int/2addr v6, v7

    .line 72
    iget v7, v5, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 73
    .line 74
    sub-int/2addr v6, v7

    .line 75
    invoke-virtual {v4}, Landroid/view/View;->getPaddingTop()I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    sub-int/2addr v6, v7

    .line 80
    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    sub-int/2addr v6, v7

    .line 85
    if-nez v3, :cond_1

    .line 86
    .line 87
    iget v3, v5, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 88
    .line 89
    invoke-virtual {v4}, Landroid/view/View;->getPaddingLeft()I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    add-int/2addr v7, v3

    .line 94
    int-to-float v3, v7

    .line 95
    goto :goto_0

    .line 96
    :cond_1
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    iget v7, v5, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 101
    .line 102
    sub-int/2addr v3, v7

    .line 103
    invoke-virtual {v4}, Landroid/view/View;->getPaddingRight()I

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    sub-int/2addr v3, v7

    .line 108
    int-to-float v3, v3

    .line 109
    :goto_0
    invoke-virtual {v4, v3}, Landroid/view/View;->setPivotX(F)V

    .line 110
    .line 111
    .line 112
    iget v3, v5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 113
    .line 114
    invoke-virtual {v4}, Landroid/view/View;->getPaddingTop()I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    add-int/2addr v5, v3

    .line 119
    int-to-float v3, v5

    .line 120
    int-to-float v5, v6

    .line 121
    const/high16 v6, 0x40000000    # 2.0f

    .line 122
    .line 123
    div-float/2addr v5, v6

    .line 124
    add-float/2addr v5, v3

    .line 125
    invoke-virtual {v4, v5}, Landroid/view/View;->setPivotY(F)V

    .line 126
    .line 127
    .line 128
    sget-object v3, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 129
    .line 130
    invoke-virtual {v4}, Landroid/view/View;->getScaleX()F

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    const v6, 0x3f99999a    # 1.2f

    .line 135
    .line 136
    .line 137
    new-array v7, v0, [F

    .line 138
    .line 139
    aput v5, v7, v2

    .line 140
    .line 141
    aput v6, v7, v1

    .line 142
    .line 143
    invoke-static {v3, v7}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    sget-object v7, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 148
    .line 149
    invoke-virtual {v4}, Landroid/view/View;->getScaleY()F

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    new-array v0, v0, [F

    .line 154
    .line 155
    aput v8, v0, v2

    .line 156
    .line 157
    aput v6, v0, v1

    .line 158
    .line 159
    invoke-static {v7, v0}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    filled-new-array {v5, v0}, [Landroid/animation/PropertyValuesHolder;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {v4, v0}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    new-instance v5, Landroid/view/animation/PathInterpolator;

    .line 172
    .line 173
    const/high16 v6, 0x3e800000    # 0.25f

    .line 174
    .line 175
    const v8, 0x3dcccccd    # 0.1f

    .line 176
    .line 177
    .line 178
    const/high16 v9, 0x3f800000    # 1.0f

    .line 179
    .line 180
    invoke-direct {v5, v6, v8, v6, v9}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v5}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 184
    .line 185
    .line 186
    const-wide/16 v10, 0x2ee

    .line 187
    .line 188
    invoke-virtual {v0, v10, v11}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 189
    .line 190
    .line 191
    const/high16 v5, 0x3f000000    # 0.5f

    .line 192
    .line 193
    new-array v8, v1, [F

    .line 194
    .line 195
    aput v5, v8, v2

    .line 196
    .line 197
    invoke-static {v3, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    new-array v8, v1, [F

    .line 202
    .line 203
    aput v5, v8, v2

    .line 204
    .line 205
    invoke-static {v7, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    filled-new-array {v3, v5}, [Landroid/animation/PropertyValuesHolder;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-static {v4, v3}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    new-instance v5, Landroid/view/animation/PathInterpolator;

    .line 218
    .line 219
    const/4 v7, 0x0

    .line 220
    const v8, 0x3e4ccccd    # 0.2f

    .line 221
    .line 222
    .line 223
    invoke-direct {v5, v6, v7, v9, v8}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, v5}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 227
    .line 228
    .line 229
    const-wide/16 v10, 0xfa

    .line 230
    .line 231
    invoke-virtual {v3, v10, v11}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 232
    .line 233
    .line 234
    sget-object v5, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 235
    .line 236
    new-array v1, v1, [F

    .line 237
    .line 238
    aput v7, v1, v2

    .line 239
    .line 240
    invoke-static {v4, v5, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    new-instance v2, Landroid/view/animation/PathInterpolator;

    .line 245
    .line 246
    invoke-direct {v2, v6, v7, v9, v8}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, v10, v11}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 253
    .line 254
    .line 255
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 256
    .line 257
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2, v3}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    invoke-virtual {v3, v1}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v1, v0}, Landroid/animation/AnimatorSet$Builder;->after(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    iget-object v1, p0, Lcom/apple/android/music/player/V0;->B:Landroid/animation/ValueAnimator;

    .line 273
    .line 274
    if-eqz v1, :cond_2

    .line 275
    .line 276
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet$Builder;->after(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 277
    .line 278
    .line 279
    :cond_2
    new-instance v0, Lcom/apple/android/music/player/V0$b;

    .line 280
    .line 281
    invoke-direct {v0, p0, v4, p1}, Lcom/apple/android/music/player/V0$b;-><init>(Lcom/apple/android/music/player/V0;Landroidx/constraintlayout/widget/ConstraintLayout;Lq8/m9;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v2, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->start()V

    .line 288
    .line 289
    .line 290
    :cond_3
    return-void
.end method

.method public final O()V
    .locals 0

    .line 1
    return-void
.end method

.method public final varargs P(Ljava/util/List;I[Landroid/util/Pair;)V
    .locals 11

    .line 1
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/V0;->n:Ljava/util/TreeSet;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {v1, p1}, Lcom/apple/android/music/player/i1;->E(Ljava/util/TreeSet;Ljava/util/Collection;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_7

    .line 16
    .line 17
    :cond_0
    array-length v0, p3

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    if-lez v0, :cond_2

    .line 21
    .line 22
    new-instance v0, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    array-length v4, p3

    .line 28
    move v5, v2

    .line 29
    :goto_0
    if-ge v5, v4, :cond_3

    .line 30
    .line 31
    aget-object v6, p3, v5

    .line 32
    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    iget-object v7, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v7, Lcom/apple/android/music/player/i1$a;

    .line 38
    .line 39
    iget-object v6, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {v0, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move-object v0, v3

    .line 48
    :cond_3
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    const/4 v4, -0x1

    .line 53
    if-eqz p3, :cond_9

    .line 54
    .line 55
    const/16 p3, 0x1b58

    .line 56
    .line 57
    if-lt p2, p3, :cond_9

    .line 58
    .line 59
    add-int/lit16 p2, p2, -0x320

    .line 60
    .line 61
    iput p2, p0, Lcom/apple/android/music/player/V0;->w:I

    .line 62
    .line 63
    iget p2, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 64
    .line 65
    iput v4, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 66
    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    sget-object p3, Lcom/apple/android/music/player/i1$a;->PLAYBACK_POSITION:Lcom/apple/android/music/player/i1$a;

    .line 70
    .line 71
    invoke-interface {v0, p3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-eqz v5, :cond_5

    .line 76
    .line 77
    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    instance-of v5, v5, Ljava/lang/Long;

    .line 82
    .line 83
    if-eqz v5, :cond_5

    .line 84
    .line 85
    iget-object v5, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 86
    .line 87
    if-eqz v5, :cond_5

    .line 88
    .line 89
    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    check-cast p3, Ljava/lang/Long;

    .line 94
    .line 95
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 96
    .line 97
    .line 98
    move-result-wide v5

    .line 99
    iget-object p3, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 100
    .line 101
    invoke-virtual {p3}, Lcom/apple/android/music/ttml/j;->b()I

    .line 102
    .line 103
    .line 104
    move-result p3

    .line 105
    move v7, v2

    .line 106
    :goto_1
    if-ge v7, p3, :cond_5

    .line 107
    .line 108
    iget-object v8, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 109
    .line 110
    invoke-virtual {v8, v7}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    int-to-long v9, v9

    .line 123
    cmp-long v9, v5, v9

    .line 124
    .line 125
    if-gez v9, :cond_4

    .line 126
    .line 127
    iput v7, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 128
    .line 129
    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    :goto_2
    iget p3, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 137
    .line 138
    if-eq p3, v4, :cond_8

    .line 139
    .line 140
    if-eq p3, p2, :cond_7

    .line 141
    .line 142
    if-eq p2, v4, :cond_6

    .line 143
    .line 144
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->j(I)V

    .line 145
    .line 146
    .line 147
    :cond_6
    iput-object v3, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 148
    .line 149
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 150
    .line 151
    .line 152
    move-result-wide p2

    .line 153
    iput-wide p2, p0, Lcom/apple/android/music/player/V0;->y:J

    .line 154
    .line 155
    iget p2, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 156
    .line 157
    iget-object p3, p0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 158
    .line 159
    const/4 v3, 0x1

    .line 160
    invoke-virtual {p3, p2, v3}, Landroidx/recyclerview/widget/RecyclerView$g;->e(II)V

    .line 161
    .line 162
    .line 163
    iget-object p2, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 164
    .line 165
    if-eqz p2, :cond_b

    .line 166
    .line 167
    iget p3, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 168
    .line 169
    invoke-virtual {p2, p3, p3}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 170
    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 174
    .line 175
    .line 176
    move-result-wide p1

    .line 177
    iget-wide v0, p0, Lcom/apple/android/music/player/V0;->y:J

    .line 178
    .line 179
    sub-long/2addr p1, v0

    .line 180
    const-wide/16 v0, 0xfa0

    .line 181
    .line 182
    cmp-long p1, p1, v0

    .line 183
    .line 184
    if-ltz p1, :cond_11

    .line 185
    .line 186
    iput-object v3, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 187
    .line 188
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 189
    .line 190
    .line 191
    move-result-wide p1

    .line 192
    iput-wide p1, p0, Lcom/apple/android/music/player/V0;->y:J

    .line 193
    .line 194
    iget p1, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 195
    .line 196
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_8
    if-eq p2, v4, :cond_b

    .line 201
    .line 202
    iput-object v3, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 203
    .line 204
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->j(I)V

    .line 208
    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_9
    iget p2, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 212
    .line 213
    if-eq p2, v4, :cond_b

    .line 214
    .line 215
    if-eqz v0, :cond_a

    .line 216
    .line 217
    sget-object p2, Lcom/apple/android/music/player/i1$a;->PAUSE_REQUESTED:Lcom/apple/android/music/player/i1$a;

    .line 218
    .line 219
    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result p2

    .line 223
    if-eqz p2, :cond_a

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_a
    iput-object v3, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 227
    .line 228
    iget p2, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 229
    .line 230
    iput v4, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 231
    .line 232
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->j(I)V

    .line 236
    .line 237
    .line 238
    :cond_b
    :goto_3
    if-eqz v0, :cond_c

    .line 239
    .line 240
    sget-object p2, Lcom/apple/android/music/player/i1$a;->PAUSE_REQUESTED:Lcom/apple/android/music/player/i1$a;

    .line 241
    .line 242
    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    if-eqz p2, :cond_c

    .line 247
    .line 248
    goto/16 :goto_7

    .line 249
    .line 250
    :cond_c
    iget-object p2, p0, Lcom/apple/android/music/player/V0;->o:Ljava/util/TreeSet;

    .line 251
    .line 252
    invoke-virtual {p2}, Ljava/util/TreeSet;->clear()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2, v1}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1}, Ljava/util/TreeSet;->clear()V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1, p1}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 262
    .line 263
    .line 264
    iget-object p1, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 265
    .line 266
    if-eqz p1, :cond_11

    .line 267
    .line 268
    invoke-virtual {v1}, Ljava/util/TreeSet;->isEmpty()Z

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    if-nez p1, :cond_f

    .line 273
    .line 274
    new-instance p1, Ljava/util/TreeSet;

    .line 275
    .line 276
    invoke-direct {p1, p2}, Ljava/util/TreeSet;-><init>(Ljava/util/SortedSet;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p1, v1}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 280
    .line 281
    .line 282
    new-instance p3, Ljava/util/HashSet;

    .line 283
    .line 284
    invoke-direct {p3, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 285
    .line 286
    .line 287
    invoke-interface {p3, v1}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    .line 288
    .line 289
    .line 290
    invoke-virtual {p3}, Ljava/util/HashSet;->isEmpty()Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-nez v0, :cond_d

    .line 295
    .line 296
    invoke-virtual {v1}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    check-cast v0, Ljava/lang/Integer;

    .line 301
    .line 302
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    invoke-virtual {p2}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    check-cast v2, Ljava/lang/Integer;

    .line 311
    .line 312
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 313
    .line 314
    .line 315
    move-result v2

    .line 316
    if-le v0, v2, :cond_d

    .line 317
    .line 318
    invoke-static {v1}, Lcom/apple/android/music/player/i1;->A(Ljava/util/TreeSet;)Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-nez v0, :cond_d

    .line 323
    .line 324
    iget-object p2, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 325
    .line 326
    invoke-virtual {v1}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    check-cast v0, Ljava/lang/Integer;

    .line 331
    .line 332
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    invoke-virtual {v1}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    check-cast v1, Ljava/lang/Integer;

    .line 341
    .line 342
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    invoke-virtual {p2, v0, v1}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p1, p3}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 350
    .line 351
    .line 352
    goto :goto_4

    .line 353
    :cond_d
    invoke-static {p2, v1}, Lcom/apple/android/music/player/i1;->E(Ljava/util/TreeSet;Ljava/util/Collection;)Z

    .line 354
    .line 355
    .line 356
    move-result p2

    .line 357
    if-nez p2, :cond_e

    .line 358
    .line 359
    iget-object p2, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 360
    .line 361
    invoke-virtual {v1}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    check-cast v0, Ljava/lang/Integer;

    .line 366
    .line 367
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    invoke-virtual {v1}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    check-cast v1, Ljava/lang/Integer;

    .line 376
    .line 377
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    invoke-virtual {p2, v0, v1}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {p1, p3}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 385
    .line 386
    .line 387
    goto :goto_4

    .line 388
    :cond_e
    invoke-virtual {p1, v1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :goto_4
    invoke-virtual {p1}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 392
    .line 393
    .line 394
    move-result-object p1

    .line 395
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 396
    .line 397
    .line 398
    move-result p2

    .line 399
    if-eqz p2, :cond_11

    .line 400
    .line 401
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object p2

    .line 405
    check-cast p2, Ljava/lang/Integer;

    .line 406
    .line 407
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 408
    .line 409
    .line 410
    move-result p2

    .line 411
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 412
    .line 413
    .line 414
    goto :goto_5

    .line 415
    :cond_f
    invoke-virtual {p2}, Ljava/util/TreeSet;->isEmpty()Z

    .line 416
    .line 417
    .line 418
    move-result p1

    .line 419
    if-nez p1, :cond_10

    .line 420
    .line 421
    invoke-virtual {p2}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 426
    .line 427
    .line 428
    move-result p2

    .line 429
    if-eqz p2, :cond_10

    .line 430
    .line 431
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object p2

    .line 435
    check-cast p2, Ljava/lang/Integer;

    .line 436
    .line 437
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 438
    .line 439
    .line 440
    move-result p2

    .line 441
    invoke-virtual {p0, p2, v2}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 442
    .line 443
    .line 444
    move-result p2

    .line 445
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 446
    .line 447
    .line 448
    goto :goto_6

    .line 449
    :cond_10
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 450
    .line 451
    invoke-virtual {p0, v4, v4}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 452
    .line 453
    .line 454
    :cond_11
    :goto_7
    return-void
.end method

.method public final Q(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/V0;->s:Z

    .line 2
    .line 3
    return-void
.end method

.method public final R(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/V0;->t:Z

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/player/V0;->t:Z

    .line 4
    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final S(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 4

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->w()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/player/V0;->o:Ljava/util/TreeSet;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/apple/android/music/player/V0;->n:Ljava/util/TreeSet;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/player/V0;->l:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/apple/android/music/ttml/j;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Lcom/apple/android/music/ttml/j;-><init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->k(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Ljava/lang/CharSequence;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/apple/android/music/player/V0;->z:Ljava/lang/CharSequence;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/util/TreeSet;->clear()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/util/TreeSet;->clear()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->w()V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lcom/apple/android/music/player/V0;->l:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 55
    .line 56
    iput-object v1, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/util/TreeSet;->clear()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/util/TreeSet;->clear()V

    .line 62
    .line 63
    .line 64
    iput v0, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final T(Lcom/apple/android/music/player/V0$j;I)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/player/i1$b;->y:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/player/i1;->h:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p1, Lcom/apple/android/music/player/i1$b;->y:Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/player/i1;->i:Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/player/V0;->s:Z

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/player/V0;->X()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/V0;->V(Lcom/apple/android/music/player/V0$j;I)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method public final U(Lq8/m9;Z)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x2

    .line 9
    iget-object v6, v0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    if-eqz v6, :cond_0

    .line 12
    .line 13
    invoke-virtual {v6}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v8, v0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 18
    .line 19
    invoke-virtual {v8}, Landroid/animation/ValueAnimator;->getDuration()J

    .line 20
    .line 21
    .line 22
    move-result-wide v8

    .line 23
    long-to-float v8, v8

    .line 24
    mul-float/2addr v6, v8

    .line 25
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v6, 0x0

    .line 31
    :goto_0
    iget v8, v0, Lcom/apple/android/music/player/V0;->w:I

    .line 32
    .line 33
    sub-int/2addr v8, v6

    .line 34
    if-gez v8, :cond_1

    .line 35
    .line 36
    goto/16 :goto_7

    .line 37
    .line 38
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/player/V0;->w()V

    .line 39
    .line 40
    .line 41
    new-instance v9, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v10, v1, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 47
    .line 48
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    iget-object v10, v1, Lq8/m9;->Y:Landroid/widget/ImageView;

    .line 52
    .line 53
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    iget-object v10, v1, Lq8/m9;->Z:Landroid/widget/ImageView;

    .line 57
    .line 58
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    sget-object v10, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    const v11, 0x7f0603d0

    .line 68
    .line 69
    .line 70
    invoke-virtual {v10, v11}, Landroid/content/Context;->getColor(I)I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/player/V0;->W()I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v12

    .line 82
    :goto_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v13

    .line 86
    if-eqz v13, :cond_2

    .line 87
    .line 88
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v13

    .line 92
    check-cast v13, Landroid/widget/ImageView;

    .line 93
    .line 94
    invoke-static {v11}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 95
    .line 96
    .line 97
    move-result-object v14

    .line 98
    invoke-virtual {v13, v14}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_2
    if-eqz v2, :cond_3

    .line 103
    .line 104
    invoke-static {v9}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    new-instance v12, Ljava/util/LinkedList;

    .line 108
    .line 109
    invoke-direct {v12}, Ljava/util/LinkedList;-><init>()V

    .line 110
    .line 111
    .line 112
    iget v13, v0, Lcom/apple/android/music/player/V0;->w:I

    .line 113
    .line 114
    add-int/lit16 v13, v13, 0x2ee

    .line 115
    .line 116
    int-to-float v13, v13

    .line 117
    const/high16 v14, 0x40400000    # 3.0f

    .line 118
    .line 119
    div-float/2addr v13, v14

    .line 120
    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 125
    .line 126
    .line 127
    move-result v14

    .line 128
    move/from16 v16, v13

    .line 129
    .line 130
    const/4 v15, 0x0

    .line 131
    const/16 v17, 0x0

    .line 132
    .line 133
    :goto_2
    if-ge v15, v14, :cond_9

    .line 134
    .line 135
    if-eqz v15, :cond_5

    .line 136
    .line 137
    if-eq v15, v4, :cond_4

    .line 138
    .line 139
    mul-int/lit8 v16, v13, 0x2

    .line 140
    .line 141
    move/from16 v18, v4

    .line 142
    .line 143
    iget v4, v0, Lcom/apple/android/music/player/V0;->w:I

    .line 144
    .line 145
    sub-int v4, v4, v16

    .line 146
    .line 147
    move v3, v4

    .line 148
    move/from16 v4, v16

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_4
    move/from16 v18, v4

    .line 152
    .line 153
    move v4, v13

    .line 154
    move/from16 v3, v16

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_5
    move/from16 v18, v4

    .line 158
    .line 159
    move/from16 v3, v16

    .line 160
    .line 161
    move/from16 v4, v17

    .line 162
    .line 163
    :goto_3
    add-int v19, v4, v3

    .line 164
    .line 165
    invoke-virtual {v9, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v20

    .line 169
    move-object/from16 v7, v20

    .line 170
    .line 171
    check-cast v7, Landroid/widget/ImageView;

    .line 172
    .line 173
    sub-int v19, v19, v6

    .line 174
    .line 175
    if-lez v19, :cond_7

    .line 176
    .line 177
    if-ge v4, v6, :cond_6

    .line 178
    .line 179
    sub-int v4, v6, v4

    .line 180
    .line 181
    int-to-float v4, v4

    .line 182
    int-to-float v5, v3

    .line 183
    div-float/2addr v4, v5

    .line 184
    move/from16 v5, v19

    .line 185
    .line 186
    move/from16 v19, v4

    .line 187
    .line 188
    move v4, v5

    .line 189
    move/from16 v5, v17

    .line 190
    .line 191
    :goto_4
    move/from16 v22, v6

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_6
    sub-int/2addr v4, v6

    .line 195
    move v5, v4

    .line 196
    const/16 v19, 0x0

    .line 197
    .line 198
    move v4, v3

    .line 199
    goto :goto_4

    .line 200
    :goto_5
    int-to-float v6, v3

    .line 201
    move/from16 v23, v3

    .line 202
    .line 203
    int-to-float v3, v13

    .line 204
    div-float/2addr v6, v3

    .line 205
    move/from16 v24, v6

    .line 206
    .line 207
    const/4 v3, 0x2

    .line 208
    new-array v6, v3, [F

    .line 209
    .line 210
    aput v19, v6, v17

    .line 211
    .line 212
    aput v24, v6, v18

    .line 213
    .line 214
    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    int-to-long v5, v5

    .line 219
    invoke-virtual {v3, v5, v6}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 220
    .line 221
    .line 222
    int-to-long v4, v4

    .line 223
    invoke-virtual {v3, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 224
    .line 225
    .line 226
    new-instance v4, Landroid/view/animation/PathInterpolator;

    .line 227
    .line 228
    const/high16 v5, 0x3e800000    # 0.25f

    .line 229
    .line 230
    const v6, 0x3f147ae1    # 0.58f

    .line 231
    .line 232
    .line 233
    move-object/from16 v19, v9

    .line 234
    .line 235
    move/from16 v21, v13

    .line 236
    .line 237
    const/4 v9, 0x0

    .line 238
    const/high16 v13, 0x3f800000    # 1.0f

    .line 239
    .line 240
    invoke-direct {v4, v9, v5, v13, v6}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 244
    .line 245
    .line 246
    new-instance v4, Lcom/apple/android/music/player/V0$e;

    .line 247
    .line 248
    invoke-direct {v4, v11, v10, v7}, Lcom/apple/android/music/player/V0$e;-><init>(IILandroid/widget/ImageView;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v12, v3}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    invoke-virtual/range {v19 .. v19}, Ljava/util/ArrayList;->size()I

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    add-int/lit8 v3, v3, -0x1

    .line 262
    .line 263
    if-ne v15, v3, :cond_8

    .line 264
    .line 265
    const/4 v3, 0x2

    .line 266
    new-array v4, v3, [F

    .line 267
    .line 268
    aput v24, v4, v17

    .line 269
    .line 270
    aput v13, v4, v18

    .line 271
    .line 272
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    iput-object v3, v0, Lcom/apple/android/music/player/V0;->B:Landroid/animation/ValueAnimator;

    .line 277
    .line 278
    const-wide/16 v4, 0x2ee

    .line 279
    .line 280
    invoke-virtual {v3, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 281
    .line 282
    .line 283
    iget-object v3, v0, Lcom/apple/android/music/player/V0;->B:Landroid/animation/ValueAnimator;

    .line 284
    .line 285
    new-instance v4, Landroid/view/animation/LinearInterpolator;

    .line 286
    .line 287
    invoke-direct {v4}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 291
    .line 292
    .line 293
    iget-object v3, v0, Lcom/apple/android/music/player/V0;->B:Landroid/animation/ValueAnimator;

    .line 294
    .line 295
    new-instance v4, Lcom/apple/android/music/player/V0$f;

    .line 296
    .line 297
    invoke-direct {v4, v11, v10, v7}, Lcom/apple/android/music/player/V0$f;-><init>(IILandroid/widget/ImageView;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 301
    .line 302
    .line 303
    iget-object v3, v0, Lcom/apple/android/music/player/V0;->B:Landroid/animation/ValueAnimator;

    .line 304
    .line 305
    new-instance v4, Lcom/apple/android/music/player/V0$g;

    .line 306
    .line 307
    invoke-direct {v4, v0}, Lcom/apple/android/music/player/V0$g;-><init>(Lcom/apple/android/music/player/V0;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 311
    .line 312
    .line 313
    goto :goto_6

    .line 314
    :cond_7
    move/from16 v23, v3

    .line 315
    .line 316
    move/from16 v22, v6

    .line 317
    .line 318
    move-object/from16 v19, v9

    .line 319
    .line 320
    move/from16 v21, v13

    .line 321
    .line 322
    invoke-static {v10}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    invoke-virtual {v7, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 327
    .line 328
    .line 329
    :cond_8
    :goto_6
    add-int/lit8 v15, v15, 0x1

    .line 330
    .line 331
    move/from16 v4, v18

    .line 332
    .line 333
    move-object/from16 v9, v19

    .line 334
    .line 335
    move/from16 v13, v21

    .line 336
    .line 337
    move/from16 v6, v22

    .line 338
    .line 339
    move/from16 v16, v23

    .line 340
    .line 341
    const/4 v5, 0x2

    .line 342
    goto/16 :goto_2

    .line 343
    .line 344
    :cond_9
    move/from16 v18, v4

    .line 345
    .line 346
    iget-object v3, v0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 347
    .line 348
    if-nez v3, :cond_a

    .line 349
    .line 350
    const/4 v3, 0x2

    .line 351
    new-array v4, v3, [F

    .line 352
    .line 353
    fill-array-data v4, :array_0

    .line 354
    .line 355
    .line 356
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    iput-object v3, v0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 361
    .line 362
    iget v4, v0, Lcom/apple/android/music/player/V0;->w:I

    .line 363
    .line 364
    int-to-long v4, v4

    .line 365
    invoke-virtual {v3, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 366
    .line 367
    .line 368
    iget-object v3, v0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 369
    .line 370
    new-instance v4, Landroid/view/animation/LinearInterpolator;

    .line 371
    .line 372
    invoke-direct {v4}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 376
    .line 377
    .line 378
    iget-object v3, v0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 379
    .line 380
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->start()V

    .line 381
    .line 382
    .line 383
    :cond_a
    new-instance v3, Lcom/apple/android/music/player/V0$h;

    .line 384
    .line 385
    invoke-direct {v3, v2}, Lcom/apple/android/music/player/V0$h;-><init>(Z)V

    .line 386
    .line 387
    .line 388
    iget-object v1, v1, Lq8/m9;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 389
    .line 390
    invoke-static {v1, v3}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 391
    .line 392
    .line 393
    sget-object v2, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 394
    .line 395
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 396
    .line 397
    .line 398
    move-result v3

    .line 399
    const v4, 0x3f99999a    # 1.2f

    .line 400
    .line 401
    .line 402
    const/4 v5, 0x3

    .line 403
    new-array v6, v5, [F

    .line 404
    .line 405
    aput v3, v6, v17

    .line 406
    .line 407
    aput v4, v6, v18

    .line 408
    .line 409
    const/high16 v16, 0x3f800000    # 1.0f

    .line 410
    .line 411
    const/16 v20, 0x2

    .line 412
    .line 413
    aput v16, v6, v20

    .line 414
    .line 415
    invoke-static {v2, v6}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    sget-object v3, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 420
    .line 421
    invoke-virtual {v1}, Landroid/view/View;->getScaleY()F

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    new-array v5, v5, [F

    .line 426
    .line 427
    aput v6, v5, v17

    .line 428
    .line 429
    aput v4, v5, v18

    .line 430
    .line 431
    aput v16, v5, v20

    .line 432
    .line 433
    invoke-static {v3, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    filled-new-array {v2, v3}, [Landroid/animation/PropertyValuesHolder;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    invoke-static {v1, v2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 442
    .line 443
    .line 444
    move-result-object v1

    .line 445
    new-instance v2, LX9/a;

    .line 446
    .line 447
    invoke-direct {v2}, LX9/a;-><init>()V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 451
    .line 452
    .line 453
    const-wide/16 v2, 0xfa0

    .line 454
    .line 455
    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 456
    .line 457
    .line 458
    const-wide/16 v2, 0x0

    .line 459
    .line 460
    invoke-virtual {v1, v2, v3}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 461
    .line 462
    .line 463
    move/from16 v2, v18

    .line 464
    .line 465
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 466
    .line 467
    .line 468
    new-instance v2, Lcom/apple/android/music/player/V0$i;

    .line 469
    .line 470
    invoke-direct {v2}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v1}, Landroid/animation/Animator;->getDuration()J

    .line 477
    .line 478
    .line 479
    move-result-wide v2

    .line 480
    invoke-virtual {v1}, Landroid/animation/Animator;->getStartDelay()J

    .line 481
    .line 482
    .line 483
    move-result-wide v4

    .line 484
    add-long/2addr v4, v2

    .line 485
    long-to-int v2, v4

    .line 486
    div-int v2, v8, v2

    .line 487
    .line 488
    if-lez v2, :cond_b

    .line 489
    .line 490
    int-to-float v3, v8

    .line 491
    int-to-float v4, v2

    .line 492
    div-float/2addr v3, v4

    .line 493
    float-to-int v3, v3

    .line 494
    int-to-long v3, v3

    .line 495
    invoke-virtual {v1, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 496
    .line 497
    .line 498
    add-int/lit8 v2, v2, -0x1

    .line 499
    .line 500
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v12, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    :cond_b
    new-instance v1, Landroid/animation/AnimatorSet;

    .line 507
    .line 508
    invoke-direct {v1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 509
    .line 510
    .line 511
    iput-object v1, v0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 512
    .line 513
    invoke-virtual {v1, v12}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 514
    .line 515
    .line 516
    iget-object v1, v0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 517
    .line 518
    new-instance v2, Lcom/apple/android/music/player/V0$a;

    .line 519
    .line 520
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/V0$a;-><init>(Lcom/apple/android/music/player/V0;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 524
    .line 525
    .line 526
    iget-object v1, v0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 527
    .line 528
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->start()V

    .line 529
    .line 530
    .line 531
    iget-object v1, v0, Lcom/apple/android/music/player/V0;->k:Lcom/apple/android/music/player/e1;

    .line 532
    .line 533
    iget-object v1, v1, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 534
    .line 535
    iget v1, v1, Lcom/apple/android/music/player/Y0;->d:I

    .line 536
    .line 537
    const/4 v3, 0x2

    .line 538
    if-ne v1, v3, :cond_c

    .line 539
    .line 540
    iget-object v0, v0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 541
    .line 542
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->pause()V

    .line 543
    .line 544
    .line 545
    :cond_c
    :goto_7
    return-void

    .line 546
    nop

    .line 547
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final V(Lcom/apple/android/music/player/V0$j;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    const/4 v5, 0x5

    .line 8
    const/4 v6, 0x2

    .line 9
    const/4 v8, 0x0

    .line 10
    iget-object v9, v1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    check-cast v9, Lq8/k9;

    .line 13
    .line 14
    sget-object v10, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v10

    .line 20
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v10

    .line 24
    sget-object v11, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 25
    .line 26
    const v11, 0x7f070524

    .line 27
    .line 28
    .line 29
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getFloat(I)F

    .line 30
    .line 31
    .line 32
    move-result v10

    .line 33
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    const v12, 0x7f070521

    .line 42
    .line 43
    .line 44
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getFloat(I)F

    .line 45
    .line 46
    .line 47
    move-result v11

    .line 48
    iget-object v12, v0, Lcom/apple/android/music/player/V0;->n:Ljava/util/TreeSet;

    .line 49
    .line 50
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v13

    .line 54
    invoke-virtual {v12, v13}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    iget-object v14, v0, Lcom/apple/android/music/player/V0;->o:Ljava/util/TreeSet;

    .line 59
    .line 60
    if-eqz v13, :cond_0

    .line 61
    .line 62
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v13

    .line 66
    invoke-virtual {v14, v13}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v13

    .line 70
    if-nez v13, :cond_0

    .line 71
    .line 72
    iget-boolean v13, v1, Lcom/apple/android/music/player/V0$j;->A:Z

    .line 73
    .line 74
    if-nez v13, :cond_0

    .line 75
    .line 76
    const/4 v13, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    move v13, v8

    .line 79
    :goto_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v15

    .line 83
    invoke-virtual {v12, v15}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v15

    .line 87
    const/16 v16, 0x4

    .line 88
    .line 89
    iget v3, v0, Lcom/apple/android/music/player/V0;->u:F

    .line 90
    .line 91
    if-eqz v15, :cond_1

    .line 92
    .line 93
    iget-boolean v15, v1, Lcom/apple/android/music/player/V0$j;->A:Z

    .line 94
    .line 95
    if-nez v15, :cond_1

    .line 96
    .line 97
    iget-object v15, v9, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    invoke-virtual {v15}, Landroid/view/View;->getScaleX()F

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    cmpl-float v15, v15, v3

    .line 104
    .line 105
    if-eqz v15, :cond_1

    .line 106
    .line 107
    const/4 v15, 0x1

    .line 108
    :goto_1
    const/16 v17, 0x3

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_1
    move v15, v8

    .line 112
    goto :goto_1

    .line 113
    :goto_2
    const/16 v4, 0xfa

    .line 114
    .line 115
    if-nez v13, :cond_3

    .line 116
    .line 117
    if-eqz v15, :cond_2

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_2
    move/from16 v21, v6

    .line 121
    .line 122
    move/from16 v19, v8

    .line 123
    .line 124
    move-object v15, v9

    .line 125
    const/16 v18, 0x1

    .line 126
    .line 127
    goto/16 :goto_4

    .line 128
    .line 129
    :cond_3
    :goto_3
    iget-object v13, v9, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 130
    .line 131
    sget-object v15, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 132
    .line 133
    const/16 v18, 0x1

    .line 134
    .line 135
    new-array v7, v6, [F

    .line 136
    .line 137
    aput v10, v7, v8

    .line 138
    .line 139
    aput v11, v7, v18

    .line 140
    .line 141
    invoke-static {v13, v15, v7}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    move v13, v8

    .line 146
    move-object v15, v9

    .line 147
    int-to-long v8, v4

    .line 148
    invoke-virtual {v7, v8, v9}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v7, v8, v9}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 152
    .line 153
    .line 154
    sget-object v8, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    .line 155
    .line 156
    invoke-virtual {v7, v8}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 157
    .line 158
    .line 159
    sget-object v8, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 160
    .line 161
    new-array v9, v6, [F

    .line 162
    .line 163
    aput v10, v9, v13

    .line 164
    .line 165
    aput v11, v9, v18

    .line 166
    .line 167
    move/from16 v19, v13

    .line 168
    .line 169
    iget-object v13, v15, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 170
    .line 171
    invoke-static {v13, v8, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    move v9, v6

    .line 176
    move-object/from16 v20, v7

    .line 177
    .line 178
    int-to-long v6, v4

    .line 179
    invoke-virtual {v8, v6, v7}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v8, v6, v7}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 183
    .line 184
    .line 185
    sget-object v6, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    .line 186
    .line 187
    invoke-virtual {v8, v6}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 188
    .line 189
    .line 190
    new-instance v6, Lbi/d;

    .line 191
    .line 192
    invoke-direct {v6, v0, v2}, Lbi/d;-><init>(Lcom/apple/android/music/player/V0;I)V

    .line 193
    .line 194
    .line 195
    iget-object v7, v15, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 196
    .line 197
    invoke-virtual {v6, v7}, Lbi/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    check-cast v7, Landroid/animation/ObjectAnimator;

    .line 202
    .line 203
    move/from16 v21, v9

    .line 204
    .line 205
    iget-object v9, v15, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 206
    .line 207
    invoke-virtual {v6, v9}, Lbi/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    check-cast v9, Landroid/animation/ObjectAnimator;

    .line 212
    .line 213
    invoke-virtual {v6, v13}, Lbi/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    check-cast v6, Landroid/animation/ObjectAnimator;

    .line 218
    .line 219
    new-instance v13, Landroid/animation/AnimatorSet;

    .line 220
    .line 221
    invoke-direct {v13}, Landroid/animation/AnimatorSet;-><init>()V

    .line 222
    .line 223
    .line 224
    new-array v4, v5, [Landroid/animation/Animator;

    .line 225
    .line 226
    aput-object v20, v4, v19

    .line 227
    .line 228
    aput-object v8, v4, v18

    .line 229
    .line 230
    aput-object v7, v4, v21

    .line 231
    .line 232
    aput-object v9, v4, v17

    .line 233
    .line 234
    aput-object v6, v4, v16

    .line 235
    .line 236
    invoke-virtual {v13, v4}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 237
    .line 238
    .line 239
    new-instance v4, Lcom/apple/android/music/player/V0$c;

    .line 240
    .line 241
    invoke-direct {v4, v1}, Lcom/apple/android/music/player/V0$c;-><init>(Lcom/apple/android/music/player/V0$j;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v13, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 245
    .line 246
    .line 247
    iget-object v4, v1, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 248
    .line 249
    if-eqz v4, :cond_4

    .line 250
    .line 251
    invoke-virtual {v4}, Landroid/animation/Animator;->end()V

    .line 252
    .line 253
    .line 254
    :cond_4
    invoke-virtual {v13}, Landroid/animation/AnimatorSet;->start()V

    .line 255
    .line 256
    .line 257
    :goto_4
    iget-object v4, v15, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 258
    .line 259
    invoke-virtual {v4}, Landroid/view/View;->getScaleX()F

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    cmpl-float v3, v4, v3

    .line 264
    .line 265
    if-eqz v3, :cond_6

    .line 266
    .line 267
    iget-boolean v3, v1, Lcom/apple/android/music/player/V0$j;->A:Z

    .line 268
    .line 269
    if-eqz v3, :cond_5

    .line 270
    .line 271
    goto :goto_5

    .line 272
    :cond_5
    move/from16 v3, v19

    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_6
    :goto_5
    move/from16 v3, v18

    .line 276
    .line 277
    :goto_6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-virtual {v14, v4}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    if-eqz v4, :cond_8

    .line 286
    .line 287
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    invoke-virtual {v12, v4}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v4

    .line 295
    if-nez v4, :cond_8

    .line 296
    .line 297
    if-eqz v3, :cond_8

    .line 298
    .line 299
    sget-object v3, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 300
    .line 301
    move/from16 v9, v21

    .line 302
    .line 303
    new-array v4, v9, [F

    .line 304
    .line 305
    aput v11, v4, v19

    .line 306
    .line 307
    aput v10, v4, v18

    .line 308
    .line 309
    iget-object v6, v15, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 310
    .line 311
    invoke-static {v6, v3, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    const/16 v4, 0xfa

    .line 316
    .line 317
    int-to-long v7, v4

    .line 318
    invoke-virtual {v3, v7, v8}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 319
    .line 320
    .line 321
    const/16 v4, 0x15e

    .line 322
    .line 323
    int-to-long v7, v4

    .line 324
    invoke-virtual {v3, v7, v8}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 325
    .line 326
    .line 327
    sget-object v7, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    .line 328
    .line 329
    invoke-virtual {v3, v7}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 330
    .line 331
    .line 332
    sget-object v7, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 333
    .line 334
    const/4 v9, 0x2

    .line 335
    new-array v8, v9, [F

    .line 336
    .line 337
    aput v11, v8, v19

    .line 338
    .line 339
    aput v10, v8, v18

    .line 340
    .line 341
    iget-object v10, v15, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 342
    .line 343
    invoke-static {v10, v7, v8}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 344
    .line 345
    .line 346
    move-result-object v7

    .line 347
    const/16 v8, 0xfa

    .line 348
    .line 349
    int-to-long v11, v8

    .line 350
    invoke-virtual {v7, v11, v12}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 351
    .line 352
    .line 353
    int-to-long v11, v4

    .line 354
    invoke-virtual {v7, v11, v12}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 355
    .line 356
    .line 357
    sget-object v4, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    .line 358
    .line 359
    invoke-virtual {v7, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 360
    .line 361
    .line 362
    new-instance v4, LM0/s;

    .line 363
    .line 364
    invoke-direct {v4, v0, v2}, LM0/s;-><init>(Lcom/apple/android/music/player/V0;I)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v4, v6}, LM0/s;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Landroid/animation/ObjectAnimator;

    .line 372
    .line 373
    iget-object v2, v15, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 374
    .line 375
    invoke-virtual {v4, v2}, LM0/s;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    check-cast v2, Landroid/animation/ObjectAnimator;

    .line 380
    .line 381
    invoke-virtual {v4, v10}, LM0/s;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    check-cast v4, Landroid/animation/ObjectAnimator;

    .line 386
    .line 387
    new-instance v6, Landroid/animation/AnimatorSet;

    .line 388
    .line 389
    invoke-direct {v6}, Landroid/animation/AnimatorSet;-><init>()V

    .line 390
    .line 391
    .line 392
    new-array v5, v5, [Landroid/animation/Animator;

    .line 393
    .line 394
    aput-object v3, v5, v19

    .line 395
    .line 396
    aput-object v7, v5, v18

    .line 397
    .line 398
    const/4 v9, 0x2

    .line 399
    aput-object v0, v5, v9

    .line 400
    .line 401
    aput-object v2, v5, v17

    .line 402
    .line 403
    aput-object v4, v5, v16

    .line 404
    .line 405
    invoke-virtual {v6, v5}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 406
    .line 407
    .line 408
    new-instance v0, Lcom/apple/android/music/player/V0$d;

    .line 409
    .line 410
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/V0$d;-><init>(Lcom/apple/android/music/player/V0$j;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v6, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 414
    .line 415
    .line 416
    iget-object v0, v1, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 417
    .line 418
    if-eqz v0, :cond_7

    .line 419
    .line 420
    invoke-virtual {v0}, Landroid/animation/Animator;->end()V

    .line 421
    .line 422
    .line 423
    :cond_7
    invoke-virtual {v6}, Landroid/animation/AnimatorSet;->start()V

    .line 424
    .line 425
    .line 426
    :cond_8
    return-void
.end method

.method public final W()I
    .locals 1

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/V0;->t:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const v0, 0x7f0603d2

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const v0, 0x7f0603d3

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final d()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x1

    .line 12
    add-int/2addr v0, v2

    .line 13
    iget p0, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 14
    .line 15
    const/4 v3, -0x1

    .line 16
    if-ne p0, v3, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v1, v2

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    return v0
.end method

.method public final e(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    int-to-long p0, p1

    .line 6
    return-wide p0

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/V0;->f(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    int-to-long p0, p0

    .line 33
    return-wide p0

    .line 34
    :cond_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/V0;->f(I)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-ne p0, v1, :cond_2

    .line 39
    .line 40
    const-wide/32 p0, 0x7f0a06a7

    .line 41
    .line 42
    .line 43
    return-wide p0

    .line 44
    :cond_2
    const-wide/32 p0, 0x7f0a06a1

    .line 45
    .line 46
    .line 47
    return-wide p0
.end method

.method public final f(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget p0, p0, Lcom/apple/android/music/player/V0;->x:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-ne p0, v1, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-ge p1, p0, :cond_1

    .line 18
    .line 19
    return v3

    .line 20
    :cond_1
    return v2

    .line 21
    :cond_2
    if-ge p1, p0, :cond_3

    .line 22
    .line 23
    return v3

    .line 24
    :cond_3
    if-ne p1, p0, :cond_4

    .line 25
    .line 26
    const/4 p0, 0x2

    .line 27
    return p0

    .line 28
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-gt p1, p0, :cond_5

    .line 33
    .line 34
    return v3

    .line 35
    :cond_5
    return v2
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    check-cast v2, Lcom/apple/android/music/player/V0$j;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/V0;->f(I)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    iget-object v4, v2, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 14
    .line 15
    const/4 v5, 0x1

    .line 16
    const/4 v6, 0x0

    .line 17
    if-nez v3, :cond_15

    .line 18
    .line 19
    invoke-virtual {v0, v1, v5}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v3, v0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 24
    .line 25
    invoke-virtual {v3, v1}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v4, Lq8/k9;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlTranslationLineText()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->C()Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_0

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationLineText()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationLineText()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    :goto_0
    iget-object v9, v2, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-eqz v9, :cond_2

    .line 69
    .line 70
    iget-object v9, v2, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v3, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    if-eqz v9, :cond_2

    .line 77
    .line 78
    iget-object v9, v2, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-nez v9, :cond_1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    move v9, v6

    .line 88
    goto :goto_2

    .line 89
    :cond_2
    :goto_1
    move v9, v5

    .line 90
    :goto_2
    iput-object v7, v2, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 91
    .line 92
    iput-object v3, v2, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 93
    .line 94
    iput-object v8, v2, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v9, :cond_5

    .line 101
    .line 102
    invoke-static {v7}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    invoke-static {v3}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v11

    .line 110
    invoke-static {v8}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result v12

    .line 114
    new-instance v13, Lcom/apple/android/music/player/U0;

    .line 115
    .line 116
    invoke-direct {v13, v10}, Lcom/apple/android/music/player/U0;-><init>(Z)V

    .line 117
    .line 118
    .line 119
    iget-object v14, v4, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 120
    .line 121
    invoke-static {v14, v13}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 122
    .line 123
    .line 124
    const/4 v15, 0x2

    .line 125
    if-ne v10, v11, :cond_3

    .line 126
    .line 127
    move v11, v15

    .line 128
    goto :goto_3

    .line 129
    :cond_3
    const/4 v11, 0x3

    .line 130
    :goto_3
    iget-object v14, v4, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 131
    .line 132
    invoke-virtual {v14, v11}, Landroid/view/View;->setTextAlignment(I)V

    .line 133
    .line 134
    .line 135
    invoke-static {v14, v13}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 136
    .line 137
    .line 138
    if-ne v10, v12, :cond_4

    .line 139
    .line 140
    move v14, v15

    .line 141
    goto :goto_4

    .line 142
    :cond_4
    const/4 v14, 0x3

    .line 143
    :goto_4
    iget-object v10, v4, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 144
    .line 145
    invoke-virtual {v10, v14}, Landroid/view/View;->setTextAlignment(I)V

    .line 146
    .line 147
    .line 148
    invoke-static {v10, v13}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 149
    .line 150
    .line 151
    :cond_5
    iget-object v10, v4, Lq8/k9;->b0:Ljava/lang/Boolean;

    .line 152
    .line 153
    if-eqz v10, :cond_6

    .line 154
    .line 155
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 156
    .line 157
    .line 158
    move-result v10

    .line 159
    iget-boolean v11, v0, Lcom/apple/android/music/player/V0;->t:Z

    .line 160
    .line 161
    if-eq v10, v11, :cond_7

    .line 162
    .line 163
    :cond_6
    iget-boolean v10, v0, Lcom/apple/android/music/player/V0;->t:Z

    .line 164
    .line 165
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 166
    .line 167
    .line 168
    move-result-object v10

    .line 169
    invoke-virtual {v4, v10}, Lq8/k9;->r0(Ljava/lang/Boolean;)V

    .line 170
    .line 171
    .line 172
    :cond_7
    invoke-static {}, Lcom/apple/android/music/player/V0;->X()Z

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    iget-object v11, v4, Lq8/k9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 177
    .line 178
    if-nez v10, :cond_b

    .line 179
    .line 180
    iget-object v10, v2, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 181
    .line 182
    if-eqz v10, :cond_8

    .line 183
    .line 184
    iget-boolean v5, v2, Lcom/apple/android/music/player/V0$j;->A:Z

    .line 185
    .line 186
    new-instance v10, Lcom/apple/android/music/player/X0;

    .line 187
    .line 188
    invoke-direct {v10, v4, v5, v1}, Lcom/apple/android/music/player/X0;-><init>(Lq8/k9;ZI)V

    .line 189
    .line 190
    .line 191
    iput-object v10, v2, Lcom/apple/android/music/player/V0$j;->B:Lcom/apple/android/music/player/X0;

    .line 192
    .line 193
    goto :goto_7

    .line 194
    :cond_8
    iget-object v10, v0, Lcom/apple/android/music/player/V0;->o:Ljava/util/TreeSet;

    .line 195
    .line 196
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object v12

    .line 200
    invoke-virtual {v10, v12}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v10

    .line 204
    invoke-virtual {v11}, Landroid/view/View;->getScaleX()F

    .line 205
    .line 206
    .line 207
    move-result v12

    .line 208
    iget v13, v0, Lcom/apple/android/music/player/V0;->u:F

    .line 209
    .line 210
    cmpl-float v12, v12, v13

    .line 211
    .line 212
    if-nez v12, :cond_9

    .line 213
    .line 214
    move v12, v5

    .line 215
    goto :goto_5

    .line 216
    :cond_9
    move v12, v6

    .line 217
    :goto_5
    if-eqz v10, :cond_a

    .line 218
    .line 219
    if-eqz v12, :cond_a

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_a
    move v5, v6

    .line 223
    :goto_6
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual {v4, v5}, Lq8/k9;->p0(Ljava/lang/Boolean;)V

    .line 228
    .line 229
    .line 230
    goto :goto_7

    .line 231
    :cond_b
    iget-object v5, v0, Lcom/apple/android/music/player/V0;->n:Ljava/util/TreeSet;

    .line 232
    .line 233
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 234
    .line 235
    .line 236
    move-result-object v10

    .line 237
    invoke-virtual {v5, v10}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-virtual {v4, v5}, Lq8/k9;->p0(Ljava/lang/Boolean;)V

    .line 246
    .line 247
    .line 248
    :goto_7
    if-eqz v9, :cond_12

    .line 249
    .line 250
    invoke-static {v11}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-static {v7, v5}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-virtual {v11, v5}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 259
    .line 260
    .line 261
    iget-boolean v5, v0, Lcom/apple/android/music/player/i1;->d:Z

    .line 262
    .line 263
    const/16 v9, 0x8

    .line 264
    .line 265
    iget-object v10, v4, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 266
    .line 267
    if-eqz v5, :cond_e

    .line 268
    .line 269
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    move v11, v6

    .line 274
    :goto_8
    if-ge v11, v5, :cond_e

    .line 275
    .line 276
    invoke-virtual {v3, v11}, Ljava/lang/String;->codePointAt(I)I

    .line 277
    .line 278
    .line 279
    move-result v12

    .line 280
    invoke-static {v12}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 281
    .line 282
    .line 283
    move-result v13

    .line 284
    if-nez v13, :cond_d

    .line 285
    .line 286
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v5

    .line 290
    if-eqz v5, :cond_c

    .line 291
    .line 292
    goto :goto_9

    .line 293
    :cond_c
    invoke-virtual {v10, v6}, Landroid/view/View;->setVisibility(I)V

    .line 294
    .line 295
    .line 296
    goto :goto_a

    .line 297
    :cond_d
    invoke-static {v12}, Ljava/lang/Character;->charCount(I)I

    .line 298
    .line 299
    .line 300
    move-result v12

    .line 301
    add-int/2addr v11, v12

    .line 302
    goto :goto_8

    .line 303
    :cond_e
    :goto_9
    invoke-virtual {v10, v9}, Landroid/view/View;->setVisibility(I)V

    .line 304
    .line 305
    .line 306
    :goto_a
    invoke-static {v10}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    invoke-static {v3, v5}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual {v10, v3}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 315
    .line 316
    .line 317
    iget-boolean v3, v0, Lcom/apple/android/music/player/i1;->e:Z

    .line 318
    .line 319
    iget-object v4, v4, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 320
    .line 321
    if-eqz v3, :cond_11

    .line 322
    .line 323
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 324
    .line 325
    .line 326
    move-result v3

    .line 327
    move v5, v6

    .line 328
    :goto_b
    if-ge v5, v3, :cond_11

    .line 329
    .line 330
    invoke-virtual {v8, v5}, Ljava/lang/String;->codePointAt(I)I

    .line 331
    .line 332
    .line 333
    move-result v10

    .line 334
    invoke-static {v10}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 335
    .line 336
    .line 337
    move-result v11

    .line 338
    if-nez v11, :cond_10

    .line 339
    .line 340
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    if-eqz v3, :cond_f

    .line 345
    .line 346
    goto :goto_c

    .line 347
    :cond_f
    invoke-virtual {v4, v6}, Landroid/view/View;->setVisibility(I)V

    .line 348
    .line 349
    .line 350
    goto :goto_d

    .line 351
    :cond_10
    invoke-static {v10}, Ljava/lang/Character;->charCount(I)I

    .line 352
    .line 353
    .line 354
    move-result v10

    .line 355
    add-int/2addr v5, v10

    .line 356
    goto :goto_b

    .line 357
    :cond_11
    :goto_c
    invoke-virtual {v4, v9}, Landroid/view/View;->setVisibility(I)V

    .line 358
    .line 359
    .line 360
    :goto_d
    invoke-static {v4}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    invoke-static {v8, v3}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    invoke-virtual {v4, v3}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 369
    .line 370
    .line 371
    :cond_12
    iget-boolean v3, v0, Lcom/apple/android/music/player/V0;->s:Z

    .line 372
    .line 373
    if-eqz v3, :cond_13

    .line 374
    .line 375
    goto :goto_e

    .line 376
    :cond_13
    invoke-static {}, Lcom/apple/android/music/player/V0;->X()Z

    .line 377
    .line 378
    .line 379
    move-result v3

    .line 380
    if-nez v3, :cond_14

    .line 381
    .line 382
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/player/V0;->V(Lcom/apple/android/music/player/V0$j;I)V

    .line 383
    .line 384
    .line 385
    :cond_14
    :goto_e
    return-void

    .line 386
    :cond_15
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/V0;->f(I)I

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    const/4 v3, 0x0

    .line 391
    if-ne v1, v5, :cond_16

    .line 392
    .line 393
    check-cast v4, Lq8/u9;

    .line 394
    .line 395
    iget-object v1, v0, Lcom/apple/android/music/player/V0;->z:Ljava/lang/CharSequence;

    .line 396
    .line 397
    invoke-virtual {v4, v1}, Lq8/u9;->o0(Ljava/lang/CharSequence;)V

    .line 398
    .line 399
    .line 400
    iget-object v0, v0, Lcom/apple/android/music/player/V0;->z:Ljava/lang/CharSequence;

    .line 401
    .line 402
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    iput-object v0, v2, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 407
    .line 408
    iput-object v3, v2, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 409
    .line 410
    iput-object v3, v2, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 411
    .line 412
    return-void

    .line 413
    :cond_16
    iput-object v3, v2, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 414
    .line 415
    iput-object v3, v2, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 416
    .line 417
    iput-object v3, v2, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 418
    .line 419
    iget-object v1, v0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 420
    .line 421
    invoke-virtual {v1, v6}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-static {v1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result v1

    .line 437
    check-cast v4, Lq8/m9;

    .line 438
    .line 439
    iget-object v2, v4, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 440
    .line 441
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 446
    .line 447
    const/high16 v3, 0x3f800000    # 1.0f

    .line 448
    .line 449
    const/4 v5, 0x0

    .line 450
    if-nez v1, :cond_17

    .line 451
    .line 452
    move v6, v5

    .line 453
    goto :goto_f

    .line 454
    :cond_17
    move v6, v3

    .line 455
    :goto_f
    iput v6, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->E:F

    .line 456
    .line 457
    iget-object v6, v4, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 458
    .line 459
    invoke-virtual {v6, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 460
    .line 461
    .line 462
    iget-object v2, v4, Lq8/m9;->Z:Landroid/widget/ImageView;

    .line 463
    .line 464
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    check-cast v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 469
    .line 470
    if-nez v1, :cond_18

    .line 471
    .line 472
    move v3, v5

    .line 473
    :cond_18
    iput v3, v6, Landroidx/constraintlayout/widget/ConstraintLayout$b;->E:F

    .line 474
    .line 475
    invoke-virtual {v2, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v0, v4, v1}, Lcom/apple/android/music/player/V0;->U(Lq8/m9;Z)V

    .line 479
    .line 480
    .line 481
    return-void
.end method

.method public final m(Landroidx/recyclerview/widget/RecyclerView$D;ILjava/util/List;)V
    .locals 12

    .line 1
    check-cast p1, Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lcom/apple/android/music/player/i1$b;->y:Ljava/util/LinkedHashSet;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/V0;->l(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    sget-object v0, Lcom/apple/android/music/player/i1;->h:Ljava/lang/String;

    .line 19
    .line 20
    invoke-interface {p3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    iget-object v3, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 25
    .line 26
    const/16 v4, 0x8

    .line 27
    .line 28
    const/4 v5, 0x1

    .line 29
    const/4 v6, 0x0

    .line 30
    if-eqz v2, :cond_3

    .line 31
    .line 32
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/V0;->f(I)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_3

    .line 40
    .line 41
    move-object v0, v3

    .line 42
    check-cast v0, Lq8/k9;

    .line 43
    .line 44
    iget-boolean v2, p0, Lcom/apple/android/music/player/i1;->d:Z

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0, p2, v5}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    iget-object v7, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 53
    .line 54
    invoke-virtual {v7, v2}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlTranslationLineText()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    move v9, v6

    .line 75
    :goto_0
    if-ge v9, v8, :cond_3

    .line 76
    .line 77
    invoke-virtual {v2, v9}, Ljava/lang/String;->codePointAt(I)I

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    invoke-static {v10}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    if-nez v11, :cond_1

    .line 86
    .line 87
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-nez v2, :cond_3

    .line 92
    .line 93
    iget-object v0, v0, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    invoke-static {v10}, Ljava/lang/Character;->charCount(I)I

    .line 100
    .line 101
    .line 102
    move-result v10

    .line 103
    add-int/2addr v9, v10

    .line 104
    goto :goto_0

    .line 105
    :cond_2
    iget-object v0, v0, Lq8/k9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 106
    .line 107
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 108
    .line 109
    .line 110
    :cond_3
    :goto_1
    sget-object v0, Lcom/apple/android/music/player/i1;->i:Ljava/lang/String;

    .line 111
    .line 112
    invoke-interface {p3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_6

    .line 117
    .line 118
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/V0;->f(I)I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_6

    .line 126
    .line 127
    check-cast v3, Lq8/k9;

    .line 128
    .line 129
    iget-boolean v0, p0, Lcom/apple/android/music/player/i1;->e:Z

    .line 130
    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    invoke-virtual {p0, p2, v5}, Lcom/apple/android/music/player/V0;->F(IZ)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    iget-object v2, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 138
    .line 139
    invoke-virtual {v2, v0}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationLineText()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    move v5, v6

    .line 160
    :goto_2
    if-ge v5, v4, :cond_6

    .line 161
    .line 162
    invoke-virtual {v0, v5}, Ljava/lang/String;->codePointAt(I)I

    .line 163
    .line 164
    .line 165
    move-result v7

    .line 166
    invoke-static {v7}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    if-nez v8, :cond_4

    .line 171
    .line 172
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-nez v0, :cond_6

    .line 177
    .line 178
    iget-object v0, v3, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 179
    .line 180
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_4
    invoke-static {v7}, Ljava/lang/Character;->charCount(I)I

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    add-int/2addr v5, v7

    .line 189
    goto :goto_2

    .line 190
    :cond_5
    iget-object v0, v3, Lq8/k9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 191
    .line 192
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    :cond_6
    :goto_3
    sget-object v0, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    .line 196
    .line 197
    invoke-interface {p3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-eqz v2, :cond_7

    .line 202
    .line 203
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_7
    sget-object v0, Lcom/apple/android/music/player/O;->TRANSLITERATION:Lcom/apple/android/music/player/O;

    .line 208
    .line 209
    invoke-interface {p3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result p3

    .line 213
    if-eqz p3, :cond_8

    .line 214
    .line 215
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    :goto_4
    const/4 p3, 0x0

    .line 219
    iput-object p3, p1, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/V0;->l(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 222
    .line 223
    .line 224
    :cond_8
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/player/V0;->j:Landroid/view/LayoutInflater;

    .line 3
    .line 4
    if-nez p2, :cond_2

    .line 5
    .line 6
    sget p2, Lq8/k9;->f0:I

    .line 7
    .line 8
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 9
    .line 10
    const v2, 0x7f0d0413

    .line 11
    .line 12
    .line 13
    invoke-static {v1, v2, p1, v0, p2}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lq8/k9;

    .line 18
    .line 19
    iget p2, p0, Lcom/apple/android/music/player/V0;->u:F

    .line 20
    .line 21
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Lq8/k9;->o0(Ljava/lang/Float;)V

    .line 26
    .line 27
    .line 28
    iget p2, p0, Lcom/apple/android/music/player/V0;->v:F

    .line 29
    .line 30
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p1, p2}, Lq8/k9;->q0(Ljava/lang/Float;)V

    .line 35
    .line 36
    .line 37
    new-instance p2, Lcom/apple/android/music/player/V0$j;

    .line 38
    .line 39
    invoke-direct {p2, p1}, Lcom/apple/android/music/player/i1$b;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 40
    .line 41
    .line 42
    const v0, 0x7f0a0735

    .line 43
    .line 44
    .line 45
    iget-object p1, p1, Lq8/k9;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 46
    .line 47
    invoke-virtual {p1, v0, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->q:Lcom/apple/android/music/player/W0;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_0

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsShareSignaturePrefix()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    const/4 v0, 0x0

    .line 75
    :goto_0
    if-eqz v0, :cond_1

    .line 76
    .line 77
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->r:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;

    .line 78
    .line 79
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    return-object p2

    .line 83
    :cond_2
    const/4 p0, 0x1

    .line 84
    if-ne p2, p0, :cond_3

    .line 85
    .line 86
    sget-object p0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 87
    .line 88
    const p2, 0x7f0d0418

    .line 89
    .line 90
    .line 91
    invoke-static {v1, p2, p1, v0, p0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Lq8/u9;

    .line 96
    .line 97
    new-instance p1, Lcom/apple/android/music/player/V0$j;

    .line 98
    .line 99
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/i1$b;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 100
    .line 101
    .line 102
    return-object p1

    .line 103
    :cond_3
    sget-object p0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 104
    .line 105
    const p2, 0x7f0d0414

    .line 106
    .line 107
    .line 108
    invoke-static {v1, p2, p1, v0, p0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    check-cast p0, Lq8/m9;

    .line 113
    .line 114
    new-instance p1, Lcom/apple/android/music/player/V0$j;

    .line 115
    .line 116
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/i1$b;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 117
    .line 118
    .line 119
    return-object p1
.end method

.method public final o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->w()V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/player/V0;->C:Landroid/animation/ValueAnimator;

    .line 6
    .line 7
    return-void
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    instance-of v1, v0, Lq8/m9;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->w()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    instance-of p0, v0, Lq8/k9;

    .line 14
    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    iput-object p0, p1, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p0, p1, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p0, p1, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v0, p1, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 29
    .line 30
    .line 31
    iget-object v0, p1, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    iput-boolean v0, p1, Lcom/apple/android/music/player/V0$j;->A:Z

    .line 38
    .line 39
    iput-object p0, p1, Lcom/apple/android/music/player/V0$j;->B:Lcom/apple/android/music/player/X0;

    .line 40
    .line 41
    iget-object p0, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 42
    .line 43
    move-object p1, p0

    .line 44
    check-cast p1, Lq8/k9;

    .line 45
    .line 46
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lq8/k9;->p0(Ljava/lang/Boolean;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public final w()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->cancel()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/apple/android/music/player/V0;->A:Landroid/animation/AnimatorSet;

    .line 10
    .line 11
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/player/V0;->B:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    return-void
.end method

.method public final x()Ljava/util/TreeSet;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/TreeSet;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->n:Ljava/util/TreeSet;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/util/TreeSet;-><init>(Ljava/util/SortedSet;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final y()Lcom/apple/android/music/ttml/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->m:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->l:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 2
    .line 3
    return-object p0
.end method
