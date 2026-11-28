.class public final Lmc/y$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/y;->j()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lmc/y;


# direct methods
.method public constructor <init>(Lmc/y;Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmc/y$a;->b:Lmc/y;

    .line 5
    .line 6
    iput-object p2, p0, Lmc/y$a;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lmc/y$a;->a:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    iget-object v5, v0, Lmc/y$a;->b:Lmc/y;

    .line 14
    .line 15
    if-eqz v3, :cond_5

    .line 16
    .line 17
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Lmc/y$e;

    .line 22
    .line 23
    iget-object v6, v3, Lmc/y$e;->a:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 24
    .line 25
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-object v8, v6, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 29
    .line 30
    iget v4, v3, Lmc/y$e;->d:I

    .line 31
    .line 32
    iget v7, v3, Lmc/y$e;->b:I

    .line 33
    .line 34
    sub-int v7, v4, v7

    .line 35
    .line 36
    iget v4, v3, Lmc/y$e;->e:I

    .line 37
    .line 38
    iget v3, v3, Lmc/y$e;->c:I

    .line 39
    .line 40
    sub-int v9, v4, v3

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    if-eqz v7, :cond_0

    .line 44
    .line 45
    invoke-virtual {v8}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v4, v3}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 50
    .line 51
    .line 52
    :cond_0
    if-eqz v9, :cond_1

    .line 53
    .line 54
    invoke-virtual {v8}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4, v3}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-virtual {v8}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    iget-object v3, v5, Lmc/y;->p:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    iget v3, v5, Lmc/y;->u:I

    .line 71
    .line 72
    const/4 v4, -0x1

    .line 73
    if-eq v3, v4, :cond_3

    .line 74
    .line 75
    sget-object v3, Lmc/y;->x:Landroid/view/animation/PathInterpolator;

    .line 76
    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    iget v4, v5, Lmc/y;->u:I

    .line 84
    .line 85
    if-le v3, v4, :cond_2

    .line 86
    .line 87
    sub-int/2addr v3, v4

    .line 88
    sget v4, Lmc/y;->y:I

    .line 89
    .line 90
    int-to-long v11, v4

    .line 91
    const/4 v4, 0x4

    .line 92
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    const/4 v4, 0x5

    .line 97
    mul-int/2addr v4, v3

    .line 98
    int-to-double v13, v4

    .line 99
    add-int/lit8 v4, v3, 0x1

    .line 100
    .line 101
    mul-int/2addr v4, v3

    .line 102
    int-to-double v3, v4

    .line 103
    const-wide/high16 v15, 0x4000000000000000L    # 2.0

    .line 104
    .line 105
    div-double/2addr v3, v15

    .line 106
    sub-double/2addr v13, v3

    .line 107
    const/high16 v3, 0x3e800000    # 0.25f

    .line 108
    .line 109
    long-to-float v4, v11

    .line 110
    mul-float/2addr v4, v3

    .line 111
    float-to-double v3, v4

    .line 112
    mul-double/2addr v3, v13

    .line 113
    invoke-static {v3, v4}, Ljava/lang/Math;->round(D)J

    .line 114
    .line 115
    .line 116
    move-result-wide v3

    .line 117
    invoke-virtual {v10, v3, v4}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    .line 118
    .line 119
    .line 120
    sget-object v3, Lmc/y;->x:Landroid/view/animation/PathInterpolator;

    .line 121
    .line 122
    invoke-virtual {v10, v3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    const-wide/16 v3, 0x0

    .line 127
    .line 128
    invoke-virtual {v10, v3, v4}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    .line 129
    .line 130
    .line 131
    sget-object v3, Lmc/y;->w:Landroid/view/animation/PathInterpolator;

    .line 132
    .line 133
    if-eqz v3, :cond_4

    .line 134
    .line 135
    invoke-virtual {v10, v3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_3
    sget-object v3, Lmc/y;->w:Landroid/view/animation/PathInterpolator;

    .line 140
    .line 141
    if-eqz v3, :cond_4

    .line 142
    .line 143
    invoke-virtual {v10, v3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 144
    .line 145
    .line 146
    :cond_4
    :goto_1
    iget-wide v3, v5, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    .line 147
    .line 148
    invoke-virtual {v10, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    new-instance v4, Lmc/B;

    .line 153
    .line 154
    invoke-direct/range {v4 .. v10}, Lmc/B;-><init>(Lmc/y;Landroidx/recyclerview/widget/RecyclerView$D;ILandroid/view/View;ILandroid/view/ViewPropertyAnimator;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v3}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 167
    .line 168
    .line 169
    iget-object v0, v5, Lmc/y;->m:Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    return-void
.end method
