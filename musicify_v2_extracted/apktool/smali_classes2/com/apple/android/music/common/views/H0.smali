.class public final Lcom/apple/android/music/common/views/H0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.views.VocalAttenuationControl$collapseFromDraggingState$1"
    f = "VocalAttenuationControl.kt"
    l = {
        0x47e,
        0x4ac
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/views/VocalAttenuationControl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/views/H0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/H0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/common/views/H0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/H0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/common/views/H0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/H0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/views/H0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/H0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/views/H0;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    iget-object v4, p0, Lcom/apple/android/music/common/views/H0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    sget p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 36
    .line 37
    iget-boolean p1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->l:Z

    .line 38
    .line 39
    if-eqz p1, :cond_7

    .line 40
    .line 41
    iget-object p1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->y:Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getLifecycleOwner()Landroidx/lifecycle/C;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iput v2, p0, Lcom/apple/android/music/common/views/H0;->a:I

    .line 48
    .line 49
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/common/views/G;->h(Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/C;Lgi/i;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_3

    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_7

    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    iput-boolean p1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->l:Z

    .line 67
    .line 68
    invoke-static {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->l(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget v5, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->H:F

    .line 76
    .line 77
    const/16 v6, 0x64

    .line 78
    .line 79
    int-to-float v6, v6

    .line 80
    mul-float/2addr v5, v6

    .line 81
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    new-instance v6, Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-direct {v6, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 88
    .line 89
    .line 90
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    const v6, 0x7f140258

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v6, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v4, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4, p1}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getOnTouchStateListener()Lcom/apple/android/music/common/views/VocalAttenuationControl$c;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    if-eqz v1, :cond_4

    .line 112
    .line 113
    sget-object v5, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->DRAGGING:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 114
    .line 115
    check-cast v1, Lcom/apple/android/music/player/fragment/U;

    .line 116
    .line 117
    invoke-virtual {v1, v5}, Lcom/apple/android/music/player/fragment/U;->b(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 118
    .line 119
    .line 120
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getOnStateTransitionListener()Lcom/apple/android/music/common/views/VocalAttenuationControl$b;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    if-eqz v1, :cond_5

    .line 125
    .line 126
    sget-object v5, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->ON:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 127
    .line 128
    sget-object v6, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->DRAGGING:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 129
    .line 130
    check-cast v1, Lcom/apple/android/music/player/fragment/V;

    .line 131
    .line 132
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/player/fragment/V;->b(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    iget-object v1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 136
    .line 137
    iget-object v5, v1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 138
    .line 139
    invoke-virtual {v5, p1}, Landroid/view/View;->setActivated(Z)V

    .line 140
    .line 141
    .line 142
    iget-object v1, v1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 143
    .line 144
    invoke-virtual {v1, p1}, Landroid/view/View;->setActivated(Z)V

    .line 145
    .line 146
    .line 147
    invoke-static {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->i(Lcom/apple/android/music/common/views/VocalAttenuationControl;)Ljava/util/ArrayList;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-nez v1, :cond_6

    .line 156
    .line 157
    new-instance v1, Landroid/animation/AnimatorSet;

    .line 158
    .line 159
    invoke-direct {v1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1, p1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 163
    .line 164
    .line 165
    new-instance p1, Lcom/apple/android/music/common/views/H0$a;

    .line 166
    .line 167
    invoke-direct {p1, v4}, Lcom/apple/android/music/common/views/H0$a;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->start()V

    .line 174
    .line 175
    .line 176
    :cond_6
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    const v1, 0x7f070231

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    sget v1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->b0:F

    .line 192
    .line 193
    invoke-static {v4, p1, v1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f(Lcom/apple/android/music/common/views/VocalAttenuationControl;FF)Ljava/util/ArrayList;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    new-instance v1, Landroid/animation/AnimatorSet;

    .line 198
    .line 199
    invoke-direct {v1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, p1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->start()V

    .line 206
    .line 207
    .line 208
    iput v3, p0, Lcom/apple/android/music/common/views/H0;->a:I

    .line 209
    .line 210
    invoke-static {v1, v2, p0}, Lcom/apple/android/music/common/views/G;->b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    if-ne p0, v0, :cond_7

    .line 215
    .line 216
    :goto_1
    return-object v0

    .line 217
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object p0
.end method
