.class public final Lcom/apple/android/music/player/A$q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->j0(Lcom/apple/android/music/player/A$a;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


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
    iput-object p1, p0, Lcom/apple/android/music/player/A$q;->b:Lcom/apple/android/music/player/A;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/A$q;->c:[I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/A$q;->d:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/A$q;->e:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/A$q;->f:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player/A$q;->g:Lq8/o9;

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/apple/android/music/player/A$q;->h:Z

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/player/A$q;->j:[I

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/player/A$q;->k:Ljava/util/List;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/player/A$q;->l:Lcom/apple/android/music/player/A$a;

    .line 23
    .line 24
    iput-boolean p11, p0, Lcom/apple/android/music/player/A$q;->x:Z

    .line 25
    .line 26
    new-instance p1, Landroid/animation/ArgbEvaluator;

    .line 27
    .line 28
    invoke-direct {p1}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/player/A$q;->a:Landroid/animation/ArgbEvaluator;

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
    iget-object v0, p0, Lcom/apple/android/music/player/A$q;->a:Landroid/animation/ArgbEvaluator;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/player/A$q;->b:Lcom/apple/android/music/player/A;

    .line 24
    .line 25
    iget-object v2, v1, Lcom/apple/android/music/player/A;->P:[I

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
    iget-object v1, v1, Lcom/apple/android/music/player/A;->O:[I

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
    new-instance v0, Lcom/apple/android/music/player/H;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/player/H;-><init>(II)V

    .line 61
    .line 62
    .line 63
    iget-object v9, p0, Lcom/apple/android/music/player/A$q;->c:[I

    .line 64
    .line 65
    iget-object v1, p0, Lcom/apple/android/music/player/A$q;->d:Ljava/util/List;

    .line 66
    .line 67
    invoke-virtual {v0, v9, v1}, Lcom/apple/android/music/player/H;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lcom/apple/android/music/player/A$q;->g:Lq8/o9;

    .line 71
    .line 72
    iget-object v7, v1, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 73
    .line 74
    const-string v2, "karaokeLineFlexbox"

    .line 75
    .line 76
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const/4 v12, 0x4

    .line 80
    new-array v8, v12, [I

    .line 81
    .line 82
    move v4, v3

    .line 83
    :goto_0
    if-ge v4, v12, :cond_0

    .line 84
    .line 85
    aput p1, v8, v4

    .line 86
    .line 87
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    sget-object v11, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 91
    .line 92
    iget-object v5, p0, Lcom/apple/android/music/player/A$q;->e:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 93
    .line 94
    iget-object v6, p0, Lcom/apple/android/music/player/A$q;->f:Ljava/util/List;

    .line 95
    .line 96
    iget-boolean v10, p0, Lcom/apple/android/music/player/A$q;->h:Z

    .line 97
    .line 98
    iget-object v4, p0, Lcom/apple/android/music/player/A$q;->b:Lcom/apple/android/music/player/A;

    .line 99
    .line 100
    invoke-virtual/range {v4 .. v11}, Lcom/apple/android/music/player/A;->X(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I[IZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)V

    .line 101
    .line 102
    .line 103
    iget-object v4, p0, Lcom/apple/android/music/player/A$q;->j:[I

    .line 104
    .line 105
    if-eqz v4, :cond_3

    .line 106
    .line 107
    iget-object v6, p0, Lcom/apple/android/music/player/A$q;->k:Ljava/util/List;

    .line 108
    .line 109
    if-eqz v6, :cond_3

    .line 110
    .line 111
    invoke-virtual {v0, v4, v6}, Lcom/apple/android/music/player/H;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/apple/android/music/player/A$q;->l:Lcom/apple/android/music/player/A$a;

    .line 115
    .line 116
    iget-object v0, v0, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    .line 117
    .line 118
    if-eqz v0, :cond_1

    .line 119
    .line 120
    iget v4, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 121
    .line 122
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v0, v4}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 131
    .line 132
    :goto_1
    move-object v5, v0

    .line 133
    goto :goto_2

    .line 134
    :cond_1
    const/4 v0, 0x0

    .line 135
    goto :goto_1

    .line 136
    :goto_2
    invoke-static {v5, v3}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    iget-object v7, v1, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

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
    iget-object v9, p0, Lcom/apple/android/music/player/A$q;->j:[I

    .line 157
    .line 158
    iget-boolean v10, p0, Lcom/apple/android/music/player/A$q;->x:Z

    .line 159
    .line 160
    iget-object v4, p0, Lcom/apple/android/music/player/A$q;->b:Lcom/apple/android/music/player/A;

    .line 161
    .line 162
    invoke-virtual/range {v4 .. v11}, Lcom/apple/android/music/player/A;->X(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I[IZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)V

    .line 163
    .line 164
    .line 165
    :cond_3
    return-void
.end method
