.class public final Lcom/apple/android/music/player/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final a:Landroid/animation/ArgbEvaluator;

.field public final synthetic b:Lcom/apple/android/music/player/A;

.field public final synthetic c:[I

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

.field public final synthetic f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/databinding/ViewDataBinding;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lq8/o9;

.field public final synthetic h:Z

.field public final synthetic j:[I

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lcom/apple/android/music/player/A$a;

.field public final synthetic x:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/A;[ILjava/util/List;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lq8/o9;Z[ILjava/util/List;Lcom/apple/android/music/player/A$a;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/A;",
            "[I",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
            "Ljava/util/List<",
            "+",
            "Landroidx/databinding/ViewDataBinding;",
            ">;",
            "Lq8/o9;",
            "Z[I",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/apple/android/music/player/A$a;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/C;->b:Lcom/apple/android/music/player/A;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/C;->c:[I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/C;->d:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/C;->e:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/C;->f:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player/C;->g:Lq8/o9;

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/apple/android/music/player/C;->h:Z

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/player/C;->j:[I

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/player/C;->k:Ljava/util/List;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/player/C;->l:Lcom/apple/android/music/player/A$a;

    .line 23
    .line 24
    iput-boolean p11, p0, Lcom/apple/android/music/player/C;->x:Z

    .line 25
    .line 26
    new-instance p1, Landroid/animation/ArgbEvaluator;

    .line 27
    .line 28
    invoke-direct {p1}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/player/C;->a:Landroid/animation/ArgbEvaluator;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 13

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "null cannot be cast to non-null type kotlin.Float"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, Ljava/lang/Float;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/apple/android/music/player/C;->a:Landroid/animation/ArgbEvaluator;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/player/C;->b:Lcom/apple/android/music/player/A;

    .line 24
    .line 25
    iget-object v2, v1, Lcom/apple/android/music/player/A;->Y:[I

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aget v2, v2, v3

    .line 29
    .line 30
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v1, v1, Lcom/apple/android/music/player/A;->X:[I

    .line 35
    .line 36
    aget v1, v1, v3

    .line 37
    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, p1, v2, v1}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 47
    .line 48
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast p1, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    new-instance v0, Lcom/apple/android/music/player/B;

    .line 58
    .line 59
    invoke-direct {v0, p1}, Lcom/apple/android/music/player/B;-><init>(I)V

    .line 60
    .line 61
    .line 62
    iget-object v9, p0, Lcom/apple/android/music/player/C;->c:[I

    .line 63
    .line 64
    iget-object v1, p0, Lcom/apple/android/music/player/C;->d:Ljava/util/List;

    .line 65
    .line 66
    invoke-virtual {v0, v9, v1}, Lcom/apple/android/music/player/B;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/apple/android/music/player/C;->g:Lq8/o9;

    .line 70
    .line 71
    iget-object v7, v1, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 72
    .line 73
    const-string v2, "bgLineFlexbox"

    .line 74
    .line 75
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const/4 v12, 0x4

    .line 79
    new-array v8, v12, [I

    .line 80
    .line 81
    move v4, v3

    .line 82
    :goto_0
    if-ge v4, v12, :cond_0

    .line 83
    .line 84
    aput p1, v8, v4

    .line 85
    .line 86
    add-int/lit8 v4, v4, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_0
    sget-object v11, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 90
    .line 91
    iget-object v5, p0, Lcom/apple/android/music/player/C;->e:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 92
    .line 93
    iget-object v6, p0, Lcom/apple/android/music/player/C;->f:Ljava/util/List;

    .line 94
    .line 95
    iget-boolean v10, p0, Lcom/apple/android/music/player/C;->h:Z

    .line 96
    .line 97
    iget-object v4, p0, Lcom/apple/android/music/player/C;->b:Lcom/apple/android/music/player/A;

    .line 98
    .line 99
    invoke-virtual/range {v4 .. v11}, Lcom/apple/android/music/player/A;->X(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I[IZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)V

    .line 100
    .line 101
    .line 102
    iget-object v4, p0, Lcom/apple/android/music/player/C;->j:[I

    .line 103
    .line 104
    if-eqz v4, :cond_3

    .line 105
    .line 106
    iget-object v6, p0, Lcom/apple/android/music/player/C;->k:Ljava/util/List;

    .line 107
    .line 108
    if-eqz v6, :cond_3

    .line 109
    .line 110
    invoke-virtual {v0, v4, v6}, Lcom/apple/android/music/player/B;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/apple/android/music/player/C;->l:Lcom/apple/android/music/player/A$a;

    .line 114
    .line 115
    iget-object v0, v0, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    .line 116
    .line 117
    if-eqz v0, :cond_1

    .line 118
    .line 119
    iget v4, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 120
    .line 121
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v0, v4}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 130
    .line 131
    :goto_1
    move-object v5, v0

    .line 132
    goto :goto_2

    .line 133
    :cond_1
    const/4 v0, 0x0

    .line 134
    goto :goto_1

    .line 135
    :goto_2
    const/4 v0, 0x1

    .line 136
    invoke-static {v5, v0}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    iget-object v7, v1, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 141
    .line 142
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    new-array v8, v12, [I

    .line 146
    .line 147
    :goto_3
    if-ge v3, v12, :cond_2

    .line 148
    .line 149
    aput p1, v8, v3

    .line 150
    .line 151
    add-int/lit8 v3, v3, 0x1

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_2
    sget-object v11, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 155
    .line 156
    iget-object v9, p0, Lcom/apple/android/music/player/C;->j:[I

    .line 157
    .line 158
    iget-boolean v10, p0, Lcom/apple/android/music/player/C;->x:Z

    .line 159
    .line 160
    iget-object v4, p0, Lcom/apple/android/music/player/C;->b:Lcom/apple/android/music/player/A;

    .line 161
    .line 162
    invoke-virtual/range {v4 .. v11}, Lcom/apple/android/music/player/A;->X(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I[IZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)V

    .line 163
    .line 164
    .line 165
    :cond_3
    return-void
.end method
