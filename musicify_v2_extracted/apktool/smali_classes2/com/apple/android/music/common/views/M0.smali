.class public final Lcom/apple/android/music/common/views/M0;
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
    c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOffFromDraggingState$1"
    f = "VocalAttenuationControl.kt"
    l = {
        0x214,
        0x255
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
            "Lcom/apple/android/music/common/views/M0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/M0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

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
    new-instance p1, Lcom/apple/android/music/common/views/M0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/M0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/common/views/M0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/M0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/views/M0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/M0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/views/M0;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    iget-object v4, p0, Lcom/apple/android/music/common/views/M0;->b:Lcom/apple/android/music/common/views/VocalAttenuationControl;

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
    if-eqz p1, :cond_9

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
    iput v2, p0, Lcom/apple/android/music/common/views/M0;->a:I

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
    if-eqz p1, :cond_9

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
    const v5, 0x7f140256

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v4, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, p1}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getOnTouchStateListener()Lcom/apple/android/music/common/views/VocalAttenuationControl$c;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_4

    .line 93
    .line 94
    sget-object v5, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->DRAGGING:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 95
    .line 96
    check-cast v1, Lcom/apple/android/music/player/fragment/U;

    .line 97
    .line 98
    invoke-virtual {v1, v5}, Lcom/apple/android/music/player/fragment/U;->b(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 99
    .line 100
    .line 101
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getOnTouchStateListener()Lcom/apple/android/music/common/views/VocalAttenuationControl$c;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    sget-object v5, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->OFF:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 108
    .line 109
    check-cast v1, Lcom/apple/android/music/player/fragment/U;

    .line 110
    .line 111
    invoke-virtual {v1, v5}, Lcom/apple/android/music/player/fragment/U;->a(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 112
    .line 113
    .line 114
    :cond_5
    invoke-virtual {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getOnStateTransitionListener()Lcom/apple/android/music/common/views/VocalAttenuationControl$b;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    sget-object v5, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->OFF:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 121
    .line 122
    sget-object v6, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->DRAGGING:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 123
    .line 124
    check-cast v1, Lcom/apple/android/music/player/fragment/V;

    .line 125
    .line 126
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/player/fragment/V;->b(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 127
    .line 128
    .line 129
    :cond_6
    iget-object v1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 130
    .line 131
    iget-object v5, v1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 132
    .line 133
    invoke-virtual {v5, p1}, Landroid/view/View;->setActivated(Z)V

    .line 134
    .line 135
    .line 136
    iget-object v1, v1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 137
    .line 138
    invoke-virtual {v1, p1}, Landroid/view/View;->setActivated(Z)V

    .line 139
    .line 140
    .line 141
    iget-object v1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 142
    .line 143
    if-eqz v1, :cond_7

    .line 144
    .line 145
    const-string v5, "Transitioning to OFF state; cancel the previous auto-off task"

    .line 146
    .line 147
    invoke-static {v1, v5}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_7
    const/4 v1, 0x0

    .line 151
    iput-object v1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 152
    .line 153
    invoke-static {v4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->i(Lcom/apple/android/music/common/views/VocalAttenuationControl;)Ljava/util/ArrayList;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    if-nez v5, :cond_8

    .line 162
    .line 163
    new-instance v5, Landroid/animation/AnimatorSet;

    .line 164
    .line 165
    invoke-direct {v5}, Landroid/animation/AnimatorSet;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5, v1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 169
    .line 170
    .line 171
    new-instance v1, Lcom/apple/android/music/common/views/M0$a;

    .line 172
    .line 173
    invoke-direct {v1, v4}, Lcom/apple/android/music/common/views/M0$a;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v5, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v5}, Landroid/animation/AnimatorSet;->start()V

    .line 180
    .line 181
    .line 182
    :cond_8
    iget v1, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->h:I

    .line 183
    .line 184
    int-to-float v1, v1

    .line 185
    sget v5, Lcom/apple/android/music/common/views/VocalAttenuationControl;->a0:F

    .line 186
    .line 187
    invoke-static {v4, v1, v5}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f(Lcom/apple/android/music/common/views/VocalAttenuationControl;FF)Ljava/util/ArrayList;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-static {v4, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->g(Lcom/apple/android/music/common/views/VocalAttenuationControl;Z)Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, Ljava/util/Collection;

    .line 196
    .line 197
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    new-instance p1, Landroid/animation/AnimatorSet;

    .line 201
    .line 202
    invoke-direct {p1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v1}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 206
    .line 207
    .line 208
    new-instance v1, Lcom/apple/android/music/common/views/M0$b;

    .line 209
    .line 210
    invoke-direct {v1, v4}, Lcom/apple/android/music/common/views/M0$b;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p1, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 217
    .line 218
    .line 219
    iput v3, p0, Lcom/apple/android/music/common/views/M0;->a:I

    .line 220
    .line 221
    invoke-static {p1, v2, p0}, Lcom/apple/android/music/common/views/G;->b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    if-ne p0, v0, :cond_9

    .line 226
    .line 227
    :goto_1
    return-object v0

    .line 228
    :cond_9
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 229
    .line 230
    return-object p0
.end method
